package androidx.compose.ui.node;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.j;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/node/DepthSortedSet;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DepthSortedSet {
    public final Lazy a = LazyKt.a(LazyThreadSafetyMode.g, DepthSortedSet$mapOfOriginalDepth$2.g);
    public final TreeSet b = new TreeSet(new DepthSortedSet$DepthComparator$1());

    public final void a(LayoutNode layoutNode) {
        if (layoutNode.K()) {
            this.b.add(layoutNode);
        } else {
            j.m("DepthSortedSet.add called on an unattached node");
        }
    }

    public final boolean b(LayoutNode layoutNode) {
        if (layoutNode.K()) {
            return this.b.remove(layoutNode);
        }
        j.m("DepthSortedSet.remove called on an unattached node");
        return false;
    }

    public final String toString() {
        return this.b.toString();
    }
}
