package com.motorola.motobuds.ui.fragment;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.InspectionModeKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.fragment.FragmentKt;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.AssetManagerUtil;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.QuantumUtils;
import com.motorola.motobuds.moto.ai.QiraOobeManager;
import com.motorola.motobuds.ui.fragment.QiraOobeFragment;
import com.motorola.motobuds.ui.theme.TypeKt;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.e2;
import defpackage.j1;
import defpackage.nb;
import defpackage.x;
import defpackage.zd;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\n²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\u000e\u0010\t\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/QiraOobeFragment;", "Lcom/motorola/motobuds/ui/fragment/BaseComposeFragment;", "<init>", "()V", "Companion", "QiraOobeStep", "Lcom/motorola/motobuds/ui/fragment/QiraOobeFragment$QiraOobeStep;", "step", "", "showSetupDialog", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class QiraOobeFragment extends Hilt_QiraOobeFragment {
    public MotoBudsPreferencesManager q0;
    public QiraOobeManager r0;
    public final ViewModelLazy s0 = new ViewModelLazy(Reflection.a(BudsDetailedInfoViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.QiraOobeFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.QiraOobeFragment$special$$inlined$activityViewModels$default$3
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.QiraOobeFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().j();
        }
    });
    public final ParcelableSnapshotMutableState t0 = SnapshotStateKt.e(QiraOobeStep.f, StructuralEqualityPolicy.a);
    public boolean u0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/QiraOobeFragment$Companion;", "", "", "KEY_CURRENT_STEP", "Ljava/lang/String;", "KEY_HAS_LAUNCHED_SETUP", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/QiraOobeFragment$QiraOobeStep;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class QiraOobeStep {
        public static final QiraOobeStep f;
        public static final QiraOobeStep g;
        public static final /* synthetic */ QiraOobeStep[] h;
        public static final /* synthetic */ EnumEntries i;

        static {
            QiraOobeStep qiraOobeStep = new QiraOobeStep("INTRO", 0);
            f = qiraOobeStep;
            QiraOobeStep qiraOobeStep2 = new QiraOobeStep("ALL_SET", 1);
            g = qiraOobeStep2;
            QiraOobeStep[] qiraOobeStepArr = {qiraOobeStep, qiraOobeStep2};
            h = qiraOobeStepArr;
            i = EnumEntriesKt.a(qiraOobeStepArr);
        }

        public static QiraOobeStep valueOf(String str) {
            return (QiraOobeStep) Enum.valueOf(QiraOobeStep.class, str);
        }

        public static QiraOobeStep[] values() {
            return (QiraOobeStep[]) h.clone();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        layoutInflater.getClass();
        String str = (String) ((BudsDetailedInfoViewModel) this.s0.getValue()).n1.g;
        if (str == null) {
            str = "";
        }
        String str2 = QuantumUtils.a;
        if (!QuantumUtils.e(d0(), str) || !QuantumUtils.d(d0())) {
            FragmentKt.a(this).e();
            return new View(d0());
        }
        int i = 0;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.t0;
        if (bundle != null) {
            this.u0 = bundle.getBoolean("key_has_launched_setup", false);
            String string = bundle.getString("key_qira_current_step");
            if (string != null) {
                try {
                    parcelableSnapshotMutableState.setValue(QiraOobeStep.valueOf(string));
                } catch (Throwable th) {
                    new Result.Failure(th);
                }
            }
        } else {
            parcelableSnapshotMutableState.setValue(x0().f().getBoolean("qira_oobe_setup_completed", false) ? QiraOobeStep.g : QiraOobeStep.f);
        }
        ComposeView composeView = new ComposeView(new ContextThemeWrapper(d0(), R.style.Theme_MotoBuds_Compose));
        composeView.setContent(new ComposableLambdaImpl(-414218221, new nb(this, i), true));
        return composeView;
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        o0().r(false);
        o0().j.i("");
        o0().s(false);
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        budsActivityViewModelO0.p.i(Integer.valueOf(R.drawable.ic_arrow_back));
        LifecycleOwner lifecycleOwnerA = A();
        lifecycleOwnerA.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA), null, null, new QiraOobeFragment$checkAndRefreshOobeStatus$1(this, null), 3);
    }

    @Override // androidx.fragment.app.Fragment
    public final void U(Bundle bundle) {
        bundle.putString("key_qira_current_step", ((QiraOobeStep) this.t0.getF()).name());
        bundle.putBoolean("key_has_launched_setup", this.u0);
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        Toolbar toolbar;
        view.getClass();
        super.X(view, bundle);
        o0().r(false);
        o0().j.i("");
        o0().s(false);
        o0().p.i(Integer.valueOf(R.drawable.ic_arrow_back));
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        Resources resourcesW = w();
        FragmentActivity fragmentActivityE = e();
        budsActivityViewModelO0.p(resourcesW.getColor(R.color.dynamic_surface, fragmentActivityE != null ? fragmentActivityE.getTheme() : null));
        OnBackPressedDispatcher h = b0().getH();
        LifecycleOwner lifecycleOwnerA = A();
        lifecycleOwnerA.getClass();
        h.a(lifecycleOwnerA, new OnBackPressedCallback() { // from class: com.motorola.motobuds.ui.fragment.QiraOobeFragment$onViewCreated$1
            {
                super(true);
            }

            @Override // androidx.activity.OnBackPressedCallback
            public final void e() throws Throwable {
                QiraOobeFragment qiraOobeFragment = this.d;
                if (qiraOobeFragment.t0.getF() != QiraOobeFragment.QiraOobeStep.g) {
                    qiraOobeFragment.w0();
                    return;
                }
                qiraOobeFragment.x0().B(true);
                if (FragmentKt.a(qiraOobeFragment).b.l(R.id.fragment_buds_details, false)) {
                    return;
                }
                FragmentKt.a(qiraOobeFragment).e();
            }
        });
        FragmentActivity fragmentActivityE2 = e();
        if (fragmentActivityE2 == null || (toolbar = (Toolbar) fragmentActivityE2.findViewById(R.id.mb_toolbar)) == null) {
            return;
        }
        toolbar.setNavigationOnClickListener(new e2(13, this));
    }

    public final void u0(String str, String str2, Modifier modifier, Composer composer, int i) {
        AssetManagerUtil.IMAGE image = AssetManagerUtil.IMAGE.BUDS_COMBINED;
        ComposerImpl composerImplO = composer.o(1326974987);
        int i2 = i | (composerImplO.I(str) ? 4 : 2) | (composerImplO.I(str2) ? 32 : 16) | (composerImplO.I(modifier) ? 2048 : 1024);
        if ((i2 & 1171) == 1170 && composerImplO.r()) {
            composerImplO.v();
        } else if (((Boolean) composerImplO.w(InspectionModeKt.a)).booleanValue()) {
            composerImplO.e(1033090948);
            ImageKt.a(PainterResources_androidKt.a(R.drawable.case_image, composerImplO), null, modifier, ContentScale.Companion.b, 0.0f, null, composerImplO, ((i2 >> 3) & 896) | 24624, 104);
            composerImplO.T(false);
        } else {
            composerImplO.e(1033345272);
            composerImplO.e(-1746271574);
            int i3 = i2 & 14;
            int i4 = i2 & 112;
            boolean z = (i3 == 4) | (i4 == 32);
            Object objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (z || objF == composer$Companion$Empty$1) {
                objF = new j1(str, 4, str2);
                composerImplO.C(objF);
            }
            Function1 function1 = (Function1) objF;
            composerImplO.T(false);
            composerImplO.e(-1746271574);
            boolean z2 = (i3 == 4) | (i4 == 32);
            Object objF2 = composerImplO.f();
            if (z2 || objF2 == composer$Companion$Empty$1) {
                objF2 = new j1(str, 5, str2);
                composerImplO.C(objF2);
            }
            composerImplO.T(false);
            AndroidView_androidKt.a(function1, modifier, (Function1) objF2, composerImplO, (i2 >> 6) & 112, 0);
            composerImplO.T(false);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new zd(this, str, str2, modifier, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v0(final String str, final String str2, final QiraOobeStep qiraOobeStep, final Function1 function1, int i, int i2, final Function0 function0, final Function0 function2, final Function0 function3, final Function0 function4, Composer composer, final int i3) {
        int i4;
        int i5;
        int i6;
        long jA;
        long jA2;
        String strA;
        String strA2;
        final Function0 function5;
        ComposerImpl composerImpl;
        final int i7;
        final int i8;
        final MutableState mutableState;
        boolean z;
        function0.getClass();
        ComposerImpl composerImplO = composer.o(1671143876);
        int i9 = i3 | (composerImplO.I(str) ? 4 : 2) | (composerImplO.I(str2) ? 32 : 16) | (composerImplO.h(qiraOobeStep == null ? -1 : qiraOobeStep.ordinal()) ? 256 : 128) | 73728 | (composerImplO.k(function0) ? 1048576 : 524288) | (composerImplO.k(function2) ? 8388608 : 4194304) | (composerImplO.k(function3) ? 67108864 : 33554432) | (composerImplO.k(function4) ? 536870912 : 268435456);
        boolean z2 = (composerImplO.k(this) ? ' ' : (char) 16) | 6;
        if ((306782355 & i9) == 306782354 && ((z2 ? 1 : 0) & 19) == 18 && composerImplO.r()) {
            composerImplO.v();
            composerImpl = composerImplO;
            function5 = function2;
            i8 = i;
            i7 = i2;
        } else {
            composerImplO.n0();
            if ((i3 & 1) == 0 || composerImplO.Z()) {
                i4 = i9 & (-516097);
                i5 = R.drawable.ic_qira_all_set;
                i6 = R.drawable.ic_moto_ai;
            } else {
                composerImplO.v();
                i6 = i2;
                i4 = i9 & (-516097);
                i5 = i;
            }
            composerImplO.U();
            composerImplO.e(1849434622);
            Object objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (objF == composer$Companion$Empty$1) {
                objF = SnapshotStateKt.e(Boolean.FALSE, StructuralEqualityPolicy.a);
                composerImplO.C(objF);
            }
            final MutableState mutableState2 = (MutableState) objF;
            composerImplO.T(false);
            boolean zA = DarkThemeKt.a(composerImplO);
            if (zA) {
                composerImplO.e(-348481527);
                composerImplO.T(false);
                jA = Color.c;
            } else {
                composerImplO.e(-348481140);
                jA = ColorResources_androidKt.a(R.color.qira_primary, composerImplO);
                composerImplO.T(false);
            }
            long j = zA ? Color.b : Color.c;
            if (zA) {
                composerImplO.e(-348475063);
                composerImplO.T(false);
                jA2 = Color.c;
            } else {
                composerImplO.e(-348474676);
                jA2 = ColorResources_androidKt.a(R.color.qira_primary, composerImplO);
                composerImplO.T(false);
            }
            final boolean z3 = qiraOobeStep == QiraOobeStep.g;
            if (z3) {
                composerImplO.e(2082325969);
                strA = StringResources_androidKt.a(R.string.qira_oobe_all_set_title, composerImplO);
                composerImplO.T(false);
            } else {
                composerImplO.e(2082408057);
                strA = StringResources_androidKt.a(R.string.qira_oobe_title, composerImplO);
                composerImplO.T(false);
            }
            final String str3 = strA;
            if (z3) {
                composerImplO.e(2082518510);
                strA2 = StringResources_androidKt.a(R.string.qira_oobe_all_set_subtitle, composerImplO);
                composerImplO.T(false);
            } else {
                composerImplO.e(2082603574);
                strA2 = StringResources_androidKt.a(R.string.qira_oobe_subtitle, composerImplO);
                composerImplO.T(false);
            }
            final String str4 = strA2;
            long jA3 = ColorResources_androidKt.a(R.color.dynamic_surface, composerImplO);
            WindowInsets windowInsetsA = WindowInsetsKt.a();
            final int i10 = i5;
            final long j2 = jA;
            final long j3 = j;
            final long j4 = jA2;
            ComposableLambdaImpl composableLambdaImplB = ComposableLambdaKt.b(composerImplO, 1977952735, new Function2() { // from class: pb
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    boolean z4;
                    Integer num;
                    Function2 function6;
                    Function2 function7;
                    FillElement fillElement;
                    Function0 function8;
                    Function2 function9;
                    Composer composer2 = (Composer) obj;
                    if ((((Integer) obj2).intValue() & 3) == 2 && composer2.r()) {
                        composer2.v();
                    } else {
                        FillElement fillElement2 = SizeKt.a;
                        Modifier modifierJ = PaddingKt.j(PaddingKt.h(fillElement2, PrimitiveResources_androidKt.a(R.dimen.padding_32dp, composer2), 0.0f, 2), 0.0f, 0.0f, 0.0f, PrimitiveResources_androidKt.a(R.dimen.padding_8dp, composer2), 7);
                        composer2.e(-483455358);
                        MeasurePolicy measurePolicyA = ColumnKt.a(Arrangement.c, Alignment.Companion.l, composer2);
                        composer2.e(-1323940314);
                        int p = composer2.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                        ComposeUiNode.b.getClass();
                        Function0 function10 = ComposeUiNode.Companion.b;
                        ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierJ);
                        if (composer2.s() == null) {
                            ComposablesKt.b();
                            throw null;
                        }
                        composer2.q();
                        if (composer2.getO()) {
                            composer2.t(function10);
                        } else {
                            composer2.A();
                        }
                        Function2 function11 = ComposeUiNode.Companion.g;
                        Updater.a(composer2, measurePolicyA, function11);
                        Function2 function12 = ComposeUiNode.Companion.f;
                        Updater.a(composer2, persistentCompositionLocalMapZ, function12);
                        Function2 function13 = ComposeUiNode.Companion.j;
                        if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p))) {
                            e3.t(p, composer2, p, function13);
                        }
                        e3.w(composer2, composableLambdaImplC, composer2, 0, 2058660585);
                        boolean z5 = z3;
                        if (z5) {
                            z4 = z5;
                            num = 0;
                            function6 = function12;
                            function7 = function13;
                            fillElement = fillElement2;
                            function8 = function10;
                            function9 = function11;
                            composer2.e(1157349753);
                            composer2.G();
                        } else {
                            composer2.e(1156688864);
                            z4 = z5;
                            num = 0;
                            function9 = function11;
                            function6 = function12;
                            function7 = function13;
                            fillElement = fillElement2;
                            function8 = function10;
                            TextKt.b(StringResources_androidKt.a(R.string.tone_text, composer2), PaddingKt.j(fillElement2, 0.0f, 0.0f, 0.0f, PrimitiveResources_androidKt.a(R.dimen.margin_24dp, composer2), 7), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.a(MaterialTheme.b(composer2).j, MaterialTheme.a(composer2).s, TextUnitKt.b(12), null, TypeKt.a, 0L, 0L, null, 16744412), composer2, 0, 0, 65532);
                            composer2 = composer2;
                            composer2.G();
                        }
                        long j5 = j2;
                        final long j6 = j3;
                        if (z4) {
                            composer2.e(1157417674);
                            Modifier modifierC = SizeKt.c(fillElement, PrimitiveResources_androidKt.a(R.dimen.size_48dp, composer2));
                            RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.a;
                            ButtonColors buttonColorsA = ButtonDefaults.a(j5, j6, composer2, 12);
                            final int i11 = 0;
                            ButtonKt.a(function4, modifierC, false, roundedCornerShape, buttonColorsA, null, null, null, null, ComposableLambdaKt.b(composer2, -992003161, new Function3() { // from class: mb
                                @Override // kotlin.jvm.functions.Function3
                                public final Object g(Object obj3, Object obj4, Object obj5) {
                                    int i12 = i11;
                                    Unit unit = Unit.a;
                                    switch (i12) {
                                        case 0:
                                            Composer composer3 = (Composer) obj4;
                                            int iIntValue = ((Integer) obj5).intValue();
                                            ((RowScope) obj3).getClass();
                                            if ((iIntValue & 17) == 16 && composer3.r()) {
                                                composer3.v();
                                            } else {
                                                TextKt.b(StringResources_androidKt.a(R.string.btn_done_gesture_tutorials, composer3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.a(MaterialTheme.b(composer3).m, j6, 0L, null, TypeKt.b, 0L, 0L, null, 16777182), composer3, 0, 0, 65534);
                                            }
                                            break;
                                        case 1:
                                            Composer composer4 = (Composer) obj4;
                                            int iIntValue2 = ((Integer) obj5).intValue();
                                            ((RowScope) obj3).getClass();
                                            if ((iIntValue2 & 17) == 16 && composer4.r()) {
                                                composer4.v();
                                            } else {
                                                TextKt.b(StringResources_androidKt.a(R.string.qira_oobe_not_now, composer4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.a(MaterialTheme.b(composer4).m, j6, 0L, null, TypeKt.b, 0L, 0L, null, 16777182), composer4, 0, 0, 65534);
                                            }
                                            break;
                                        default:
                                            Composer composer5 = (Composer) obj4;
                                            int iIntValue3 = ((Integer) obj5).intValue();
                                            ((RowScope) obj3).getClass();
                                            if ((iIntValue3 & 17) == 16 && composer5.r()) {
                                                composer5.v();
                                            } else {
                                                TextKt.b(StringResources_androidKt.a(R.string.next_text, composer5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.a(MaterialTheme.b(composer5).m, j6, 0L, null, TypeKt.b, 0L, 0L, null, 16777182), composer5, 0, 0, 65534);
                                            }
                                            break;
                                    }
                                    return unit;
                                }
                            }), composer2, 805306368, 484);
                            composer2.G();
                        } else {
                            composer2.e(1158516996);
                            Arrangement.SpacedAligned spacedAlignedG = Arrangement.g(PrimitiveResources_androidKt.a(R.dimen.margin_12dp, composer2));
                            composer2.e(693286680);
                            MeasurePolicy measurePolicyA2 = RowKt.a(spacedAlignedG, Alignment.Companion.i, composer2);
                            composer2.e(-1323940314);
                            int p2 = composer2.getP();
                            PersistentCompositionLocalMap persistentCompositionLocalMapZ2 = composer2.z();
                            ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(fillElement);
                            if (composer2.s() == null) {
                                ComposablesKt.b();
                                throw null;
                            }
                            composer2.q();
                            if (composer2.getO()) {
                                composer2.t(function8);
                            } else {
                                composer2.A();
                            }
                            Updater.a(composer2, measurePolicyA2, function9);
                            Updater.a(composer2, persistentCompositionLocalMapZ2, function6);
                            if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p2))) {
                                e3.t(p2, composer2, p2, function7);
                            }
                            e3.w(composer2, composableLambdaImplC2, composer2, num, 2058660585);
                            RowScopeInstance rowScopeInstance = RowScopeInstance.a;
                            Modifier.Companion companion = Modifier.Companion.f;
                            Modifier modifierC2 = SizeKt.c(rowScopeInstance.a(companion, 1.0f), PrimitiveResources_androidKt.a(R.dimen.size_48dp, composer2));
                            RoundedCornerShape roundedCornerShape2 = RoundedCornerShapeKt.a;
                            BorderStroke borderStrokeA = BorderStrokeKt.a(PrimitiveResources_androidKt.a(R.dimen.size_1dp, composer2), MaterialTheme.a(composer2).A);
                            long j7 = Color.f;
                            final long j8 = j4;
                            final int i12 = 1;
                            ButtonKt.b(function2, modifierC2, false, roundedCornerShape2, ButtonDefaults.b(j7, j8, composer2, 12), borderStrokeA, null, null, ComposableLambdaKt.b(composer2, -727286504, new Function3() { // from class: mb
                                @Override // kotlin.jvm.functions.Function3
                                public final Object g(Object obj3, Object obj4, Object obj5) {
                                    int i13 = i12;
                                    Unit unit = Unit.a;
                                    switch (i13) {
                                        case 0:
                                            Composer composer3 = (Composer) obj4;
                                            int iIntValue = ((Integer) obj5).intValue();
                                            ((RowScope) obj3).getClass();
                                            if ((iIntValue & 17) == 16 && composer3.r()) {
                                                composer3.v();
                                            } else {
                                                TextKt.b(StringResources_androidKt.a(R.string.btn_done_gesture_tutorials, composer3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.a(MaterialTheme.b(composer3).m, j8, 0L, null, TypeKt.b, 0L, 0L, null, 16777182), composer3, 0, 0, 65534);
                                            }
                                            break;
                                        case 1:
                                            Composer composer4 = (Composer) obj4;
                                            int iIntValue2 = ((Integer) obj5).intValue();
                                            ((RowScope) obj3).getClass();
                                            if ((iIntValue2 & 17) == 16 && composer4.r()) {
                                                composer4.v();
                                            } else {
                                                TextKt.b(StringResources_androidKt.a(R.string.qira_oobe_not_now, composer4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.a(MaterialTheme.b(composer4).m, j8, 0L, null, TypeKt.b, 0L, 0L, null, 16777182), composer4, 0, 0, 65534);
                                            }
                                            break;
                                        default:
                                            Composer composer5 = (Composer) obj4;
                                            int iIntValue3 = ((Integer) obj5).intValue();
                                            ((RowScope) obj3).getClass();
                                            if ((iIntValue3 & 17) == 16 && composer5.r()) {
                                                composer5.v();
                                            } else {
                                                TextKt.b(StringResources_androidKt.a(R.string.next_text, composer5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.a(MaterialTheme.b(composer5).m, j8, 0L, null, TypeKt.b, 0L, 0L, null, 16777182), composer5, 0, 0, 65534);
                                            }
                                            break;
                                    }
                                    return unit;
                                }
                            }), composer2, 805306368);
                            composer2.e(-1633490746);
                            boolean zI = composer2.I(null);
                            Object objF2 = composer2.f();
                            if (zI || objF2 == Composer.Companion.a) {
                                objF2 = new x(mutableState2, 3);
                                composer2.C(objF2);
                            }
                            composer2.G();
                            final int i13 = 2;
                            ButtonKt.a((Function0) objF2, SizeKt.c(rowScopeInstance.a(companion, 1.0f), PrimitiveResources_androidKt.a(R.dimen.size_48dp, composer2)), false, roundedCornerShape2, ButtonDefaults.a(j5, j6, composer2, 12), null, null, null, null, ComposableLambdaKt.b(composer2, 512293466, new Function3() { // from class: mb
                                @Override // kotlin.jvm.functions.Function3
                                public final Object g(Object obj3, Object obj4, Object obj5) {
                                    int i14 = i13;
                                    Unit unit = Unit.a;
                                    switch (i14) {
                                        case 0:
                                            Composer composer3 = (Composer) obj4;
                                            int iIntValue = ((Integer) obj5).intValue();
                                            ((RowScope) obj3).getClass();
                                            if ((iIntValue & 17) == 16 && composer3.r()) {
                                                composer3.v();
                                            } else {
                                                TextKt.b(StringResources_androidKt.a(R.string.btn_done_gesture_tutorials, composer3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.a(MaterialTheme.b(composer3).m, j6, 0L, null, TypeKt.b, 0L, 0L, null, 16777182), composer3, 0, 0, 65534);
                                            }
                                            break;
                                        case 1:
                                            Composer composer4 = (Composer) obj4;
                                            int iIntValue2 = ((Integer) obj5).intValue();
                                            ((RowScope) obj3).getClass();
                                            if ((iIntValue2 & 17) == 16 && composer4.r()) {
                                                composer4.v();
                                            } else {
                                                TextKt.b(StringResources_androidKt.a(R.string.qira_oobe_not_now, composer4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.a(MaterialTheme.b(composer4).m, j6, 0L, null, TypeKt.b, 0L, 0L, null, 16777182), composer4, 0, 0, 65534);
                                            }
                                            break;
                                        default:
                                            Composer composer5 = (Composer) obj4;
                                            int iIntValue3 = ((Integer) obj5).intValue();
                                            ((RowScope) obj3).getClass();
                                            if ((iIntValue3 & 17) == 16 && composer5.r()) {
                                                composer5.v();
                                            } else {
                                                TextKt.b(StringResources_androidKt.a(R.string.next_text, composer5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.a(MaterialTheme.b(composer5).m, j6, 0L, null, TypeKt.b, 0L, 0L, null, 16777182), composer5, 0, 0, 65534);
                                            }
                                            break;
                                    }
                                    return unit;
                                }
                            }), composer2, 805306368, 484);
                            composer2.G();
                            composer2.H();
                            composer2.G();
                            composer2.G();
                            composer2.G();
                        }
                        e3.v(composer2);
                    }
                    return Unit.a;
                }
            });
            final boolean z4 = z3;
            final int i11 = i6;
            ComposableLambdaImpl composableLambdaImplB2 = ComposableLambdaKt.b(composerImplO, 499312341, new Function3() { // from class: qb
                @Override // kotlin.jvm.functions.Function3
                public final Object g(Object obj, Object obj2, Object obj3) {
                    PaddingValues paddingValues = (PaddingValues) obj;
                    Composer composer2 = (Composer) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    paddingValues.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= composer2.I(paddingValues) ? 4 : 2;
                    }
                    if ((iIntValue & 19) == 18 && composer2.r()) {
                        composer2.v();
                    } else {
                        Modifier modifierC = ScrollKt.c(PaddingKt.h(PaddingKt.j(SizeKt.c, 0.0f, 0.0f, 0.0f, paddingValues.getD(), 7), PrimitiveResources_androidKt.a(R.dimen.padding_32dp, composer2), 0.0f, 2), ScrollKt.b(composer2));
                        composer2.e(-483455358);
                        MeasurePolicy measurePolicyA = ColumnKt.a(Arrangement.c, Alignment.Companion.l, composer2);
                        composer2.e(-1323940314);
                        int p = composer2.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                        ComposeUiNode.b.getClass();
                        Function0 function6 = ComposeUiNode.Companion.b;
                        ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierC);
                        if (composer2.s() == null) {
                            ComposablesKt.b();
                            throw null;
                        }
                        composer2.q();
                        if (composer2.getO()) {
                            composer2.t(function6);
                        } else {
                            composer2.A();
                        }
                        Function2 function7 = ComposeUiNode.Companion.g;
                        Updater.a(composer2, measurePolicyA, function7);
                        Function2 function8 = ComposeUiNode.Companion.f;
                        Updater.a(composer2, persistentCompositionLocalMapZ, function8);
                        Function2 function9 = ComposeUiNode.Companion.j;
                        if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p))) {
                            e3.t(p, composer2, p, function9);
                        }
                        e3.w(composer2, composableLambdaImplC, composer2, 0, 2058660585);
                        float fA = PrimitiveResources_androidKt.a(R.dimen.margin_16dp, composer2);
                        Modifier.Companion companion = Modifier.Companion.f;
                        SpacerKt.a(composer2, SizeKt.c(companion, fA));
                        ImageKt.a(PainterResources_androidKt.a(i11, composer2), null, SizeKt.k(companion, PrimitiveResources_androidKt.a(R.dimen.size_48dp, composer2)), null, 0.0f, null, composer2, 48, 120);
                        SpacerKt.a(composer2, SizeKt.c(companion, PrimitiveResources_androidKt.a(R.dimen.margin_24dp, composer2)));
                        TextStyle textStyleA = TextStyle.a(MaterialTheme.b(composer2).d, MaterialTheme.a(composer2).q, 0L, null, TypeKt.b, 0L, 0L, null, 16744414);
                        FillElement fillElement = SizeKt.a;
                        TextKt.b(str3, fillElement, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleA, composer2, 48, 0, 65532);
                        SpacerKt.a(composer2, SizeKt.c(companion, PrimitiveResources_androidKt.a(R.dimen.margin_24dp, composer2)));
                        TextKt.b(str4, fillElement, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.a(MaterialTheme.b(composer2).j, MaterialTheme.a(composer2).s, 0L, null, TypeKt.a, 0L, 0L, null, 16744414), composer2, 48, 0, 65532);
                        SpacerKt.a(composer2, SizeKt.c(companion, PrimitiveResources_androidKt.a(R.dimen.margin_48dp, composer2)));
                        composer2.e(733328855);
                        MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.d, false, composer2);
                        composer2.e(-1323940314);
                        int p2 = composer2.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ2 = composer2.z();
                        ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(fillElement);
                        if (composer2.s() == null) {
                            ComposablesKt.b();
                            throw null;
                        }
                        composer2.q();
                        if (composer2.getO()) {
                            composer2.t(function6);
                        } else {
                            composer2.A();
                        }
                        Updater.a(composer2, measurePolicyC, function7);
                        Updater.a(composer2, persistentCompositionLocalMapZ2, function8);
                        if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p2))) {
                            e3.t(p2, composer2, p2, function9);
                        }
                        e3.w(composer2, composableLambdaImplC2, composer2, 0, 2058660585);
                        if (z4) {
                            composer2.e(1057618625);
                            ImageKt.a(PainterResources_androidKt.a(i10, composer2), StringResources_androidKt.a(R.string.qira_oobe_all_set_title, composer2), SizeKt.k(companion, PrimitiveResources_androidKt.a(R.dimen.qira_all_set_image_size, composer2)), ContentScale.Companion.b, 0.0f, null, composer2, 24576, 104);
                            composer2.G();
                        } else {
                            composer2.e(1058086353);
                            AssetManagerUtil.IMAGE image = AssetManagerUtil.IMAGE.BUDS_COMBINED;
                            this.u0(str, str2, SizeKt.c(SizeKt.n(companion, PrimitiveResources_androidKt.a(R.dimen.qira_oobe_buds_image_width, composer2)), PrimitiveResources_androidKt.a(R.dimen.qira_oobe_buds_image_height, composer2)), composer2, 384);
                            composer2.G();
                        }
                        composer2.G();
                        composer2.H();
                        composer2.G();
                        composer2.G();
                        SpacerKt.a(composer2, SizeKt.c(companion, PrimitiveResources_androidKt.a(R.dimen.margin_24dp, composer2)));
                        composer2.G();
                        composer2.H();
                        composer2.G();
                        composer2.G();
                    }
                    return Unit.a;
                }
            });
            function5 = function2;
            ScaffoldKt.b(null, null, composableLambdaImplB, null, null, 0, jA3, 0L, windowInsetsA, composableLambdaImplB2, composerImplO, 805306752);
            composerImpl = composerImplO;
            if (((Boolean) mutableState2.getF()).booleanValue()) {
                composerImpl.e(2091306855);
                composerImpl.e(5004770);
                Object objF2 = composerImpl.f();
                if (objF2 == composer$Companion$Empty$1) {
                    mutableState = mutableState2;
                    objF2 = new x(mutableState, 2);
                    composerImpl.C(objF2);
                } else {
                    mutableState = mutableState2;
                }
                Function0 function6 = (Function0) objF2;
                composerImpl.T(false);
                composerImpl.e(-1633490746);
                boolean z5 = (i4 & 234881024) == 67108864;
                Object objF3 = composerImpl.f();
                if (z5 || objF3 == composer$Companion$Empty$1) {
                    z = false;
                    final Object[] objArr = 0 == true ? 1 : 0;
                    objF3 = new Function0() { // from class: kb
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i12 = objArr;
                            Unit unit = Unit.a;
                            MutableState mutableState3 = mutableState;
                            Function0 function7 = function3;
                            switch (i12) {
                                case 0:
                                    mutableState3.setValue(Boolean.FALSE);
                                    function7.invoke();
                                    break;
                                default:
                                    mutableState3.setValue(Boolean.FALSE);
                                    function7.invoke();
                                    break;
                            }
                            return unit;
                        }
                    };
                    composerImpl.C(objF3);
                } else {
                    z = false;
                }
                Function0 function7 = (Function0) objF3;
                composerImpl.T(z);
                composerImpl.e(-1633490746);
                boolean z6 = (((i4 & 29360128) ^ 12582912) > 8388608 && composerImpl.I(function5)) || (i4 & 12582912) == 8388608;
                Object objF4 = composerImpl.f();
                if (z6 || objF4 == composer$Companion$Empty$1) {
                    final int i12 = 1;
                    objF4 = new Function0() { // from class: kb
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i13 = i12;
                            Unit unit = Unit.a;
                            MutableState mutableState3 = mutableState;
                            Function0 function8 = function5;
                            switch (i13) {
                                case 0:
                                    mutableState3.setValue(Boolean.FALSE);
                                    function8.invoke();
                                    break;
                                default:
                                    mutableState3.setValue(Boolean.FALSE);
                                    function8.invoke();
                                    break;
                            }
                            return unit;
                        }
                    };
                    composerImpl.C(objF4);
                }
                composerImpl.T(false);
                QiraSetupAlertDialogKt.a(function6, function7, (Function0) objF4, 0, composerImpl, 6);
                composerImpl.T(false);
            } else {
                composerImpl.e(2091697982);
                composerImpl.T(false);
            }
            i7 = i11;
            i8 = i10;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            final Function0 function8 = function5;
            recomposeScopeImplV.d = new Function2(str, str2, qiraOobeStep, function1, i8, i7, function0, function8, function3, function4, i3) { // from class: lb
                public final /* synthetic */ String g;
                public final /* synthetic */ String h;
                public final /* synthetic */ QiraOobeFragment.QiraOobeStep i;
                public final /* synthetic */ Function1 j;
                public final /* synthetic */ int k;
                public final /* synthetic */ int l;
                public final /* synthetic */ Function0 m;
                public final /* synthetic */ Function0 n;
                public final /* synthetic */ Function0 o;
                public final /* synthetic */ Function0 p;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iA = RecomposeScopeImplKt.a(1);
                    this.f.v0(this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }

    public final void w0() {
        String address = ((BudsDetailedInfoViewModel) this.s0.getValue()).B().getAddress();
        if (address != null && address.length() != 0) {
            MotoBudsPreferencesManager motoBudsPreferencesManagerX0 = x0();
            Set<String> stringSet = motoBudsPreferencesManagerX0.f().getStringSet("qira_oobe_dismissed", new LinkedHashSet());
            LinkedHashSet linkedHashSetN0 = stringSet != null ? CollectionsKt.n0(stringSet) : new LinkedHashSet();
            linkedHashSetN0.add(address);
            motoBudsPreferencesManagerX0.f().edit().putStringSet("qira_oobe_dismissed", linkedHashSetN0).apply();
        }
        if (FragmentKt.a(this).b.l(R.id.fragment_buds_details, false)) {
            return;
        }
        FragmentKt.a(this).e();
    }

    public final MotoBudsPreferencesManager x0() {
        MotoBudsPreferencesManager motoBudsPreferencesManager = this.q0;
        if (motoBudsPreferencesManager != null) {
            return motoBudsPreferencesManager;
        }
        Intrinsics.f("preferencesManager");
        throw null;
    }
}
