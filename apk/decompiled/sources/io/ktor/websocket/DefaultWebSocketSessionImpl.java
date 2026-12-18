package io.ktor.websocket;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.h9;
import defpackage.j;
import io.ktor.util.logging.LoggerJvmKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.Unconfined;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.io.Sink;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/websocket/DefaultWebSocketSessionImpl;", "Lio/ktor/websocket/DefaultWebSocketSession;", "Lio/ktor/websocket/WebSocketSession;", "Companion", "ktor-websockets"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DefaultWebSocketSessionImpl implements DefaultWebSocketSession, WebSocketSession {
    public static final /* synthetic */ AtomicReferenceFieldUpdater n;
    public static final /* synthetic */ AtomicIntegerFieldUpdater o;
    public static final /* synthetic */ AtomicIntegerFieldUpdater p;

    @NotNull
    private volatile /* synthetic */ int closed;
    public final WebSocketSession f;
    public final CompletableDeferred g;
    public final JobImpl h;
    public final CoroutineContext i;
    public final Channel j;
    public final Channel k;
    public final ArrayList l;
    public final Deferred m;

    @NotNull
    volatile /* synthetic */ Object pinger;

    @NotNull
    private volatile /* synthetic */ int started;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/websocket/DefaultWebSocketSessionImpl$Companion;", "", "Lio/ktor/websocket/Frame$Pong;", "EmptyPong", "Lio/ktor/websocket/Frame$Pong;", "ktor-websockets"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        new Frame.Pong(new byte[0], NonDisposableHandle.f);
        n = AtomicReferenceFieldUpdater.newUpdater(DefaultWebSocketSessionImpl.class, Object.class, "pinger");
        o = AtomicIntegerFieldUpdater.newUpdater(DefaultWebSocketSessionImpl.class, "closed");
        p = AtomicIntegerFieldUpdater.newUpdater(DefaultWebSocketSessionImpl.class, "started");
    }

    public DefaultWebSocketSessionImpl(WebSocketSession webSocketSession, long j, ChannelConfig channelConfig, ChannelConfig channelConfig2) {
        webSocketSession.getClass();
        channelConfig.getClass();
        channelConfig2.getClass();
        this.f = webSocketSession;
        this.pinger = null;
        CompletableDeferred completableDeferredA = CompletableDeferredKt.a(null);
        this.g = completableDeferredA;
        JobImpl jobImplA = JobKt.a();
        this.h = jobImplA;
        this.i = webSocketSession.getI().l0(Job.Key.f).G(jobImplA).G(new CoroutineName("ws-default"));
        Channel.Factory factory = Channel.e;
        this.j = WebSocketChannelsConfigKt.a(factory, channelConfig);
        this.k = WebSocketChannelsConfigKt.a(factory, channelConfig2);
        this.closed = 0;
        this.l = new ArrayList();
        this.started = 0;
        this.m = completableDeferredA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object a(DefaultWebSocketSessionImpl defaultWebSocketSessionImpl, Sink sink, Frame frame, ContinuationImpl continuationImpl) throws FrameTooBigException {
        DefaultWebSocketSessionImpl$checkMaxFrameSize$1 defaultWebSocketSessionImpl$checkMaxFrameSize$1;
        int i;
        WebSocketSession webSocketSession = defaultWebSocketSessionImpl.f;
        if (continuationImpl instanceof DefaultWebSocketSessionImpl$checkMaxFrameSize$1) {
            defaultWebSocketSessionImpl$checkMaxFrameSize$1 = (DefaultWebSocketSessionImpl$checkMaxFrameSize$1) continuationImpl;
            int i2 = defaultWebSocketSessionImpl$checkMaxFrameSize$1.l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                defaultWebSocketSessionImpl$checkMaxFrameSize$1.l = i2 - Integer.MIN_VALUE;
            } else {
                defaultWebSocketSessionImpl$checkMaxFrameSize$1 = new DefaultWebSocketSessionImpl$checkMaxFrameSize$1(defaultWebSocketSessionImpl, continuationImpl);
            }
        } else {
            defaultWebSocketSessionImpl$checkMaxFrameSize$1 = new DefaultWebSocketSessionImpl$checkMaxFrameSize$1(defaultWebSocketSessionImpl, continuationImpl);
        }
        Object obj = defaultWebSocketSessionImpl$checkMaxFrameSize$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = defaultWebSocketSessionImpl$checkMaxFrameSize$1.l;
        if (i3 == 0) {
            ResultKt.b(obj);
            int length = frame.c.length + (sink != null ? (int) sink.getH().h : 0);
            if (length <= webSocketSession.getF()) {
                return Unit.a;
            }
            if (sink != null) {
                sink.close();
            }
            CloseReason.Codes.Companion companion = CloseReason.Codes.g;
            StringBuilder sbP = e3.p("Frame is too big: ", length, ". Max size is ");
            sbP.append(webSocketSession.getF());
            CloseReason closeReason = new CloseReason((short) 1009, sbP.toString());
            defaultWebSocketSessionImpl$checkMaxFrameSize$1.i = length;
            defaultWebSocketSessionImpl$checkMaxFrameSize$1.l = 1;
            if (WebSocketSessionKt.a(defaultWebSocketSessionImpl, closeReason, defaultWebSocketSessionImpl$checkMaxFrameSize$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            i = length;
        } else {
            if (i3 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = defaultWebSocketSessionImpl$checkMaxFrameSize$1.i;
            ResultKt.b(obj);
        }
        throw new FrameTooBigException(i, null);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    /* JADX WARN: Code duplicated, block: B:28:0x0074  */
    /* JADX WARN: Code duplicated, block: B:31:0x0091  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b3 A[LOOP:0: B:39:0x00b1->B:40:0x00b3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009f, code lost:
    
        if (r12.e(r13, null, r0) == r1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ce, code lost:
    
        if (r7.u(r13, r0) == r1) goto L43;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:28:0x0074, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00ce -> B:14:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(io.ktor.websocket.DefaultWebSocketSessionImpl r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.DefaultWebSocketSessionImpl.b(io.ktor.websocket.DefaultWebSocketSessionImpl, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final void A1(long j) {
        this.f.A1(j);
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: G1 */
    public final long getF() {
        return this.f.getF();
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public final void T0(List list) {
        List list2;
        if (!p.compareAndSet(this, 0, 1)) {
            h9.y(this, " is already started.", "WebSocket session ");
            return;
        }
        Logger logger = DefaultWebSocketSessionKt.a;
        if (LoggerJvmKt.a(logger)) {
            StringBuilder sb = new StringBuilder("Starting default WebSocketSession(");
            sb.append(this);
            sb.append(") with negotiated extensions: ");
            list2 = list;
            sb.append(CollectionsKt.D(list2, null, null, null, null, 63));
            logger.j(sb.toString());
        } else {
            list2 = list;
        }
        this.l.addAll(list2);
        d();
        CoroutineName coroutineName = PingPongKt.a;
        Channel channel = this.k;
        channel.getClass();
        BufferedChannel bufferedChannelA = ChannelKt.a(5, 6, null);
        BuildersKt.c(this, PingPongKt.a, null, new PingPongKt$ponger$1(bufferedChannelA, channel, null), 2);
        CoroutineName coroutineName2 = DefaultWebSocketSessionKt.b;
        Unconfined unconfined = Dispatchers.b;
        coroutineName2.getClass();
        Job jobC = BuildersKt.c(this, CoroutineContext.Element.DefaultImpls.c(coroutineName2, unconfined), null, new DefaultWebSocketSessionImpl$runIncomingProcessor$1(this, bufferedChannelA, null), 2);
        CoroutineName coroutineName3 = DefaultWebSocketSessionKt.c;
        coroutineName3.getClass();
        BuildersKt.c(this, null, null, new DefaultWebSocketSessionImpl$start$2(jobC, BuildersKt.b(this, CoroutineContext.Element.DefaultImpls.c(coroutineName3, unconfined), CoroutineStart.i, new DefaultWebSocketSessionImpl$runOutgoingProcessor$1(this, null)), this, null), 3);
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final ReceiveChannel c() {
        return this.j;
    }

    public final void d() {
        SendChannel sendChannel = (SendChannel) n.getAndSet(this, null);
        if (sendChannel != null) {
            sendChannel.o(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(CloseReason closeReason, IOException iOException, ContinuationImpl continuationImpl) throws Throwable {
        DefaultWebSocketSessionImpl$sendCloseSequence$1 defaultWebSocketSessionImpl$sendCloseSequence$1;
        Throwable th;
        CloseReason closeReason2;
        if (continuationImpl instanceof DefaultWebSocketSessionImpl$sendCloseSequence$1) {
            defaultWebSocketSessionImpl$sendCloseSequence$1 = (DefaultWebSocketSessionImpl$sendCloseSequence$1) continuationImpl;
            int i = defaultWebSocketSessionImpl$sendCloseSequence$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                defaultWebSocketSessionImpl$sendCloseSequence$1.m = i - Integer.MIN_VALUE;
            } else {
                defaultWebSocketSessionImpl$sendCloseSequence$1 = new DefaultWebSocketSessionImpl$sendCloseSequence$1(this, continuationImpl);
            }
        } else {
            defaultWebSocketSessionImpl$sendCloseSequence$1 = new DefaultWebSocketSessionImpl$sendCloseSequence$1(this, continuationImpl);
        }
        Object obj = defaultWebSocketSessionImpl$sendCloseSequence$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = defaultWebSocketSessionImpl$sendCloseSequence$1.m;
        Channel channel = this.j;
        Channel channel2 = this.k;
        CompletableDeferred completableDeferred = this.g;
        Unit unit = Unit.a;
        if (i2 == 0) {
            ResultKt.b(obj);
            if (o.compareAndSet(this, 0, 1)) {
                Logger logger = DefaultWebSocketSessionKt.a;
                if (LoggerJvmKt.a(logger)) {
                    logger.j("Sending Close Sequence for session " + this + " with reason " + closeReason + " and exception " + iOException);
                }
                this.h.e();
                if (closeReason == null) {
                    CloseReason.Codes.Companion companion = CloseReason.Codes.g;
                    closeReason = new CloseReason((short) 1000, "");
                }
                try {
                    d();
                    short s = closeReason.a;
                    CloseReason.Codes.Companion companion2 = CloseReason.Codes.g;
                    if (s != 1006) {
                        SendChannel sendChannelR0 = this.f.r0();
                        Frame.Close close = new Frame.Close(closeReason);
                        defaultWebSocketSessionImpl$sendCloseSequence$1.i = iOException;
                        defaultWebSocketSessionImpl$sendCloseSequence$1.j = closeReason;
                        defaultWebSocketSessionImpl$sendCloseSequence$1.m = 1;
                        if (sendChannelR0.u(close, defaultWebSocketSessionImpl$sendCloseSequence$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        closeReason2 = closeReason;
                        closeReason = closeReason2;
                    }
                } catch (Throwable th2) {
                    CloseReason closeReason3 = closeReason;
                    th = th2;
                    closeReason2 = closeReason3;
                    completableDeferred.b1(closeReason2);
                    if (iOException != null) {
                        channel2.o(iOException);
                        channel.o(iOException);
                    }
                    throw th;
                }
            }
            return unit;
        }
        if (i2 != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        closeReason2 = defaultWebSocketSessionImpl$sendCloseSequence$1.j;
        iOException = defaultWebSocketSessionImpl$sendCloseSequence$1.i;
        try {
            ResultKt.b(obj);
            closeReason = closeReason2;
        } catch (Throwable th3) {
            th = th3;
            completableDeferred.b1(closeReason2);
            if (iOException != null) {
                channel2.o(iOException);
                channel.o(iOException);
            }
            throw th;
        }
        completableDeferred.b1(closeReason);
        if (iOException != null) {
            channel2.o(iOException);
            channel.o(iOException);
        }
        return unit;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final Object g(Continuation continuation) {
        Object objG = this.f.g(continuation);
        return objG == CoroutineSingletons.f ? objG : Unit.a;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
    public final CoroutineContext getI() {
        return this.i;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final SendChannel r0() {
        return this.k;
    }
}
