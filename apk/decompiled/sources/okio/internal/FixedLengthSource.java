package okio.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.wa;
import java.io.IOException;
import kotlin.Metadata;
import okio.Buffer;
import okio.ForwardingSource;
import okio.Source;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokio/internal/FixedLengthSource;", "Lokio/ForwardingSource;", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class FixedLengthSource extends ForwardingSource {
    public final long g;
    public final boolean h;
    public long i;

    public FixedLengthSource(Source source, long j, boolean z) {
        super(source);
        this.g = j;
        this.h = z;
    }

    @Override // okio.ForwardingSource, okio.Source
    public final long p1(Buffer buffer, long j) throws IOException {
        buffer.getClass();
        long j2 = this.i;
        long j3 = this.g;
        if (j2 > j3) {
            j = 0;
        } else if (this.h) {
            long j4 = j3 - j2;
            if (j4 == 0) {
                return -1L;
            }
            j = Math.min(j, j4);
        }
        long jP1 = this.f.p1(buffer, j);
        if (jP1 != -1) {
            this.i += jP1;
        }
        long j5 = this.i;
        if ((j5 >= j3 || jP1 != -1) && j5 <= j3) {
            return jP1;
        }
        if (jP1 > 0 && j5 > j3) {
            long j6 = buffer.g - (j5 - j3);
            Buffer buffer2 = new Buffer();
            buffer2.Y0(buffer);
            buffer.X0(buffer2, j6);
            buffer2.a();
        }
        StringBuilder sbI = wa.i(j3, "expected ", " bytes but got ");
        sbI.append(this.i);
        throw new IOException(sbI.toString());
    }
}
