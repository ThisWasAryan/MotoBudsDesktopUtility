package io.ktor.client.plugins.websocket;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.statement.HttpResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n¨\u0006\u0003"}, d2 = {"<anonymous>", "R", "Lkotlinx/coroutines/CoroutineScope;", "io/ktor/client/statement/HttpStatement$body$4$1"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.websocket.BuildersKt$webSocketSession$2$invokeSuspend$$inlined$body$1", f = "builders.kt", l = {253, 272}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
public final class BuildersKt$webSocketSession$2$invokeSuspend$$inlined$body$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ HttpResponse k;
    public final /* synthetic */ CompletableDeferred l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildersKt$webSocketSession$2$invokeSuspend$$inlined$body$1(HttpResponse httpResponse, Continuation continuation, CompletableDeferred completableDeferred) {
        super(2, continuation);
        this.k = httpResponse;
        this.l = completableDeferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BuildersKt$webSocketSession$2$invokeSuspend$$inlined$body$1(this.k, continuation, this.l);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BuildersKt$webSocketSession$2$invokeSuspend$$inlined$body$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005f, code lost:
    
        if (r1.b0(r7) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r7.j
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L1b
            if (r1 == r3) goto L17
            if (r1 != r2) goto L11
            kotlin.ResultKt.b(r8)
            goto L62
        L11:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r7)
            return r4
        L17:
            kotlin.ResultKt.b(r8)
            goto L3e
        L1b:
            kotlin.ResultKt.b(r8)
            io.ktor.client.statement.HttpResponse r8 = r7.k
            io.ktor.client.call.HttpClientCall r8 = r8.getF()
            java.lang.Class<io.ktor.client.plugins.websocket.DefaultClientWebSocketSession> r1 = io.ktor.client.plugins.websocket.DefaultClientWebSocketSession.class
            kotlin.jvm.internal.ClassReference r5 = kotlin.jvm.internal.Reflection.a(r1)
            kotlin.jvm.internal.TypeReference r1 = kotlin.jvm.internal.Reflection.b(r1)     // Catch: java.lang.Throwable -> L2f
            goto L30
        L2f:
            r1 = r4
        L30:
            io.ktor.util.reflect.TypeInfo r6 = new io.ktor.util.reflect.TypeInfo
            r6.<init>(r5, r1)
            r7.j = r3
            java.lang.Object r8 = r8.a(r6, r7)
            if (r8 != r0) goto L3e
            goto L61
        L3e:
            if (r8 == 0) goto L65
            io.ktor.client.plugins.websocket.DefaultClientWebSocketSession r8 = (io.ktor.client.plugins.websocket.DefaultClientWebSocketSession) r8
            kotlinx.coroutines.CompletableDeferred r1 = kotlinx.coroutines.CompletableDeferredKt.a(r4)
            kotlinx.coroutines.CompletableDeferred r3 = r7.l
            r3.b1(r8)
            io.ktor.websocket.DefaultWebSocketSession r8 = r8.f
            kotlinx.coroutines.channels.SendChannel r8 = r8.r0()
            io.ktor.client.plugins.websocket.BuildersKt$webSocketSession$2$1$1 r3 = new io.ktor.client.plugins.websocket.BuildersKt$webSocketSession$2$1$1
            r3.<init>()
            r8.r(r3)
            r7.j = r2
            java.lang.Object r7 = r1.b0(r7)
            if (r7 != r0) goto L62
        L61:
            return r0
        L62:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L65:
            java.lang.String r7 = "null cannot be cast to non-null type io.ktor.client.plugins.websocket.DefaultClientWebSocketSession"
            defpackage.h9.l(r7)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.websocket.BuildersKt$webSocketSession$2$invokeSuspend$$inlined$body$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
