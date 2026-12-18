package androidx.compose.material3;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.PrimaryNavigationTabTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0005²\u0006\f\u0010\u0003\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010\u0004\u001a\u00020\u00028\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material3/TabRowDefaults;", "", "Landroidx/compose/ui/unit/Dp;", "currentTabWidth", "indicatorOffset", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TabRowDefaults {
    public static final TabRowDefaults a = new TabRowDefaults();

    public static Modifier b(final TabPosition tabPosition) {
        return ComposedModifierKt.a(Modifier.Companion.f, InspectableValueKt.a(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.material3.TabRowDefaults$tabIndicatorOffset$2
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object g(Object obj, Object obj2, Object obj3) {
                Composer composer = (Composer) obj2;
                ((Number) obj3).intValue();
                composer.e(-1541271084);
                TabPosition tabPosition2 = tabPosition;
                float f = tabPosition2.b;
                CubicBezierEasing cubicBezierEasing = EasingKt.a;
                State stateA = AnimateAsStateKt.a(f, AnimationSpecKt.d(250, 0, cubicBezierEasing, 2), composer, 0, 12);
                Modifier modifierN = SizeKt.n(OffsetKt.c(SizeKt.q(((Modifier) obj).K(SizeKt.a), Alignment.Companion.f, 2), ((Dp) AnimateAsStateKt.a(tabPosition2.a, AnimationSpecKt.d(250, 0, cubicBezierEasing, 2), composer, 0, 12).getF()).f, 2), ((Dp) stateA.getF()).f);
                composer.G();
                return modifierN;
            }
        });
    }

    public final void a(final Modifier modifier, float f, long j, Composer composer, final int i, final int i2) {
        float f2;
        long jD;
        final float f3;
        final long j2;
        ComposerImpl composerImplO = composer.o(-1498258020);
        int i3 = (composerImplO.I(modifier) ? 4 : 2) | i;
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerImplO.g(f) ? 32 : 16;
        }
        if (((i3 | (((i2 & 4) == 0 && composerImplO.i(j)) ? 256 : 128)) & 147) == 146 && composerImplO.r()) {
            composerImplO.v();
            f3 = f;
            j2 = j;
        } else {
            composerImplO.n0();
            if ((i & 1) == 0 || composerImplO.Z()) {
                if (i4 != 0) {
                    RoundedCornerShape roundedCornerShape = PrimaryNavigationTabTokens.a;
                    f2 = 3.0f;
                } else {
                    f2 = f;
                }
                if ((i2 & 4) != 0) {
                    RoundedCornerShape roundedCornerShape2 = PrimaryNavigationTabTokens.a;
                    jD = ColorSchemeKt.d(ColorSchemeKeyTokens.m, composerImplO);
                }
                composerImplO.U();
                BoxKt.a(BackgroundKt.a(SizeKt.c(modifier.K(SizeKt.a), f2), jD, RectangleShapeKt.a), composerImplO, 0);
                f3 = f2;
                j2 = jD;
            } else {
                composerImplO.v();
                f2 = f;
            }
            jD = j;
            composerImplO.U();
            BoxKt.a(BackgroundKt.a(SizeKt.c(modifier.K(SizeKt.a), f2), jD, RectangleShapeKt.a), composerImplO, 0);
            f3 = f2;
            j2 = jD;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TabRowDefaults$SecondaryIndicator$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    this.g.a(modifier, f3, j2, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }
}
