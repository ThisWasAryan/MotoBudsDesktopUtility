package androidx.compose.foundation.gestures;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/Draggable2DElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/gestures/Draggable2DNode;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class Draggable2DElement extends ModifierNodeElement<Draggable2DNode> {
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node a() {
        return new Draggable2DNode();
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void d(Modifier.Node node) {
        Draggable2DNode draggable2DNode = (Draggable2DNode) node;
        draggable2DNode.getClass();
        boolean z = true;
        boolean z2 = !true;
        draggable2DNode.u = null;
        if (draggable2DNode.v) {
            draggable2DNode.v = false;
            draggable2DNode.R1();
            z2 = true;
        }
        if (!Intrinsics.a(draggable2DNode.w, null)) {
            draggable2DNode.R1();
            draggable2DNode.w = null;
        }
        draggable2DNode.x = null;
        draggable2DNode.y = null;
        draggable2DNode.z = null;
        if (draggable2DNode.A) {
            draggable2DNode.A = false;
        } else {
            z = z2;
        }
        if (z) {
            draggable2DNode.F.A1();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Draggable2DElement.class != obj.getClass()) {
            return false;
        }
        return true;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final int hashCode() {
        throw null;
    }
}
