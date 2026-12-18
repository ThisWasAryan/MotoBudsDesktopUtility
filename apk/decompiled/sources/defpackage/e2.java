package defpackage;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuPopupHelper;
import androidx.appcompat.widget.PopupMenu;
import androidx.databinding.ViewDataBinding;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import androidx.navigation.NavController;
import androidx.navigation.fragment.FragmentKt;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.google.gson.Gson;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.R;
import com.motorola.motobuds.adapters.BondedDevicesAdapter;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.databinding.FragmentDangerDetectionBinding;
import com.motorola.motobuds.databinding.FragmentDevicePairedSetUpBinding;
import com.motorola.motobuds.databinding.FragmentFindMyDeviceBinding;
import com.motorola.motobuds.databinding.LayoutWelcomeScreenBinding;
import com.motorola.motobuds.service.AmbientSoundService;
import com.motorola.motobuds.ui.dialog.AdaptiveAlertDialog;
import com.motorola.motobuds.ui.fragment.AudioSharerFragment;
import com.motorola.motobuds.ui.fragment.CaseRecordingFragment;
import com.motorola.motobuds.ui.fragment.DangerDetectionFragment;
import com.motorola.motobuds.ui.fragment.DevicePairedSetUpFragment;
import com.motorola.motobuds.ui.fragment.EqualizerFragment;
import com.motorola.motobuds.ui.fragment.FindMyDeviceFragment;
import com.motorola.motobuds.ui.fragment.FindMyDeviceFragmentArgs;
import com.motorola.motobuds.ui.fragment.GestureControlsFragment;
import com.motorola.motobuds.ui.fragment.GestureMenuFragment;
import com.motorola.motobuds.ui.fragment.GestureSettingsDialog;
import com.motorola.motobuds.ui.fragment.QiraOobeFragment;
import com.motorola.motobuds.ui.fragment.SendBugFragment;
import com.motorola.motobuds.ui.fragment.SupportedBudsBottomSheetFragment;
import com.motorola.motobuds.ui.fragment.gesturetutorial.TutorialBottomSheetFragment;
import com.motorola.motobuds.viewmodel.AudioShareViewModel;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import com.motorola.motobuds.viewmodel.EqualizerViewModel;
import com.motorola.motobuds.viewmodel.SendBugViewModel;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e2 implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ e2(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String address;
        int i = this.f;
        Object obj = this.g;
        switch (i) {
            case 0:
                AudioSharerFragment audioSharerFragment = (AudioSharerFragment) obj;
                int i2 = AudioSharerFragment.x0;
                MotoBudsPreferencesManager motoBudsPreferencesManager = audioSharerFragment.t0;
                if (motoBudsPreferencesManager == null) {
                    Intrinsics.f("motoBudsPreferencesManager");
                    throw null;
                }
                motoBudsPreferencesManager.f().edit().putBoolean("audio_share_tutorial_shown", true).apply();
                AudioShareViewModel audioShareViewModelV0 = audioSharerFragment.v0();
                audioShareViewModelV0.n = false;
                audioShareViewModelV0.o = 0;
                audioShareViewModelV0.l.k(Boolean.FALSE);
                AdaptiveAlertDialog adaptiveAlertDialog = audioSharerFragment.u0;
                if (adaptiveAlertDialog != null) {
                    adaptiveAlertDialog.b();
                }
                audioSharerFragment.u0 = null;
                return;
            case 1:
                int i3 = BondedDevicesAdapter.ViewHolder.v;
                o oVar = ((BondedDevicesAdapter) obj).h;
                if (oVar != null) {
                    oVar.invoke();
                    return;
                }
                return;
            case 2:
                ((AmbientSoundService) obj).f();
                return;
            case 3:
                CaseRecordingFragment caseRecordingFragment = (CaseRecordingFragment) obj;
                String str = CaseRecordingFragment.s0;
                if (view instanceof MaterialSwitch) {
                    boolean zIsChecked = ((MaterialSwitch) view).isChecked();
                    e3.A("CaseRecordingUI: Switch clicked. isChecked=", CaseRecordingFragment.s0, zIsChecked);
                    if (!zIsChecked) {
                        caseRecordingFragment.v0().L(zIsChecked);
                        return;
                    } else if (Intrinsics.a((Boolean) caseRecordingFragment.v0().e0.d(), Boolean.TRUE)) {
                        caseRecordingFragment.s0(BudsActivityViewModel.DialogType.l);
                        return;
                    } else {
                        caseRecordingFragment.u0(zIsChecked);
                        return;
                    }
                }
                return;
            case 4:
                DangerDetectionFragment dangerDetectionFragment = (DangerDetectionFragment) obj;
                ViewDataBinding viewDataBinding = dangerDetectionFragment.l0;
                viewDataBinding.getClass();
                ((FragmentDangerDetectionBinding) viewDataBinding).A.toggle();
                ViewDataBinding viewDataBinding2 = dangerDetectionFragment.l0;
                viewDataBinding2.getClass();
                boolean zIsChecked2 = ((FragmentDangerDetectionBinding) viewDataBinding2).A.isChecked();
                ((BudsDetailedInfoViewModel) dangerDetectionFragment.r0.getValue()).M(zIsChecked2);
                dangerDetectionFragment.u0(zIsChecked2);
                return;
            case 5:
                LayoutWelcomeScreenBinding layoutWelcomeScreenBinding = (LayoutWelcomeScreenBinding) obj;
                String str2 = DevicePairedSetUpFragment.t0;
                layoutWelcomeScreenBinding.F.setVisibility(8);
                layoutWelcomeScreenBinding.E.setImageResource(R.drawable.ic_forward);
                layoutWelcomeScreenBinding.G.setImageResource(R.drawable.bg_welcome2);
                ViewPager2 viewPager2 = layoutWelcomeScreenBinding.I;
                viewPager2.setCurrentItem(viewPager2.getCurrentItem() - 1);
                return;
            case 6:
                DevicePairedSetUpFragment devicePairedSetUpFragment = (DevicePairedSetUpFragment) obj;
                String str3 = DevicePairedSetUpFragment.t0;
                ViewDataBinding viewDataBinding3 = devicePairedSetUpFragment.l0;
                viewDataBinding3.getClass();
                ((FragmentDevicePairedSetUpBinding) viewDataBinding3).B.C.setVisibility(8);
                ViewDataBinding viewDataBinding4 = devicePairedSetUpFragment.l0;
                viewDataBinding4.getClass();
                ((FragmentDevicePairedSetUpBinding) viewDataBinding4).B.D.setImageResource(R.drawable.ic_forward);
                ViewDataBinding viewDataBinding5 = devicePairedSetUpFragment.l0;
                viewDataBinding5.getClass();
                ((FragmentDevicePairedSetUpBinding) viewDataBinding5).B.G.setImageResource(R.drawable.bg_welcome2);
                ViewDataBinding viewDataBinding6 = devicePairedSetUpFragment.l0;
                viewDataBinding6.getClass();
                ViewPager2 viewPager3 = ((FragmentDevicePairedSetUpBinding) viewDataBinding6).B.I;
                viewPager3.setCurrentItem(viewPager3.getCurrentItem() - 1);
                return;
            case 7:
                EqualizerViewModel equalizerViewModel = ((EqualizerFragment) obj).r0;
                if (equalizerViewModel != null) {
                    equalizerViewModel.s(63);
                    return;
                } else {
                    Intrinsics.f("viewModel");
                    throw null;
                }
            case 8:
                FindMyDeviceFragment findMyDeviceFragment = (FindMyDeviceFragment) obj;
                ViewDataBinding viewDataBinding7 = findMyDeviceFragment.l0;
                viewDataBinding7.getClass();
                ((FragmentFindMyDeviceBinding) viewDataBinding7).B.toggle();
                MotoBudsPreferencesManager motoBudsPreferencesManager2 = findMyDeviceFragment.s0;
                if (motoBudsPreferencesManager2 == null) {
                    Intrinsics.f("mMotoBudsPreferencesManager");
                    throw null;
                }
                String str4 = ((FindMyDeviceFragmentArgs) findMyDeviceFragment.u0.getValue()).a;
                ViewDataBinding viewDataBinding8 = findMyDeviceFragment.l0;
                viewDataBinding8.getClass();
                boolean zIsChecked3 = ((FragmentFindMyDeviceBinding) viewDataBinding8).B.isChecked();
                Map mapB = motoBudsPreferencesManager2.b();
                mapB.put(str4, Boolean.valueOf(zIsChecked3));
                String strG = new Gson().g(mapB);
                SharedPreferences.Editor editorEdit = motoBudsPreferencesManager2.f().edit();
                editorEdit.getClass();
                editorEdit.putString("fmd_toggled", strG);
                editorEdit.apply();
                return;
            case 9:
                GestureControlsFragment gestureControlsFragment = (GestureControlsFragment) obj;
                view.getClass();
                Context contextD0 = gestureControlsFragment.d0();
                PopupMenu popupMenu = new PopupMenu(contextD0, view);
                new SupportMenuInflater(contextD0).inflate(R.menu.menu_gesture, popupMenu.a);
                popupMenu.c = new f(7, gestureControlsFragment);
                MenuPopupHelper menuPopupHelper = popupMenu.b;
                if (menuPopupHelper.b()) {
                    return;
                }
                if (menuPopupHelper.e != null) {
                    menuPopupHelper.e(0, 0, false, false);
                    return;
                } else {
                    j.m("MenuPopupHelper cannot be used without an anchor");
                    return;
                }
            case 10:
                Set set = Utils.a;
                NavController navControllerA = FragmentKt.a((GestureMenuFragment) obj);
                navControllerA.getClass();
                try {
                    navControllerA.c(R.id.fragment_gesture, null, null);
                    return;
                } catch (IllegalArgumentException unused) {
                    Log.e(Utils.c, "Can not navigate to destination");
                    return;
                }
            case 11:
                GestureSettingsDialog gestureSettingsDialog = (GestureSettingsDialog) obj;
                gestureSettingsDialog.u0().p();
                gestureSettingsDialog.m0();
                return;
            case 12:
                MaterialDatePicker materialDatePicker = (MaterialDatePicker) obj;
                materialDatePicker.X0.setEnabled(materialDatePicker.t0().O());
                materialDatePicker.V0.toggle();
                int i4 = materialDatePicker.K0 != 1 ? 1 : 0;
                materialDatePicker.K0 = i4;
                CheckableImageButton checkableImageButton = materialDatePicker.V0;
                materialDatePicker.V0.setContentDescription(i4 == 1 ? checkableImageButton.getContext().getString(R.string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton.getContext().getString(R.string.mtrl_picker_toggle_to_text_input_mode));
                materialDatePicker.w0();
                return;
            case 13:
                ((QiraOobeFragment) obj).w0();
                return;
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                SendBugFragment sendBugFragment = (SendBugFragment) obj;
                String str5 = SendBugFragment.y0;
                sendBugFragment.v0().o();
                SendBugViewModel sendBugViewModelV0 = sendBugFragment.v0();
                Log.d(SendBugViewModel.n, "getLogFromBuds: ");
                BluetoothDevice bluetoothDevice = sendBugViewModelV0.i;
                if (bluetoothDevice != null && (address = bluetoothDevice.getAddress()) != null) {
                    DeviceClientImpl deviceClientImpl = sendBugViewModelV0.g;
                    if (deviceClientImpl == null) {
                        Intrinsics.f("mDeviceClientImpl");
                        throw null;
                    }
                    deviceClientImpl.m(31, address);
                }
                if (sendBugFragment.t0 == null) {
                    sendBugFragment.u0();
                }
                AlertDialog alertDialog = sendBugFragment.t0;
                if (alertDialog != null) {
                    alertDialog.show();
                    return;
                }
                return;
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                int i5 = SupportedBudsBottomSheetFragment.F0;
                ((SupportedBudsBottomSheetFragment) obj).m0();
                return;
            default:
                String str6 = TutorialBottomSheetFragment.O0;
                ((TutorialBottomSheetFragment) obj).m0();
                return;
        }
    }
}
