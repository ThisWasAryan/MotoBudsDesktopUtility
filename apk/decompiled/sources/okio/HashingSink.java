package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lokio/HashingSink;", "Lokio/ForwardingSink;", "Lokio/Sink;", "Companion", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class HashingSink extends ForwardingSink implements Sink {
    public final MessageDigest g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokio/HashingSink$Companion;", "", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HashingSink(Sink sink, String str) throws NoSuchAlgorithmException {
        super(sink);
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.getClass();
        this.g = messageDigest;
    }

    @Override // okio.ForwardingSink, okio.Sink
    public final void X0(Buffer buffer, long j) {
        buffer.getClass();
        SegmentedByteString.b(buffer.g, 0L, j);
        Segment segment = buffer.f;
        segment.getClass();
        long j2 = 0;
        while (j2 < j) {
            int iMin = (int) Math.min(j - j2, segment.c - segment.b);
            MessageDigest messageDigest = this.g;
            messageDigest.getClass();
            messageDigest.update(segment.a, segment.b, iMin);
            j2 += (long) iMin;
            segment = segment.f;
            segment.getClass();
        }
        this.f.X0(buffer, j);
    }
}
