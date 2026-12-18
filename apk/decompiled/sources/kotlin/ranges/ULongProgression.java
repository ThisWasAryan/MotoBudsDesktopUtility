package kotlin.ranges;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.ULong;
import kotlin.UnsignedKt;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/ranges/ULongProgression;", "", "Lkotlin/ULong;", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public class ULongProgression implements Iterable<ULong>, KMappedMarker {
    public final long f;
    public final long g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlin/ranges/ULongProgression$Companion;", "", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public ULongProgression() {
        long j = 0;
        if (Long.compareUnsigned(-1L, 0L) < 0) {
            long jRemainderUnsigned = Long.remainderUnsigned(0L, 1L);
            long jRemainderUnsigned2 = Long.remainderUnsigned(-1L, 1L);
            int iCompareUnsigned = Long.compareUnsigned(jRemainderUnsigned, jRemainderUnsigned2);
            long j2 = jRemainderUnsigned - jRemainderUnsigned2;
            j = 0 - (iCompareUnsigned < 0 ? j2 + 1 : j2);
        }
        this.f = j;
        this.g = 1L;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ULongProgression)) {
            return false;
        }
        if (isEmpty() && ((ULongProgression) obj).isEmpty()) {
            return true;
        }
        ULongProgression uLongProgression = (ULongProgression) obj;
        return this.f == uLongProgression.f && this.g == uLongProgression.g;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j = this.f;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.g;
        return i + ((int) ((j2 >>> 32) ^ j2));
    }

    public boolean isEmpty() {
        long j = this.g;
        int iCompareUnsigned = Long.compareUnsigned(-1L, this.f);
        if (j > 0) {
            return iCompareUnsigned > 0;
        }
        return iCompareUnsigned < 0;
    }

    @Override // java.lang.Iterable
    public final Iterator<ULong> iterator() {
        return new ULongProgressionIterator(this.f, this.g);
    }

    public String toString() {
        StringBuilder sb;
        long j = this.g;
        long j2 = this.f;
        if (j > 0) {
            sb = new StringBuilder();
            sb.append((Object) UnsignedKt.b(-1L, 10));
            sb.append("..");
            sb.append((Object) UnsignedKt.b(j2, 10));
            sb.append(" step ");
            sb.append(j);
        } else {
            sb = new StringBuilder();
            sb.append((Object) UnsignedKt.b(-1L, 10));
            sb.append(" downTo ");
            sb.append((Object) UnsignedKt.b(j2, 10));
            sb.append(" step ");
            sb.append(-j);
        }
        return sb.toString();
    }
}
