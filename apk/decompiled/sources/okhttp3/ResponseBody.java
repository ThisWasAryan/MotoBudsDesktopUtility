package okhttp3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.y5;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal._UtilCommonKt;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lokhttp3/ResponseBody;", "Ljava/io/Closeable;", "BomAwareReader", "Companion", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class ResponseBody implements Closeable {
    public static final ResponseBody$Companion$asResponseBody$1 f;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/ResponseBody$BomAwareReader;", "Ljava/io/Reader;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class BomAwareReader extends Reader {
        public boolean f;
        public InputStreamReader g;

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            this.f = true;
            InputStreamReader inputStreamReader = this.g;
            inputStreamReader.getClass();
            inputStreamReader.close();
        }

        @Override // java.io.Reader
        public final int read(char[] cArr, int i, int i2) throws IOException {
            cArr.getClass();
            if (this.f) {
                y5.j("Stream closed");
                return 0;
            }
            InputStreamReader inputStreamReader = this.g;
            if (inputStreamReader != null) {
                return inputStreamReader.read(cArr, i, i2);
            }
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lokhttp3/ResponseBody$Companion;", "", "Lokhttp3/ResponseBody;", "EMPTY", "Lokhttp3/ResponseBody;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [okhttp3.ResponseBody$Companion$asResponseBody$1] */
    static {
        ByteString byteString = ByteString.i;
        byteString.getClass();
        final Buffer buffer = new Buffer();
        buffer.g0(byteString);
        final long length = byteString.f.length;
        final MediaType mediaType = null;
        f = new ResponseBody() { // from class: okhttp3.ResponseBody$Companion$asResponseBody$1
            @Override // okhttp3.ResponseBody
            public final BufferedSource I1() {
                return buffer;
            }

            @Override // okhttp3.ResponseBody
            /* JADX INFO: renamed from: a, reason: from getter */
            public final long getH() {
                return length;
            }

            @Override // okhttp3.ResponseBody
            /* JADX INFO: renamed from: c, reason: from getter */
            public final MediaType getG() {
                return mediaType;
            }
        };
    }

    public abstract BufferedSource I1();

    /* JADX INFO: renamed from: a */
    public abstract long getH();

    /* JADX INFO: renamed from: c */
    public abstract MediaType getG();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        _UtilCommonKt.b(I1());
    }
}
