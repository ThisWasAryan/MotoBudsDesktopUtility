package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.node.LookaheadCapablePlaceable;
import androidx.compose.ui.unit.Constraints;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/layout/IntrinsicWidthNode;", "Landroidx/compose/foundation/layout/IntrinsicSizeModifier;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class IntrinsicWidthNode extends IntrinsicSizeModifier {
    public IntrinsicSize s;
    public boolean t;

    @Override // androidx.compose.foundation.layout.IntrinsicSizeModifier
    public final long N1(Measurable measurable, long j) {
        int iS = this.s == IntrinsicSize.f ? measurable.s(Constraints.h(j)) : measurable.u(Constraints.h(j));
        if (iS < 0) {
            iS = 0;
        }
        return Constraints.Companion.e(iS);
    }

    @Override // androidx.compose.foundation.layout.IntrinsicSizeModifier
    /* JADX INFO: renamed from: O1, reason: from getter */
    public final boolean getT() {
        return this.t;
    }

    @Override // androidx.compose.foundation.layout.IntrinsicSizeModifier, androidx.compose.ui.node.LayoutModifierNode
    public final int b(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return this.s == IntrinsicSize.f ? intrinsicMeasurable.s(i) : intrinsicMeasurable.u(i);
    }

    @Override // androidx.compose.foundation.layout.IntrinsicSizeModifier, androidx.compose.ui.node.LayoutModifierNode
    public final int i(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return this.s == IntrinsicSize.f ? intrinsicMeasurable.s(i) : intrinsicMeasurable.u(i);
    }
}
