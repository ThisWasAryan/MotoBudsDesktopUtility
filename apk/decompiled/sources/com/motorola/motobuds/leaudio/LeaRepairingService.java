package com.motorola.motobuds.leaudio;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.IBinder;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.IntentCompat;
import com.motorola.mobiledesktop.core.IMotoDesktopManager;
import com.motorola.motobuds.common.BluetoothUtils;
import com.motorola.motobuds.common.Logger;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/leaudio/LeaRepairingService;", "Landroid/app/Service;", "<init>", "()V", "Companion", "LeAudioReciever", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
public final class LeaRepairingService extends Hilt_LeaRepairingService {
    public LeAudioManager i;
    public BluetoothUtils j;
    public String k;
    public String l;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/leaudio/LeaRepairingService$Companion;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/leaudio/LeaRepairingService$LeAudioReciever;", "Landroid/content/BroadcastReceiver;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public final class LeAudioReciever extends BroadcastReceiver {
        public LeAudioReciever() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            BluetoothDevice bluetoothDevice;
            if (intent == null || (bluetoothDevice = (BluetoothDevice) IntentCompat.a(intent, "android.bluetooth.device.extra.DEVICE", BluetoothDevice.class)) == null) {
                return;
            }
            int intExtra = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", -1);
            String action = intent.getAction();
            if (action != null) {
                LeaRepairingService leaRepairingService = LeaRepairingService.this;
                switch (action) {
                    case "android.bluetooth.adapter.action.DISCOVERY_FINISHED":
                        BluetoothUtils bluetoothUtilsA = leaRepairingService.a();
                        String str = leaRepairingService.k;
                        String str2 = leaRepairingService.l;
                        if (BluetoothUtils.i(bluetoothUtilsA.b(str)) && BluetoothUtils.i(bluetoothUtilsA.b(str2))) {
                            BluetoothUtils bluetoothUtilsA2 = leaRepairingService.a();
                            boolean z = Logger.a;
                            Log.d(Logger.Companion.a(), "stopping discovery");
                            BluetoothAdapter adapter = bluetoothUtilsA2.e.getAdapter();
                            if (adapter != null) {
                                adapter.cancelDiscovery();
                                return;
                            }
                            return;
                        }
                        BluetoothUtils bluetoothUtilsA3 = leaRepairingService.a();
                        boolean z2 = Logger.a;
                        Log.d(Logger.Companion.a(), "starting discovery");
                        BluetoothAdapter adapter2 = bluetoothUtilsA3.e.getAdapter();
                        if (adapter2 != null) {
                            adapter2.startDiscovery();
                            return;
                        }
                        return;
                    case "android.bluetooth.device.action.PAIRING_REQUEST":
                        String address = bluetoothDevice.getAddress();
                        address.getClass();
                        if (CollectionsKt.H(leaRepairingService.k, leaRepairingService.l).contains(address)) {
                            boolean z3 = Logger.a;
                            Log.d(Logger.Companion.a(), "recieved pairing request for " + bluetoothDevice.getAddress() + " accepting it");
                            if (leaRepairingService.i == null) {
                                Intrinsics.f("mLeAudioManager");
                                throw null;
                            }
                            IMotoDesktopManager iMotoDesktopManager = LeAudioManager.a;
                            if (iMotoDesktopManager != null) {
                                iMotoDesktopManager.F4(bluetoothDevice);
                            }
                            abortBroadcast();
                            return;
                        }
                        return;
                    case "android.bluetooth.device.action.FOUND":
                        String address2 = bluetoothDevice.getAddress();
                        address2.getClass();
                        if (CollectionsKt.H(leaRepairingService.k, leaRepairingService.l).contains(address2)) {
                            boolean z4 = Logger.a;
                            Log.d(Logger.Companion.a(), bluetoothDevice.getAddress() + " sending pairing request");
                            if (leaRepairingService.i != null) {
                                LeAudioManager.a(bluetoothDevice);
                                return;
                            } else {
                                Intrinsics.f("mLeAudioManager");
                                throw null;
                            }
                        }
                        return;
                    case "android.bluetooth.device.action.BOND_STATE_CHANGED":
                        BluetoothUtils bluetoothUtilsA4 = leaRepairingService.a();
                        String str3 = leaRepairingService.k;
                        String str4 = leaRepairingService.l;
                        if (BluetoothUtils.i(bluetoothUtilsA4.b(str3)) && BluetoothUtils.i(bluetoothUtilsA4.b(str4))) {
                            leaRepairingService.stopSelf();
                            boolean z5 = Logger.a;
                            Log.d(Logger.Companion.a(), "Both devices are bonded");
                        } else {
                            leaRepairingService.a();
                            if (BluetoothUtils.i(leaRepairingService.a().b(leaRepairingService.k))) {
                                if (leaRepairingService.i == null) {
                                    Intrinsics.f("mLeAudioManager");
                                    throw null;
                                }
                                LeAudioManager.a(leaRepairingService.a().b(leaRepairingService.l));
                            }
                        }
                        boolean z6 = Logger.a;
                        String strA = Logger.Companion.a();
                        String address3 = bluetoothDevice.getAddress();
                        leaRepairingService.a();
                        Log.d(strA, "device bond state changed device " + address3 + " isBonded " + BluetoothUtils.i(bluetoothDevice) + " current bondState" + intExtra);
                        return;
                    default:
                        return;
                }
            }
        }
    }

    public final BluetoothUtils a() {
        BluetoothUtils bluetoothUtils = this.j;
        if (bluetoothUtils != null) {
            return bluetoothUtils;
        }
        Intrinsics.f("mBluetoothUtils");
        throw null;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "onDestory called");
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        if (intent != null) {
            this.k = intent.getStringExtra("primaryMac");
            this.l = intent.getStringExtra("secondaryMac");
            LeAudioReciever leAudioReciever = new LeAudioReciever();
            registerReceiver(leAudioReciever, new IntentFilter("android.bluetooth.device.action.BOND_STATE_CHANGED"));
            registerReceiver(leAudioReciever, new IntentFilter("android.bluetooth.device.action.FOUND"));
            registerReceiver(leAudioReciever, new IntentFilter("android.bluetooth.adapter.action.DISCOVERY_FINISHED"));
            registerReceiver(leAudioReciever, new IntentFilter("android.bluetooth.device.action.PAIRING_REQUEST"));
            BluetoothUtils bluetoothUtilsA = a();
            boolean z = Logger.a;
            Log.d(Logger.Companion.a(), "starting discovery");
            BluetoothAdapter adapter = bluetoothUtilsA.e.getAdapter();
            if (adapter != null) {
                adapter.startDiscovery();
            }
        }
        return super.onStartCommand(intent, i, i2);
    }
}
