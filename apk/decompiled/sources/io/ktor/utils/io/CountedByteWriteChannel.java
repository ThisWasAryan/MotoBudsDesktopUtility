package io.ktor.utils.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.io.Sink;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/utils/io/CountedByteWriteChannel;", "Lio/ktor/utils/io/ByteWriteChannel;", "ktor-io"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class CountedByteWriteChannel implements ByteWriteChannel {
    @Override // io.ktor.utils.io.ByteWriteChannel
    public final void b(Throwable th) {
        throw null;
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public final Throwable c() {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.utils.io.ByteWriteChannel
    public final Object g(Continuation continuation) {
        CountedByteWriteChannel$flush$1 countedByteWriteChannel$flush$1;
        if (continuation instanceof CountedByteWriteChannel$flush$1) {
            countedByteWriteChannel$flush$1 = (CountedByteWriteChannel$flush$1) continuation;
            int i = countedByteWriteChannel$flush$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                countedByteWriteChannel$flush$1.k = i - Integer.MIN_VALUE;
            } else {
                countedByteWriteChannel$flush$1 = new CountedByteWriteChannel$flush$1(this, continuation);
            }
        } else {
            countedByteWriteChannel$flush$1 = new CountedByteWriteChannel$flush$1(this, continuation);
        }
        Object obj = countedByteWriteChannel$flush$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = countedByteWriteChannel$flush$1.k;
        if (i2 == 0) {
            ResultKt.b(obj);
            throw null;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        throw null;
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public final Object h(Continuation continuation) {
        throw null;
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public final boolean i() {
        throw null;
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public final Sink j() {
        throw null;
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public final boolean k() {
        throw null;
    }
}
