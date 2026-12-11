# Moto Buds Desktop Utility for Linux 

> **⚠️ OS NOTICE:** This `main` branch is strictly for the native **Linux** version of the Moto Buds Desktop Utility. If you are looking for the **Windows** version, please switch to the [dev-windows branch](https://github.com/ThisWasAryan/MotoBudsDesktopUtility/tree/dev-windows) for Windows-specific Files and build instructions.

An open-source, fully-featured desktop utility for configuring and controlling Motorola Moto Buds on Linux. This project successfully reverse-engineers the proprietary Bluetooth RFCOMM communication protocol used by the official Android application and implements a beautiful, premium skeuomorphic desktop user interface using React and Electron.

**What's New:** Features a persistent **System Tray** with smart Connect/Disconnect and in-ear-aware Noise Control, a **first-connect Bluetooth Device Picker** (with persistent MAC registration, manual MAC entry, and **Auto-Connect on Launch**), a refined **anodized hardware skeuomorphic UI**, daemon-level LDAC adapter bouncing, and single-instance background restore. **Every single feature has been rigorously tested on native Linux!**

## 🚀 System Tray Integration

MotoBudsController includes full system tray integration that lets the app stay running in the background when minimized to tray. Users can check battery levels, switch noise control modes (when both earbuds are inserted), connect or disconnect, and reopen the window when minimized.

### Background Operation Setting

<img width="719" height="64" alt="SystemTraySettings" src="https://github.com/user-attachments/assets/dd92a7c8-d561-44f5-b5ae-36e5e35eb88b" />

Enable background operation by allowing the application to minimize to the system tray when closed.

### Tray Features

<table>
<tr>
<td align="center" valign="top" width="50%">
  <b>Battery Monitoring</b>
<img width="480" height="132" alt="TrayHoverCROPPED" src="https://github.com/user-attachments/assets/ad003afa-3a5f-4812-962c-e0f5988d0220" />
  Hover over the tray icon to instantly view earbud battery levels.
<img width="480" height="132" alt="TrayHover+BatCaseCROPPED" src="https://github.com/user-attachments/assets/272d2f41-4cf7-44d6-99db-642f2c918298" />
 When the earbuds are placed in the charging case, case battery information is automatically displayed as well.
</td>
<td align="center" valign="top" width="50%">
<img width="504" height="293" alt="TrayOPENCROPPED" src="https://github.com/user-attachments/assets/0194e664-6d4b-43a9-8cac-4238ae009035" />
<br><b>Quick Controls</b><br>
Connect or disconnect, toggle noise control (when both earbuds are inserted), open the app while minimized, or quit directly from the tray menu.
</td>
</tr>
</table>

## Application Preview

<p align="center">
  <a href="https://github.com/user-attachments/assets/c91bd90a-ad84-4424-b291-0094ab8f8575">
    <img src="https://github.com/user-attachments/assets/c91bd90a-ad84-4424-b291-0094ab8f8575" width="1000" alt="MotoBudsController Overview">
  </a>
</p>

## Feature Gallery

<table>
<tr>
<td align="center">
<a href="https://github.com/user-attachments/assets/4641ca38-0e72-49fe-8482-e9030fc11150">
<img src="https://github.com/user-attachments/assets/4641ca38-0e72-49fe-8482-e9030fc11150" width="500" alt="Sound">
</a>
<br>
<b>Sound Control</b><br>
ANC, Transparency, and audio settings.
</td>

<td align="center">
<a href="https://github.com/user-attachments/assets/783bdad1-f3bb-4d96-a394-57e9f838a617">
<img src="https://github.com/user-attachments/assets/783bdad1-f3bb-4d96-a394-57e9f838a617" width="500" alt="Equalizer">
</a>
<br>
<b>Equalizer</b><br>
Fine tune your listening experience.
</td>
</tr>

<tr>
<td align="center">
<a href="https://github.com/user-attachments/assets/de3287be-f407-49ac-9bdf-9a762c485148">
<img src="https://github.com/user-attachments/assets/de3287be-f407-49ac-9bdf-9a762c485148" width="500" alt="Gestures">
</a>
<br>
<b>Gesture Configuration</b><br>
Customize earbud touch controls.
</td>

<td align="center">
<a href="https://github.com/user-attachments/assets/a5d800f5-2d7e-4e8b-b83f-4864ee51b0de">
<img src="https://github.com/user-attachments/assets/a5d800f5-2d7e-4e8b-b83f-4864ee51b0de" width="500" alt="Find My Device">
</a>
<br>
<b>Find My Device</b><br>
Locate misplaced earbuds.
</td>
</tr>

<tr>
<td align="center">
<a href="https://github.com/user-attachments/assets/2e892da0-3b1f-4a66-897f-6e4e0611e448">
<img src="https://github.com/user-attachments/assets/2e892da0-3b1f-4a66-897f-6e4e0611e448" width="500" alt="Fit Test">
</a>
<br>
<b>Ear Tip Fit Test</b><br>
Verify fit and seal quality.
</td>

<td align="center">
<a href="https://github.com/user-attachments/assets/9536afb7-6fbf-4a41-ace9-febcbf599023">
<img src="https://github.com/user-attachments/assets/9536afb7-6fbf-4a41-ace9-febcbf599023" width="500" alt="More">
</a>
<br>
<b>Additional Settings</b><br>
Advanced options and device information.
</td>
</tr>
</table>

## Hardware Verification (Moto Buds Base Model)

All current protocol reverse-engineering, payload cryptography, and feature implementations have been strictly tested and verified on the **Moto Buds (Base Model)**. 

The following functionalities are confirmed to be **100% working**:
* **Bluetooth Device Picker & MAC Registration**: No hardcoded MAC addresses — on first launch, pick your earbuds from paired Bluetooth devices (with inline **Connect Bluetooth**, **Refresh**, and a subtle manual MAC entry fallback), switch anytime via **Re-register MAC ID** in **More**, or optionally enable **Auto-Connect on Launch**.
* **Single-Instance & Lifecycle Hardening**: Prevents duplicate background instances by restoring the running window instead of opening a second copy, cleanly tears down failed daemon tasks for immediate retries, and warns when multipoint/two-device connections block RFCOMM.
* **Gestures Control (Advanced)**: Highly customizable tap settings (Double Tap, Triple Tap, Press & Hold with distinct icons) for each earbud independently. This desktop app securely injects opcode `0x0100` and offers *more granular customization* than the official Motorola mobile app. We have implemented native AVRCP bridging via `mpris-proxy`, ensuring your taps accurately pause, play, and skip media globally across your Linux desktop.
* **Trust Protocol Integration**: We have implemented a native D-Bus command sequence that makes the Linux host device automatically trust the earbuds. This ensures that tap gestures and in-ear detection function flawlessly without manual Bluetooth pairing intervention or trust command-line hacking.
* **Custom 10-Band Equalizer (With Presets)**: A full implementation of the `0x0306` equalizer protocol. Uses a custom 173-byte payload to offer precise floating-point gain control across 10 frequency bands. You can seamlessly switch between pre-configured custom presets (Flat, Bass Boost, Treble Boost, etc.) or dial in your own Custom EQ.
* **Hi-Res Audio (LDAC) Negotiation**: Successfully implemented codec negotiation directly from the desktop client, entirely replicating the functionality that was previously restricted to the Android app. Our backend gracefully survives the deliberate Bluetooth protocol disconnect triggered by the earbuds, and forcefully re-routes the Linux PipeWire A2DP stack to accept the new LDAC sample rates. Handles mutual exclusivity with Game Mode out of the box.
* **System Tray Integration**: Quickly view battery levels, toggle Noise Control (guarded by in-ear detection), connect/disconnect, and restore the minimized app directly from your Linux system tray/panel without cluttering your workspace.
* **In-Ear Detection**: Accurately detects whether the earphones are physically inside the ear and seamlessly auto-pauses/resumes system media.
* **Fit Test (Improved Diagnostics)**: Accurately tests the seal quality and provides distinct, independent pass/fail results for the left and right earbuds using dedicated visual indicators. It utilizes a state machine to track the `1024` and `1025` response codes from the earbuds during the diagnostic sweep.
* **Find My Device**: Individually ring your left or right misplaced earbuds with safety checks (prevents ringing if the earbud is physically detected inside your ear to prevent hearing damage).
* **Connection State Machine**: A seamless background state machine provides visual feedback (loading spinners, connection checks, dropped statuses) while the earbuds momentarily disconnect to renegotiate codecs or drop connections. The UI instantly reflects the daemon's internal RFCOMM socket state.
* **Active Noise Cancellation (ANC)**: Verified working across all states (Off, Transparency, Active Noise Cancellation).
* **Game Mode**: Verified working via latency reduction opcodes. Automatically handles mutual exclusivity with Hi-Res Audio via custom UI dialogs.
* **Volume Booster**: Verified working.
* **Battery & Charging Telemetry**: 
  * Granular battery reporting for individual earbuds (Left/Right).
  * Accurate Case battery reporting (even when only one earbud is inside the case).
  * Real-time charging tracking. Earbuds show a charging indicator when placed inside the case, and the case accurately reports its own charging status when plugged in.

*Note: Spatial Audio is partially supported and dynamically surfaces only when the connected device is a Moto Buds+.*


## Packaging & Installation

We strictly maintain our repository to only contain raw source code. All runtime dependencies, including the Python daemon components and Bluetooth bridging utilities, are automatically resolved during packaging.

Pre-packaged standalone binaries for **Debian-based systems** (`.deb`) and **other Linux distributions** (`.AppImage`) are available in the **Releases** section of this repository. The `.deb` package specifically declares dependencies on `python3` and `bluez` to ensure `mpris-proxy` is available on your system for media gestures.

> **⚠️ Connection Warning:** Please ensure your earbuds are natively connected to your OS via your Bluetooth manager **before** pressing the "Connect" button on the first screen. If you connect them *after* reaching the connection screen, you may experience slight connectivity issues. If this happens, simply disconnect and reconnect the earbuds from your OS Bluetooth manager.

> **🖥️ Windows Version:** The Windows codebase is maintained on a separate branch. Windows setup executables and portable `.exe` binaries are provided directly in the **[Releases](https://github.com/ThisWasAryan/MotoBudsDesktopUtility/releases)** panel. Please visit the **[dev-windows branch](https://github.com/ThisWasAryan/MotoBudsDesktopUtility/tree/dev-windows)** to view the Windows-specific source code and build instructions.

## Architecture: How It Works

This application consists of two completely decoupled components: a lightweight Python background daemon that speaks natively to the earbuds over RFCOMM, and a gorgeous React/Electron frontend that gives you visual control.

Here is exactly what happens under the hood when you use the app:

### 1. Daemon Initialization & State Synchronization
1. On first launch, the app opens the **Bluetooth Device Picker** so you can select your earbuds (or enter a MAC address manually) and saves the registered device in Electron's `userData`.
2. On subsequent launches, it opens on the Connect screen for your registered device (or connects automatically if **Auto-Connect on Launch** is enabled and the earbuds are connected over Bluetooth).
3. When you click **Connect** (or when Auto-Connect triggers), the React app sends a `start-daemon` IPC call to Electron's main process.
4. Electron uses Node's `child_process.spawn()` to boot `backend/moto_control.py --daemon --json --mac <MAC>`.
5. The Python daemon opens a Classic Bluetooth RFCOMM socket (Port 16) directly to your earbuds and negotiates the initialization handshake.
6. Upon establishing a successful connection, the Python daemon fires up `mpris-proxy` in the background to handle AVRCP gesture bridging, and prints `{"type": "status", "status": "connected"}` to its standard output.
7. Electron forwards this status to the React app, and the UI transitions directly to the **Sound** panel alongside the left hardware console.
8. The React app immediately requests a full state synchronization (`info`, `sync`, `battery`), fetching Hardware Info, Battery, ANC, Hi-Res, Game Mode, In-Ear, and Gesture states.

### 2. Event-Driven IPC Command Execution
1. You click a control, such as the "ANC" toggle, on the Main Dashboard.
2. The React UI **does not** optimistically change the slider position. Instead, it fires an IPC command: `window.api.motoCommand({ op: 'anc', mode: 1 })`. *(Note: The sole exception to this rule is the In-Ear Detection toggle, which is optimistically updated locally because the earbuds' firmware does not emit an asynchronous confirmation packet for opcode `1027`.)*
3. Electron receives this command and pipes it into the `stdin` (Standard Input) of the running Python daemon.
4. The Python daemon reads the input, formats the proprietary Protocol Data Unit (PDU) packet, appends a dynamically calculated CRC32 checksum, and writes it to the Bluetooth RFCOMM socket.
5. The earbuds receive the packet, physically enable Active Noise Cancellation, and immediately broadcast a confirmation PDU packet back to the host.
6. The Python daemon's asynchronous polling loop reads the raw hex response from the socket and prints it as a JSON event to `stdout`.
7. Electron captures the `stdout`, pipes it back to React, and the Zustand state manager (`useDeviceStore.ts`) parses the packet.
8. The Zustand state updates `ancMode` to `1`, which triggers React to re-render the Dashboard, finally updating the ANC segment in the UI.

*This entire round-trip takes milliseconds. Because the UI only updates upon guaranteed hardware broadcast, the interface represents the absolute physical truth of the earbuds.*

## Documentation

* **[PROTOCOL.md](PROTOCOL.md)**: A complete, in-depth breakdown of the proprietary reverse-engineered Bluetooth protocol, opcodes, CRC32 algorithms, and payload structures.
* **[INTERFACE.md](INTERFACE.md)**: Documentation on the decoupling between the React frontend and the Python backend, explaining the state management system for developers or AI agents wanting to completely redesign the UI.
* [A Demonstration/Tutorial Video for v2](https://youtu.be/_nepY64ECYo) *(last updated on 12/06/2026)*

## Development & Building

If you wish to build the application from source or contribute to the project:

### Prerequisites & Setup
1. Pair your Moto Buds to your Linux machine via standard OS Bluetooth settings. On first launch, pick your device in the in-app **Bluetooth Device Picker** (or use **Or enter MAC address manually**) to register its MAC address.
2. Install the necessary Node modules for the Electron frontend:
   ```bash
   npm install
   ```
3. The Python backend scripts rely purely on standard libraries (`socket`, `struct`, `binascii`, `subprocess`, `json`), so no external `pip` packages are necessary. Python 3 must be on your `PATH` (`python3`); optionally create a `.venv`, which the dev build prefers when present:
   ```bash
   python3 -m venv .venv
   ```

### Start the Application
Simply run:
```bash
npm run dev
```

### Build Distributions
To compile the standalone binaries yourself:
```bash
npm run dist:linux
```

## Automated Testing

To ensure the SPP parser logic is robust and doesn't drop asynchronous packets, we have a mock local test server that mimics the exact Moto Buds PDU flow. You can run the full automated integration test without your earbuds being physically present:

```bash
npm test
```

## Troubleshooting

**My device doesn't appear in the Device Picker or shows as "Not connected".**
Pair and connect the earbuds in your OS Bluetooth settings (`bluetoothctl connect <MAC>`) and click **Refresh**, or click **Connect Bluetooth** directly next to a paired device. You can also click **Or enter MAC address manually** at the bottom of the picker, or switch devices later under **More → Re-register MAC ID**.

**Connection failed ("you might be connected to two devices at once").**
If your earbuds are actively connected to another device (such as your phone via multipoint), disconnect them from the other device and click **Connect** again.

**Override the registered MAC from the command line:**
```bash
MOTO_BUDS_MAC=AA:BB:CC:DD:EE:FF npm run dev
```
