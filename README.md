# Moto Buds Desktop Utility for Linux

> **⚠️ BRANCH & OS NOTICE:** This `dev` branch hosts active **Linux** updates (unified single-canvas UI, interactive Overview Hub, EQ hardware sync, Developer Mode, and responsive layout improvements) — **these changes will be merged into `main` soon.** If you are looking for the **Windows** version, please switch to the [dev-windows branch](https://github.com/ThisWasAryan/MotoBudsDesktopUtility/tree/dev-windows) for Windows-specific files and build instructions.

An open-source, full-featured desktop utility for configuring and controlling Motorola Moto Buds on Linux. This project reverse-engineers the proprietary Bluetooth RFCOMM communication protocol used by the official Android application and pairs it with a tactile, anodized-hardware skeuomorphic interface built with React, TypeScript, and Electron.

**What's New:** Features a **Unified Single-Canvas Overview Hub** with a live **10-band EQ spectrum visualizer** and instant preset chips, hardware EQ read/sync (`0x0305`), **direct Sound, Preferences, and Ring Left/Right/Both controls**, **unobtrusive Last-Seen Case Battery memory** when earbuds are worn, a **bottom telemetry & Noise Control cycle bar** across sub-menus, **direction-aware GPU-composited menu transitions**, **Developer Mode** live daemon log trace overlay, a **first-connect Bluetooth Device Picker** (with **Auto-Connect on Launch** and manual MAC entry), and dynamic **System Tray integration**.

## THE NEW INTERFACE

<p align="center">
  <a href="https://github.com/user-attachments/assets/9bb69671-8f93-4ddc-b890-df94a379e16b">
    <img src="https://github.com/user-attachments/assets/9bb69671-8f93-4ddc-b890-df94a379e16b" width="1000" alt="Moto Buds Desktop Utility — The New Interactive Overview Hub">
  </a>
</p>

The connected landing hub replaces the split sidebar and top bar with one unified workstation: live Left/Right battery bars (plus non-intrusive *Case last seen* telemetry when worn), a single labeled **Noise Control** rocker (`Off` / `Transparency` / `ANC`), a live **10-band EQ** spectrum visualizer with instant presets, direct toggles for audio modes and preferences, and one-click **Ring Left / Ring Right / Ring Both** controls.

## Feature Gallery

<table>
<tr>
<td align="center" width="50%">
<a href="https://github.com/user-attachments/assets/6b1761aa-e2b7-4081-9717-77d6cc8840d3">
<img src="https://github.com/user-attachments/assets/6b1761aa-e2b7-4081-9717-77d6cc8840d3" width="500" alt="Bluetooth Device Picker">
</a>
<br>
<b>Bluetooth Device Picker</b><br>
Register paired earbuds on first launch, connect Bluetooth inline, refresh scans, or enter a MAC manually.
</td>

<td align="center" width="50%">
<a href="https://github.com/user-attachments/assets/79af22fc-5047-41f3-aff9-e5376273dbef">
<img src="https://github.com/user-attachments/assets/79af22fc-5047-41f3-aff9-e5376273dbef" width="500" alt="Connect Screen">
</a>
<br>
<b>Clean Connect Screen</b><br>
Borderless hardware stage showing registered device status, live connection logs, and device re-registration.
</td>
</tr>

<tr>
<td align="center" width="50%">
<a href="https://github.com/user-attachments/assets/4fd9bc7c-ae96-4cf2-8141-0f91dfcec2b2">
<img src="https://github.com/user-attachments/assets/4fd9bc7c-ae96-4cf2-8141-0f91dfcec2b2" width="500" alt="Sound Settings">
</a>
<br>
<b>Sound &amp; Codec Control</b><br>
Hi-Res LDAC, Game Mode, Volume Boost, and bottom battery + click-to-cycle Noise Control bar.
</td>

<td align="center" width="50%">
<a href="https://github.com/user-attachments/assets/37e7c8bc-c376-4502-bce5-a722296a08ce">
<img src="https://github.com/user-attachments/assets/37e7c8bc-c376-4502-bce5-a722296a08ce" width="500" alt="10-Band Equalizer">
</a>
<br>
<b>Studio 10-Band Equalizer</b><br>
Fine-tune 10 bands (32 Hz–16 kHz) with hardware faders, Bass/Treble macros, presets, and on-device EQ sync.
</td>
</tr>

<tr>
<td align="center" width="50%">
<a href="https://github.com/user-attachments/assets/4852b44d-fe70-4beb-912b-1a48f90d2523">
<img src="https://github.com/user-attachments/assets/4852b44d-fe70-4beb-912b-1a48f90d2523" width="500" alt="Touch Gestures">
</a>
<br>
<b>Gesture Configuration</b><br>
Customize Double Tap, Triple Tap, and Press &amp; Hold actions independently for Left and Right earbuds.
</td>

<td align="center" width="50%">
<a href="https://github.com/user-attachments/assets/d291c544-5a87-4cd3-b6c5-adddf79a91ce">
<img src="https://github.com/user-attachments/assets/d291c544-5a87-4cd3-b6c5-adddf79a91ce" width="500" alt="Ear Tip Fit Test">
</a>
<br>
<b>Ear Tip Fit Test</b><br>
Run an acoustic seal check with independent Left and Right earbud diagnostics.
</td>
</tr>

<tr>
<td align="center" width="50%">
<a href="https://github.com/user-attachments/assets/3dfb9f60-abf6-4bf1-bb7b-beb52edcdcdf">
<img src="https://github.com/user-attachments/assets/3dfb9f60-abf6-4bf1-bb7b-beb52edcdcdf" width="500" alt="Find My Device">
</a>
<br>
<b>Find My Device</b><br>
Ring Left, Right, or Both earbuds with in-ear hearing safety confirmation prompts.
</td>

<td align="center" width="50%">
<a href="https://github.com/user-attachments/assets/0656cdd1-0c9d-4d00-99ea-11b3d176e4e9">
<img src="https://github.com/user-attachments/assets/0656cdd1-0c9d-4d00-99ea-11b3d176e4e9" width="500" alt="Preferences and Developer Mode Log Trace">
</a>
<br>
<b>Preferences &amp; Developer Mode</b><br>
Configure In-Ear Detection, System Tray, Auto-Connect, MAC re-registration, and the live bottom-right Log Trace overlay.
</td>
</tr>
</table>

## Hardware Verification (Moto Buds Base Model)

All protocol reverse-engineering, binary packet framing, and feature workflows are tested and verified on physical **Moto Buds Bass / Moto Buds (Base Model)** hardware on native Linux.

The following functionalities are confirmed working:
* **Unified Overview Hub & Directional Navigation**: Single-canvas workstation layout without redundant sidebars or top bars — featuring immediate controls for Noise Control, 10-band EQ presets, Audio modes, Preferences, Touch Gestures, Fit Test, and Find My Device (`Ring Left` / `Ring Right` / `Ring Both`), with subtle `< Back` history navigation and persistent bottom battery + Noise Control cycle status across sub-views.
* **Bluetooth Device Picker & Persistent MAC Registration**: Zero hardcoded MAC addresses — on first launch, choose your earbuds from paired Bluetooth devices (with inline **Connect Bluetooth**, **Refresh**, and **Or enter MAC address manually** fallback), re-register anytime under **More → Re-register MAC ID**, or enable **Auto-Connect on Launch**.
* **Single-Instance & Lifecycle Hardening**: Prevents duplicate background copies by restoring the existing instance on relaunch, cleans up failed/timed-out daemons so retries start cleanly, and warns clearly when multipoint connections occupy the RFCOMM channel.
* **Gestures Control (Advanced)**: Independent Double Tap, Triple Tap, and Press & Hold bindings per earbud via opcode `0x0100`/`0x0102` with native AVRCP bridging via `mpris-proxy` so touch taps control global desktop media playback seamlessly.
* **Trust Protocol Integration**: Automatically runs `bluetoothctl trust <MAC>` so touch gestures and in-ear detection work without manual CLI intervention.
* **10-Band Custom Equalizer & Hardware Sync**: Reads existing hardware EQ settings via opcode `0x0305` on connect and writes 173-byte IEEE-754 float32 payloads (`0x0306`) with matching preset detection (`Flat`, `Bass Boost`, `Brilliant Treble`, `Classical`, `Electronic`, `Acoustic`, `Vocal`, and `Custom EQ` with Bass/Treble macros).
* **Hi-Res Audio (LDAC) Negotiation**: Enables LDAC (`0x030D`), survives the intentional Bluetooth reset triggered by the earbuds during codec renegotiation, cycles the OS Bluetooth link cleanly for PipeWire A2DP negotiation, and enforces mutual exclusivity with Game Mode via confirmation dialogs.
* **System Tray Integration**: Displays Left/Right/Case battery in the tooltip, dynamically rebuilds the Linux menu without D-Bus height/scrollbar artifacts, guards Noise Control when both buds aren't in ear, shows `Open` only when minimized to tray, and supports quick Connect/Disconnect.
* **In-Ear Detection & Notifications**: Detects physical Left/Right ear placement (`0x0404`), reflects live in-ear status beside battery cards, gates Noise Control and Fit Test safely, and syncs global In-Ear pause preference (`0x0402`/`0x0403`).
* **Fit Test Diagnostics**: Tracks test start (`0x0400`) and parses independent Left/Right seal quality results (`0x0401`) while surfacing the latest status directly on the Overview card.
* **Find My Device**: Independently ring **Left**, **Right**, or **Both** earbuds (`0x0405`) from either the Overview or the Find My Device screen, guarded by modal safety warnings whenever either earbud is detected inside the ear.
* **Battery & Last-Seen Case Telemetry**:
  * Independent Left and Right earbud percentages (`0x0005` / `0x0009` / `0x000B`) with in-case charging and in-ear icons.
  * Live Case percentage while at least one earbud is inside the case.
  * Because Moto Buds firmware returns sentinel `0xFF` (`127`, unavailable) for the case once both buds leave the case, the app persists your **Case last seen** percentage and timestamp unobtrusively until an earbud returns to the case.
* **Developer Mode Live Log Trace**: Toggle **More → Developer Mode** to inspect live daemon logs, handshake frames, and incoming PDU hex traces in a dismissible bottom-right overlay while connected.

*Note: Spatial Audio is dynamically surfaced in Preferences only when connected to a Moto Buds+ (`XT2441-1`).*

## Packaging & Installation

We strictly keep the repository limited to source files and build scripts; runtime packaging pulls Python backend scripts and system dependencies cleanly during distribution builds.

Pre-built standalone installers for **Debian/Ubuntu-based systems** (`.deb`) and **universal Linux** (`.AppImage`) are published on the **[Releases](https://github.com/ThisWasAryan/MotoBudsDesktopUtility/releases)** page. The `.deb` package declares `python3` and `bluez` dependencies so RFCOMM communication and `mpris-proxy` gesture bridging work out of the box.

> **⚠️ Connection Warning:** Ensure your earbuds are connected via your OS Bluetooth manager before clicking **Connect** (or use the in-app **Connect Bluetooth** button in the Device Picker). If multipoint connects your earbuds to two hosts simultaneously and blocks RFCOMM, disconnect the other device first and retry.

> **🖥️ Windows Version:** The Windows codebase is maintained separately on the **[dev-windows branch](https://github.com/ThisWasAryan/MotoBudsDesktopUtility/tree/dev-windows)** with Windows `.exe` / portable artifacts available in **[Releases](https://github.com/ThisWasAryan/MotoBudsDesktopUtility/releases)**.

## Architecture: How It Works

The application maintains strict decoupling between hardware protocol I/O and the reactive frontend:

### 1. Initialization, Picker & State Sync
1. On first launch, `electron/main.ts` scans paired Bluetooth devices (`bluetoothctl devices` / `Connected`) for the **Device Picker** and persists your selection (`registered-device.json`) in Electron's `userData`.
2. Subsequent launches show the clean **Connect** screen for your registered device (or trigger automatically when **Auto-Connect on Launch** is enabled and the buds are connected).
3. Starting a session invokes `start-daemon` over IPC, spawns `backend/moto_control.py --daemon --json --mac <MAC>`, trusts the device via `bluetoothctl trust`, and opens Classic Bluetooth **RFCOMM Port 16**.
4. After completing the handshake (`0x0000`, `0x000B`, `0x0010`) and launching `mpris-proxy`, the Python daemon emits `{"type": "status", "status": "connected"}`.
5. React requests a full state sync (`info`, `sync`, `battery`), reading hardware metadata (`0x0004`), Battery (`0x0005`), ANC (`0x0200`), Hi-Res (`0x030C`), Game Mode (`0x030E`), In-Ear feature (`0x0402`), Gestures (`0x0100`), and Custom EQ (`0x0305`), then transitions straight to the **Overview Hub**.

### 2. Event-Driven Command Loop
1. User interactions (e.g., clicking ANC, switching an EQ preset chip, or toggling Volume Boost) send structured commands through `window.api.motoCommand(...)` in `electron/preload.ts`.
2. Hardware-backed controls wait for asynchronous earbud broadcast PDUs rather than faking optimistic state *(with In-Ear feature toggle `1027` as the documented firmware exception)*.
3. `electron/main.ts` forwards commands to the Python daemon's `stdin`, which frames `HEAD...TAIL` packets with Little-Endian lengths and CRC32 checksums onto the RFCOMM socket.
4. Asynchronous packets read by the daemon's socket loop stream back as JSON events into `useDeviceStore.ts` (`updateStateFromPdu`), reactively updating the UI, `lastCaseBattery` cache, and system tray.

## Documentation

* **[PROTOCOL.md](PROTOCOL.md)**: In-depth reference for the reverse-engineered Moto Buds framing (`HEAD...TAIL`), CRC32 calculation, opcodes, and binary payloads.
* **[INTERFACE.md](INTERFACE.md)**: Architectural contract between the Python RFCOMM daemon, Electron IPC layer, and Zustand store (`useDeviceStore.ts`).
* [A Demonstration/Tutorial Video for v2](https://youtu.be/_nepY64ECYo) *(recorded on v2 UI)*

## Development & Building

### Prerequisites & Setup
1. Pair your Moto Buds via your Linux Bluetooth manager (or select them from the in-app **Bluetooth Device Picker** on first launch).
2. Install Node dependencies:
   ```bash
   npm install
   ```
3. `backend/moto_control.py` uses only Python 3 standard library modules (`socket`, `struct`, `binascii`, `subprocess`, `json`). Ensure `python3` is installed (`sudo apt install python3 bluez`); optionally create a `.venv` (automatically preferred in dev mode):
   ```bash
   python3 -m venv .venv
   ```

### Start in Development
```bash
npm run dev
```

### Lint, Type-Check & Production Build
```bash
npm run lint
npm run build
```

### Package Standalone Installers
```bash
npm run dist:linux
```

## Automated Testing

A local mock RFCOMM/TCP server (`backend/mock_earbuds.py`) simulates the Moto Buds PDU protocol so the Python backend integration suite runs cleanly without physical earbuds:

```bash
npm test
```

## Troubleshooting

**My device doesn't appear in the Device Picker or shows as "Not connected".**
Pair and connect your earbuds in your OS Bluetooth settings (`bluetoothctl connect <MAC>`) and click **Refresh**, or click **Connect Bluetooth** next to a paired entry. You can also click **Or enter MAC address manually** at the bottom of the picker, or change devices anytime via **Preferences → More → Re-register MAC ID**.

**Connection failed ("you might be connected to two devices at once").**
If multipoint keeps an active control connection open on another device (like your phone), disconnect the earbuds from that device first and click **Connect** again.

**Override the registered MAC from the command line:**
```bash
MOTO_BUDS_MAC=AA:BB:CC:DD:EE:FF npm run dev
```
