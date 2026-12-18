package kotlin.ranges;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\t\n\u0002\b\u0002\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/ranges/LongProgression;", "", "", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public class LongProgression implements Iterable<Long>, KMappedMarker {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlin/ranges/LongProgression$Companion;", "", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LongProgression)) {
            return false;
        }
        if (isEmpty() && ((LongProgression) obj).isEmpty()) {
            return true;
        }
        return 0 == 0 && 0 == 0 && 0 == 0;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (int) (((((0 ^ (0 >>> 32)) * 31) + (0 ^ (0 >>> 32))) * 31) + (0 ^ (0 >>> 32)));
    }

    public boolean isEmpty() {
        if (0 > 0) {
            return 0 > 0;
        }
        return 0 < 0;
    }

    @Override // java.lang.Iterable
    public final Iterator<Long> iterator() {
        return new LongProgressionIterator(0L, 0L, 0L);
    }

    public String toString() {
        StringBuilder sb;
        long j = 0;
        if (0 > 0) {
            sb = new StringBuilder();
            sb.append(0L);
            sb.append("..");
            sb.append(0L);
            sb.append(" step ");
        } else {
            sb = new StringBuilder();
            sb.append(0L);
            sb.append(" downTo ");
            sb.append(0L);
            sb.append(" step ");
            j = -0L;
        }
        sb.append(j);
        return sb.toString();
    }
}
