package androidx.compose.material3;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.ProgressSemanticsKt;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.DpKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.MathHelpersKt;
import defpackage.j;
import defpackage.l;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SliderKt {
    public static final long a = DpKt.b(20.0f, 20.0f);
    public static final float b = 1.0f;
    public static final float c = 6.0f;
    public static final float d = 2.0f;
    public static final float e = 4.0f;

    public static final void a(final Modifier modifier, final RangeSliderState rangeSliderState, final boolean z, final MutableInteractionSource mutableInteractionSource, final MutableInteractionSource mutableInteractionSource2, final ComposableLambdaImpl composableLambdaImpl, final ComposableLambdaImpl composableLambdaImpl2, final ComposableLambdaImpl composableLambdaImpl3, Composer composer, final int i) {
        int i2;
        ComposerImpl composerImplO = composer.o(-1411725677);
        if ((i & 6) == 0) {
            i2 = (composerImplO.I(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImplO.I(rangeSliderState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImplO.c(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImplO.I(mutableInteractionSource) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImplO.I(mutableInteractionSource2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImplO.k(composableLambdaImpl) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerImplO.k(composableLambdaImpl2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerImplO.k(composableLambdaImpl3) ? 8388608 : 4194304;
        }
        if ((i2 & 4793491) != 4793490 || !composerImplO.r()) {
            composerImplO.w(CompositionLocalsKt.k);
            throw null;
        }
        composerImplO.v();
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderKt$RangeSliderImpl$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    SliderKt.a(modifier, rangeSliderState, z, mutableInteractionSource, mutableInteractionSource2, composableLambdaImpl, composableLambdaImpl2, composableLambdaImpl3, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(final float f, final Function1 function1, final Modifier modifier, final boolean z, SliderColors sliderColors, final MutableInteractionSource mutableInteractionSource, final ComposableLambdaImpl composableLambdaImpl, final ComposableLambdaImpl composableLambdaImpl2, final ClosedFloatingPointRange closedFloatingPointRange, Composer composer, final int i, final int i2) {
        int i3;
        SliderColors sliderColors2;
        ComposableLambdaImpl composableLambdaImpl3;
        int i4;
        ComposerImpl composerImpl;
        ComposerImpl composerImplO = composer.o(1191170377);
        if ((i & 6) == 0) {
            i3 = (composerImplO.g(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImplO.k(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerImplO.I(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerImplO.c(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerImplO.k(null) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            sliderColors2 = sliderColors;
            i3 |= composerImplO.I(sliderColors2) ? 131072 : 65536;
        } else {
            sliderColors2 = sliderColors;
        }
        if ((1572864 & i) == 0) {
            i3 |= composerImplO.I(mutableInteractionSource) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= composerImplO.h(0) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            composableLambdaImpl3 = composableLambdaImpl;
            i3 |= composerImplO.k(composableLambdaImpl3) ? 67108864 : 33554432;
        } else {
            composableLambdaImpl3 = composableLambdaImpl;
        }
        if ((i & 805306368) == 0) {
            i3 |= composerImplO.k(composableLambdaImpl2) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (composerImplO.I(closedFloatingPointRange) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i3 & 306783379) == 306783378 && (i4 & 3) == 2 && composerImplO.r()) {
            composerImplO.v();
            composerImpl = composerImplO;
        } else {
            composerImplO.n0();
            if ((i & 1) != 0 && !composerImplO.Z()) {
                composerImplO.v();
            }
            composerImplO.U();
            composerImplO.e(-1537038585);
            boolean z2 = ((29360128 & i3) == 8388608) | ((((i4 & 14) ^ 6) > 4 && composerImplO.I(closedFloatingPointRange)) || (i4 & 6) == 4) | ((i3 & 57344) == 16384);
            Object objF = composerImplO.f();
            if (z2 || objF == Composer.Companion.a) {
                objF = new SliderState(f, closedFloatingPointRange);
                composerImplO.C(objF);
            }
            SliderState sliderState = (SliderState) objF;
            composerImplO.T(false);
            sliderState.c = function1;
            sliderState.d(f);
            int i5 = ((i3 >> 3) & 1008) | (57344 & (i3 >> 6));
            int i6 = i3 >> 9;
            composerImpl = composerImplO;
            d(sliderState, modifier, z, null, mutableInteractionSource, composableLambdaImpl3, composableLambdaImpl2, composerImpl, i5 | (458752 & i6) | (i6 & 3670016));
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            final SliderColors sliderColors3 = sliderColors2;
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderKt$Slider$8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    SliderKt.b(f, function1, modifier, z, sliderColors3, mutableInteractionSource, composableLambdaImpl, composableLambdaImpl2, closedFloatingPointRange, (Composer) obj, RecomposeScopeImplKt.a(i | 1), RecomposeScopeImplKt.a(i2));
                    return Unit.a;
                }
            };
        }
    }

    public static final void c(final float f, final Function1 function1, final Modifier modifier, boolean z, ClosedFloatingPointRange closedFloatingPointRange, final SliderColors sliderColors, MutableInteractionSource mutableInteractionSource, Composer composer, final int i) {
        int i2;
        final boolean z2;
        ClosedFloatingPointRange closedFloatingPointRange2;
        final MutableInteractionSource mutableInteractionSource2;
        final boolean z3;
        final MutableInteractionSource mutableInteractionSource3;
        final ClosedFloatingPointRange closedFloatingPointRange3;
        ComposerImpl composerImplO = composer.o(-202044027);
        int i3 = i | (composerImplO.g(f) ? 4 : 2) | (composerImplO.k(function1) ? 32 : 16) | (composerImplO.I(modifier) ? 256 : 128) | 1780736 | (composerImplO.I(sliderColors) ? 8388608 : 4194304) | 100663296;
        if ((38347923 & i3) == 38347922 && composerImplO.r()) {
            composerImplO.v();
            z3 = z;
            closedFloatingPointRange3 = closedFloatingPointRange;
            mutableInteractionSource3 = mutableInteractionSource;
        } else {
            composerImplO.n0();
            if ((i & 1) == 0 || composerImplO.Z()) {
                ClosedFloatingPointRange closedFloatingPointRangeG = RangesKt.g(0.0f, 1.0f);
                i2 = i3 & (-57345);
                composerImplO.e(-1537043243);
                Object objF = composerImplO.f();
                if (objF == Composer.Companion.a) {
                    objF = InteractionSourceKt.a();
                    composerImplO.C(objF);
                }
                composerImplO.T(false);
                z2 = true;
                closedFloatingPointRange2 = closedFloatingPointRangeG;
                mutableInteractionSource2 = (MutableInteractionSource) objF;
            } else {
                composerImplO.v();
                i2 = i3 & (-57345);
                z2 = z;
                closedFloatingPointRange2 = closedFloatingPointRange;
                mutableInteractionSource2 = mutableInteractionSource;
            }
            composerImplO.U();
            b(f, function1, modifier, z2, sliderColors, mutableInteractionSource2, ComposableLambdaKt.b(composerImplO, 308249025, new Function3<SliderState, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderKt$Slider$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object g(Object obj, Object obj2, Object obj3) {
                    Composer composer2 = (Composer) obj2;
                    if ((((Number) obj3).intValue() & 17) == 16 && composer2.r()) {
                        composer2.v();
                    } else {
                        SliderDefaults.a.a(mutableInteractionSource2, null, sliderColors, z2, 0L, composer2, 196608);
                    }
                    return Unit.a;
                }
            }), ComposableLambdaKt.b(composerImplO, -1843234110, new Function3<SliderState, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderKt$Slider$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object g(Object obj, Object obj2, Object obj3) {
                    SliderState sliderState = (SliderState) obj;
                    Composer composer2 = (Composer) obj2;
                    int iIntValue = ((Number) obj3).intValue();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= composer2.I(sliderState) ? 4 : 2;
                    }
                    if ((iIntValue & 19) == 18 && composer2.r()) {
                        composer2.v();
                    } else {
                        SliderDefaults.a.c(sliderState, null, sliderColors, z2, composer2, (iIntValue & 14) | 24576);
                    }
                    return Unit.a;
                }
            }), closedFloatingPointRange2, composerImplO, ((i2 >> 6) & 458752) | 905969664 | (i2 & 14) | (i2 & 112) | (i2 & 896) | 27648 | 14155776, 0);
            z3 = z2;
            mutableInteractionSource3 = mutableInteractionSource2;
            closedFloatingPointRange3 = closedFloatingPointRange2;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>(f, function1, modifier, z3, closedFloatingPointRange3, sliderColors, mutableInteractionSource3, i) { // from class: androidx.compose.material3.SliderKt$Slider$4
                public final /* synthetic */ float g;
                public final /* synthetic */ Function1 h;
                public final /* synthetic */ Modifier i;
                public final /* synthetic */ boolean j;
                public final /* synthetic */ ClosedFloatingPointRange k;
                public final /* synthetic */ SliderColors l;
                public final /* synthetic */ MutableInteractionSource m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(1);
                    SliderKt.c(this.g, this.h, this.i, this.j, this.k, this.l, this.m, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }

    public static final void d(final SliderState sliderState, final Modifier modifier, final boolean z, SliderColors sliderColors, final MutableInteractionSource mutableInteractionSource, final ComposableLambdaImpl composableLambdaImpl, final ComposableLambdaImpl composableLambdaImpl2, Composer composer, final int i) {
        int i2;
        SliderColors sliderColorsE;
        int i3;
        final SliderColors sliderColors2;
        ComposerImpl composerImplO = composer.o(-1303883986);
        if ((i & 6) == 0) {
            i2 = (composerImplO.I(sliderState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImplO.I(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImplO.c(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImplO.I(mutableInteractionSource) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImplO.k(composableLambdaImpl) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerImplO.k(composableLambdaImpl2) ? 1048576 : 524288;
        }
        if ((599187 & i2) == 599186 && composerImplO.r()) {
            composerImplO.v();
            sliderColors2 = sliderColors;
        } else {
            composerImplO.n0();
            if ((i & 1) == 0 || composerImplO.Z()) {
                sliderColorsE = SliderDefaults.e(composerImplO);
                i3 = i2 & (-7169);
            } else {
                composerImplO.v();
                i3 = i2 & (-7169);
                sliderColorsE = sliderColors;
            }
            composerImplO.U();
            int i4 = i3 >> 3;
            e(modifier, sliderState, z, mutableInteractionSource, composableLambdaImpl, composableLambdaImpl2, composerImplO, (i3 & 896) | (i4 & 14) | ((i3 << 3) & 112) | (i4 & 7168) | (57344 & i4) | (i4 & 458752));
            sliderColors2 = sliderColorsE;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderKt$Slider$13
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    SliderKt.d(sliderState, modifier, z, sliderColors2, mutableInteractionSource, composableLambdaImpl, composableLambdaImpl2, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void e(final Modifier modifier, final SliderState sliderState, boolean z, MutableInteractionSource mutableInteractionSource, ComposableLambdaImpl composableLambdaImpl, ComposableLambdaImpl composableLambdaImpl2, Composer composer, final int i) {
        int i2;
        Continuation continuation;
        Modifier suspendPointerInputElement;
        MutableInteractionSource mutableInteractionSource2;
        final boolean z2;
        ComposableLambdaImpl composableLambdaImpl3;
        ComposableLambdaImpl composableLambdaImpl4;
        ComposerImpl composerImpl;
        ComposableLambdaImpl composableLambdaImpl5 = composableLambdaImpl2;
        ComposerImpl composerImplO = composer.o(1390990089);
        if ((i & 6) == 0) {
            i2 = (composerImplO.I(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImplO.I(sliderState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImplO.c(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImplO.I(mutableInteractionSource) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImplO.k(composableLambdaImpl) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImplO.k(composableLambdaImpl5) ? 131072 : 65536;
        }
        int i3 = i2;
        if ((i3 & 74899) == 74898 && composerImplO.r()) {
            composerImplO.v();
            z2 = z;
            mutableInteractionSource2 = mutableInteractionSource;
            composerImpl = composerImplO;
            composableLambdaImpl4 = composableLambdaImpl;
            composableLambdaImpl3 = composableLambdaImpl5;
        } else {
            sliderState.f = composerImplO.w(CompositionLocalsKt.k) == LayoutDirection.g;
            Modifier.Companion companion = Modifier.Companion.f;
            if (z) {
                SliderKt$sliderTapModifier$1 sliderKt$sliderTapModifier$1 = new SliderKt$sliderTapModifier$1(sliderState, null);
                PointerEvent pointerEvent = SuspendingPointerInputFilterKt.a;
                continuation = null;
                suspendPointerInputElement = new SuspendPointerInputElement(sliderState, mutableInteractionSource, null, sliderKt$sliderTapModifier$1, 4);
            } else {
                continuation = null;
                suspendPointerInputElement = companion;
            }
            boolean z3 = sliderState.f;
            boolean zBooleanValue = ((Boolean) sliderState.h.getF()).booleanValue();
            composerImplO.e(1114013180);
            int i4 = i3 & 112;
            boolean z4 = i4 == 32;
            Object objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (z4 || objF == composer$Companion$Empty$1) {
                objF = new SliderKt$SliderImpl$drag$1$1(sliderState, continuation);
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            mutableInteractionSource2 = mutableInteractionSource;
            z2 = z;
            ComposerImpl composerImpl2 = composerImplO;
            Modifier modifierC = DraggableKt.c(companion, sliderState, Orientation.g, z2, mutableInteractionSource2, zBooleanValue, (Function3) objF, z3, 32);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = InteractiveComponentSizeKt.a;
            Modifier modifierB = SemanticsModifierKt.b(SizeKt.i(modifier.K(MinimumInteractiveModifier.f)), false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.SliderKt$sliderSemantics$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                    if (!z2) {
                        SemanticsPropertiesKt.e(semanticsPropertyReceiver);
                    }
                    final SliderState sliderState2 = sliderState;
                    SemanticsPropertiesKt.o(semanticsPropertyReceiver, new Function1<Float, Boolean>() { // from class: androidx.compose.material3.SliderKt$sliderSemantics$1.1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj2) {
                            boolean z5;
                            float fFloatValue = ((Number) obj2).floatValue();
                            SliderState sliderState3 = sliderState2;
                            ClosedFloatingPointRange closedFloatingPointRange = sliderState3.a;
                            float fB = RangesKt.b(fFloatValue, ((Number) closedFloatingPointRange.b()).floatValue(), ((Number) closedFloatingPointRange.c()).floatValue());
                            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = sliderState3.b;
                            if (fB == parcelableSnapshotMutableFloatState.d()) {
                                z5 = false;
                            } else {
                                if (fB != parcelableSnapshotMutableFloatState.d()) {
                                    Function1 function1 = sliderState3.c;
                                    if (function1 != null) {
                                        function1.i(Float.valueOf(fB));
                                    } else {
                                        sliderState3.d(fB);
                                    }
                                }
                                z5 = true;
                            }
                            return Boolean.valueOf(z5);
                        }
                    });
                    return Unit.a;
                }
            });
            float fD = sliderState.b.d();
            ClosedFloatingPointRange closedFloatingPointRange = sliderState.a;
            Modifier modifierK = FocusableKt.a(mutableInteractionSource2, ProgressSemanticsKt.b(modifierB, fD, RangesKt.g(((Number) closedFloatingPointRange.b()).floatValue(), ((Number) closedFloatingPointRange.c()).floatValue()), 0), z2).K(suspendPointerInputElement).K(modifierC);
            composerImpl2.e(1114013973);
            boolean z5 = i4 == 32;
            Object objF2 = composerImpl2.f();
            if (z5 || objF2 == composer$Companion$Empty$1) {
                objF2 = new MeasurePolicy() { // from class: androidx.compose.material3.SliderKt$SliderImpl$2$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final MeasureResult a(MeasureScope measureScope, List list, long j) {
                        int size = list.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            Measurable measurable = (Measurable) list.get(i5);
                            if (LayoutIdKt.a(measurable) == SliderComponents.f) {
                                final Placeable placeableV = measurable.v(j);
                                int size2 = list.size();
                                for (int i6 = 0; i6 < size2; i6++) {
                                    Measurable measurable2 = (Measurable) list.get(i6);
                                    if (LayoutIdKt.a(measurable2) == SliderComponents.g) {
                                        final Placeable placeableV2 = measurable2.v(Constraints.b(ConstraintsKt.i(-placeableV.f, 0, 2, j), 0, 0, 0, 0, 11));
                                        int i7 = placeableV.f + placeableV2.f;
                                        int iMax = Math.max(placeableV2.g, placeableV.g);
                                        float f = placeableV.f;
                                        SliderState sliderState2 = sliderState;
                                        sliderState2.g.l(f);
                                        sliderState2.e.m(i7);
                                        final int i8 = placeableV.f / 2;
                                        final int iB = MathKt.b(sliderState2.c() * placeableV2.f);
                                        final int i9 = (iMax - placeableV2.g) / 2;
                                        final int i10 = (iMax - placeableV.g) / 2;
                                        return measureScope.V(i7, iMax, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.SliderKt$SliderImpl$2$1.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object i(Object obj) {
                                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                                                Placeable.PlacementScope.g(placementScope, placeableV2, i8, i9);
                                                Placeable.PlacementScope.g(placementScope, placeableV, iB, i10);
                                                return Unit.a;
                                            }
                                        });
                                    }
                                }
                                j.z("Collection contains no element matching the predicate.");
                                return null;
                            }
                        }
                        j.z("Collection contains no element matching the predicate.");
                        return null;
                    }
                };
                composerImpl2.C(objF2);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objF2;
            composerImpl2.T(false);
            composerImpl2.e(-1323940314);
            int i5 = composerImpl2.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImpl2.O();
            ComposeUiNode.b.getClass();
            Function0 function0 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierK);
            composerImpl2.q();
            if (composerImpl2.O) {
                composerImpl2.t(function0);
            } else {
                composerImpl2.A();
            }
            Function2 function2 = ComposeUiNode.Companion.g;
            Updater.a(composerImpl2, measurePolicy, function2);
            Function2 function3 = ComposeUiNode.Companion.f;
            Updater.a(composerImpl2, persistentCompositionLocalMapO, function3);
            Function2 function4 = ComposeUiNode.Companion.j;
            if (composerImpl2.O || !Intrinsics.a(composerImpl2.f(), Integer.valueOf(i5))) {
                l.v(i5, composerImpl2, i5, function4);
            }
            l.y(composerImpl2, composableLambdaImplC, composerImpl2, 0, 2058660585);
            Modifier modifierB2 = LayoutIdKt.b(companion, SliderComponents.f);
            composerImpl2.e(733328855);
            BiasAlignment biasAlignment = Alignment.Companion.a;
            MeasurePolicy measurePolicyC = BoxKt.c(biasAlignment, false, composerImpl2);
            composerImpl2.e(-1323940314);
            int i6 = composerImpl2.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO2 = composerImpl2.O();
            ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(modifierB2);
            composerImpl2.q();
            if (composerImpl2.O) {
                composerImpl2.t(function0);
            } else {
                composerImpl2.A();
            }
            Updater.a(composerImpl2, measurePolicyC, function2);
            Updater.a(composerImpl2, persistentCompositionLocalMapO2, function3);
            if (composerImpl2.O || !Intrinsics.a(composerImpl2.f(), Integer.valueOf(i6))) {
                l.v(i6, composerImpl2, i6, function4);
            }
            l.y(composerImpl2, composableLambdaImplC2, composerImpl2, 0, 2058660585);
            int i7 = (i3 >> 3) & 14;
            ComposableLambdaImpl composableLambdaImpl6 = composableLambdaImpl;
            composableLambdaImpl6.g(sliderState, composerImpl2, Integer.valueOf(((i3 >> 9) & 112) | i7));
            composerImpl2.T(false);
            composerImpl2.T(true);
            composerImpl2.T(false);
            composerImpl2.T(false);
            Modifier modifierB3 = LayoutIdKt.b(companion, SliderComponents.g);
            composerImpl2.e(733328855);
            MeasurePolicy measurePolicyC2 = BoxKt.c(biasAlignment, false, composerImpl2);
            composerImpl2.e(-1323940314);
            int i8 = composerImpl2.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO3 = composerImpl2.O();
            ComposableLambdaImpl composableLambdaImplC3 = LayoutKt.c(modifierB3);
            composerImpl2.q();
            if (composerImpl2.O) {
                composerImpl2.t(function0);
            } else {
                composerImpl2.A();
            }
            Updater.a(composerImpl2, measurePolicyC2, function2);
            Updater.a(composerImpl2, persistentCompositionLocalMapO3, function3);
            if (composerImpl2.O || !Intrinsics.a(composerImpl2.f(), Integer.valueOf(i8))) {
                l.v(i8, composerImpl2, i8, function4);
            }
            l.y(composerImpl2, composableLambdaImplC3, composerImpl2, 0, 2058660585);
            ComposableLambdaImpl composableLambdaImpl7 = composableLambdaImpl2;
            composableLambdaImpl7.g(sliderState, composerImpl2, Integer.valueOf(i7 | ((i3 >> 12) & 112)));
            composerImpl2.T(false);
            l.z(composerImpl2, true, false, false, false);
            composerImpl2.T(true);
            composerImpl2.T(false);
            composerImpl = composerImpl2;
            composableLambdaImpl4 = composableLambdaImpl6;
            composableLambdaImpl3 = composableLambdaImpl7;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            final boolean z6 = z2;
            final MutableInteractionSource mutableInteractionSource3 = mutableInteractionSource2;
            final ComposableLambdaImpl composableLambdaImpl8 = composableLambdaImpl4;
            final ComposableLambdaImpl composableLambdaImpl9 = composableLambdaImpl3;
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderKt$SliderImpl$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    SliderKt.e(modifier, sliderState, z6, mutableInteractionSource3, composableLambdaImpl8, composableLambdaImpl9, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final long f(float f, float f2) {
        if ((Float.isNaN(f) && Float.isNaN(f2)) || f <= f2) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
            int i = SliderRange.b;
            return jFloatToRawIntBits;
        }
        throw new IllegalArgumentException(("start(" + f + ") must be <= endInclusive(" + f2 + ')').toString());
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Serializable g(AwaitPointerEventScope awaitPointerEventScope, long j, int i, BaseContinuationImpl baseContinuationImpl) {
        SliderKt$awaitSlop$1 sliderKt$awaitSlop$1;
        Ref.FloatRef floatRef;
        if (baseContinuationImpl instanceof SliderKt$awaitSlop$1) {
            sliderKt$awaitSlop$1 = (SliderKt$awaitSlop$1) baseContinuationImpl;
            int i2 = sliderKt$awaitSlop$1.k;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sliderKt$awaitSlop$1.k = i2 - Integer.MIN_VALUE;
            } else {
                sliderKt$awaitSlop$1 = new SliderKt$awaitSlop$1(baseContinuationImpl);
            }
        } else {
            sliderKt$awaitSlop$1 = new SliderKt$awaitSlop$1(baseContinuationImpl);
        }
        SliderKt$awaitSlop$1 sliderKt$awaitSlop$2 = sliderKt$awaitSlop$1;
        Object obj = sliderKt$awaitSlop$2.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = sliderKt$awaitSlop$2.k;
        if (i3 == 0) {
            ResultKt.b(obj);
            final Ref.FloatRef floatRef2 = new Ref.FloatRef();
            Function2<PointerInputChange, Float, Unit> function2 = new Function2<PointerInputChange, Float, Unit>() { // from class: androidx.compose.material3.SliderKt$awaitSlop$postPointerSlop$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    float fFloatValue = ((Number) obj3).floatValue();
                    ((PointerInputChange) obj2).a();
                    floatRef2.f = fFloatValue;
                    return Unit.a;
                }
            };
            sliderKt$awaitSlop$2.i = floatRef2;
            sliderKt$awaitSlop$2.k = 1;
            Object objA = DragGestureDetectorCopyKt.a(awaitPointerEventScope, j, i, function2, sliderKt$awaitSlop$2);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = objA;
            floatRef = floatRef2;
        } else {
            if (i3 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            floatRef = sliderKt$awaitSlop$2.i;
            ResultKt.b(obj);
        }
        PointerInputChange pointerInputChange = (PointerInputChange) obj;
        if (pointerInputChange != null) {
            return new Pair(pointerInputChange, new Float(floatRef.f));
        }
        return null;
    }

    public static final float h(float f, float f2, float f3, float[] fArr) {
        Float fValueOf;
        if (fArr.length == 0) {
            fValueOf = null;
        } else {
            float f4 = fArr[0];
            int length = fArr.length - 1;
            if (length == 0) {
                fValueOf = Float.valueOf(f4);
            } else {
                float fAbs = Math.abs(MathHelpersKt.a(f2, f3, f4) - f);
                IntProgressionIterator it = new IntRange(1, length, 1).iterator();
                while (it.h) {
                    float f5 = fArr[it.nextInt()];
                    float fAbs2 = Math.abs(MathHelpersKt.a(f2, f3, f5) - f);
                    if (Float.compare(fAbs, fAbs2) > 0) {
                        f4 = f5;
                        fAbs = fAbs2;
                    }
                }
                fValueOf = Float.valueOf(f4);
            }
        }
        return fValueOf != null ? MathHelpersKt.a(f2, f3, fValueOf.floatValue()) : f;
    }

    public static final float i(float f, float f2, float f3) {
        float f4 = f2 - f;
        return RangesKt.b(f4 == 0.0f ? 0.0f : (f3 - f) / f4, 0.0f, 1.0f);
    }

    public static final float j(float f, float f2, float f3, float f4, float f5) {
        return MathHelpersKt.a(f4, f5, i(f, f2, f3));
    }
}
