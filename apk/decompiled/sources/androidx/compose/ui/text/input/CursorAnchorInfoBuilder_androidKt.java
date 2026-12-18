package androidx.compose.ui.text.input;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.Rect;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class CursorAnchorInfoBuilder_androidKt {
    public static final boolean a(Rect rect, float f, float f2) {
        float f3 = rect.a;
        if (f > rect.c || f3 > f) {
            return false;
        }
        return f2 <= rect.d && rect.b <= f2;
    }
}
