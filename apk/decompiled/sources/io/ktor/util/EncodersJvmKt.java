package io.ktor.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannelOperations_jvmKt;
import java.nio.ByteBuffer;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.GlobalScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-utils"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class EncodersJvmKt {
    public static final EncodersJvmKt$Deflate$1 a = new EncodersJvmKt$Deflate$1();
    public static final EncodersJvmKt$GZip$1 b = new EncodersJvmKt$GZip$1();
    public static final CoroutineName c = new CoroutineName("encoder-inflate-writer");

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(Inflater inflater, ByteWriteChannel byteWriteChannel, ByteBuffer byteBuffer, CRC32 crc32, ContinuationImpl continuationImpl) throws DataFormatException {
        EncodersJvmKt$inflateTo$1 encodersJvmKt$inflateTo$1;
        int i;
        if (continuationImpl instanceof EncodersJvmKt$inflateTo$1) {
            encodersJvmKt$inflateTo$1 = (EncodersJvmKt$inflateTo$1) continuationImpl;
            int i2 = encodersJvmKt$inflateTo$1.k;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                encodersJvmKt$inflateTo$1.k = i2 - Integer.MIN_VALUE;
            } else {
                encodersJvmKt$inflateTo$1 = new EncodersJvmKt$inflateTo$1(continuationImpl);
            }
        } else {
            encodersJvmKt$inflateTo$1 = new EncodersJvmKt$inflateTo$1(continuationImpl);
        }
        Object obj = encodersJvmKt$inflateTo$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = encodersJvmKt$inflateTo$1.k;
        if (i3 == 0) {
            ResultKt.b(obj);
            byteBuffer.clear();
            int iInflate = inflater.inflate(byteBuffer.array(), byteBuffer.position(), byteBuffer.remaining());
            if (iInflate <= 0 && !inflater.needsInput() && !inflater.finished()) {
                j.m("Inflater made no progress.");
                return null;
            }
            byteBuffer.position(byteBuffer.position() + iInflate);
            byteBuffer.flip();
            DeflaterKt.g(crc32, byteBuffer);
            encodersJvmKt$inflateTo$1.i = iInflate;
            encodersJvmKt$inflateTo$1.k = 1;
            if (ByteWriteChannelOperations_jvmKt.b(byteWriteChannel, byteBuffer, encodersJvmKt$inflateTo$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            i = iInflate;
        } else {
            if (i3 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = encodersJvmKt$inflateTo$1.i;
            ResultKt.b(obj);
        }
        return new Integer(i);
    }

    public static final ByteReadChannel b(ByteReadChannel byteReadChannel, boolean z, CoroutineContext coroutineContext) {
        return ByteWriteChannelOperationsKt.k(GlobalScope.f, coroutineContext.G(c), new EncodersJvmKt$inflate$1(z, byteReadChannel, null), 2).a;
    }
}
