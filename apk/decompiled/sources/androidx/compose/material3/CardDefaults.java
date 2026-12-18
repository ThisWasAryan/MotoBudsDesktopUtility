package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/CardDefaults;", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CardDefaults {
    public static CardColors a(long j, Composer composer) {
        composer.e(-1589582123);
        long jB = ColorSchemeKt.b(j, composer);
        long j2 = Color.g;
        long jB2 = Color.b(0.38f, jB);
        ColorScheme colorSchemeA = MaterialTheme.a(composer);
        CardColors cardColors = colorSchemeA.N;
        if (cardColors == null) {
            ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.p;
            CardColors cardColors2 = new CardColors(ColorSchemeKt.c(colorSchemeA, colorSchemeKeyTokens), ColorSchemeKt.a(colorSchemeA, ColorSchemeKt.c(colorSchemeA, colorSchemeKeyTokens)), ColorKt.e(Color.b(0.38f, ColorSchemeKt.c(colorSchemeA, colorSchemeKeyTokens)), ColorSchemeKt.f(colorSchemeA, 0.0f)), Color.b(0.38f, ColorSchemeKt.a(colorSchemeA, ColorSchemeKt.c(colorSchemeA, colorSchemeKeyTokens))));
            colorSchemeA.N = cardColors2;
            cardColors = cardColors2;
        }
        long j3 = j != j2 ? j : cardColors.a;
        long j4 = jB != j2 ? jB : cardColors.b;
        long j5 = j2 != j2 ? j2 : cardColors.c;
        if (jB2 == j2) {
            jB2 = cardColors.d;
        }
        CardColors cardColors3 = new CardColors(j3, j4, j5, jB2);
        composer.G();
        return cardColors3;
    }

    public static CardElevation b(int i, Composer composer) {
        composer.e(-574898487);
        CardElevation cardElevation = new CardElevation((i & 1) != 0 ? 0.0f : 6.0f, 0.0f, 0.0f, 1.0f, 6.0f, 0.0f);
        composer.G();
        return cardElevation;
    }
}
