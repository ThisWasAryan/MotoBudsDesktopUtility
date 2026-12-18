package io.ktor.http.content;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelKt;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.http.content.CompressedWriteChannelResponse$writeTo$2", f = "CompressedContent.kt", l = {96}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
final class CompressedWriteChannelResponse$writeTo$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public ByteWriteChannel j;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ CompressedWriteChannelResponse m;
    public final /* synthetic */ ByteWriteChannel n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompressedWriteChannelResponse$writeTo$2(CompressedWriteChannelResponse compressedWriteChannelResponse, ByteWriteChannel byteWriteChannel, Continuation continuation) {
        super(2, continuation);
        this.m = compressedWriteChannelResponse;
        this.n = byteWriteChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CompressedWriteChannelResponse$writeTo$2 compressedWriteChannelResponse$writeTo$2 = new CompressedWriteChannelResponse$writeTo$2(this.m, this.n, continuation);
        compressedWriteChannelResponse$writeTo$2.l = obj;
        return compressedWriteChannelResponse$writeTo$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CompressedWriteChannelResponse$writeTo$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ByteWriteChannel byteWriteChannel;
        CoroutineScope coroutineScope = (CoroutineScope) this.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.k;
        if (i != 0) {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteWriteChannel = this.j;
            try {
                ResultKt.b(obj);
                ByteWriteChannelKt.a(byteWriteChannel);
                return Unit.a;
            } catch (Throwable th) {
                th = th;
                try {
                    ByteWriteChannelOperationsKt.a(byteWriteChannel, th);
                    throw th;
                } catch (Throwable th2) {
                    ByteWriteChannelKt.a(byteWriteChannel);
                    throw th2;
                }
            }
        }
        ResultKt.b(obj);
        CompressedWriteChannelResponse compressedWriteChannelResponse = this.m;
        ByteWriteChannel byteWriteChannelC = compressedWriteChannelResponse.b.c(this.n, coroutineScope.getM());
        try {
            OutgoingContent.WriteChannelContent writeChannelContent = compressedWriteChannelResponse.a;
            this.l = null;
            this.j = byteWriteChannelC;
            this.k = 1;
            if (writeChannelContent.e(byteWriteChannelC, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            byteWriteChannel = byteWriteChannelC;
            ByteWriteChannelKt.a(byteWriteChannel);
            return Unit.a;
        } catch (Throwable th3) {
            th = th3;
            byteWriteChannel = byteWriteChannelC;
            ByteWriteChannelOperationsKt.a(byteWriteChannel, th);
            throw th;
        }
    }
}
