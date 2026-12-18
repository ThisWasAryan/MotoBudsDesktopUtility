package io.ktor.utils.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt$reader$job$1", f = "ByteReadChannelOperations.kt", l = {348, 358, 358, 358}, m = "invokeSuspend", v = 1)
final class ByteReadChannelOperationsKt$reader$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public JobImpl j;
    public Throwable k;
    public int l;
    public /* synthetic */ Object m;
    public final /* synthetic */ Function2 n;
    public final /* synthetic */ ByteChannel o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ByteReadChannelOperationsKt$reader$job$1(Function2 function2, ByteChannel byteChannel, Continuation continuation) {
        super(2, continuation);
        this.n = function2;
        this.o = byteChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ByteReadChannelOperationsKt$reader$job$1 byteReadChannelOperationsKt$reader$job$1 = new ByteReadChannelOperationsKt$reader$job$1(this.n, this.o, continuation);
        byteReadChannelOperationsKt$reader$job$1.m = obj;
        return byteReadChannelOperationsKt$reader$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ByteReadChannelOperationsKt$reader$job$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0089, code lost:
    
        if (r2.M(r11) == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a2, code lost:
    
        if (r2.M(r11) == r1) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlinx.coroutines.Job] */
    /* JADX WARN: Type inference failed for: r2v3, types: [kotlinx.coroutines.CompletableJob, kotlinx.coroutines.Job] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
        /*
            r11 = this;
            java.lang.Object r0 = r11.m
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r11.l
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            io.ktor.utils.io.ByteChannel r7 = r11.o
            r8 = 0
            if (r2 == 0) goto L33
            if (r2 == r6) goto L2b
            if (r2 == r5) goto L26
            if (r2 == r4) goto L26
            if (r2 == r3) goto L1f
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r11)
            return r8
        L1f:
            java.lang.Throwable r11 = r11.k
            kotlin.ResultKt.b(r12)
            goto Lb9
        L26:
            kotlin.ResultKt.b(r12)
            goto La5
        L2b:
            kotlinx.coroutines.JobImpl r2 = r11.j
            kotlin.ResultKt.b(r12)     // Catch: java.lang.Throwable -> L31
            goto L5f
        L31:
            r12 = move-exception
            goto L8c
        L33:
            kotlin.ResultKt.b(r12)
            kotlin.coroutines.CoroutineContext r12 = r0.getM()
            kotlinx.coroutines.Job r12 = kotlinx.coroutines.JobKt.g(r12)
            kotlinx.coroutines.JobImpl r2 = new kotlinx.coroutines.JobImpl
            r2.<init>(r12)
            kotlin.jvm.functions.Function2 r12 = r11.n     // Catch: java.lang.Throwable -> L31
            io.ktor.utils.io.ReaderScope r9 = new io.ktor.utils.io.ReaderScope     // Catch: java.lang.Throwable -> L31
            kotlin.coroutines.CoroutineContext r10 = r0.getM()     // Catch: java.lang.Throwable -> L31
            kotlin.coroutines.CoroutineContext r10 = r10.G(r2)     // Catch: java.lang.Throwable -> L31
            r9.<init>(r7, r10)     // Catch: java.lang.Throwable -> L31
            r11.m = r0     // Catch: java.lang.Throwable -> L31
            r11.j = r2     // Catch: java.lang.Throwable -> L31
            r11.l = r6     // Catch: java.lang.Throwable -> L31
            java.lang.Object r12 = r12.invoke(r9, r11)     // Catch: java.lang.Throwable -> L31
            if (r12 != r1) goto L5f
            goto Lb7
        L5f:
            r2.e()     // Catch: java.lang.Throwable -> L31
            kotlin.coroutines.CoroutineContext r12 = r0.getM()     // Catch: java.lang.Throwable -> L31
            kotlinx.coroutines.Job r12 = kotlinx.coroutines.JobKt.g(r12)     // Catch: java.lang.Throwable -> L31
            boolean r12 = r12.isCancelled()     // Catch: java.lang.Throwable -> L31
            if (r12 == 0) goto L7f
            kotlin.coroutines.CoroutineContext r12 = r0.getM()     // Catch: java.lang.Throwable -> L31
            kotlinx.coroutines.Job r12 = kotlinx.coroutines.JobKt.g(r12)     // Catch: java.lang.Throwable -> L31
            java.util.concurrent.CancellationException r12 = r12.R()     // Catch: java.lang.Throwable -> L31
            r7.b(r12)     // Catch: java.lang.Throwable -> L31
        L7f:
            r11.m = r8
            r11.j = r8
            r11.l = r5
            java.lang.Object r11 = r2.M(r11)
            if (r11 != r1) goto La5
            goto Lb7
        L8c:
            java.lang.String r0 = "Exception thrown while reading from channel"
            java.util.concurrent.CancellationException r0 = kotlinx.coroutines.ExceptionsKt.a(r0, r12)     // Catch: java.lang.Throwable -> La8
            r2.i(r0)     // Catch: java.lang.Throwable -> La8
            r7.b(r12)     // Catch: java.lang.Throwable -> La8
            r11.m = r8
            r11.j = r8
            r11.l = r4
            java.lang.Object r11 = r2.M(r11)
            if (r11 != r1) goto La5
            goto Lb7
        La5:
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        La8:
            r12 = move-exception
            r11.m = r8
            r11.j = r8
            r11.k = r12
            r11.l = r3
            java.lang.Object r11 = r2.M(r11)
            if (r11 != r1) goto Lb8
        Lb7:
            return r1
        Lb8:
            r11 = r12
        Lb9:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannelOperationsKt$reader$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
