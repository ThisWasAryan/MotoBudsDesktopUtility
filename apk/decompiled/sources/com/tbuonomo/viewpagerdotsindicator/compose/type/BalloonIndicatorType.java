package com.tbuonomo.viewpagerdotsindicator.compose.type;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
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
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.tbuonomo.viewpagerdotsindicator.compose.DotKt;
import com.tbuonomo.viewpagerdotsindicator.compose.model.DotGraphic;
import defpackage.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/tbuonomo/viewpagerdotsindicator/compose/type/BalloonIndicatorType;", "Lcom/tbuonomo/viewpagerdotsindicator/compose/type/IndicatorType;", "viewpagerdotsindicator_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BalloonIndicatorType extends IndicatorType {
    public final DotGraphic a = new DotGraphic();
    public final float b = 1.5f;

    public final void a(final Function0 function0, final Modifier modifier, final float f, final Function1 function1, Composer composer, final int i) {
        Modifier modifier2;
        ComposerImpl composerImpl;
        function0.getClass();
        modifier.getClass();
        ComposerImpl composerImplO = composer.o(122582380);
        int i2 = (i & 14) == 0 ? (composerImplO.k(function0) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            modifier2 = modifier;
            i2 |= composerImplO.I(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        if ((i & 896) == 0) {
            i2 |= composerImplO.h(10) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= composerImplO.g(f) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= composerImplO.k(function1) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= composerImplO.I(this) ? 131072 : 65536;
        }
        if ((i2 & 374491) == 74898 && composerImplO.r()) {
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
            ComposableLambdaImpl composableLambdaImplB = LayoutKt.b(modifier2);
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
            Modifier modifierC = SizeKt.c(SizeKt.a, this.a.a * this.b);
            Arrangement.SpacedAligned spacedAlignedH = Arrangement.h(f);
            PaddingValuesImpl paddingValuesImplB = PaddingKt.b(f, 0.0f, f, 0.0f, 10);
            Object[] objArr = {10, function0, this, function1};
            composerImplO.e(-568225417);
            boolean zI = false;
            for (int i3 = 0; i3 < 4; i3++) {
                zI |= composerImplO.I(objArr[i3]);
            }
            Object objF = composerImplO.f();
            if (zI || objF == Composer.Companion.a) {
                objF = new Function1<LazyListScope, Unit>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.type.BalloonIndicatorType$IndicatorTypeComposable$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        LazyListScope lazyListScope = (LazyListScope) obj;
                        lazyListScope.getClass();
                        final BalloonIndicatorType balloonIndicatorType = this;
                        final Function1 function3 = function1;
                        final Function0 function4 = function0;
                        lazyListScope.b(10, LazyListScope$items$1.g, new ComposableLambdaImpl(2058116263, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.type.BalloonIndicatorType$IndicatorTypeComposable$1$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(4);
                            }

                            @Override // kotlin.jvm.functions.Function4
                            public final Object k(Object obj2, Object obj3, Object obj4, Object obj5) {
                                final int iIntValue = ((Number) obj3).intValue();
                                Composer composer2 = (Composer) obj4;
                                int iIntValue2 = ((Number) obj5).intValue();
                                ((LazyItemScope) obj2).getClass();
                                if ((iIntValue2 & 112) == 0) {
                                    iIntValue2 |= composer2.h(iIntValue) ? 32 : 16;
                                }
                                if ((iIntValue2 & 721) == 144 && composer2.r()) {
                                    composer2.v();
                                } else {
                                    final Function0 function5 = function4;
                                    Object objInvoke = function5.invoke();
                                    composer2.e(1157296644);
                                    boolean zI2 = composer2.I(objInvoke);
                                    Object objF2 = composer2.f();
                                    Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
                                    final BalloonIndicatorType balloonIndicatorType2 = balloonIndicatorType;
                                    if (zI2 || objF2 == composer$Companion$Empty$1) {
                                        objF2 = SnapshotStateKt.d(new Function0<Float>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.type.BalloonIndicatorType$IndicatorTypeComposable$1$1$1$1$dotSize$2$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(0);
                                            }

                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                float fAbs = Math.abs(iIntValue - ((Number) function5.invoke()).floatValue());
                                                if (fAbs > 1.0f) {
                                                    fAbs = 1.0f;
                                                }
                                                float f2 = 1.0f - fAbs;
                                                BalloonIndicatorType balloonIndicatorType3 = balloonIndicatorType2;
                                                float f3 = balloonIndicatorType3.b - 1.0f;
                                                if (f3 < 0.0f) {
                                                    f3 = 0.0f;
                                                }
                                                float f4 = balloonIndicatorType3.a.a;
                                                return Float.valueOf((((f3 * f4) * f2) + f4) / f4);
                                            }
                                        });
                                        composer2.C(objF2);
                                    }
                                    composer2.G();
                                    State state = (State) objF2;
                                    Float fValueOf = Float.valueOf(((Number) state.getF()).floatValue());
                                    composer2.e(1157296644);
                                    boolean zI3 = composer2.I(fValueOf);
                                    Object objF3 = composer2.f();
                                    if (zI3 || objF3 == composer$Companion$Empty$1) {
                                        float fFloatValue = ((Number) state.getF()).floatValue();
                                        Modifier modifierB = Modifier.Companion.f;
                                        if (fFloatValue != 1.0f || fFloatValue != 1.0f) {
                                            modifierB = GraphicsLayerModifierKt.b(modifierB, fFloatValue, fFloatValue, 0.0f, 0.0f, 0.0f, null, false, 131068);
                                        }
                                        final Function1 function6 = function3;
                                        objF3 = SnapshotStateKt.e(ClickableKt.c(7, modifierB, new Function0<Unit>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.type.BalloonIndicatorType$IndicatorTypeComposable$1$1$1$1$dotModifier$2$1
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
                                        composer2.C(objF3);
                                    }
                                    composer2.G();
                                    DotKt.a(balloonIndicatorType2.a, (Modifier) ((MutableState) objF3).getF(), composer2, 0);
                                }
                                return Unit.a;
                            }
                        }, true));
                        return Unit.a;
                    }
                };
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            LazyDslKt.b(modifierC, null, paddingValuesImplB, false, spacedAlignedH, Alignment.Companion.i, null, false, (Function1) objF, composerImplO, 196608, 202);
            composerImpl = composerImplO;
            l.z(composerImpl, false, true, false, false);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV == null) {
            return;
        }
        recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.type.BalloonIndicatorType$IndicatorTypeComposable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((Number) obj2).intValue();
                this.g.a(function0, modifier, f, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                return Unit.a;
            }
        };
    }
}
