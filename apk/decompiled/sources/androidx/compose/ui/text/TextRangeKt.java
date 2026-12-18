package androidx.compose.ui.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.yb;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TextRangeKt {
    public static final long a(int i, int i2) {
        if (i < 0) {
            yb.m("start cannot be negative. [start: ", i, ", end: ", i2, 93);
            return 0L;
        }
        if (i2 < 0) {
            yb.m("end cannot be negative. [start: ", i, ", end: ", i2, 93);
            return 0L;
        }
        long j = (((long) i2) & 4294967295L) | (((long) i) << 32);
        int i3 = TextRange.c;
        return j;
    }

    public static final long b(long j, int i) {
        int i2 = TextRange.c;
        int i3 = (int) (j >> 32);
        int iC = RangesKt.c(i3, 0, i);
        int i4 = (int) (4294967295L & j);
        int iC2 = RangesKt.c(i4, 0, i);
        return (iC == i3 && iC2 == i4) ? j : a(iC, iC2);
    }
}
