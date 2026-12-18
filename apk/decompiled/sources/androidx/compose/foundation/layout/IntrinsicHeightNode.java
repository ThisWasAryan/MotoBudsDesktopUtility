package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.node.LookaheadCapablePlaceable;
import androidx.compose.ui.unit.Constraints;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/layout/IntrinsicHeightNode;", "Landroidx/compose/foundation/layout/IntrinsicSizeModifier;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class IntrinsicHeightNode extends IntrinsicSizeModifier {
    public IntrinsicSize s;
    public boolean t;

    @Override // androidx.compose.foundation.layout.IntrinsicSizeModifier
    public final long N1(Measurable measurable, long j) {
        int iN = this.s == IntrinsicSize.f ? measurable.N(Constraints.i(j)) : measurable.c(Constraints.i(j));
        if (iN < 0) {
            iN = 0;
        }
        return Constraints.Companion.d(iN);
    }

    @Override // androidx.compose.foundation.layout.IntrinsicSizeModifier
    /* JADX INFO: renamed from: O1, reason: from getter */
    public final boolean getT() {
        return this.t;
    }

    @Override // androidx.compose.foundation.layout.IntrinsicSizeModifier, androidx.compose.ui.node.LayoutModifierNode
    public final int e(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return this.s == IntrinsicSize.f ? intrinsicMeasurable.N(i) : intrinsicMeasurable.c(i);
    }

    @Override // androidx.compose.foundation.layout.IntrinsicSizeModifier, androidx.compose.ui.node.LayoutModifierNode
    public final int j(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return this.s == IntrinsicSize.f ? intrinsicMeasurable.N(i) : intrinsicMeasurable.c(i);
    }
}
