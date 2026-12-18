package coil3.disk;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.c;
import java.io.IOException;
import kotlin.Metadata;
import okio.Buffer;
import okio.Sink;
import okio.Timeout;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/disk/FaultHidingSink;", "Lokio/Sink;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class FaultHidingSink implements Sink {
    public final Sink f;
    public final c g;
    public boolean h;

    public FaultHidingSink(Sink sink, c cVar) {
        this.f = sink;
        this.g = cVar;
    }

    @Override // okio.Sink
    public final void X0(Buffer buffer, long j) throws IOException {
        if (this.h) {
            buffer.skip(j);
            return;
        }
        try {
            this.f.X0(buffer, j);
        } catch (IOException e) {
            this.h = true;
            this.g.i(e);
        }
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        try {
            this.f.close();
        } catch (IOException e) {
            this.h = true;
            this.g.i(e);
        }
    }

    @Override // okio.Sink, java.io.Flushable
    public final void flush() throws IOException {
        try {
            this.f.flush();
        } catch (IOException e) {
            this.h = true;
            this.g.i(e);
        }
    }

    @Override // okio.Sink
    /* JADX INFO: renamed from: q */
    public final Timeout getG() {
        return this.f.getG();
    }
}
