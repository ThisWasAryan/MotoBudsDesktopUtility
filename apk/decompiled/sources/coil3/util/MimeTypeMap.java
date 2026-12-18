package coil3.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.annotation.InternalCoilApi;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/util/MimeTypeMap;", "", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@InternalCoilApi
public final class MimeTypeMap {
    public static String a(String str) {
        if (StringsKt.B(str)) {
            return null;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (String) MimeTypesKt.a.get(lowerCase);
        return str2 == null ? android.webkit.MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase) : str2;
    }

    public static String b(String str) {
        if (StringsKt.B(str)) {
            return null;
        }
        String strZ = StringsKt.Z(StringsKt.Z(str, '#'), '?');
        return a(StringsKt.W('.', StringsKt.W('/', strZ, strZ), ""));
    }
}
