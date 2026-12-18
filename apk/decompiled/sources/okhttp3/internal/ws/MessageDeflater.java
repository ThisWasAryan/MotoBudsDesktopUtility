package okhttp3.internal.ws;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.Closeable;
import java.util.zip.Deflater;
import kotlin.Metadata;
import okio.Buffer;
import okio.DeflaterSink;
import okio.RealBufferedSink;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/ws/MessageDeflater;", "Ljava/io/Closeable;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class MessageDeflater implements Closeable {
    public final boolean f;
    public final Buffer g;
    public final Deflater h;
    public final DeflaterSink i;

    public MessageDeflater(boolean z) {
        this.f = z;
        Buffer buffer = new Buffer();
        this.g = buffer;
        Deflater deflater = new Deflater(-1, true);
        this.h = deflater;
        this.i = new DeflaterSink(new RealBufferedSink(buffer), deflater);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        this.i.close();
    }
}
