package io.ktor.network.sockets;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.network.selector.SelectableBase;
import io.ktor.utils.io.ChannelJob;
import io.ktor.utils.io.ReaderJob;
import io.ktor.utils.io.WriterJob;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobSupport;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003R#\u0010\t\u001a\u00020\u0006*\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u00048Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR%\u0010\r\u001a\u0004\u0018\u00010\n*\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u00048Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lio/ktor/network/sockets/SocketBase;", "Lio/ktor/network/sockets/ReadWriteSocket;", "Lio/ktor/network/selector/SelectableBase;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/atomicfu/AtomicRef;", "Lio/ktor/utils/io/ChannelJob;", "", "getCompletedOrNotStarted", "(Lkotlinx/atomicfu/AtomicRef;)Z", "completedOrNotStarted", "", "getException", "(Lkotlinx/atomicfu/AtomicRef;)Ljava/lang/Throwable;", "exception", "ktor-network"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class SocketBase extends SelectableBase implements ReadWriteSocket, CoroutineScope {
    public static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(SocketBase.class, "closeFlag");
    public static final /* synthetic */ AtomicIntegerFieldUpdater h = AtomicIntegerFieldUpdater.newUpdater(SocketBase.class, "actualCloseFlag");

    @NotNull
    private volatile /* synthetic */ int actualCloseFlag;

    @NotNull
    private volatile /* synthetic */ int closeFlag;

    @NotNull
    volatile /* synthetic */ Object readerJob;

    @NotNull
    volatile /* synthetic */ Object writerJob;

    /* JADX INFO: renamed from: io.ktor.network.sockets.SocketBase$close$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "io.ktor.network.sockets.SocketBase$close$1", f = "SocketBase.kt", l = {42}, m = "invokeSuspend", v = 1)
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SocketBase.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            if (i == 0) {
                ResultKt.b(obj);
                ReaderJob readerJob = (ReaderJob) SocketBase.this.readerJob;
                if (readerJob != null) {
                    this.j = 1;
                    if (readerJob.b(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
            }
            WriterJob writerJob = (WriterJob) SocketBase.this.writerJob;
            if (writerJob != null) {
                ((JobSupport) writerJob.b).i(null);
            }
            SocketBase.this.f();
            return Unit.a;
        }
    }

    static {
        AtomicReferenceFieldUpdater.newUpdater(SocketBase.class, Object.class, "readerJob");
        AtomicReferenceFieldUpdater.newUpdater(SocketBase.class, Object.class, "writerJob");
    }

    @Override // kotlinx.coroutines.DisposableHandle
    public final void b() {
        close();
    }

    @Override // io.ktor.network.selector.SelectableBase, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (g.compareAndSet(this, 0, 1)) {
            kotlinx.coroutines.BuildersKt.c(this, new CoroutineName("socket-close"), null, new AnonymousClass1(null), 2);
        }
    }

    public abstract Throwable e();

    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:36:0x0078  */
    public final void f() {
        Throwable cause;
        Throwable cause2;
        CancellationException cancellationExceptionR;
        CancellationException cancellationExceptionR2;
        if (this.closeFlag != 0) {
            ChannelJob channelJob = (ChannelJob) this.readerJob;
            if (channelJob == null || channelJob.getB().x1()) {
                ChannelJob channelJob2 = (ChannelJob) this.writerJob;
                if ((channelJob2 == null || channelJob2.getB().x1()) && h.compareAndSet(this, 0, 1)) {
                    ChannelJob channelJob3 = (ChannelJob) this.readerJob;
                    if (channelJob3 == null) {
                        cause = null;
                    } else {
                        if (!channelJob3.getB().isCancelled()) {
                            channelJob3 = null;
                        }
                        if (channelJob3 == null || (cancellationExceptionR2 = channelJob3.getB().R()) == null) {
                            cause = null;
                        } else {
                            cause = cancellationExceptionR2.getCause();
                        }
                    }
                    ChannelJob channelJob4 = (ChannelJob) this.writerJob;
                    if (channelJob4 == null) {
                        cause2 = null;
                    } else {
                        if (!channelJob4.getB().isCancelled()) {
                            channelJob4 = null;
                        }
                        if (channelJob4 == null || (cancellationExceptionR = channelJob4.getB().R()) == null) {
                            cause2 = null;
                        } else {
                            cause2 = cancellationExceptionR.getCause();
                        }
                    }
                    Throwable thE = e();
                    if (cause == null) {
                        cause = cause2;
                    } else if (cause2 != null && cause != cause2) {
                        ExceptionsKt.a(cause, cause2);
                    }
                    if (cause != null) {
                        if (thE != null && cause != thE) {
                            ExceptionsKt.a(cause, thE);
                        }
                        thE = cause;
                    }
                    thE.getClass();
                    throw null;
                }
            }
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: getCoroutineContext */
    public final CoroutineContext getG() {
        return null;
    }
}
