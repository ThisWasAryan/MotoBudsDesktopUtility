package coil3.network;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.IOException;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Buffer;
import okio.BufferedSource;
import okio.FileSystem;
import okio.Okio;
import okio.Path;
import okio.RealBufferedSink;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0083@\u0018\u00002\u00020\u0001\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0004"}, d2 = {"Lcoil3/network/SourceResponseBody;", "Lcoil3/network/NetworkResponseBody;", "source", "Lokio/BufferedSource;", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@JvmInline
@SourceDebugExtension
final class SourceResponseBody implements NetworkResponseBody {
    public final BufferedSource f;

    @Override // coil3.network.NetworkResponseBody
    public final void U0(FileSystem fileSystem, Path path) throws Throwable {
        BufferedSource bufferedSource = this.f;
        RealBufferedSink realBufferedSinkB = Okio.b(fileSystem.M(path, false));
        try {
            new Long(bufferedSource.u1(realBufferedSinkB));
            try {
                realBufferedSinkB.close();
                th = null;
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                realBufferedSinkB.close();
            } catch (Throwable th3) {
                ExceptionsKt.a(th, th3);
            }
        }
        if (th != null) {
            throw th;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f.close();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof SourceResponseBody) {
            return this.f.equals(((SourceResponseBody) obj).f);
        }
        return false;
    }

    public final int hashCode() {
        return this.f.hashCode();
    }

    public final String toString() {
        return "SourceResponseBody(source=" + this.f + ')';
    }

    @Override // coil3.network.NetworkResponseBody
    public final void v(Buffer buffer) {
        this.f.u1(buffer);
    }
}
