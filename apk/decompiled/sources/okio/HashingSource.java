package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lokio/HashingSource;", "Lokio/ForwardingSource;", "Lokio/Source;", "Companion", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class HashingSource extends ForwardingSource implements Source {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokio/HashingSource$Companion;", "", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    @Override // okio.ForwardingSource, okio.Source
    public final long p1(Buffer buffer, long j) {
        buffer.getClass();
        long jP1 = super.p1(buffer, j);
        if (jP1 != -1) {
            long j2 = buffer.g;
            long j3 = j2 - jP1;
            Segment segment = buffer.f;
            segment.getClass();
            while (j2 > j3) {
                segment = segment.g;
                segment.getClass();
                j2 -= (long) (segment.c - segment.b);
            }
            if (j2 < buffer.g) {
                throw null;
            }
        }
        return jP1;
    }
}
