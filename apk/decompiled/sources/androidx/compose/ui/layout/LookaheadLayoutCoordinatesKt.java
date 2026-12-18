package androidx.compose.ui.layout;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LookaheadDelegate;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class LookaheadLayoutCoordinatesKt {
    public static final LookaheadDelegate a(LookaheadDelegate lookaheadDelegate) {
        LayoutNode layoutNodeZ = lookaheadDelegate.n.n;
        while (true) {
            LayoutNode layoutNodeZ2 = layoutNodeZ.z();
            if ((layoutNodeZ2 != null ? layoutNodeZ2.j : null) == null) {
                LookaheadDelegate o = layoutNodeZ.F.c.getO();
                o.getClass();
                return o;
            }
            LayoutNode layoutNodeZ3 = layoutNodeZ.z();
            LayoutNode layoutNode = layoutNodeZ3 != null ? layoutNodeZ3.j : null;
            layoutNode.getClass();
            if (layoutNode.i) {
                layoutNodeZ = layoutNodeZ.z();
                layoutNodeZ.getClass();
            } else {
                LayoutNode layoutNodeZ4 = layoutNodeZ.z();
                layoutNodeZ4.getClass();
                layoutNodeZ = layoutNodeZ4.j;
                layoutNodeZ.getClass();
            }
        }
    }
}
