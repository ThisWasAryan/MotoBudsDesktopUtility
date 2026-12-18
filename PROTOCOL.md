# Moto Buds Communication Protocol

## Project Overview

**Project Goals:** To completely reverse engineer the proprietary Motorola Moto Buds Android application communication protocol, recovering the full mechanism used to interact with the earbuds.
**Model Profiles:** Moto Buds, Moto Buds+, Moto Buds Bass, Moto Buds Loop, Moto Buds 2, Moto Buds 2 Plus, Moto Buds 2 Ultra, and Moto Buds 2 Fusion.
**Scope:** Device identification, feature gating, Bluetooth LE/RFCOMM transport, packet framing, opcode registry, and feature-specific workflows (ANC, EQ, Gestures, Fit Test, Hi-Res, Game Mode).
**Current Status:** The desktop client reads the current Android model/feature catalog. Windows SPP connection and startup handshake have been confirmed on Moto Buds 2 (India); the model-specific feature workflows still require hardware validation.

## Device Family Analysis

The application supports multiple variants of Moto Buds. Features are gated client-side using the bundled `assets/buds_features.json` model catalog. That file also contains discovery UUIDs and gesture metadata. The desktop UI identifies a model from the model ID returned by Opcode 0 and uses the matching feature list.

### Identification Method
The connected earbuds supply a `model_id` (e.g., `XT2643-1`) in the UTF-8 payload for Opcode 0 (`0x0000`, profile version / firmware info). The desktop client matches that ID against `buds_features.json`; where multiple entries share a model ID, it uses the firmware string to match the entry's internal name. The per-model UUIDs in the catalog are discovery identifiers; they are not the SPP control-service UUID.

### Device Variants

* **Moto Buds (XT2443-1 / guitar)**
  * **Capabilities:** Standard features. No Spatial Audio or Head Tracking.
  * **Features:** ANC (104), Hi-Res Audio (109), Game Mode (110), Bass Enhancement (112), Volume Boost (113), CrystalTalk (114), In-Ear Detection (116), Fit Test (117), FMD (121).

* **Moto Buds Bass (XT2443-1 / guitar25)**
  * **Capabilities:** Physically differentiated variant (UUIDs `182b0104` to `182b0106`), but maps to the identical feature set as standard Moto Buds in `buds_features.json`.

* **Moto Buds+ (XT2441-1 / flute)**
  * **Capabilities:** Profile includes ANC (104), Spatial Audio (106), Hi-Res (109), Game Mode (110), and additional controls.

The current catalog also includes Moto Buds Loop (`XT2545-1`), Moto Buds 2 Plus (`XT2641-1`), Moto Buds 2 (`XT2643-1`), Moto Buds 2 Ultra (`XT2645-1`), and Moto Buds 2 Fusion (`XT2643-2`). Feature IDs and gesture types come from each entry in `assets/buds_features.json` and UI sections are shown only when their profile advertises support.

### Protocol Differences
The desktop client uses the shared SPP PDU framing and opcode family implemented in this repository. Feature availability is gated by the model profile, but command behavior has not been hardware-verified across every newer model. Keep unsupported controls hidden and validate each model before describing a feature as working.

## Architecture

* **BudsDetailedInfoViewModel:** The primary high-level orchestrator and state-holder for the UI. It handles hardware data and feature toggles.
* **C0274U (Service Manager):** Routes high-level calls and UI requests down to the low-level transport proxy. Entry points include `m709B(int opcode, int value, String address)` and `m710C`.
* **C4430d (Command Dispatcher):** Handles Bluetooth binding, service execution, and routing of PDUs through `m7994v(int, int)`.
* **C4562a (PDU Parser / Framaer):** Central utility for building, framing, checking CRC, and parsing incoming/outgoing PDUs.
* **BudsFeatureManager (C2266c):** Responsible for parsing `buds_features.json` and exposing Boolean flags to enable or disable features based on `model_id`.

## Bluetooth Layer
* **Transport:** Both BLE and Classic Bluetooth RFCOMM are supported. On Linux, RFCOMM requires DBus/PyBluez interactions. On Windows, it natively uses `AF_BTH` Winsock sockets via Python, bypassing any need for complex driver layers. 
* **SPP service:** The current Moto Buds Android app creates its RFCOMM socket with service UUID `fc9d9fe0-4899-11ee-be56-0242ac120002`. On Windows, the client passes that service class ID with RFCOMM port 0, allowing Winsock to resolve the channel through SDP. The model UUIDs from `buds_features.json` are not used as SPP service UUIDs.
* **Linux Trust Protocol**: In order for certain features to correctly activate on Linux (specifically **Tap Gestures** and **In-Ear Detection**), the host machine must fully *trust* the earbuds. A simple OS pairing is not enough. The `bluetoothctl trust <MAC>` command must be executed against the device MAC address to grant it extended permissions to emit system-level input events over Bluetooth. Without this, the earbuds will reject or ignore gesture configuration payloads and in-ear detection will stall.

## Packet Layer
All communication is structured into structured Protocol Data Units (PDUs) encapsulated with headers, footers, lengths, and checksums.

* **Framing (Classic Bluetooth SPP / RFCOMM):**
  * **HEAD:** `0x48 0x45 0x41 0x44` ("HEAD" in ASCII)
  * **Total Length:** 2 Bytes (Little-Endian). Value is always `8 + length(Payload)`.
  * **Opcode:** 2 Bytes (Big-Endian).
  * **Type:** 1 Byte (e.g., `0x80` = 128 for Request with Ack, `0x20` = 32 for Response Ack).
  * **Result:** 1 Byte (e.g., `0x00` = Success).
  * **Payload Length:** 2 Bytes (Little-Endian).
  * **Seq (Sequence Number):** 2 Bytes (Little-Endian).
  * **Payload:** N Bytes.
  * **CRC32:** 4 Bytes (Little-Endian). The checksum is computed over all preceding bytes, starting from the first byte of `HEAD` up to the last byte of the `Payload`.
  * **TAIL:** `0x54 0x41 0x49 0x4C` ("TAIL" in ASCII)
  
* **Framing (BLE GATT):**
  * The BLE GATT characteristics (`fc9d0002` for write, `fc9d0003` for notify) DO NOT use the full SPP framing to save MTU space.
  * They omit `HEAD`, `Total Length`, `CRC32`, and `TAIL`.
  * They send ONLY the 8-byte core header + payload: `[Opcode(2), Type(1), Result(1), PayloadLength(2), Seq(2), Payload(N)]`.

* **Connection Negotiation:**
  * Windows resolves the RFCOMM channel for service UUID `fc9d9fe0-4899-11ee-be56-0242ac120002` using Winsock SDP lookup. The actual channel may vary, so the Windows UI does not hardcode port 16.
  * The Python backend retains port 16 as a fallback for platforms or manual CLI runs without service discovery.

## Opcode Registry

* `0x0000` (0): Get Profile Version / Firmware Info (Payload provides model_id, firmware/hardware versions, serials).
* `0x0001` (1): Get Support Features
* `0x0003` (3): Get Device Name
* `0x0004` (4): Get Hardware Info
* `0x0005` (5): Get Battery Level
* `0x0007` (7): Set Device Name (UTF-8 String Payload)
* `0x0009` (9): Battery Level Changed (Notification)
* `0x000B` (11): List Support Info and Configs
* `0x0010` (16): Read Account Key
* `0x0100` (256): Get Toggle Configs (Gestures)
* `0x0101` (257): Get Specific Toggle Config
* `0x0102` (258): Set Toggle Config (Gestures)
* `0x0105` (261): Toggle Config Status Changed (Notification)
* `0x0200` (512): Read ANC Mode
* `0x0201` (513): Set ANC Mode
* `0x0204` (516): ANC Mode Changed (Notification)
* `0x0202` (514): Read Adaptive Hearing Status | `0x0203` (515): Set Adaptive Hearing Status | `0x0205` (517): Status Changed
* `0x0300` (768): Read EQ State
* `0x0301` (769): Enumerate EQ Presets
* `0x0305` (773): Read Custom EQ
* `0x0306` (774): Write Custom EQ (173-byte payload)
* `0x030B` (779): Set Spatial Audio State
* `0x030C` (780): Read Hi-Res Mode
* `0x030D` (781): Set Hi-Res Mode
* `0x030E` (782): Read Game Mode
* `0x030F` (783): Set Game Mode
* `0x0311` (785): Hi-Res Mode State Changed (Notification)
* `0x0312` (786): Game Mode State Changed (Notification)
* `0x0208` (520): Read Danger Detection | `0x0209` (521): Set | `0x020A` (522): State Changed
* `0x020B` (523): Read Maximum Volume Protection | `0x020C` (524): Set | `0x020D` (525): State Changed
* `0x020E` (526): Read Strong Voice Boost | `0x020F` (527): Set | `0x0210` (528): State Changed
* `0x0211` (529): Read Conversation Awareness | `0x0212` (530): Set | `0x0213` (531): State Changed
* `0x030A` (778): Read Spatial Audio | `0x030B` (779): Set | `0x0310` (784): State Changed
* `0x0316` (790): Read Auto Volume | `0x0317` (791): Set | `0x031A` (794): State Changed
* `0x0318` (792): Read Case Recording | `0x0319` (793): Set | `0x031B` (795): State Changed
* `0x031C` (796): Read Bass Enhancement | `0x031D` (797): Set | `0x031E` (798): State Changed
* `0x031F` (799): Read Leakage Compensation | `0x0320` (800): Set | `0x0321` (801): State Changed
* `0x0400` (1024): Set Fit State (Fit Test start/stop)
* `0x0401` (1025): Fit Status Changed (Fit Test Result)
* `0x0402` (1026): Read In-Ear Detection State
* `0x0403` (1027): Set In-Ear Detection State
* `0x0404` (1028): In-Ear Status Changed (Notification)
* `0x0405` (1029): Set FMD State (Find My Device)
* `0x0406` (1030): Read Dual Connection | `0x0407` (1031): Set | `0x040F` (1039): State Changed
* `0x040A` (1034): Read LE Audio | `0x040B` (1035): Set | `0x0410` (1040): State Changed
* `0x040C` (1036): In-Case Status Indication

## Feature Documentation

### Active Noise Cancellation (ANC)
* **Supported Devices:** Models whose profile includes Feature ID 104.
* **Read:** Opcode 512 | **Write:** Opcode 513
* **Payload:** 2 Bytes `[mode, sub_mode]`.
  * `mode = 0x00`: Off
  * `mode = 0x01, sub_mode = 0x01`: Adaptive noise cancellation.
  * `mode = 0x01, sub_mode = 0x03`: Standard noise cancellation.
  * `mode = 0x02, sub_mode = 0x00`: Transparency.
* The APK also defines adaptive-hearing status opcodes 514/515/517. Status payloads carry scheme availability and running state; ANC mode selection remains the two-byte 512/513 command above.

### Custom Equalizer
* **Supported Devices:** Model-specific; validate the connected model's profile before use.
* **Read:** Opcode 773 | **Write:** Opcode 774
* **Payload:** Exactly 173 bytes long (Little-Endian).
  * `Byte 0`: `0x3F` (63) - Header
  * `Bytes 1-4`: Pre-amp gain (Float32 LE)
  * `Bytes 5-8`: Post-amp gain (Float32 LE)
  * `Bytes 9-12`: Number of bands (Int32 LE, value `10`)
  * `Bytes 13-172`: 10 bands of 16 bytes each. Each band includes Filter Type (Int32, `0`), Gain (Float32, `-3.0` to `3.0`), Frequency (Float32), and Q Factor (Float32, `0.75`).

### Hi-Res Audio (LDAC)
* **Supported Devices:** Feature ID 109
* **Read:** Opcode 780 | **Write:** Opcode 781
* **Read Payload:** 2 Bytes (`[0x01, 0x01]` where `payload[0]` is the Support Flag and `payload[1]` is the State Flag).
* **Write Payload:** 1 Byte (`[0x00]` Disable, `[0x01]` Enable).
* **Notification:** Opcode 785 (Payload: 1 Byte, `[0x01]` Enable, `[0x00]` Disable).
* **State Machine:** Issuing this command causes the earbuds to intentionally drop the Bluetooth connection to reset and negotiate the LDAC codec. On Linux, PipeWire will frequently fail to properly re-route the A2DP profile after this reset. The daemon must gracefully survive this dropout and execute a full adapter power cycle (`bluetoothctl power off` -> `power on`) to force the OS audio stack to renegotiate cleanly.
* **Mutual Exclusivity:** Hi-Res Audio and Game Mode CANNOT be active simultaneously. Activating one requires disabling the other.

### Game Mode
* **Supported Devices:** Feature ID 110
* **Read:** Opcode 782 | **Write:** Opcode 783
* **Write Payload:** 1 Byte (`[0x00]` Disable, `[0x01]` Enable). Game mode applies instantly without a connection reset.
* **Notification:** Opcode 786 (`0x0312`). Payload is 1 Byte (`0x19` = ON, `0x1A` = OFF).
* **Mutual Exclusivity:** Game Mode and Hi-Res Audio CANNOT be active simultaneously. Activating one requires disabling the other.

### Volume Booster
* **Read:** Opcode 787 | **Write:** Opcode 788
* **Write Payload:** 1 Byte (`[0x00]` Disable, `[0x01]` Enable).
* **Notification:** Opcode 789 (`0x0315`). Payload is 1 Byte (`0x1D` = ON, `0x1E` = OFF).

### APK-Profiled Audio and Advanced Controls
The current Android app's `BudsConfigType` and `PduParser` map these controls to SPP opcodes. The desktop UI only displays a control when its feature ID is in the connected model's profile.

| Control | Feature ID | Read | Set | State event | Set payload |
| --- | ---: | ---: | ---: | ---: | --- |
| Spatial Audio | 106 | 778 | 779 | 784 | `[0,0]` off, `[1,0]` spatial, `[1,1]` head tracking |
| LE Audio | 128 | 1034 | 1035 | 1040 | 1 byte state |
| Dual Connection | 120 | 1030 | 1031 | 1039 | `[support,state]` |
| Auto Volume | 111 | 790 | 791 | 794 | 1 byte state |
| Case Recording | 102 | 792 | 793 | 795 | 1 byte state |
| Bass Enhancement | 112 | 796 | 797 | 798 | 1 byte state |
| Danger Detection | 118 | 520 | 521 | 522 | 1 byte state |
| Maximum Volume Protection | 125 | 523 | 524 | 525 | 1 byte state |
| Strong Voice Boost | 126 | 526 | 527 | 528 | 1 byte state |
| Conversation Awareness | 127 | 529 | 530 | 531 | 1 byte state |
| Leakage Compensation | 124 | 799 | 800 | 801 | 1 byte state |

These opcode mappings are confirmed in the supplied Android APK's SDK code. Physical-device behavior is still model-dependent and should be validated before relying on a new control.

### Fit Test
* **Supported Devices:** Feature ID 117
* **Start:** Opcode 1024 (Payload `[0x01]`). **Stop:** Opcode 1024 (Payload `[0x00]`).
* **Workflow:** The app sends the Start command. It monitors Opcode 1028 (In-Ear Status) to ensure earbuds remain seated. The earbuds calculate seal quality and asynchronously push the result via Opcode 1025.
* **Results Payload:** 2 Bytes `[Left_Result, Right_Result]`.
  * `0x01`: Good Fit (Pass)
  * `0x00` (or other values): Adjust Fit (Fail)

### Gesture Configuration
* **Supported Devices:** Varies by variant configuration.
* **Read:** Opcode 256 / 257 | **Write:** Opcode 258
* **Payload:** 3 Bytes `[Earbud_Index, Gesture_Type_Index, Assigned_Function_Index]`. Left vs Right, Tap vs Long Press, Play/Pause vs Next Track.

## Reverse Engineering Notes
* **Important Discoveries:** The realization that `buds_features.json` is the sole source of truth for device capability discovery completely simplified the assumption that dynamic firmware negotiation was used. UUID parsing handles device matching locally. 
* **Rejected Hypotheses:** Initially hypothesized that Opcode 1/2 feature bitmaps dynamically controlled the UI. Proved false after analyzing `BudsFeatureManager` (C2266c). Also hypothesized a specific "reboot" opcode for Hi-Res audio, but discovered the earbuds handle the Bluetooth drop automatically upon receiving the codec change flag.

## Confidence Levels
* **Packet Framing & CRCs:** CONFIRMED.
* **Feature Gating / buds_features.json:** CONFIRMED. Identical cross-referencing to UI ViewModels.
* **Custom EQ Serialization (173-byte layout):** CONFIRMED. Reversed natively from Little-Endian Java ByteBuffer interactions.
* **ANC:** Off and Transparency commands have been exercised on hardware. The APK maps `[1, 1]` to Adaptive and `[1, 3]` to Noise Cancellation; verify both distinct submodes on the target earbuds.
* **LDAC Reconnection Workflow:** CONFIRMED.

## Open Questions
* **Firmware Updates:** The exact layout of the OTA binary transfer chunk payloads via RFCOMM is not fully mapped for `FirmwareUpgradeData`.
* **Multipoint Dual Connection (Feature 120):** How MAC addresses for a second connected device are routed or displayed natively.
