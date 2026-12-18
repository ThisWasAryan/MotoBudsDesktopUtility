package androidx.collection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001\u0082\u0001\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/collection/IntList;", "", "Landroidx/collection/MutableIntList;", "collection"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class IntList {
    public int[] a;

    public final boolean equals(Object obj) {
        if (obj instanceof IntList) {
            int[] iArr = this.a;
            int[] iArr2 = ((IntList) obj).a;
            IntRange intRangeI = RangesKt.i(0, 0);
            int i = intRangeI.f;
            int i2 = intRangeI.g;
            if (i > i2) {
                return true;
            }
            while (iArr[i] == iArr2[i]) {
                if (i == i2) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    public final int hashCode() {
        return 0;
    }

    public final String toString() {
        return "[" + ((CharSequence) "]");
    }
}
