package io.ktor.utils.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CopyableThrowable;
import kotlinx.io.RawSink;
import kotlinx.io.RealSink;
import kotlinx.io.Sink;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/utils/io/SinkByteWriteChannel;", "Lio/ktor/utils/io/ByteWriteChannel;", "ktor-io"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SinkByteWriteChannel implements ByteWriteChannel {
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(SinkByteWriteChannel.class, Object.class, "closed");
    public final RealSink b;

    @NotNull
    volatile /* synthetic */ Object closed = null;

    public SinkByteWriteChannel(RawSink rawSink) {
        this.b = new RealSink(rawSink);
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public final void b(Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        CloseToken closeToken = th == null ? CloseTokenKt.a : new CloseToken(th);
        do {
            atomicReferenceFieldUpdater = c;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, closeToken)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.ktor.utils.io.ByteWriteChannel
    public final Throwable c() {
        Throwable th;
        CloseToken closeToken = (CloseToken) this.closed;
        if (closeToken == null || (th = closeToken.a) == 0) {
            return null;
        }
        if (th instanceof CopyableThrowable) {
            return ((CopyableThrowable) th).a();
        }
        return th instanceof CancellationException ? kotlinx.coroutines.ExceptionsKt.a(((CancellationException) th).getMessage(), closeToken.a) : new ClosedByteChannelException(th);
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public final Object g(Continuation continuation) throws IOException {
        ((RealSink) j()).flush();
        return Unit.a;
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public final Object h(Continuation continuation) throws IOException {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Unit unit;
        ((RealSink) j()).flush();
        do {
            atomicReferenceFieldUpdater = c;
            boolean zCompareAndSet = atomicReferenceFieldUpdater.compareAndSet(this, null, CloseTokenKt.a);
            unit = Unit.a;
            if (zCompareAndSet) {
                return unit;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return unit;
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public final boolean i() {
        return this.closed != null;
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public final Sink j() throws Throwable {
        if (!i()) {
            return this.b;
        }
        Throwable thC = c();
        if (thC == null) {
            throw new IOException("Channel is closed for write");
        }
        throw thC;
    }
}
