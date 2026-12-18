package kotlin.ranges;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.lang.Comparable;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0012\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/ranges/ComparableRange;", "", "T", "Lkotlin/ranges/ClosedRange;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
class ComparableRange<T extends Comparable<? super T>> implements ClosedRange<T> {
    @Override // kotlin.ranges.ClosedRange
    public final Comparable b() {
        return null;
    }

    @Override // kotlin.ranges.ClosedRange
    public final Comparable c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ComparableRange)) {
            return false;
        }
        if (!ClosedRange.DefaultImpls.a(this)) {
            return true;
        }
        ClosedRange.DefaultImpls.a((ComparableRange) obj);
        return true;
    }

    public final int hashCode() {
        if (ClosedRange.DefaultImpls.a(this)) {
            return -1;
        }
        throw null;
    }

    public final String toString() {
        return "null..null";
    }
}
