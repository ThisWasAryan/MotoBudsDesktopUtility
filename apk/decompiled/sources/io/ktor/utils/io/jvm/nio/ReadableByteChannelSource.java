package io.ktor.utils.io.jvm.nio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.io.Buffer;
import kotlinx.io.RawSource;
import kotlinx.io.Segment;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0012\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/utils/io/jvm/nio/ReadableByteChannelSource;", "Lkotlinx/io/RawSource;", "ktor-io"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
class ReadableByteChannelSource implements RawSource {
    @Override // java.lang.AutoCloseable
    public final void close() {
        throw null;
    }

    public final String toString() {
        return "ReadableByteChannelSource(null)";
    }

    @Override // kotlinx.io.RawSource
    public final long w0(Buffer buffer, long j) {
        if (j <= 0) {
            return 0L;
        }
        int iMin = (int) Math.min(j, 2147483647L);
        Segment segmentI = buffer.i(1);
        byte[] bArr = segmentI.a;
        int i = segmentI.c;
        ByteBuffer.wrap(bArr, i, Math.min(iMin, bArr.length - i));
        throw null;
    }
}
