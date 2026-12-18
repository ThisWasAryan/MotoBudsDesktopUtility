package com.motorola.motobuds.ui.fragment;

import android.bluetooth.BluetoothDevice;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.navigation.fragment.FragmentKt;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.data.BTDeviceDetails;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Fragment g;

    public /* synthetic */ g(int i, Fragment fragment) {
        this.f = i;
        this.g = fragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Exception {
        int i = this.f;
        Intent launchIntentForPackage = null;
        Fragment fragment = this.g;
        switch (i) {
            case 0:
                FindMyDeviceFragment findMyDeviceFragment = (FindMyDeviceFragment) fragment;
                if (findMyDeviceFragment.r0) {
                    DefaultScheduler defaultScheduler = Dispatchers.a;
                    BuildersKt.c(CoroutineScopeKt.a(DefaultIoScheduler.h), null, null, new FindMyDeviceFragment$launchFMDApp$1(findMyDeviceFragment, null), 3);
                    Set set = Utils.a;
                    try {
                        launchIntentForPackage = findMyDeviceFragment.d0().getApplicationContext().getPackageManager().getLaunchIntentForPackage("com.google.android.apps.adm");
                        break;
                    } catch (Exception unused) {
                    }
                    if (launchIntentForPackage != null) {
                        launchIntentForPackage.addFlags(268435456);
                        findMyDeviceFragment.l0(launchIntentForPackage);
                        return;
                    }
                    return;
                }
                Set set2 = Utils.a;
                Context contextD0 = findMyDeviceFragment.d0();
                String str = Utils.c;
                try {
                    Log.d(str, "In launchPlayStoreforFMDApp () : playstore ");
                    contextD0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.google.android.apps.adm")));
                    return;
                } catch (ActivityNotFoundException e) {
                    e.printStackTrace();
                    Log.d(str, "In launchPlayStoreforFMDApp () : exception : " + Unit.a);
                    contextD0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=com.google.android.apps.adm")));
                    return;
                }
            case 1:
                ForceOtaFragment forceOtaFragment = (ForceOtaFragment) fragment;
                FragmentKt.a(forceOtaFragment).d(new ForceOtaFragmentDirections.ActionFragmentForceOtaToFragmentFirmwareUpdate(((ForceOtaFragmentArgs) forceOtaFragment.t0.getValue()).a));
                return;
            case 2:
                GestureMenuFragment gestureMenuFragment = (GestureMenuFragment) fragment;
                GestureMenuFragmentDirections.ActionFragmentGestureMenuToFragmentGestureNod2 actionFragmentGestureMenuToFragmentGestureNod2 = new GestureMenuFragmentDirections.ActionFragmentGestureMenuToFragmentGestureNod2(((GestureMenuFragmentArgs) gestureMenuFragment.m0.getValue()).a);
                Set set3 = Utils.a;
                Utils.D(FragmentKt.a(gestureMenuFragment), actionFragmentGestureMenuToFragmentGestureNod2);
                return;
            case 3:
                GestureSettingsDialog gestureSettingsDialog = (GestureSettingsDialog) fragment;
                Set set4 = Utils.a;
                boolean zS = Utils.s(gestureSettingsDialog.d0());
                Integer num = (Integer) gestureSettingsDialog.u0().o.d();
                boolean z = num != null && num.intValue() == 15;
                Log.d("GestureSettingsDialog", "GestureSettingDialog: Button clicked. permissionsGranted=" + zS + ", isGestureMotoAI=" + z + ", isDeviceCDMAssociated=" + gestureSettingsDialog.G0);
                if (z && !zS) {
                    Log.d("GestureSettingsDialog", "GestureSettingDialog: Requesting IoT Service Permission");
                    FragmentActivity fragmentActivityE = gestureSettingsDialog.e();
                    BudsDetailedInfoActivity budsDetailedInfoActivity = fragmentActivityE instanceof BudsDetailedInfoActivity ? (BudsDetailedInfoActivity) fragmentActivityE : null;
                    if (budsDetailedInfoActivity != null) {
                        budsDetailedInfoActivity.Y();
                    }
                    BuildersKt.c(LifecycleOwnerKt.a(gestureSettingsDialog), null, null, new GestureSettingsDialog$requestIotServicePermission$1(gestureSettingsDialog, null), 3);
                    return;
                }
                if (z && !gestureSettingsDialog.G0) {
                    Log.d("GestureSettingsDialog", "GestureSettingDialog: Requesting CDM Permission");
                    gestureSettingsDialog.v0();
                    return;
                } else {
                    Log.d("GestureSettingsDialog", "GestureSettingDialog: No permission request needed. Updating settings.");
                    gestureSettingsDialog.w0();
                    gestureSettingsDialog.m0();
                    return;
                }
            case 4:
                MoreFragment moreFragment = (MoreFragment) fragment;
                String str2 = MoreFragment.u0;
                FragmentKt.a(moreFragment).d(new MoreFragmentDirections.ActionsLaunchFirmwareUpdateFragment(((MoreFragmentArgs) moreFragment.t0.getValue()).a));
                return;
            case 5:
                SetUpFragment setUpFragment = (SetUpFragment) fragment;
                BluetoothDevice bluetoothDevice = setUpFragment.r0;
                if (bluetoothDevice != null) {
                    String name = bluetoothDevice.getName();
                    name.getClass();
                    BluetoothDevice bluetoothDevice2 = setUpFragment.r0;
                    if (bluetoothDevice2 == null) {
                        Intrinsics.f("btDevice");
                        throw null;
                    }
                    String address = bluetoothDevice2.getAddress();
                    address.getClass();
                    SetUpFragmentDirections.ActionSetupToTutorialContainer actionSetupToTutorialContainer = new SetUpFragmentDirections.ActionSetupToTutorialContainer(new BTDeviceDetails(bluetoothDevice, name, address, setUpFragment.s0, setUpFragment.t0, null, 32, null));
                    Set set5 = Utils.a;
                    Utils.D(FragmentKt.a(setUpFragment), actionSetupToTutorialContainer);
                    return;
                }
                return;
            default:
                SoundsFragment soundsFragment = (SoundsFragment) fragment;
                SoundsFragmentDirections.ActionsLaunchEqualizerFragment actionsLaunchEqualizerFragment = new SoundsFragmentDirections.ActionsLaunchEqualizerFragment(((SoundsFragmentArgs) soundsFragment.s0.getValue()).a);
                Set set6 = Utils.a;
                Utils.D(FragmentKt.a(soundsFragment), actionsLaunchEqualizerFragment);
                return;
        }
    }
}
