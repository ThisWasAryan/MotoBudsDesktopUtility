package androidx.compose.material3;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material.ripple.RippleKt;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.MathHelpersKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Stable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/SliderDefaults;", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SliderDefaults {
    public static final SliderDefaults a = new SliderDefaults();

    public static final void d(DrawScope drawScope, float[] fArr, float f, float f2, long j, long j2, long j3, long j4) {
        boolean z = drawScope.getLayoutDirection() == LayoutDirection.g;
        long jA = OffsetKt.a(0.0f, Offset.e(drawScope.h1()));
        long jA2 = OffsetKt.a(Size.d(drawScope.t()), Offset.e(drawScope.h1()));
        long j5 = jA;
        long j6 = z ? jA2 : j5;
        if (!z) {
            j5 = jA2;
        }
        float fG0 = drawScope.G0(SliderKt.d);
        float fG1 = drawScope.G0(SliderKt.e);
        drawScope.t1(j, j6, j5, fG1, (496 & 16) != 0 ? 0 : 1, 3);
        long j7 = j6;
        long j8 = j5;
        drawScope.t1(j2, OffsetKt.a(((Offset.d(j8) - Offset.d(j7)) * f) + Offset.d(j7), Offset.e(drawScope.h1())), OffsetKt.a(((Offset.d(j8) - Offset.d(j7)) * f2) + Offset.d(j7), Offset.e(drawScope.h1())), fG1, (496 & 16) != 0 ? 0 : 1, 3);
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            float f3 = fArr[i];
            DrawScope.I0(drawScope, (f3 > f2 || f3 < f) ? j3 : j4, fG0 / 2.0f, OffsetKt.a(Offset.d(OffsetKt.a(MathHelpersKt.a(Offset.d(j7), Offset.d(j8), f3), MathHelpersKt.a(Offset.e(j7), Offset.e(j8), f3))), Offset.e(drawScope.h1())), null, 0, 120);
        }
    }

    public static SliderColors e(Composer composer) {
        composer.e(1376295968);
        SliderColors sliderColorsF = f(MaterialTheme.a(composer));
        composer.G();
        return sliderColorsF;
    }

    public static SliderColors f(ColorScheme colorScheme) {
        SliderColors sliderColors = colorScheme.P;
        if (sliderColors != null) {
            return sliderColors;
        }
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.m;
        long jC = ColorSchemeKt.c(colorScheme, colorSchemeKeyTokens);
        long jC2 = ColorSchemeKt.c(colorScheme, colorSchemeKeyTokens);
        long jB = Color.b(0.38f, ColorSchemeKt.c(colorScheme, ColorSchemeKeyTokens.i));
        long jC3 = ColorSchemeKt.c(colorScheme, ColorSchemeKeyTokens.p);
        long jB2 = Color.b(0.38f, ColorSchemeKt.c(colorScheme, ColorSchemeKeyTokens.k));
        ColorSchemeKeyTokens colorSchemeKeyTokens2 = ColorSchemeKeyTokens.j;
        SliderColors sliderColors2 = new SliderColors(jC, jC2, jB, jC3, jB2, ColorKt.e(Color.b(0.38f, ColorSchemeKt.c(colorScheme, colorSchemeKeyTokens2)), colorScheme.p), Color.b(0.38f, ColorSchemeKt.c(colorScheme, colorSchemeKeyTokens2)), Color.b(0.38f, ColorSchemeKt.c(colorScheme, colorSchemeKeyTokens2)), Color.b(0.12f, ColorSchemeKt.c(colorScheme, colorSchemeKeyTokens2)), Color.b(0.38f, ColorSchemeKt.c(colorScheme, colorSchemeKeyTokens2)));
        colorScheme.P = sliderColors2;
        return sliderColors2;
    }

    public final void a(final MutableInteractionSource mutableInteractionSource, Modifier modifier, final SliderColors sliderColors, final boolean z, long j, Composer composer, final int i) {
        int i2;
        final Modifier modifier2;
        long j2;
        final long j3;
        ComposerImpl composerImplO = composer.o(-290277409);
        if ((i & 6) == 0) {
            i2 = i | (composerImplO.I(mutableInteractionSource) ? 4 : 2);
        } else {
            i2 = i;
        }
        int i3 = i2 | 48 | (composerImplO.I(sliderColors) ? 256 : 128) | (composerImplO.c(z) ? 2048 : 1024) | 24576;
        if ((74899 & i3) == 74898 && composerImplO.r()) {
            composerImplO.v();
            modifier2 = modifier;
            j3 = j;
        } else {
            composerImplO.n0();
            if ((i & 1) == 0 || composerImplO.Z()) {
                long j4 = SliderKt.a;
                modifier2 = Modifier.Companion.f;
                j2 = j4;
            } else {
                composerImplO.v();
                modifier2 = modifier;
                j2 = j;
            }
            composerImplO.U();
            composerImplO.e(-1142853216);
            Object objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (objF == composer$Companion$Empty$1) {
                objF = new SnapshotStateList();
                composerImplO.C(objF);
            }
            SnapshotStateList snapshotStateList = (SnapshotStateList) objF;
            composerImplO.T(false);
            composerImplO.e(-1142853127);
            boolean z2 = (i3 & 14) == 4;
            Object objF2 = composerImplO.f();
            if (z2 || objF2 == composer$Companion$Empty$1) {
                objF2 = new SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                composerImplO.C(objF2);
            }
            composerImplO.T(false);
            EffectsKt.c(composerImplO, mutableInteractionSource, (Function2) objF2);
            float f = !snapshotStateList.isEmpty() ? SliderKt.c : SliderKt.b;
            Shape shapeA = ShapesKt.a(ShapeKeyTokens.g, composerImplO);
            FillElement fillElement = SizeKt.a;
            SpacerKt.a(composerImplO, BackgroundKt.a(ShadowKt.a(HoverableKt.a(mutableInteractionSource, IndicationKt.a(SizeKt.l(modifier2, DpSize.b(j2), DpSize.a(j2)), mutableInteractionSource, RippleKt.a(false, 20.0f, 0L, composerImplO, 54, 4)), true), z ? f : 0.0f, shapeA, false), z ? sliderColors.a : sliderColors.f, shapeA));
            j3 = j2;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    this.g.a(mutableInteractionSource, modifier2, sliderColors, z, j3, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v7 */
    public final void b(final RangeSliderState rangeSliderState, Modifier modifier, final SliderColors sliderColors, final boolean z, Composer composer, final int i) {
        int i2;
        Modifier modifier2;
        ?? r3;
        final Modifier modifier3;
        ComposerImpl composerImplO = composer.o(-1617869097);
        if ((i & 6) == 0) {
            i2 = (composerImplO.I(rangeSliderState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i & 384) == 0) {
            i3 |= composerImplO.I(sliderColors) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerImplO.c(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerImplO.I(this) ? 16384 : 8192;
        }
        if ((i3 & 9363) == 9362 && composerImplO.r()) {
            composerImplO.v();
            modifier3 = modifier;
        } else {
            composerImplO.n0();
            if ((i & 1) == 0 || composerImplO.Z()) {
                modifier2 = Modifier.Companion.f;
            } else {
                composerImplO.v();
                modifier2 = modifier;
            }
            composerImplO.U();
            final long jB = sliderColors.b(z, false);
            final long jB2 = sliderColors.b(z, true);
            final long jA = sliderColors.a(z, false);
            final long jA2 = sliderColors.a(z, true);
            Modifier modifierC = SizeKt.c(modifier2.K(SizeKt.a), SliderKt.e);
            composerImplO.e(-1134215545);
            boolean zI = composerImplO.i(jB) | ((i3 & 14) == 4) | composerImplO.i(jB2) | composerImplO.i(jA) | composerImplO.i(jA2);
            Object objF = composerImplO.f();
            if (zI || objF == Composer.Companion.a) {
                r3 = 0;
                Function1<DrawScope, Unit> function1 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        DrawScope drawScope = (DrawScope) obj;
                        RangeSliderState rangeSliderState2 = rangeSliderState;
                        rangeSliderState2.getClass();
                        SliderDefaults.d(drawScope, null, rangeSliderState2.b(), rangeSliderState2.a(), jB, jB2, jA, jA2);
                        return Unit.a;
                    }
                };
                composerImplO.C(function1);
                objF = function1;
            } else {
                r3 = 0;
            }
            composerImplO.T(r3);
            CanvasKt.a(modifierC, (Function1) objF, composerImplO, r3);
            modifier3 = modifier2;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    this.g.b(rangeSliderState, modifier3, sliderColors, z, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v7 */
    public final void c(final SliderState sliderState, Modifier modifier, final SliderColors sliderColors, final boolean z, Composer composer, final int i) {
        int i2;
        Modifier modifier2;
        ?? r3;
        final Modifier modifier3;
        ComposerImpl composerImplO = composer.o(593554206);
        if ((i & 6) == 0) {
            i2 = (composerImplO.I(sliderState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i & 384) == 0) {
            i3 |= composerImplO.I(sliderColors) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerImplO.c(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerImplO.I(this) ? 16384 : 8192;
        }
        if ((i3 & 9363) == 9362 && composerImplO.r()) {
            composerImplO.v();
            modifier3 = modifier;
        } else {
            composerImplO.n0();
            if ((i & 1) == 0 || composerImplO.Z()) {
                modifier2 = Modifier.Companion.f;
            } else {
                composerImplO.v();
                modifier2 = modifier;
            }
            composerImplO.U();
            final long jB = sliderColors.b(z, false);
            final long jB2 = sliderColors.b(z, true);
            final long jA = sliderColors.a(z, false);
            final long jA2 = sliderColors.a(z, true);
            Modifier modifierC = SizeKt.c(modifier2.K(SizeKt.a), SliderKt.e);
            composerImplO.e(-1134217104);
            boolean zI = composerImplO.i(jB) | ((i3 & 14) == 4) | composerImplO.i(jB2) | composerImplO.i(jA) | composerImplO.i(jA2);
            Object objF = composerImplO.f();
            if (zI || objF == Composer.Companion.a) {
                r3 = 0;
                Function1<DrawScope, Unit> function1 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        DrawScope drawScope = (DrawScope) obj;
                        SliderState sliderState2 = sliderState;
                        SliderDefaults.d(drawScope, sliderState2.d, 0.0f, sliderState2.c(), jB, jB2, jA, jA2);
                        return Unit.a;
                    }
                };
                composerImplO.C(function1);
                objF = function1;
            } else {
                r3 = 0;
            }
            composerImplO.T(r3);
            CanvasKt.a(modifierC, (Function1) objF, composerImplO, r3);
            modifier3 = modifier2;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    this.g.c(sliderState, modifier3, sliderColors, z, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }
}
