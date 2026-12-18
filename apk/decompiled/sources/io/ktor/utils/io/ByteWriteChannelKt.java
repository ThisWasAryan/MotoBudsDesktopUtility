package io.ktor.utils.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.io.Sink;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-io"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class ByteWriteChannelKt {
    public static final void a(ByteWriteChannel byteWriteChannel) {
        byteWriteChannel.getClass();
        ByteWriteChannelOperationsKt.b(new ByteWriteChannelKt$close$1(1, byteWriteChannel, ByteWriteChannel.class, "flushAndClose", "flushAndClose(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    public static final Object b(ByteWriteChannel byteWriteChannel, ContinuationImpl continuationImpl) {
        Object objG;
        byteWriteChannel.getClass();
        Throwable thC = byteWriteChannel.c();
        if (thC != null) {
            throw thC;
        }
        if (byteWriteChannel.getB()) {
            objG = byteWriteChannel.g(continuationImpl);
            if (objG == CoroutineSingletons.f) {
                return objG;
            }
        } else {
            Sink sinkJ = byteWriteChannel.j();
            sinkJ.getClass();
            if (((int) sinkJ.getH().h) >= 1048576) {
                objG = byteWriteChannel.g(continuationImpl);
                if (objG == CoroutineSingletons.f) {
                    return objG;
                }
            }
        }
        return Unit.a;
    }
}
