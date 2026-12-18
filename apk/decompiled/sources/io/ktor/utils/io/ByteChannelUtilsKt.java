package io.ktor.utils.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.w3;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlinx.coroutines.CopyableThrowable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-io"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class ByteChannelUtilsKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(ByteReadChannel byteReadChannel, WriterJob writerJob) {
        byteReadChannel.getClass();
        ByteChannel byteChannel = writerJob.a;
        w3 w3Var = new w3(byteReadChannel, 0);
        CloseToken closeToken = (CloseToken) byteChannel._closedCause;
        Throwable thA = null;
        if (closeToken != null) {
            Throwable th = closeToken.a;
            if (th != 0) {
                if (th instanceof CopyableThrowable) {
                    thA = ((CopyableThrowable) th).a();
                } else {
                    thA = th instanceof CancellationException ? kotlinx.coroutines.ExceptionsKt.a(((CancellationException) th).getMessage(), closeToken.a) : new ClosedByteChannelException(th);
                }
            }
            w3Var.i(thA);
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ByteChannel.i;
        while (!atomicReferenceFieldUpdater.compareAndSet(byteChannel, null, w3Var)) {
            if (atomicReferenceFieldUpdater.get(byteChannel) != null) {
                j.m("Only one invokeOnClose handler is supported per channel");
                return;
            }
        }
        CloseToken closeToken2 = (CloseToken) byteChannel._closedCause;
        if (closeToken2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = ByteChannel.i;
            while (!atomicReferenceFieldUpdater2.compareAndSet(byteChannel, w3Var, null)) {
                if (atomicReferenceFieldUpdater2.get(byteChannel) != w3Var) {
                    return;
                }
            }
            Throwable th2 = closeToken2.a;
            if (th2 != 0) {
                if (th2 instanceof CopyableThrowable) {
                    thA = ((CopyableThrowable) th2).a();
                } else {
                    thA = th2 instanceof CancellationException ? kotlinx.coroutines.ExceptionsKt.a(((CancellationException) th2).getMessage(), closeToken2.a) : new ClosedByteChannelException(th2);
                }
            }
            w3Var.i(thA);
        }
    }
}
