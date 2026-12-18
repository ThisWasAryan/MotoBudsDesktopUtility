package androidx.compose.foundation.pager;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.layout.RemeasurementModifier;
import androidx.compose.ui.node.LayoutNode;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/compose/foundation/pager/PagerState$remeasurementModifier$1", "Landroidx/compose/ui/layout/RemeasurementModifier;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class PagerState$remeasurementModifier$1 implements RemeasurementModifier {
    public final /* synthetic */ PagerState f;

    public PagerState$remeasurementModifier$1(PagerState pagerState) {
        this.f = pagerState;
    }

    @Override // androidx.compose.ui.layout.RemeasurementModifier
    public final void C0(LayoutNode layoutNode) {
        this.f.y.setValue(layoutNode);
    }
}
