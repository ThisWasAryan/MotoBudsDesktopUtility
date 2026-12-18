package kotlinx.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0012\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/io/OutputStreamSink;", "Lkotlinx/io/RawSink;", "kotlinx-io-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
class OutputStreamSink implements RawSink {
    public final OutputStream f;

    public OutputStreamSink(OutputStream outputStream) {
        this.f = outputStream;
    }

    @Override // kotlinx.io.RawSink
    public final void Y(Buffer buffer, long j) throws IOException {
        _UtilKt.b(buffer.h, j);
        while (j > 0) {
            if (buffer.o()) {
                j.x("Buffer is empty");
                return;
            }
            Segment segment = buffer.f;
            segment.getClass();
            byte[] bArr = segment.a;
            int i = segment.b;
            int iMin = (int) Math.min(j, segment.c - i);
            this.f.write(bArr, i, iMin);
            if (iMin != 0) {
                if (iMin < 0) {
                    j.m("Returned negative read bytes count");
                    return;
                } else {
                    if (iMin > segment.b()) {
                        j.m("Returned too many bytes");
                        return;
                    }
                    buffer.skip(iMin);
                }
            }
            j -= (long) iMin;
        }
    }

    @Override // kotlinx.io.RawSink, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f.close();
    }

    @Override // kotlinx.io.RawSink, java.io.Flushable
    public final void flush() throws IOException {
        this.f.flush();
    }

    public final String toString() {
        return "RawSink(" + this.f + ')';
    }
}
