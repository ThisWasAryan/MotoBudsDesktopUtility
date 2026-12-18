package kotlinx.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\n\u0010\u0001\"\u00020\u00002\u00020\u0000*\n\u0010\u0003\"\u00020\u00022\u00020\u0002¨\u0006\u0004"}, d2 = {"Ljava/io/IOException;", "IOException", "Ljava/io/EOFException;", "EOFException", "kotlinx-io-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class _JvmPlatformKt {
    static {
        String property = System.getProperty("os.name");
        if (property != null) {
            StringsKt.S(property, "Windows", false);
        }
    }
}
