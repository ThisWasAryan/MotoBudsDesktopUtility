package io.ktor.client.engine.okhttp;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.SinkByteWriteChannel;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.io.JvmCoreKt;
import okio.BufferedSink;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.engine.okhttp.StreamRequestBody$writeTo$1", f = "StreamRequestBody.kt", l = {33}, m = "invokeSuspend", v = 1)
final class StreamRequestBody$writeTo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ StreamRequestBody k;
    public final /* synthetic */ BufferedSink l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreamRequestBody$writeTo$1(StreamRequestBody streamRequestBody, BufferedSink bufferedSink, Continuation continuation) {
        super(2, continuation);
        this.k = streamRequestBody;
        this.l = bufferedSink;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new StreamRequestBody$writeTo$1(this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StreamRequestBody$writeTo$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        try {
            if (i == 0) {
                ResultKt.b(obj);
                ByteReadChannel byteReadChannel = (ByteReadChannel) this.k.d.invoke();
                SinkByteWriteChannel sinkByteWriteChannel = new SinkByteWriteChannel(JvmCoreKt.a(this.l.P1()));
                this.j = 1;
                obj = ByteReadChannelOperationsKt.c(byteReadChannel, sinkByteWriteChannel, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
            }
            ((Number) obj).longValue();
            return Unit.a;
        } catch (IOException e) {
            throw e;
        } catch (Throwable th) {
            throw new StreamAdapterIOException(th);
        }
    }
}
