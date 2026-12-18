package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.TextDelegateKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class LayoutUtilsKt {
    public static final long a(long j, boolean z, int i, float f) {
        int i2 = ((z || i == 2) && Constraints.e(j)) ? Constraints.i(j) : Integer.MAX_VALUE;
        if (Constraints.k(j) != i2) {
            i2 = RangesKt.c(TextDelegateKt.a(f), Constraints.k(j), i2);
        }
        return ConstraintsKt.b(i2, Constraints.h(j), 5);
    }

    public static final long b(int i, int i2) {
        int iMin;
        int iMin2 = Math.min(i, 262142);
        if (iMin2 < 8191) {
            iMin = Math.min(i2, 262142);
        } else if (iMin2 < 32767) {
            iMin = Math.min(i2, 65534);
        } else {
            iMin = iMin2 < 65535 ? Math.min(i2, 32766) : Math.min(i2, 8190);
        }
        return Constraints.Companion.c(iMin2, iMin);
    }
}
