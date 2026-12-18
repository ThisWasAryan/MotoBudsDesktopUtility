package androidx.compose.foundation.layout;

import androidx.core.graphics.Insets;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class WindowInsets_androidKt {
    public static final InsetsValues a(Insets insets) {
        return new InsetsValues(insets.a, insets.b, insets.c, insets.d);
    }
}
