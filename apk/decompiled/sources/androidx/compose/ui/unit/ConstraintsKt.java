package androidx.compose.ui.unit;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.wa;
import defpackage.yb;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui-unit_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class ConstraintsKt {
    public static final long a(int i, int i2, int i3, int i4) {
        if (i2 < i) {
            yb.m("maxWidth(", i2, ") must be >= than minWidth(", i, 41);
            return 0L;
        }
        if (i4 < i3) {
            yb.m("maxHeight(", i4, ") must be >= than minHeight(", i3, 41);
            return 0L;
        }
        if (i >= 0 && i3 >= 0) {
            return Constraints.Companion.b(i, i2, i3, i4);
        }
        j.v(wa.d(i, i3, "minWidth(", ") and minHeight(", ") must be >= 0"));
        return 0L;
    }

    public static /* synthetic */ long b(int i, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        if ((i3 & 8) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        return a(0, i, 0, i2);
    }

    public static final long c(long j, long j2) {
        return IntSizeKt.a(RangesKt.c((int) (j2 >> 32), Constraints.k(j), Constraints.i(j)), RangesKt.c((int) (j2 & 4294967295L), Constraints.j(j), Constraints.h(j)));
    }

    public static final long d(long j, long j2) {
        return a(RangesKt.c(Constraints.k(j2), Constraints.k(j), Constraints.i(j)), RangesKt.c(Constraints.i(j2), Constraints.k(j), Constraints.i(j)), RangesKt.c(Constraints.j(j2), Constraints.j(j), Constraints.h(j)), RangesKt.c(Constraints.h(j2), Constraints.j(j), Constraints.h(j)));
    }

    public static final int e(long j, int i) {
        return RangesKt.c(i, Constraints.j(j), Constraints.h(j));
    }

    public static final int f(long j, int i) {
        return RangesKt.c(i, Constraints.k(j), Constraints.i(j));
    }

    public static final boolean g(long j, long j2) {
        int iK = Constraints.k(j);
        int i = Constraints.i(j);
        int i2 = (int) (j2 >> 32);
        if (iK > i2 || i2 > i) {
            return false;
        }
        int i3 = (int) (j2 & 4294967295L);
        return Constraints.j(j) <= i3 && i3 <= Constraints.h(j);
    }

    public static final long h(int i, int i2, long j) {
        int iK = Constraints.k(j) + i;
        if (iK < 0) {
            iK = 0;
        }
        int i3 = Constraints.i(j);
        if (i3 != Integer.MAX_VALUE && (i3 = i3 + i) < 0) {
            i3 = 0;
        }
        int iJ = Constraints.j(j) + i2;
        if (iJ < 0) {
            iJ = 0;
        }
        int iH = Constraints.h(j);
        return a(iK, i3, iJ, (iH == Integer.MAX_VALUE || (iH = iH + i2) >= 0) ? iH : 0);
    }

    public static /* synthetic */ long i(int i, int i2, int i3, long j) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return h(i, i2, j);
    }
}
