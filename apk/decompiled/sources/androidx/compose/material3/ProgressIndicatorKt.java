package androidx.compose.material3;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ProgressSemanticsKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.m5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ProgressIndicatorKt {
    public static final Modifier a = PaddingKt.h(SemanticsModifierKt.b(LayoutModifierKt.a(Modifier.Companion.f, ProgressIndicatorKt$IncreaseSemanticsBounds$1.g), true, ProgressIndicatorKt$IncreaseSemanticsBounds$2.g), 0.0f, 10.0f, 1);
    public static final float b = 240.0f;
    public static final float c = 4.0f;
    public static final float d = 40.0f;
    public static final CubicBezierEasing e = new CubicBezierEasing(0.2f, 0.0f, 0.8f, 1.0f);
    public static final CubicBezierEasing f = new CubicBezierEasing(0.4f, 0.0f, 1.0f, 1.0f);
    public static final CubicBezierEasing g = new CubicBezierEasing(0.0f, 0.0f, 0.65f, 1.0f);
    public static final CubicBezierEasing h = new CubicBezierEasing(0.1f, 0.0f, 0.45f, 1.0f);
    public static final CubicBezierEasing i = new CubicBezierEasing(0.4f, 0.0f, 0.2f, 1.0f);

    /* JADX WARN: Code duplicated, block: B:103:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:107:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0053  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x005e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x006a  */
    /* JADX WARN: Code duplicated, block: B:43:0x006f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0073  */
    /* JADX WARN: Code duplicated, block: B:47:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:56:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x009e  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1 A[PHI: r0 r1 r13
  0x00b1: PHI (r0v29 float) = (r0v11 float), (r0v31 float) binds: [B:74:0x00d1, B:64:0x00ae] A[DONT_GENERATE, DONT_INLINE]
  0x00b1: PHI (r1v13 int) = (r1v5 int), (r1v15 int) binds: [B:74:0x00d1, B:64:0x00ae] A[DONT_GENERATE, DONT_INLINE]
  0x00b1: PHI (r13v8 long) = (r13v3 long), (r13v10 long) binds: [B:74:0x00d1, B:64:0x00ae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00be  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:78:0x0170  */
    /* JADX WARN: Code duplicated, block: B:80:0x0176  */
    /* JADX WARN: Code duplicated, block: B:87:0x019f  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:91:0x01af  */
    /* JADX WARN: Code duplicated, block: B:93:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v3 */
    public static final void a(final Modifier modifier, final long j, float f2, long j2, int i2, Composer composer, final int i3, final int i4) {
        int i5;
        float f3;
        long j3;
        int i6;
        final int i7;
        int i8;
        float f4;
        long j4;
        int i9;
        float f5;
        long j5;
        int i10;
        final Stroke stroke;
        int i11;
        float f6;
        final InfiniteTransition.TransitionAnimationState transitionAnimationStateB;
        final InfiniteTransition.TransitionAnimationState transitionAnimationStateA;
        final InfiniteTransition.TransitionAnimationState transitionAnimationStateA2;
        final InfiniteTransition.TransitionAnimationState transitionAnimationStateA3;
        boolean z;
        boolean z2;
        Object obj;
        final long j6;
        final float f7;
        ?? r14;
        ComposerImpl composerImpl;
        final long j7;
        final float f8;
        ComposerImpl composerImpl2;
        RecomposeScopeImpl recomposeScopeImplV;
        ComposerImpl composerImplO = composer.o(-115871647);
        if ((i3 & 6) == 0) {
            i5 = (composerImplO.I(modifier) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= composerImplO.i(j) ? 32 : 16;
        }
        int i12 = i4 & 4;
        if (i12 == 0) {
            if ((i3 & 384) == 0) {
                f3 = f2;
                i5 |= composerImplO.g(f3) ? 256 : 128;
            }
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    j3 = j2;
                    int i13 = composerImplO.i(j3) ? 2048 : 1024;
                    i5 |= i13;
                } else {
                    j3 = j2;
                }
                i5 |= i13;
            } else {
                j3 = j2;
            }
            i6 = i4 & 16;
            if (i6 != 0) {
                if ((i3 & 24576) == 0) {
                    i7 = i2;
                    if (composerImplO.h(i7)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i5 |= i8;
                }
                if ((i5 & 9363) == 9362 || !composerImplO.r()) {
                    composerImplO.n0();
                    if ((i3 & 1) != 0 || composerImplO.Z()) {
                        if (i12 != 0) {
                            f4 = 4.0f;
                        } else {
                            f4 = f3;
                        }
                        if ((i4 & 8) != 0) {
                            composerImplO.e(-404222247);
                            j4 = Color.f;
                            composerImplO.G();
                            i5 &= -7169;
                        } else {
                            j4 = j3;
                        }
                        float f9 = f4;
                        i9 = i5;
                        f5 = f9;
                        j5 = j4;
                        if (i6 != 0) {
                            i10 = 2;
                        }
                        composerImplO.U();
                        stroke = new Stroke(((Density) composerImplO.w(CompositionLocalsKt.e)).G0(f5), 0.0f, i10, 0, 26);
                        i11 = i9;
                        InfiniteTransition infiniteTransitionC = InfiniteTransitionKt.c(composerImplO);
                        TwoWayConverter twoWayConverter = VectorConvertersKt.b;
                        m5 m5Var = EasingKt.c;
                        f6 = f5;
                        transitionAnimationStateB = InfiniteTransitionKt.b(infiniteTransitionC, 0, 5, twoWayConverter, AnimationSpecKt.a(AnimationSpecKt.d(6660, 0, m5Var, 2), 0L, 6), composerImplO, 16);
                        transitionAnimationStateA = InfiniteTransitionKt.a(infiniteTransitionC, 286.0f, AnimationSpecKt.a(AnimationSpecKt.d(1332, 0, m5Var, 2), 0L, 6), composerImplO);
                        transitionAnimationStateA2 = InfiniteTransitionKt.a(infiniteTransitionC, 290.0f, AnimationSpecKt.a(AnimationSpecKt.b(ProgressIndicatorKt$CircularProgressIndicator$endAngle$1.g), 0L, 6), composerImplO);
                        transitionAnimationStateA3 = InfiniteTransitionKt.a(infiniteTransitionC, 290.0f, AnimationSpecKt.a(AnimationSpecKt.b(ProgressIndicatorKt$CircularProgressIndicator$startAngle$1.g), 0L, 6), composerImplO);
                        Modifier modifierK = SizeKt.k(ProgressSemanticsKt.a(modifier), d);
                        composerImplO.e(821870113);
                        boolean zK = ((((i11 & 7168) ^ 3072) <= 2048 && composerImplO.i(j5)) || (i11 & 3072) == 2048) | composerImplO.k(stroke) | composerImplO.I(transitionAnimationStateB) | composerImplO.I(transitionAnimationStateA2) | composerImplO.I(transitionAnimationStateA3) | composerImplO.I(transitionAnimationStateA);
                        if ((i11 & 896) == 256) {
                            z = true;
                        } else {
                            z = false;
                        }
                        z2 = z | zK | ((((i11 & 112) ^ 48) <= 32 && composerImplO.i(j)) || (i11 & 48) == 32);
                        Object objF = composerImplO.f();
                        if (!z2 || objF == Composer.Companion.a) {
                            long j8 = j5;
                            ComposerImpl composerImpl3 = composerImplO;
                            j6 = j8;
                            f7 = f6;
                            r14 = 0;
                            obj = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj2) {
                                    float f10;
                                    DrawScope drawScope = (DrawScope) obj2;
                                    long j9 = j6;
                                    Stroke stroke2 = stroke;
                                    ProgressIndicatorKt.b(drawScope, 0.0f, 360.0f, j9, stroke2);
                                    float fFloatValue = (((Number) transitionAnimationStateB.getF()).floatValue() * 216.0f) % 360.0f;
                                    float fFloatValue2 = ((Number) transitionAnimationStateA2.getF()).floatValue();
                                    State state = transitionAnimationStateA3;
                                    float fAbs = Math.abs(fFloatValue2 - ((Number) state.getF()).floatValue());
                                    float fFloatValue3 = ((Number) state.getF()).floatValue() + ((Number) transitionAnimationStateA.getF()).floatValue() + (fFloatValue - 90.0f);
                                    if (stroke2.c == 0) {
                                        f10 = 0.0f;
                                    } else {
                                        f10 = ((f7 / (ProgressIndicatorKt.d / 2.0f)) * 57.29578f) / 2.0f;
                                    }
                                    ProgressIndicatorKt.b(drawScope, fFloatValue3 + f10, Math.max(fAbs, 0.1f), j, stroke2);
                                    return Unit.a;
                                }
                            };
                            composerImpl3.C(obj);
                            composerImpl = composerImpl3;
                        } else {
                            obj = objF;
                            f7 = f6;
                            long j9 = j5;
                            composerImpl = composerImplO;
                            j6 = j9;
                            r14 = 0;
                        }
                        composerImpl.T(r14);
                        CanvasKt.a(modifierK, (Function1) obj, composerImpl, r14);
                        j7 = j6;
                        f8 = f7;
                        i7 = i10;
                        composerImpl2 = composerImpl;
                    } else {
                        composerImplO.v();
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                        }
                        i9 = i5;
                        f5 = f3;
                        j5 = j3;
                    }
                    i10 = i7;
                    composerImplO.U();
                    stroke = new Stroke(((Density) composerImplO.w(CompositionLocalsKt.e)).G0(f5), 0.0f, i10, 0, 26);
                    i11 = i9;
                    InfiniteTransition infiniteTransitionC2 = InfiniteTransitionKt.c(composerImplO);
                    TwoWayConverter twoWayConverter2 = VectorConvertersKt.b;
                    m5 m5Var2 = EasingKt.c;
                    f6 = f5;
                    transitionAnimationStateB = InfiniteTransitionKt.b(infiniteTransitionC2, 0, 5, twoWayConverter2, AnimationSpecKt.a(AnimationSpecKt.d(6660, 0, m5Var2, 2), 0L, 6), composerImplO, 16);
                    transitionAnimationStateA = InfiniteTransitionKt.a(infiniteTransitionC2, 286.0f, AnimationSpecKt.a(AnimationSpecKt.d(1332, 0, m5Var2, 2), 0L, 6), composerImplO);
                    transitionAnimationStateA2 = InfiniteTransitionKt.a(infiniteTransitionC2, 290.0f, AnimationSpecKt.a(AnimationSpecKt.b(ProgressIndicatorKt$CircularProgressIndicator$endAngle$1.g), 0L, 6), composerImplO);
                    transitionAnimationStateA3 = InfiniteTransitionKt.a(infiniteTransitionC2, 290.0f, AnimationSpecKt.a(AnimationSpecKt.b(ProgressIndicatorKt$CircularProgressIndicator$startAngle$1.g), 0L, 6), composerImplO);
                    Modifier modifierK2 = SizeKt.k(ProgressSemanticsKt.a(modifier), d);
                    composerImplO.e(821870113);
                    boolean zK2 = ((((i11 & 7168) ^ 3072) <= 2048 && composerImplO.i(j5)) || (i11 & 3072) == 2048) | composerImplO.k(stroke) | composerImplO.I(transitionAnimationStateB) | composerImplO.I(transitionAnimationStateA2) | composerImplO.I(transitionAnimationStateA3) | composerImplO.I(transitionAnimationStateA);
                    if ((i11 & 896) == 256) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = z | zK2 | ((((i11 & 112) ^ 48) <= 32 && composerImplO.i(j)) || (i11 & 48) == 32);
                    Object objF2 = composerImplO.f();
                    if (z2) {
                        long j10 = j5;
                        ComposerImpl composerImpl4 = composerImplO;
                        j6 = j10;
                        f7 = f6;
                        r14 = 0;
                        obj = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj2) {
                                float f10;
                                DrawScope drawScope = (DrawScope) obj2;
                                long j11 = j6;
                                Stroke stroke2 = stroke;
                                ProgressIndicatorKt.b(drawScope, 0.0f, 360.0f, j11, stroke2);
                                float fFloatValue = (((Number) transitionAnimationStateB.getF()).floatValue() * 216.0f) % 360.0f;
                                float fFloatValue2 = ((Number) transitionAnimationStateA2.getF()).floatValue();
                                State state = transitionAnimationStateA3;
                                float fAbs = Math.abs(fFloatValue2 - ((Number) state.getF()).floatValue());
                                float fFloatValue3 = ((Number) state.getF()).floatValue() + ((Number) transitionAnimationStateA.getF()).floatValue() + (fFloatValue - 90.0f);
                                if (stroke2.c == 0) {
                                    f10 = 0.0f;
                                } else {
                                    f10 = ((f7 / (ProgressIndicatorKt.d / 2.0f)) * 57.29578f) / 2.0f;
                                }
                                ProgressIndicatorKt.b(drawScope, fFloatValue3 + f10, Math.max(fAbs, 0.1f), j, stroke2);
                                return Unit.a;
                            }
                        };
                        composerImpl4.C(obj);
                        composerImpl = composerImpl4;
                    } else {
                        long j11 = j5;
                        ComposerImpl composerImpl5 = composerImplO;
                        j6 = j11;
                        f7 = f6;
                        r14 = 0;
                        obj = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj2) {
                                float f10;
                                DrawScope drawScope = (DrawScope) obj2;
                                long j12 = j6;
                                Stroke stroke2 = stroke;
                                ProgressIndicatorKt.b(drawScope, 0.0f, 360.0f, j12, stroke2);
                                float fFloatValue = (((Number) transitionAnimationStateB.getF()).floatValue() * 216.0f) % 360.0f;
                                float fFloatValue2 = ((Number) transitionAnimationStateA2.getF()).floatValue();
                                State state = transitionAnimationStateA3;
                                float fAbs = Math.abs(fFloatValue2 - ((Number) state.getF()).floatValue());
                                float fFloatValue3 = ((Number) state.getF()).floatValue() + ((Number) transitionAnimationStateA.getF()).floatValue() + (fFloatValue - 90.0f);
                                if (stroke2.c == 0) {
                                    f10 = 0.0f;
                                } else {
                                    f10 = ((f7 / (ProgressIndicatorKt.d / 2.0f)) * 57.29578f) / 2.0f;
                                }
                                ProgressIndicatorKt.b(drawScope, fFloatValue3 + f10, Math.max(fAbs, 0.1f), j, stroke2);
                                return Unit.a;
                            }
                        };
                        composerImpl5.C(obj);
                        composerImpl = composerImpl5;
                    }
                    composerImpl.T(r14);
                    CanvasKt.a(modifierK2, (Function1) obj, composerImpl, r14);
                    j7 = j6;
                    f8 = f7;
                    i7 = i10;
                    composerImpl2 = composerImpl;
                } else {
                    composerImplO.v();
                    composerImpl2 = composerImplO;
                    j7 = j3;
                    f8 = f3;
                }
                recomposeScopeImplV = composerImpl2.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            ((Number) obj3).intValue();
                            ProgressIndicatorKt.a(modifier, j, f8, j7, i7, (Composer) obj2, RecomposeScopeImplKt.a(i3 | 1), i4);
                            return Unit.a;
                        }
                    };
                }
            }
            i5 |= 24576;
            i7 = i2;
            if ((i5 & 9363) == 9362) {
                composerImplO.n0();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        f4 = 4.0f;
                    } else {
                        f4 = f3;
                    }
                    if ((i4 & 8) != 0) {
                        composerImplO.e(-404222247);
                        j4 = Color.f;
                        composerImplO.G();
                        i5 &= -7169;
                    } else {
                        j4 = j3;
                    }
                    float f10 = f4;
                    i9 = i5;
                    f5 = f10;
                    j5 = j4;
                    if (i6 != 0) {
                        i10 = 2;
                    } else {
                        i10 = i7;
                    }
                } else {
                    if (i12 != 0) {
                        f4 = 4.0f;
                    } else {
                        f4 = f3;
                    }
                    if ((i4 & 8) != 0) {
                        composerImplO.e(-404222247);
                        j4 = Color.f;
                        composerImplO.G();
                        i5 &= -7169;
                    } else {
                        j4 = j3;
                    }
                    float f11 = f4;
                    i9 = i5;
                    f5 = f11;
                    j5 = j4;
                    if (i6 != 0) {
                        i10 = 2;
                    } else {
                        i10 = i7;
                    }
                }
                composerImplO.U();
                stroke = new Stroke(((Density) composerImplO.w(CompositionLocalsKt.e)).G0(f5), 0.0f, i10, 0, 26);
                i11 = i9;
                InfiniteTransition infiniteTransitionC3 = InfiniteTransitionKt.c(composerImplO);
                TwoWayConverter twoWayConverter3 = VectorConvertersKt.b;
                m5 m5Var3 = EasingKt.c;
                f6 = f5;
                transitionAnimationStateB = InfiniteTransitionKt.b(infiniteTransitionC3, 0, 5, twoWayConverter3, AnimationSpecKt.a(AnimationSpecKt.d(6660, 0, m5Var3, 2), 0L, 6), composerImplO, 16);
                transitionAnimationStateA = InfiniteTransitionKt.a(infiniteTransitionC3, 286.0f, AnimationSpecKt.a(AnimationSpecKt.d(1332, 0, m5Var3, 2), 0L, 6), composerImplO);
                transitionAnimationStateA2 = InfiniteTransitionKt.a(infiniteTransitionC3, 290.0f, AnimationSpecKt.a(AnimationSpecKt.b(ProgressIndicatorKt$CircularProgressIndicator$endAngle$1.g), 0L, 6), composerImplO);
                transitionAnimationStateA3 = InfiniteTransitionKt.a(infiniteTransitionC3, 290.0f, AnimationSpecKt.a(AnimationSpecKt.b(ProgressIndicatorKt$CircularProgressIndicator$startAngle$1.g), 0L, 6), composerImplO);
                Modifier modifierK3 = SizeKt.k(ProgressSemanticsKt.a(modifier), d);
                composerImplO.e(821870113);
                boolean zK3 = ((((i11 & 7168) ^ 3072) <= 2048 && composerImplO.i(j5)) || (i11 & 3072) == 2048) | composerImplO.k(stroke) | composerImplO.I(transitionAnimationStateB) | composerImplO.I(transitionAnimationStateA2) | composerImplO.I(transitionAnimationStateA3) | composerImplO.I(transitionAnimationStateA);
                if ((i11 & 896) == 256) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = z | zK3 | ((((i11 & 112) ^ 48) <= 32 && composerImplO.i(j)) || (i11 & 48) == 32);
                Object objF3 = composerImplO.f();
                if (z2) {
                    long j12 = j5;
                    ComposerImpl composerImpl6 = composerImplO;
                    j6 = j12;
                    f7 = f6;
                    r14 = 0;
                    obj = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj2) {
                            float f12;
                            DrawScope drawScope = (DrawScope) obj2;
                            long j13 = j6;
                            Stroke stroke2 = stroke;
                            ProgressIndicatorKt.b(drawScope, 0.0f, 360.0f, j13, stroke2);
                            float fFloatValue = (((Number) transitionAnimationStateB.getF()).floatValue() * 216.0f) % 360.0f;
                            float fFloatValue2 = ((Number) transitionAnimationStateA2.getF()).floatValue();
                            State state = transitionAnimationStateA3;
                            float fAbs = Math.abs(fFloatValue2 - ((Number) state.getF()).floatValue());
                            float fFloatValue3 = ((Number) state.getF()).floatValue() + ((Number) transitionAnimationStateA.getF()).floatValue() + (fFloatValue - 90.0f);
                            if (stroke2.c == 0) {
                                f12 = 0.0f;
                            } else {
                                f12 = ((f7 / (ProgressIndicatorKt.d / 2.0f)) * 57.29578f) / 2.0f;
                            }
                            ProgressIndicatorKt.b(drawScope, fFloatValue3 + f12, Math.max(fAbs, 0.1f), j, stroke2);
                            return Unit.a;
                        }
                    };
                    composerImpl6.C(obj);
                    composerImpl = composerImpl6;
                } else {
                    long j13 = j5;
                    ComposerImpl composerImpl7 = composerImplO;
                    j6 = j13;
                    f7 = f6;
                    r14 = 0;
                    obj = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj2) {
                            float f12;
                            DrawScope drawScope = (DrawScope) obj2;
                            long j14 = j6;
                            Stroke stroke2 = stroke;
                            ProgressIndicatorKt.b(drawScope, 0.0f, 360.0f, j14, stroke2);
                            float fFloatValue = (((Number) transitionAnimationStateB.getF()).floatValue() * 216.0f) % 360.0f;
                            float fFloatValue2 = ((Number) transitionAnimationStateA2.getF()).floatValue();
                            State state = transitionAnimationStateA3;
                            float fAbs = Math.abs(fFloatValue2 - ((Number) state.getF()).floatValue());
                            float fFloatValue3 = ((Number) state.getF()).floatValue() + ((Number) transitionAnimationStateA.getF()).floatValue() + (fFloatValue - 90.0f);
                            if (stroke2.c == 0) {
                                f12 = 0.0f;
                            } else {
                                f12 = ((f7 / (ProgressIndicatorKt.d / 2.0f)) * 57.29578f) / 2.0f;
                            }
                            ProgressIndicatorKt.b(drawScope, fFloatValue3 + f12, Math.max(fAbs, 0.1f), j, stroke2);
                            return Unit.a;
                        }
                    };
                    composerImpl7.C(obj);
                    composerImpl = composerImpl7;
                }
                composerImpl.T(r14);
                CanvasKt.a(modifierK3, (Function1) obj, composerImpl, r14);
                j7 = j6;
                f8 = f7;
                i7 = i10;
                composerImpl2 = composerImpl;
            } else {
                composerImplO.n0();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        f4 = 4.0f;
                    } else {
                        f4 = f3;
                    }
                    if ((i4 & 8) != 0) {
                        composerImplO.e(-404222247);
                        j4 = Color.f;
                        composerImplO.G();
                        i5 &= -7169;
                    } else {
                        j4 = j3;
                    }
                    float f12 = f4;
                    i9 = i5;
                    f5 = f12;
                    j5 = j4;
                    if (i6 != 0) {
                        i10 = 2;
                    } else {
                        i10 = i7;
                    }
                } else {
                    if (i12 != 0) {
                        f4 = 4.0f;
                    } else {
                        f4 = f3;
                    }
                    if ((i4 & 8) != 0) {
                        composerImplO.e(-404222247);
                        j4 = Color.f;
                        composerImplO.G();
                        i5 &= -7169;
                    } else {
                        j4 = j3;
                    }
                    float f13 = f4;
                    i9 = i5;
                    f5 = f13;
                    j5 = j4;
                    if (i6 != 0) {
                        i10 = 2;
                    } else {
                        i10 = i7;
                    }
                }
                composerImplO.U();
                stroke = new Stroke(((Density) composerImplO.w(CompositionLocalsKt.e)).G0(f5), 0.0f, i10, 0, 26);
                i11 = i9;
                InfiniteTransition infiniteTransitionC4 = InfiniteTransitionKt.c(composerImplO);
                TwoWayConverter twoWayConverter4 = VectorConvertersKt.b;
                m5 m5Var4 = EasingKt.c;
                f6 = f5;
                transitionAnimationStateB = InfiniteTransitionKt.b(infiniteTransitionC4, 0, 5, twoWayConverter4, AnimationSpecKt.a(AnimationSpecKt.d(6660, 0, m5Var4, 2), 0L, 6), composerImplO, 16);
                transitionAnimationStateA = InfiniteTransitionKt.a(infiniteTransitionC4, 286.0f, AnimationSpecKt.a(AnimationSpecKt.d(1332, 0, m5Var4, 2), 0L, 6), composerImplO);
                transitionAnimationStateA2 = InfiniteTransitionKt.a(infiniteTransitionC4, 290.0f, AnimationSpecKt.a(AnimationSpecKt.b(ProgressIndicatorKt$CircularProgressIndicator$endAngle$1.g), 0L, 6), composerImplO);
                transitionAnimationStateA3 = InfiniteTransitionKt.a(infiniteTransitionC4, 290.0f, AnimationSpecKt.a(AnimationSpecKt.b(ProgressIndicatorKt$CircularProgressIndicator$startAngle$1.g), 0L, 6), composerImplO);
                Modifier modifierK4 = SizeKt.k(ProgressSemanticsKt.a(modifier), d);
                composerImplO.e(821870113);
                boolean zK4 = ((((i11 & 7168) ^ 3072) <= 2048 && composerImplO.i(j5)) || (i11 & 3072) == 2048) | composerImplO.k(stroke) | composerImplO.I(transitionAnimationStateB) | composerImplO.I(transitionAnimationStateA2) | composerImplO.I(transitionAnimationStateA3) | composerImplO.I(transitionAnimationStateA);
                if ((i11 & 896) == 256) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = z | zK4 | ((((i11 & 112) ^ 48) <= 32 && composerImplO.i(j)) || (i11 & 48) == 32);
                Object objF4 = composerImplO.f();
                if (z2) {
                    long j14 = j5;
                    ComposerImpl composerImpl8 = composerImplO;
                    j6 = j14;
                    f7 = f6;
                    r14 = 0;
                    obj = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj2) {
                            float f14;
                            DrawScope drawScope = (DrawScope) obj2;
                            long j15 = j6;
                            Stroke stroke2 = stroke;
                            ProgressIndicatorKt.b(drawScope, 0.0f, 360.0f, j15, stroke2);
                            float fFloatValue = (((Number) transitionAnimationStateB.getF()).floatValue() * 216.0f) % 360.0f;
                            float fFloatValue2 = ((Number) transitionAnimationStateA2.getF()).floatValue();
                            State state = transitionAnimationStateA3;
                            float fAbs = Math.abs(fFloatValue2 - ((Number) state.getF()).floatValue());
                            float fFloatValue3 = ((Number) state.getF()).floatValue() + ((Number) transitionAnimationStateA.getF()).floatValue() + (fFloatValue - 90.0f);
                            if (stroke2.c == 0) {
                                f14 = 0.0f;
                            } else {
                                f14 = ((f7 / (ProgressIndicatorKt.d / 2.0f)) * 57.29578f) / 2.0f;
                            }
                            ProgressIndicatorKt.b(drawScope, fFloatValue3 + f14, Math.max(fAbs, 0.1f), j, stroke2);
                            return Unit.a;
                        }
                    };
                    composerImpl8.C(obj);
                    composerImpl = composerImpl8;
                } else {
                    long j15 = j5;
                    ComposerImpl composerImpl9 = composerImplO;
                    j6 = j15;
                    f7 = f6;
                    r14 = 0;
                    obj = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj2) {
                            float f14;
                            DrawScope drawScope = (DrawScope) obj2;
                            long j16 = j6;
                            Stroke stroke2 = stroke;
                            ProgressIndicatorKt.b(drawScope, 0.0f, 360.0f, j16, stroke2);
                            float fFloatValue = (((Number) transitionAnimationStateB.getF()).floatValue() * 216.0f) % 360.0f;
                            float fFloatValue2 = ((Number) transitionAnimationStateA2.getF()).floatValue();
                            State state = transitionAnimationStateA3;
                            float fAbs = Math.abs(fFloatValue2 - ((Number) state.getF()).floatValue());
                            float fFloatValue3 = ((Number) state.getF()).floatValue() + ((Number) transitionAnimationStateA.getF()).floatValue() + (fFloatValue - 90.0f);
                            if (stroke2.c == 0) {
                                f14 = 0.0f;
                            } else {
                                f14 = ((f7 / (ProgressIndicatorKt.d / 2.0f)) * 57.29578f) / 2.0f;
                            }
                            ProgressIndicatorKt.b(drawScope, fFloatValue3 + f14, Math.max(fAbs, 0.1f), j, stroke2);
                            return Unit.a;
                        }
                    };
                    composerImpl9.C(obj);
                    composerImpl = composerImpl9;
                }
                composerImpl.T(r14);
                CanvasKt.a(modifierK4, (Function1) obj, composerImpl, r14);
                j7 = j6;
                f8 = f7;
                i7 = i10;
                composerImpl2 = composerImpl;
            }
            recomposeScopeImplV = composerImpl2.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Number) obj3).intValue();
                        ProgressIndicatorKt.a(modifier, j, f8, j7, i7, (Composer) obj2, RecomposeScopeImplKt.a(i3 | 1), i4);
                        return Unit.a;
                    }
                };
            }
        }
        i5 |= 384;
        f3 = f2;
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                j3 = j2;
                if (composerImplO.i(j3)) {
                }
                i5 |= i13;
            } else {
                j3 = j2;
            }
            i5 |= i13;
        } else {
            j3 = j2;
        }
        i6 = i4 & 16;
        if (i6 != 0) {
            if ((i3 & 24576) == 0) {
                i7 = i2;
                if (composerImplO.h(i7)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i5 |= i8;
            }
            if ((i5 & 9363) == 9362) {
                composerImplO.n0();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        f4 = 4.0f;
                    } else {
                        f4 = f3;
                    }
                    if ((i4 & 8) != 0) {
                        composerImplO.e(-404222247);
                        j4 = Color.f;
                        composerImplO.G();
                        i5 &= -7169;
                    } else {
                        j4 = j3;
                    }
                    float f14 = f4;
                    i9 = i5;
                    f5 = f14;
                    j5 = j4;
                    if (i6 != 0) {
                        i10 = 2;
                    } else {
                        i10 = i7;
                    }
                } else {
                    if (i12 != 0) {
                        f4 = 4.0f;
                    } else {
                        f4 = f3;
                    }
                    if ((i4 & 8) != 0) {
                        composerImplO.e(-404222247);
                        j4 = Color.f;
                        composerImplO.G();
                        i5 &= -7169;
                    } else {
                        j4 = j3;
                    }
                    float f15 = f4;
                    i9 = i5;
                    f5 = f15;
                    j5 = j4;
                    if (i6 != 0) {
                        i10 = 2;
                    } else {
                        i10 = i7;
                    }
                }
                composerImplO.U();
                stroke = new Stroke(((Density) composerImplO.w(CompositionLocalsKt.e)).G0(f5), 0.0f, i10, 0, 26);
                i11 = i9;
                InfiniteTransition infiniteTransitionC5 = InfiniteTransitionKt.c(composerImplO);
                TwoWayConverter twoWayConverter5 = VectorConvertersKt.b;
                m5 m5Var5 = EasingKt.c;
                f6 = f5;
                transitionAnimationStateB = InfiniteTransitionKt.b(infiniteTransitionC5, 0, 5, twoWayConverter5, AnimationSpecKt.a(AnimationSpecKt.d(6660, 0, m5Var5, 2), 0L, 6), composerImplO, 16);
                transitionAnimationStateA = InfiniteTransitionKt.a(infiniteTransitionC5, 286.0f, AnimationSpecKt.a(AnimationSpecKt.d(1332, 0, m5Var5, 2), 0L, 6), composerImplO);
                transitionAnimationStateA2 = InfiniteTransitionKt.a(infiniteTransitionC5, 290.0f, AnimationSpecKt.a(AnimationSpecKt.b(ProgressIndicatorKt$CircularProgressIndicator$endAngle$1.g), 0L, 6), composerImplO);
                transitionAnimationStateA3 = InfiniteTransitionKt.a(infiniteTransitionC5, 290.0f, AnimationSpecKt.a(AnimationSpecKt.b(ProgressIndicatorKt$CircularProgressIndicator$startAngle$1.g), 0L, 6), composerImplO);
                Modifier modifierK5 = SizeKt.k(ProgressSemanticsKt.a(modifier), d);
                composerImplO.e(821870113);
                boolean zK5 = ((((i11 & 7168) ^ 3072) <= 2048 && composerImplO.i(j5)) || (i11 & 3072) == 2048) | composerImplO.k(stroke) | composerImplO.I(transitionAnimationStateB) | composerImplO.I(transitionAnimationStateA2) | composerImplO.I(transitionAnimationStateA3) | composerImplO.I(transitionAnimationStateA);
                if ((i11 & 896) == 256) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = z | zK5 | ((((i11 & 112) ^ 48) <= 32 && composerImplO.i(j)) || (i11 & 48) == 32);
                Object objF5 = composerImplO.f();
                if (z2) {
                    long j16 = j5;
                    ComposerImpl composerImpl10 = composerImplO;
                    j6 = j16;
                    f7 = f6;
                    r14 = 0;
                    obj = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj2) {
                            float f16;
                            DrawScope drawScope = (DrawScope) obj2;
                            long j17 = j6;
                            Stroke stroke2 = stroke;
                            ProgressIndicatorKt.b(drawScope, 0.0f, 360.0f, j17, stroke2);
                            float fFloatValue = (((Number) transitionAnimationStateB.getF()).floatValue() * 216.0f) % 360.0f;
                            float fFloatValue2 = ((Number) transitionAnimationStateA2.getF()).floatValue();
                            State state = transitionAnimationStateA3;
                            float fAbs = Math.abs(fFloatValue2 - ((Number) state.getF()).floatValue());
                            float fFloatValue3 = ((Number) state.getF()).floatValue() + ((Number) transitionAnimationStateA.getF()).floatValue() + (fFloatValue - 90.0f);
                            if (stroke2.c == 0) {
                                f16 = 0.0f;
                            } else {
                                f16 = ((f7 / (ProgressIndicatorKt.d / 2.0f)) * 57.29578f) / 2.0f;
                            }
                            ProgressIndicatorKt.b(drawScope, fFloatValue3 + f16, Math.max(fAbs, 0.1f), j, stroke2);
                            return Unit.a;
                        }
                    };
                    composerImpl10.C(obj);
                    composerImpl = composerImpl10;
                } else {
                    long j17 = j5;
                    ComposerImpl composerImpl11 = composerImplO;
                    j6 = j17;
                    f7 = f6;
                    r14 = 0;
                    obj = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj2) {
                            float f16;
                            DrawScope drawScope = (DrawScope) obj2;
                            long j18 = j6;
                            Stroke stroke2 = stroke;
                            ProgressIndicatorKt.b(drawScope, 0.0f, 360.0f, j18, stroke2);
                            float fFloatValue = (((Number) transitionAnimationStateB.getF()).floatValue() * 216.0f) % 360.0f;
                            float fFloatValue2 = ((Number) transitionAnimationStateA2.getF()).floatValue();
                            State state = transitionAnimationStateA3;
                            float fAbs = Math.abs(fFloatValue2 - ((Number) state.getF()).floatValue());
                            float fFloatValue3 = ((Number) state.getF()).floatValue() + ((Number) transitionAnimationStateA.getF()).floatValue() + (fFloatValue - 90.0f);
                            if (stroke2.c == 0) {
                                f16 = 0.0f;
                            } else {
                                f16 = ((f7 / (ProgressIndicatorKt.d / 2.0f)) * 57.29578f) / 2.0f;
                            }
                            ProgressIndicatorKt.b(drawScope, fFloatValue3 + f16, Math.max(fAbs, 0.1f), j, stroke2);
                            return Unit.a;
                        }
                    };
                    composerImpl11.C(obj);
                    composerImpl = composerImpl11;
                }
                composerImpl.T(r14);
                CanvasKt.a(modifierK5, (Function1) obj, composerImpl, r14);
                j7 = j6;
                f8 = f7;
                i7 = i10;
                composerImpl2 = composerImpl;
            } else {
                composerImplO.n0();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        f4 = 4.0f;
                    } else {
                        f4 = f3;
                    }
                    if ((i4 & 8) != 0) {
                        composerImplO.e(-404222247);
                        j4 = Color.f;
                        composerImplO.G();
                        i5 &= -7169;
                    } else {
                        j4 = j3;
                    }
                    float f16 = f4;
                    i9 = i5;
                    f5 = f16;
                    j5 = j4;
                    if (i6 != 0) {
                        i10 = 2;
                    } else {
                        i10 = i7;
                    }
                } else {
                    if (i12 != 0) {
                        f4 = 4.0f;
                    } else {
                        f4 = f3;
                    }
                    if ((i4 & 8) != 0) {
                        composerImplO.e(-404222247);
                        j4 = Color.f;
                        composerImplO.G();
                        i5 &= -7169;
                    } else {
                        j4 = j3;
                    }
                    float f17 = f4;
                    i9 = i5;
                    f5 = f17;
                    j5 = j4;
                    if (i6 != 0) {
                        i10 = 2;
                    } else {
                        i10 = i7;
                    }
                }
                composerImplO.U();
                stroke = new Stroke(((Density) composerImplO.w(CompositionLocalsKt.e)).G0(f5), 0.0f, i10, 0, 26);
                i11 = i9;
                InfiniteTransition infiniteTransitionC6 = InfiniteTransitionKt.c(composerImplO);
                TwoWayConverter twoWayConverter6 = VectorConvertersKt.b;
                m5 m5Var6 = EasingKt.c;
                f6 = f5;
                transitionAnimationStateB = InfiniteTransitionKt.b(infiniteTransitionC6, 0, 5, twoWayConverter6, AnimationSpecKt.a(AnimationSpecKt.d(6660, 0, m5Var6, 2), 0L, 6), composerImplO, 16);
                transitionAnimationStateA = InfiniteTransitionKt.a(infiniteTransitionC6, 286.0f, AnimationSpecKt.a(AnimationSpecKt.d(1332, 0, m5Var6, 2), 0L, 6), composerImplO);
                transitionAnimationStateA2 = InfiniteTransitionKt.a(infiniteTransitionC6, 290.0f, AnimationSpecKt.a(AnimationSpecKt.b(ProgressIndicatorKt$CircularProgressIndicator$endAngle$1.g), 0L, 6), composerImplO);
                transitionAnimationStateA3 = InfiniteTransitionKt.a(infiniteTransitionC6, 290.0f, AnimationSpecKt.a(AnimationSpecKt.b(ProgressIndicatorKt$CircularProgressIndicator$startAngle$1.g), 0L, 6), composerImplO);
                Modifier modifierK6 = SizeKt.k(ProgressSemanticsKt.a(modifier), d);
                composerImplO.e(821870113);
                boolean zK6 = ((((i11 & 7168) ^ 3072) <= 2048 && composerImplO.i(j5)) || (i11 & 3072) == 2048) | composerImplO.k(stroke) | composerImplO.I(transitionAnimationStateB) | composerImplO.I(transitionAnimationStateA2) | composerImplO.I(transitionAnimationStateA3) | composerImplO.I(transitionAnimationStateA);
                if ((i11 & 896) == 256) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = z | zK6 | ((((i11 & 112) ^ 48) <= 32 && composerImplO.i(j)) || (i11 & 48) == 32);
                Object objF6 = composerImplO.f();
                if (z2) {
                    long j18 = j5;
                    ComposerImpl composerImpl12 = composerImplO;
                    j6 = j18;
                    f7 = f6;
                    r14 = 0;
                    obj = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj2) {
                            float f18;
                            DrawScope drawScope = (DrawScope) obj2;
                            long j19 = j6;
                            Stroke stroke2 = stroke;
                            ProgressIndicatorKt.b(drawScope, 0.0f, 360.0f, j19, stroke2);
                            float fFloatValue = (((Number) transitionAnimationStateB.getF()).floatValue() * 216.0f) % 360.0f;
                            float fFloatValue2 = ((Number) transitionAnimationStateA2.getF()).floatValue();
                            State state = transitionAnimationStateA3;
                            float fAbs = Math.abs(fFloatValue2 - ((Number) state.getF()).floatValue());
                            float fFloatValue3 = ((Number) state.getF()).floatValue() + ((Number) transitionAnimationStateA.getF()).floatValue() + (fFloatValue - 90.0f);
                            if (stroke2.c == 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = ((f7 / (ProgressIndicatorKt.d / 2.0f)) * 57.29578f) / 2.0f;
                            }
                            ProgressIndicatorKt.b(drawScope, fFloatValue3 + f18, Math.max(fAbs, 0.1f), j, stroke2);
                            return Unit.a;
                        }
                    };
                    composerImpl12.C(obj);
                    composerImpl = composerImpl12;
                } else {
                    long j19 = j5;
                    ComposerImpl composerImpl13 = composerImplO;
                    j6 = j19;
                    f7 = f6;
                    r14 = 0;
                    obj = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj2) {
                            float f18;
                            DrawScope drawScope = (DrawScope) obj2;
                            long j110 = j6;
                            Stroke stroke2 = stroke;
                            ProgressIndicatorKt.b(drawScope, 0.0f, 360.0f, j110, stroke2);
                            float fFloatValue = (((Number) transitionAnimationStateB.getF()).floatValue() * 216.0f) % 360.0f;
                            float fFloatValue2 = ((Number) transitionAnimationStateA2.getF()).floatValue();
                            State state = transitionAnimationStateA3;
                            float fAbs = Math.abs(fFloatValue2 - ((Number) state.getF()).floatValue());
                            float fFloatValue3 = ((Number) state.getF()).floatValue() + ((Number) transitionAnimationStateA.getF()).floatValue() + (fFloatValue - 90.0f);
                            if (stroke2.c == 0) {
                                f18 = 0.0f;
                            } else {
                                f18 = ((f7 / (ProgressIndicatorKt.d / 2.0f)) * 57.29578f) / 2.0f;
                            }
                            ProgressIndicatorKt.b(drawScope, fFloatValue3 + f18, Math.max(fAbs, 0.1f), j, stroke2);
                            return Unit.a;
                        }
                    };
                    composerImpl13.C(obj);
                    composerImpl = composerImpl13;
                }
                composerImpl.T(r14);
                CanvasKt.a(modifierK6, (Function1) obj, composerImpl, r14);
                j7 = j6;
                f8 = f7;
                i7 = i10;
                composerImpl2 = composerImpl;
            }
            recomposeScopeImplV = composerImpl2.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Number) obj3).intValue();
                        ProgressIndicatorKt.a(modifier, j, f8, j7, i7, (Composer) obj2, RecomposeScopeImplKt.a(i3 | 1), i4);
                        return Unit.a;
                    }
                };
            }
        }
        i5 |= 24576;
        i7 = i2;
        if ((i5 & 9363) == 9362) {
            composerImplO.n0();
            if ((i3 & 1) != 0) {
                if (i12 != 0) {
                    f4 = 4.0f;
                } else {
                    f4 = f3;
                }
                if ((i4 & 8) != 0) {
                    composerImplO.e(-404222247);
                    j4 = Color.f;
                    composerImplO.G();
                    i5 &= -7169;
                } else {
                    j4 = j3;
                }
                float f18 = f4;
                i9 = i5;
                f5 = f18;
                j5 = j4;
                if (i6 != 0) {
                    i10 = 2;
                } else {
                    i10 = i7;
                }
            } else {
                if (i12 != 0) {
                    f4 = 4.0f;
                } else {
                    f4 = f3;
                }
                if ((i4 & 8) != 0) {
                    composerImplO.e(-404222247);
                    j4 = Color.f;
                    composerImplO.G();
                    i5 &= -7169;
                } else {
                    j4 = j3;
                }
                float f19 = f4;
                i9 = i5;
                f5 = f19;
                j5 = j4;
                if (i6 != 0) {
                    i10 = 2;
                } else {
                    i10 = i7;
                }
            }
            composerImplO.U();
            stroke = new Stroke(((Density) composerImplO.w(CompositionLocalsKt.e)).G0(f5), 0.0f, i10, 0, 26);
            i11 = i9;
            InfiniteTransition infiniteTransitionC7 = InfiniteTransitionKt.c(composerImplO);
            TwoWayConverter twoWayConverter7 = VectorConvertersKt.b;
            m5 m5Var7 = EasingKt.c;
            f6 = f5;
            transitionAnimationStateB = InfiniteTransitionKt.b(infiniteTransitionC7, 0, 5, twoWayConverter7, AnimationSpecKt.a(AnimationSpecKt.d(6660, 0, m5Var7, 2), 0L, 6), composerImplO, 16);
            transitionAnimationStateA = InfiniteTransitionKt.a(infiniteTransitionC7, 286.0f, AnimationSpecKt.a(AnimationSpecKt.d(1332, 0, m5Var7, 2), 0L, 6), composerImplO);
            transitionAnimationStateA2 = InfiniteTransitionKt.a(infiniteTransitionC7, 290.0f, AnimationSpecKt.a(AnimationSpecKt.b(ProgressIndicatorKt$CircularProgressIndicator$endAngle$1.g), 0L, 6), composerImplO);
            transitionAnimationStateA3 = InfiniteTransitionKt.a(infiniteTransitionC7, 290.0f, AnimationSpecKt.a(AnimationSpecKt.b(ProgressIndicatorKt$CircularProgressIndicator$startAngle$1.g), 0L, 6), composerImplO);
            Modifier modifierK7 = SizeKt.k(ProgressSemanticsKt.a(modifier), d);
            composerImplO.e(821870113);
            boolean zK7 = ((((i11 & 7168) ^ 3072) <= 2048 && composerImplO.i(j5)) || (i11 & 3072) == 2048) | composerImplO.k(stroke) | composerImplO.I(transitionAnimationStateB) | composerImplO.I(transitionAnimationStateA2) | composerImplO.I(transitionAnimationStateA3) | composerImplO.I(transitionAnimationStateA);
            if ((i11 & 896) == 256) {
                z = true;
            } else {
                z = false;
            }
            z2 = z | zK7 | ((((i11 & 112) ^ 48) <= 32 && composerImplO.i(j)) || (i11 & 48) == 32);
            Object objF7 = composerImplO.f();
            if (z2) {
                long j110 = j5;
                ComposerImpl composerImpl14 = composerImplO;
                j6 = j110;
                f7 = f6;
                r14 = 0;
                obj = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj2) {
                        float f110;
                        DrawScope drawScope = (DrawScope) obj2;
                        long j111 = j6;
                        Stroke stroke2 = stroke;
                        ProgressIndicatorKt.b(drawScope, 0.0f, 360.0f, j111, stroke2);
                        float fFloatValue = (((Number) transitionAnimationStateB.getF()).floatValue() * 216.0f) % 360.0f;
                        float fFloatValue2 = ((Number) transitionAnimationStateA2.getF()).floatValue();
                        State state = transitionAnimationStateA3;
                        float fAbs = Math.abs(fFloatValue2 - ((Number) state.getF()).floatValue());
                        float fFloatValue3 = ((Number) state.getF()).floatValue() + ((Number) transitionAnimationStateA.getF()).floatValue() + (fFloatValue - 90.0f);
                        if (stroke2.c == 0) {
                            f110 = 0.0f;
                        } else {
                            f110 = ((f7 / (ProgressIndicatorKt.d / 2.0f)) * 57.29578f) / 2.0f;
                        }
                        ProgressIndicatorKt.b(drawScope, fFloatValue3 + f110, Math.max(fAbs, 0.1f), j, stroke2);
                        return Unit.a;
                    }
                };
                composerImpl14.C(obj);
                composerImpl = composerImpl14;
            } else {
                long j111 = j5;
                ComposerImpl composerImpl15 = composerImplO;
                j6 = j111;
                f7 = f6;
                r14 = 0;
                obj = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj2) {
                        float f110;
                        DrawScope drawScope = (DrawScope) obj2;
                        long j112 = j6;
                        Stroke stroke2 = stroke;
                        ProgressIndicatorKt.b(drawScope, 0.0f, 360.0f, j112, stroke2);
                        float fFloatValue = (((Number) transitionAnimationStateB.getF()).floatValue() * 216.0f) % 360.0f;
                        float fFloatValue2 = ((Number) transitionAnimationStateA2.getF()).floatValue();
                        State state = transitionAnimationStateA3;
                        float fAbs = Math.abs(fFloatValue2 - ((Number) state.getF()).floatValue());
                        float fFloatValue3 = ((Number) state.getF()).floatValue() + ((Number) transitionAnimationStateA.getF()).floatValue() + (fFloatValue - 90.0f);
                        if (stroke2.c == 0) {
                            f110 = 0.0f;
                        } else {
                            f110 = ((f7 / (ProgressIndicatorKt.d / 2.0f)) * 57.29578f) / 2.0f;
                        }
                        ProgressIndicatorKt.b(drawScope, fFloatValue3 + f110, Math.max(fAbs, 0.1f), j, stroke2);
                        return Unit.a;
                    }
                };
                composerImpl15.C(obj);
                composerImpl = composerImpl15;
            }
            composerImpl.T(r14);
            CanvasKt.a(modifierK7, (Function1) obj, composerImpl, r14);
            j7 = j6;
            f8 = f7;
            i7 = i10;
            composerImpl2 = composerImpl;
        } else {
            composerImplO.n0();
            if ((i3 & 1) != 0) {
                if (i12 != 0) {
                    f4 = 4.0f;
                } else {
                    f4 = f3;
                }
                if ((i4 & 8) != 0) {
                    composerImplO.e(-404222247);
                    j4 = Color.f;
                    composerImplO.G();
                    i5 &= -7169;
                } else {
                    j4 = j3;
                }
                float f110 = f4;
                i9 = i5;
                f5 = f110;
                j5 = j4;
                if (i6 != 0) {
                    i10 = 2;
                } else {
                    i10 = i7;
                }
            } else {
                if (i12 != 0) {
                    f4 = 4.0f;
                } else {
                    f4 = f3;
                }
                if ((i4 & 8) != 0) {
                    composerImplO.e(-404222247);
                    j4 = Color.f;
                    composerImplO.G();
                    i5 &= -7169;
                } else {
                    j4 = j3;
                }
                float f111 = f4;
                i9 = i5;
                f5 = f111;
                j5 = j4;
                if (i6 != 0) {
                    i10 = 2;
                } else {
                    i10 = i7;
                }
            }
            composerImplO.U();
            stroke = new Stroke(((Density) composerImplO.w(CompositionLocalsKt.e)).G0(f5), 0.0f, i10, 0, 26);
            i11 = i9;
            InfiniteTransition infiniteTransitionC8 = InfiniteTransitionKt.c(composerImplO);
            TwoWayConverter twoWayConverter8 = VectorConvertersKt.b;
            m5 m5Var8 = EasingKt.c;
            f6 = f5;
            transitionAnimationStateB = InfiniteTransitionKt.b(infiniteTransitionC8, 0, 5, twoWayConverter8, AnimationSpecKt.a(AnimationSpecKt.d(6660, 0, m5Var8, 2), 0L, 6), composerImplO, 16);
            transitionAnimationStateA = InfiniteTransitionKt.a(infiniteTransitionC8, 286.0f, AnimationSpecKt.a(AnimationSpecKt.d(1332, 0, m5Var8, 2), 0L, 6), composerImplO);
            transitionAnimationStateA2 = InfiniteTransitionKt.a(infiniteTransitionC8, 290.0f, AnimationSpecKt.a(AnimationSpecKt.b(ProgressIndicatorKt$CircularProgressIndicator$endAngle$1.g), 0L, 6), composerImplO);
            transitionAnimationStateA3 = InfiniteTransitionKt.a(infiniteTransitionC8, 290.0f, AnimationSpecKt.a(AnimationSpecKt.b(ProgressIndicatorKt$CircularProgressIndicator$startAngle$1.g), 0L, 6), composerImplO);
            Modifier modifierK8 = SizeKt.k(ProgressSemanticsKt.a(modifier), d);
            composerImplO.e(821870113);
            boolean zK8 = ((((i11 & 7168) ^ 3072) <= 2048 && composerImplO.i(j5)) || (i11 & 3072) == 2048) | composerImplO.k(stroke) | composerImplO.I(transitionAnimationStateB) | composerImplO.I(transitionAnimationStateA2) | composerImplO.I(transitionAnimationStateA3) | composerImplO.I(transitionAnimationStateA);
            if ((i11 & 896) == 256) {
                z = true;
            } else {
                z = false;
            }
            z2 = z | zK8 | ((((i11 & 112) ^ 48) <= 32 && composerImplO.i(j)) || (i11 & 48) == 32);
            Object objF8 = composerImplO.f();
            if (z2) {
                long j112 = j5;
                ComposerImpl composerImpl16 = composerImplO;
                j6 = j112;
                f7 = f6;
                r14 = 0;
                obj = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj2) {
                        float f112;
                        DrawScope drawScope = (DrawScope) obj2;
                        long j113 = j6;
                        Stroke stroke2 = stroke;
                        ProgressIndicatorKt.b(drawScope, 0.0f, 360.0f, j113, stroke2);
                        float fFloatValue = (((Number) transitionAnimationStateB.getF()).floatValue() * 216.0f) % 360.0f;
                        float fFloatValue2 = ((Number) transitionAnimationStateA2.getF()).floatValue();
                        State state = transitionAnimationStateA3;
                        float fAbs = Math.abs(fFloatValue2 - ((Number) state.getF()).floatValue());
                        float fFloatValue3 = ((Number) state.getF()).floatValue() + ((Number) transitionAnimationStateA.getF()).floatValue() + (fFloatValue - 90.0f);
                        if (stroke2.c == 0) {
                            f112 = 0.0f;
                        } else {
                            f112 = ((f7 / (ProgressIndicatorKt.d / 2.0f)) * 57.29578f) / 2.0f;
                        }
                        ProgressIndicatorKt.b(drawScope, fFloatValue3 + f112, Math.max(fAbs, 0.1f), j, stroke2);
                        return Unit.a;
                    }
                };
                composerImpl16.C(obj);
                composerImpl = composerImpl16;
            } else {
                long j113 = j5;
                ComposerImpl composerImpl17 = composerImplO;
                j6 = j113;
                f7 = f6;
                r14 = 0;
                obj = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj2) {
                        float f112;
                        DrawScope drawScope = (DrawScope) obj2;
                        long j114 = j6;
                        Stroke stroke2 = stroke;
                        ProgressIndicatorKt.b(drawScope, 0.0f, 360.0f, j114, stroke2);
                        float fFloatValue = (((Number) transitionAnimationStateB.getF()).floatValue() * 216.0f) % 360.0f;
                        float fFloatValue2 = ((Number) transitionAnimationStateA2.getF()).floatValue();
                        State state = transitionAnimationStateA3;
                        float fAbs = Math.abs(fFloatValue2 - ((Number) state.getF()).floatValue());
                        float fFloatValue3 = ((Number) state.getF()).floatValue() + ((Number) transitionAnimationStateA.getF()).floatValue() + (fFloatValue - 90.0f);
                        if (stroke2.c == 0) {
                            f112 = 0.0f;
                        } else {
                            f112 = ((f7 / (ProgressIndicatorKt.d / 2.0f)) * 57.29578f) / 2.0f;
                        }
                        ProgressIndicatorKt.b(drawScope, fFloatValue3 + f112, Math.max(fAbs, 0.1f), j, stroke2);
                        return Unit.a;
                    }
                };
                composerImpl17.C(obj);
                composerImpl = composerImpl17;
            }
            composerImpl.T(r14);
            CanvasKt.a(modifierK8, (Function1) obj, composerImpl, r14);
            j7 = j6;
            f8 = f7;
            i7 = i10;
            composerImpl2 = composerImpl;
        }
        recomposeScopeImplV = composerImpl2.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Number) obj3).intValue();
                    ProgressIndicatorKt.a(modifier, j, f8, j7, i7, (Composer) obj2, RecomposeScopeImplKt.a(i3 | 1), i4);
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(DrawScope drawScope, float f2, float f3, long j, Stroke stroke) {
        float f4 = stroke.a / 2.0f;
        float fD = Size.d(drawScope.t()) - (2.0f * f4);
        DrawScope.u0(drawScope, j, f2, f3, OffsetKt.a(f4, f4), androidx.compose.ui.geometry.SizeKt.a(fD, fD), 0.0f, stroke, 832);
    }

    public static final void c(DrawScope drawScope, float f2, float f3, long j, float f4, int i2) {
        float fD = Size.d(drawScope.t());
        float fB = Size.b(drawScope.t());
        float f5 = fB / 2.0f;
        boolean z = drawScope.getLayoutDirection() == LayoutDirection.f;
        float f6 = (z ? f2 : 1.0f - f3) * fD;
        float f7 = (z ? f3 : 1.0f - f2) * fD;
        if (i2 == 0 || fB > fD) {
            drawScope.t1(j, OffsetKt.a(f6, f5), OffsetKt.a(f7, f5), f4, (496 & 16) != 0 ? 0 : 0, 3);
            return;
        }
        float f8 = f4 / 2.0f;
        ClosedFloatingPointRange closedFloatingPointRangeG = RangesKt.g(f8, fD - f8);
        float fFloatValue = ((Number) RangesKt.f(Float.valueOf(f6), closedFloatingPointRangeG)).floatValue();
        float fFloatValue2 = ((Number) RangesKt.f(Float.valueOf(f7), closedFloatingPointRangeG)).floatValue();
        if (Math.abs(f3 - f2) > 0.0f) {
            drawScope.t1(j, OffsetKt.a(fFloatValue, f5), OffsetKt.a(fFloatValue2, f5), f4, (496 & 16) != 0 ? 0 : i2, 3);
        }
    }
}
