package androidx.compose.material3;

import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material.ripple.PlatformRipple;
import androidx.compose.material.ripple.RippleAlpha;
import androidx.compose.material.ripple.RippleKt;
import androidx.compose.material.ripple.RippleThemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MaterialThemeKt {
    public static final RippleAlpha a = new RippleAlpha(0.16f, 0.12f, 0.08f, 0.12f);

    public static final void a(final ColorScheme colorScheme, Shapes shapes, final Typography typography, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i) {
        int i2;
        Shapes shapes2;
        final Shapes shapes3;
        ComposerImpl composerImplO = composer.o(-2127166334);
        if ((i & 6) == 0) {
            i2 = (composerImplO.I(colorScheme) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImplO.I(typography) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImplO.k(composableLambdaImpl) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerImplO.r()) {
            composerImplO.v();
            shapes3 = shapes;
        } else {
            composerImplO.n0();
            if ((i & 1) == 0 || composerImplO.Z()) {
                shapes2 = (Shapes) composerImplO.w(ShapesKt.a);
            } else {
                composerImplO.v();
                shapes2 = shapes;
            }
            composerImplO.U();
            PlatformRipple platformRippleA = RippleKt.a(false, 0.0f, 0L, composerImplO, 0, 7);
            composerImplO.e(1866455512);
            long j = colorScheme.a;
            composerImplO.e(-314518050);
            boolean zI = composerImplO.i(j);
            Object objF = composerImplO.f();
            if (zI || objF == Composer.Companion.a) {
                objF = new TextSelectionColors(j, Color.b(0.4f, j));
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            composerImplO.T(false);
            CompositionLocalKt.b(new ProvidedValue[]{ColorSchemeKt.a.b(colorScheme), IndicationKt.a.b(platformRippleA), RippleThemeKt.a.b(MaterialRippleTheme.a), ShapesKt.a.b(shapes2), TextSelectionColorsKt.a.b((TextSelectionColors) objF), TypographyKt.a.b(typography)}, ComposableLambdaKt.b(composerImplO, -1066563262, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.MaterialThemeKt$MaterialTheme$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Composer composer2 = (Composer) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                        composer2.v();
                    } else {
                        TextKt.a(typography.j, composableLambdaImpl, composer2, 0);
                    }
                    return Unit.a;
                }
            }), composerImplO, 48);
            shapes3 = shapes2;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.MaterialThemeKt$MaterialTheme$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    MaterialThemeKt.a(colorScheme, shapes3, typography, composableLambdaImpl, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }
}
