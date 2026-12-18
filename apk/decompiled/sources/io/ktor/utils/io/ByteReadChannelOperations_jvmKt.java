package io.ktor.utils.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.io.SourcesJvmKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-io"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ByteReadChannelOperations_jvmKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(ByteReadChannel byteReadChannel, ByteBuffer byteBuffer, ContinuationImpl continuationImpl) {
        ByteReadChannelOperations_jvmKt$readAvailable$1 byteReadChannelOperations_jvmKt$readAvailable$1;
        if (continuationImpl instanceof ByteReadChannelOperations_jvmKt$readAvailable$1) {
            byteReadChannelOperations_jvmKt$readAvailable$1 = (ByteReadChannelOperations_jvmKt$readAvailable$1) continuationImpl;
            int i = byteReadChannelOperations_jvmKt$readAvailable$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperations_jvmKt$readAvailable$1.l = i - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperations_jvmKt$readAvailable$1 = new ByteReadChannelOperations_jvmKt$readAvailable$1(continuationImpl);
            }
        } else {
            byteReadChannelOperations_jvmKt$readAvailable$1 = new ByteReadChannelOperations_jvmKt$readAvailable$1(continuationImpl);
        }
        Object obj = byteReadChannelOperations_jvmKt$readAvailable$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = byteReadChannelOperations_jvmKt$readAvailable$1.l;
        if (i2 == 0) {
            ResultKt.b(obj);
            if (byteReadChannel.f()) {
                return new Integer(-1);
            }
            if (byteReadChannel.getB().o()) {
                byteReadChannelOperations_jvmKt$readAvailable$1.i = byteReadChannel;
                byteReadChannelOperations_jvmKt$readAvailable$1.j = byteBuffer;
                byteReadChannelOperations_jvmKt$readAvailable$1.l = 1;
                if (byteReadChannel.e(1, byteReadChannelOperations_jvmKt$readAvailable$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteBuffer = byteReadChannelOperations_jvmKt$readAvailable$1.j;
            byteReadChannel = byteReadChannelOperations_jvmKt$readAvailable$1.i;
            ResultKt.b(obj);
        }
        return byteReadChannel.f() ? new Integer(-1) : new Integer(SourcesJvmKt.a(byteReadChannel.getB(), byteBuffer));
    }
}
