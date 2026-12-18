package androidx.compose.ui.semantics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.SemanticsModifierNode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/semantics/SemanticsOwner;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SemanticsOwner {
    public final LayoutNode a;

    public SemanticsOwner(LayoutNode layoutNode) {
        this.a = layoutNode;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0064 A[LOOP:0: B:4:0x000e->B:35:0x0064, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0067 A[EDGE_INSN: B:40:0x0067->B:36:0x0067 BREAK  A[LOOP:0: B:4:0x000e->B:35:0x0064], SYNTHETIC] */
    public final SemanticsNode a() {
        LayoutNode layoutNode = this.a;
        Modifier.Node node = layoutNode.F.e;
        Object obj = null;
        if ((node.i & 8) != 0) {
            loop0: while (node != null) {
                if ((node.h & 8) == 0) {
                    if ((node.i & 8) != 0) {
                        break;
                        break;
                    }
                    node = node.k;
                } else {
                    Modifier.Node nodeB = node;
                    MutableVector mutableVector = null;
                    while (nodeB != null) {
                        if (nodeB instanceof SemanticsModifierNode) {
                            obj = nodeB;
                            break loop0;
                        }
                        if ((nodeB.h & 8) != 0 && (nodeB instanceof DelegatingNode)) {
                            int i = 0;
                            for (Modifier.Node node2 = ((DelegatingNode) nodeB).t; node2 != null; node2 = node2.k) {
                                if ((node2.h & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        nodeB = node2;
                                    } else {
                                        if (mutableVector == null) {
                                            mutableVector = new MutableVector(new Modifier.Node[16]);
                                        }
                                        if (nodeB != null) {
                                            mutableVector.c(nodeB);
                                            nodeB = null;
                                        }
                                        mutableVector.c(node2);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        nodeB = DelegatableNodeKt.b(mutableVector);
                    }
                    if ((node.i & 8) != 0) {
                        break;
                    }
                    node = node.k;
                }
            }
        }
        obj.getClass();
        return new SemanticsNode(((SemanticsModifierNode) obj).getF(), false, layoutNode, new SemanticsConfiguration());
    }
}
