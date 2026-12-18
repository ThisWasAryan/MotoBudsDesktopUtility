package com.motorola.motobuds.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScopeImpl;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.metrics.Attributes;
import com.motorola.buds.core.metrics.MetricsManager;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.databinding.FragmentCaseRecordingBinding;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import com.motorola.motobuds.ui.dialog.AdaptiveAlertDialog;
import com.motorola.motobuds.ui.fragment.CaseRecordingFragment;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.e2;
import defpackage.e3;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/CaseRecordingFragment;", "Lcom/motorola/motobuds/ui/fragment/BaseFragment;", "Lcom/motorola/motobuds/databinding/FragmentCaseRecordingBinding;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class CaseRecordingFragment extends Hilt_CaseRecordingFragment<FragmentCaseRecordingBinding> {
    public static final String s0;
    public final ViewModelLazy r0 = new ViewModelLazy(Reflection.a(BudsDetailedInfoViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.CaseRecordingFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.CaseRecordingFragment$special$$inlined$activityViewModels$default$3
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.CaseRecordingFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().j();
        }
    });

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/CaseRecordingFragment$Companion;", "", "", "TAG", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BudsActivityViewModel.DialogType.values().length];
            try {
                BudsActivityViewModel.DialogType dialogType = BudsActivityViewModel.DialogType.f;
                iArr[6] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    static {
        boolean z = Logger.a;
        s0 = Logger.Companion.a();
    }

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        ViewDataBinding viewDataBindingB = DataBindingUtil.b(layoutInflater, R.layout.fragment_case_recording, viewGroup, false, null);
        this.l0 = viewDataBindingB;
        viewDataBindingB.getClass();
        View view = ((FragmentCaseRecordingBinding) viewDataBindingB).j;
        view.getClass();
        return view;
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        o0().j.i("");
        String address = v0().B().getAddress();
        MetricsManager metricsManagerA = BudsCore.Companion.a().a();
        address.getClass();
        metricsManagerA.m(address, Attributes.T0, "CaseRecording");
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        view.getClass();
        super.X(view, bundle);
        o0().r(false);
        o0().j.i("");
        v0().y0.e(A(), new CaseRecordingFragment$sam$androidx_lifecycle_Observer$0(new defpackage.c(10, this)));
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentCaseRecordingBinding) viewDataBinding).A.setOnClickListener(new e2(3, this));
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment
    public final void r0(BudsActivityViewModel.DialogType dialogType) {
        dialogType.getClass();
        final int i = 1;
        if (WhenMappings.a[dialogType.ordinal()] == 1 && this.k0 == null) {
            AdaptiveAlertDialog.Builder builder = new AdaptiveAlertDialog.Builder(d0());
            String strX = x(R.string.title_case_recording_enable_dialog);
            strX.getClass();
            builder.b = strX;
            String strX2 = x(R.string.desc_case_recording_enable_dialog);
            strX2.getClass();
            builder.c = strX2;
            builder.d = true;
            String strX3 = x(R.string.continue_text);
            strX3.getClass();
            final int i2 = 0;
            Function0 function0 = new Function0(this) { // from class: b4
                public final /* synthetic */ CaseRecordingFragment g;

                {
                    this.g = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i3 = i2;
                    Unit unit = Unit.a;
                    CaseRecordingFragment caseRecordingFragment = this.g;
                    switch (i3) {
                        case 0:
                            String str = CaseRecordingFragment.s0;
                            caseRecordingFragment.v0().a0(false);
                            caseRecordingFragment.u0(true);
                            caseRecordingFragment.n0();
                            break;
                        case 1:
                            String str2 = CaseRecordingFragment.s0;
                            caseRecordingFragment.v0().L(false);
                            caseRecordingFragment.n0();
                            break;
                        default:
                            String str3 = CaseRecordingFragment.s0;
                            caseRecordingFragment.n0();
                            break;
                    }
                    return unit;
                }
            };
            builder.g = strX3;
            builder.k = function0;
            String strX4 = x(R.string.cancel_title);
            strX4.getClass();
            Function0 function1 = new Function0(this) { // from class: b4
                public final /* synthetic */ CaseRecordingFragment g;

                {
                    this.g = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i3 = i;
                    Unit unit = Unit.a;
                    CaseRecordingFragment caseRecordingFragment = this.g;
                    switch (i3) {
                        case 0:
                            String str = CaseRecordingFragment.s0;
                            caseRecordingFragment.v0().a0(false);
                            caseRecordingFragment.u0(true);
                            caseRecordingFragment.n0();
                            break;
                        case 1:
                            String str2 = CaseRecordingFragment.s0;
                            caseRecordingFragment.v0().L(false);
                            caseRecordingFragment.n0();
                            break;
                        default:
                            String str3 = CaseRecordingFragment.s0;
                            caseRecordingFragment.n0();
                            break;
                    }
                    return unit;
                }
            };
            builder.h = strX4;
            builder.l = function1;
            builder.i = false;
            final int i3 = 2;
            builder.m = new Function0(this) { // from class: b4
                public final /* synthetic */ CaseRecordingFragment g;

                {
                    this.g = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = i3;
                    Unit unit = Unit.a;
                    CaseRecordingFragment caseRecordingFragment = this.g;
                    switch (i4) {
                        case 0:
                            String str = CaseRecordingFragment.s0;
                            caseRecordingFragment.v0().a0(false);
                            caseRecordingFragment.u0(true);
                            caseRecordingFragment.n0();
                            break;
                        case 1:
                            String str2 = CaseRecordingFragment.s0;
                            caseRecordingFragment.v0().L(false);
                            caseRecordingFragment.n0();
                            break;
                        default:
                            String str3 = CaseRecordingFragment.s0;
                            caseRecordingFragment.n0();
                            break;
                    }
                    return unit;
                }
            };
            this.k0 = builder.a();
        }
    }

    public final void u0(boolean z) {
        Set set = Utils.a;
        boolean zS = Utils.s(d0());
        e3.A("CaseRecordingUI: Checking IoT Service Permission. granted=", s0, zS);
        if (zS) {
            v0().L(z);
            return;
        }
        FragmentActivity fragmentActivityE = e();
        BudsDetailedInfoActivity budsDetailedInfoActivity = fragmentActivityE instanceof BudsDetailedInfoActivity ? (BudsDetailedInfoActivity) fragmentActivityE : null;
        if (budsDetailedInfoActivity != null) {
            budsDetailedInfoActivity.Y();
        }
        LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImplA = LifecycleOwnerKt.a(this);
        DefaultScheduler defaultScheduler = Dispatchers.a;
        BuildersKt.c(lifecycleCoroutineScopeImplA, MainDispatcherLoader.a, null, new CaseRecordingFragment$checkIotServicePermissionBeforeTurningOn$1(this, z, null), 2);
    }

    public final BudsDetailedInfoViewModel v0() {
        return (BudsDetailedInfoViewModel) this.r0.getValue();
    }
}
