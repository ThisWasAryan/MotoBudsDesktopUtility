package androidx.compose.ui.geometry;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui-geometry_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class RoundRectKt {
    public static final boolean a(RoundRect roundRect) {
        long j = roundRect.e;
        long j2 = roundRect.h;
        long j3 = roundRect.g;
        long j4 = roundRect.f;
        float fB = CornerRadius.b(j);
        long j5 = roundRect.e;
        return fB == CornerRadius.c(j5) && CornerRadius.b(j5) == CornerRadius.b(j4) && CornerRadius.b(j5) == CornerRadius.c(j4) && CornerRadius.b(j5) == CornerRadius.b(j3) && CornerRadius.b(j5) == CornerRadius.c(j3) && CornerRadius.b(j5) == CornerRadius.b(j2) && CornerRadius.b(j5) == CornerRadius.c(j2);
    }
}
