package io.ktor.http.content;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.utils.io.ByteWriteChannel;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "io/ktor/http/content/BlockingBridgeKt$withBlockingOutputStream$2"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.http.content.OutputStreamContent$writeTo$$inlined$withBlockingOutputStream$default$1", f = "OutputStreamContent.kt", l = {47}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
public final class OutputStreamContent$writeTo$$inlined$withBlockingOutputStream$default$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ ByteWriteChannel k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OutputStreamContent$writeTo$$inlined$withBlockingOutputStream$default$1(ByteWriteChannel byteWriteChannel, Continuation continuation) {
        super(2, continuation);
        this.k = byteWriteChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OutputStreamContent$writeTo$$inlined$withBlockingOutputStream$default$1(this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        OutputStreamContent$writeTo$$inlined$withBlockingOutputStream$default$1 outputStreamContent$writeTo$$inlined$withBlockingOutputStream$default$1 = (OutputStreamContent$writeTo$$inlined$withBlockingOutputStream$default$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.a;
        outputStreamContent$writeTo$$inlined$withBlockingOutputStream$default$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i != 0) {
            if (i == 1) {
                ResultKt.b(obj);
                return Unit.a;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj);
        final ByteWriteChannel byteWriteChannel = this.k;
        byteWriteChannel.getClass();
        new OutputStream() { // from class: io.ktor.utils.io.jvm.javaio.BlockingKt$toOutputStream$1
            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws Throwable {
                BuildersKt.d(EmptyCoroutineContext.f, new BlockingKt$toOutputStream$1$close$1(byteWriteChannel, null));
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public final void flush() throws Throwable {
                BuildersKt.d(EmptyCoroutineContext.f, new BlockingKt$toOutputStream$1$flush$1(byteWriteChannel, null));
            }

            @Override // java.io.OutputStream
            public final void write(byte[] bArr, int i2, int i3) throws Throwable {
                bArr.getClass();
                BuildersKt.d(EmptyCoroutineContext.f, new BlockingKt$toOutputStream$1$write$2(byteWriteChannel, bArr, i2, i3, null));
            }

            @Override // java.io.OutputStream
            public final void write(int i2) throws Throwable {
                BuildersKt.d(EmptyCoroutineContext.f, new BlockingKt$toOutputStream$1$write$1(byteWriteChannel, i2, null));
            }
        };
        this.j = 1;
        throw null;
    }
}
