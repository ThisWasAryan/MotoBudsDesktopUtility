package androidx.compose.ui.node;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import defpackage.h9;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/Modifier$Node;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class DelegatingNode extends Modifier.Node {
    public final int s = NodeKindKt.f(this);
    public Modifier.Node t;

    @Override // androidx.compose.ui.Modifier.Node
    public final void E1() {
        super.E1();
        for (Modifier.Node node = this.t; node != null; node = node.k) {
            node.M1(this.m);
            if (!node.r) {
                node.E1();
            }
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void F1() {
        for (Modifier.Node node = this.t; node != null; node = node.k) {
            node.F1();
        }
        super.F1();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void J1() {
        super.J1();
        for (Modifier.Node node = this.t; node != null; node = node.k) {
            node.J1();
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void K1() {
        for (Modifier.Node node = this.t; node != null; node = node.k) {
            node.K1();
        }
        super.K1();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void L1() {
        super.L1();
        for (Modifier.Node node = this.t; node != null; node = node.k) {
            node.L1();
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void M1(NodeCoordinator nodeCoordinator) {
        this.m = nodeCoordinator;
        for (Modifier.Node node = this.t; node != null; node = node.k) {
            node.M1(nodeCoordinator);
        }
    }

    public final void N1(Modifier.Node node) {
        Modifier.Node node2;
        Modifier.Node node3 = node.f;
        if (node3 != node) {
            Modifier.Node node4 = node.j;
            if (node3 == this.f && Intrinsics.a(node4, this)) {
                return;
            }
            j.m("Cannot delegate to an already delegated node");
            return;
        }
        if (node3.r) {
            j.m("Cannot delegate to an already attached node");
            return;
        }
        node3.f = this.f;
        int i = this.h;
        int iG = NodeKindKt.g(node3);
        node3.h = iG;
        int i2 = this.h;
        int i3 = iG & 2;
        if (i3 != 0 && (i2 & 2) != 0 && !(this instanceof LayoutModifierNode)) {
            h9.u("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: ", this, "\nDelegate Node: ", node3);
            return;
        }
        node3.k = this.t;
        this.t = node3;
        node3.j = this;
        int i4 = iG | i2;
        this.h = i4;
        if (i2 != i4) {
            Modifier.Node node5 = this.f;
            if (node5 == this) {
                this.i = i4;
            }
            if (this.r) {
                Modifier.Node node6 = this;
                while (node6 != null) {
                    i4 |= node6.h;
                    node6.h = i4;
                    if (node6 == node5) {
                        break;
                    } else {
                        node6 = node6.j;
                    }
                }
                int i5 = i4 | ((node6 == null || (node2 = node6.k) == null) ? 0 : node2.i);
                while (node6 != null) {
                    i5 |= node6.h;
                    node6.i = i5;
                    node6 = node6.j;
                }
            }
        }
        if (this.r) {
            if (i3 == 0 || (i & 2) != 0) {
                M1(this.m);
            } else {
                NodeChain nodeChain = DelegatableNodeKt.e(this).F;
                this.f.M1(null);
                nodeChain.g();
            }
            node3.E1();
            node3.K1();
            NodeKindKt.a(node3);
        }
    }
}
