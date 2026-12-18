package io.ktor.http.cio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.http.cio.MultipartJvmAndPosixKt$discardBlocking$1", f = "MultipartJvmAndPosix.kt", l = {12}, m = "invokeSuspend", v = 1)
final class MultipartJvmAndPosixKt$discardBlocking$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
    public int j;
    public final /* synthetic */ ByteChannel k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultipartJvmAndPosixKt$discardBlocking$1(ByteChannel byteChannel, Continuation continuation) {
        super(2, continuation);
        this.k = byteChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MultipartJvmAndPosixKt$discardBlocking$1(this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MultipartJvmAndPosixKt$discardBlocking$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws EOFException {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            this.j = 1;
            Object objD = ByteReadChannelOperationsKt.d(this.k, Long.MAX_VALUE, this);
            return objD == coroutineSingletons ? coroutineSingletons : objD;
        }
        if (i == 1) {
            ResultKt.b(obj);
            return obj;
        }
        j.m("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
