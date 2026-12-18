package okhttp3.internal.connection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import okio.RealBufferedSink;
import okio.RealBufferedSource;
import okio.Sink;
import okio.Socket;
import okio.Source;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"okhttp3/internal/connection/BufferedSocketKt$asBufferedSocket$1", "Lokhttp3/internal/connection/BufferedSocket;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class BufferedSocketKt$asBufferedSocket$1 implements BufferedSocket {
    public final Socket f;
    public final RealBufferedSource g;
    public final RealBufferedSink h;

    public BufferedSocketKt$asBufferedSocket$1(Socket socket) {
        this.f = socket;
        this.g = Okio.c(socket.b());
        this.h = Okio.b(socket.a());
    }

    @Override // okhttp3.internal.connection.BufferedSocket, okio.Socket
    public final BufferedSink a() {
        return this.h;
    }

    @Override // okhttp3.internal.connection.BufferedSocket, okio.Socket
    public final BufferedSource b() {
        return this.g;
    }

    @Override // okio.Socket
    public final void cancel() {
        this.f.cancel();
    }

    @Override // okio.Socket
    public final Sink a() {
        return this.h;
    }

    @Override // okio.Socket
    public final Source b() {
        return this.g;
    }
}
