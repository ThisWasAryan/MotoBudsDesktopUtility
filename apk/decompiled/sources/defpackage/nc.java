package defpackage;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.View;
import android.widget.Toast;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.metrics.Attributes;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.data.SlidingDialogDetails;
import com.motorola.motobuds.databinding.FragmentSoundBinding;
import com.motorola.motobuds.dolby.DolbyUtil;
import com.motorola.motobuds.dolby.contract.State;
import com.motorola.motobuds.layouts.CustomSwitchPreference;
import com.motorola.motobuds.ui.dialog.AdaptiveAlertDialog;
import com.motorola.motobuds.ui.fragment.SoundsFragment;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nc implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ SoundsFragment g;

    public /* synthetic */ nc(SoundsFragment soundsFragment, int i) {
        this.f = i;
        this.g = soundsFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Integer num;
        int i = this.f;
        int i2 = 0;
        int i3 = 1;
        SoundsFragment soundsFragment = this.g;
        switch (i) {
            case 0:
                String str = SoundsFragment.y0;
                if (view instanceof CustomSwitchPreference) {
                    BudsDetailedInfoViewModel budsDetailedInfoViewModelZ0 = soundsFragment.z0();
                    boolean zIsChecked = ((CustomSwitchPreference) view).isChecked();
                    MutableLiveData mutableLiveData = budsDetailedInfoViewModelZ0.Q;
                    String str2 = BudsDetailedInfoViewModel.D1;
                    e3.A("value is ", str2, zIsChecked);
                    if (zIsChecked) {
                        if (e3.c(budsDetailedInfoViewModelZ0, budsDetailedInfoViewModelZ0.E(), 25, 1) == 0) {
                            Log.d(str2, "AutoVolume Toggle turned on successfully");
                            mutableLiveData.i(Boolean.TRUE);
                            return;
                        } else {
                            Log.d(str2, "failed to set AutoVolume Toggle");
                            mutableLiveData.i(Boolean.FALSE);
                            return;
                        }
                    }
                    if (e3.c(budsDetailedInfoViewModelZ0, budsDetailedInfoViewModelZ0.E(), 25, 0) == 0) {
                        Log.d(str2, "AutoVolume Toggle turned off successfully");
                        mutableLiveData.i(Boolean.FALSE);
                        return;
                    } else {
                        Log.d(str2, "failed to set AutoVolume Toggle");
                        mutableLiveData.i(Boolean.TRUE);
                        return;
                    }
                }
                return;
            case 1:
                String str3 = SoundsFragment.y0;
                if (view instanceof CustomSwitchPreference) {
                    BudsDetailedInfoViewModel budsDetailedInfoViewModelZ1 = soundsFragment.z0();
                    boolean zIsChecked2 = ((CustomSwitchPreference) view).isChecked();
                    MutableLiveData mutableLiveData2 = budsDetailedInfoViewModelZ1.R;
                    String str4 = BudsDetailedInfoViewModel.D1;
                    e3.A("value is ", str4, zIsChecked2);
                    if (zIsChecked2) {
                        if (e3.c(budsDetailedInfoViewModelZ1, budsDetailedInfoViewModelZ1.E(), 30, 1) == 0) {
                            Log.d(str4, "BassEnhancement Toggle turned on successfully");
                            mutableLiveData2.i(Boolean.TRUE);
                            return;
                        } else {
                            Log.d(str4, "failed to set BassEnhancement Toggle");
                            mutableLiveData2.i(Boolean.FALSE);
                            return;
                        }
                    }
                    if (e3.c(budsDetailedInfoViewModelZ1, budsDetailedInfoViewModelZ1.E(), 30, 0) == 0) {
                        Log.d(str4, "BassEnhancement Toggle turned off successfully");
                        mutableLiveData2.i(Boolean.FALSE);
                        return;
                    } else {
                        Log.d(str4, "failed to set BassEnhancement Toggle");
                        mutableLiveData2.i(Boolean.TRUE);
                        return;
                    }
                }
                return;
            case 2:
                String str5 = SoundsFragment.y0;
                if (view instanceof CustomSwitchPreference) {
                    BudsDetailedInfoViewModel budsDetailedInfoViewModelZ2 = soundsFragment.z0();
                    boolean zIsChecked3 = ((CustomSwitchPreference) view).isChecked();
                    MutableLiveData mutableLiveData3 = budsDetailedInfoViewModelZ2.T;
                    String str6 = BudsDetailedInfoViewModel.D1;
                    Log.d(str6, "onLeakageCompensationToggled: " + zIsChecked3);
                    if (e3.c(budsDetailedInfoViewModelZ2, budsDetailedInfoViewModelZ2.E(), 42, zIsChecked3 ? 1 : 0) != 0) {
                        Log.e(str6, "failed to set LeakageCompensation Toggle to " + zIsChecked3);
                        mutableLiveData3.i(Boolean.valueOf(!zIsChecked3));
                        return;
                    }
                    Log.d(str6, "LeakageCompensation Toggle turned to " + zIsChecked3 + " successfully");
                    mutableLiveData3.i(Boolean.valueOf(zIsChecked3));
                    BudsCore.Companion.a().a().l(e3.g(budsDetailedInfoViewModelZ2), Attributes.O0, zIsChecked3 ? 1 : 0);
                    return;
                }
                return;
            case 3:
                String str7 = SoundsFragment.y0;
                AdaptiveAlertDialog adaptiveAlertDialog = soundsFragment.k0;
                if (adaptiveAlertDialog != null) {
                    adaptiveAlertDialog.b();
                }
                soundsFragment.k0 = null;
                return;
            case 4:
                String str8 = SoundsFragment.y0;
                AdaptiveAlertDialog adaptiveAlertDialog2 = soundsFragment.k0;
                if (adaptiveAlertDialog2 != null) {
                    adaptiveAlertDialog2.b();
                }
                soundsFragment.k0 = null;
                return;
            case 5:
                String str9 = SoundsFragment.y0;
                AdaptiveAlertDialog adaptiveAlertDialog3 = soundsFragment.k0;
                if (adaptiveAlertDialog3 != null) {
                    adaptiveAlertDialog3.b();
                }
                soundsFragment.k0 = null;
                return;
            case 6:
                String str10 = SoundsFragment.y0;
                Integer numValueOf = Integer.valueOf(R.layout.dialog_hi_res_switch);
                if (view instanceof CustomSwitchPreference) {
                    CustomSwitchPreference customSwitchPreference = (CustomSwitchPreference) view;
                    boolean zIsChecked4 = customSwitchPreference.isChecked();
                    SoundsFragment soundsFragment2 = this.g;
                    if (zIsChecked4 && Intrinsics.a(soundsFragment2.z0().v0.d(), Boolean.TRUE)) {
                        customSwitchPreference.setChecked(false);
                        Context contextS = soundsFragment2.s();
                        Toast.makeText(contextS != null ? contextS.getApplicationContext() : null, soundsFragment2.x(R.string.le_audio_enable_caution_message), 1).show();
                        return;
                    }
                    if (!soundsFragment2.A0((String) soundsFragment2.z0().n1.g)) {
                        boolean zIsChecked5 = customSwitchPreference.isChecked();
                        String strX = zIsChecked5 ? soundsFragment2.x(R.string.hi_res_confirmation) : soundsFragment2.x(R.string.hi_res_dialog_disabled);
                        strX.getClass();
                        FragmentSoundBinding fragmentSoundBinding = (FragmentSoundBinding) soundsFragment2.l0;
                        if (customSwitchPreference == (fragmentSoundBinding != null ? fragmentSoundBinding.F : null)) {
                            customSwitchPreference.toggle();
                        }
                        AdaptiveAlertDialog.Builder builder = new AdaptiveAlertDialog.Builder(soundsFragment2.d0());
                        z1 z1Var = new z1(strX, soundsFragment2, customSwitchPreference, zIsChecked5);
                        builder.e = numValueOf;
                        builder.f = z1Var;
                        builder.i = false;
                        soundsFragment2.k0 = builder.a();
                        return;
                    }
                    if (customSwitchPreference.isChecked()) {
                        ViewDataBinding viewDataBinding = soundsFragment2.l0;
                        viewDataBinding.getClass();
                        if (((FragmentSoundBinding) viewDataBinding).H.isChecked()) {
                            MotoBudsPreferencesManager motoBudsPreferencesManager = soundsFragment2.u0;
                            if (motoBudsPreferencesManager == null) {
                                Intrinsics.f("mMotoBudsPreferencesManager");
                                throw null;
                            }
                            if (motoBudsPreferencesManager.g("alert_dialog_mutex_hi_res")) {
                                ViewDataBinding viewDataBinding2 = soundsFragment2.l0;
                                viewDataBinding2.getClass();
                                ((FragmentSoundBinding) viewDataBinding2).z(Boolean.FALSE);
                                ViewDataBinding viewDataBinding3 = soundsFragment2.l0;
                                viewDataBinding3.getClass();
                                ((FragmentSoundBinding) viewDataBinding3).F.toggle();
                                soundsFragment2.w0(false, true, true);
                                return;
                            }
                            String strX2 = soundsFragment2.x(R.string.attention);
                            strX2.getClass();
                            String strX3 = soundsFragment2.x(R.string.enable_hi_res);
                            strX3.getClass();
                            SlidingDialogDetails slidingDialogDetails = new SlidingDialogDetails(strX2, strX3, null, null, null, 60);
                            String strX4 = soundsFragment2.x(R.string.hi_res_title);
                            strX4.getClass();
                            String strX5 = soundsFragment2.x(R.string.enable_hi_res_disconnect_message);
                            strX5.getClass();
                            ArrayList arrayListJ = CollectionsKt.j(slidingDialogDetails, new SlidingDialogDetails(strX4, strX5, null, null, null, 60));
                            customSwitchPreference.toggle();
                            AdaptiveAlertDialog.Builder builder2 = new AdaptiveAlertDialog.Builder(soundsFragment2.d0());
                            q1 q1Var = new q1(soundsFragment2, 29, arrayListJ);
                            builder2.e = Integer.valueOf(R.layout.custom_dialog_view);
                            builder2.f = q1Var;
                            builder2.i = false;
                            soundsFragment2.k0 = builder2.a();
                            return;
                        }
                    }
                    boolean zIsChecked6 = customSwitchPreference.isChecked();
                    String strX6 = zIsChecked6 ? soundsFragment2.x(R.string.continue_text) : soundsFragment2.x(R.string.disabled);
                    strX6.getClass();
                    String strX7 = zIsChecked6 ? soundsFragment2.x(R.string.hi_res_dialog_enabled) : soundsFragment2.x(R.string.hi_res_dialog_disabled);
                    strX7.getClass();
                    ViewDataBinding viewDataBinding4 = soundsFragment2.l0;
                    viewDataBinding4.getClass();
                    if (customSwitchPreference == ((FragmentSoundBinding) viewDataBinding4).F) {
                        customSwitchPreference.toggle();
                    }
                    AdaptiveAlertDialog.Builder builder3 = new AdaptiveAlertDialog.Builder(soundsFragment2.d0());
                    ka kaVar = new ka(strX7, strX6, soundsFragment2, customSwitchPreference, zIsChecked6);
                    builder3.e = numValueOf;
                    builder3.f = kaVar;
                    builder3.i = true;
                    soundsFragment2.k0 = builder3.a();
                    return;
                }
                return;
            case 7:
                String str11 = SoundsFragment.y0;
                if (view instanceof CustomSwitchPreference) {
                    CustomSwitchPreference customSwitchPreference2 = (CustomSwitchPreference) view;
                    if (customSwitchPreference2.isChecked() && Intrinsics.a(soundsFragment.z0().v0.d(), Boolean.TRUE)) {
                        customSwitchPreference2.setChecked(false);
                        Context contextS2 = soundsFragment.s();
                        Toast.makeText(contextS2 != null ? contextS2.getApplicationContext() : null, soundsFragment.x(R.string.le_audio_enable_caution_message), 1).show();
                        return;
                    }
                    if (!soundsFragment.A0((String) soundsFragment.z0().n1.g)) {
                        ViewDataBinding viewDataBinding5 = soundsFragment.l0;
                        viewDataBinding5.getClass();
                        ((FragmentSoundBinding) viewDataBinding5).C.setVisibility(0);
                        ViewDataBinding viewDataBinding6 = soundsFragment.l0;
                        viewDataBinding6.getClass();
                        ((FragmentSoundBinding) viewDataBinding6).z(Boolean.FALSE);
                        if (customSwitchPreference2.isChecked()) {
                            soundsFragment.z0().W0 = true;
                        }
                        soundsFragment.z0().O(customSwitchPreference2.isChecked());
                        return;
                    }
                    if (customSwitchPreference2.isChecked()) {
                        ViewDataBinding viewDataBinding7 = soundsFragment.l0;
                        viewDataBinding7.getClass();
                        if (((FragmentSoundBinding) viewDataBinding7).F.isChecked() && (num = (Integer) soundsFragment.z0().s0.d()) != null && num.intValue() == 1) {
                            MotoBudsPreferencesManager motoBudsPreferencesManager2 = soundsFragment.u0;
                            if (motoBudsPreferencesManager2 == null) {
                                Intrinsics.f("mMotoBudsPreferencesManager");
                                throw null;
                            }
                            boolean zG = motoBudsPreferencesManager2.g("alert_dialog_mutex_low_latency");
                            ViewDataBinding viewDataBinding8 = soundsFragment.l0;
                            if (zG) {
                                viewDataBinding8.getClass();
                                ((FragmentSoundBinding) viewDataBinding8).z(Boolean.FALSE);
                                ViewDataBinding viewDataBinding9 = soundsFragment.l0;
                                viewDataBinding9.getClass();
                                ((FragmentSoundBinding) viewDataBinding9).H.toggle();
                                soundsFragment.z0().W0 = true;
                                soundsFragment.w0(true, false, true);
                                return;
                            }
                            viewDataBinding8.getClass();
                            CustomSwitchPreference customSwitchPreference3 = ((FragmentSoundBinding) viewDataBinding8).H;
                            customSwitchPreference3.getClass();
                            String strX8 = soundsFragment.x(R.string.continue_text);
                            strX8.getClass();
                            String strX9 = soundsFragment.x(R.string.enable_low_latency);
                            strX9.getClass();
                            customSwitchPreference3.toggle();
                            AdaptiveAlertDialog.Builder builder4 = new AdaptiveAlertDialog.Builder(soundsFragment.d0());
                            String strX10 = soundsFragment.x(R.string.attention);
                            strX10.getClass();
                            builder4.b = strX10;
                            builder4.c = strX9;
                            u0 u0Var = new u0(soundsFragment, 13, customSwitchPreference3);
                            builder4.g = strX8;
                            builder4.k = u0Var;
                            String strX11 = soundsFragment.x(R.string.cancel_title);
                            strX11.getClass();
                            oc ocVar = new oc(soundsFragment, 5);
                            builder4.h = strX11;
                            builder4.l = ocVar;
                            builder4.i = true;
                            soundsFragment.k0 = builder4.a();
                            return;
                        }
                    }
                    soundsFragment.z0().O(customSwitchPreference2.isChecked());
                    return;
                }
                return;
            case 8:
                String str12 = SoundsFragment.y0;
                boolean z = Logger.a;
                Log.d(Logger.Companion.a(), "onSpatialAudioToggle: setOnClickListener");
                ViewDataBinding viewDataBinding10 = soundsFragment.l0;
                viewDataBinding10.getClass();
                if (!((FragmentSoundBinding) viewDataBinding10).I.isFocusable()) {
                    Context contextS3 = soundsFragment.s();
                    Toast.makeText(contextS3 != null ? contextS3.getApplicationContext() : null, soundsFragment.x(R.string.spatial_audio_support_custom_message), 1).show();
                    return;
                }
                soundsFragment.y0();
                if (!Intrinsics.a(DolbyUtil.a(soundsFragment.d0()), "com.motorola.dolby.dolbyui") || State.h(soundsFragment.d0())) {
                    soundsFragment.y0();
                    Context contextD0 = soundsFragment.d0();
                    String str13 = DolbyUtil.b;
                    Intent intentB = DolbyUtil.b(contextD0);
                    if (!DolbyUtil.c(contextD0, intentB)) {
                        Log.w(str13, "No activity found to handle audio effects intent: " + intentB);
                        return;
                    } else {
                        try {
                            contextD0.startActivity(intentB, null);
                            return;
                        } catch (Exception e) {
                            Log.w(str13, "Failed to start activity for intent: " + intentB, e);
                            return;
                        }
                    }
                }
                String strX12 = soundsFragment.x(R.string.dolby_disable_dialog_postive_button);
                strX12.getClass();
                String strX13 = soundsFragment.x(R.string.dolby_disable_dialog_message);
                strX13.getClass();
                AdaptiveAlertDialog.Builder builder5 = new AdaptiveAlertDialog.Builder(soundsFragment.d0());
                String strX14 = soundsFragment.x(R.string.dolby_disable_dialog_title);
                strX14.getClass();
                builder5.b = strX14;
                builder5.c = strX13;
                oc ocVar2 = new oc(soundsFragment, i2);
                builder5.g = strX12;
                builder5.k = ocVar2;
                String strX15 = soundsFragment.x(R.string.cancel_title);
                strX15.getClass();
                oc ocVar3 = new oc(soundsFragment, i3);
                builder5.h = strX15;
                builder5.l = ocVar3;
                builder5.i = true;
                soundsFragment.k0 = builder5.a();
                return;
            default:
                String str14 = SoundsFragment.y0;
                if (view instanceof CustomSwitchPreference) {
                    BudsDetailedInfoViewModel budsDetailedInfoViewModelZ3 = soundsFragment.z0();
                    boolean zIsChecked7 = ((CustomSwitchPreference) view).isChecked();
                    MutableLiveData mutableLiveData4 = budsDetailedInfoViewModelZ3.a0;
                    String str15 = BudsDetailedInfoViewModel.D1;
                    e3.A("value is ", str15, zIsChecked7);
                    if (zIsChecked7) {
                        if (e3.c(budsDetailedInfoViewModelZ3, budsDetailedInfoViewModelZ3.E(), 21, 1) == 0) {
                            Log.d(str15, "onVolumeBoostToggled turned on successfully");
                            mutableLiveData4.i(Boolean.TRUE);
                            return;
                        } else {
                            Log.d(str15, "failed to set onVolumeBoostToggled");
                            mutableLiveData4.i(Boolean.FALSE);
                            return;
                        }
                    }
                    if (e3.c(budsDetailedInfoViewModelZ3, budsDetailedInfoViewModelZ3.E(), 21, 0) == 0) {
                        Log.d(str15, "onVolumeBoost Tooled turned off successfully");
                        mutableLiveData4.i(Boolean.FALSE);
                        return;
                    } else {
                        Log.d(str15, "failed to set onVolumeBoost Toggled");
                        mutableLiveData4.i(Boolean.TRUE);
                        return;
                    }
                }
                return;
        }
    }
}
