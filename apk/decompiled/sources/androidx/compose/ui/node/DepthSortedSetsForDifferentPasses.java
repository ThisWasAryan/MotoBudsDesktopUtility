package androidx.compose.ui.node;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/node/DepthSortedSetsForDifferentPasses;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DepthSortedSetsForDifferentPasses {
    public final DepthSortedSet a = new DepthSortedSet();
    public final DepthSortedSet b = new DepthSortedSet();

    public final void a(LayoutNode layoutNode, boolean z) {
        DepthSortedSet depthSortedSet = this.a;
        if (z) {
            depthSortedSet.a(layoutNode);
        } else {
            if (depthSortedSet.b.contains(layoutNode)) {
                return;
            }
            this.b.a(layoutNode);
        }
    }

    public final boolean b(LayoutNode layoutNode, boolean z) {
        boolean zContains = this.a.b.contains(layoutNode);
        if (z) {
            return zContains;
        }
        return zContains || this.b.b.contains(layoutNode);
    }

    public final boolean c() {
        return !(this.b.b.isEmpty() && this.a.b.isEmpty());
    }
}
