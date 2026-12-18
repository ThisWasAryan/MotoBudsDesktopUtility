package androidx.compose.ui.platform;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.node.OwnerScope;
import androidx.compose.ui.semantics.ScrollAxisRange;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/platform/ScrollObservationScope;", "Landroidx/compose/ui/node/OwnerScope;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class ScrollObservationScope implements OwnerScope {
    public final int f;
    public final List g;
    public Float h = null;
    public Float i = null;
    public ScrollAxisRange j = null;
    public ScrollAxisRange k = null;

    public ScrollObservationScope(ArrayList arrayList, int i) {
        this.f = i;
        this.g = arrayList;
    }

    @Override // androidx.compose.ui.node.OwnerScope
    public final boolean P() {
        return this.g.contains(this);
    }
}
