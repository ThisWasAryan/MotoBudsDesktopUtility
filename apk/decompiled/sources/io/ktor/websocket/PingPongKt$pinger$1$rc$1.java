package io.ktor.websocket;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.websocket.PingPongKt$pinger$1$rc$1", f = "PingPong.kt", l = {76, 80}, m = "invokeSuspend", v = 1)
final class PingPongKt$pinger$1$rc$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ SendChannel k;
    public final /* synthetic */ String l;
    public final /* synthetic */ BufferedChannel m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PingPongKt$pinger$1$rc$1(SendChannel sendChannel, String str, BufferedChannel bufferedChannel, Continuation continuation) {
        super(2, continuation);
        this.k = sendChannel;
        this.l = str;
        this.m = bufferedChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PingPongKt$pinger$1$rc$1(this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PingPongKt$pinger$1$rc$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
    
        if (r7 == r0) goto L15;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0045 -> B:16:0x0048). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r6.j
            java.lang.String r2 = r6.l
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1d
            if (r1 == r4) goto L19
            if (r1 != r3) goto L12
            kotlin.ResultKt.b(r7)
            goto L48
        L12:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r6)
            r6 = 0
            return r6
        L19:
            kotlin.ResultKt.b(r7)
            goto L3d
        L1d:
            kotlin.ResultKt.b(r7)
            org.slf4j.Logger r7 = io.ktor.websocket.DefaultWebSocketSessionKt.a
            java.lang.String r1 = "WebSocket Pinger: sending ping frame"
            r7.j(r1)
            io.ktor.websocket.Frame$Ping r7 = new io.ktor.websocket.Frame$Ping
            java.nio.charset.Charset r1 = kotlin.text.Charsets.d
            byte[] r1 = io.ktor.utils.io.core.StringsKt.b(r2, r1)
            r7.<init>(r1)
            r6.j = r4
            kotlinx.coroutines.channels.SendChannel r1 = r6.k
            java.lang.Object r7 = r1.u(r7, r6)
            if (r7 != r0) goto L3d
            goto L47
        L3d:
            r6.j = r3
            kotlinx.coroutines.channels.BufferedChannel r7 = r6.m
            java.lang.Object r7 = r7.n(r6)
            if (r7 != r0) goto L48
        L47:
            return r0
        L48:
            io.ktor.websocket.Frame$Pong r7 = (io.ktor.websocket.Frame.Pong) r7
            byte[] r1 = r7.c
            int r4 = r1.length
            r5 = 4
            java.lang.String r1 = kotlin.text.StringsKt.q(r1, r4, r5)
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L6e
            org.slf4j.Logger r6 = io.ktor.websocket.DefaultWebSocketSessionKt.a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "WebSocket Pinger: received valid pong frame "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            r6.j(r7)
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L6e:
            org.slf4j.Logger r1 = io.ktor.websocket.DefaultWebSocketSessionKt.a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "WebSocket Pinger: received invalid pong frame "
            r4.<init>(r5)
            r4.append(r7)
            java.lang.String r7 = ", continue waiting"
            r4.append(r7)
            java.lang.String r7 = r4.toString()
            r1.j(r7)
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.PingPongKt$pinger$1$rc$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
