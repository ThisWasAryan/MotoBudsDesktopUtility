package com.tbuonomo.viewpagerdotsindicator.compose.type;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.OffsetKt;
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
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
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
final class SpringIndicatorType$IndicatorTypeComposable$2 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ SpringIndicatorType g;
    public final /* synthetic */ Function0 h;
    public final /* synthetic */ Modifier i;
    public final /* synthetic */ float j;
    public final /* synthetic */ Function1 k;
    public final /* synthetic */ int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpringIndicatorType$IndicatorTypeComposable$2(SpringIndicatorType springIndicatorType, Function0 function0, Modifier modifier, float f, Function1 function1, int i) {
        super(2);
        this.g = springIndicatorType;
        this.h = function0;
        this.i = modifier;
        this.j = f;
        this.k = function1;
        this.l = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.tbuonomo.viewpagerdotsindicator.compose.model.DotGraphic, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v9 */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier;
        Object obj3;
        ?? r0;
        MutableState mutableState;
        final SpringIndicatorType springIndicatorType;
        Function1 function1;
        ?? r10;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.l | 1);
        Float fValueOf = Float.valueOf(-1.0f);
        final Function0 function0 = this.h;
        function0.getClass();
        Modifier modifier2 = this.i;
        modifier2.getClass();
        ComposerImpl composerImplO = ((Composer) obj).o(1001950278);
        int i = (iA & 14) == 0 ? (composerImplO.k(function0) ? 4 : 2) | iA : iA;
        if ((iA & 112) == 0) {
            i |= composerImplO.I(modifier2) ? 32 : 16;
        }
        if ((iA & 896) == 0) {
            i |= composerImplO.h(10) ? 256 : 128;
        }
        int i2 = iA & 7168;
        int i3 = i;
        float f = this.j;
        int i4 = i2 == 0 ? (composerImplO.g(f) ? 2048 : 1024) | i3 : i3;
        int i5 = 57344 & iA;
        final Function1 function2 = this.k;
        if (i5 == 0) {
            i4 |= composerImplO.k(function2) ? 16384 : 8192;
        }
        int i6 = 458752 & iA;
        final SpringIndicatorType springIndicatorType2 = this.g;
        if (i6 == 0) {
            i4 |= composerImplO.I(springIndicatorType2) ? 131072 : 65536;
        }
        final int i7 = i4;
        if ((i7 & 374491) == 74898 && composerImplO.r()) {
            composerImplO.v();
            modifier = modifier2;
            function1 = function2;
            springIndicatorType = springIndicatorType2;
        } else {
            composerImplO.e(511388516);
            boolean zI = composerImplO.I(10) | composerImplO.I(null);
            Object objF = composerImplO.f();
            Object obj4 = Composer.Companion.a;
            if (zI || objF == obj4) {
                objF = SnapshotStateKt.e(fValueOf, StructuralEqualityPolicy.a);
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            final MutableState mutableState2 = (MutableState) objF;
            composerImplO.e(511388516);
            boolean zI2 = composerImplO.I(10) | composerImplO.I(null);
            Object objF2 = composerImplO.f();
            if (zI2 || objF2 == obj4) {
                objF2 = SnapshotStateKt.e(fValueOf, StructuralEqualityPolicy.a);
                composerImplO.C(objF2);
            }
            composerImplO.T(false);
            final MutableState mutableState3 = (MutableState) objF2;
            composerImplO.e(733328855);
            MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, false, composerImplO);
            composerImplO.e(-1323940314);
            Density density = (Density) composerImplO.w(CompositionLocalsKt.e);
            LayoutDirection layoutDirection = (LayoutDirection) composerImplO.w(CompositionLocalsKt.k);
            ViewConfiguration viewConfiguration = (ViewConfiguration) composerImplO.w(CompositionLocalsKt.p);
            ComposeUiNode.b.getClass();
            Function0 function3 = ComposeUiNode.Companion.b;
            modifier = modifier2;
            ComposableLambdaImpl composableLambdaImplB = LayoutKt.b(modifier);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function3);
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
            Object[] objArr = {10, mutableState2, mutableState3, springIndicatorType2, function2};
            composerImplO.e(-568225417);
            boolean zI3 = false;
            for (int i8 = 0; i8 < 5; i8++) {
                zI3 |= composerImplO.I(objArr[i8]);
            }
            Object objF3 = composerImplO.f();
            if (zI3 || objF3 == obj4) {
                r0 = 0;
                obj3 = new Function1<LazyListScope, Unit>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.type.SpringIndicatorType$IndicatorTypeComposable$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj5) {
                        LazyListScope lazyListScope = (LazyListScope) obj5;
                        lazyListScope.getClass();
                        lazyListScope.b(10, LazyListScope$items$1.g, new ComposableLambdaImpl(38602305, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>(mutableState3, springIndicatorType2, function2, i7) { // from class: com.tbuonomo.viewpagerdotsindicator.compose.type.SpringIndicatorType$IndicatorTypeComposable$1$1$1.1
                            public final /* synthetic */ MutableState h;
                            public final /* synthetic */ Function1 i;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(4);
                                this.i = function1;
                            }

                            @Override // kotlin.jvm.functions.Function4
                            public final Object k(Object obj6, Object obj7, Object obj8, Object obj9) {
                                final int iIntValue = ((Number) obj7).intValue();
                                Composer composer = (Composer) obj8;
                                int iIntValue2 = ((Number) obj9).intValue();
                                ((LazyItemScope) obj6).getClass();
                                if ((iIntValue2 & 112) == 0) {
                                    iIntValue2 |= composer.h(iIntValue) ? 32 : 16;
                                }
                                if ((iIntValue2 & 721) == 144 && composer.r()) {
                                    composer.v();
                                    return Unit.a;
                                }
                                Modifier modifierA = Modifier.Companion.f;
                                Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
                                if (iIntValue == 0) {
                                    composer.e(1533931410);
                                    composer.e(1157296644);
                                    final MutableState mutableState4 = this.g;
                                    boolean zI4 = composer.I(mutableState4);
                                    Object objF4 = composer.f();
                                    if (zI4 || objF4 == composer$Companion$Empty$1) {
                                        objF4 = new Function1<LayoutCoordinates, Unit>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.type.SpringIndicatorType$IndicatorTypeComposable$1$1$1$1$dotModifier$1$1
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object i(Object obj10) {
                                                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) obj10;
                                                layoutCoordinates.getClass();
                                                mutableState4.setValue(Float.valueOf(Offset.d(LayoutCoordinatesKt.d(layoutCoordinates))));
                                                return Unit.a;
                                            }
                                        };
                                        composer.C(objF4);
                                    }
                                    composer.G();
                                    modifierA = OnGloballyPositionedModifierKt.a(modifierA, (Function1) objF4);
                                    composer.G();
                                } else if (iIntValue == 9) {
                                    composer.e(1533931664);
                                    composer.e(1157296644);
                                    final MutableState mutableState5 = this.h;
                                    boolean zI5 = composer.I(mutableState5);
                                    Object objF5 = composer.f();
                                    if (zI5 || objF5 == composer$Companion$Empty$1) {
                                        objF5 = new Function1<LayoutCoordinates, Unit>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.type.SpringIndicatorType$IndicatorTypeComposable$1$1$1$1$dotModifier$2$1
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object i(Object obj10) {
                                                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) obj10;
                                                layoutCoordinates.getClass();
                                                mutableState5.setValue(Float.valueOf(Offset.d(LayoutCoordinatesKt.d(layoutCoordinates))));
                                                return Unit.a;
                                            }
                                        };
                                        composer.C(objF5);
                                    }
                                    composer.G();
                                    modifierA = OnGloballyPositionedModifierKt.a(modifierA, (Function1) objF5);
                                    composer.G();
                                } else {
                                    composer.e(1533931909);
                                    composer.G();
                                }
                                Integer numValueOf = Integer.valueOf(iIntValue);
                                composer.e(511388516);
                                final Function1 function4 = this.i;
                                boolean zI6 = composer.I(numValueOf) | composer.I(function4);
                                Object objF6 = composer.f();
                                if (zI6 || objF6 == composer$Companion$Empty$1) {
                                    objF6 = new Function0<Unit>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.type.SpringIndicatorType$IndicatorTypeComposable$1$1$1$1$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            Function1 function5 = function4;
                                            if (function5 != null) {
                                                function5.i(Integer.valueOf(iIntValue));
                                            }
                                            return Unit.a;
                                        }
                                    };
                                    composer.C(objF6);
                                }
                                composer.G();
                                DotKt.a(null, ClickableKt.c(7, modifierA, (Function0) objF6, false), composer, 0);
                                throw null;
                            }
                        }, true));
                        return Unit.a;
                    }
                };
                mutableState = mutableState3;
                springIndicatorType = springIndicatorType2;
                function1 = function2;
                composerImplO.C(obj3);
            } else {
                function1 = function2;
                mutableState = mutableState3;
                springIndicatorType = springIndicatorType2;
                obj3 = objF3;
                r0 = 0;
            }
            composerImplO.T(false);
            LazyDslKt.b(fillElement, null, paddingValuesImplB, false, spacedAlignedH, null, null, false, (Function1) obj3, composerImplO, 6, 234);
            if (((Number) mutableState2.getF()).floatValue() != -1.0f && ((Number) mutableState.getF()).floatValue() != -1.0f) {
                composerImplO.e(-492369756);
                Object objF4 = composerImplO.f();
                if (objF4 == obj4) {
                    r10 = 0;
                    objF4 = SnapshotStateKt.d(new SpringIndicatorType$IndicatorTypeComposable$1$centeredOffset$2$1(0));
                    composerImplO.C(objF4);
                } else {
                    r10 = 0;
                }
                composerImplO.T(r10);
                final State state = (State) objF4;
                final float g = ((Density) composerImplO.w(CompositionLocalsKt.e)).getG();
                composerImplO.e(1157296644);
                boolean zI4 = composerImplO.I(function0);
                Object objF5 = composerImplO.f();
                if (zI4 || objF5 == obj4) {
                    final MutableState mutableState4 = mutableState;
                    objF5 = SnapshotStateKt.d(new Function0<Dp>(springIndicatorType, function0, g, mutableState2, mutableState4, state) { // from class: com.tbuonomo.viewpagerdotsindicator.compose.type.SpringIndicatorType$IndicatorTypeComposable$1$foregroundDotPositionDp$2$1
                        public final /* synthetic */ Function0 g;
                        public final /* synthetic */ float h;
                        public final /* synthetic */ MutableState i;
                        public final /* synthetic */ MutableState j;
                        public final /* synthetic */ State k;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                            this.g = function0;
                            this.h = g;
                            this.i = mutableState2;
                            this.j = mutableState4;
                            this.k = state;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            float fFloatValue = ((Number) this.i.getF()).floatValue();
                            float fFloatValue2 = ((Number) this.j.getF()).floatValue();
                            float fFloatValue3 = ((Number) this.g.invoke()).floatValue();
                            return new Dp((((((fFloatValue2 - fFloatValue) / 9.0f) * fFloatValue3) + fFloatValue) / this.h) + ((Dp) this.k.getF()).f);
                        }
                    });
                    composerImplO.C(objF5);
                }
                composerImplO.T(r10);
                DotKt.a(r0, OffsetKt.b(Modifier.Companion.f, ((Dp) ((State) objF5).getF()).f, ((Dp) state.getF()).f), composerImplO, r10);
                throw r0;
            }
            l.z(composerImplO, false, true, false, false);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new SpringIndicatorType$IndicatorTypeComposable$2(springIndicatorType, function0, modifier, f, function1, iA);
        }
        return Unit.a;
    }
}
