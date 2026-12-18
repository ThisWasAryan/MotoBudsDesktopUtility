package io.ktor.client.plugins.sse;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.sse.ServerSentEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lio/ktor/sse/ServerSentEvent;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.sse.DefaultClientSSESession$_incoming$1", f = "DefaultClientSSESession.kt", l = {56, 62, 66}, m = "invokeSuspend", v = 1)
final class DefaultClientSSESession$_incoming$1 extends SuspendLambda implements Function2<FlowCollector<? super ServerSentEvent>, Continuation<? super Unit>, Object> {
    public int j;
    public /* synthetic */ Object k;
    public final /* synthetic */ DefaultClientSSESession l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultClientSSESession$_incoming$1(DefaultClientSSESession defaultClientSSESession, Continuation continuation) {
        super(2, continuation);
        this.l = defaultClientSSESession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DefaultClientSSESession$_incoming$1 defaultClientSSESession$_incoming$1 = new DefaultClientSSESession$_incoming$1(this.l, continuation);
        defaultClientSSESession$_incoming$1.k = obj;
        return defaultClientSSESession$_incoming$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DefaultClientSSESession$_incoming$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:0x004d A[PHI: r5
  0x004d: PHI (r5v5 java.lang.Object) = (r5v10 java.lang.Object), (r5v12 java.lang.Object) binds: [B:18:0x004a, B:11:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:23:0x0052  */
    /* JADX WARN: Code duplicated, block: B:25:0x0060 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:31:0x006c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:43:0x008d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0091  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if (kotlinx.coroutines.JobKt.i(r2) != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008a, code lost:
    
        if (r3.emit(r5, r17) == r4) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a4, code lost:
    
        if (r6 == r4) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00a7, code lost:
    
        if (r5 != r4) goto L51;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x007b -> B:15:0x003a). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Throwable {
        /*
            r17 = this;
            r0 = r17
            io.ktor.client.plugins.sse.DefaultClientSSESession r1 = r0.l
            kotlin.coroutines.CoroutineContext r2 = r1.g
            java.lang.Object r3 = r0.k
            kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r5 = r0.j
            kotlin.Unit r6 = kotlin.Unit.a
            r7 = 3
            r8 = 2
            r9 = 1
            r10 = 0
            if (r5 == 0) goto L31
            if (r5 == r9) goto L2b
            if (r5 == r8) goto L27
            if (r5 != r7) goto L21
            kotlin.ResultKt.b(r18)
            goto La7
        L21:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r0)
            return r10
        L27:
            kotlin.ResultKt.b(r18)
            goto L7b
        L2b:
            kotlin.ResultKt.b(r18)
            r5 = r18
            goto L4d
        L31:
            kotlin.ResultKt.b(r18)
        L34:
            boolean r5 = kotlinx.coroutines.JobKt.i(r2)
            if (r5 == 0) goto La9
        L3a:
            boolean r5 = kotlinx.coroutines.JobKt.i(r2)
            if (r5 == 0) goto L8d
            io.ktor.utils.io.ByteReadChannel r5 = r1.f
            r0.k = r3
            r0.j = r9
            java.lang.Object r5 = io.ktor.client.plugins.sse.DefaultClientSSESession.b(r1, r5, r0)
            if (r5 != r4) goto L4d
            goto La6
        L4d:
            io.ktor.sse.ServerSentEvent r5 = (io.ktor.sse.ServerSentEvent) r5
            if (r5 != 0) goto L52
            goto L8d
        L52:
            java.lang.String r11 = r5.e
            java.lang.Long r12 = r5.d
            java.lang.String r13 = r5.c
            java.lang.String r14 = r5.b
            java.lang.String r15 = r5.a
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r16 = io.ktor.client.plugins.sse.DefaultClientSSESession.r
            if (r15 != 0) goto L6c
            if (r14 != 0) goto L6c
            if (r13 != 0) goto L6c
            if (r12 != 0) goto L6c
            if (r11 == 0) goto L6c
            boolean r9 = r1.j
            if (r9 == 0) goto L7b
        L6c:
            if (r15 != 0) goto L7d
            if (r14 != 0) goto L7d
            if (r13 != 0) goto L7d
            if (r11 != 0) goto L7d
            if (r12 == 0) goto L7d
            boolean r9 = r1.k
            if (r9 == 0) goto L7b
            goto L7d
        L7b:
            r9 = 1
            goto L3a
        L7d:
            io.ktor.client.plugins.sse.BodyBuffer r9 = r1.m
            r9.b(r5)
            r0.k = r3
            r0.j = r8
            java.lang.Object r5 = r3.emit(r5, r0)
            if (r5 != r4) goto L7b
            goto La6
        L8d:
            boolean r5 = r1.l
            if (r5 == 0) goto La9
            r0.k = r3
            r0.j = r7
            io.ktor.client.plugins.sse.DefaultClientSSESession$doReconnection$2 r5 = new io.ktor.client.plugins.sse.DefaultClientSSESession$doReconnection$2
            r5.<init>(r1, r10)
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.f(r2, r5, r0)
            kotlin.coroutines.intrinsics.CoroutineSingletons r9 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            if (r5 != r9) goto La3
            goto La4
        La3:
            r5 = r6
        La4:
            if (r5 != r4) goto La7
        La6:
            return r4
        La7:
            r9 = 1
            goto L34
        La9:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.sse.DefaultClientSSESession$_incoming$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
