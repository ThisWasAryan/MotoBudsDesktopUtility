package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/ButtonDefaults;", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ButtonDefaults {
    public static final PaddingValuesImpl a = new PaddingValuesImpl(24.0f, 8.0f, 24.0f, 8.0f);
    public static final PaddingValuesImpl b = new PaddingValuesImpl(12.0f, 8.0f, 12.0f, 8.0f);
    public static final float c = 58.0f;
    public static final float d = 40.0f;
    public static final float e = 8.0f;

    public static ButtonColors a(long j, long j2, Composer composer, int i) {
        ButtonColors buttonColors;
        composer.e(-339300779);
        long j3 = (i & 2) != 0 ? Color.g : j2;
        long j4 = Color.g;
        ColorScheme colorSchemeA = MaterialTheme.a(composer);
        ButtonColors buttonColors2 = colorSchemeA.K;
        if (buttonColors2 == null) {
            long jC = ColorSchemeKt.c(colorSchemeA, ColorSchemeKeyTokens.m);
            long jC2 = ColorSchemeKt.c(colorSchemeA, ColorSchemeKeyTokens.i);
            ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.j;
            ButtonColors buttonColors3 = new ButtonColors(jC, jC2, Color.b(0.12f, ColorSchemeKt.c(colorSchemeA, colorSchemeKeyTokens)), Color.b(0.38f, ColorSchemeKt.c(colorSchemeA, colorSchemeKeyTokens)));
            colorSchemeA.K = buttonColors3;
            buttonColors = buttonColors3;
        } else {
            buttonColors = buttonColors2;
        }
        ButtonColors buttonColorsA = buttonColors.a(j, j3, j4, j4);
        composer.G();
        return buttonColorsA;
    }

    public static ButtonColors b(long j, long j2, Composer composer, int i) {
        ButtonColors buttonColors;
        composer.e(-1778526249);
        long j3 = (i & 2) != 0 ? Color.g : j2;
        long j4 = Color.g;
        ColorScheme colorSchemeA = MaterialTheme.a(composer);
        ButtonColors buttonColors2 = colorSchemeA.L;
        if (buttonColors2 == null) {
            long j5 = Color.f;
            ButtonColors buttonColors3 = new ButtonColors(j5, ColorSchemeKt.c(colorSchemeA, ColorSchemeKeyTokens.m), j5, Color.b(0.38f, ColorSchemeKt.c(colorSchemeA, ColorSchemeKeyTokens.j)));
            colorSchemeA.L = buttonColors3;
            buttonColors = buttonColors3;
        } else {
            buttonColors = buttonColors2;
        }
        ButtonColors buttonColorsA = buttonColors.a(j, j3, j4, j4);
        composer.G();
        return buttonColorsA;
    }

    public static ButtonColors c(long j, long j2, Composer composer, int i) {
        composer.e(-1402274782);
        long j3 = (i & 1) != 0 ? Color.f : j;
        long j4 = Color.f;
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.j;
        long jB = Color.b(0.38f, ColorSchemeKt.d(colorSchemeKeyTokens, composer));
        ColorScheme colorSchemeA = MaterialTheme.a(composer);
        ButtonColors buttonColors = colorSchemeA.M;
        if (buttonColors == null) {
            long j5 = Color.f;
            ButtonColors buttonColors2 = new ButtonColors(j5, ColorSchemeKt.c(colorSchemeA, ColorSchemeKeyTokens.m), j5, Color.b(0.38f, ColorSchemeKt.c(colorSchemeA, colorSchemeKeyTokens)));
            colorSchemeA.M = buttonColors2;
            buttonColors = buttonColors2;
        }
        ButtonColors buttonColorsA = buttonColors.a(j3, j2, j4, jB);
        composer.G();
        return buttonColorsA;
    }
}
