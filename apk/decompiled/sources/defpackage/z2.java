package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.icu.util.MeasureUnit;
import android.icu.util.TimeUnit;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.databinding.ViewDataBinding;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.motorola.budslib.kmp.sdk.constant.configs.DangerDetectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.InCaseConfig;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.ConnectionState;
import com.motorola.motobuds.common.MotoBudsModel;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.databinding.FragmentBudsDetailsBinding;
import com.motorola.motobuds.layouts.CustomSwitchPreference;
import com.motorola.motobuds.reflect.SystemProperties;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import com.motorola.motobuds.ui.fragment.BudsDetailFragment;
import com.motorola.motobuds.ui.fragment.EarCanalTestDialog;
import com.motorola.motobuds.ui.window.ParkerPostureRepository;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import com.motorola.motobuds.widget.WidgetUtil;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z2 implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ BudsDetailFragment g;

    public /* synthetic */ z2(BudsDetailFragment budsDetailFragment, int i) {
        this.f = i;
        this.g = budsDetailFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        EarCanalTestDialog earCanalTestDialog;
        EarCanalTestDialog earCanalTestDialog2;
        EarCanalTestDialog earCanalTestDialog3;
        boolean z;
        int i;
        int i2 = this.f;
        int i3 = 8;
        Unit unit = Unit.a;
        BudsDetailFragment budsDetailFragment = this.g;
        switch (i2) {
            case 0:
                Boolean bool = (Boolean) obj;
                Log.d(BudsDetailFragment.Q0, "setupDeviceConnection: bluetooth on: " + bool);
                if (!bool.booleanValue()) {
                    budsDetailFragment.F0(false);
                    budsDetailFragment.C0(false);
                }
                break;
            case 1:
                Boolean bool2 = (Boolean) obj;
                Log.d(BudsDetailFragment.Q0, "setupDeviceConnection: device connected: " + bool2);
                if (!bool2.booleanValue()) {
                    budsDetailFragment.F0(false);
                    budsDetailFragment.C0(false);
                    budsDetailFragment.N0(ConnectionState.h);
                } else if (bool2.booleanValue()) {
                    ViewDataBinding viewDataBinding = budsDetailFragment.l0;
                    viewDataBinding.getClass();
                    if (Intrinsics.a(((FragmentBudsDetailsBinding) viewDataBinding).J, Boolean.FALSE)) {
                        budsDetailFragment.N0(ConnectionState.g);
                    }
                }
                break;
            case 2:
                String str = BudsDetailFragment.Q0;
                if (((Boolean) obj).booleanValue() && budsDetailFragment.G0 == ConnectionState.g) {
                    budsDetailFragment.B0().A();
                }
                break;
            case 3:
                Integer num = (Integer) obj;
                Log.d(BudsDetailFragment.Q0, "EarCanalTestState observe: " + num);
                if (num != null && num.intValue() == 4) {
                    EarCanalTestDialog earCanalTestDialog4 = budsDetailFragment.z0;
                    if (earCanalTestDialog4 != null && earCanalTestDialog4.D() && (earCanalTestDialog3 = budsDetailFragment.z0) != null) {
                        earCanalTestDialog3.n0();
                    }
                    EarCanalTestDialog earCanalTestDialogA = EarCanalTestDialog.Companion.a(num.intValue());
                    budsDetailFragment.z0 = earCanalTestDialogA;
                    earCanalTestDialogA.n0 = false;
                    Dialog dialog = earCanalTestDialogA.s0;
                    if (dialog != null) {
                        dialog.setCancelable(false);
                    }
                    if (budsDetailFragment.D() && !budsDetailFragment.A0().f().getBoolean("test_fail_flag", false)) {
                        EarCanalTestDialog earCanalTestDialog5 = budsDetailFragment.z0;
                        if (earCanalTestDialog5 != null) {
                            earCanalTestDialog5.s0(budsDetailFragment.r(), "EarCanalTestDialog");
                        }
                        budsDetailFragment.A0().D(true);
                    }
                } else if (num != null && num.intValue() == 7) {
                    EarCanalTestDialog earCanalTestDialog6 = budsDetailFragment.z0;
                    if (earCanalTestDialog6 != null) {
                        earCanalTestDialog6.o0(false, false);
                    }
                    if (budsDetailFragment.D()) {
                        ViewDataBinding viewDataBinding2 = budsDetailFragment.l0;
                        viewDataBinding2.getClass();
                        ((FragmentBudsDetailsBinding) viewDataBinding2).z.z.setChecked(true);
                        Context contextS = budsDetailFragment.s();
                        Toast.makeText(contextS != null ? contextS.getApplicationContext() : null, R.string.adaptive_title_pass, 1).show();
                        budsDetailFragment.B0().V(2);
                        budsDetailFragment.A0().D(true);
                    }
                } else if (((num != null && num.intValue() == 0) || ((num != null && num.intValue() == 3) || (num != null && num.intValue() == 2))) && (earCanalTestDialog = budsDetailFragment.z0) != null && earCanalTestDialog.D() && (earCanalTestDialog2 = budsDetailFragment.z0) != null) {
                    earCanalTestDialog2.n0();
                }
                break;
            case 4:
                String str2 = BudsDetailFragment.Q0;
                if (Intrinsics.a((Boolean) obj, Boolean.FALSE)) {
                    ViewDataBinding viewDataBinding3 = budsDetailFragment.l0;
                    viewDataBinding3.getClass();
                    ((FragmentBudsDetailsBinding) viewDataBinding3).z.z.setChecked(false);
                }
                break;
            case 5:
                String str3 = BudsDetailFragment.Q0;
                ViewDataBinding viewDataBinding4 = budsDetailFragment.l0;
                viewDataBinding4.getClass();
                ((FragmentBudsDetailsBinding) viewDataBinding4).z.z.setChecked(!Intrinsics.a((Boolean) obj, Boolean.FALSE));
                break;
            case 6:
                Boolean bool3 = (Boolean) obj;
                String str4 = BudsDetailFragment.Q0;
                ViewDataBinding viewDataBinding5 = budsDetailFragment.l0;
                viewDataBinding5.getClass();
                CustomSwitchPreference customSwitchPreference = ((FragmentBudsDetailsBinding) viewDataBinding5).E.L;
                bool3.getClass();
                customSwitchPreference.setChecked(bool3.booleanValue());
                FragmentActivity fragmentActivityE = budsDetailFragment.e();
                BudsDetailedInfoActivity budsDetailedInfoActivity = fragmentActivityE instanceof BudsDetailedInfoActivity ? (BudsDetailedInfoActivity) fragmentActivityE : null;
                if (budsDetailedInfoActivity != null) {
                    Object obj2 = budsDetailedInfoActivity.Q().n1.g;
                    MotoBudsModel.Companion companion = MotoBudsModel.i;
                    if (Intrinsics.a(obj2, "XT2545-1")) {
                        Object objD = budsDetailedInfoActivity.Q().e0.d();
                        Boolean bool4 = Boolean.TRUE;
                        boolean zA = Intrinsics.a(objD, bool4);
                        boolean zA2 = Intrinsics.a(budsDetailedInfoActivity.Q().y0.d(), bool4);
                        z = budsDetailedInfoActivity.Q().G() == 15;
                        Log.d(BudsDetailedInfoActivity.t0, "turnOffMutuallyExclusiveFeatures:isDualConnectionEnabled: " + zA + " isCaseRecordingEnabled: " + zA2 + " isMotoAiSelected: " + z);
                        if (zA && (zA2 || z)) {
                            budsDetailedInfoActivity.Q().a0(false);
                            budsDetailedInfoActivity.Q().L(false);
                            budsDetailedInfoActivity.b0();
                        }
                    }
                }
                break;
            case 7:
                String str5 = (String) obj;
                String str6 = BudsDetailFragment.Q0;
                String str7 = (String) budsDetailFragment.B0().p1.g;
                if (str7 == null) {
                    str7 = "";
                }
                if (str5 != null && str5.length() != 0) {
                    ParkerPostureRepository.i.setValue(new Pair(str5, str7));
                }
                break;
            case 8:
                String str8 = BudsDetailFragment.Q0;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                ViewDataBinding viewDataBinding6 = budsDetailFragment.l0;
                if (zBooleanValue) {
                    viewDataBinding6.getClass();
                    ((FragmentBudsDetailsBinding) viewDataBinding6).E.L.setAlpha(0.32f);
                } else {
                    viewDataBinding6.getClass();
                    ((FragmentBudsDetailsBinding) viewDataBinding6).E.L.setAlpha(1.0f);
                }
                break;
            case 9:
                DangerDetectionConfig dangerDetectionConfig = (DangerDetectionConfig) obj;
                String str9 = BudsDetailFragment.Q0;
                if (dangerDetectionConfig != null) {
                    ViewDataBinding viewDataBinding7 = budsDetailFragment.l0;
                    viewDataBinding7.getClass();
                    ((FragmentBudsDetailsBinding) viewDataBinding7).E.K.setChecked(dangerDetectionConfig.c == 1);
                }
                break;
            case 10:
                Boolean bool5 = (Boolean) obj;
                Log.d(BudsDetailFragment.Q0, "CaseRecording status from library: " + bool5);
                ViewDataBinding viewDataBinding8 = budsDetailFragment.l0;
                viewDataBinding8.getClass();
                CustomSwitchPreference customSwitchPreference2 = ((FragmentBudsDetailsBinding) viewDataBinding8).E.H;
                bool5.getClass();
                customSwitchPreference2.setChecked(bool5.booleanValue());
                break;
            case 11:
                Integer num2 = (Integer) obj;
                Log.d(BudsDetailFragment.Q0, "setupDeviceDetails: case " + num2);
                if (num2 != null) {
                    int iIntValue = num2.intValue();
                    ViewDataBinding viewDataBinding9 = budsDetailFragment.l0;
                    viewDataBinding9.getClass();
                    ((FragmentBudsDetailsBinding) viewDataBinding9).C.B(Boolean.valueOf(iIntValue >= 0));
                }
                Set set = Utils.a;
                Context contextD0 = budsDetailFragment.d0();
                String address = budsDetailFragment.B0().B().getAddress();
                address.getClass();
                if (!Utils.k(contextD0, address)) {
                    WidgetUtil.h(budsDetailFragment.d0(), budsDetailFragment.B0().B());
                }
                break;
            case 12:
                Integer num3 = (Integer) obj;
                Log.d(BudsDetailFragment.Q0, "setupDeviceDetails: left " + num3);
                if (num3 != null) {
                    int iIntValue2 = num3.intValue();
                    ViewDataBinding viewDataBinding10 = budsDetailFragment.l0;
                    viewDataBinding10.getClass();
                    ((FragmentBudsDetailsBinding) viewDataBinding10).C.C(Boolean.valueOf(iIntValue2 >= 0));
                }
                Set set2 = Utils.a;
                Context contextD1 = budsDetailFragment.d0();
                String address2 = budsDetailFragment.B0().B().getAddress();
                address2.getClass();
                if (!Utils.k(contextD1, address2)) {
                    WidgetUtil.h(budsDetailFragment.d0(), budsDetailFragment.B0().B());
                }
                break;
            case 13:
                Integer num4 = (Integer) obj;
                Log.d(BudsDetailFragment.Q0, "setupDeviceDetails: right " + num4);
                if (num4 != null) {
                    int iIntValue3 = num4.intValue();
                    ViewDataBinding viewDataBinding11 = budsDetailFragment.l0;
                    viewDataBinding11.getClass();
                    ((FragmentBudsDetailsBinding) viewDataBinding11).C.D(Boolean.valueOf(iIntValue3 >= 0));
                }
                Set set3 = Utils.a;
                Context contextD2 = budsDetailFragment.d0();
                String address3 = budsDetailFragment.B0().B().getAddress();
                address3.getClass();
                if (!Utils.k(contextD2, address3)) {
                    WidgetUtil.h(budsDetailFragment.d0(), budsDetailFragment.B0().B());
                }
                break;
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                InCaseConfig inCaseConfig = (InCaseConfig) obj;
                String str10 = BudsDetailFragment.Q0;
                if (inCaseConfig != null) {
                    boolean z2 = inCaseConfig.b == 1;
                    z = inCaseConfig.c == 1;
                    Log.d(BudsDetailFragment.Q0, "in-case: L=" + z2 + " R=" + z);
                    ViewDataBinding viewDataBinding12 = budsDetailFragment.l0;
                    viewDataBinding12.getClass();
                    LinearLayout linearLayout = ((FragmentBudsDetailsBinding) viewDataBinding12).C.B.D;
                    if (z2 && z) {
                        i3 = 0;
                    }
                    linearLayout.setVisibility(i3);
                }
                break;
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                String str11 = BudsDetailFragment.Q0;
                Set set4 = Utils.a;
                Context contextD3 = budsDetailFragment.d0();
                String address4 = budsDetailFragment.B0().B().getAddress();
                address4.getClass();
                if (!Utils.k(contextD3, address4)) {
                    WidgetUtil.h(budsDetailFragment.d0(), budsDetailFragment.B0().B());
                }
                break;
            case 16:
                Boolean bool6 = (Boolean) obj;
                String str12 = BudsDetailFragment.Q0;
                ViewDataBinding viewDataBinding13 = budsDetailFragment.l0;
                viewDataBinding13.getClass();
                MaterialSwitch materialSwitch = ((FragmentBudsDetailsBinding) viewDataBinding13).z.N;
                bool6.getClass();
                materialSwitch.setChecked(bool6.booleanValue());
                break;
            case 17:
                Boolean bool7 = (Boolean) obj;
                String str13 = BudsDetailFragment.Q0;
                ViewDataBinding viewDataBinding14 = budsDetailFragment.l0;
                viewDataBinding14.getClass();
                MaterialSwitch materialSwitch2 = ((FragmentBudsDetailsBinding) viewDataBinding14).z.M;
                bool7.getClass();
                materialSwitch2.setChecked(bool7.booleanValue());
                break;
            case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                Boolean bool8 = (Boolean) obj;
                String str14 = BudsDetailFragment.Q0;
                ViewDataBinding viewDataBinding15 = budsDetailFragment.l0;
                viewDataBinding15.getClass();
                CustomSwitchPreference customSwitchPreference3 = ((FragmentBudsDetailsBinding) viewDataBinding15).E.I;
                bool8.getClass();
                customSwitchPreference3.setChecked(bool8.booleanValue());
                break;
            case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                Integer num5 = (Integer) obj;
                String str15 = BudsDetailFragment.Q0;
                ViewDataBinding viewDataBinding16 = budsDetailFragment.l0;
                viewDataBinding16.getClass();
                SeekBar seekBar = ((FragmentBudsDetailsBinding) viewDataBinding16).E.G;
                num5.getClass();
                seekBar.setProgress(num5.intValue());
                budsDetailFragment.B0();
                int iIntValue4 = num5.intValue();
                String str16 = BudsDetailedInfoViewModel.D1;
                int iC = RangesKt.c(iIntValue4, 0, 14) + 6;
                ViewDataBinding viewDataBinding17 = budsDetailFragment.l0;
                viewDataBinding17.getClass();
                TextView textView = ((FragmentBudsDetailsBinding) viewDataBinding17).E.M;
                Integer numValueOf = Integer.valueOf(iC);
                TimeUnit timeUnit = MeasureUnit.SECOND;
                timeUnit.getClass();
                textView.setText(Utils.c(numValueOf, timeUnit));
                break;
            case 20:
                String str17 = BudsDetailFragment.Q0;
                if (((Boolean) obj).booleanValue()) {
                    Set set5 = Utils.a;
                    String str18 = SystemProperties.a;
                    if (Boolean.parseBoolean(SystemProperties.Companion.a("persist.mot_bt.phone_audio_crystal_talk", "false"))) {
                        i3 = 0;
                    }
                }
                ViewDataBinding viewDataBinding18 = budsDetailFragment.l0;
                viewDataBinding18.getClass();
                ((FragmentBudsDetailsBinding) viewDataBinding18).E.J.setVisibility(i3);
                ViewDataBinding viewDataBinding19 = budsDetailFragment.l0;
                viewDataBinding19.getClass();
                ((FragmentBudsDetailsBinding) viewDataBinding19).E.E.setVisibility(i3);
                break;
            case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                BudsDetailedInfoViewModel.AncState ancState = (BudsDetailedInfoViewModel.AncState) obj;
                budsDetailFragment.t0 = true;
                int i4 = ancState.a;
                if (i4 == 0) {
                    i = R.id.rbNoiseCancellationOff;
                } else if (i4 != 1) {
                    i = i4 != 2 ? budsDetailFragment.u0 : R.id.rbTransparency;
                } else {
                    i = ancState.b == 1 ? R.id.rbAdaptive : R.id.rbNoiseCancellation;
                }
                budsDetailFragment.u0 = i;
                ViewDataBinding viewDataBinding20 = budsDetailFragment.l0;
                viewDataBinding20.getClass();
                RadioButton radioButton = (RadioButton) ((FragmentBudsDetailsBinding) viewDataBinding20).z.J.findViewById(i);
                if (radioButton != null) {
                    if (!radioButton.isChecked()) {
                        radioButton.setChecked(true);
                    }
                    radioButton.refreshDrawableState();
                } else {
                    ViewDataBinding viewDataBinding21 = budsDetailFragment.l0;
                    viewDataBinding21.getClass();
                    if (((FragmentBudsDetailsBinding) viewDataBinding21).z.J.getCheckedRadioButtonId() != i) {
                        ViewDataBinding viewDataBinding22 = budsDetailFragment.l0;
                        viewDataBinding22.getClass();
                        ((FragmentBudsDetailsBinding) viewDataBinding22).z.J.check(i);
                    }
                }
                ViewDataBinding viewDataBinding23 = budsDetailFragment.l0;
                viewDataBinding23.getClass();
                int childCount = ((FragmentBudsDetailsBinding) viewDataBinding23).z.J.getChildCount();
                int i5 = 0;
                while (true) {
                    if (i5 < childCount) {
                        ViewDataBinding viewDataBinding24 = budsDetailFragment.l0;
                        viewDataBinding24.getClass();
                        View childAt = ((FragmentBudsDetailsBinding) viewDataBinding24).z.J.getChildAt(i5);
                        RadioButton radioButton2 = childAt instanceof RadioButton ? (RadioButton) childAt : null;
                        if (radioButton2 == null || !radioButton2.isChecked()) {
                            i5++;
                        }
                    } else {
                        i5 = -1;
                    }
                }
                if (i5 == -1 && budsDetailFragment.u0 != -1) {
                    ViewDataBinding viewDataBinding25 = budsDetailFragment.l0;
                    viewDataBinding25.getClass();
                    int childCount2 = ((FragmentBudsDetailsBinding) viewDataBinding25).z.J.getChildCount();
                    for (int i6 = 0; i6 < childCount2; i6++) {
                        ViewDataBinding viewDataBinding26 = budsDetailFragment.l0;
                        viewDataBinding26.getClass();
                        View childAt2 = ((FragmentBudsDetailsBinding) viewDataBinding26).z.J.getChildAt(i6);
                        if (childAt2.getId() == budsDetailFragment.u0) {
                            RadioButton radioButton3 = childAt2 instanceof RadioButton ? (RadioButton) childAt2 : null;
                            if (radioButton3 != null && !radioButton3.isChecked()) {
                                budsDetailFragment.t0 = true;
                                radioButton3.setChecked(true);
                                radioButton3.refreshDrawableState();
                                budsDetailFragment.t0 = false;
                            }
                            i5 = i6;
                        }
                    }
                }
                ViewDataBinding viewDataBinding27 = budsDetailFragment.l0;
                viewDataBinding27.getClass();
                int childCount3 = ((FragmentBudsDetailsBinding) viewDataBinding27).z.A.getChildCount();
                int i7 = 0;
                while (i7 < childCount3) {
                    ViewDataBinding viewDataBinding28 = budsDetailFragment.l0;
                    viewDataBinding28.getClass();
                    ((FragmentBudsDetailsBinding) viewDataBinding28).z.A.getChildAt(i7).setVisibility(i5 == i7 ? 0 : 4);
                    i7++;
                }
                budsDetailFragment.t0 = false;
                Set set6 = Utils.a;
                Context contextD4 = budsDetailFragment.d0();
                String address5 = budsDetailFragment.B0().B().getAddress();
                address5.getClass();
                if (!Utils.k(contextD4, address5)) {
                    WidgetUtil.h(budsDetailFragment.d0(), budsDetailFragment.B0().B());
                }
                break;
            case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                String str19 = BudsDetailFragment.Q0;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                ViewDataBinding viewDataBinding29 = budsDetailFragment.l0;
                if (zBooleanValue2) {
                    viewDataBinding29.getClass();
                    ((FragmentBudsDetailsBinding) viewDataBinding29).E.B.setVisibility(0);
                } else {
                    viewDataBinding29.getClass();
                    ((FragmentBudsDetailsBinding) viewDataBinding29).E.B.setVisibility(8);
                }
                break;
            default:
                String str20 = BudsDetailFragment.Q0;
                ViewDataBinding viewDataBinding30 = budsDetailFragment.l0;
                viewDataBinding30.getClass();
                ((FragmentBudsDetailsBinding) viewDataBinding30).E.K.setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
                break;
        }
        return unit;
    }
}
