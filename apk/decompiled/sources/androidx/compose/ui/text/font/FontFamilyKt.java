package androidx.compose.ui.text.font;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class FontFamilyKt {
    public static final FontListFontFamily a(Font... fontArr) {
        List listAsList = Arrays.asList(fontArr);
        listAsList.getClass();
        return new FontListFontFamily(listAsList);
    }
}
