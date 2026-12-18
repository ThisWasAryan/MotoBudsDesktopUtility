package kotlinx.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-io-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class JvmCoreKt {
    public static final /* synthetic */ int a = 0;

    static {
        System.lineSeparator().getClass();
    }

    public static final RawSink a(OutputStream outputStream) {
        return new OutputStreamSink(outputStream);
    }

    public static final RawSource b(InputStream inputStream) {
        inputStream.getClass();
        return new InputStreamSource(inputStream);
    }
}
