package kotlinx.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-io-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SourcesJvmKt {
    public static final int a(Source source, ByteBuffer byteBuffer) {
        source.getClass();
        byteBuffer.getClass();
        if (source.getH().h == 0) {
            source.t(8192L);
            if (source.getH().h == 0) {
                return -1;
            }
        }
        return BuffersJvmKt.a(source.getH(), byteBuffer);
    }
}
