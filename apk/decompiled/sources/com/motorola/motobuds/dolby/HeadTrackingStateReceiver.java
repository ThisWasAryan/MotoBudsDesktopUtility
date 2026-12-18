package com.motorola.motobuds.dolby;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.buds.core.utils.PermissionUtils;
import com.motorola.budslib.kmp.sdk.constant.configs.SpatialAudioConfig;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.MotoBudsConnectivityManager;
import com.motorola.motobuds.common.BluetoothUtils;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.dolby.contract.State;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.e3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/dolby/HeadTrackingStateReceiver;", "Landroid/content/BroadcastReceiver;", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
public class HeadTrackingStateReceiver extends Hilt_HeadTrackingStateReceiver {
    public static boolean g;
    public static String h;
    public DeviceClientImpl c;
    public BluetoothUtils d;
    public DolbyUtil e;
    public MotoBudsConnectivityManager f;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/motorola/motobuds/dolby/HeadTrackingStateReceiver$Companion;", "", "", "isEnabled", "Z", "", "mTrackingDeviceAddress", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public final void b(Context context, String str) {
        try {
            boolean z = Logger.a;
            Log.i(Logger.Companion.a(), "updateHeadTracking: Initiated state reconciliation for device:");
            State.f(context);
            boolean z2 = State.m(State.a(context)) && State.h(context);
            boolean zD = (z2 && State.e(context)) ? State.d(context) : false;
            DeviceClientImpl deviceClientImpl = this.c;
            if (deviceClientImpl == null) {
                Intrinsics.f("mTwsBudsManager");
                throw null;
            }
            int iN = deviceClientImpl.n(str);
            Log.i(Logger.Companion.a(), "updateHeadTracking: TWS Device connection state = " + iN + " (CONNECTED is 2)");
            int i = 2;
            if (iN != 2) {
                Log.w(Logger.Companion.a(), "updateHeadTracking: TWS earbud is not fully connected (state=" + iN + "). Delaying configuration update until connection is ready.");
                return;
            }
            DeviceClientImpl deviceClientImpl2 = this.c;
            if (deviceClientImpl2 == null) {
                Intrinsics.f("mTwsBudsManager");
                throw null;
            }
            SpatialAudioConfig spatialAudioConfigZ = deviceClientImpl2.z(str);
            Integer numValueOf = spatialAudioConfigZ != null ? Integer.valueOf(spatialAudioConfigZ.c) : null;
            Integer numValueOf2 = spatialAudioConfigZ != null ? Integer.valueOf(spatialAudioConfigZ.b) : null;
            if (!zD || !z2) {
                i = z2 ? 1 : 0;
            }
            Log.i(Logger.Companion.a(), "updateHeadTracking: TWS Config - currentSupport: " + numValueOf2 + ", currentState: " + numValueOf + ", desiredState: " + i + " (isSpatialAudio=" + z2 + ", headTrackingEnabled=" + zD + ")");
            if (numValueOf != null && numValueOf.intValue() == i) {
                Log.i(Logger.Companion.a(), "updateHeadTracking: SUCCESS - Earbuds already match desired state (" + i + "). Skipping redundant TWS write to prevent connection strain/battery wear.");
                return;
            }
            Log.i(Logger.Companion.a(), "updateHeadTracking: STATE MISMATCH DETECTED (Current: " + numValueOf + " vs Desired: " + i + "). Writing to earbuds via setBudsConfigs...");
            DolbyUtil dolbyUtil = this.e;
            if (dolbyUtil == null) {
                Intrinsics.f("mDolbyUtil");
                throw null;
            }
            dolbyUtil.d(str, z2, zD);
            DeviceClientImpl deviceClientImpl3 = this.c;
            if (deviceClientImpl3 == null) {
                Intrinsics.f("mTwsBudsManager");
                throw null;
            }
            SpatialAudioConfig spatialAudioConfigZ2 = deviceClientImpl3.z(str);
            Log.i(Logger.Companion.a(), "updateHeadTracking: COMPLETED - Earbud spatial-audio set to: " + z2 + ", head-tracking set to: " + zD + ". Verify post-write state: " + (spatialAudioConfigZ2 != null ? Integer.valueOf(spatialAudioConfigZ2.c) : null));
        } catch (Throwable th) {
            boolean z3 = Logger.a;
            Log.e(Logger.Companion.a(), "updateHeadTracking: Critical error during state reconciliation", th);
        }
    }

    @Override // com.motorola.motobuds.dolby.Hilt_HeadTrackingStateReceiver, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        a(context);
        String action = intent != null ? intent.getAction() : null;
        boolean z = Logger.a;
        e3.z("onReceive: Triggered with action: ", action, Logger.Companion.a());
        if (context == null || action == null) {
            return;
        }
        PermissionUtils permissionUtils = new PermissionUtils(context);
        boolean zA = permissionUtils.a(PermissionUtils.b);
        boolean zD = false;
        boolean z2 = permissionUtils.a(PermissionUtils.d) || permissionUtils.a(PermissionUtils.e);
        Log.d(Logger.Companion.a(), "onReceive: BT Permissions Granted = " + zA + ", Dolby Permissions Granted = " + z2);
        if (!zA || !z2) {
            Log.e(Logger.Companion.a(), "onReceive: Bluetooth or Dolby Permissions missing, aborting receiver execution.");
            return;
        }
        if (!action.equals("com.dolby.daxservice.ACTION_HEADTRACKING_UPDATED")) {
            if (action.equals("motorola.appwidget.action.APPWIDGET_UPDATE_ON_READY")) {
                Log.i(Logger.Companion.a(), "onReceive: Widget ACTION_APPWIDGET_UPDATE_ON_READY received. Last known Head tracking filter status: " + g);
                String str = h;
                if (str != null) {
                    b(context, str);
                    return;
                } else {
                    Log.w(Logger.Companion.a(), "onReceive: No tracked device address available for widget update.");
                    return;
                }
            }
            return;
        }
        try {
            int iA = State.a(context);
            boolean zM = State.m(iA);
            boolean zH = State.h(context);
            boolean z3 = zM && zH;
            boolean zE = State.e(context);
            if (z3 && zE) {
                zD = State.d(context);
            }
            g = zD;
            Log.i(Logger.Companion.a(), "onReceive: [Secure Query] Dolby Profile: " + iA + " (isSpatialProfile: " + zM + "), Dolby Enabled: " + zH + " -> isSpatialAudio = " + z3 + ", HeadTracking Supported = " + zE + ", HeadTracking Enabled = " + zD);
        } catch (Throwable th) {
            boolean z4 = Logger.a;
            Log.e(Logger.Companion.a(), "onReceive: Failed to query Dolby Content Provider on ACTION_HEADTRACKING_UPDATED", th);
        }
        if (this.d == null) {
            Intrinsics.f("mBluetoothUtils");
            throw null;
        }
        String strD = BluetoothUtils.d(context);
        boolean z5 = Logger.a;
        e3.z("onReceive: Current active output device address: ", strD, Logger.Companion.a());
        if (strD == null) {
            Log.w(Logger.Companion.a(), "onReceive: No active A2DP or LE Audio device found. Cannot update head tracking.");
            return;
        }
        BluetoothUtils bluetoothUtils = this.d;
        if (bluetoothUtils == null) {
            Intrinsics.f("mBluetoothUtils");
            throw null;
        }
        BluetoothDevice bluetoothDeviceB = bluetoothUtils.b(strD);
        Log.d(Logger.Companion.a(), "onReceive: Connected BleDevice: name=" + bluetoothDeviceB.getName() + ", address=" + bluetoothDeviceB.getAddress());
        MotoBudsConnectivityManager motoBudsConnectivityManager = this.f;
        if (motoBudsConnectivityManager == null) {
            Intrinsics.f("mMotoBudsConnectivityManager");
            throw null;
        }
        motoBudsConnectivityManager.h(bluetoothDeviceB, true);
        String address = bluetoothDeviceB.getAddress();
        h = address;
        if (address != null) {
            b(context, address);
        }
    }
}
