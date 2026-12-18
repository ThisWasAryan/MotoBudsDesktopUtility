package io.ktor.websocket;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-websockets"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class WebSocketSessionKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        if (r6.g(r0) == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(io.ktor.websocket.WebSocketSession r6, io.ktor.websocket.CloseReason r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            boolean r0 = r8 instanceof io.ktor.websocket.WebSocketSessionKt$close$1
            if (r0 == 0) goto L13
            r0 = r8
            io.ktor.websocket.WebSocketSessionKt$close$1 r0 = (io.ktor.websocket.WebSocketSessionKt$close$1) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            io.ktor.websocket.WebSocketSessionKt$close$1 r0 = new io.ktor.websocket.WebSocketSessionKt$close$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.j
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.k
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L37
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2b
            kotlin.ResultKt.b(r8)     // Catch: java.lang.Throwable -> L55
            goto L55
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r6)
            return r5
        L31:
            io.ktor.websocket.WebSocketSession r6 = r0.i
            kotlin.ResultKt.b(r8)     // Catch: java.lang.Throwable -> L55
            goto L4a
        L37:
            kotlin.ResultKt.b(r8)
            io.ktor.websocket.Frame$Close r8 = new io.ktor.websocket.Frame$Close     // Catch: java.lang.Throwable -> L55
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L55
            r0.i = r6     // Catch: java.lang.Throwable -> L55
            r0.k = r4     // Catch: java.lang.Throwable -> L55
            java.lang.Object r7 = r6.T(r8, r0)     // Catch: java.lang.Throwable -> L55
            if (r7 != r1) goto L4a
            goto L54
        L4a:
            r0.i = r5     // Catch: java.lang.Throwable -> L55
            r0.k = r3     // Catch: java.lang.Throwable -> L55
            java.lang.Object r6 = r6.g(r0)     // Catch: java.lang.Throwable -> L55
            if (r6 != r1) goto L55
        L54:
            return r1
        L55:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.WebSocketSessionKt.a(io.ktor.websocket.WebSocketSession, io.ktor.websocket.CloseReason, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static Object b(WebSocketSession webSocketSession, ContinuationImpl continuationImpl) {
        CloseReason.Codes.Companion companion = CloseReason.Codes.g;
        return a(webSocketSession, new CloseReason((short) 1000, ""), continuationImpl);
    }
}
