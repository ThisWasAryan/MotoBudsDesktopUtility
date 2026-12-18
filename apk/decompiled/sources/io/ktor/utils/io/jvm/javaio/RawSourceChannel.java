package io.ktor.utils.io.jvm.javaio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.d8;
import defpackage.j;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.CloseToken;
import io.ktor.utils.io.ClosedByteChannelException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CopyableThrowable;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobImpl;
import kotlinx.io.Buffer;
import kotlinx.io.RawSource;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/utils/io/jvm/javaio/RawSourceChannel;", "Lio/ktor/utils/io/ByteReadChannel;", "ktor-io"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class RawSourceChannel implements ByteReadChannel {
    public final RawSource b;
    public CloseToken c;
    public final Buffer d = new Buffer();
    public final JobImpl e;
    public final CoroutineContext f;

    public RawSourceChannel(RawSource rawSource, CoroutineContext coroutineContext) {
        this.b = rawSource;
        JobImpl jobImpl = new JobImpl((Job) coroutineContext.F(Job.Key.f));
        this.e = jobImpl;
        this.f = coroutineContext.G(jobImpl).G(new CoroutineName("RawSourceChannel"));
        jobImpl.O(true, true, new d8(20, this));
    }

    @Override // io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel
    public final void b(Throwable th) throws Exception {
        if (this.c != null) {
            return;
        }
        CancellationException cancellationExceptionA = null;
        if (th != null) {
            cancellationExceptionA = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationExceptionA == null) {
                String message = th.getMessage();
                if (message == null) {
                    message = "Channel was cancelled";
                }
                cancellationExceptionA = ExceptionsKt.a(message, th);
            }
        }
        this.e.i(cancellationExceptionA);
        if (this.c != null) {
            return;
        }
        this.c = new CloseToken(cancellationExceptionA);
        this.b.close();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel
    public final Throwable c() {
        Throwable th;
        CloseToken closeToken = this.c;
        if (closeToken == null || (th = closeToken.a) == 0) {
            return null;
        }
        if (th instanceof CopyableThrowable) {
            return ((CopyableThrowable) th).a();
        }
        return th instanceof CancellationException ? ExceptionsKt.a(((CancellationException) th).getMessage(), th) : new ClosedByteChannelException(th);
    }

    @Override // io.ktor.utils.io.ByteReadChannel
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Buffer getD() {
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.utils.io.ByteReadChannel
    public final Object e(int i, ContinuationImpl continuationImpl) throws Throwable {
        RawSourceChannel$awaitContent$1 rawSourceChannel$awaitContent$1;
        if (continuationImpl instanceof RawSourceChannel$awaitContent$1) {
            rawSourceChannel$awaitContent$1 = (RawSourceChannel$awaitContent$1) continuationImpl;
            int i2 = rawSourceChannel$awaitContent$1.l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rawSourceChannel$awaitContent$1.l = i2 - Integer.MIN_VALUE;
            } else {
                rawSourceChannel$awaitContent$1 = new RawSourceChannel$awaitContent$1(this, continuationImpl);
            }
        } else {
            rawSourceChannel$awaitContent$1 = new RawSourceChannel$awaitContent$1(this, continuationImpl);
        }
        Object obj = rawSourceChannel$awaitContent$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = rawSourceChannel$awaitContent$1.l;
        Buffer buffer = this.d;
        if (i3 == 0) {
            ResultKt.b(obj);
            if (this.c != null) {
                Throwable thC = c();
                if (thC == null) {
                    return Boolean.valueOf(buffer.h >= ((long) i));
                }
                throw thC;
            }
            RawSourceChannel$awaitContent$2 rawSourceChannel$awaitContent$2 = new RawSourceChannel$awaitContent$2(this, i, null);
            rawSourceChannel$awaitContent$1.i = i;
            rawSourceChannel$awaitContent$1.l = 1;
            if (BuildersKt.f(this.f, rawSourceChannel$awaitContent$2, rawSourceChannel$awaitContent$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = rawSourceChannel$awaitContent$1.i;
            ResultKt.b(obj);
        }
        return Boolean.valueOf(buffer.h >= ((long) i));
    }

    @Override // io.ktor.utils.io.ByteReadChannel
    public final boolean f() {
        return this.c != null && this.d.o();
    }
}
