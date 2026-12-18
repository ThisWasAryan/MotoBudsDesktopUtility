package androidx.compose.ui.node;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import androidx.compose.ui.unit.IntOffset;
import defpackage.j;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class LayoutModifierNodeCoordinatorKt {
    public static final int a(LookaheadCapablePlaceable lookaheadCapablePlaceable, AlignmentLine alignmentLine) {
        long j;
        LookaheadCapablePlaceable lookaheadCapablePlaceableI0 = lookaheadCapablePlaceable.i0();
        if (lookaheadCapablePlaceableI0 == null) {
            j.j(lookaheadCapablePlaceable, " cannot be null when calculating alignment line", "Child of ");
            return 0;
        }
        if (lookaheadCapablePlaceable.k0().getC().containsKey(alignmentLine)) {
            Integer num = (Integer) lookaheadCapablePlaceable.k0().getC().get(alignmentLine);
            if (num != null) {
                return num.intValue();
            }
        } else {
            int iA = lookaheadCapablePlaceableI0.A(alignmentLine);
            if (iA != Integer.MIN_VALUE) {
                lookaheadCapablePlaceableI0.k = true;
                lookaheadCapablePlaceable.l = true;
                lookaheadCapablePlaceable.p0();
                lookaheadCapablePlaceableI0.k = false;
                lookaheadCapablePlaceable.l = false;
                if (alignmentLine instanceof HorizontalAlignmentLine) {
                    long y = lookaheadCapablePlaceableI0.getY();
                    int i = IntOffset.c;
                    j = y & 4294967295L;
                } else {
                    long y2 = lookaheadCapablePlaceableI0.getY();
                    int i2 = IntOffset.c;
                    j = y2 >> 32;
                }
                return iA + ((int) j);
            }
        }
        return Integer.MIN_VALUE;
    }
}
