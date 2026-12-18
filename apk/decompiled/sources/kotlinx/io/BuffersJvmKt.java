package kotlinx.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-io-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BuffersJvmKt {
    public static final int a(Buffer buffer, ByteBuffer byteBuffer) throws EOFException {
        buffer.getClass();
        byteBuffer.getClass();
        if (buffer.o()) {
            return -1;
        }
        if (buffer.o()) {
            j.x("Buffer is empty");
            return 0;
        }
        Segment segment = buffer.f;
        segment.getClass();
        byte[] bArr = segment.a;
        int i = segment.b;
        int iMin = Math.min(byteBuffer.remaining(), segment.c - i);
        byteBuffer.put(bArr, i, iMin);
        if (iMin == 0) {
            return iMin;
        }
        if (iMin < 0) {
            j.m("Returned negative read bytes count");
            return 0;
        }
        if (iMin <= segment.b()) {
            buffer.skip(iMin);
            return iMin;
        }
        j.m("Returned too many bytes");
        return 0;
    }
}
