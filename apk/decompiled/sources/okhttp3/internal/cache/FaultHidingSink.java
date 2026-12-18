package okhttp3.internal.cache;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.EOFException;
import java.io.IOException;
import kotlin.Metadata;
import okio.Buffer;
import okio.ForwardingSink;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0010\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/cache/FaultHidingSink;", "Lokio/ForwardingSink;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public class FaultHidingSink extends ForwardingSink {
    public boolean g;

    @Override // okio.ForwardingSink, okio.Sink
    public final void X0(Buffer buffer, long j) throws EOFException {
        buffer.getClass();
        if (this.g) {
            buffer.skip(j);
            return;
        }
        try {
            this.f.X0(buffer, j);
        } catch (IOException unused) {
            this.g = true;
            throw null;
        }
    }

    @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            super.close();
        } catch (IOException unused) {
            this.g = true;
            throw null;
        }
    }

    @Override // okio.ForwardingSink, okio.Sink, java.io.Flushable
    public final void flush() {
        if (this.g) {
            return;
        }
        try {
            super.flush();
        } catch (IOException unused) {
            this.g = true;
            throw null;
        }
    }
}
