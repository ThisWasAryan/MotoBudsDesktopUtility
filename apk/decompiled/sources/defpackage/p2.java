package defpackage;

import android.bluetooth.BluetoothDevice;
import android.content.Intent;
import android.os.Build;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.metrics.Attributes;
import com.motorola.motobuds.R;
import com.motorola.motobuds.adapters.BondedDevicesAdapter;
import com.motorola.motobuds.adapters.ScanningDeviceAdapter;
import com.motorola.motobuds.adapters.SupportedBudsAdapter;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.data.BTDeviceDetails;
import com.motorola.motobuds.data.SupportedBud;
import com.motorola.motobuds.databinding.FragmentDevicePairedSetUpBinding;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import com.motorola.motobuds.ui.activity.HomeActivity;
import com.motorola.motobuds.ui.activity.LandingPageActivity;
import com.motorola.motobuds.ui.dialog.AdaptiveAlertDialog;
import com.motorola.motobuds.ui.fragment.DevicePairedSetUpFragment;
import com.motorola.motobuds.ui.fragment.TutorialContainerFragment;
import com.motorola.motobuds.viewmodel.LandingPageViewModel;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p2 implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ p2(Object obj, int i, Object obj2) {
        this.f = i;
        this.g = obj;
        this.h = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f;
        Object obj = this.h;
        Object obj2 = this.g;
        switch (i) {
            case 0:
                BTDeviceDetails bTDeviceDetails = (BTDeviceDetails) obj;
                int i2 = BondedDevicesAdapter.ViewHolder.v;
                i5 i5Var = ((BondedDevicesAdapter) obj2).f;
                if (i5Var != null) {
                    i5Var.i(bTDeviceDetails);
                    return;
                }
                return;
            case 1:
                BudsDetailedInfoActivity budsDetailedInfoActivity = (BudsDetailedInfoActivity) obj2;
                BluetoothDevice bluetoothDevice = (BluetoothDevice) obj;
                String str = BudsDetailedInfoActivity.t0;
                budsDetailedInfoActivity.O().o();
                AdaptiveAlertDialog adaptiveAlertDialog = budsDetailedInfoActivity.U;
                if (adaptiveAlertDialog != null) {
                    adaptiveAlertDialog.b();
                }
                budsDetailedInfoActivity.U = null;
                if (Build.VERSION.SDK_INT >= 36) {
                    Set set = Utils.a;
                    String address = bluetoothDevice.getAddress();
                    address.getClass();
                    if (!Utils.k(budsDetailedInfoActivity, address)) {
                        budsDetailedInfoActivity.k0 = true;
                        budsDetailedInfoActivity.X();
                        return;
                    }
                }
                budsDetailedInfoActivity.W();
                return;
            case 2:
                DevicePairedSetUpFragment devicePairedSetUpFragment = (DevicePairedSetUpFragment) obj2;
                BTDeviceDetails bTDeviceDetails2 = (BTDeviceDetails) obj;
                String str2 = DevicePairedSetUpFragment.t0;
                ViewDataBinding viewDataBinding = devicePairedSetUpFragment.l0;
                viewDataBinding.getClass();
                int currentItem = ((FragmentDevicePairedSetUpBinding) viewDataBinding).B.I.getCurrentItem();
                ViewDataBinding viewDataBinding2 = devicePairedSetUpFragment.l0;
                viewDataBinding2.getClass();
                ViewPager2 viewPager2 = ((FragmentDevicePairedSetUpBinding) viewDataBinding2).B.I;
                viewPager2.getClass();
                if (currentItem == viewPager2.getChildCount()) {
                    devicePairedSetUpFragment.v0(bTDeviceDetails2);
                    return;
                }
                ViewDataBinding viewDataBinding3 = devicePairedSetUpFragment.l0;
                viewDataBinding3.getClass();
                ((FragmentDevicePairedSetUpBinding) viewDataBinding3).B.C.setVisibility(0);
                ViewDataBinding viewDataBinding4 = devicePairedSetUpFragment.l0;
                viewDataBinding4.getClass();
                ((FragmentDevicePairedSetUpBinding) viewDataBinding4).B.D.setImageResource(R.drawable.ic_done);
                ViewDataBinding viewDataBinding5 = devicePairedSetUpFragment.l0;
                viewDataBinding5.getClass();
                ((FragmentDevicePairedSetUpBinding) viewDataBinding5).B.G.setImageResource(R.drawable.bg_welcome1);
                ViewDataBinding viewDataBinding6 = devicePairedSetUpFragment.l0;
                viewDataBinding6.getClass();
                ViewPager2 viewPager3 = ((FragmentDevicePairedSetUpBinding) viewDataBinding6).B.I;
                viewPager3.setCurrentItem(viewPager3.getCurrentItem() + 1);
                return;
            case 3:
                String str3 = LandingPageActivity.c0;
                ((AlertDialog) obj2).dismiss();
                ((LandingPageActivity) obj).Q().g.k(LandingPageViewModel.DialogType.f);
                return;
            case 4:
                BTDeviceDetails bTDeviceDetails3 = (BTDeviceDetails) obj;
                int i3 = ScanningDeviceAdapter.DeviceViewHolder.v;
                ((ScanningDeviceAdapter) obj2).d.g(bTDeviceDetails3.f, bTDeviceDetails3.i, bTDeviceDetails3.j);
                return;
            case 5:
                ((SupportedBudsAdapter) obj2).e.i((SupportedBud) obj);
                return;
            default:
                TutorialContainerFragment tutorialContainerFragment = (TutorialContainerFragment) obj2;
                String str4 = ((BTDeviceDetails) obj).h;
                MotoBudsPreferencesManager motoBudsPreferencesManager = tutorialContainerFragment.s0;
                if (motoBudsPreferencesManager == null) {
                    Intrinsics.f("mMotoBudsPreferencesManager");
                    throw null;
                }
                motoBudsPreferencesManager.s(str4);
                BudsCore.Companion.a().a().l(str4, Attributes.K0, 1);
                if (Intrinsics.a(tutorialContainerFragment.b0().getIntent().getAction(), "action_launch_from_pairing")) {
                    Intent intent = new Intent(tutorialContainerFragment.d0(), (Class<?>) HomeActivity.class);
                    intent.putExtra("macAddress", str4);
                    intent.setAction("action_launch_from_pairing");
                    tutorialContainerFragment.l0(intent);
                } else {
                    Intent intent2 = new Intent();
                    intent2.putExtra("macAddress", str4);
                    tutorialContainerFragment.b0().setResult(-1, intent2);
                }
                tutorialContainerFragment.b0().finish();
                return;
        }
    }
}
