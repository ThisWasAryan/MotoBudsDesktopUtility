package io.ktor.utils.io.jvm.javaio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.utils.io.CloseTokenKt;
import java.io.EOFException;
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
import kotlinx.io.Buffer;
import kotlinx.io.RawSource;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.utils.io.jvm.javaio.RawSourceChannel$awaitContent$2", f = "Reading.kt", l = {}, m = "invokeSuspend", v = 1)
final class RawSourceChannel$awaitContent$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ RawSourceChannel j;
    public final /* synthetic */ int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RawSourceChannel$awaitContent$2(RawSourceChannel rawSourceChannel, int i, Continuation continuation) {
        super(2, continuation);
        this.j = rawSourceChannel;
        this.k = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RawSourceChannel$awaitContent$2(this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Exception {
        RawSourceChannel$awaitContent$2 rawSourceChannel$awaitContent$2 = (RawSourceChannel$awaitContent$2) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.a;
        rawSourceChannel$awaitContent$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        RawSourceChannel rawSourceChannel = this.j;
        RawSource rawSource = rawSourceChannel.b;
        Buffer buffer = rawSourceChannel.d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        long jW0 = 0;
        while (buffer.h < this.k && jW0 >= 0) {
            try {
                jW0 = rawSource.w0(buffer, Long.MAX_VALUE);
            } catch (EOFException unused) {
                jW0 = -1;
            } catch (IOException e) {
                Throwable thC = rawSourceChannel.c();
                if (thC == null) {
                    throw e;
                }
                throw thC;
            }
        }
        if (jW0 == -1) {
            rawSource.close();
            rawSourceChannel.e.e();
            Throwable thC2 = rawSourceChannel.c();
            if (thC2 != null) {
                throw thC2;
            }
            rawSourceChannel.c = CloseTokenKt.a;
        }
        return Unit.a;
    }
}
