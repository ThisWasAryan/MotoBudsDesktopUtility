package kotlinx.io.files;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002*\n\u0010\u0001\"\u00020\u00002\u00020\u0000¨\u0006\u0002"}, d2 = {"Ljava/io/FileNotFoundException;", "FileNotFoundException", "kotlinx-io-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class FileSystemJvmKt {
    public static final Lazy a = LazyKt.b(new a());

    static {
        String property = System.getProperty("java.io.tmpdir");
        property.getClass();
        int i = PathsJvmKt.a;
        new File(property);
    }
}
