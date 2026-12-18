# Architecture

## Runtime map

```text
React renderer
  ├─ Overview and detail components
  ├─ Zustand device store
  └─ preload bridge (window.api)
       └─ Electron main process / IPC
            └─ Python RFCOMM daemon
                 └─ Motorola earbuds
```

### Renderer

- `src/App.tsx` owns connection screens, daemon lifecycle, IPC event ingestion, and connected view selection.
- `src/components/OverviewPanel.tsx` is the connected dashboard; focused components implement deeper views.
- `src/store/useDeviceStore.ts` holds live device state, model/profile selection, and UI preferences. Components should use store actions instead of reaching into IPC directly, except where a focused workflow has not yet been wrapped as an action.
- `src/deviceModels.ts` maps model IDs and marketing names to `assets/buds_features.json`.
- `src/protocol.ts` contains renderer-side PDU parsing helpers used for diagnostics and sample data.

### Electron

- `electron/main.ts` creates the window/tray, enumerates paired devices, persists the registered device, and starts/stops the backend daemon.
- `electron/preload.ts` exposes a narrow IPC API to the renderer through `contextBridge`.
- `electron/device_manager.ts` contains the alternate BLE/device manager path. The active Windows desktop flow in this branch uses Python RFCOMM; do not assume the BLE path has equivalent behavior.
- `electron/protocol.ts` contains TypeScript framing/parser code used by the Electron-side path.

### Python backend

- `backend/moto_control.py` owns RFCOMM connection setup, PDU framing, startup handshake, command dispatch, and the line-based daemon protocol.
- The renderer sends JSON commands through Electron IPC. The main process writes one JSON object per line to the daemon's stdin. The daemon emits JSON events on stdout; Electron forwards them back to the renderer.
- In daemon mode, the Python listener thread handles commands while the main thread reads asynchronous socket events. Avoid synchronous command reads in the daemon listener because they race the event loop.
- `backend/diagnostics.py` contains diagnostic helpers. `backend/mock_earbuds.py` and `backend/test_integration.py` support local protocol development; inspect their command-line options before use.

## Connection lifecycle

1. The user selects a paired device. Electron persists its MAC and RFCOMM service UUID.
2. Electron starts `backend/moto_control.py --daemon --json` and passes the selected device details.
3. The backend opens the RFCOMM service and performs the startup handshake.
4. The app requests device information and a state sync. Incoming framed PDUs update the Zustand store.
5. User actions flow through IPC and the daemon to the device. Device replies/notifications update state; many controls are not optimistically updated.
6. Disconnect stops the daemon and clears live device state.

## State and protocol conventions

- Keep transport, packet framing, device state, and presentation concerns separate.
- Feature-gate controls from the selected model profile. Unknown or missing profile data should not silently inherit another model's capability list.
- Preserve all command payload bytes. ANC's submode byte, for example, distinguishes Adaptive from standard cancellation.
- Parse responses and notifications as device-reported state. Do not infer successful hardware changes solely from an IPC call returning success.
- Update `INTERFACE.md`, `PROTOCOL.md`, `docs/FEATURES.md`, and `CHANGELOG.md` when changing UI state or command behavior.

## Key files

| Area | Files |
| --- | --- |
| App entry and UI state | `src/App.tsx`, `src/store/useDeviceStore.ts` |
| Dashboard and views | `src/components/OverviewPanel.tsx`, other `src/components/*.tsx` |
| Profiles | `assets/buds_features.json`, `src/deviceModels.ts` |
| Electron boundary | `electron/main.ts`, `electron/preload.ts` |
| RFCOMM/protocol | `backend/moto_control.py`, `PROTOCOL.md` |
| APK research | `apk/README.md`, `apk/decompiled/README.md` |
