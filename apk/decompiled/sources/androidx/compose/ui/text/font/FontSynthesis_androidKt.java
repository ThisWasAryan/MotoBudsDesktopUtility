package androidx.compose.ui.text.font;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class FontSynthesis_androidKt {
    /* JADX WARN: Code duplicated, block: B:17:0x002f  */
    public static final Object a(int i, Object obj, Font font, FontWeight fontWeight, int i2) {
        boolean z;
        if (!(obj instanceof android.graphics.Typeface)) {
            return obj;
        }
        boolean z2 = false;
        if (!(i == 1 || i == 2) || Intrinsics.a(font.b(), fontWeight)) {
            z = false;
        } else {
            FontWeight fontWeight2 = FontWeight.i;
            if (fontWeight.compareTo(fontWeight2) < 0 || Intrinsics.b(font.b().f, fontWeight2.f) >= 0) {
                z = false;
            } else {
                z = true;
            }
        }
        boolean z3 = (i == 1 || i == 3) && i2 != font.d();
        if (!z3 && !z) {
            return obj;
        }
        int i3 = z ? fontWeight.f : font.b().f;
        if (!z3 ? font.d() == 1 : i2 == 1) {
            z2 = true;
        }
        return TypefaceHelperMethodsApi28.a.a((android.graphics.Typeface) obj, i3, z2);
    }
}
