package androidx.compose.ui.semantics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.SemanticsModifierNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SemanticsNodeKt {
    /* JADX WARN: Code duplicated, block: B:35:0x0061 A[LOOP:0: B:4:0x000b->B:35:0x0061, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0064 A[EDGE_INSN: B:40:0x0064->B:36:0x0064 BREAK  A[LOOP:0: B:4:0x000b->B:35:0x0061], SYNTHETIC] */
    public static final SemanticsNode a(LayoutNode layoutNode, boolean z) {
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
        Modifier.Node f = ((SemanticsModifierNode) obj).getF();
        SemanticsConfiguration semanticsConfigurationV = layoutNode.v();
        semanticsConfigurationV.getClass();
        return new SemanticsNode(f, z, layoutNode, semanticsConfigurationV);
    }

    public static final LayoutNode b(LayoutNode layoutNode, Function1 function1) {
        for (LayoutNode layoutNodeZ = layoutNode.z(); layoutNodeZ != null; layoutNodeZ = layoutNodeZ.z()) {
            if (((Boolean) function1.i(layoutNodeZ)).booleanValue()) {
                return layoutNodeZ;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x006a A[LOOP:0: B:4:0x000b->B:37:0x006a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x006d A[EDGE_INSN: B:42:0x006d->B:38:0x006d BREAK  A[LOOP:0: B:4:0x000b->B:37:0x006a], SYNTHETIC] */
    public static final SemanticsModifierNode c(LayoutNode layoutNode) {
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
                            if (((SemanticsModifierNode) nodeB).getS()) {
                                obj = nodeB;
                                break loop0;
                            }
                        } else if ((nodeB.h & 8) != 0 && (nodeB instanceof DelegatingNode)) {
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
        return (SemanticsModifierNode) obj;
    }
}
