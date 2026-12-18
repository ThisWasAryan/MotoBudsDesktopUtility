package com.tbuonomo.viewpagerdotsindicator.compose.type;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListScope$items$1;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import com.tbuonomo.viewpagerdotsindicator.compose.DotKt;
import defpackage.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class ShiftIndicatorType$IndicatorTypeComposable$2 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ ShiftIndicatorType g;
    public final /* synthetic */ Function0 h;
    public final /* synthetic */ Modifier i;
    public final /* synthetic */ float j;
    public final /* synthetic */ Function1 k;
    public final /* synthetic */ int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShiftIndicatorType$IndicatorTypeComposable$2(ShiftIndicatorType shiftIndicatorType, Function0 function0, Modifier modifier, float f, Function1 function1, int i) {
        super(2);
        this.g = shiftIndicatorType;
        this.h = function0;
        this.i = modifier;
        this.j = f;
        this.k = function1;
        this.l = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ComposerImpl composerImpl;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.l | 1);
        final Function0 function0 = this.h;
        function0.getClass();
        Modifier modifier = this.i;
        modifier.getClass();
        ComposerImpl composerImplO = ((Composer) obj).o(-588367988);
        int i = (iA & 14) == 0 ? (composerImplO.k(function0) ? 4 : 2) | iA : iA;
        if ((iA & 112) == 0) {
            i |= composerImplO.I(modifier) ? 32 : 16;
        }
        if ((iA & 896) == 0) {
            i |= composerImplO.h(10) ? 256 : 128;
        }
        int i2 = iA & 7168;
        float f = this.j;
        if (i2 == 0) {
            i |= composerImplO.g(f) ? 2048 : 1024;
        }
        int i3 = 57344 & iA;
        final Function1 function1 = this.k;
        if (i3 == 0) {
            i |= composerImplO.k(function1) ? 16384 : 8192;
        }
        int i4 = 458752 & iA;
        final ShiftIndicatorType shiftIndicatorType = this.g;
        if (i4 == 0) {
            i |= composerImplO.I(shiftIndicatorType) ? 131072 : 65536;
        }
        if ((i & 374491) == 74898 && composerImplO.r()) {
            composerImplO.v();
            composerImpl = composerImplO;
        } else {
            composerImplO.e(733328855);
            MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, false, composerImplO);
            composerImplO.e(-1323940314);
            Density density = (Density) composerImplO.w(CompositionLocalsKt.e);
            LayoutDirection layoutDirection = (LayoutDirection) composerImplO.w(CompositionLocalsKt.k);
            ViewConfiguration viewConfiguration = (ViewConfiguration) composerImplO.w(CompositionLocalsKt.p);
            ComposeUiNode.b.getClass();
            Function0 function2 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplB = LayoutKt.b(modifier);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function2);
            } else {
                composerImplO.A();
            }
            composerImplO.x = false;
            Updater.a(composerImplO, measurePolicyC, ComposeUiNode.Companion.g);
            Updater.a(composerImplO, density, ComposeUiNode.Companion.e);
            Updater.a(composerImplO, layoutDirection, ComposeUiNode.Companion.h);
            Updater.a(composerImplO, viewConfiguration, ComposeUiNode.Companion.i);
            composerImplO.S();
            l.x(0, composableLambdaImplB, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
            FillElement fillElement = SizeKt.a;
            Arrangement.SpacedAligned spacedAlignedH = Arrangement.h(f);
            PaddingValuesImpl paddingValuesImplB = PaddingKt.b(f, 0.0f, f, 0.0f, 10);
            Object[] objArr = {10, function0, shiftIndicatorType, function1};
            composerImplO.e(-568225417);
            boolean zI = false;
            for (int i5 = 0; i5 < 4; i5++) {
                zI |= composerImplO.I(objArr[i5]);
            }
            Object objF = composerImplO.f();
            if (zI || objF == Composer.Companion.a) {
                objF = new Function1<LazyListScope, Unit>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.type.ShiftIndicatorType$IndicatorTypeComposable$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj3) {
                        LazyListScope lazyListScope = (LazyListScope) obj3;
                        lazyListScope.getClass();
                        final ShiftIndicatorType shiftIndicatorType2 = shiftIndicatorType;
                        final Function1 function3 = function1;
                        final Function0 function4 = function0;
                        lazyListScope.b(10, LazyListScope$items$1.g, new ComposableLambdaImpl(1421800519, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.type.ShiftIndicatorType$IndicatorTypeComposable$1$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(4);
                            }

                            @Override // kotlin.jvm.functions.Function4
                            public final Object k(Object obj4, Object obj5, Object obj6, Object obj7) {
                                final int iIntValue = ((Number) obj5).intValue();
                                Composer composer = (Composer) obj6;
                                int iIntValue2 = ((Number) obj7).intValue();
                                ((LazyItemScope) obj4).getClass();
                                if ((iIntValue2 & 112) == 0) {
                                    iIntValue2 |= composer.h(iIntValue) ? 32 : 16;
                                }
                                if ((iIntValue2 & 721) == 144 && composer.r()) {
                                    composer.v();
                                    return Unit.a;
                                }
                                final Function0 function5 = function4;
                                Object objInvoke = function5.invoke();
                                composer.e(1157296644);
                                boolean zI2 = composer.I(objInvoke);
                                Object objF2 = composer.f();
                                Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
                                if (zI2 || objF2 == composer$Companion$Empty$1) {
                                    final ShiftIndicatorType shiftIndicatorType3 = shiftIndicatorType2;
                                    objF2 = SnapshotStateKt.d(new Function0<Dp>(shiftIndicatorType3, iIntValue, function5) { // from class: com.tbuonomo.viewpagerdotsindicator.compose.type.ShiftIndicatorType$IndicatorTypeComposable$1$1$1$1$dotWidth$2$1
                                        public final /* synthetic */ int g;
                                        public final /* synthetic */ Function0 h;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                            this.g = iIntValue;
                                            this.h = function5;
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            Math.abs(this.g - ((Number) this.h.invoke()).floatValue());
                                            throw null;
                                        }
                                    });
                                    composer.C(objF2);
                                }
                                composer.G();
                                State state = (State) objF2;
                                Dp dp = new Dp(((Dp) state.getF()).f);
                                composer.e(1157296644);
                                boolean zI3 = composer.I(dp);
                                Object objF3 = composer.f();
                                if (zI3 || objF3 == composer$Companion$Empty$1) {
                                    Modifier modifierN = SizeKt.n(Modifier.Companion.f, ((Dp) state.getF()).f);
                                    final Function1 function6 = function3;
                                    objF3 = SnapshotStateKt.e(ClickableKt.c(7, modifierN, new Function0<Unit>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.type.ShiftIndicatorType$IndicatorTypeComposable$1$1$1$1$dotModifier$2$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            Function1 function7 = function6;
                                            if (function7 != null) {
                                                function7.i(Integer.valueOf(iIntValue));
                                            }
                                            return Unit.a;
                                        }
                                    }, false), StructuralEqualityPolicy.a);
                                    composer.C(objF3);
                                }
                                composer.G();
                                DotKt.a(null, (Modifier) ((MutableState) objF3).getF(), composer, 0);
                                throw null;
                            }
                        }, true));
                        return Unit.a;
                    }
                };
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            LazyDslKt.b(fillElement, null, paddingValuesImplB, false, spacedAlignedH, null, null, false, (Function1) objF, composerImplO, 6, 234);
            composerImpl = composerImplO;
            l.z(composerImpl, false, true, false, false);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new ShiftIndicatorType$IndicatorTypeComposable$2(shiftIndicatorType, function0, modifier, f, function1, iA);
        }
        return Unit.a;
    }
}
