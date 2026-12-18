package com.motorola.motobuds.ui.fragment;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.cardview.widget.CardView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.Observable;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.NavArgsLazy;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.metrics.Attributes;
import com.motorola.buds.core.metrics.MetricsManager;
import com.motorola.buds.core.utils.PermissionUtils;
import com.motorola.budslib.kmp.sdk.constant.configs.EqualiserConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.SpatialAudioConfig;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.BudsAccentColorManager;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.databinding.FragmentSoundBinding;
import com.motorola.motobuds.dolby.DolbyUtil;
import com.motorola.motobuds.dolby.contract.State;
import com.motorola.motobuds.features.BudsFeature;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.features.DeviceVariation;
import com.motorola.motobuds.layouts.CustomPreference;
import com.motorola.motobuds.layouts.CustomSwitchPreference;
import com.motorola.motobuds.ui.dialog.AdaptiveAlertDialog;
import com.motorola.motobuds.ui.fragment.SoundsFragment;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.c3;
import defpackage.c4;
import defpackage.h9;
import defpackage.nc;
import defpackage.oc;
import defpackage.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/SoundsFragment;", "Lcom/motorola/motobuds/ui/fragment/BaseFragment;", "Lcom/motorola/motobuds/databinding/FragmentSoundBinding;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class SoundsFragment extends Hilt_SoundsFragment<FragmentSoundBinding> {
    public static final String y0;
    public DeviceClientImpl t0;
    public MotoBudsPreferencesManager u0;
    public DolbyUtil v0;
    public BudsFeatureManager w0;
    public final ViewModelLazy r0 = new ViewModelLazy(Reflection.a(BudsDetailedInfoViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.SoundsFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.SoundsFragment$special$$inlined$activityViewModels$default$3
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.SoundsFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().j();
        }
    });
    public final NavArgsLazy s0 = new NavArgsLazy(Reflection.a(SoundsFragmentArgs.class), new Function0<Bundle>() { // from class: com.motorola.motobuds.ui.fragment.SoundsFragment$special$$inlined$navArgs$1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            SoundsFragment soundsFragment = this.f;
            Bundle bundle = soundsFragment.l;
            if (bundle != null) {
                return bundle;
            }
            h9.v(soundsFragment, " has null arguments", "Fragment ");
            return null;
        }
    });
    public final SoundsFragment$modelIdCallback$1 x0 = new Observable.OnPropertyChangedCallback() { // from class: com.motorola.motobuds.ui.fragment.SoundsFragment$modelIdCallback$1
        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public final void e(int i, Observable observable) {
            FragmentActivity fragmentActivityE;
            String str = SoundsFragment.y0;
            SoundsFragment soundsFragment = this.f;
            String str2 = (String) soundsFragment.z0().n1.g;
            if (str2 == null || (fragmentActivityE = soundsFragment.e()) == null) {
                return;
            }
            fragmentActivityE.runOnUiThread(new q(soundsFragment, 20, str2));
        }
    };

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/SoundsFragment$Companion;", "", "", "TAG", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        boolean z = Logger.a;
        y0 = Logger.Companion.a();
    }

    public static void B0(CustomPreference customPreference) {
        ViewParent parent = customPreference.getParent();
        LinearLayoutCompat linearLayoutCompat = parent instanceof LinearLayoutCompat ? (LinearLayoutCompat) parent : null;
        if (linearLayoutCompat != null) {
            linearLayoutCompat.removeView(customPreference);
            linearLayoutCompat.addView(customPreference);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032 A[RETURN] */
    public final boolean A0(String str) {
        if (str == null) {
            return true;
        }
        List listB = x0().b.b(str);
        if (!listB.isEmpty()) {
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                if (((DeviceVariation) it.next()).isMutualExclusionRequired()) {
                }
            }
            if (listB.isEmpty()) {
                return false;
            }
        } else if (listB.isEmpty()) {
            return false;
        }
        return true;
    }

    public final void C0() {
        String strX = x(R.string.go_to_bt);
        strX.getClass();
        String strX2 = x(R.string.hi_res_failed);
        strX2.getClass();
        AdaptiveAlertDialog.Builder builder = new AdaptiveAlertDialog.Builder(d0());
        String strX3 = x(R.string.hi_res_failed_title);
        strX3.getClass();
        builder.b = strX3;
        builder.c = strX2;
        builder.d = true;
        oc ocVar = new oc(this, 2);
        builder.g = strX;
        builder.k = ocVar;
        String strX4 = x(R.string.cancel_title);
        strX4.getClass();
        oc ocVar2 = new oc(this, 3);
        builder.h = strX4;
        builder.l = ocVar2;
        builder.i = false;
        builder.m = new oc(this, 4);
        this.k0 = builder.a();
    }

    public final void D0(String str) {
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentSoundBinding) viewDataBinding).D.setVisibility(x0().f(str, BudsFeature.AUTO_VOLUME, null) ? 0 : 8);
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        ((FragmentSoundBinding) viewDataBinding2).H.setVisibility(x0().f(str, BudsFeature.GAME_MODE, null) ? 0 : 8);
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        ((FragmentSoundBinding) viewDataBinding3).G.setVisibility(x0().f(str, BudsFeature.LEAKAGE_COMPENSATION, null) ? 0 : 8);
        if (!A0(str)) {
            ViewDataBinding viewDataBinding4 = this.l0;
            viewDataBinding4.getClass();
            ((FragmentSoundBinding) viewDataBinding4).H.setSummary(x(R.string.gaming_mode_content));
        }
        u0();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x023b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0263  */
    /* JADX WARN: Code duplicated, block: B:29:0x0268  */
    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        CustomPreference customPreference;
        LinearLayoutCompat linearLayoutCompat;
        layoutInflater.getClass();
        final int i = 0;
        ViewDataBinding viewDataBindingB = DataBindingUtil.b(layoutInflater, R.layout.fragment_sound, viewGroup, false, null);
        this.l0 = viewDataBindingB;
        viewDataBindingB.getClass();
        z0();
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentSoundBinding) viewDataBinding).w(A());
        z0().t0.e(A(), new SoundsFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: mc
            public final /* synthetic */ SoundsFragment g;

            {
                this.g = this;
            }

            /* JADX WARN: Code duplicated, block: B:69:0x028d  */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                String str;
                int i2 = i;
                Unit unit = Unit.a;
                SoundsFragment soundsFragment = this.g;
                switch (i2) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        String str2 = SoundsFragment.y0;
                        if (soundsFragment.z0().Y0 && soundsFragment.z0().O(soundsFragment.z0().Z0) == 0) {
                            if (soundsFragment.z0().Z0 && !soundsFragment.z0().a1 && soundsFragment.z0().b1) {
                                Context contextS = soundsFragment.s();
                                Toast.makeText(contextS != null ? contextS.getApplicationContext() : null, R.string.low_latency_on, 1).show();
                            } else if (!soundsFragment.z0().Z0 && soundsFragment.z0().a1 && soundsFragment.z0().b1) {
                                Context contextS2 = soundsFragment.s();
                                Toast.makeText(contextS2 != null ? contextS2.getApplicationContext() : null, R.string.hi_res_on, 1).show();
                            }
                            soundsFragment.z0().Y0 = false;
                        }
                        ViewDataBinding viewDataBinding2 = soundsFragment.l0;
                        viewDataBinding2.getClass();
                        ((FragmentSoundBinding) viewDataBinding2).z(bool);
                        if (bool.booleanValue()) {
                            ViewDataBinding viewDataBinding3 = soundsFragment.l0;
                            viewDataBinding3.getClass();
                            CardView cardView = ((FragmentSoundBinding) viewDataBinding3).C;
                            cardView.getClass();
                            if (cardView.getVisibility() == 0) {
                                ViewDataBinding viewDataBinding4 = soundsFragment.l0;
                                viewDataBinding4.getClass();
                                ((FragmentSoundBinding) viewDataBinding4).C.setVisibility(8);
                            }
                        }
                        if (bool.booleanValue() && (str = (String) soundsFragment.z0().n1.g) != null) {
                            soundsFragment.D0(str);
                            soundsFragment.v0();
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        String str3 = SoundsFragment.y0;
                        String str4 = (String) soundsFragment.z0().n1.g;
                        if (str4 != null) {
                            if (soundsFragment.x0().f(str4, BudsFeature.HI_RES, null) && num != null && num.intValue() == 1) {
                                ViewDataBinding viewDataBinding5 = soundsFragment.l0;
                                viewDataBinding5.getClass();
                                ((FragmentSoundBinding) viewDataBinding5).F.setVisibility(0);
                            } else {
                                ViewDataBinding viewDataBinding6 = soundsFragment.l0;
                                viewDataBinding6.getClass();
                                ((FragmentSoundBinding) viewDataBinding6).F.setVisibility(8);
                            }
                            soundsFragment.u0();
                        }
                        break;
                    case 2:
                        Boolean bool2 = (Boolean) obj;
                        String str5 = SoundsFragment.y0;
                        bool2.getClass();
                        boolean zBooleanValue = bool2.booleanValue();
                        ViewDataBinding viewDataBinding7 = soundsFragment.l0;
                        viewDataBinding7.getClass();
                        ((FragmentSoundBinding) viewDataBinding7).F.setChecked(zBooleanValue);
                        if (zBooleanValue) {
                            soundsFragment.z0();
                            ViewDataBinding viewDataBinding8 = soundsFragment.l0;
                            viewDataBinding8.getClass();
                            CardView cardView2 = ((FragmentSoundBinding) viewDataBinding8).C;
                            cardView2.getClass();
                            if (cardView2.getVisibility() == 0) {
                                ViewDataBinding viewDataBinding9 = soundsFragment.l0;
                                viewDataBinding9.getClass();
                                ((FragmentSoundBinding) viewDataBinding9).C.setVisibility(8);
                            }
                            ViewDataBinding viewDataBinding10 = soundsFragment.l0;
                            viewDataBinding10.getClass();
                            ((FragmentSoundBinding) viewDataBinding10).z(Boolean.TRUE);
                            soundsFragment.z0();
                        } else {
                            soundsFragment.z0();
                            ViewDataBinding viewDataBinding11 = soundsFragment.l0;
                            viewDataBinding11.getClass();
                            CardView cardView3 = ((FragmentSoundBinding) viewDataBinding11).C;
                            cardView3.getClass();
                            boolean z = cardView3.getVisibility() == 0;
                            Object objD = soundsFragment.z0().t0.d();
                            Boolean bool3 = Boolean.TRUE;
                            boolean zA = Intrinsics.a(objD, bool3);
                            boolean zA0 = soundsFragment.A0((String) soundsFragment.z0().n1.g);
                            if (!z) {
                                if (Intrinsics.a(soundsFragment.z0().c1, bool3) && !soundsFragment.z0().Y0 && zA && !soundsFragment.z0().X0 && !soundsFragment.z0().W0) {
                                    soundsFragment.z0();
                                    soundsFragment.C0();
                                }
                                if (soundsFragment.z0().X0) {
                                    soundsFragment.z0().X0 = false;
                                    ViewDataBinding viewDataBinding12 = soundsFragment.l0;
                                    viewDataBinding12.getClass();
                                    ((FragmentSoundBinding) viewDataBinding12).z(bool3);
                                    soundsFragment.z0();
                                }
                            } else if (!zA0) {
                                ViewDataBinding viewDataBinding13 = soundsFragment.l0;
                                viewDataBinding13.getClass();
                                ((FragmentSoundBinding) viewDataBinding13).C.setVisibility(8);
                                ViewDataBinding viewDataBinding14 = soundsFragment.l0;
                                viewDataBinding14.getClass();
                                ((FragmentSoundBinding) viewDataBinding14).z(bool3);
                                if (soundsFragment.z0().X0) {
                                    soundsFragment.z0().X0 = false;
                                    soundsFragment.z0();
                                } else {
                                    ViewDataBinding viewDataBinding15 = soundsFragment.l0;
                                    viewDataBinding15.getClass();
                                    if (((FragmentSoundBinding) viewDataBinding15).H.isChecked()) {
                                        soundsFragment.z0().X0 = false;
                                        soundsFragment.z0();
                                    } else {
                                        soundsFragment.z0();
                                        soundsFragment.C0();
                                    }
                                }
                            }
                        }
                        soundsFragment.z0().c1 = bool2;
                        break;
                    case 3:
                        Boolean bool4 = (Boolean) obj;
                        String str6 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding16 = soundsFragment.l0;
                        viewDataBinding16.getClass();
                        CustomSwitchPreference customSwitchPreference = ((FragmentSoundBinding) viewDataBinding16).H;
                        bool4.getClass();
                        customSwitchPreference.setChecked(bool4.booleanValue());
                        soundsFragment.z0().W0 = false;
                        if (!bool4.booleanValue()) {
                            ViewDataBinding viewDataBinding17 = soundsFragment.l0;
                            viewDataBinding17.getClass();
                            CardView cardView4 = ((FragmentSoundBinding) viewDataBinding17).C;
                            cardView4.getClass();
                            if (cardView4.getVisibility() == 0 && !soundsFragment.A0((String) soundsFragment.z0().n1.g)) {
                                ViewDataBinding viewDataBinding18 = soundsFragment.l0;
                                viewDataBinding18.getClass();
                                ((FragmentSoundBinding) viewDataBinding18).C.setVisibility(8);
                                ViewDataBinding viewDataBinding19 = soundsFragment.l0;
                                viewDataBinding19.getClass();
                                ((FragmentSoundBinding) viewDataBinding19).z(Boolean.TRUE);
                            }
                        }
                        break;
                    case 4:
                        Boolean bool5 = (Boolean) obj;
                        String str7 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding20 = soundsFragment.l0;
                        viewDataBinding20.getClass();
                        CustomSwitchPreference customSwitchPreference2 = ((FragmentSoundBinding) viewDataBinding20).D;
                        bool5.getClass();
                        customSwitchPreference2.setChecked(bool5.booleanValue());
                        break;
                    case 5:
                        Boolean bool6 = (Boolean) obj;
                        String str8 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding21 = soundsFragment.l0;
                        viewDataBinding21.getClass();
                        CustomSwitchPreference customSwitchPreference3 = ((FragmentSoundBinding) viewDataBinding21).E;
                        bool6.getClass();
                        customSwitchPreference3.setChecked(bool6.booleanValue());
                        break;
                    case 6:
                        Boolean bool7 = (Boolean) obj;
                        String str9 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding22 = soundsFragment.l0;
                        viewDataBinding22.getClass();
                        CustomSwitchPreference customSwitchPreference4 = ((FragmentSoundBinding) viewDataBinding22).G;
                        bool7.getClass();
                        customSwitchPreference4.setChecked(bool7.booleanValue());
                        break;
                    case 7:
                        String str10 = SoundsFragment.y0;
                        boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                        ViewDataBinding viewDataBinding23 = soundsFragment.l0;
                        if (!zBooleanValue2) {
                            viewDataBinding23.getClass();
                            ((FragmentSoundBinding) viewDataBinding23).F.setAlpha(1.0f);
                            ViewDataBinding viewDataBinding24 = soundsFragment.l0;
                            viewDataBinding24.getClass();
                            ((FragmentSoundBinding) viewDataBinding24).H.setAlpha(1.0f);
                        } else {
                            viewDataBinding23.getClass();
                            ((FragmentSoundBinding) viewDataBinding23).F.setAlpha(0.32f);
                            ViewDataBinding viewDataBinding25 = soundsFragment.l0;
                            viewDataBinding25.getClass();
                            ((FragmentSoundBinding) viewDataBinding25).H.setAlpha(0.32f);
                        }
                        break;
                    case 8:
                        String str11 = SoundsFragment.y0;
                        String str12 = (String) soundsFragment.z0().n1.g;
                        if (str12 != null) {
                            Boolean bool8 = (Boolean) soundsFragment.z0().Z.d();
                            boolean zBooleanValue3 = bool8 != null ? bool8.booleanValue() : false;
                            boolean zF = soundsFragment.x0().f(str12, BudsFeature.VOLUME_BOOST, Boolean.valueOf(zBooleanValue3));
                            Log.d(SoundsFragment.y0, "Volume Boost init: model: " + str12 + " India SKU: " + zBooleanValue3);
                            ViewDataBinding viewDataBinding26 = soundsFragment.l0;
                            if (zF) {
                                viewDataBinding26.getClass();
                                ((FragmentSoundBinding) viewDataBinding26).J.setVisibility(0);
                            } else {
                                viewDataBinding26.getClass();
                                ((FragmentSoundBinding) viewDataBinding26).J.setVisibility(8);
                            }
                            soundsFragment.u0();
                        }
                        break;
                    default:
                        Boolean bool9 = (Boolean) obj;
                        String str13 = SoundsFragment.y0;
                        boolean z2 = Logger.a;
                        Log.d(Logger.Companion.a(), "on volume boost selected " + bool9);
                        ViewDataBinding viewDataBinding27 = soundsFragment.l0;
                        viewDataBinding27.getClass();
                        CustomSwitchPreference customSwitchPreference5 = ((FragmentSoundBinding) viewDataBinding27).J;
                        bool9.getClass();
                        customSwitchPreference5.setChecked(bool9.booleanValue());
                        break;
                }
                return unit;
            }
        }));
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        final int i2 = 2;
        ((FragmentSoundBinding) viewDataBinding2).z.setOnClickListener(new c3(2));
        z0().n1.a(this.x0);
        String str = (String) z0().n1.g;
        if (str != null) {
            D0(str);
        }
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        String strX = x(R.string.sound_master);
        strX.getClass();
        budsActivityViewModelO0.j.i(strX);
        String str2 = (String) z0().n1.g;
        final int i3 = 1;
        if (str2 != null) {
            boolean z = (w().getConfiguration().uiMode & 48) == 32;
            ConcurrentHashMap concurrentHashMap = BudsAccentColorManager.a;
            int iA = BudsAccentColorManager.a(str2, (String) z0().p1.g, z);
            ViewDataBinding viewDataBinding3 = this.l0;
            viewDataBinding3.getClass();
            ((FragmentSoundBinding) viewDataBinding3).D.setSwitchTint(iA);
            ViewDataBinding viewDataBinding4 = this.l0;
            viewDataBinding4.getClass();
            ((FragmentSoundBinding) viewDataBinding4).F.setSwitchTint(iA);
            ViewDataBinding viewDataBinding5 = this.l0;
            viewDataBinding5.getClass();
            ((FragmentSoundBinding) viewDataBinding5).H.setSwitchTint(iA);
            ViewDataBinding viewDataBinding6 = this.l0;
            viewDataBinding6.getClass();
            ((FragmentSoundBinding) viewDataBinding6).J.setSwitchTint(iA);
            ViewDataBinding viewDataBinding7 = this.l0;
            viewDataBinding7.getClass();
            ((FragmentSoundBinding) viewDataBinding7).E.setSwitchTint(iA);
            ViewDataBinding viewDataBinding8 = this.l0;
            viewDataBinding8.getClass();
            ((FragmentSoundBinding) viewDataBinding8).G.setSwitchTint(iA);
        }
        ViewDataBinding viewDataBinding9 = this.l0;
        viewDataBinding9.getClass();
        ((FragmentSoundBinding) viewDataBinding9).H.setOnCheckedChangeListener(new c4(i2, this));
        z0().O.e(A(), new SoundsFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: mc
            public final /* synthetic */ SoundsFragment g;

            {
                this.g = this;
            }

            /* JADX WARN: Code duplicated, block: B:69:0x028d  */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                String str3;
                int i4 = i2;
                Unit unit = Unit.a;
                SoundsFragment soundsFragment = this.g;
                switch (i4) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        String str4 = SoundsFragment.y0;
                        if (soundsFragment.z0().Y0 && soundsFragment.z0().O(soundsFragment.z0().Z0) == 0) {
                            if (soundsFragment.z0().Z0 && !soundsFragment.z0().a1 && soundsFragment.z0().b1) {
                                Context contextS = soundsFragment.s();
                                Toast.makeText(contextS != null ? contextS.getApplicationContext() : null, R.string.low_latency_on, 1).show();
                            } else if (!soundsFragment.z0().Z0 && soundsFragment.z0().a1 && soundsFragment.z0().b1) {
                                Context contextS2 = soundsFragment.s();
                                Toast.makeText(contextS2 != null ? contextS2.getApplicationContext() : null, R.string.hi_res_on, 1).show();
                            }
                            soundsFragment.z0().Y0 = false;
                        }
                        ViewDataBinding viewDataBinding10 = soundsFragment.l0;
                        viewDataBinding10.getClass();
                        ((FragmentSoundBinding) viewDataBinding10).z(bool);
                        if (bool.booleanValue()) {
                            ViewDataBinding viewDataBinding11 = soundsFragment.l0;
                            viewDataBinding11.getClass();
                            CardView cardView = ((FragmentSoundBinding) viewDataBinding11).C;
                            cardView.getClass();
                            if (cardView.getVisibility() == 0) {
                                ViewDataBinding viewDataBinding12 = soundsFragment.l0;
                                viewDataBinding12.getClass();
                                ((FragmentSoundBinding) viewDataBinding12).C.setVisibility(8);
                            }
                        }
                        if (bool.booleanValue() && (str3 = (String) soundsFragment.z0().n1.g) != null) {
                            soundsFragment.D0(str3);
                            soundsFragment.v0();
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        String str5 = SoundsFragment.y0;
                        String str6 = (String) soundsFragment.z0().n1.g;
                        if (str6 != null) {
                            if (soundsFragment.x0().f(str6, BudsFeature.HI_RES, null) && num != null && num.intValue() == 1) {
                                ViewDataBinding viewDataBinding13 = soundsFragment.l0;
                                viewDataBinding13.getClass();
                                ((FragmentSoundBinding) viewDataBinding13).F.setVisibility(0);
                            } else {
                                ViewDataBinding viewDataBinding14 = soundsFragment.l0;
                                viewDataBinding14.getClass();
                                ((FragmentSoundBinding) viewDataBinding14).F.setVisibility(8);
                            }
                            soundsFragment.u0();
                        }
                        break;
                    case 2:
                        Boolean bool2 = (Boolean) obj;
                        String str7 = SoundsFragment.y0;
                        bool2.getClass();
                        boolean zBooleanValue = bool2.booleanValue();
                        ViewDataBinding viewDataBinding15 = soundsFragment.l0;
                        viewDataBinding15.getClass();
                        ((FragmentSoundBinding) viewDataBinding15).F.setChecked(zBooleanValue);
                        if (zBooleanValue) {
                            soundsFragment.z0();
                            ViewDataBinding viewDataBinding16 = soundsFragment.l0;
                            viewDataBinding16.getClass();
                            CardView cardView2 = ((FragmentSoundBinding) viewDataBinding16).C;
                            cardView2.getClass();
                            if (cardView2.getVisibility() == 0) {
                                ViewDataBinding viewDataBinding17 = soundsFragment.l0;
                                viewDataBinding17.getClass();
                                ((FragmentSoundBinding) viewDataBinding17).C.setVisibility(8);
                            }
                            ViewDataBinding viewDataBinding18 = soundsFragment.l0;
                            viewDataBinding18.getClass();
                            ((FragmentSoundBinding) viewDataBinding18).z(Boolean.TRUE);
                            soundsFragment.z0();
                        } else {
                            soundsFragment.z0();
                            ViewDataBinding viewDataBinding19 = soundsFragment.l0;
                            viewDataBinding19.getClass();
                            CardView cardView3 = ((FragmentSoundBinding) viewDataBinding19).C;
                            cardView3.getClass();
                            boolean z2 = cardView3.getVisibility() == 0;
                            Object objD = soundsFragment.z0().t0.d();
                            Boolean bool3 = Boolean.TRUE;
                            boolean zA = Intrinsics.a(objD, bool3);
                            boolean zA0 = soundsFragment.A0((String) soundsFragment.z0().n1.g);
                            if (!z2) {
                                if (Intrinsics.a(soundsFragment.z0().c1, bool3) && !soundsFragment.z0().Y0 && zA && !soundsFragment.z0().X0 && !soundsFragment.z0().W0) {
                                    soundsFragment.z0();
                                    soundsFragment.C0();
                                }
                                if (soundsFragment.z0().X0) {
                                    soundsFragment.z0().X0 = false;
                                    ViewDataBinding viewDataBinding110 = soundsFragment.l0;
                                    viewDataBinding110.getClass();
                                    ((FragmentSoundBinding) viewDataBinding110).z(bool3);
                                    soundsFragment.z0();
                                }
                            } else if (!zA0) {
                                ViewDataBinding viewDataBinding111 = soundsFragment.l0;
                                viewDataBinding111.getClass();
                                ((FragmentSoundBinding) viewDataBinding111).C.setVisibility(8);
                                ViewDataBinding viewDataBinding112 = soundsFragment.l0;
                                viewDataBinding112.getClass();
                                ((FragmentSoundBinding) viewDataBinding112).z(bool3);
                                if (soundsFragment.z0().X0) {
                                    soundsFragment.z0().X0 = false;
                                    soundsFragment.z0();
                                } else {
                                    ViewDataBinding viewDataBinding113 = soundsFragment.l0;
                                    viewDataBinding113.getClass();
                                    if (((FragmentSoundBinding) viewDataBinding113).H.isChecked()) {
                                        soundsFragment.z0().X0 = false;
                                        soundsFragment.z0();
                                    } else {
                                        soundsFragment.z0();
                                        soundsFragment.C0();
                                    }
                                }
                            }
                        }
                        soundsFragment.z0().c1 = bool2;
                        break;
                    case 3:
                        Boolean bool4 = (Boolean) obj;
                        String str8 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding114 = soundsFragment.l0;
                        viewDataBinding114.getClass();
                        CustomSwitchPreference customSwitchPreference = ((FragmentSoundBinding) viewDataBinding114).H;
                        bool4.getClass();
                        customSwitchPreference.setChecked(bool4.booleanValue());
                        soundsFragment.z0().W0 = false;
                        if (!bool4.booleanValue()) {
                            ViewDataBinding viewDataBinding115 = soundsFragment.l0;
                            viewDataBinding115.getClass();
                            CardView cardView4 = ((FragmentSoundBinding) viewDataBinding115).C;
                            cardView4.getClass();
                            if (cardView4.getVisibility() == 0 && !soundsFragment.A0((String) soundsFragment.z0().n1.g)) {
                                ViewDataBinding viewDataBinding116 = soundsFragment.l0;
                                viewDataBinding116.getClass();
                                ((FragmentSoundBinding) viewDataBinding116).C.setVisibility(8);
                                ViewDataBinding viewDataBinding117 = soundsFragment.l0;
                                viewDataBinding117.getClass();
                                ((FragmentSoundBinding) viewDataBinding117).z(Boolean.TRUE);
                            }
                        }
                        break;
                    case 4:
                        Boolean bool5 = (Boolean) obj;
                        String str9 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding20 = soundsFragment.l0;
                        viewDataBinding20.getClass();
                        CustomSwitchPreference customSwitchPreference2 = ((FragmentSoundBinding) viewDataBinding20).D;
                        bool5.getClass();
                        customSwitchPreference2.setChecked(bool5.booleanValue());
                        break;
                    case 5:
                        Boolean bool6 = (Boolean) obj;
                        String str10 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding21 = soundsFragment.l0;
                        viewDataBinding21.getClass();
                        CustomSwitchPreference customSwitchPreference3 = ((FragmentSoundBinding) viewDataBinding21).E;
                        bool6.getClass();
                        customSwitchPreference3.setChecked(bool6.booleanValue());
                        break;
                    case 6:
                        Boolean bool7 = (Boolean) obj;
                        String str11 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding22 = soundsFragment.l0;
                        viewDataBinding22.getClass();
                        CustomSwitchPreference customSwitchPreference4 = ((FragmentSoundBinding) viewDataBinding22).G;
                        bool7.getClass();
                        customSwitchPreference4.setChecked(bool7.booleanValue());
                        break;
                    case 7:
                        String str12 = SoundsFragment.y0;
                        boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                        ViewDataBinding viewDataBinding23 = soundsFragment.l0;
                        if (!zBooleanValue2) {
                            viewDataBinding23.getClass();
                            ((FragmentSoundBinding) viewDataBinding23).F.setAlpha(1.0f);
                            ViewDataBinding viewDataBinding24 = soundsFragment.l0;
                            viewDataBinding24.getClass();
                            ((FragmentSoundBinding) viewDataBinding24).H.setAlpha(1.0f);
                        } else {
                            viewDataBinding23.getClass();
                            ((FragmentSoundBinding) viewDataBinding23).F.setAlpha(0.32f);
                            ViewDataBinding viewDataBinding25 = soundsFragment.l0;
                            viewDataBinding25.getClass();
                            ((FragmentSoundBinding) viewDataBinding25).H.setAlpha(0.32f);
                        }
                        break;
                    case 8:
                        String str13 = SoundsFragment.y0;
                        String str14 = (String) soundsFragment.z0().n1.g;
                        if (str14 != null) {
                            Boolean bool8 = (Boolean) soundsFragment.z0().Z.d();
                            boolean zBooleanValue3 = bool8 != null ? bool8.booleanValue() : false;
                            boolean zF = soundsFragment.x0().f(str14, BudsFeature.VOLUME_BOOST, Boolean.valueOf(zBooleanValue3));
                            Log.d(SoundsFragment.y0, "Volume Boost init: model: " + str14 + " India SKU: " + zBooleanValue3);
                            ViewDataBinding viewDataBinding26 = soundsFragment.l0;
                            if (zF) {
                                viewDataBinding26.getClass();
                                ((FragmentSoundBinding) viewDataBinding26).J.setVisibility(0);
                            } else {
                                viewDataBinding26.getClass();
                                ((FragmentSoundBinding) viewDataBinding26).J.setVisibility(8);
                            }
                            soundsFragment.u0();
                        }
                        break;
                    default:
                        Boolean bool9 = (Boolean) obj;
                        String str15 = SoundsFragment.y0;
                        boolean z3 = Logger.a;
                        Log.d(Logger.Companion.a(), "on volume boost selected " + bool9);
                        ViewDataBinding viewDataBinding27 = soundsFragment.l0;
                        viewDataBinding27.getClass();
                        CustomSwitchPreference customSwitchPreference5 = ((FragmentSoundBinding) viewDataBinding27).J;
                        bool9.getClass();
                        customSwitchPreference5.setChecked(bool9.booleanValue());
                        break;
                }
                return unit;
            }
        }));
        final int i4 = 3;
        z0().P.e(A(), new SoundsFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: mc
            public final /* synthetic */ SoundsFragment g;

            {
                this.g = this;
            }

            /* JADX WARN: Code duplicated, block: B:69:0x028d  */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                String str3;
                int i5 = i4;
                Unit unit = Unit.a;
                SoundsFragment soundsFragment = this.g;
                switch (i5) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        String str4 = SoundsFragment.y0;
                        if (soundsFragment.z0().Y0 && soundsFragment.z0().O(soundsFragment.z0().Z0) == 0) {
                            if (soundsFragment.z0().Z0 && !soundsFragment.z0().a1 && soundsFragment.z0().b1) {
                                Context contextS = soundsFragment.s();
                                Toast.makeText(contextS != null ? contextS.getApplicationContext() : null, R.string.low_latency_on, 1).show();
                            } else if (!soundsFragment.z0().Z0 && soundsFragment.z0().a1 && soundsFragment.z0().b1) {
                                Context contextS2 = soundsFragment.s();
                                Toast.makeText(contextS2 != null ? contextS2.getApplicationContext() : null, R.string.hi_res_on, 1).show();
                            }
                            soundsFragment.z0().Y0 = false;
                        }
                        ViewDataBinding viewDataBinding10 = soundsFragment.l0;
                        viewDataBinding10.getClass();
                        ((FragmentSoundBinding) viewDataBinding10).z(bool);
                        if (bool.booleanValue()) {
                            ViewDataBinding viewDataBinding11 = soundsFragment.l0;
                            viewDataBinding11.getClass();
                            CardView cardView = ((FragmentSoundBinding) viewDataBinding11).C;
                            cardView.getClass();
                            if (cardView.getVisibility() == 0) {
                                ViewDataBinding viewDataBinding12 = soundsFragment.l0;
                                viewDataBinding12.getClass();
                                ((FragmentSoundBinding) viewDataBinding12).C.setVisibility(8);
                            }
                        }
                        if (bool.booleanValue() && (str3 = (String) soundsFragment.z0().n1.g) != null) {
                            soundsFragment.D0(str3);
                            soundsFragment.v0();
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        String str5 = SoundsFragment.y0;
                        String str6 = (String) soundsFragment.z0().n1.g;
                        if (str6 != null) {
                            if (soundsFragment.x0().f(str6, BudsFeature.HI_RES, null) && num != null && num.intValue() == 1) {
                                ViewDataBinding viewDataBinding13 = soundsFragment.l0;
                                viewDataBinding13.getClass();
                                ((FragmentSoundBinding) viewDataBinding13).F.setVisibility(0);
                            } else {
                                ViewDataBinding viewDataBinding14 = soundsFragment.l0;
                                viewDataBinding14.getClass();
                                ((FragmentSoundBinding) viewDataBinding14).F.setVisibility(8);
                            }
                            soundsFragment.u0();
                        }
                        break;
                    case 2:
                        Boolean bool2 = (Boolean) obj;
                        String str7 = SoundsFragment.y0;
                        bool2.getClass();
                        boolean zBooleanValue = bool2.booleanValue();
                        ViewDataBinding viewDataBinding15 = soundsFragment.l0;
                        viewDataBinding15.getClass();
                        ((FragmentSoundBinding) viewDataBinding15).F.setChecked(zBooleanValue);
                        if (zBooleanValue) {
                            soundsFragment.z0();
                            ViewDataBinding viewDataBinding16 = soundsFragment.l0;
                            viewDataBinding16.getClass();
                            CardView cardView2 = ((FragmentSoundBinding) viewDataBinding16).C;
                            cardView2.getClass();
                            if (cardView2.getVisibility() == 0) {
                                ViewDataBinding viewDataBinding17 = soundsFragment.l0;
                                viewDataBinding17.getClass();
                                ((FragmentSoundBinding) viewDataBinding17).C.setVisibility(8);
                            }
                            ViewDataBinding viewDataBinding18 = soundsFragment.l0;
                            viewDataBinding18.getClass();
                            ((FragmentSoundBinding) viewDataBinding18).z(Boolean.TRUE);
                            soundsFragment.z0();
                        } else {
                            soundsFragment.z0();
                            ViewDataBinding viewDataBinding19 = soundsFragment.l0;
                            viewDataBinding19.getClass();
                            CardView cardView3 = ((FragmentSoundBinding) viewDataBinding19).C;
                            cardView3.getClass();
                            boolean z2 = cardView3.getVisibility() == 0;
                            Object objD = soundsFragment.z0().t0.d();
                            Boolean bool3 = Boolean.TRUE;
                            boolean zA = Intrinsics.a(objD, bool3);
                            boolean zA0 = soundsFragment.A0((String) soundsFragment.z0().n1.g);
                            if (!z2) {
                                if (Intrinsics.a(soundsFragment.z0().c1, bool3) && !soundsFragment.z0().Y0 && zA && !soundsFragment.z0().X0 && !soundsFragment.z0().W0) {
                                    soundsFragment.z0();
                                    soundsFragment.C0();
                                }
                                if (soundsFragment.z0().X0) {
                                    soundsFragment.z0().X0 = false;
                                    ViewDataBinding viewDataBinding110 = soundsFragment.l0;
                                    viewDataBinding110.getClass();
                                    ((FragmentSoundBinding) viewDataBinding110).z(bool3);
                                    soundsFragment.z0();
                                }
                            } else if (!zA0) {
                                ViewDataBinding viewDataBinding111 = soundsFragment.l0;
                                viewDataBinding111.getClass();
                                ((FragmentSoundBinding) viewDataBinding111).C.setVisibility(8);
                                ViewDataBinding viewDataBinding112 = soundsFragment.l0;
                                viewDataBinding112.getClass();
                                ((FragmentSoundBinding) viewDataBinding112).z(bool3);
                                if (soundsFragment.z0().X0) {
                                    soundsFragment.z0().X0 = false;
                                    soundsFragment.z0();
                                } else {
                                    ViewDataBinding viewDataBinding113 = soundsFragment.l0;
                                    viewDataBinding113.getClass();
                                    if (((FragmentSoundBinding) viewDataBinding113).H.isChecked()) {
                                        soundsFragment.z0().X0 = false;
                                        soundsFragment.z0();
                                    } else {
                                        soundsFragment.z0();
                                        soundsFragment.C0();
                                    }
                                }
                            }
                        }
                        soundsFragment.z0().c1 = bool2;
                        break;
                    case 3:
                        Boolean bool4 = (Boolean) obj;
                        String str8 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding114 = soundsFragment.l0;
                        viewDataBinding114.getClass();
                        CustomSwitchPreference customSwitchPreference = ((FragmentSoundBinding) viewDataBinding114).H;
                        bool4.getClass();
                        customSwitchPreference.setChecked(bool4.booleanValue());
                        soundsFragment.z0().W0 = false;
                        if (!bool4.booleanValue()) {
                            ViewDataBinding viewDataBinding115 = soundsFragment.l0;
                            viewDataBinding115.getClass();
                            CardView cardView4 = ((FragmentSoundBinding) viewDataBinding115).C;
                            cardView4.getClass();
                            if (cardView4.getVisibility() == 0 && !soundsFragment.A0((String) soundsFragment.z0().n1.g)) {
                                ViewDataBinding viewDataBinding116 = soundsFragment.l0;
                                viewDataBinding116.getClass();
                                ((FragmentSoundBinding) viewDataBinding116).C.setVisibility(8);
                                ViewDataBinding viewDataBinding117 = soundsFragment.l0;
                                viewDataBinding117.getClass();
                                ((FragmentSoundBinding) viewDataBinding117).z(Boolean.TRUE);
                            }
                        }
                        break;
                    case 4:
                        Boolean bool5 = (Boolean) obj;
                        String str9 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding20 = soundsFragment.l0;
                        viewDataBinding20.getClass();
                        CustomSwitchPreference customSwitchPreference2 = ((FragmentSoundBinding) viewDataBinding20).D;
                        bool5.getClass();
                        customSwitchPreference2.setChecked(bool5.booleanValue());
                        break;
                    case 5:
                        Boolean bool6 = (Boolean) obj;
                        String str10 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding21 = soundsFragment.l0;
                        viewDataBinding21.getClass();
                        CustomSwitchPreference customSwitchPreference3 = ((FragmentSoundBinding) viewDataBinding21).E;
                        bool6.getClass();
                        customSwitchPreference3.setChecked(bool6.booleanValue());
                        break;
                    case 6:
                        Boolean bool7 = (Boolean) obj;
                        String str11 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding22 = soundsFragment.l0;
                        viewDataBinding22.getClass();
                        CustomSwitchPreference customSwitchPreference4 = ((FragmentSoundBinding) viewDataBinding22).G;
                        bool7.getClass();
                        customSwitchPreference4.setChecked(bool7.booleanValue());
                        break;
                    case 7:
                        String str12 = SoundsFragment.y0;
                        boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                        ViewDataBinding viewDataBinding23 = soundsFragment.l0;
                        if (!zBooleanValue2) {
                            viewDataBinding23.getClass();
                            ((FragmentSoundBinding) viewDataBinding23).F.setAlpha(1.0f);
                            ViewDataBinding viewDataBinding24 = soundsFragment.l0;
                            viewDataBinding24.getClass();
                            ((FragmentSoundBinding) viewDataBinding24).H.setAlpha(1.0f);
                        } else {
                            viewDataBinding23.getClass();
                            ((FragmentSoundBinding) viewDataBinding23).F.setAlpha(0.32f);
                            ViewDataBinding viewDataBinding25 = soundsFragment.l0;
                            viewDataBinding25.getClass();
                            ((FragmentSoundBinding) viewDataBinding25).H.setAlpha(0.32f);
                        }
                        break;
                    case 8:
                        String str13 = SoundsFragment.y0;
                        String str14 = (String) soundsFragment.z0().n1.g;
                        if (str14 != null) {
                            Boolean bool8 = (Boolean) soundsFragment.z0().Z.d();
                            boolean zBooleanValue3 = bool8 != null ? bool8.booleanValue() : false;
                            boolean zF = soundsFragment.x0().f(str14, BudsFeature.VOLUME_BOOST, Boolean.valueOf(zBooleanValue3));
                            Log.d(SoundsFragment.y0, "Volume Boost init: model: " + str14 + " India SKU: " + zBooleanValue3);
                            ViewDataBinding viewDataBinding26 = soundsFragment.l0;
                            if (zF) {
                                viewDataBinding26.getClass();
                                ((FragmentSoundBinding) viewDataBinding26).J.setVisibility(0);
                            } else {
                                viewDataBinding26.getClass();
                                ((FragmentSoundBinding) viewDataBinding26).J.setVisibility(8);
                            }
                            soundsFragment.u0();
                        }
                        break;
                    default:
                        Boolean bool9 = (Boolean) obj;
                        String str15 = SoundsFragment.y0;
                        boolean z3 = Logger.a;
                        Log.d(Logger.Companion.a(), "on volume boost selected " + bool9);
                        ViewDataBinding viewDataBinding27 = soundsFragment.l0;
                        viewDataBinding27.getClass();
                        CustomSwitchPreference customSwitchPreference5 = ((FragmentSoundBinding) viewDataBinding27).J;
                        bool9.getClass();
                        customSwitchPreference5.setChecked(bool9.booleanValue());
                        break;
                }
                return unit;
            }
        }));
        final int i5 = 4;
        z0().Q.e(A(), new SoundsFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: mc
            public final /* synthetic */ SoundsFragment g;

            {
                this.g = this;
            }

            /* JADX WARN: Code duplicated, block: B:69:0x028d  */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                String str3;
                int i6 = i5;
                Unit unit = Unit.a;
                SoundsFragment soundsFragment = this.g;
                switch (i6) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        String str4 = SoundsFragment.y0;
                        if (soundsFragment.z0().Y0 && soundsFragment.z0().O(soundsFragment.z0().Z0) == 0) {
                            if (soundsFragment.z0().Z0 && !soundsFragment.z0().a1 && soundsFragment.z0().b1) {
                                Context contextS = soundsFragment.s();
                                Toast.makeText(contextS != null ? contextS.getApplicationContext() : null, R.string.low_latency_on, 1).show();
                            } else if (!soundsFragment.z0().Z0 && soundsFragment.z0().a1 && soundsFragment.z0().b1) {
                                Context contextS2 = soundsFragment.s();
                                Toast.makeText(contextS2 != null ? contextS2.getApplicationContext() : null, R.string.hi_res_on, 1).show();
                            }
                            soundsFragment.z0().Y0 = false;
                        }
                        ViewDataBinding viewDataBinding10 = soundsFragment.l0;
                        viewDataBinding10.getClass();
                        ((FragmentSoundBinding) viewDataBinding10).z(bool);
                        if (bool.booleanValue()) {
                            ViewDataBinding viewDataBinding11 = soundsFragment.l0;
                            viewDataBinding11.getClass();
                            CardView cardView = ((FragmentSoundBinding) viewDataBinding11).C;
                            cardView.getClass();
                            if (cardView.getVisibility() == 0) {
                                ViewDataBinding viewDataBinding12 = soundsFragment.l0;
                                viewDataBinding12.getClass();
                                ((FragmentSoundBinding) viewDataBinding12).C.setVisibility(8);
                            }
                        }
                        if (bool.booleanValue() && (str3 = (String) soundsFragment.z0().n1.g) != null) {
                            soundsFragment.D0(str3);
                            soundsFragment.v0();
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        String str5 = SoundsFragment.y0;
                        String str6 = (String) soundsFragment.z0().n1.g;
                        if (str6 != null) {
                            if (soundsFragment.x0().f(str6, BudsFeature.HI_RES, null) && num != null && num.intValue() == 1) {
                                ViewDataBinding viewDataBinding13 = soundsFragment.l0;
                                viewDataBinding13.getClass();
                                ((FragmentSoundBinding) viewDataBinding13).F.setVisibility(0);
                            } else {
                                ViewDataBinding viewDataBinding14 = soundsFragment.l0;
                                viewDataBinding14.getClass();
                                ((FragmentSoundBinding) viewDataBinding14).F.setVisibility(8);
                            }
                            soundsFragment.u0();
                        }
                        break;
                    case 2:
                        Boolean bool2 = (Boolean) obj;
                        String str7 = SoundsFragment.y0;
                        bool2.getClass();
                        boolean zBooleanValue = bool2.booleanValue();
                        ViewDataBinding viewDataBinding15 = soundsFragment.l0;
                        viewDataBinding15.getClass();
                        ((FragmentSoundBinding) viewDataBinding15).F.setChecked(zBooleanValue);
                        if (zBooleanValue) {
                            soundsFragment.z0();
                            ViewDataBinding viewDataBinding16 = soundsFragment.l0;
                            viewDataBinding16.getClass();
                            CardView cardView2 = ((FragmentSoundBinding) viewDataBinding16).C;
                            cardView2.getClass();
                            if (cardView2.getVisibility() == 0) {
                                ViewDataBinding viewDataBinding17 = soundsFragment.l0;
                                viewDataBinding17.getClass();
                                ((FragmentSoundBinding) viewDataBinding17).C.setVisibility(8);
                            }
                            ViewDataBinding viewDataBinding18 = soundsFragment.l0;
                            viewDataBinding18.getClass();
                            ((FragmentSoundBinding) viewDataBinding18).z(Boolean.TRUE);
                            soundsFragment.z0();
                        } else {
                            soundsFragment.z0();
                            ViewDataBinding viewDataBinding19 = soundsFragment.l0;
                            viewDataBinding19.getClass();
                            CardView cardView3 = ((FragmentSoundBinding) viewDataBinding19).C;
                            cardView3.getClass();
                            boolean z2 = cardView3.getVisibility() == 0;
                            Object objD = soundsFragment.z0().t0.d();
                            Boolean bool3 = Boolean.TRUE;
                            boolean zA = Intrinsics.a(objD, bool3);
                            boolean zA0 = soundsFragment.A0((String) soundsFragment.z0().n1.g);
                            if (!z2) {
                                if (Intrinsics.a(soundsFragment.z0().c1, bool3) && !soundsFragment.z0().Y0 && zA && !soundsFragment.z0().X0 && !soundsFragment.z0().W0) {
                                    soundsFragment.z0();
                                    soundsFragment.C0();
                                }
                                if (soundsFragment.z0().X0) {
                                    soundsFragment.z0().X0 = false;
                                    ViewDataBinding viewDataBinding110 = soundsFragment.l0;
                                    viewDataBinding110.getClass();
                                    ((FragmentSoundBinding) viewDataBinding110).z(bool3);
                                    soundsFragment.z0();
                                }
                            } else if (!zA0) {
                                ViewDataBinding viewDataBinding111 = soundsFragment.l0;
                                viewDataBinding111.getClass();
                                ((FragmentSoundBinding) viewDataBinding111).C.setVisibility(8);
                                ViewDataBinding viewDataBinding112 = soundsFragment.l0;
                                viewDataBinding112.getClass();
                                ((FragmentSoundBinding) viewDataBinding112).z(bool3);
                                if (soundsFragment.z0().X0) {
                                    soundsFragment.z0().X0 = false;
                                    soundsFragment.z0();
                                } else {
                                    ViewDataBinding viewDataBinding113 = soundsFragment.l0;
                                    viewDataBinding113.getClass();
                                    if (((FragmentSoundBinding) viewDataBinding113).H.isChecked()) {
                                        soundsFragment.z0().X0 = false;
                                        soundsFragment.z0();
                                    } else {
                                        soundsFragment.z0();
                                        soundsFragment.C0();
                                    }
                                }
                            }
                        }
                        soundsFragment.z0().c1 = bool2;
                        break;
                    case 3:
                        Boolean bool4 = (Boolean) obj;
                        String str8 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding114 = soundsFragment.l0;
                        viewDataBinding114.getClass();
                        CustomSwitchPreference customSwitchPreference = ((FragmentSoundBinding) viewDataBinding114).H;
                        bool4.getClass();
                        customSwitchPreference.setChecked(bool4.booleanValue());
                        soundsFragment.z0().W0 = false;
                        if (!bool4.booleanValue()) {
                            ViewDataBinding viewDataBinding115 = soundsFragment.l0;
                            viewDataBinding115.getClass();
                            CardView cardView4 = ((FragmentSoundBinding) viewDataBinding115).C;
                            cardView4.getClass();
                            if (cardView4.getVisibility() == 0 && !soundsFragment.A0((String) soundsFragment.z0().n1.g)) {
                                ViewDataBinding viewDataBinding116 = soundsFragment.l0;
                                viewDataBinding116.getClass();
                                ((FragmentSoundBinding) viewDataBinding116).C.setVisibility(8);
                                ViewDataBinding viewDataBinding117 = soundsFragment.l0;
                                viewDataBinding117.getClass();
                                ((FragmentSoundBinding) viewDataBinding117).z(Boolean.TRUE);
                            }
                        }
                        break;
                    case 4:
                        Boolean bool5 = (Boolean) obj;
                        String str9 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding20 = soundsFragment.l0;
                        viewDataBinding20.getClass();
                        CustomSwitchPreference customSwitchPreference2 = ((FragmentSoundBinding) viewDataBinding20).D;
                        bool5.getClass();
                        customSwitchPreference2.setChecked(bool5.booleanValue());
                        break;
                    case 5:
                        Boolean bool6 = (Boolean) obj;
                        String str10 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding21 = soundsFragment.l0;
                        viewDataBinding21.getClass();
                        CustomSwitchPreference customSwitchPreference3 = ((FragmentSoundBinding) viewDataBinding21).E;
                        bool6.getClass();
                        customSwitchPreference3.setChecked(bool6.booleanValue());
                        break;
                    case 6:
                        Boolean bool7 = (Boolean) obj;
                        String str11 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding22 = soundsFragment.l0;
                        viewDataBinding22.getClass();
                        CustomSwitchPreference customSwitchPreference4 = ((FragmentSoundBinding) viewDataBinding22).G;
                        bool7.getClass();
                        customSwitchPreference4.setChecked(bool7.booleanValue());
                        break;
                    case 7:
                        String str12 = SoundsFragment.y0;
                        boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                        ViewDataBinding viewDataBinding23 = soundsFragment.l0;
                        if (!zBooleanValue2) {
                            viewDataBinding23.getClass();
                            ((FragmentSoundBinding) viewDataBinding23).F.setAlpha(1.0f);
                            ViewDataBinding viewDataBinding24 = soundsFragment.l0;
                            viewDataBinding24.getClass();
                            ((FragmentSoundBinding) viewDataBinding24).H.setAlpha(1.0f);
                        } else {
                            viewDataBinding23.getClass();
                            ((FragmentSoundBinding) viewDataBinding23).F.setAlpha(0.32f);
                            ViewDataBinding viewDataBinding25 = soundsFragment.l0;
                            viewDataBinding25.getClass();
                            ((FragmentSoundBinding) viewDataBinding25).H.setAlpha(0.32f);
                        }
                        break;
                    case 8:
                        String str13 = SoundsFragment.y0;
                        String str14 = (String) soundsFragment.z0().n1.g;
                        if (str14 != null) {
                            Boolean bool8 = (Boolean) soundsFragment.z0().Z.d();
                            boolean zBooleanValue3 = bool8 != null ? bool8.booleanValue() : false;
                            boolean zF = soundsFragment.x0().f(str14, BudsFeature.VOLUME_BOOST, Boolean.valueOf(zBooleanValue3));
                            Log.d(SoundsFragment.y0, "Volume Boost init: model: " + str14 + " India SKU: " + zBooleanValue3);
                            ViewDataBinding viewDataBinding26 = soundsFragment.l0;
                            if (zF) {
                                viewDataBinding26.getClass();
                                ((FragmentSoundBinding) viewDataBinding26).J.setVisibility(0);
                            } else {
                                viewDataBinding26.getClass();
                                ((FragmentSoundBinding) viewDataBinding26).J.setVisibility(8);
                            }
                            soundsFragment.u0();
                        }
                        break;
                    default:
                        Boolean bool9 = (Boolean) obj;
                        String str15 = SoundsFragment.y0;
                        boolean z3 = Logger.a;
                        Log.d(Logger.Companion.a(), "on volume boost selected " + bool9);
                        ViewDataBinding viewDataBinding27 = soundsFragment.l0;
                        viewDataBinding27.getClass();
                        CustomSwitchPreference customSwitchPreference5 = ((FragmentSoundBinding) viewDataBinding27).J;
                        bool9.getClass();
                        customSwitchPreference5.setChecked(bool9.booleanValue());
                        break;
                }
                return unit;
            }
        }));
        final int i6 = 5;
        z0().R.e(A(), new SoundsFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: mc
            public final /* synthetic */ SoundsFragment g;

            {
                this.g = this;
            }

            /* JADX WARN: Code duplicated, block: B:69:0x028d  */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                String str3;
                int i7 = i6;
                Unit unit = Unit.a;
                SoundsFragment soundsFragment = this.g;
                switch (i7) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        String str4 = SoundsFragment.y0;
                        if (soundsFragment.z0().Y0 && soundsFragment.z0().O(soundsFragment.z0().Z0) == 0) {
                            if (soundsFragment.z0().Z0 && !soundsFragment.z0().a1 && soundsFragment.z0().b1) {
                                Context contextS = soundsFragment.s();
                                Toast.makeText(contextS != null ? contextS.getApplicationContext() : null, R.string.low_latency_on, 1).show();
                            } else if (!soundsFragment.z0().Z0 && soundsFragment.z0().a1 && soundsFragment.z0().b1) {
                                Context contextS2 = soundsFragment.s();
                                Toast.makeText(contextS2 != null ? contextS2.getApplicationContext() : null, R.string.hi_res_on, 1).show();
                            }
                            soundsFragment.z0().Y0 = false;
                        }
                        ViewDataBinding viewDataBinding10 = soundsFragment.l0;
                        viewDataBinding10.getClass();
                        ((FragmentSoundBinding) viewDataBinding10).z(bool);
                        if (bool.booleanValue()) {
                            ViewDataBinding viewDataBinding11 = soundsFragment.l0;
                            viewDataBinding11.getClass();
                            CardView cardView = ((FragmentSoundBinding) viewDataBinding11).C;
                            cardView.getClass();
                            if (cardView.getVisibility() == 0) {
                                ViewDataBinding viewDataBinding12 = soundsFragment.l0;
                                viewDataBinding12.getClass();
                                ((FragmentSoundBinding) viewDataBinding12).C.setVisibility(8);
                            }
                        }
                        if (bool.booleanValue() && (str3 = (String) soundsFragment.z0().n1.g) != null) {
                            soundsFragment.D0(str3);
                            soundsFragment.v0();
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        String str5 = SoundsFragment.y0;
                        String str6 = (String) soundsFragment.z0().n1.g;
                        if (str6 != null) {
                            if (soundsFragment.x0().f(str6, BudsFeature.HI_RES, null) && num != null && num.intValue() == 1) {
                                ViewDataBinding viewDataBinding13 = soundsFragment.l0;
                                viewDataBinding13.getClass();
                                ((FragmentSoundBinding) viewDataBinding13).F.setVisibility(0);
                            } else {
                                ViewDataBinding viewDataBinding14 = soundsFragment.l0;
                                viewDataBinding14.getClass();
                                ((FragmentSoundBinding) viewDataBinding14).F.setVisibility(8);
                            }
                            soundsFragment.u0();
                        }
                        break;
                    case 2:
                        Boolean bool2 = (Boolean) obj;
                        String str7 = SoundsFragment.y0;
                        bool2.getClass();
                        boolean zBooleanValue = bool2.booleanValue();
                        ViewDataBinding viewDataBinding15 = soundsFragment.l0;
                        viewDataBinding15.getClass();
                        ((FragmentSoundBinding) viewDataBinding15).F.setChecked(zBooleanValue);
                        if (zBooleanValue) {
                            soundsFragment.z0();
                            ViewDataBinding viewDataBinding16 = soundsFragment.l0;
                            viewDataBinding16.getClass();
                            CardView cardView2 = ((FragmentSoundBinding) viewDataBinding16).C;
                            cardView2.getClass();
                            if (cardView2.getVisibility() == 0) {
                                ViewDataBinding viewDataBinding17 = soundsFragment.l0;
                                viewDataBinding17.getClass();
                                ((FragmentSoundBinding) viewDataBinding17).C.setVisibility(8);
                            }
                            ViewDataBinding viewDataBinding18 = soundsFragment.l0;
                            viewDataBinding18.getClass();
                            ((FragmentSoundBinding) viewDataBinding18).z(Boolean.TRUE);
                            soundsFragment.z0();
                        } else {
                            soundsFragment.z0();
                            ViewDataBinding viewDataBinding19 = soundsFragment.l0;
                            viewDataBinding19.getClass();
                            CardView cardView3 = ((FragmentSoundBinding) viewDataBinding19).C;
                            cardView3.getClass();
                            boolean z2 = cardView3.getVisibility() == 0;
                            Object objD = soundsFragment.z0().t0.d();
                            Boolean bool3 = Boolean.TRUE;
                            boolean zA = Intrinsics.a(objD, bool3);
                            boolean zA0 = soundsFragment.A0((String) soundsFragment.z0().n1.g);
                            if (!z2) {
                                if (Intrinsics.a(soundsFragment.z0().c1, bool3) && !soundsFragment.z0().Y0 && zA && !soundsFragment.z0().X0 && !soundsFragment.z0().W0) {
                                    soundsFragment.z0();
                                    soundsFragment.C0();
                                }
                                if (soundsFragment.z0().X0) {
                                    soundsFragment.z0().X0 = false;
                                    ViewDataBinding viewDataBinding110 = soundsFragment.l0;
                                    viewDataBinding110.getClass();
                                    ((FragmentSoundBinding) viewDataBinding110).z(bool3);
                                    soundsFragment.z0();
                                }
                            } else if (!zA0) {
                                ViewDataBinding viewDataBinding111 = soundsFragment.l0;
                                viewDataBinding111.getClass();
                                ((FragmentSoundBinding) viewDataBinding111).C.setVisibility(8);
                                ViewDataBinding viewDataBinding112 = soundsFragment.l0;
                                viewDataBinding112.getClass();
                                ((FragmentSoundBinding) viewDataBinding112).z(bool3);
                                if (soundsFragment.z0().X0) {
                                    soundsFragment.z0().X0 = false;
                                    soundsFragment.z0();
                                } else {
                                    ViewDataBinding viewDataBinding113 = soundsFragment.l0;
                                    viewDataBinding113.getClass();
                                    if (((FragmentSoundBinding) viewDataBinding113).H.isChecked()) {
                                        soundsFragment.z0().X0 = false;
                                        soundsFragment.z0();
                                    } else {
                                        soundsFragment.z0();
                                        soundsFragment.C0();
                                    }
                                }
                            }
                        }
                        soundsFragment.z0().c1 = bool2;
                        break;
                    case 3:
                        Boolean bool4 = (Boolean) obj;
                        String str8 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding114 = soundsFragment.l0;
                        viewDataBinding114.getClass();
                        CustomSwitchPreference customSwitchPreference = ((FragmentSoundBinding) viewDataBinding114).H;
                        bool4.getClass();
                        customSwitchPreference.setChecked(bool4.booleanValue());
                        soundsFragment.z0().W0 = false;
                        if (!bool4.booleanValue()) {
                            ViewDataBinding viewDataBinding115 = soundsFragment.l0;
                            viewDataBinding115.getClass();
                            CardView cardView4 = ((FragmentSoundBinding) viewDataBinding115).C;
                            cardView4.getClass();
                            if (cardView4.getVisibility() == 0 && !soundsFragment.A0((String) soundsFragment.z0().n1.g)) {
                                ViewDataBinding viewDataBinding116 = soundsFragment.l0;
                                viewDataBinding116.getClass();
                                ((FragmentSoundBinding) viewDataBinding116).C.setVisibility(8);
                                ViewDataBinding viewDataBinding117 = soundsFragment.l0;
                                viewDataBinding117.getClass();
                                ((FragmentSoundBinding) viewDataBinding117).z(Boolean.TRUE);
                            }
                        }
                        break;
                    case 4:
                        Boolean bool5 = (Boolean) obj;
                        String str9 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding20 = soundsFragment.l0;
                        viewDataBinding20.getClass();
                        CustomSwitchPreference customSwitchPreference2 = ((FragmentSoundBinding) viewDataBinding20).D;
                        bool5.getClass();
                        customSwitchPreference2.setChecked(bool5.booleanValue());
                        break;
                    case 5:
                        Boolean bool6 = (Boolean) obj;
                        String str10 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding21 = soundsFragment.l0;
                        viewDataBinding21.getClass();
                        CustomSwitchPreference customSwitchPreference3 = ((FragmentSoundBinding) viewDataBinding21).E;
                        bool6.getClass();
                        customSwitchPreference3.setChecked(bool6.booleanValue());
                        break;
                    case 6:
                        Boolean bool7 = (Boolean) obj;
                        String str11 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding22 = soundsFragment.l0;
                        viewDataBinding22.getClass();
                        CustomSwitchPreference customSwitchPreference4 = ((FragmentSoundBinding) viewDataBinding22).G;
                        bool7.getClass();
                        customSwitchPreference4.setChecked(bool7.booleanValue());
                        break;
                    case 7:
                        String str12 = SoundsFragment.y0;
                        boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                        ViewDataBinding viewDataBinding23 = soundsFragment.l0;
                        if (!zBooleanValue2) {
                            viewDataBinding23.getClass();
                            ((FragmentSoundBinding) viewDataBinding23).F.setAlpha(1.0f);
                            ViewDataBinding viewDataBinding24 = soundsFragment.l0;
                            viewDataBinding24.getClass();
                            ((FragmentSoundBinding) viewDataBinding24).H.setAlpha(1.0f);
                        } else {
                            viewDataBinding23.getClass();
                            ((FragmentSoundBinding) viewDataBinding23).F.setAlpha(0.32f);
                            ViewDataBinding viewDataBinding25 = soundsFragment.l0;
                            viewDataBinding25.getClass();
                            ((FragmentSoundBinding) viewDataBinding25).H.setAlpha(0.32f);
                        }
                        break;
                    case 8:
                        String str13 = SoundsFragment.y0;
                        String str14 = (String) soundsFragment.z0().n1.g;
                        if (str14 != null) {
                            Boolean bool8 = (Boolean) soundsFragment.z0().Z.d();
                            boolean zBooleanValue3 = bool8 != null ? bool8.booleanValue() : false;
                            boolean zF = soundsFragment.x0().f(str14, BudsFeature.VOLUME_BOOST, Boolean.valueOf(zBooleanValue3));
                            Log.d(SoundsFragment.y0, "Volume Boost init: model: " + str14 + " India SKU: " + zBooleanValue3);
                            ViewDataBinding viewDataBinding26 = soundsFragment.l0;
                            if (zF) {
                                viewDataBinding26.getClass();
                                ((FragmentSoundBinding) viewDataBinding26).J.setVisibility(0);
                            } else {
                                viewDataBinding26.getClass();
                                ((FragmentSoundBinding) viewDataBinding26).J.setVisibility(8);
                            }
                            soundsFragment.u0();
                        }
                        break;
                    default:
                        Boolean bool9 = (Boolean) obj;
                        String str15 = SoundsFragment.y0;
                        boolean z3 = Logger.a;
                        Log.d(Logger.Companion.a(), "on volume boost selected " + bool9);
                        ViewDataBinding viewDataBinding27 = soundsFragment.l0;
                        viewDataBinding27.getClass();
                        CustomSwitchPreference customSwitchPreference5 = ((FragmentSoundBinding) viewDataBinding27).J;
                        bool9.getClass();
                        customSwitchPreference5.setChecked(bool9.booleanValue());
                        break;
                }
                return unit;
            }
        }));
        final int i7 = 6;
        z0().T.e(A(), new SoundsFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: mc
            public final /* synthetic */ SoundsFragment g;

            {
                this.g = this;
            }

            /* JADX WARN: Code duplicated, block: B:69:0x028d  */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                String str3;
                int i8 = i7;
                Unit unit = Unit.a;
                SoundsFragment soundsFragment = this.g;
                switch (i8) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        String str4 = SoundsFragment.y0;
                        if (soundsFragment.z0().Y0 && soundsFragment.z0().O(soundsFragment.z0().Z0) == 0) {
                            if (soundsFragment.z0().Z0 && !soundsFragment.z0().a1 && soundsFragment.z0().b1) {
                                Context contextS = soundsFragment.s();
                                Toast.makeText(contextS != null ? contextS.getApplicationContext() : null, R.string.low_latency_on, 1).show();
                            } else if (!soundsFragment.z0().Z0 && soundsFragment.z0().a1 && soundsFragment.z0().b1) {
                                Context contextS2 = soundsFragment.s();
                                Toast.makeText(contextS2 != null ? contextS2.getApplicationContext() : null, R.string.hi_res_on, 1).show();
                            }
                            soundsFragment.z0().Y0 = false;
                        }
                        ViewDataBinding viewDataBinding10 = soundsFragment.l0;
                        viewDataBinding10.getClass();
                        ((FragmentSoundBinding) viewDataBinding10).z(bool);
                        if (bool.booleanValue()) {
                            ViewDataBinding viewDataBinding11 = soundsFragment.l0;
                            viewDataBinding11.getClass();
                            CardView cardView = ((FragmentSoundBinding) viewDataBinding11).C;
                            cardView.getClass();
                            if (cardView.getVisibility() == 0) {
                                ViewDataBinding viewDataBinding12 = soundsFragment.l0;
                                viewDataBinding12.getClass();
                                ((FragmentSoundBinding) viewDataBinding12).C.setVisibility(8);
                            }
                        }
                        if (bool.booleanValue() && (str3 = (String) soundsFragment.z0().n1.g) != null) {
                            soundsFragment.D0(str3);
                            soundsFragment.v0();
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        String str5 = SoundsFragment.y0;
                        String str6 = (String) soundsFragment.z0().n1.g;
                        if (str6 != null) {
                            if (soundsFragment.x0().f(str6, BudsFeature.HI_RES, null) && num != null && num.intValue() == 1) {
                                ViewDataBinding viewDataBinding13 = soundsFragment.l0;
                                viewDataBinding13.getClass();
                                ((FragmentSoundBinding) viewDataBinding13).F.setVisibility(0);
                            } else {
                                ViewDataBinding viewDataBinding14 = soundsFragment.l0;
                                viewDataBinding14.getClass();
                                ((FragmentSoundBinding) viewDataBinding14).F.setVisibility(8);
                            }
                            soundsFragment.u0();
                        }
                        break;
                    case 2:
                        Boolean bool2 = (Boolean) obj;
                        String str7 = SoundsFragment.y0;
                        bool2.getClass();
                        boolean zBooleanValue = bool2.booleanValue();
                        ViewDataBinding viewDataBinding15 = soundsFragment.l0;
                        viewDataBinding15.getClass();
                        ((FragmentSoundBinding) viewDataBinding15).F.setChecked(zBooleanValue);
                        if (zBooleanValue) {
                            soundsFragment.z0();
                            ViewDataBinding viewDataBinding16 = soundsFragment.l0;
                            viewDataBinding16.getClass();
                            CardView cardView2 = ((FragmentSoundBinding) viewDataBinding16).C;
                            cardView2.getClass();
                            if (cardView2.getVisibility() == 0) {
                                ViewDataBinding viewDataBinding17 = soundsFragment.l0;
                                viewDataBinding17.getClass();
                                ((FragmentSoundBinding) viewDataBinding17).C.setVisibility(8);
                            }
                            ViewDataBinding viewDataBinding18 = soundsFragment.l0;
                            viewDataBinding18.getClass();
                            ((FragmentSoundBinding) viewDataBinding18).z(Boolean.TRUE);
                            soundsFragment.z0();
                        } else {
                            soundsFragment.z0();
                            ViewDataBinding viewDataBinding19 = soundsFragment.l0;
                            viewDataBinding19.getClass();
                            CardView cardView3 = ((FragmentSoundBinding) viewDataBinding19).C;
                            cardView3.getClass();
                            boolean z2 = cardView3.getVisibility() == 0;
                            Object objD = soundsFragment.z0().t0.d();
                            Boolean bool3 = Boolean.TRUE;
                            boolean zA = Intrinsics.a(objD, bool3);
                            boolean zA0 = soundsFragment.A0((String) soundsFragment.z0().n1.g);
                            if (!z2) {
                                if (Intrinsics.a(soundsFragment.z0().c1, bool3) && !soundsFragment.z0().Y0 && zA && !soundsFragment.z0().X0 && !soundsFragment.z0().W0) {
                                    soundsFragment.z0();
                                    soundsFragment.C0();
                                }
                                if (soundsFragment.z0().X0) {
                                    soundsFragment.z0().X0 = false;
                                    ViewDataBinding viewDataBinding110 = soundsFragment.l0;
                                    viewDataBinding110.getClass();
                                    ((FragmentSoundBinding) viewDataBinding110).z(bool3);
                                    soundsFragment.z0();
                                }
                            } else if (!zA0) {
                                ViewDataBinding viewDataBinding111 = soundsFragment.l0;
                                viewDataBinding111.getClass();
                                ((FragmentSoundBinding) viewDataBinding111).C.setVisibility(8);
                                ViewDataBinding viewDataBinding112 = soundsFragment.l0;
                                viewDataBinding112.getClass();
                                ((FragmentSoundBinding) viewDataBinding112).z(bool3);
                                if (soundsFragment.z0().X0) {
                                    soundsFragment.z0().X0 = false;
                                    soundsFragment.z0();
                                } else {
                                    ViewDataBinding viewDataBinding113 = soundsFragment.l0;
                                    viewDataBinding113.getClass();
                                    if (((FragmentSoundBinding) viewDataBinding113).H.isChecked()) {
                                        soundsFragment.z0().X0 = false;
                                        soundsFragment.z0();
                                    } else {
                                        soundsFragment.z0();
                                        soundsFragment.C0();
                                    }
                                }
                            }
                        }
                        soundsFragment.z0().c1 = bool2;
                        break;
                    case 3:
                        Boolean bool4 = (Boolean) obj;
                        String str8 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding114 = soundsFragment.l0;
                        viewDataBinding114.getClass();
                        CustomSwitchPreference customSwitchPreference = ((FragmentSoundBinding) viewDataBinding114).H;
                        bool4.getClass();
                        customSwitchPreference.setChecked(bool4.booleanValue());
                        soundsFragment.z0().W0 = false;
                        if (!bool4.booleanValue()) {
                            ViewDataBinding viewDataBinding115 = soundsFragment.l0;
                            viewDataBinding115.getClass();
                            CardView cardView4 = ((FragmentSoundBinding) viewDataBinding115).C;
                            cardView4.getClass();
                            if (cardView4.getVisibility() == 0 && !soundsFragment.A0((String) soundsFragment.z0().n1.g)) {
                                ViewDataBinding viewDataBinding116 = soundsFragment.l0;
                                viewDataBinding116.getClass();
                                ((FragmentSoundBinding) viewDataBinding116).C.setVisibility(8);
                                ViewDataBinding viewDataBinding117 = soundsFragment.l0;
                                viewDataBinding117.getClass();
                                ((FragmentSoundBinding) viewDataBinding117).z(Boolean.TRUE);
                            }
                        }
                        break;
                    case 4:
                        Boolean bool5 = (Boolean) obj;
                        String str9 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding20 = soundsFragment.l0;
                        viewDataBinding20.getClass();
                        CustomSwitchPreference customSwitchPreference2 = ((FragmentSoundBinding) viewDataBinding20).D;
                        bool5.getClass();
                        customSwitchPreference2.setChecked(bool5.booleanValue());
                        break;
                    case 5:
                        Boolean bool6 = (Boolean) obj;
                        String str10 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding21 = soundsFragment.l0;
                        viewDataBinding21.getClass();
                        CustomSwitchPreference customSwitchPreference3 = ((FragmentSoundBinding) viewDataBinding21).E;
                        bool6.getClass();
                        customSwitchPreference3.setChecked(bool6.booleanValue());
                        break;
                    case 6:
                        Boolean bool7 = (Boolean) obj;
                        String str11 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding22 = soundsFragment.l0;
                        viewDataBinding22.getClass();
                        CustomSwitchPreference customSwitchPreference4 = ((FragmentSoundBinding) viewDataBinding22).G;
                        bool7.getClass();
                        customSwitchPreference4.setChecked(bool7.booleanValue());
                        break;
                    case 7:
                        String str12 = SoundsFragment.y0;
                        boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                        ViewDataBinding viewDataBinding23 = soundsFragment.l0;
                        if (!zBooleanValue2) {
                            viewDataBinding23.getClass();
                            ((FragmentSoundBinding) viewDataBinding23).F.setAlpha(1.0f);
                            ViewDataBinding viewDataBinding24 = soundsFragment.l0;
                            viewDataBinding24.getClass();
                            ((FragmentSoundBinding) viewDataBinding24).H.setAlpha(1.0f);
                        } else {
                            viewDataBinding23.getClass();
                            ((FragmentSoundBinding) viewDataBinding23).F.setAlpha(0.32f);
                            ViewDataBinding viewDataBinding25 = soundsFragment.l0;
                            viewDataBinding25.getClass();
                            ((FragmentSoundBinding) viewDataBinding25).H.setAlpha(0.32f);
                        }
                        break;
                    case 8:
                        String str13 = SoundsFragment.y0;
                        String str14 = (String) soundsFragment.z0().n1.g;
                        if (str14 != null) {
                            Boolean bool8 = (Boolean) soundsFragment.z0().Z.d();
                            boolean zBooleanValue3 = bool8 != null ? bool8.booleanValue() : false;
                            boolean zF = soundsFragment.x0().f(str14, BudsFeature.VOLUME_BOOST, Boolean.valueOf(zBooleanValue3));
                            Log.d(SoundsFragment.y0, "Volume Boost init: model: " + str14 + " India SKU: " + zBooleanValue3);
                            ViewDataBinding viewDataBinding26 = soundsFragment.l0;
                            if (zF) {
                                viewDataBinding26.getClass();
                                ((FragmentSoundBinding) viewDataBinding26).J.setVisibility(0);
                            } else {
                                viewDataBinding26.getClass();
                                ((FragmentSoundBinding) viewDataBinding26).J.setVisibility(8);
                            }
                            soundsFragment.u0();
                        }
                        break;
                    default:
                        Boolean bool9 = (Boolean) obj;
                        String str15 = SoundsFragment.y0;
                        boolean z3 = Logger.a;
                        Log.d(Logger.Companion.a(), "on volume boost selected " + bool9);
                        ViewDataBinding viewDataBinding27 = soundsFragment.l0;
                        viewDataBinding27.getClass();
                        CustomSwitchPreference customSwitchPreference5 = ((FragmentSoundBinding) viewDataBinding27).J;
                        bool9.getClass();
                        customSwitchPreference5.setChecked(bool9.booleanValue());
                        break;
                }
                return unit;
            }
        }));
        final int i8 = 7;
        z0().v0.e(A(), new SoundsFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: mc
            public final /* synthetic */ SoundsFragment g;

            {
                this.g = this;
            }

            /* JADX WARN: Code duplicated, block: B:69:0x028d  */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                String str3;
                int i9 = i8;
                Unit unit = Unit.a;
                SoundsFragment soundsFragment = this.g;
                switch (i9) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        String str4 = SoundsFragment.y0;
                        if (soundsFragment.z0().Y0 && soundsFragment.z0().O(soundsFragment.z0().Z0) == 0) {
                            if (soundsFragment.z0().Z0 && !soundsFragment.z0().a1 && soundsFragment.z0().b1) {
                                Context contextS = soundsFragment.s();
                                Toast.makeText(contextS != null ? contextS.getApplicationContext() : null, R.string.low_latency_on, 1).show();
                            } else if (!soundsFragment.z0().Z0 && soundsFragment.z0().a1 && soundsFragment.z0().b1) {
                                Context contextS2 = soundsFragment.s();
                                Toast.makeText(contextS2 != null ? contextS2.getApplicationContext() : null, R.string.hi_res_on, 1).show();
                            }
                            soundsFragment.z0().Y0 = false;
                        }
                        ViewDataBinding viewDataBinding10 = soundsFragment.l0;
                        viewDataBinding10.getClass();
                        ((FragmentSoundBinding) viewDataBinding10).z(bool);
                        if (bool.booleanValue()) {
                            ViewDataBinding viewDataBinding11 = soundsFragment.l0;
                            viewDataBinding11.getClass();
                            CardView cardView = ((FragmentSoundBinding) viewDataBinding11).C;
                            cardView.getClass();
                            if (cardView.getVisibility() == 0) {
                                ViewDataBinding viewDataBinding12 = soundsFragment.l0;
                                viewDataBinding12.getClass();
                                ((FragmentSoundBinding) viewDataBinding12).C.setVisibility(8);
                            }
                        }
                        if (bool.booleanValue() && (str3 = (String) soundsFragment.z0().n1.g) != null) {
                            soundsFragment.D0(str3);
                            soundsFragment.v0();
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        String str5 = SoundsFragment.y0;
                        String str6 = (String) soundsFragment.z0().n1.g;
                        if (str6 != null) {
                            if (soundsFragment.x0().f(str6, BudsFeature.HI_RES, null) && num != null && num.intValue() == 1) {
                                ViewDataBinding viewDataBinding13 = soundsFragment.l0;
                                viewDataBinding13.getClass();
                                ((FragmentSoundBinding) viewDataBinding13).F.setVisibility(0);
                            } else {
                                ViewDataBinding viewDataBinding14 = soundsFragment.l0;
                                viewDataBinding14.getClass();
                                ((FragmentSoundBinding) viewDataBinding14).F.setVisibility(8);
                            }
                            soundsFragment.u0();
                        }
                        break;
                    case 2:
                        Boolean bool2 = (Boolean) obj;
                        String str7 = SoundsFragment.y0;
                        bool2.getClass();
                        boolean zBooleanValue = bool2.booleanValue();
                        ViewDataBinding viewDataBinding15 = soundsFragment.l0;
                        viewDataBinding15.getClass();
                        ((FragmentSoundBinding) viewDataBinding15).F.setChecked(zBooleanValue);
                        if (zBooleanValue) {
                            soundsFragment.z0();
                            ViewDataBinding viewDataBinding16 = soundsFragment.l0;
                            viewDataBinding16.getClass();
                            CardView cardView2 = ((FragmentSoundBinding) viewDataBinding16).C;
                            cardView2.getClass();
                            if (cardView2.getVisibility() == 0) {
                                ViewDataBinding viewDataBinding17 = soundsFragment.l0;
                                viewDataBinding17.getClass();
                                ((FragmentSoundBinding) viewDataBinding17).C.setVisibility(8);
                            }
                            ViewDataBinding viewDataBinding18 = soundsFragment.l0;
                            viewDataBinding18.getClass();
                            ((FragmentSoundBinding) viewDataBinding18).z(Boolean.TRUE);
                            soundsFragment.z0();
                        } else {
                            soundsFragment.z0();
                            ViewDataBinding viewDataBinding19 = soundsFragment.l0;
                            viewDataBinding19.getClass();
                            CardView cardView3 = ((FragmentSoundBinding) viewDataBinding19).C;
                            cardView3.getClass();
                            boolean z2 = cardView3.getVisibility() == 0;
                            Object objD = soundsFragment.z0().t0.d();
                            Boolean bool3 = Boolean.TRUE;
                            boolean zA = Intrinsics.a(objD, bool3);
                            boolean zA0 = soundsFragment.A0((String) soundsFragment.z0().n1.g);
                            if (!z2) {
                                if (Intrinsics.a(soundsFragment.z0().c1, bool3) && !soundsFragment.z0().Y0 && zA && !soundsFragment.z0().X0 && !soundsFragment.z0().W0) {
                                    soundsFragment.z0();
                                    soundsFragment.C0();
                                }
                                if (soundsFragment.z0().X0) {
                                    soundsFragment.z0().X0 = false;
                                    ViewDataBinding viewDataBinding110 = soundsFragment.l0;
                                    viewDataBinding110.getClass();
                                    ((FragmentSoundBinding) viewDataBinding110).z(bool3);
                                    soundsFragment.z0();
                                }
                            } else if (!zA0) {
                                ViewDataBinding viewDataBinding111 = soundsFragment.l0;
                                viewDataBinding111.getClass();
                                ((FragmentSoundBinding) viewDataBinding111).C.setVisibility(8);
                                ViewDataBinding viewDataBinding112 = soundsFragment.l0;
                                viewDataBinding112.getClass();
                                ((FragmentSoundBinding) viewDataBinding112).z(bool3);
                                if (soundsFragment.z0().X0) {
                                    soundsFragment.z0().X0 = false;
                                    soundsFragment.z0();
                                } else {
                                    ViewDataBinding viewDataBinding113 = soundsFragment.l0;
                                    viewDataBinding113.getClass();
                                    if (((FragmentSoundBinding) viewDataBinding113).H.isChecked()) {
                                        soundsFragment.z0().X0 = false;
                                        soundsFragment.z0();
                                    } else {
                                        soundsFragment.z0();
                                        soundsFragment.C0();
                                    }
                                }
                            }
                        }
                        soundsFragment.z0().c1 = bool2;
                        break;
                    case 3:
                        Boolean bool4 = (Boolean) obj;
                        String str8 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding114 = soundsFragment.l0;
                        viewDataBinding114.getClass();
                        CustomSwitchPreference customSwitchPreference = ((FragmentSoundBinding) viewDataBinding114).H;
                        bool4.getClass();
                        customSwitchPreference.setChecked(bool4.booleanValue());
                        soundsFragment.z0().W0 = false;
                        if (!bool4.booleanValue()) {
                            ViewDataBinding viewDataBinding115 = soundsFragment.l0;
                            viewDataBinding115.getClass();
                            CardView cardView4 = ((FragmentSoundBinding) viewDataBinding115).C;
                            cardView4.getClass();
                            if (cardView4.getVisibility() == 0 && !soundsFragment.A0((String) soundsFragment.z0().n1.g)) {
                                ViewDataBinding viewDataBinding116 = soundsFragment.l0;
                                viewDataBinding116.getClass();
                                ((FragmentSoundBinding) viewDataBinding116).C.setVisibility(8);
                                ViewDataBinding viewDataBinding117 = soundsFragment.l0;
                                viewDataBinding117.getClass();
                                ((FragmentSoundBinding) viewDataBinding117).z(Boolean.TRUE);
                            }
                        }
                        break;
                    case 4:
                        Boolean bool5 = (Boolean) obj;
                        String str9 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding20 = soundsFragment.l0;
                        viewDataBinding20.getClass();
                        CustomSwitchPreference customSwitchPreference2 = ((FragmentSoundBinding) viewDataBinding20).D;
                        bool5.getClass();
                        customSwitchPreference2.setChecked(bool5.booleanValue());
                        break;
                    case 5:
                        Boolean bool6 = (Boolean) obj;
                        String str10 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding21 = soundsFragment.l0;
                        viewDataBinding21.getClass();
                        CustomSwitchPreference customSwitchPreference3 = ((FragmentSoundBinding) viewDataBinding21).E;
                        bool6.getClass();
                        customSwitchPreference3.setChecked(bool6.booleanValue());
                        break;
                    case 6:
                        Boolean bool7 = (Boolean) obj;
                        String str11 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding22 = soundsFragment.l0;
                        viewDataBinding22.getClass();
                        CustomSwitchPreference customSwitchPreference4 = ((FragmentSoundBinding) viewDataBinding22).G;
                        bool7.getClass();
                        customSwitchPreference4.setChecked(bool7.booleanValue());
                        break;
                    case 7:
                        String str12 = SoundsFragment.y0;
                        boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                        ViewDataBinding viewDataBinding23 = soundsFragment.l0;
                        if (!zBooleanValue2) {
                            viewDataBinding23.getClass();
                            ((FragmentSoundBinding) viewDataBinding23).F.setAlpha(1.0f);
                            ViewDataBinding viewDataBinding24 = soundsFragment.l0;
                            viewDataBinding24.getClass();
                            ((FragmentSoundBinding) viewDataBinding24).H.setAlpha(1.0f);
                        } else {
                            viewDataBinding23.getClass();
                            ((FragmentSoundBinding) viewDataBinding23).F.setAlpha(0.32f);
                            ViewDataBinding viewDataBinding25 = soundsFragment.l0;
                            viewDataBinding25.getClass();
                            ((FragmentSoundBinding) viewDataBinding25).H.setAlpha(0.32f);
                        }
                        break;
                    case 8:
                        String str13 = SoundsFragment.y0;
                        String str14 = (String) soundsFragment.z0().n1.g;
                        if (str14 != null) {
                            Boolean bool8 = (Boolean) soundsFragment.z0().Z.d();
                            boolean zBooleanValue3 = bool8 != null ? bool8.booleanValue() : false;
                            boolean zF = soundsFragment.x0().f(str14, BudsFeature.VOLUME_BOOST, Boolean.valueOf(zBooleanValue3));
                            Log.d(SoundsFragment.y0, "Volume Boost init: model: " + str14 + " India SKU: " + zBooleanValue3);
                            ViewDataBinding viewDataBinding26 = soundsFragment.l0;
                            if (zF) {
                                viewDataBinding26.getClass();
                                ((FragmentSoundBinding) viewDataBinding26).J.setVisibility(0);
                            } else {
                                viewDataBinding26.getClass();
                                ((FragmentSoundBinding) viewDataBinding26).J.setVisibility(8);
                            }
                            soundsFragment.u0();
                        }
                        break;
                    default:
                        Boolean bool9 = (Boolean) obj;
                        String str15 = SoundsFragment.y0;
                        boolean z3 = Logger.a;
                        Log.d(Logger.Companion.a(), "on volume boost selected " + bool9);
                        ViewDataBinding viewDataBinding27 = soundsFragment.l0;
                        viewDataBinding27.getClass();
                        CustomSwitchPreference customSwitchPreference5 = ((FragmentSoundBinding) viewDataBinding27).J;
                        bool9.getClass();
                        customSwitchPreference5.setChecked(bool9.booleanValue());
                        break;
                }
                return unit;
            }
        }));
        ViewDataBinding viewDataBinding10 = this.l0;
        viewDataBinding10.getClass();
        ((FragmentSoundBinding) viewDataBinding10).D.setOnClickListener(new nc(this, i));
        ViewDataBinding viewDataBinding11 = this.l0;
        viewDataBinding11.getClass();
        ((FragmentSoundBinding) viewDataBinding11).E.setOnClickListener(new nc(this, i3));
        ViewDataBinding viewDataBinding12 = this.l0;
        viewDataBinding12.getClass();
        ((FragmentSoundBinding) viewDataBinding12).G.setOnClickListener(new nc(this, i2));
        ViewDataBinding viewDataBinding13 = this.l0;
        viewDataBinding13.getClass();
        ((FragmentSoundBinding) viewDataBinding13).F.setOnClickListener(new nc(this, i7));
        y0();
        if (DolbyUtil.a(d0()) != null) {
            State.f(d0());
            Context contextD0 = d0();
            HashMap map = State.c;
            if (map == null || map.size() == 0) {
                State.f(contextD0);
            }
            if (State.m(State.d)) {
                ViewDataBinding viewDataBinding14 = this.l0;
                viewDataBinding14.getClass();
                CustomPreference customPreference2 = ((FragmentSoundBinding) viewDataBinding14).I;
                customPreference2.getClass();
                CustomPreference.b(customPreference2, true, 1.0f);
                customPreference2.setBackground(null);
                ViewDataBinding viewDataBinding15 = this.l0;
                viewDataBinding15.getClass();
                customPreference = ((FragmentSoundBinding) viewDataBinding15).I;
                customPreference.getClass();
                ViewParent parent = customPreference.getParent();
                if (parent instanceof LinearLayoutCompat) {
                }
                if (linearLayoutCompat != null) {
                    linearLayoutCompat.removeView(customPreference);
                    linearLayoutCompat.addView(customPreference, 0);
                }
            } else {
                y0();
                if (Intrinsics.a(DolbyUtil.a(d0()), "com.motorola.dolby.dolbyui")) {
                    ViewDataBinding viewDataBinding16 = this.l0;
                    viewDataBinding16.getClass();
                    CustomPreference customPreference3 = ((FragmentSoundBinding) viewDataBinding16).I;
                    customPreference3.getClass();
                    CustomPreference.b(customPreference3, false, 0.5f);
                    customPreference3.setBackground(null);
                    ViewDataBinding viewDataBinding17 = this.l0;
                    viewDataBinding17.getClass();
                    CustomPreference customPreference4 = ((FragmentSoundBinding) viewDataBinding17).I;
                    customPreference4.getClass();
                    B0(customPreference4);
                } else {
                    ViewDataBinding viewDataBinding18 = this.l0;
                    viewDataBinding18.getClass();
                    CustomPreference customPreference5 = ((FragmentSoundBinding) viewDataBinding18).I;
                    customPreference5.getClass();
                    CustomPreference.b(customPreference5, true, 1.0f);
                    customPreference5.setBackground(null);
                    ViewDataBinding viewDataBinding19 = this.l0;
                    viewDataBinding19.getClass();
                    customPreference = ((FragmentSoundBinding) viewDataBinding19).I;
                    customPreference.getClass();
                    ViewParent parent2 = customPreference.getParent();
                    linearLayoutCompat = parent2 instanceof LinearLayoutCompat ? (LinearLayoutCompat) parent2 : null;
                    if (linearLayoutCompat != null) {
                        linearLayoutCompat.removeView(customPreference);
                        linearLayoutCompat.addView(customPreference, 0);
                    }
                }
            }
        } else {
            ViewDataBinding viewDataBinding20 = this.l0;
            viewDataBinding20.getClass();
            CustomPreference customPreference6 = ((FragmentSoundBinding) viewDataBinding20).I;
            customPreference6.getClass();
            CustomPreference.b(customPreference6, false, 0.5f);
            customPreference6.setBackground(null);
            ViewDataBinding viewDataBinding21 = this.l0;
            viewDataBinding21.getClass();
            CustomPreference customPreference7 = ((FragmentSoundBinding) viewDataBinding21).I;
            customPreference7.getClass();
            B0(customPreference7);
        }
        ViewDataBinding viewDataBinding22 = this.l0;
        viewDataBinding22.getClass();
        ((FragmentSoundBinding) viewDataBinding22).H.setOnClickListener(new nc(this, i8));
        ViewDataBinding viewDataBinding23 = this.l0;
        viewDataBinding23.getClass();
        ((FragmentSoundBinding) viewDataBinding23).A.setOnClickListener(new g(i7, this));
        ViewDataBinding viewDataBinding24 = this.l0;
        viewDataBinding24.getClass();
        final int i9 = 8;
        ((FragmentSoundBinding) viewDataBinding24).I.setOnClickListener(new nc(this, i9));
        z0().b0.e(A(), new SoundsFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: mc
            public final /* synthetic */ SoundsFragment g;

            {
                this.g = this;
            }

            /* JADX WARN: Code duplicated, block: B:69:0x028d  */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                String str3;
                int i10 = i9;
                Unit unit = Unit.a;
                SoundsFragment soundsFragment = this.g;
                switch (i10) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        String str4 = SoundsFragment.y0;
                        if (soundsFragment.z0().Y0 && soundsFragment.z0().O(soundsFragment.z0().Z0) == 0) {
                            if (soundsFragment.z0().Z0 && !soundsFragment.z0().a1 && soundsFragment.z0().b1) {
                                Context contextS = soundsFragment.s();
                                Toast.makeText(contextS != null ? contextS.getApplicationContext() : null, R.string.low_latency_on, 1).show();
                            } else if (!soundsFragment.z0().Z0 && soundsFragment.z0().a1 && soundsFragment.z0().b1) {
                                Context contextS2 = soundsFragment.s();
                                Toast.makeText(contextS2 != null ? contextS2.getApplicationContext() : null, R.string.hi_res_on, 1).show();
                            }
                            soundsFragment.z0().Y0 = false;
                        }
                        ViewDataBinding viewDataBinding110 = soundsFragment.l0;
                        viewDataBinding110.getClass();
                        ((FragmentSoundBinding) viewDataBinding110).z(bool);
                        if (bool.booleanValue()) {
                            ViewDataBinding viewDataBinding111 = soundsFragment.l0;
                            viewDataBinding111.getClass();
                            CardView cardView = ((FragmentSoundBinding) viewDataBinding111).C;
                            cardView.getClass();
                            if (cardView.getVisibility() == 0) {
                                ViewDataBinding viewDataBinding112 = soundsFragment.l0;
                                viewDataBinding112.getClass();
                                ((FragmentSoundBinding) viewDataBinding112).C.setVisibility(8);
                            }
                        }
                        if (bool.booleanValue() && (str3 = (String) soundsFragment.z0().n1.g) != null) {
                            soundsFragment.D0(str3);
                            soundsFragment.v0();
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        String str5 = SoundsFragment.y0;
                        String str6 = (String) soundsFragment.z0().n1.g;
                        if (str6 != null) {
                            if (soundsFragment.x0().f(str6, BudsFeature.HI_RES, null) && num != null && num.intValue() == 1) {
                                ViewDataBinding viewDataBinding113 = soundsFragment.l0;
                                viewDataBinding113.getClass();
                                ((FragmentSoundBinding) viewDataBinding113).F.setVisibility(0);
                            } else {
                                ViewDataBinding viewDataBinding114 = soundsFragment.l0;
                                viewDataBinding114.getClass();
                                ((FragmentSoundBinding) viewDataBinding114).F.setVisibility(8);
                            }
                            soundsFragment.u0();
                        }
                        break;
                    case 2:
                        Boolean bool2 = (Boolean) obj;
                        String str7 = SoundsFragment.y0;
                        bool2.getClass();
                        boolean zBooleanValue = bool2.booleanValue();
                        ViewDataBinding viewDataBinding115 = soundsFragment.l0;
                        viewDataBinding115.getClass();
                        ((FragmentSoundBinding) viewDataBinding115).F.setChecked(zBooleanValue);
                        if (zBooleanValue) {
                            soundsFragment.z0();
                            ViewDataBinding viewDataBinding116 = soundsFragment.l0;
                            viewDataBinding116.getClass();
                            CardView cardView2 = ((FragmentSoundBinding) viewDataBinding116).C;
                            cardView2.getClass();
                            if (cardView2.getVisibility() == 0) {
                                ViewDataBinding viewDataBinding117 = soundsFragment.l0;
                                viewDataBinding117.getClass();
                                ((FragmentSoundBinding) viewDataBinding117).C.setVisibility(8);
                            }
                            ViewDataBinding viewDataBinding118 = soundsFragment.l0;
                            viewDataBinding118.getClass();
                            ((FragmentSoundBinding) viewDataBinding118).z(Boolean.TRUE);
                            soundsFragment.z0();
                        } else {
                            soundsFragment.z0();
                            ViewDataBinding viewDataBinding119 = soundsFragment.l0;
                            viewDataBinding119.getClass();
                            CardView cardView3 = ((FragmentSoundBinding) viewDataBinding119).C;
                            cardView3.getClass();
                            boolean z2 = cardView3.getVisibility() == 0;
                            Object objD = soundsFragment.z0().t0.d();
                            Boolean bool3 = Boolean.TRUE;
                            boolean zA = Intrinsics.a(objD, bool3);
                            boolean zA0 = soundsFragment.A0((String) soundsFragment.z0().n1.g);
                            if (!z2) {
                                if (Intrinsics.a(soundsFragment.z0().c1, bool3) && !soundsFragment.z0().Y0 && zA && !soundsFragment.z0().X0 && !soundsFragment.z0().W0) {
                                    soundsFragment.z0();
                                    soundsFragment.C0();
                                }
                                if (soundsFragment.z0().X0) {
                                    soundsFragment.z0().X0 = false;
                                    ViewDataBinding viewDataBinding1110 = soundsFragment.l0;
                                    viewDataBinding1110.getClass();
                                    ((FragmentSoundBinding) viewDataBinding1110).z(bool3);
                                    soundsFragment.z0();
                                }
                            } else if (!zA0) {
                                ViewDataBinding viewDataBinding1111 = soundsFragment.l0;
                                viewDataBinding1111.getClass();
                                ((FragmentSoundBinding) viewDataBinding1111).C.setVisibility(8);
                                ViewDataBinding viewDataBinding1112 = soundsFragment.l0;
                                viewDataBinding1112.getClass();
                                ((FragmentSoundBinding) viewDataBinding1112).z(bool3);
                                if (soundsFragment.z0().X0) {
                                    soundsFragment.z0().X0 = false;
                                    soundsFragment.z0();
                                } else {
                                    ViewDataBinding viewDataBinding1113 = soundsFragment.l0;
                                    viewDataBinding1113.getClass();
                                    if (((FragmentSoundBinding) viewDataBinding1113).H.isChecked()) {
                                        soundsFragment.z0().X0 = false;
                                        soundsFragment.z0();
                                    } else {
                                        soundsFragment.z0();
                                        soundsFragment.C0();
                                    }
                                }
                            }
                        }
                        soundsFragment.z0().c1 = bool2;
                        break;
                    case 3:
                        Boolean bool4 = (Boolean) obj;
                        String str8 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding1114 = soundsFragment.l0;
                        viewDataBinding1114.getClass();
                        CustomSwitchPreference customSwitchPreference = ((FragmentSoundBinding) viewDataBinding1114).H;
                        bool4.getClass();
                        customSwitchPreference.setChecked(bool4.booleanValue());
                        soundsFragment.z0().W0 = false;
                        if (!bool4.booleanValue()) {
                            ViewDataBinding viewDataBinding1115 = soundsFragment.l0;
                            viewDataBinding1115.getClass();
                            CardView cardView4 = ((FragmentSoundBinding) viewDataBinding1115).C;
                            cardView4.getClass();
                            if (cardView4.getVisibility() == 0 && !soundsFragment.A0((String) soundsFragment.z0().n1.g)) {
                                ViewDataBinding viewDataBinding1116 = soundsFragment.l0;
                                viewDataBinding1116.getClass();
                                ((FragmentSoundBinding) viewDataBinding1116).C.setVisibility(8);
                                ViewDataBinding viewDataBinding1117 = soundsFragment.l0;
                                viewDataBinding1117.getClass();
                                ((FragmentSoundBinding) viewDataBinding1117).z(Boolean.TRUE);
                            }
                        }
                        break;
                    case 4:
                        Boolean bool5 = (Boolean) obj;
                        String str9 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding25 = soundsFragment.l0;
                        viewDataBinding25.getClass();
                        CustomSwitchPreference customSwitchPreference2 = ((FragmentSoundBinding) viewDataBinding25).D;
                        bool5.getClass();
                        customSwitchPreference2.setChecked(bool5.booleanValue());
                        break;
                    case 5:
                        Boolean bool6 = (Boolean) obj;
                        String str10 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding26 = soundsFragment.l0;
                        viewDataBinding26.getClass();
                        CustomSwitchPreference customSwitchPreference3 = ((FragmentSoundBinding) viewDataBinding26).E;
                        bool6.getClass();
                        customSwitchPreference3.setChecked(bool6.booleanValue());
                        break;
                    case 6:
                        Boolean bool7 = (Boolean) obj;
                        String str11 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding27 = soundsFragment.l0;
                        viewDataBinding27.getClass();
                        CustomSwitchPreference customSwitchPreference4 = ((FragmentSoundBinding) viewDataBinding27).G;
                        bool7.getClass();
                        customSwitchPreference4.setChecked(bool7.booleanValue());
                        break;
                    case 7:
                        String str12 = SoundsFragment.y0;
                        boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                        ViewDataBinding viewDataBinding28 = soundsFragment.l0;
                        if (!zBooleanValue2) {
                            viewDataBinding28.getClass();
                            ((FragmentSoundBinding) viewDataBinding28).F.setAlpha(1.0f);
                            ViewDataBinding viewDataBinding29 = soundsFragment.l0;
                            viewDataBinding29.getClass();
                            ((FragmentSoundBinding) viewDataBinding29).H.setAlpha(1.0f);
                        } else {
                            viewDataBinding28.getClass();
                            ((FragmentSoundBinding) viewDataBinding28).F.setAlpha(0.32f);
                            ViewDataBinding viewDataBinding210 = soundsFragment.l0;
                            viewDataBinding210.getClass();
                            ((FragmentSoundBinding) viewDataBinding210).H.setAlpha(0.32f);
                        }
                        break;
                    case 8:
                        String str13 = SoundsFragment.y0;
                        String str14 = (String) soundsFragment.z0().n1.g;
                        if (str14 != null) {
                            Boolean bool8 = (Boolean) soundsFragment.z0().Z.d();
                            boolean zBooleanValue3 = bool8 != null ? bool8.booleanValue() : false;
                            boolean zF = soundsFragment.x0().f(str14, BudsFeature.VOLUME_BOOST, Boolean.valueOf(zBooleanValue3));
                            Log.d(SoundsFragment.y0, "Volume Boost init: model: " + str14 + " India SKU: " + zBooleanValue3);
                            ViewDataBinding viewDataBinding211 = soundsFragment.l0;
                            if (zF) {
                                viewDataBinding211.getClass();
                                ((FragmentSoundBinding) viewDataBinding211).J.setVisibility(0);
                            } else {
                                viewDataBinding211.getClass();
                                ((FragmentSoundBinding) viewDataBinding211).J.setVisibility(8);
                            }
                            soundsFragment.u0();
                        }
                        break;
                    default:
                        Boolean bool9 = (Boolean) obj;
                        String str15 = SoundsFragment.y0;
                        boolean z3 = Logger.a;
                        Log.d(Logger.Companion.a(), "on volume boost selected " + bool9);
                        ViewDataBinding viewDataBinding212 = soundsFragment.l0;
                        viewDataBinding212.getClass();
                        CustomSwitchPreference customSwitchPreference5 = ((FragmentSoundBinding) viewDataBinding212).J;
                        bool9.getClass();
                        customSwitchPreference5.setChecked(bool9.booleanValue());
                        break;
                }
                return unit;
            }
        }));
        final int i10 = 9;
        z0().a0.e(A(), new SoundsFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: mc
            public final /* synthetic */ SoundsFragment g;

            {
                this.g = this;
            }

            /* JADX WARN: Code duplicated, block: B:69:0x028d  */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                String str3;
                int i11 = i10;
                Unit unit = Unit.a;
                SoundsFragment soundsFragment = this.g;
                switch (i11) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        String str4 = SoundsFragment.y0;
                        if (soundsFragment.z0().Y0 && soundsFragment.z0().O(soundsFragment.z0().Z0) == 0) {
                            if (soundsFragment.z0().Z0 && !soundsFragment.z0().a1 && soundsFragment.z0().b1) {
                                Context contextS = soundsFragment.s();
                                Toast.makeText(contextS != null ? contextS.getApplicationContext() : null, R.string.low_latency_on, 1).show();
                            } else if (!soundsFragment.z0().Z0 && soundsFragment.z0().a1 && soundsFragment.z0().b1) {
                                Context contextS2 = soundsFragment.s();
                                Toast.makeText(contextS2 != null ? contextS2.getApplicationContext() : null, R.string.hi_res_on, 1).show();
                            }
                            soundsFragment.z0().Y0 = false;
                        }
                        ViewDataBinding viewDataBinding110 = soundsFragment.l0;
                        viewDataBinding110.getClass();
                        ((FragmentSoundBinding) viewDataBinding110).z(bool);
                        if (bool.booleanValue()) {
                            ViewDataBinding viewDataBinding111 = soundsFragment.l0;
                            viewDataBinding111.getClass();
                            CardView cardView = ((FragmentSoundBinding) viewDataBinding111).C;
                            cardView.getClass();
                            if (cardView.getVisibility() == 0) {
                                ViewDataBinding viewDataBinding112 = soundsFragment.l0;
                                viewDataBinding112.getClass();
                                ((FragmentSoundBinding) viewDataBinding112).C.setVisibility(8);
                            }
                        }
                        if (bool.booleanValue() && (str3 = (String) soundsFragment.z0().n1.g) != null) {
                            soundsFragment.D0(str3);
                            soundsFragment.v0();
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        String str5 = SoundsFragment.y0;
                        String str6 = (String) soundsFragment.z0().n1.g;
                        if (str6 != null) {
                            if (soundsFragment.x0().f(str6, BudsFeature.HI_RES, null) && num != null && num.intValue() == 1) {
                                ViewDataBinding viewDataBinding113 = soundsFragment.l0;
                                viewDataBinding113.getClass();
                                ((FragmentSoundBinding) viewDataBinding113).F.setVisibility(0);
                            } else {
                                ViewDataBinding viewDataBinding114 = soundsFragment.l0;
                                viewDataBinding114.getClass();
                                ((FragmentSoundBinding) viewDataBinding114).F.setVisibility(8);
                            }
                            soundsFragment.u0();
                        }
                        break;
                    case 2:
                        Boolean bool2 = (Boolean) obj;
                        String str7 = SoundsFragment.y0;
                        bool2.getClass();
                        boolean zBooleanValue = bool2.booleanValue();
                        ViewDataBinding viewDataBinding115 = soundsFragment.l0;
                        viewDataBinding115.getClass();
                        ((FragmentSoundBinding) viewDataBinding115).F.setChecked(zBooleanValue);
                        if (zBooleanValue) {
                            soundsFragment.z0();
                            ViewDataBinding viewDataBinding116 = soundsFragment.l0;
                            viewDataBinding116.getClass();
                            CardView cardView2 = ((FragmentSoundBinding) viewDataBinding116).C;
                            cardView2.getClass();
                            if (cardView2.getVisibility() == 0) {
                                ViewDataBinding viewDataBinding117 = soundsFragment.l0;
                                viewDataBinding117.getClass();
                                ((FragmentSoundBinding) viewDataBinding117).C.setVisibility(8);
                            }
                            ViewDataBinding viewDataBinding118 = soundsFragment.l0;
                            viewDataBinding118.getClass();
                            ((FragmentSoundBinding) viewDataBinding118).z(Boolean.TRUE);
                            soundsFragment.z0();
                        } else {
                            soundsFragment.z0();
                            ViewDataBinding viewDataBinding119 = soundsFragment.l0;
                            viewDataBinding119.getClass();
                            CardView cardView3 = ((FragmentSoundBinding) viewDataBinding119).C;
                            cardView3.getClass();
                            boolean z2 = cardView3.getVisibility() == 0;
                            Object objD = soundsFragment.z0().t0.d();
                            Boolean bool3 = Boolean.TRUE;
                            boolean zA = Intrinsics.a(objD, bool3);
                            boolean zA0 = soundsFragment.A0((String) soundsFragment.z0().n1.g);
                            if (!z2) {
                                if (Intrinsics.a(soundsFragment.z0().c1, bool3) && !soundsFragment.z0().Y0 && zA && !soundsFragment.z0().X0 && !soundsFragment.z0().W0) {
                                    soundsFragment.z0();
                                    soundsFragment.C0();
                                }
                                if (soundsFragment.z0().X0) {
                                    soundsFragment.z0().X0 = false;
                                    ViewDataBinding viewDataBinding1110 = soundsFragment.l0;
                                    viewDataBinding1110.getClass();
                                    ((FragmentSoundBinding) viewDataBinding1110).z(bool3);
                                    soundsFragment.z0();
                                }
                            } else if (!zA0) {
                                ViewDataBinding viewDataBinding1111 = soundsFragment.l0;
                                viewDataBinding1111.getClass();
                                ((FragmentSoundBinding) viewDataBinding1111).C.setVisibility(8);
                                ViewDataBinding viewDataBinding1112 = soundsFragment.l0;
                                viewDataBinding1112.getClass();
                                ((FragmentSoundBinding) viewDataBinding1112).z(bool3);
                                if (soundsFragment.z0().X0) {
                                    soundsFragment.z0().X0 = false;
                                    soundsFragment.z0();
                                } else {
                                    ViewDataBinding viewDataBinding1113 = soundsFragment.l0;
                                    viewDataBinding1113.getClass();
                                    if (((FragmentSoundBinding) viewDataBinding1113).H.isChecked()) {
                                        soundsFragment.z0().X0 = false;
                                        soundsFragment.z0();
                                    } else {
                                        soundsFragment.z0();
                                        soundsFragment.C0();
                                    }
                                }
                            }
                        }
                        soundsFragment.z0().c1 = bool2;
                        break;
                    case 3:
                        Boolean bool4 = (Boolean) obj;
                        String str8 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding1114 = soundsFragment.l0;
                        viewDataBinding1114.getClass();
                        CustomSwitchPreference customSwitchPreference = ((FragmentSoundBinding) viewDataBinding1114).H;
                        bool4.getClass();
                        customSwitchPreference.setChecked(bool4.booleanValue());
                        soundsFragment.z0().W0 = false;
                        if (!bool4.booleanValue()) {
                            ViewDataBinding viewDataBinding1115 = soundsFragment.l0;
                            viewDataBinding1115.getClass();
                            CardView cardView4 = ((FragmentSoundBinding) viewDataBinding1115).C;
                            cardView4.getClass();
                            if (cardView4.getVisibility() == 0 && !soundsFragment.A0((String) soundsFragment.z0().n1.g)) {
                                ViewDataBinding viewDataBinding1116 = soundsFragment.l0;
                                viewDataBinding1116.getClass();
                                ((FragmentSoundBinding) viewDataBinding1116).C.setVisibility(8);
                                ViewDataBinding viewDataBinding1117 = soundsFragment.l0;
                                viewDataBinding1117.getClass();
                                ((FragmentSoundBinding) viewDataBinding1117).z(Boolean.TRUE);
                            }
                        }
                        break;
                    case 4:
                        Boolean bool5 = (Boolean) obj;
                        String str9 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding25 = soundsFragment.l0;
                        viewDataBinding25.getClass();
                        CustomSwitchPreference customSwitchPreference2 = ((FragmentSoundBinding) viewDataBinding25).D;
                        bool5.getClass();
                        customSwitchPreference2.setChecked(bool5.booleanValue());
                        break;
                    case 5:
                        Boolean bool6 = (Boolean) obj;
                        String str10 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding26 = soundsFragment.l0;
                        viewDataBinding26.getClass();
                        CustomSwitchPreference customSwitchPreference3 = ((FragmentSoundBinding) viewDataBinding26).E;
                        bool6.getClass();
                        customSwitchPreference3.setChecked(bool6.booleanValue());
                        break;
                    case 6:
                        Boolean bool7 = (Boolean) obj;
                        String str11 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding27 = soundsFragment.l0;
                        viewDataBinding27.getClass();
                        CustomSwitchPreference customSwitchPreference4 = ((FragmentSoundBinding) viewDataBinding27).G;
                        bool7.getClass();
                        customSwitchPreference4.setChecked(bool7.booleanValue());
                        break;
                    case 7:
                        String str12 = SoundsFragment.y0;
                        boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                        ViewDataBinding viewDataBinding28 = soundsFragment.l0;
                        if (!zBooleanValue2) {
                            viewDataBinding28.getClass();
                            ((FragmentSoundBinding) viewDataBinding28).F.setAlpha(1.0f);
                            ViewDataBinding viewDataBinding29 = soundsFragment.l0;
                            viewDataBinding29.getClass();
                            ((FragmentSoundBinding) viewDataBinding29).H.setAlpha(1.0f);
                        } else {
                            viewDataBinding28.getClass();
                            ((FragmentSoundBinding) viewDataBinding28).F.setAlpha(0.32f);
                            ViewDataBinding viewDataBinding210 = soundsFragment.l0;
                            viewDataBinding210.getClass();
                            ((FragmentSoundBinding) viewDataBinding210).H.setAlpha(0.32f);
                        }
                        break;
                    case 8:
                        String str13 = SoundsFragment.y0;
                        String str14 = (String) soundsFragment.z0().n1.g;
                        if (str14 != null) {
                            Boolean bool8 = (Boolean) soundsFragment.z0().Z.d();
                            boolean zBooleanValue3 = bool8 != null ? bool8.booleanValue() : false;
                            boolean zF = soundsFragment.x0().f(str14, BudsFeature.VOLUME_BOOST, Boolean.valueOf(zBooleanValue3));
                            Log.d(SoundsFragment.y0, "Volume Boost init: model: " + str14 + " India SKU: " + zBooleanValue3);
                            ViewDataBinding viewDataBinding211 = soundsFragment.l0;
                            if (zF) {
                                viewDataBinding211.getClass();
                                ((FragmentSoundBinding) viewDataBinding211).J.setVisibility(0);
                            } else {
                                viewDataBinding211.getClass();
                                ((FragmentSoundBinding) viewDataBinding211).J.setVisibility(8);
                            }
                            soundsFragment.u0();
                        }
                        break;
                    default:
                        Boolean bool9 = (Boolean) obj;
                        String str15 = SoundsFragment.y0;
                        boolean z3 = Logger.a;
                        Log.d(Logger.Companion.a(), "on volume boost selected " + bool9);
                        ViewDataBinding viewDataBinding212 = soundsFragment.l0;
                        viewDataBinding212.getClass();
                        CustomSwitchPreference customSwitchPreference5 = ((FragmentSoundBinding) viewDataBinding212).J;
                        bool9.getClass();
                        customSwitchPreference5.setChecked(bool9.booleanValue());
                        break;
                }
                return unit;
            }
        }));
        ViewDataBinding viewDataBinding25 = this.l0;
        viewDataBinding25.getClass();
        ((FragmentSoundBinding) viewDataBinding25).J.setOnClickListener(new nc(this, i10));
        z0().s0.e(A(), new SoundsFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: mc
            public final /* synthetic */ SoundsFragment g;

            {
                this.g = this;
            }

            /* JADX WARN: Code duplicated, block: B:69:0x028d  */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                String str3;
                int i11 = i3;
                Unit unit = Unit.a;
                SoundsFragment soundsFragment = this.g;
                switch (i11) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        String str4 = SoundsFragment.y0;
                        if (soundsFragment.z0().Y0 && soundsFragment.z0().O(soundsFragment.z0().Z0) == 0) {
                            if (soundsFragment.z0().Z0 && !soundsFragment.z0().a1 && soundsFragment.z0().b1) {
                                Context contextS = soundsFragment.s();
                                Toast.makeText(contextS != null ? contextS.getApplicationContext() : null, R.string.low_latency_on, 1).show();
                            } else if (!soundsFragment.z0().Z0 && soundsFragment.z0().a1 && soundsFragment.z0().b1) {
                                Context contextS2 = soundsFragment.s();
                                Toast.makeText(contextS2 != null ? contextS2.getApplicationContext() : null, R.string.hi_res_on, 1).show();
                            }
                            soundsFragment.z0().Y0 = false;
                        }
                        ViewDataBinding viewDataBinding110 = soundsFragment.l0;
                        viewDataBinding110.getClass();
                        ((FragmentSoundBinding) viewDataBinding110).z(bool);
                        if (bool.booleanValue()) {
                            ViewDataBinding viewDataBinding111 = soundsFragment.l0;
                            viewDataBinding111.getClass();
                            CardView cardView = ((FragmentSoundBinding) viewDataBinding111).C;
                            cardView.getClass();
                            if (cardView.getVisibility() == 0) {
                                ViewDataBinding viewDataBinding112 = soundsFragment.l0;
                                viewDataBinding112.getClass();
                                ((FragmentSoundBinding) viewDataBinding112).C.setVisibility(8);
                            }
                        }
                        if (bool.booleanValue() && (str3 = (String) soundsFragment.z0().n1.g) != null) {
                            soundsFragment.D0(str3);
                            soundsFragment.v0();
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        String str5 = SoundsFragment.y0;
                        String str6 = (String) soundsFragment.z0().n1.g;
                        if (str6 != null) {
                            if (soundsFragment.x0().f(str6, BudsFeature.HI_RES, null) && num != null && num.intValue() == 1) {
                                ViewDataBinding viewDataBinding113 = soundsFragment.l0;
                                viewDataBinding113.getClass();
                                ((FragmentSoundBinding) viewDataBinding113).F.setVisibility(0);
                            } else {
                                ViewDataBinding viewDataBinding114 = soundsFragment.l0;
                                viewDataBinding114.getClass();
                                ((FragmentSoundBinding) viewDataBinding114).F.setVisibility(8);
                            }
                            soundsFragment.u0();
                        }
                        break;
                    case 2:
                        Boolean bool2 = (Boolean) obj;
                        String str7 = SoundsFragment.y0;
                        bool2.getClass();
                        boolean zBooleanValue = bool2.booleanValue();
                        ViewDataBinding viewDataBinding115 = soundsFragment.l0;
                        viewDataBinding115.getClass();
                        ((FragmentSoundBinding) viewDataBinding115).F.setChecked(zBooleanValue);
                        if (zBooleanValue) {
                            soundsFragment.z0();
                            ViewDataBinding viewDataBinding116 = soundsFragment.l0;
                            viewDataBinding116.getClass();
                            CardView cardView2 = ((FragmentSoundBinding) viewDataBinding116).C;
                            cardView2.getClass();
                            if (cardView2.getVisibility() == 0) {
                                ViewDataBinding viewDataBinding117 = soundsFragment.l0;
                                viewDataBinding117.getClass();
                                ((FragmentSoundBinding) viewDataBinding117).C.setVisibility(8);
                            }
                            ViewDataBinding viewDataBinding118 = soundsFragment.l0;
                            viewDataBinding118.getClass();
                            ((FragmentSoundBinding) viewDataBinding118).z(Boolean.TRUE);
                            soundsFragment.z0();
                        } else {
                            soundsFragment.z0();
                            ViewDataBinding viewDataBinding119 = soundsFragment.l0;
                            viewDataBinding119.getClass();
                            CardView cardView3 = ((FragmentSoundBinding) viewDataBinding119).C;
                            cardView3.getClass();
                            boolean z2 = cardView3.getVisibility() == 0;
                            Object objD = soundsFragment.z0().t0.d();
                            Boolean bool3 = Boolean.TRUE;
                            boolean zA = Intrinsics.a(objD, bool3);
                            boolean zA0 = soundsFragment.A0((String) soundsFragment.z0().n1.g);
                            if (!z2) {
                                if (Intrinsics.a(soundsFragment.z0().c1, bool3) && !soundsFragment.z0().Y0 && zA && !soundsFragment.z0().X0 && !soundsFragment.z0().W0) {
                                    soundsFragment.z0();
                                    soundsFragment.C0();
                                }
                                if (soundsFragment.z0().X0) {
                                    soundsFragment.z0().X0 = false;
                                    ViewDataBinding viewDataBinding1110 = soundsFragment.l0;
                                    viewDataBinding1110.getClass();
                                    ((FragmentSoundBinding) viewDataBinding1110).z(bool3);
                                    soundsFragment.z0();
                                }
                            } else if (!zA0) {
                                ViewDataBinding viewDataBinding1111 = soundsFragment.l0;
                                viewDataBinding1111.getClass();
                                ((FragmentSoundBinding) viewDataBinding1111).C.setVisibility(8);
                                ViewDataBinding viewDataBinding1112 = soundsFragment.l0;
                                viewDataBinding1112.getClass();
                                ((FragmentSoundBinding) viewDataBinding1112).z(bool3);
                                if (soundsFragment.z0().X0) {
                                    soundsFragment.z0().X0 = false;
                                    soundsFragment.z0();
                                } else {
                                    ViewDataBinding viewDataBinding1113 = soundsFragment.l0;
                                    viewDataBinding1113.getClass();
                                    if (((FragmentSoundBinding) viewDataBinding1113).H.isChecked()) {
                                        soundsFragment.z0().X0 = false;
                                        soundsFragment.z0();
                                    } else {
                                        soundsFragment.z0();
                                        soundsFragment.C0();
                                    }
                                }
                            }
                        }
                        soundsFragment.z0().c1 = bool2;
                        break;
                    case 3:
                        Boolean bool4 = (Boolean) obj;
                        String str8 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding1114 = soundsFragment.l0;
                        viewDataBinding1114.getClass();
                        CustomSwitchPreference customSwitchPreference = ((FragmentSoundBinding) viewDataBinding1114).H;
                        bool4.getClass();
                        customSwitchPreference.setChecked(bool4.booleanValue());
                        soundsFragment.z0().W0 = false;
                        if (!bool4.booleanValue()) {
                            ViewDataBinding viewDataBinding1115 = soundsFragment.l0;
                            viewDataBinding1115.getClass();
                            CardView cardView4 = ((FragmentSoundBinding) viewDataBinding1115).C;
                            cardView4.getClass();
                            if (cardView4.getVisibility() == 0 && !soundsFragment.A0((String) soundsFragment.z0().n1.g)) {
                                ViewDataBinding viewDataBinding1116 = soundsFragment.l0;
                                viewDataBinding1116.getClass();
                                ((FragmentSoundBinding) viewDataBinding1116).C.setVisibility(8);
                                ViewDataBinding viewDataBinding1117 = soundsFragment.l0;
                                viewDataBinding1117.getClass();
                                ((FragmentSoundBinding) viewDataBinding1117).z(Boolean.TRUE);
                            }
                        }
                        break;
                    case 4:
                        Boolean bool5 = (Boolean) obj;
                        String str9 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding26 = soundsFragment.l0;
                        viewDataBinding26.getClass();
                        CustomSwitchPreference customSwitchPreference2 = ((FragmentSoundBinding) viewDataBinding26).D;
                        bool5.getClass();
                        customSwitchPreference2.setChecked(bool5.booleanValue());
                        break;
                    case 5:
                        Boolean bool6 = (Boolean) obj;
                        String str10 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding27 = soundsFragment.l0;
                        viewDataBinding27.getClass();
                        CustomSwitchPreference customSwitchPreference3 = ((FragmentSoundBinding) viewDataBinding27).E;
                        bool6.getClass();
                        customSwitchPreference3.setChecked(bool6.booleanValue());
                        break;
                    case 6:
                        Boolean bool7 = (Boolean) obj;
                        String str11 = SoundsFragment.y0;
                        ViewDataBinding viewDataBinding28 = soundsFragment.l0;
                        viewDataBinding28.getClass();
                        CustomSwitchPreference customSwitchPreference4 = ((FragmentSoundBinding) viewDataBinding28).G;
                        bool7.getClass();
                        customSwitchPreference4.setChecked(bool7.booleanValue());
                        break;
                    case 7:
                        String str12 = SoundsFragment.y0;
                        boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                        ViewDataBinding viewDataBinding29 = soundsFragment.l0;
                        if (!zBooleanValue2) {
                            viewDataBinding29.getClass();
                            ((FragmentSoundBinding) viewDataBinding29).F.setAlpha(1.0f);
                            ViewDataBinding viewDataBinding210 = soundsFragment.l0;
                            viewDataBinding210.getClass();
                            ((FragmentSoundBinding) viewDataBinding210).H.setAlpha(1.0f);
                        } else {
                            viewDataBinding29.getClass();
                            ((FragmentSoundBinding) viewDataBinding29).F.setAlpha(0.32f);
                            ViewDataBinding viewDataBinding211 = soundsFragment.l0;
                            viewDataBinding211.getClass();
                            ((FragmentSoundBinding) viewDataBinding211).H.setAlpha(0.32f);
                        }
                        break;
                    case 8:
                        String str13 = SoundsFragment.y0;
                        String str14 = (String) soundsFragment.z0().n1.g;
                        if (str14 != null) {
                            Boolean bool8 = (Boolean) soundsFragment.z0().Z.d();
                            boolean zBooleanValue3 = bool8 != null ? bool8.booleanValue() : false;
                            boolean zF = soundsFragment.x0().f(str14, BudsFeature.VOLUME_BOOST, Boolean.valueOf(zBooleanValue3));
                            Log.d(SoundsFragment.y0, "Volume Boost init: model: " + str14 + " India SKU: " + zBooleanValue3);
                            ViewDataBinding viewDataBinding212 = soundsFragment.l0;
                            if (zF) {
                                viewDataBinding212.getClass();
                                ((FragmentSoundBinding) viewDataBinding212).J.setVisibility(0);
                            } else {
                                viewDataBinding212.getClass();
                                ((FragmentSoundBinding) viewDataBinding212).J.setVisibility(8);
                            }
                            soundsFragment.u0();
                        }
                        break;
                    default:
                        Boolean bool9 = (Boolean) obj;
                        String str15 = SoundsFragment.y0;
                        boolean z3 = Logger.a;
                        Log.d(Logger.Companion.a(), "on volume boost selected " + bool9);
                        ViewDataBinding viewDataBinding213 = soundsFragment.l0;
                        viewDataBinding213.getClass();
                        CustomSwitchPreference customSwitchPreference5 = ((FragmentSoundBinding) viewDataBinding213).J;
                        bool9.getClass();
                        customSwitchPreference5.setChecked(bool9.booleanValue());
                        break;
                }
                return unit;
            }
        }));
        ViewDataBinding viewDataBinding26 = this.l0;
        viewDataBinding26.getClass();
        View view = ((FragmentSoundBinding) viewDataBinding26).j;
        view.getClass();
        return view;
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseFragment, com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void N() {
        AdaptiveAlertDialog adaptiveAlertDialog;
        z0().n1.j(this.x0);
        AdaptiveAlertDialog adaptiveAlertDialog2 = this.k0;
        if (adaptiveAlertDialog2 != null) {
            adaptiveAlertDialog2.a();
        }
        FragmentActivity fragmentActivityE = e();
        if (fragmentActivityE != null && !fragmentActivityE.isChangingConfigurations() && (adaptiveAlertDialog = this.k0) != null) {
            adaptiveAlertDialog.b();
        }
        this.k0 = null;
        super.N();
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0158  */
    /* JADX WARN: Code duplicated, block: B:51:0x0180  */
    /* JADX WARN: Code duplicated, block: B:53:0x0185  */
    /* JADX WARN: Code duplicated, block: B:66:0x0206 A[Catch: all -> 0x0215, TRY_LEAVE, TryCatch #0 {all -> 0x0215, blocks: (B:55:0x0199, B:57:0x01a7, B:59:0x01b1, B:61:0x01be, B:63:0x01c8, B:64:0x01ef, B:65:0x01fe, B:66:0x0206), top: B:78:0x0199 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0229  */
    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void T() {
        CustomPreference customPreference;
        LinearLayoutCompat linearLayoutCompat;
        String strX;
        String strX2;
        super.T();
        String address = z0().B().getAddress();
        MetricsManager metricsManagerA = BudsCore.Companion.a().a();
        address.getClass();
        metricsManagerA.m(address, Attributes.T0, "Sounds");
        DeviceClientImpl deviceClientImpl = y0().a;
        if (deviceClientImpl == null) {
            Intrinsics.f("mTwsBudsManager");
            throw null;
        }
        SpatialAudioConfig spatialAudioConfigZ = deviceClientImpl.z(address);
        if (spatialAudioConfigZ != null) {
            Log.d(DolbyUtil.b, "getBudsConfig: SpatialAudio " + spatialAudioConfigZ.c + " ");
        }
        DeviceClientImpl deviceClientImpl2 = this.t0;
        if (deviceClientImpl2 == null) {
            Intrinsics.f("mTwsBudsManager");
            throw null;
        }
        EqualiserConfig equaliserConfigQ = deviceClientImpl2.q(address);
        if (equaliserConfigQ != null) {
            int i = equaliserConfigQ.e;
            if (i == 1) {
                strX2 = x(R.string.brilliant_treble);
            } else if (i == 2) {
                strX2 = x(R.string.bass_boost);
            } else if (i == 3) {
                strX2 = x(R.string.vocal_boost);
            } else if (i != 4) {
                strX2 = i != 63 ? x(R.string.equalizer_content) : x(R.string.manual);
            } else {
                strX2 = x(R.string.flat);
            }
            strX2.getClass();
            ViewDataBinding viewDataBinding = this.l0;
            viewDataBinding.getClass();
            ((FragmentSoundBinding) viewDataBinding).A.setSummary(strX2);
        }
        y0();
        if (DolbyUtil.a(d0()) != null) {
            y0();
            Context contextD0 = d0();
            y0();
            if (DolbyUtil.c(contextD0, DolbyUtil.b(d0()))) {
                y0();
                if (!Intrinsics.a(DolbyUtil.a(d0()), "com.motorola.dolby.dolbyui") || new PermissionUtils(d0()).a(PermissionUtils.d) || new PermissionUtils(d0()).a(PermissionUtils.e)) {
                    State.f(d0());
                    Context contextD1 = d0();
                    HashMap map = State.c;
                    if (map == null || map.size() == 0) {
                        State.f(contextD1);
                    }
                    if (State.m(State.d)) {
                        ViewDataBinding viewDataBinding2 = this.l0;
                        viewDataBinding2.getClass();
                        CustomPreference customPreference2 = ((FragmentSoundBinding) viewDataBinding2).I;
                        customPreference2.getClass();
                        CustomPreference.b(customPreference2, true, 1.0f);
                        customPreference2.setBackground(null);
                        ViewDataBinding viewDataBinding3 = this.l0;
                        viewDataBinding3.getClass();
                        customPreference = ((FragmentSoundBinding) viewDataBinding3).I;
                        customPreference.getClass();
                        ViewParent parent = customPreference.getParent();
                        if (parent instanceof LinearLayoutCompat) {
                        }
                        if (linearLayoutCompat != null) {
                            linearLayoutCompat.removeView(customPreference);
                            linearLayoutCompat.addView(customPreference, 0);
                        }
                        boolean z = Logger.a;
                        Log.i(Logger.Companion.a(), "Dolby support exist, use TWS EQ");
                        if (State.m(State.a(d0()))) {
                            y0().d(address, false, false);
                            strX = x(R.string.spatial_audio_content);
                            strX.getClass();
                        } else {
                            y0().d(address, false, false);
                            strX = x(R.string.spatial_audio_content);
                            strX.getClass();
                        }
                        ViewDataBinding viewDataBinding4 = this.l0;
                        viewDataBinding4.getClass();
                        ((FragmentSoundBinding) viewDataBinding4).I.setSummary(strX);
                    } else {
                        y0();
                        if (Intrinsics.a(DolbyUtil.a(d0()), "com.motorola.dolby.dolbyui")) {
                            ViewDataBinding viewDataBinding5 = this.l0;
                            viewDataBinding5.getClass();
                            CustomPreference customPreference3 = ((FragmentSoundBinding) viewDataBinding5).I;
                            customPreference3.getClass();
                            CustomPreference.b(customPreference3, false, 0.5f);
                            customPreference3.setBackground(null);
                            ViewDataBinding viewDataBinding6 = this.l0;
                            viewDataBinding6.getClass();
                            CustomPreference customPreference4 = ((FragmentSoundBinding) viewDataBinding6).I;
                            customPreference4.getClass();
                            B0(customPreference4);
                        } else {
                            ViewDataBinding viewDataBinding7 = this.l0;
                            viewDataBinding7.getClass();
                            CustomPreference customPreference5 = ((FragmentSoundBinding) viewDataBinding7).I;
                            customPreference5.getClass();
                            CustomPreference.b(customPreference5, true, 1.0f);
                            customPreference5.setBackground(null);
                            ViewDataBinding viewDataBinding8 = this.l0;
                            viewDataBinding8.getClass();
                            customPreference = ((FragmentSoundBinding) viewDataBinding8).I;
                            customPreference.getClass();
                            ViewParent parent2 = customPreference.getParent();
                            linearLayoutCompat = parent2 instanceof LinearLayoutCompat ? (LinearLayoutCompat) parent2 : null;
                            if (linearLayoutCompat != null) {
                                linearLayoutCompat.removeView(customPreference);
                                linearLayoutCompat.addView(customPreference, 0);
                            }
                            boolean z2 = Logger.a;
                            Log.i(Logger.Companion.a(), "Dolby support exist, use TWS EQ");
                            try {
                                if (State.m(State.a(d0())) || !State.h(d0())) {
                                    y0().d(address, false, false);
                                    strX = x(R.string.spatial_audio_content);
                                    strX.getClass();
                                } else if (!State.e(d0())) {
                                    strX = x(R.string.on_title);
                                    strX.getClass();
                                } else if (State.d(d0())) {
                                    y0().d(address, true, true);
                                    strX = x(R.string.on_title) + " | " + x(R.string.headtracking);
                                } else {
                                    y0().d(address, true, false);
                                    strX = x(R.string.on_title);
                                    strX.getClass();
                                }
                            } catch (Throwable unused) {
                                strX = x(R.string.spatial_audio_content);
                                strX.getClass();
                            }
                            ViewDataBinding viewDataBinding9 = this.l0;
                            viewDataBinding9.getClass();
                            ((FragmentSoundBinding) viewDataBinding9).I.setSummary(strX);
                        }
                    }
                } else {
                    ViewDataBinding viewDataBinding10 = this.l0;
                    viewDataBinding10.getClass();
                    CustomPreference customPreference6 = ((FragmentSoundBinding) viewDataBinding10).I;
                    customPreference6.getClass();
                    CustomPreference.b(customPreference6, false, 0.5f);
                    customPreference6.setBackground(null);
                    ViewDataBinding viewDataBinding11 = this.l0;
                    viewDataBinding11.getClass();
                    CustomPreference customPreference7 = ((FragmentSoundBinding) viewDataBinding11).I;
                    customPreference7.getClass();
                    B0(customPreference7);
                }
            } else {
                ViewDataBinding viewDataBinding12 = this.l0;
                viewDataBinding12.getClass();
                CustomPreference customPreference8 = ((FragmentSoundBinding) viewDataBinding12).I;
                customPreference8.getClass();
                CustomPreference.b(customPreference8, false, 0.5f);
                customPreference8.setBackground(null);
                ViewDataBinding viewDataBinding13 = this.l0;
                viewDataBinding13.getClass();
                CustomPreference customPreference9 = ((FragmentSoundBinding) viewDataBinding13).I;
                customPreference9.getClass();
                B0(customPreference9);
            }
        } else {
            ViewDataBinding viewDataBinding14 = this.l0;
            viewDataBinding14.getClass();
            CustomPreference customPreference10 = ((FragmentSoundBinding) viewDataBinding14).I;
            customPreference10.getClass();
            CustomPreference.b(customPreference10, false, 0.5f);
            customPreference10.setBackground(null);
            ViewDataBinding viewDataBinding15 = this.l0;
            viewDataBinding15.getClass();
            CustomPreference customPreference11 = ((FragmentSoundBinding) viewDataBinding15).I;
            customPreference11.getClass();
            B0(customPreference11);
        }
        u0();
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        view.getClass();
        super.X(view, bundle);
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        String strX = x(R.string.sound_master);
        strX.getClass();
        budsActivityViewModelO0.j.i(strX);
        BudsActivityViewModel budsActivityViewModelO1 = o0();
        Resources resourcesW = w();
        FragmentActivity fragmentActivityE = e();
        budsActivityViewModelO1.p(resourcesW.getColor(R.color.dynamic_surface, fragmentActivityE != null ? fragmentActivityE.getTheme() : null));
        o0().t(false);
    }

    public final void u0() {
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        LinearLayoutCompat linearLayoutCompat = ((FragmentSoundBinding) viewDataBinding).B;
        linearLayoutCompat.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int childCount = linearLayoutCompat.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = linearLayoutCompat.getChildAt(i);
            if ((childAt instanceof CustomPreference) || (childAt instanceof CustomSwitchPreference)) {
                if (((LinearLayout) childAt).getVisibility() == 0) {
                    arrayList.add(childAt);
                }
            } else if (childAt.getId() == R.id.equalizer_layoutDivider || childAt.getId() == R.id.slAutoVolumeDivider || childAt.getId() == R.id.slHiResDivider || childAt.getId() == R.id.slLowLatencyDivider || childAt.getId() == R.id.slVolumeBoostDivider || childAt.getId() == R.id.slBassEnhancementDivider || childAt.getId() == R.id.slLeakageCompensationDivider) {
                arrayList2.add(childAt);
                childAt.setVisibility(8);
            }
        }
        int size = arrayList.size() - 1;
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 < arrayList2.size()) {
                Object obj = arrayList2.get(i2);
                obj.getClass();
                View view = (View) obj;
                view.setVisibility(0);
                Object obj2 = arrayList.get(i2);
                obj2.getClass();
                int iIndexOfChild = linearLayoutCompat.indexOfChild((View) obj2) + 1;
                if (linearLayoutCompat.indexOfChild(view) != iIndexOfChild) {
                    linearLayoutCompat.removeView(view);
                    linearLayoutCompat.addView(view, iIndexOfChild);
                }
            }
        }
    }

    public final void v0() {
        String str = (String) z0().n1.g;
        if (str != null) {
            boolean z = (w().getConfiguration().uiMode & 48) == 32;
            ConcurrentHashMap concurrentHashMap = BudsAccentColorManager.a;
            int iA = BudsAccentColorManager.a(str, (String) z0().p1.g, z);
            ViewDataBinding viewDataBinding = this.l0;
            viewDataBinding.getClass();
            ((FragmentSoundBinding) viewDataBinding).D.setSwitchTint(iA);
            ViewDataBinding viewDataBinding2 = this.l0;
            viewDataBinding2.getClass();
            ((FragmentSoundBinding) viewDataBinding2).F.setSwitchTint(iA);
            ViewDataBinding viewDataBinding3 = this.l0;
            viewDataBinding3.getClass();
            ((FragmentSoundBinding) viewDataBinding3).H.setSwitchTint(iA);
            ViewDataBinding viewDataBinding4 = this.l0;
            viewDataBinding4.getClass();
            ((FragmentSoundBinding) viewDataBinding4).J.setSwitchTint(iA);
            ViewDataBinding viewDataBinding5 = this.l0;
            viewDataBinding5.getClass();
            ((FragmentSoundBinding) viewDataBinding5).E.setSwitchTint(iA);
            ViewDataBinding viewDataBinding6 = this.l0;
            viewDataBinding6.getClass();
            ((FragmentSoundBinding) viewDataBinding6).G.setSwitchTint(iA);
        }
    }

    public final void w0(boolean z, boolean z2, boolean z3) {
        z0().Z0 = z;
        z0().a1 = z2;
        z0().b1 = z3;
        if (!z2) {
            z0().X0 = true;
        }
        if (z0().N(z2) == 0) {
            z0().Y0 = true;
        }
    }

    public final BudsFeatureManager x0() {
        BudsFeatureManager budsFeatureManager = this.w0;
        if (budsFeatureManager != null) {
            return budsFeatureManager;
        }
        Intrinsics.f("budsFeatureManager");
        throw null;
    }

    public final DolbyUtil y0() {
        DolbyUtil dolbyUtil = this.v0;
        if (dolbyUtil != null) {
            return dolbyUtil;
        }
        Intrinsics.f("mDolbyUtil");
        throw null;
    }

    public final BudsDetailedInfoViewModel z0() {
        return (BudsDetailedInfoViewModel) this.r0.getValue();
    }
}
