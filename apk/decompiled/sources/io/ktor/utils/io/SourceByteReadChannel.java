package io.ktor.utils.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CopyableThrowable;
import kotlinx.io.Buffer;
import kotlinx.io.Source;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/utils/io/SourceByteReadChannel;", "Lio/ktor/utils/io/ByteReadChannel;", "Lio/ktor/utils/io/CloseToken;", "closed", "Lio/ktor/utils/io/CloseToken;", "ktor-io"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SourceByteReadChannel implements ByteReadChannel {
    public final Source b;

    @Nullable
    private volatile CloseToken closed;

    public SourceByteReadChannel(Source source) {
        source.getClass();
        this.b = source;
    }

    @Override // io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel
    public final void b(Throwable th) throws Exception {
        String message;
        if (this.closed != null) {
            return;
        }
        this.b.close();
        if (th == null || (message = th.getMessage()) == null) {
            message = "Channel was cancelled";
        }
        this.closed = new CloseToken(new IOException(message, th));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel
    public final Throwable c() {
        Throwable th;
        CloseToken closeToken = this.closed;
        if (closeToken == null || (th = closeToken.a) == 0) {
            return null;
        }
        if (th instanceof CopyableThrowable) {
            return ((CopyableThrowable) th).a();
        }
        return th instanceof CancellationException ? kotlinx.coroutines.ExceptionsKt.a(((CancellationException) th).getMessage(), closeToken.a) : new ClosedByteChannelException(th);
    }

    @Override // io.ktor.utils.io.ByteReadChannel
    /* JADX INFO: renamed from: d */
    public final Buffer getB() throws Throwable {
        Throwable thC = c();
        if (thC == null) {
            return this.b.getH();
        }
        throw thC;
    }

    @Override // io.ktor.utils.io.ByteReadChannel
    public final Object e(int i, ContinuationImpl continuationImpl) throws Throwable {
        Throwable thC = c();
        if (thC == null) {
            return Boolean.valueOf(this.b.t(i));
        }
        throw thC;
    }

    @Override // io.ktor.utils.io.ByteReadChannel
    public final boolean f() {
        return this.b.o();
    }
}
