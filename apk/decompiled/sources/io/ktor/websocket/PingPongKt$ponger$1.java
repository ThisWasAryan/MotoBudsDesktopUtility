package io.ktor.websocket;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.websocket.PingPongKt$ponger$1", f = "PingPong.kt", l = {118, 32}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
final class PingPongKt$ponger$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public SendChannel j;
    public ReceiveChannel k;
    public ChannelIterator l;
    public int m;
    public int n;
    public int o;
    public int p;
    public final /* synthetic */ BufferedChannel q;
    public final /* synthetic */ SendChannel r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PingPongKt$ponger$1(BufferedChannel bufferedChannel, SendChannel sendChannel, Continuation continuation) {
        super(2, continuation);
        this.q = bufferedChannel;
        this.r = sendChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PingPongKt$ponger$1(this.q, this.r, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PingPongKt$ponger$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0060  */
    /* JADX WARN: Code duplicated, block: B:25:0x0071 A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0019, B:19:0x004b, B:23:0x0069, B:25:0x0071, B:14:0x0039, B:18:0x0044), top: B:39:0x0007, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x009c A[Catch: ClosedSendChannelException -> 0x00a6, TRY_ENTER, TRY_LEAVE, TryCatch #2 {ClosedSendChannelException -> 0x00a6, blocks: (B:28:0x009c, B:32:0x00a2, B:33:0x00a5, B:17:0x0040, B:30:0x00a0, B:7:0x0019, B:19:0x004b, B:23:0x0069, B:25:0x0071, B:14:0x0039, B:18:0x0044), top: B:39:0x0007, inners: #0, #1 }] */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0099, code lost:
    
        if (r9.u(r10, r13) == r0) goto L27;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0099 -> B:8:0x001c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r13.p
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L3d
            if (r1 == r3) goto L2d
            if (r1 != r2) goto L27
            int r1 = r13.o
            int r5 = r13.n
            int r6 = r13.m
            kotlinx.coroutines.channels.ChannelIterator r7 = r13.l
            kotlinx.coroutines.channels.ReceiveChannel r8 = r13.k
            kotlinx.coroutines.channels.SendChannel r9 = r13.j
            kotlin.ResultKt.b(r14)     // Catch: java.lang.Throwable -> L24
        L1c:
            r14 = r7
            r7 = r1
            r1 = r14
            r14 = r6
            r6 = r5
            r5 = r14
            r14 = r9
            goto L4b
        L24:
            r13 = move-exception
            goto La0
        L27:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r13)
            return r4
        L2d:
            int r1 = r13.o
            int r5 = r13.n
            int r6 = r13.m
            kotlinx.coroutines.channels.ChannelIterator r7 = r13.l
            kotlinx.coroutines.channels.ReceiveChannel r8 = r13.k
            kotlinx.coroutines.channels.SendChannel r9 = r13.j
            kotlin.ResultKt.b(r14)     // Catch: java.lang.Throwable -> L24
            goto L69
        L3d:
            kotlin.ResultKt.b(r14)
            kotlinx.coroutines.channels.BufferedChannel r8 = r13.q     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> La6
            kotlinx.coroutines.channels.SendChannel r14 = r13.r     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> La6
            kotlinx.coroutines.channels.ChannelIterator r1 = r8.iterator()     // Catch: java.lang.Throwable -> L24
            r5 = 0
            r6 = r5
            r7 = r6
        L4b:
            r13.j = r14     // Catch: java.lang.Throwable -> L24
            r13.k = r8     // Catch: java.lang.Throwable -> L24
            r13.l = r1     // Catch: java.lang.Throwable -> L24
            r13.m = r5     // Catch: java.lang.Throwable -> L24
            r13.n = r6     // Catch: java.lang.Throwable -> L24
            r13.o = r7     // Catch: java.lang.Throwable -> L24
            r13.p = r3     // Catch: java.lang.Throwable -> L24
            java.lang.Object r9 = r1.a(r13)     // Catch: java.lang.Throwable -> L24
            if (r9 != r0) goto L60
            goto L9b
        L60:
            r12 = r9
            r9 = r14
            r14 = r12
            r12 = r7
            r7 = r1
            r1 = r12
            r12 = r6
            r6 = r5
            r5 = r12
        L69:
            java.lang.Boolean r14 = (java.lang.Boolean) r14     // Catch: java.lang.Throwable -> L24
            boolean r14 = r14.booleanValue()     // Catch: java.lang.Throwable -> L24
            if (r14 == 0) goto L9c
            java.lang.Object r14 = r7.next()     // Catch: java.lang.Throwable -> L24
            io.ktor.websocket.Frame$Ping r14 = (io.ktor.websocket.Frame.Ping) r14     // Catch: java.lang.Throwable -> L24
            org.slf4j.Logger r10 = io.ktor.websocket.DefaultWebSocketSessionKt.a     // Catch: java.lang.Throwable -> L24
            java.lang.String r11 = "Received ping message, sending pong message"
            r10.j(r11)     // Catch: java.lang.Throwable -> L24
            io.ktor.websocket.Frame$Pong r10 = new io.ktor.websocket.Frame$Pong     // Catch: java.lang.Throwable -> L24
            byte[] r14 = r14.c     // Catch: java.lang.Throwable -> L24
            io.ktor.websocket.NonDisposableHandle r11 = io.ktor.websocket.NonDisposableHandle.f     // Catch: java.lang.Throwable -> L24
            r10.<init>(r14, r11)     // Catch: java.lang.Throwable -> L24
            r13.j = r9     // Catch: java.lang.Throwable -> L24
            r13.k = r8     // Catch: java.lang.Throwable -> L24
            r13.l = r7     // Catch: java.lang.Throwable -> L24
            r13.m = r6     // Catch: java.lang.Throwable -> L24
            r13.n = r5     // Catch: java.lang.Throwable -> L24
            r13.o = r1     // Catch: java.lang.Throwable -> L24
            r13.p = r2     // Catch: java.lang.Throwable -> L24
            java.lang.Object r14 = r9.u(r10, r13)     // Catch: java.lang.Throwable -> L24
            if (r14 != r0) goto L1c
        L9b:
            return r0
        L9c:
            r8.i(r4)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> La6
            goto La6
        La0:
            throw r13     // Catch: java.lang.Throwable -> La1
        La1:
            r14 = move-exception
            kotlinx.coroutines.channels.ChannelsKt.a(r8, r13)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> La6
            throw r14     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> La6
        La6:
            kotlin.Unit r13 = kotlin.Unit.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.PingPongKt$ponger$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
