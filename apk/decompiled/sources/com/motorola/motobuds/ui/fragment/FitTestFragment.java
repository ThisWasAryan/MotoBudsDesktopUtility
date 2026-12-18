package com.motorola.motobuds.ui.fragment;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.android.material.button.MaterialButton;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.metrics.Attributes;
import com.motorola.buds.core.metrics.MetricsManager;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.BudsAccentColorManager;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.databinding.FragmentFitTestBinding;
import com.motorola.motobuds.ui.dialog.AdaptiveAlertDialog;
import com.motorola.motobuds.ui.fragment.FitTestFragment;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import dagger.hilt.android.AndroidEntryPoint;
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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/FitTestFragment;", "Lcom/motorola/motobuds/ui/fragment/BaseFragment;", "Lcom/motorola/motobuds/databinding/FragmentFitTestBinding;", "<init>", "()V", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class FitTestFragment extends Hilt_FitTestFragment<FragmentFitTestBinding> {
    public final ViewModelLazy r0 = new ViewModelLazy(Reflection.a(BudsDetailedInfoViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.FitTestFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.FitTestFragment$special$$inlined$activityViewModels$default$3
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.FitTestFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().j();
        }
    });

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        final int i = 0;
        ViewDataBinding viewDataBindingB = DataBindingUtil.b(layoutInflater, R.layout.fragment_fit_test, viewGroup, false, null);
        this.l0 = viewDataBindingB;
        viewDataBindingB.getClass();
        ((FragmentFitTestBinding) viewDataBindingB).z(u0());
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentFitTestBinding) viewDataBinding).w(A());
        u0().q0.e(A(), new FitTestFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: p6
            public final /* synthetic */ FitTestFragment g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i2 = i;
                Unit unit = Unit.a;
                FitTestFragment fitTestFragment = this.g;
                switch (i2) {
                    case 0:
                        Integer num = (Integer) obj;
                        int iA = BudsAccentColorManager.a((String) fitTestFragment.u0().n1.g, (String) fitTestFragment.u0().p1.g, (fitTestFragment.w().getConfiguration().uiMode & 48) == 32);
                        if (num != null && num.intValue() == 2) {
                            ViewDataBinding viewDataBinding2 = fitTestFragment.l0;
                            viewDataBinding2.getClass();
                            ((FragmentFitTestBinding) viewDataBinding2).C.setColorFilter(iA);
                        } else if (num == null || num.intValue() != 3) {
                            ViewDataBinding viewDataBinding3 = fitTestFragment.l0;
                            viewDataBinding3.getClass();
                            ((FragmentFitTestBinding) viewDataBinding3).C.clearColorFilter();
                        } else {
                            ViewDataBinding viewDataBinding4 = fitTestFragment.l0;
                            viewDataBinding4.getClass();
                            ((FragmentFitTestBinding) viewDataBinding4).C.setColorFilter(-7829368);
                        }
                        break;
                    case 1:
                        Integer num2 = (Integer) obj;
                        int iA2 = BudsAccentColorManager.a((String) fitTestFragment.u0().n1.g, (String) fitTestFragment.u0().p1.g, (fitTestFragment.w().getConfiguration().uiMode & 48) == 32);
                        if (num2 != null && num2.intValue() == 2) {
                            ViewDataBinding viewDataBinding5 = fitTestFragment.l0;
                            viewDataBinding5.getClass();
                            ((FragmentFitTestBinding) viewDataBinding5).E.setColorFilter(iA2);
                        } else if (num2 == null || num2.intValue() != 3) {
                            ViewDataBinding viewDataBinding6 = fitTestFragment.l0;
                            viewDataBinding6.getClass();
                            ((FragmentFitTestBinding) viewDataBinding6).E.clearColorFilter();
                        } else {
                            ViewDataBinding viewDataBinding7 = fitTestFragment.l0;
                            viewDataBinding7.getClass();
                            ((FragmentFitTestBinding) viewDataBinding7).E.setColorFilter(-7829368);
                        }
                        break;
                    case 2:
                        if (!((Boolean) obj).booleanValue() && Intrinsics.a(fitTestFragment.u0().J.d(), Boolean.TRUE)) {
                            fitTestFragment.s0(BudsActivityViewModel.DialogType.s);
                        }
                        break;
                    default:
                        if (!((Boolean) obj).booleanValue()) {
                            boolean z = fitTestFragment.u0().O0;
                            ViewDataBinding viewDataBinding8 = fitTestFragment.l0;
                            if (z) {
                                viewDataBinding8.getClass();
                                ((FragmentFitTestBinding) viewDataBinding8).F.setVisibility(8);
                                ViewDataBinding viewDataBinding9 = fitTestFragment.l0;
                                viewDataBinding9.getClass();
                                ((FragmentFitTestBinding) viewDataBinding9).G.setVisibility(0);
                                ViewDataBinding viewDataBinding10 = fitTestFragment.l0;
                                viewDataBinding10.getClass();
                                ((FragmentFitTestBinding) viewDataBinding10).z.setVisibility(0);
                                ViewDataBinding viewDataBinding11 = fitTestFragment.l0;
                                viewDataBinding11.getClass();
                                ((FragmentFitTestBinding) viewDataBinding11).F.setEnabled(true);
                                if (fitTestFragment.u0().N0) {
                                    boolean z2 = Logger.a;
                                    Log.d(Logger.Companion.a(), "fit test passed");
                                    ViewDataBinding viewDataBinding12 = fitTestFragment.l0;
                                    viewDataBinding12.getClass();
                                    ((FragmentFitTestBinding) viewDataBinding12).A.setText(fitTestFragment.x(R.string.fit_test_pass_text));
                                } else {
                                    boolean z3 = Logger.a;
                                    Log.d(Logger.Companion.a(), "fit test failed for ear : " + fitTestFragment.u0().P0);
                                    int i3 = fitTestFragment.u0().P0;
                                    if (i3 == 1) {
                                        ViewDataBinding viewDataBinding13 = fitTestFragment.l0;
                                        viewDataBinding13.getClass();
                                        ((FragmentFitTestBinding) viewDataBinding13).A.setText(fitTestFragment.x(R.string.fit_test_failure_left_text));
                                    } else if (i3 == 2) {
                                        ViewDataBinding viewDataBinding14 = fitTestFragment.l0;
                                        viewDataBinding14.getClass();
                                        ((FragmentFitTestBinding) viewDataBinding14).A.setText(fitTestFragment.x(R.string.fit_test_failure_right_text));
                                    } else if (i3 != 3) {
                                        Log.d(Logger.Companion.a(), "fit test failed for ear");
                                    } else {
                                        ViewDataBinding viewDataBinding15 = fitTestFragment.l0;
                                        viewDataBinding15.getClass();
                                        ((FragmentFitTestBinding) viewDataBinding15).A.setText(fitTestFragment.x(R.string.fit_test_failure_both_text));
                                    }
                                }
                            } else {
                                viewDataBinding8.getClass();
                                ((FragmentFitTestBinding) viewDataBinding8).F.setEnabled(true);
                                ViewDataBinding viewDataBinding16 = fitTestFragment.l0;
                                viewDataBinding16.getClass();
                                ((FragmentFitTestBinding) viewDataBinding16).G.setVisibility(8);
                                ViewDataBinding viewDataBinding17 = fitTestFragment.l0;
                                viewDataBinding17.getClass();
                                ((FragmentFitTestBinding) viewDataBinding17).z.setVisibility(8);
                                ViewDataBinding viewDataBinding18 = fitTestFragment.l0;
                                viewDataBinding18.getClass();
                                ((FragmentFitTestBinding) viewDataBinding18).A.setText(fitTestFragment.x(R.string.fit_test_insert_buds));
                            }
                            fitTestFragment.u0().O0 = false;
                        } else {
                            ViewDataBinding viewDataBinding19 = fitTestFragment.l0;
                            viewDataBinding19.getClass();
                            ((FragmentFitTestBinding) viewDataBinding19).F.setEnabled(false);
                            ViewDataBinding viewDataBinding20 = fitTestFragment.l0;
                            viewDataBinding20.getClass();
                            MaterialButton materialButton = ((FragmentFitTestBinding) viewDataBinding20).F;
                            Context contextS = fitTestFragment.s();
                            materialButton.setText(contextS != null ? contextS.getString(R.string.fit_test_running) : null);
                            ViewDataBinding viewDataBinding21 = fitTestFragment.l0;
                            viewDataBinding21.getClass();
                            ((FragmentFitTestBinding) viewDataBinding21).A.setText(fitTestFragment.x(R.string.fit_test_insert_buds));
                            ViewDataBinding viewDataBinding22 = fitTestFragment.l0;
                            viewDataBinding22.getClass();
                            ((FragmentFitTestBinding) viewDataBinding22).F.setVisibility(0);
                            ViewDataBinding viewDataBinding23 = fitTestFragment.l0;
                            viewDataBinding23.getClass();
                            ((FragmentFitTestBinding) viewDataBinding23).G.setVisibility(8);
                            ViewDataBinding viewDataBinding24 = fitTestFragment.l0;
                            viewDataBinding24.getClass();
                            ((FragmentFitTestBinding) viewDataBinding24).z.setVisibility(8);
                        }
                        break;
                }
                return unit;
            }
        }));
        final int i2 = 1;
        u0().p0.e(A(), new FitTestFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: p6
            public final /* synthetic */ FitTestFragment g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i3 = i2;
                Unit unit = Unit.a;
                FitTestFragment fitTestFragment = this.g;
                switch (i3) {
                    case 0:
                        Integer num = (Integer) obj;
                        int iA = BudsAccentColorManager.a((String) fitTestFragment.u0().n1.g, (String) fitTestFragment.u0().p1.g, (fitTestFragment.w().getConfiguration().uiMode & 48) == 32);
                        if (num != null && num.intValue() == 2) {
                            ViewDataBinding viewDataBinding2 = fitTestFragment.l0;
                            viewDataBinding2.getClass();
                            ((FragmentFitTestBinding) viewDataBinding2).C.setColorFilter(iA);
                        } else if (num == null || num.intValue() != 3) {
                            ViewDataBinding viewDataBinding3 = fitTestFragment.l0;
                            viewDataBinding3.getClass();
                            ((FragmentFitTestBinding) viewDataBinding3).C.clearColorFilter();
                        } else {
                            ViewDataBinding viewDataBinding4 = fitTestFragment.l0;
                            viewDataBinding4.getClass();
                            ((FragmentFitTestBinding) viewDataBinding4).C.setColorFilter(-7829368);
                        }
                        break;
                    case 1:
                        Integer num2 = (Integer) obj;
                        int iA2 = BudsAccentColorManager.a((String) fitTestFragment.u0().n1.g, (String) fitTestFragment.u0().p1.g, (fitTestFragment.w().getConfiguration().uiMode & 48) == 32);
                        if (num2 != null && num2.intValue() == 2) {
                            ViewDataBinding viewDataBinding5 = fitTestFragment.l0;
                            viewDataBinding5.getClass();
                            ((FragmentFitTestBinding) viewDataBinding5).E.setColorFilter(iA2);
                        } else if (num2 == null || num2.intValue() != 3) {
                            ViewDataBinding viewDataBinding6 = fitTestFragment.l0;
                            viewDataBinding6.getClass();
                            ((FragmentFitTestBinding) viewDataBinding6).E.clearColorFilter();
                        } else {
                            ViewDataBinding viewDataBinding7 = fitTestFragment.l0;
                            viewDataBinding7.getClass();
                            ((FragmentFitTestBinding) viewDataBinding7).E.setColorFilter(-7829368);
                        }
                        break;
                    case 2:
                        if (!((Boolean) obj).booleanValue() && Intrinsics.a(fitTestFragment.u0().J.d(), Boolean.TRUE)) {
                            fitTestFragment.s0(BudsActivityViewModel.DialogType.s);
                        }
                        break;
                    default:
                        if (!((Boolean) obj).booleanValue()) {
                            boolean z = fitTestFragment.u0().O0;
                            ViewDataBinding viewDataBinding8 = fitTestFragment.l0;
                            if (z) {
                                viewDataBinding8.getClass();
                                ((FragmentFitTestBinding) viewDataBinding8).F.setVisibility(8);
                                ViewDataBinding viewDataBinding9 = fitTestFragment.l0;
                                viewDataBinding9.getClass();
                                ((FragmentFitTestBinding) viewDataBinding9).G.setVisibility(0);
                                ViewDataBinding viewDataBinding10 = fitTestFragment.l0;
                                viewDataBinding10.getClass();
                                ((FragmentFitTestBinding) viewDataBinding10).z.setVisibility(0);
                                ViewDataBinding viewDataBinding11 = fitTestFragment.l0;
                                viewDataBinding11.getClass();
                                ((FragmentFitTestBinding) viewDataBinding11).F.setEnabled(true);
                                if (fitTestFragment.u0().N0) {
                                    boolean z2 = Logger.a;
                                    Log.d(Logger.Companion.a(), "fit test passed");
                                    ViewDataBinding viewDataBinding12 = fitTestFragment.l0;
                                    viewDataBinding12.getClass();
                                    ((FragmentFitTestBinding) viewDataBinding12).A.setText(fitTestFragment.x(R.string.fit_test_pass_text));
                                } else {
                                    boolean z3 = Logger.a;
                                    Log.d(Logger.Companion.a(), "fit test failed for ear : " + fitTestFragment.u0().P0);
                                    int i4 = fitTestFragment.u0().P0;
                                    if (i4 == 1) {
                                        ViewDataBinding viewDataBinding13 = fitTestFragment.l0;
                                        viewDataBinding13.getClass();
                                        ((FragmentFitTestBinding) viewDataBinding13).A.setText(fitTestFragment.x(R.string.fit_test_failure_left_text));
                                    } else if (i4 == 2) {
                                        ViewDataBinding viewDataBinding14 = fitTestFragment.l0;
                                        viewDataBinding14.getClass();
                                        ((FragmentFitTestBinding) viewDataBinding14).A.setText(fitTestFragment.x(R.string.fit_test_failure_right_text));
                                    } else if (i4 != 3) {
                                        Log.d(Logger.Companion.a(), "fit test failed for ear");
                                    } else {
                                        ViewDataBinding viewDataBinding15 = fitTestFragment.l0;
                                        viewDataBinding15.getClass();
                                        ((FragmentFitTestBinding) viewDataBinding15).A.setText(fitTestFragment.x(R.string.fit_test_failure_both_text));
                                    }
                                }
                            } else {
                                viewDataBinding8.getClass();
                                ((FragmentFitTestBinding) viewDataBinding8).F.setEnabled(true);
                                ViewDataBinding viewDataBinding16 = fitTestFragment.l0;
                                viewDataBinding16.getClass();
                                ((FragmentFitTestBinding) viewDataBinding16).G.setVisibility(8);
                                ViewDataBinding viewDataBinding17 = fitTestFragment.l0;
                                viewDataBinding17.getClass();
                                ((FragmentFitTestBinding) viewDataBinding17).z.setVisibility(8);
                                ViewDataBinding viewDataBinding18 = fitTestFragment.l0;
                                viewDataBinding18.getClass();
                                ((FragmentFitTestBinding) viewDataBinding18).A.setText(fitTestFragment.x(R.string.fit_test_insert_buds));
                            }
                            fitTestFragment.u0().O0 = false;
                        } else {
                            ViewDataBinding viewDataBinding19 = fitTestFragment.l0;
                            viewDataBinding19.getClass();
                            ((FragmentFitTestBinding) viewDataBinding19).F.setEnabled(false);
                            ViewDataBinding viewDataBinding20 = fitTestFragment.l0;
                            viewDataBinding20.getClass();
                            MaterialButton materialButton = ((FragmentFitTestBinding) viewDataBinding20).F;
                            Context contextS = fitTestFragment.s();
                            materialButton.setText(contextS != null ? contextS.getString(R.string.fit_test_running) : null);
                            ViewDataBinding viewDataBinding21 = fitTestFragment.l0;
                            viewDataBinding21.getClass();
                            ((FragmentFitTestBinding) viewDataBinding21).A.setText(fitTestFragment.x(R.string.fit_test_insert_buds));
                            ViewDataBinding viewDataBinding22 = fitTestFragment.l0;
                            viewDataBinding22.getClass();
                            ((FragmentFitTestBinding) viewDataBinding22).F.setVisibility(0);
                            ViewDataBinding viewDataBinding23 = fitTestFragment.l0;
                            viewDataBinding23.getClass();
                            ((FragmentFitTestBinding) viewDataBinding23).G.setVisibility(8);
                            ViewDataBinding viewDataBinding24 = fitTestFragment.l0;
                            viewDataBinding24.getClass();
                            ((FragmentFitTestBinding) viewDataBinding24).z.setVisibility(8);
                        }
                        break;
                }
                return unit;
            }
        }));
        final int i3 = 2;
        u0().h0.e(A(), new FitTestFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: p6
            public final /* synthetic */ FitTestFragment g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i4 = i3;
                Unit unit = Unit.a;
                FitTestFragment fitTestFragment = this.g;
                switch (i4) {
                    case 0:
                        Integer num = (Integer) obj;
                        int iA = BudsAccentColorManager.a((String) fitTestFragment.u0().n1.g, (String) fitTestFragment.u0().p1.g, (fitTestFragment.w().getConfiguration().uiMode & 48) == 32);
                        if (num != null && num.intValue() == 2) {
                            ViewDataBinding viewDataBinding2 = fitTestFragment.l0;
                            viewDataBinding2.getClass();
                            ((FragmentFitTestBinding) viewDataBinding2).C.setColorFilter(iA);
                        } else if (num == null || num.intValue() != 3) {
                            ViewDataBinding viewDataBinding3 = fitTestFragment.l0;
                            viewDataBinding3.getClass();
                            ((FragmentFitTestBinding) viewDataBinding3).C.clearColorFilter();
                        } else {
                            ViewDataBinding viewDataBinding4 = fitTestFragment.l0;
                            viewDataBinding4.getClass();
                            ((FragmentFitTestBinding) viewDataBinding4).C.setColorFilter(-7829368);
                        }
                        break;
                    case 1:
                        Integer num2 = (Integer) obj;
                        int iA2 = BudsAccentColorManager.a((String) fitTestFragment.u0().n1.g, (String) fitTestFragment.u0().p1.g, (fitTestFragment.w().getConfiguration().uiMode & 48) == 32);
                        if (num2 != null && num2.intValue() == 2) {
                            ViewDataBinding viewDataBinding5 = fitTestFragment.l0;
                            viewDataBinding5.getClass();
                            ((FragmentFitTestBinding) viewDataBinding5).E.setColorFilter(iA2);
                        } else if (num2 == null || num2.intValue() != 3) {
                            ViewDataBinding viewDataBinding6 = fitTestFragment.l0;
                            viewDataBinding6.getClass();
                            ((FragmentFitTestBinding) viewDataBinding6).E.clearColorFilter();
                        } else {
                            ViewDataBinding viewDataBinding7 = fitTestFragment.l0;
                            viewDataBinding7.getClass();
                            ((FragmentFitTestBinding) viewDataBinding7).E.setColorFilter(-7829368);
                        }
                        break;
                    case 2:
                        if (!((Boolean) obj).booleanValue() && Intrinsics.a(fitTestFragment.u0().J.d(), Boolean.TRUE)) {
                            fitTestFragment.s0(BudsActivityViewModel.DialogType.s);
                        }
                        break;
                    default:
                        if (!((Boolean) obj).booleanValue()) {
                            boolean z = fitTestFragment.u0().O0;
                            ViewDataBinding viewDataBinding8 = fitTestFragment.l0;
                            if (z) {
                                viewDataBinding8.getClass();
                                ((FragmentFitTestBinding) viewDataBinding8).F.setVisibility(8);
                                ViewDataBinding viewDataBinding9 = fitTestFragment.l0;
                                viewDataBinding9.getClass();
                                ((FragmentFitTestBinding) viewDataBinding9).G.setVisibility(0);
                                ViewDataBinding viewDataBinding10 = fitTestFragment.l0;
                                viewDataBinding10.getClass();
                                ((FragmentFitTestBinding) viewDataBinding10).z.setVisibility(0);
                                ViewDataBinding viewDataBinding11 = fitTestFragment.l0;
                                viewDataBinding11.getClass();
                                ((FragmentFitTestBinding) viewDataBinding11).F.setEnabled(true);
                                if (fitTestFragment.u0().N0) {
                                    boolean z2 = Logger.a;
                                    Log.d(Logger.Companion.a(), "fit test passed");
                                    ViewDataBinding viewDataBinding12 = fitTestFragment.l0;
                                    viewDataBinding12.getClass();
                                    ((FragmentFitTestBinding) viewDataBinding12).A.setText(fitTestFragment.x(R.string.fit_test_pass_text));
                                } else {
                                    boolean z3 = Logger.a;
                                    Log.d(Logger.Companion.a(), "fit test failed for ear : " + fitTestFragment.u0().P0);
                                    int i5 = fitTestFragment.u0().P0;
                                    if (i5 == 1) {
                                        ViewDataBinding viewDataBinding13 = fitTestFragment.l0;
                                        viewDataBinding13.getClass();
                                        ((FragmentFitTestBinding) viewDataBinding13).A.setText(fitTestFragment.x(R.string.fit_test_failure_left_text));
                                    } else if (i5 == 2) {
                                        ViewDataBinding viewDataBinding14 = fitTestFragment.l0;
                                        viewDataBinding14.getClass();
                                        ((FragmentFitTestBinding) viewDataBinding14).A.setText(fitTestFragment.x(R.string.fit_test_failure_right_text));
                                    } else if (i5 != 3) {
                                        Log.d(Logger.Companion.a(), "fit test failed for ear");
                                    } else {
                                        ViewDataBinding viewDataBinding15 = fitTestFragment.l0;
                                        viewDataBinding15.getClass();
                                        ((FragmentFitTestBinding) viewDataBinding15).A.setText(fitTestFragment.x(R.string.fit_test_failure_both_text));
                                    }
                                }
                            } else {
                                viewDataBinding8.getClass();
                                ((FragmentFitTestBinding) viewDataBinding8).F.setEnabled(true);
                                ViewDataBinding viewDataBinding16 = fitTestFragment.l0;
                                viewDataBinding16.getClass();
                                ((FragmentFitTestBinding) viewDataBinding16).G.setVisibility(8);
                                ViewDataBinding viewDataBinding17 = fitTestFragment.l0;
                                viewDataBinding17.getClass();
                                ((FragmentFitTestBinding) viewDataBinding17).z.setVisibility(8);
                                ViewDataBinding viewDataBinding18 = fitTestFragment.l0;
                                viewDataBinding18.getClass();
                                ((FragmentFitTestBinding) viewDataBinding18).A.setText(fitTestFragment.x(R.string.fit_test_insert_buds));
                            }
                            fitTestFragment.u0().O0 = false;
                        } else {
                            ViewDataBinding viewDataBinding19 = fitTestFragment.l0;
                            viewDataBinding19.getClass();
                            ((FragmentFitTestBinding) viewDataBinding19).F.setEnabled(false);
                            ViewDataBinding viewDataBinding20 = fitTestFragment.l0;
                            viewDataBinding20.getClass();
                            MaterialButton materialButton = ((FragmentFitTestBinding) viewDataBinding20).F;
                            Context contextS = fitTestFragment.s();
                            materialButton.setText(contextS != null ? contextS.getString(R.string.fit_test_running) : null);
                            ViewDataBinding viewDataBinding21 = fitTestFragment.l0;
                            viewDataBinding21.getClass();
                            ((FragmentFitTestBinding) viewDataBinding21).A.setText(fitTestFragment.x(R.string.fit_test_insert_buds));
                            ViewDataBinding viewDataBinding22 = fitTestFragment.l0;
                            viewDataBinding22.getClass();
                            ((FragmentFitTestBinding) viewDataBinding22).F.setVisibility(0);
                            ViewDataBinding viewDataBinding23 = fitTestFragment.l0;
                            viewDataBinding23.getClass();
                            ((FragmentFitTestBinding) viewDataBinding23).G.setVisibility(8);
                            ViewDataBinding viewDataBinding24 = fitTestFragment.l0;
                            viewDataBinding24.getClass();
                            ((FragmentFitTestBinding) viewDataBinding24).z.setVisibility(8);
                        }
                        break;
                }
                return unit;
            }
        }));
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        ((FragmentFitTestBinding) viewDataBinding2).F.setOnClickListener(new View.OnClickListener(this) { // from class: q6
            public final /* synthetic */ FitTestFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i;
                FitTestFragment fitTestFragment = this.g;
                switch (i4) {
                    case 0:
                        if (!Intrinsics.a(fitTestFragment.u0().h0.d(), Boolean.TRUE)) {
                            fitTestFragment.s0(BudsActivityViewModel.DialogType.s);
                        } else {
                            fitTestFragment.u0().Y();
                        }
                        break;
                    case 1:
                        fitTestFragment.u0().M.k(Boolean.TRUE);
                        break;
                    default:
                        if (!Intrinsics.a(fitTestFragment.u0().h0.d(), Boolean.TRUE)) {
                            fitTestFragment.s0(BudsActivityViewModel.DialogType.s);
                        } else {
                            fitTestFragment.u0().Y();
                        }
                        break;
                }
            }
        });
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        ((FragmentFitTestBinding) viewDataBinding3).z.setOnClickListener(new View.OnClickListener(this) { // from class: q6
            public final /* synthetic */ FitTestFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i2;
                FitTestFragment fitTestFragment = this.g;
                switch (i4) {
                    case 0:
                        if (!Intrinsics.a(fitTestFragment.u0().h0.d(), Boolean.TRUE)) {
                            fitTestFragment.s0(BudsActivityViewModel.DialogType.s);
                        } else {
                            fitTestFragment.u0().Y();
                        }
                        break;
                    case 1:
                        fitTestFragment.u0().M.k(Boolean.TRUE);
                        break;
                    default:
                        if (!Intrinsics.a(fitTestFragment.u0().h0.d(), Boolean.TRUE)) {
                            fitTestFragment.s0(BudsActivityViewModel.DialogType.s);
                        } else {
                            fitTestFragment.u0().Y();
                        }
                        break;
                }
            }
        });
        ViewDataBinding viewDataBinding4 = this.l0;
        viewDataBinding4.getClass();
        ((FragmentFitTestBinding) viewDataBinding4).G.setOnClickListener(new View.OnClickListener(this) { // from class: q6
            public final /* synthetic */ FitTestFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i3;
                FitTestFragment fitTestFragment = this.g;
                switch (i4) {
                    case 0:
                        if (!Intrinsics.a(fitTestFragment.u0().h0.d(), Boolean.TRUE)) {
                            fitTestFragment.s0(BudsActivityViewModel.DialogType.s);
                        } else {
                            fitTestFragment.u0().Y();
                        }
                        break;
                    case 1:
                        fitTestFragment.u0().M.k(Boolean.TRUE);
                        break;
                    default:
                        if (!Intrinsics.a(fitTestFragment.u0().h0.d(), Boolean.TRUE)) {
                            fitTestFragment.s0(BudsActivityViewModel.DialogType.s);
                        } else {
                            fitTestFragment.u0().Y();
                        }
                        break;
                }
            }
        });
        final int i4 = 3;
        u0().J.e(A(), new FitTestFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: p6
            public final /* synthetic */ FitTestFragment g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i5 = i4;
                Unit unit = Unit.a;
                FitTestFragment fitTestFragment = this.g;
                switch (i5) {
                    case 0:
                        Integer num = (Integer) obj;
                        int iA = BudsAccentColorManager.a((String) fitTestFragment.u0().n1.g, (String) fitTestFragment.u0().p1.g, (fitTestFragment.w().getConfiguration().uiMode & 48) == 32);
                        if (num != null && num.intValue() == 2) {
                            ViewDataBinding viewDataBinding5 = fitTestFragment.l0;
                            viewDataBinding5.getClass();
                            ((FragmentFitTestBinding) viewDataBinding5).C.setColorFilter(iA);
                        } else if (num == null || num.intValue() != 3) {
                            ViewDataBinding viewDataBinding6 = fitTestFragment.l0;
                            viewDataBinding6.getClass();
                            ((FragmentFitTestBinding) viewDataBinding6).C.clearColorFilter();
                        } else {
                            ViewDataBinding viewDataBinding7 = fitTestFragment.l0;
                            viewDataBinding7.getClass();
                            ((FragmentFitTestBinding) viewDataBinding7).C.setColorFilter(-7829368);
                        }
                        break;
                    case 1:
                        Integer num2 = (Integer) obj;
                        int iA2 = BudsAccentColorManager.a((String) fitTestFragment.u0().n1.g, (String) fitTestFragment.u0().p1.g, (fitTestFragment.w().getConfiguration().uiMode & 48) == 32);
                        if (num2 != null && num2.intValue() == 2) {
                            ViewDataBinding viewDataBinding8 = fitTestFragment.l0;
                            viewDataBinding8.getClass();
                            ((FragmentFitTestBinding) viewDataBinding8).E.setColorFilter(iA2);
                        } else if (num2 == null || num2.intValue() != 3) {
                            ViewDataBinding viewDataBinding9 = fitTestFragment.l0;
                            viewDataBinding9.getClass();
                            ((FragmentFitTestBinding) viewDataBinding9).E.clearColorFilter();
                        } else {
                            ViewDataBinding viewDataBinding10 = fitTestFragment.l0;
                            viewDataBinding10.getClass();
                            ((FragmentFitTestBinding) viewDataBinding10).E.setColorFilter(-7829368);
                        }
                        break;
                    case 2:
                        if (!((Boolean) obj).booleanValue() && Intrinsics.a(fitTestFragment.u0().J.d(), Boolean.TRUE)) {
                            fitTestFragment.s0(BudsActivityViewModel.DialogType.s);
                        }
                        break;
                    default:
                        if (!((Boolean) obj).booleanValue()) {
                            boolean z = fitTestFragment.u0().O0;
                            ViewDataBinding viewDataBinding11 = fitTestFragment.l0;
                            if (z) {
                                viewDataBinding11.getClass();
                                ((FragmentFitTestBinding) viewDataBinding11).F.setVisibility(8);
                                ViewDataBinding viewDataBinding12 = fitTestFragment.l0;
                                viewDataBinding12.getClass();
                                ((FragmentFitTestBinding) viewDataBinding12).G.setVisibility(0);
                                ViewDataBinding viewDataBinding13 = fitTestFragment.l0;
                                viewDataBinding13.getClass();
                                ((FragmentFitTestBinding) viewDataBinding13).z.setVisibility(0);
                                ViewDataBinding viewDataBinding14 = fitTestFragment.l0;
                                viewDataBinding14.getClass();
                                ((FragmentFitTestBinding) viewDataBinding14).F.setEnabled(true);
                                if (fitTestFragment.u0().N0) {
                                    boolean z2 = Logger.a;
                                    Log.d(Logger.Companion.a(), "fit test passed");
                                    ViewDataBinding viewDataBinding15 = fitTestFragment.l0;
                                    viewDataBinding15.getClass();
                                    ((FragmentFitTestBinding) viewDataBinding15).A.setText(fitTestFragment.x(R.string.fit_test_pass_text));
                                } else {
                                    boolean z3 = Logger.a;
                                    Log.d(Logger.Companion.a(), "fit test failed for ear : " + fitTestFragment.u0().P0);
                                    int i6 = fitTestFragment.u0().P0;
                                    if (i6 == 1) {
                                        ViewDataBinding viewDataBinding16 = fitTestFragment.l0;
                                        viewDataBinding16.getClass();
                                        ((FragmentFitTestBinding) viewDataBinding16).A.setText(fitTestFragment.x(R.string.fit_test_failure_left_text));
                                    } else if (i6 == 2) {
                                        ViewDataBinding viewDataBinding17 = fitTestFragment.l0;
                                        viewDataBinding17.getClass();
                                        ((FragmentFitTestBinding) viewDataBinding17).A.setText(fitTestFragment.x(R.string.fit_test_failure_right_text));
                                    } else if (i6 != 3) {
                                        Log.d(Logger.Companion.a(), "fit test failed for ear");
                                    } else {
                                        ViewDataBinding viewDataBinding18 = fitTestFragment.l0;
                                        viewDataBinding18.getClass();
                                        ((FragmentFitTestBinding) viewDataBinding18).A.setText(fitTestFragment.x(R.string.fit_test_failure_both_text));
                                    }
                                }
                            } else {
                                viewDataBinding11.getClass();
                                ((FragmentFitTestBinding) viewDataBinding11).F.setEnabled(true);
                                ViewDataBinding viewDataBinding19 = fitTestFragment.l0;
                                viewDataBinding19.getClass();
                                ((FragmentFitTestBinding) viewDataBinding19).G.setVisibility(8);
                                ViewDataBinding viewDataBinding110 = fitTestFragment.l0;
                                viewDataBinding110.getClass();
                                ((FragmentFitTestBinding) viewDataBinding110).z.setVisibility(8);
                                ViewDataBinding viewDataBinding111 = fitTestFragment.l0;
                                viewDataBinding111.getClass();
                                ((FragmentFitTestBinding) viewDataBinding111).A.setText(fitTestFragment.x(R.string.fit_test_insert_buds));
                            }
                            fitTestFragment.u0().O0 = false;
                        } else {
                            ViewDataBinding viewDataBinding112 = fitTestFragment.l0;
                            viewDataBinding112.getClass();
                            ((FragmentFitTestBinding) viewDataBinding112).F.setEnabled(false);
                            ViewDataBinding viewDataBinding20 = fitTestFragment.l0;
                            viewDataBinding20.getClass();
                            MaterialButton materialButton = ((FragmentFitTestBinding) viewDataBinding20).F;
                            Context contextS = fitTestFragment.s();
                            materialButton.setText(contextS != null ? contextS.getString(R.string.fit_test_running) : null);
                            ViewDataBinding viewDataBinding21 = fitTestFragment.l0;
                            viewDataBinding21.getClass();
                            ((FragmentFitTestBinding) viewDataBinding21).A.setText(fitTestFragment.x(R.string.fit_test_insert_buds));
                            ViewDataBinding viewDataBinding22 = fitTestFragment.l0;
                            viewDataBinding22.getClass();
                            ((FragmentFitTestBinding) viewDataBinding22).F.setVisibility(0);
                            ViewDataBinding viewDataBinding23 = fitTestFragment.l0;
                            viewDataBinding23.getClass();
                            ((FragmentFitTestBinding) viewDataBinding23).G.setVisibility(8);
                            ViewDataBinding viewDataBinding24 = fitTestFragment.l0;
                            viewDataBinding24.getClass();
                            ((FragmentFitTestBinding) viewDataBinding24).z.setVisibility(8);
                        }
                        break;
                }
                return unit;
            }
        }));
        ViewDataBinding viewDataBinding5 = this.l0;
        viewDataBinding5.getClass();
        View view = ((FragmentFitTestBinding) viewDataBinding5).j;
        view.getClass();
        return view;
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseFragment, com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void N() {
        super.N();
        n0();
        BudsDetailedInfoViewModel budsDetailedInfoViewModelU0 = u0();
        budsDetailedInfoViewModelU0.q0.i(1);
        budsDetailedInfoViewModelU0.p0.i(1);
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        String address = u0().B().getAddress();
        MetricsManager metricsManagerA = BudsCore.Companion.a().a();
        address.getClass();
        metricsManagerA.m(address, Attributes.T0, "FitTest");
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        view.getClass();
        super.X(view, bundle);
        o0().r(false);
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        String strX = x(R.string.fit_test_title);
        strX.getClass();
        budsActivityViewModelO0.j.i(strX);
        BudsActivityViewModel budsActivityViewModelO1 = o0();
        Resources resourcesW = w();
        FragmentActivity fragmentActivityE = e();
        budsActivityViewModelO1.p(resourcesW.getColor(R.color.dynamic_surface, fragmentActivityE != null ? fragmentActivityE.getTheme() : null));
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment
    public final void r0(BudsActivityViewModel.DialogType dialogType) {
        dialogType.getClass();
        AdaptiveAlertDialog.Builder builder = new AdaptiveAlertDialog.Builder(d0());
        String strX = x(R.string.fit_test_unable_to_detect);
        strX.getClass();
        builder.b = strX;
        String strX2 = x(R.string.fit_test_insert_buds_warning);
        strX2.getClass();
        builder.c = strX2;
        String strX3 = x(R.string.try_again);
        strX3.getClass();
        final int i = 0;
        Function0 function0 = new Function0(this) { // from class: r6
            public final /* synthetic */ FitTestFragment g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = i;
                Unit unit = Unit.a;
                FitTestFragment fitTestFragment = this.g;
                switch (i2) {
                    case 0:
                        fitTestFragment.n0();
                        break;
                    default:
                        fitTestFragment.n0();
                        break;
                }
                return unit;
            }
        };
        builder.g = strX3;
        builder.k = function0;
        final int i2 = 1;
        builder.m = new Function0(this) { // from class: r6
            public final /* synthetic */ FitTestFragment g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                Unit unit = Unit.a;
                FitTestFragment fitTestFragment = this.g;
                switch (i3) {
                    case 0:
                        fitTestFragment.n0();
                        break;
                    default:
                        fitTestFragment.n0();
                        break;
                }
                return unit;
            }
        };
        builder.i = true;
        this.k0 = builder.a();
    }

    public final BudsDetailedInfoViewModel u0() {
        return (BudsDetailedInfoViewModel) this.r0.getValue();
    }
}
