package kotlinx.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.wa;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0012\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/io/InputStreamSource;", "Lkotlinx/io/RawSource;", "kotlinx-io-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
class InputStreamSource implements RawSource {
    public final InputStream f;

    public InputStreamSource(InputStream inputStream) {
        inputStream.getClass();
        this.f = inputStream;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f.close();
    }

    public final String toString() {
        return "RawSource(" + this.f + ')';
    }

    @Override // kotlinx.io.RawSource
    public final long w0(Buffer buffer, long j) throws IOException {
        if (j == 0) {
            return 0L;
        }
        if (j < 0) {
            j.v(wa.f(j, "byteCount (", ") < 0"));
            return 0L;
        }
        boolean z = false;
        try {
            Segment segmentI = buffer.i(1);
            byte[] bArr = segmentI.a;
            int i = segmentI.c;
            long j2 = this.f.read(bArr, i, (int) Math.min(j, bArr.length - i));
            int i2 = j2 == -1 ? 0 : (int) j2;
            if (i2 == 1) {
                segmentI.c += i2;
                buffer.h += (long) i2;
                return j2;
            }
            if (i2 < 0 || i2 > segmentI.a()) {
                throw new IllegalStateException(("Invalid number of bytes written: " + i2 + ". Should be in 0.." + segmentI.a()).toString());
            }
            if (i2 != 0) {
                segmentI.c += i2;
                buffer.h += (long) i2;
                return j2;
            }
            if (SegmentKt.b(segmentI)) {
                buffer.e();
            }
            return j2;
        } catch (AssertionError e) {
            int i3 = JvmCoreKt.a;
            if (e.getCause() != null) {
                String message = e.getMessage();
                if (message != null ? StringsKt.m(message, "getsockname failed", false) : false) {
                    z = true;
                }
            }
            if (z) {
                throw new IOException(e);
            }
            throw e;
        }
    }
}
