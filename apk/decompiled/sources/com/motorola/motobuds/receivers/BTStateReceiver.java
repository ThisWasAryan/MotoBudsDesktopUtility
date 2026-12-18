package com.motorola.motobuds.receivers;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.buds.core.utils.PermissionUtils;
import com.motorola.motobuds.MotoBudsConnectivityManager;
import com.motorola.motobuds.common.BluetoothUtils;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.dolby.dolbytuningprovider.DolbyTuningController;
import com.motorola.motobuds.metrics.MetricsUtils;
import com.motorola.motobuds.widget.WidgetUtil;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/motobuds/receivers/BTStateReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
public final class BTStateReceiver extends Hilt_BTStateReceiver {
    public BluetoothUtils c;
    public DolbyTuningController d;
    public MotoBudsConnectivityManager e;
    public MotoBudsPreferencesManager f;

    public final MotoBudsConnectivityManager a() {
        MotoBudsConnectivityManager motoBudsConnectivityManager = this.e;
        if (motoBudsConnectivityManager != null) {
            return motoBudsConnectivityManager;
        }
        Intrinsics.f("mMotoBudsConnectivityManager");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x00ff  */
    @Override // com.motorola.motobuds.receivers.Hilt_BTStateReceiver, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int i;
        super.onReceive(context, intent);
        context.getClass();
        intent.getClass();
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "onReceive : " + intent.getAction());
        if (!new PermissionUtils(context).a(PermissionUtils.b)) {
            Log.e(Logger.Companion.a(), "onReceive: Bluetooth Permissions missing, return");
            return;
        }
        int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
        boolean z2 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1) == 2;
        boolean z3 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1) == 0;
        Set set = Utils.a;
        BluetoothDevice bluetoothDeviceE = Utils.e(intent, "android.bluetooth.device.extra.DEVICE");
        if (bluetoothDeviceE == null) {
            Log.e(Logger.Companion.a(), "No Bluetooth device found in intent. Finishing activity.");
            return;
        }
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != -1765714821) {
                if (iHashCode != 545516589) {
                    if (iHashCode != 1244161670 || !action.equals("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED")) {
                        return;
                    }
                } else if (!action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                    return;
                }
            } else if (!action.equals("android.bluetooth.action.LE_AUDIO_CONNECTION_STATE_CHANGED")) {
                return;
            }
            BluetoothUtils bluetoothUtils = this.c;
            if (bluetoothUtils == null) {
                Intrinsics.f("mBluetoothUtils");
                throw null;
            }
            if (!bluetoothUtils.j(bluetoothDeviceE)) {
                if (z3) {
                    if (this.c == null) {
                        Intrinsics.f("mBluetoothUtils");
                        throw null;
                    }
                    if (BluetoothUtils.i(bluetoothDeviceE)) {
                        return;
                    }
                    a().m(bluetoothDeviceE);
                    return;
                }
                return;
            }
            if (z2 && StringsKt.w(intent.getAction(), "android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED", false)) {
                DolbyTuningController dolbyTuningController = this.d;
                if (dolbyTuningController == null) {
                    Intrinsics.f("dolbyTuningController");
                    throw null;
                }
                dolbyTuningController.e();
            }
            String action2 = intent.getAction();
            if (action2 == null) {
                i = -1;
            } else {
                int iHashCode2 = action2.hashCode();
                if (iHashCode2 != -1765714821) {
                    if (iHashCode2 != 545516589) {
                        if (iHashCode2 == 1244161670 && action2.equals("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED")) {
                            i = 2;
                        } else {
                            i = -1;
                        }
                    } else if (action2.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                        i = 1;
                    } else {
                        i = -1;
                    }
                } else if (action2.equals("android.bluetooth.action.LE_AUDIO_CONNECTION_STATE_CHANGED")) {
                    i = 22;
                } else {
                    i = -1;
                }
            }
            if (i == 22) {
                MotoBudsConnectivityManager motoBudsConnectivityManagerA = a();
                String address = bluetoothDeviceE.getAddress();
                address.getClass();
                motoBudsConnectivityManagerA.p(address, z2);
            }
            if (z2) {
                MotoBudsConnectivityManager motoBudsConnectivityManagerA2 = a();
                String address2 = bluetoothDeviceE.getAddress();
                address2.getClass();
                motoBudsConnectivityManagerA2.n(context, address2, i, intExtra);
                MotoBudsConnectivityManager.f(a(), bluetoothDeviceE, 4);
                WidgetUtil.h(context, bluetoothDeviceE);
            } else if (z3) {
                MotoBudsConnectivityManager motoBudsConnectivityManagerA3 = a();
                String str = MotoBudsConnectivityManager.z;
                motoBudsConnectivityManagerA3.h(bluetoothDeviceE, false);
                if (this.c == null) {
                    Intrinsics.f("mBluetoothUtils");
                    throw null;
                }
                if (!BluetoothUtils.h(bluetoothDeviceE)) {
                    WidgetUtil.i(context);
                }
            }
            Log.d(Logger.Companion.a(), "bluetooth toggled, " + intent.getAction() + " Toggled, isConnected " + z2 + " isDisconnected " + z3);
            MotoBudsPreferencesManager motoBudsPreferencesManager = this.f;
            if (motoBudsPreferencesManager != null) {
                MetricsUtils.b(context, Intrinsics.a(motoBudsPreferencesManager.h(), "user_stats_granted"));
            } else {
                Intrinsics.f("mMotoBudsPreferencesManager");
                throw null;
            }
        }
    }
}
