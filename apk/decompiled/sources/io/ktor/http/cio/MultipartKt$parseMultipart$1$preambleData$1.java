package io.ktor.http.cio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.utils.io.CountedByteReadChannel;
import io.ktor.utils.io.WriterScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.io.bytestring.ByteString;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.http.cio.MultipartKt$parseMultipart$1$preambleData$1", f = "Multipart.kt", l = {229, 230}, m = "invokeSuspend", v = 1)
final class MultipartKt$parseMultipart$1$preambleData$1 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {
    public int j;
    public /* synthetic */ Object k;
    public final /* synthetic */ ByteString l;
    public final /* synthetic */ CountedByteReadChannel m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultipartKt$parseMultipart$1$preambleData$1(ByteString byteString, CountedByteReadChannel countedByteReadChannel, Continuation continuation) {
        super(2, continuation);
        this.l = byteString;
        this.m = countedByteReadChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MultipartKt$parseMultipart$1$preambleData$1 multipartKt$parseMultipart$1$preambleData$1 = new MultipartKt$parseMultipart$1$preambleData$1(this.l, this.m, continuation);
        multipartKt$parseMultipart$1$preambleData$1.k = obj;
        return multipartKt$parseMultipart$1$preambleData$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MultipartKt$parseMultipart$1$preambleData$1) create((WriterScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
    
        if (r13.h(r12) == r1) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = r12.k
            io.ktor.utils.io.WriterScope r0 = (io.ktor.utils.io.WriterScope) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r12.j
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L1f
            if (r2 == r5) goto L1b
            if (r2 != r4) goto L15
            kotlin.ResultKt.b(r13)
            goto L49
        L15:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r12)
            return r3
        L1b:
            kotlin.ResultKt.b(r13)
            goto L3c
        L1f:
            kotlin.ResultKt.b(r13)
            io.ktor.utils.io.ByteWriteChannel r9 = r0.f
            r12.k = r0
            r12.j = r5
            kotlinx.io.bytestring.ByteString r13 = io.ktor.http.cio.MultipartKt.a
            io.ktor.utils.io.ByteChannelScanner r6 = new io.ktor.utils.io.ByteChannelScanner
            io.ktor.utils.io.CountedByteReadChannel r7 = r12.m
            kotlinx.io.bytestring.ByteString r8 = r12.l
            r10 = 8193(0x2001, double:4.048E-320)
            r6.<init>(r7, r8, r9, r10)
            java.lang.Object r13 = r6.d(r5, r12)
            if (r13 != r1) goto L3c
            goto L48
        L3c:
            io.ktor.utils.io.ByteWriteChannel r13 = r0.f
            r12.k = r3
            r12.j = r4
            java.lang.Object r12 = r13.h(r12)
            if (r12 != r1) goto L49
        L48:
            return r1
        L49:
            kotlin.Unit r12 = kotlin.Unit.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartKt$parseMultipart$1$preambleData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
