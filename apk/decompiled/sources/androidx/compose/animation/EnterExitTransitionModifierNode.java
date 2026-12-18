package androidx.compose.animation;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.State;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.t5;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/animation/EnterExitTransitionModifierNode;", "Landroidx/compose/animation/LayoutModifierNodeWithPassThroughIntrinsics;", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class EnterExitTransitionModifierNode extends LayoutModifierNodeWithPassThroughIntrinsics {
    public Alignment A;
    public final Function1 B;
    public final Function1 C;
    public Transition s;
    public Transition.DeferredAnimation t;
    public Transition.DeferredAnimation u;
    public Transition.DeferredAnimation v;
    public EnterTransition w;
    public ExitTransition x;
    public t5 y;
    public long z = AnimationModifierKt.a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[EnterExitState.values().length];
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[0] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public EnterExitTransitionModifierNode(Transition transition, Transition.DeferredAnimation deferredAnimation, Transition.DeferredAnimation deferredAnimation2, Transition.DeferredAnimation deferredAnimation3, EnterTransition enterTransition, ExitTransition exitTransition, t5 t5Var) {
        this.s = transition;
        this.t = deferredAnimation;
        this.u = deferredAnimation2;
        this.v = deferredAnimation3;
        this.w = enterTransition;
        this.x = exitTransition;
        this.y = t5Var;
        ConstraintsKt.b(0, 0, 15);
        this.B = new Function1<Transition.Segment<EnterExitState>, FiniteAnimationSpec<IntSize>>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$sizeTransitionSpec$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                Transition.Segment segment = (Transition.Segment) obj;
                EnterExitState enterExitState = EnterExitState.f;
                EnterExitState enterExitState2 = EnterExitState.g;
                boolean zC = segment.c(enterExitState, enterExitState2);
                Object obj2 = null;
                EnterExitTransitionModifierNode enterExitTransitionModifierNode = this.g;
                if (zC) {
                    ChangeSize changeSize = enterExitTransitionModifierNode.w.getB().c;
                    if (changeSize != null) {
                        obj2 = changeSize.c;
                    }
                } else if (segment.c(enterExitState2, EnterExitState.h)) {
                    ChangeSize changeSize2 = enterExitTransitionModifierNode.x.getC().c;
                    if (changeSize2 != null) {
                        obj2 = changeSize2.c;
                    }
                } else {
                    obj2 = EnterExitTransitionKt.d;
                }
                return obj2 == null ? EnterExitTransitionKt.d : obj2;
            }
        };
        this.C = new Function1<Transition.Segment<EnterExitState>, FiniteAnimationSpec<IntOffset>>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$slideSpec$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                Transition.Segment segment = (Transition.Segment) obj;
                EnterExitState enterExitState = EnterExitState.f;
                EnterExitState enterExitState2 = EnterExitState.g;
                boolean zC = segment.c(enterExitState, enterExitState2);
                EnterExitTransitionModifierNode enterExitTransitionModifierNode = this.g;
                if (zC) {
                    Slide slide = enterExitTransitionModifierNode.w.getB().b;
                    return slide != null ? slide.b : EnterExitTransitionKt.c;
                }
                if (!segment.c(enterExitState2, EnterExitState.h)) {
                    return EnterExitTransitionKt.c;
                }
                Slide slide2 = enterExitTransitionModifierNode.x.getC().b;
                return slide2 != null ? slide2.b : EnterExitTransitionKt.c;
            }
        };
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void G1() {
        this.z = AnimationModifierKt.a;
    }

    public final Alignment N1() {
        if (this.s.b().c(EnterExitState.f, EnterExitState.g)) {
            ChangeSize changeSize = this.w.getB().c;
            if (changeSize != null) {
                return changeSize.a;
            }
            ChangeSize changeSize2 = this.x.getC().c;
            if (changeSize2 != null) {
                return changeSize2.a;
            }
            return null;
        }
        ChangeSize changeSize3 = this.x.getC().c;
        if (changeSize3 != null) {
            return changeSize3.a;
        }
        ChangeSize changeSize4 = this.w.getB().c;
        if (changeSize4 != null) {
            return changeSize4.a;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b5  */
    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult v(MeasureScope measureScope, Measurable measurable, long j) {
        final TransformOrigin transformOrigin;
        final Transition.DeferredAnimation.DeferredAnimationData deferredAnimationDataA;
        long j2;
        long j3;
        long jA;
        Transition.DeferredAnimation.DeferredAnimationData deferredAnimationDataA2 = null;
        if (this.s.a.a() == this.s.c.getF()) {
            this.A = null;
        } else if (this.A == null) {
            Alignment alignmentN1 = N1();
            if (alignmentN1 == null) {
                alignmentN1 = Alignment.Companion.a;
            }
            this.A = alignmentN1;
        }
        if (measureScope.D0()) {
            final Placeable placeableV = measurable.v(j);
            long jA2 = IntSizeKt.a(placeableV.f, placeableV.g);
            this.z = jA2;
            return measureScope.V((int) (jA2 >> 32), (int) (jA2 & 4294967295L), EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    Placeable.PlacementScope.d((Placeable.PlacementScope) obj, placeableV, 0, 0);
                    return Unit.a;
                }
            });
        }
        t5 t5Var = this.y;
        Transition.DeferredAnimation deferredAnimation = t5Var.a;
        Transition.DeferredAnimation deferredAnimation2 = t5Var.b;
        Transition transition = t5Var.c;
        final EnterTransition enterTransition = t5Var.d;
        final ExitTransition exitTransition = t5Var.e;
        Transition.DeferredAnimation deferredAnimation3 = t5Var.f;
        TwoWayConverter twoWayConverter = EnterExitTransitionKt.a;
        final Transition.DeferredAnimation.DeferredAnimationData deferredAnimationDataA3 = deferredAnimation != null ? deferredAnimation.a(new Function1<Transition.Segment<EnterExitState>, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$alpha$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                FiniteAnimationSpec finiteAnimationSpec;
                FiniteAnimationSpec finiteAnimationSpec2;
                Transition.Segment segment = (Transition.Segment) obj;
                EnterExitState enterExitState = EnterExitState.f;
                EnterExitState enterExitState2 = EnterExitState.g;
                if (segment.c(enterExitState, enterExitState2)) {
                    Fade fade = enterTransition.getB().a;
                    return (fade == null || (finiteAnimationSpec2 = fade.b) == null) ? EnterExitTransitionKt.b : finiteAnimationSpec2;
                }
                if (!segment.c(enterExitState2, EnterExitState.h)) {
                    return EnterExitTransitionKt.b;
                }
                Fade fade2 = exitTransition.getC().a;
                return (fade2 == null || (finiteAnimationSpec = fade2.b) == null) ? EnterExitTransitionKt.b : finiteAnimationSpec;
            }
        }, new Function1<EnterExitState, Float>() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$alpha$2

            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
            @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
            public /* synthetic */ class WhenMappings {
                static {
                    int[] iArr = new int[EnterExitState.values().length];
                    try {
                        iArr[1] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[0] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[2] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int iOrdinal = ((EnterExitState) obj).ordinal();
                float f = 1.0f;
                if (iOrdinal == 0) {
                    Fade fade = enterTransition.getB().a;
                    if (fade != null) {
                        f = fade.a;
                    }
                } else if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        y5.d();
                        return null;
                    }
                    Fade fade2 = exitTransition.getC().a;
                    if (fade2 != null) {
                        f = fade2.a;
                    }
                }
                return Float.valueOf(f);
            }
        }) : null;
        final Transition.DeferredAnimation.DeferredAnimationData deferredAnimationDataA4 = deferredAnimation2 != null ? deferredAnimation2.a(new Function1<Transition.Segment<EnterExitState>, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$scale$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                Transition.Segment segment = (Transition.Segment) obj;
                EnterExitState enterExitState = EnterExitState.f;
                EnterExitState enterExitState2 = EnterExitState.g;
                if (segment.c(enterExitState, enterExitState2)) {
                    Scale scale = enterTransition.getB().d;
                    return scale != null ? scale.c : EnterExitTransitionKt.b;
                }
                if (!segment.c(enterExitState2, EnterExitState.h)) {
                    return EnterExitTransitionKt.b;
                }
                Scale scale2 = exitTransition.getC().d;
                return scale2 != null ? scale2.c : EnterExitTransitionKt.b;
            }
        }, new Function1<EnterExitState, Float>() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$scale$2

            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
            @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
            public /* synthetic */ class WhenMappings {
                static {
                    int[] iArr = new int[EnterExitState.values().length];
                    try {
                        iArr[1] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[0] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[2] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int iOrdinal = ((EnterExitState) obj).ordinal();
                float f = 1.0f;
                if (iOrdinal == 0) {
                    Scale scale = enterTransition.getB().d;
                    if (scale != null) {
                        f = scale.a;
                    }
                } else if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        y5.d();
                        return null;
                    }
                    Scale scale2 = exitTransition.getC().d;
                    if (scale2 != null) {
                        f = scale2.a;
                    }
                }
                return Float.valueOf(f);
            }
        }) : null;
        if (transition.a.a() == EnterExitState.f) {
            Scale scale = enterTransition.getB().d;
            if (scale != null) {
                transformOrigin = new TransformOrigin(scale.b);
            } else {
                Scale scale2 = exitTransition.getC().d;
                if (scale2 != null) {
                    transformOrigin = new TransformOrigin(scale2.b);
                } else {
                    transformOrigin = null;
                }
            }
        } else {
            Scale scale3 = exitTransition.getC().d;
            if (scale3 != null) {
                transformOrigin = new TransformOrigin(scale3.b);
            } else {
                Scale scale4 = enterTransition.getB().d;
                if (scale4 != null) {
                    transformOrigin = new TransformOrigin(scale4.b);
                } else {
                    transformOrigin = null;
                }
            }
        }
        if (deferredAnimation3 != null) {
            deferredAnimationDataA = deferredAnimation3.a(EnterExitTransitionKt$createGraphicsLayerBlock$1$transformOrigin$1.g, new Function1<EnterExitState, TransformOrigin>() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$transformOrigin$2

                /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                public /* synthetic */ class WhenMappings {
                    static {
                        int[] iArr = new int[EnterExitState.values().length];
                        try {
                            iArr[1] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[0] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[2] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    int iOrdinal = ((EnterExitState) obj).ordinal();
                    TransformOrigin transformOrigin2 = null;
                    EnterTransition enterTransition2 = enterTransition;
                    ExitTransition exitTransition2 = exitTransition;
                    if (iOrdinal == 0) {
                        Scale scale5 = enterTransition2.getB().d;
                        if (scale5 != null) {
                            transformOrigin2 = new TransformOrigin(scale5.b);
                        } else {
                            Scale scale6 = exitTransition2.getC().d;
                            if (scale6 != null) {
                                transformOrigin2 = new TransformOrigin(scale6.b);
                            }
                        }
                    } else if (iOrdinal == 1) {
                        transformOrigin2 = transformOrigin;
                    } else {
                        if (iOrdinal != 2) {
                            y5.d();
                            return null;
                        }
                        Scale scale7 = exitTransition2.getC().d;
                        if (scale7 != null) {
                            transformOrigin2 = new TransformOrigin(scale7.b);
                        } else {
                            Scale scale8 = enterTransition2.getB().d;
                            if (scale8 != null) {
                                transformOrigin2 = new TransformOrigin(scale8.b);
                            }
                        }
                    }
                    return new TransformOrigin(transformOrigin2 != null ? transformOrigin2.a : TransformOrigin.b);
                }
            });
        } else {
            deferredAnimationDataA = null;
        }
        final Function1<GraphicsLayerScope, Unit> function1 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$block$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                GraphicsLayerScope graphicsLayerScope = (GraphicsLayerScope) obj;
                State state = deferredAnimationDataA3;
                graphicsLayerScope.q(state != null ? ((Number) state.getF()).floatValue() : 1.0f);
                State state2 = deferredAnimationDataA4;
                graphicsLayerScope.R0(state2 != null ? ((Number) state2.getF()).floatValue() : 1.0f);
                graphicsLayerScope.d0(state2 != null ? ((Number) state2.getF()).floatValue() : 1.0f);
                State state3 = deferredAnimationDataA;
                graphicsLayerScope.c1(state3 != null ? ((TransformOrigin) state3.getF()).a : TransformOrigin.b);
                return Unit.a;
            }
        };
        final Placeable placeableV2 = measurable.v(j);
        long jA3 = IntSizeKt.a(placeableV2.f, placeableV2.g);
        final long j4 = !IntSize.a(this.z, AnimationModifierKt.a) ? this.z : jA3;
        Transition.DeferredAnimation deferredAnimation4 = this.t;
        if (deferredAnimation4 != null) {
            deferredAnimationDataA2 = deferredAnimation4.a(this.B, new Function1<EnterExitState, IntSize>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$animSize$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    int iOrdinal = ((EnterExitState) obj).ordinal();
                    EnterExitTransitionModifierNode enterExitTransitionModifierNode = this.g;
                    long j5 = j4;
                    if (iOrdinal == 0) {
                        ChangeSize changeSize = enterExitTransitionModifierNode.w.getB().c;
                        if (changeSize != null) {
                            j5 = ((IntSize) changeSize.b.i(new IntSize(j5))).a;
                        }
                    } else if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            y5.d();
                            return null;
                        }
                        ChangeSize changeSize2 = enterExitTransitionModifierNode.x.getC().c;
                        if (changeSize2 != null) {
                            j5 = ((IntSize) changeSize2.b.i(new IntSize(j5))).a;
                        }
                    }
                    return new IntSize(j5);
                }
            });
        }
        if (deferredAnimationDataA2 != null) {
            jA3 = ((IntSize) deferredAnimationDataA2.getF()).a;
        }
        long jC = ConstraintsKt.c(j, jA3);
        Transition.DeferredAnimation deferredAnimation5 = this.u;
        if (deferredAnimation5 != null) {
            j2 = ((IntOffset) deferredAnimation5.a(EnterExitTransitionModifierNode$measure$offsetDelta$1.g, new Function1<EnterExitState, IntOffset>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$offsetDelta$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    int iOrdinal;
                    long jA4;
                    EnterExitState enterExitState = (EnterExitState) obj;
                    EnterExitTransitionModifierNode enterExitTransitionModifierNode = this.g;
                    if (enterExitTransitionModifierNode.A == null || enterExitTransitionModifierNode.N1() == null || Intrinsics.a(enterExitTransitionModifierNode.A, enterExitTransitionModifierNode.N1()) || (iOrdinal = enterExitState.ordinal()) == 0 || iOrdinal == 1) {
                        jA4 = IntOffset.b;
                    } else {
                        if (iOrdinal != 2) {
                            y5.d();
                            return null;
                        }
                        ChangeSize changeSize = enterExitTransitionModifierNode.x.getC().c;
                        if (changeSize != null) {
                            Function1 function2 = changeSize.b;
                            long j5 = j4;
                            long j6 = ((IntSize) function2.i(new IntSize(j5))).a;
                            Alignment alignmentN2 = enterExitTransitionModifierNode.N1();
                            alignmentN2.getClass();
                            LayoutDirection layoutDirection = LayoutDirection.f;
                            long jA5 = ((BiasAlignment) alignmentN2).a(j5, j6, layoutDirection);
                            Alignment alignment = enterExitTransitionModifierNode.A;
                            alignment.getClass();
                            long jA6 = alignment.a(j5, j6, layoutDirection);
                            int i = IntOffset.c;
                            jA4 = IntOffsetKt.a(((int) (jA5 >> 32)) - ((int) (jA6 >> 32)), ((int) (jA5 & 4294967295L)) - ((int) (jA6 & 4294967295L)));
                        } else {
                            jA4 = IntOffset.b;
                        }
                    }
                    return new IntOffset(jA4);
                }
            }).getF()).a;
        } else {
            j2 = IntOffset.b;
        }
        final long j5 = j2;
        Transition.DeferredAnimation deferredAnimation6 = this.v;
        if (deferredAnimation6 != null) {
            j3 = ((IntOffset) deferredAnimation6.a(this.C, new Function1<EnterExitState, IntOffset>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$slideOffset$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    EnterExitState enterExitState = (EnterExitState) obj;
                    EnterExitTransitionModifierNode enterExitTransitionModifierNode = this.g;
                    Slide slide = enterExitTransitionModifierNode.w.getB().b;
                    long j6 = j4;
                    long j7 = slide != null ? ((IntOffset) slide.a.i(new IntSize(j6))).a : IntOffset.b;
                    Slide slide2 = enterExitTransitionModifierNode.x.getC().b;
                    long j8 = slide2 != null ? ((IntOffset) slide2.a.i(new IntSize(j6))).a : IntOffset.b;
                    int iOrdinal = enterExitState.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1) {
                            j7 = IntOffset.b;
                        } else {
                            if (iOrdinal != 2) {
                                y5.d();
                                return null;
                            }
                            j7 = j8;
                        }
                    }
                    return new IntOffset(j7);
                }
            }).getF()).a;
        } else {
            j3 = IntOffset.b;
        }
        Alignment alignment = this.A;
        if (alignment != null) {
            jA = alignment.a(j4, jC, LayoutDirection.f);
        } else {
            jA = IntOffset.b;
        }
        int i = IntOffset.c;
        final long jA4 = IntOffsetKt.a(((int) (jA >> 32)) + ((int) (j3 >> 32)), ((int) (jA & 4294967295L)) + ((int) (j3 & 4294967295L)));
        return measureScope.V((int) (jC >> 32), (int) (jC & 4294967295L), EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i2 = IntOffset.c;
                long j6 = jA4;
                long j7 = j5;
                ((Placeable.PlacementScope) obj).getClass();
                Placeable.PlacementScope.j(placeableV2, ((int) (j6 >> 32)) + ((int) (j7 >> 32)), ((int) (j6 & 4294967295L)) + ((int) (j7 & 4294967295L)), function1);
                return Unit.a;
            }
        });
    }
}
