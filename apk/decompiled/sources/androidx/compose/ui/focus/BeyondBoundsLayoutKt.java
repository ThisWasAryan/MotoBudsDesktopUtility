package androidx.compose.ui.focus;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.BeyondBoundsLayout;
import androidx.compose.ui.modifier.ProvidableModifierLocal;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BeyondBoundsLayoutKt {
    /* JADX WARN: Code duplicated, block: B:50:0x0094  */
    /* JADX WARN: Code duplicated, block: B:52:0x009e  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a1 A[PHI: r0
  0x00a1: PHI (r0v9 int) = (r0v4 int), (r0v5 int), (r0v6 int), (r0v7 int), (r0v8 int) binds: [B:53:0x009f, B:56:0x00a4, B:59:0x00a8, B:62:0x00ac, B:65:0x00b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:64:0x00af  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00ba  */
    public static final Object a(FocusTargetNode focusTargetNode, int i, Function1 function1) {
        int i2;
        Modifier.Node nodeB;
        BeyondBoundsLayout beyondBoundsLayout;
        int i3;
        NodeChain nodeChain;
        Modifier.Node node = focusTargetNode.f;
        if (!node.r) {
            j.m("visitAncestors called on an unattached node");
            return null;
        }
        Modifier.Node node2 = node.j;
        LayoutNode layoutNodeE = DelegatableNodeKt.e(focusTargetNode);
        loop0: while (true) {
            i2 = 1;
            if (layoutNodeE == null) {
                nodeB = null;
                break;
            }
            if ((layoutNodeE.F.e.i & 1024) != 0) {
                while (node2 != null) {
                    if ((node2.h & 1024) != 0) {
                        nodeB = node2;
                        MutableVector mutableVector = null;
                        while (nodeB != null) {
                            if (nodeB instanceof FocusTargetNode) {
                                break loop0;
                            }
                            if ((nodeB.h & 1024) != 0 && (nodeB instanceof DelegatingNode)) {
                                int i4 = 0;
                                for (Modifier.Node node3 = ((DelegatingNode) nodeB).t; node3 != null; node3 = node3.k) {
                                    if ((node3.h & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            nodeB = node3;
                                        } else {
                                            if (mutableVector == null) {
                                                mutableVector = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (nodeB != null) {
                                                mutableVector.c(nodeB);
                                                nodeB = null;
                                            }
                                            mutableVector.c(node3);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            nodeB = DelegatableNodeKt.b(mutableVector);
                        }
                    }
                    node2 = node2.j;
                }
            }
            layoutNodeE = layoutNodeE.z();
            node2 = (layoutNodeE == null || (nodeChain = layoutNodeE.F) == null) ? null : nodeChain.d;
        }
        FocusTargetNode focusTargetNode2 = (FocusTargetNode) nodeB;
        if (focusTargetNode2 != null) {
            ProvidableModifierLocal providableModifierLocal = androidx.compose.ui.layout.BeyondBoundsLayoutKt.a;
            if (!Intrinsics.a((BeyondBoundsLayout) focusTargetNode2.k(providableModifierLocal), (BeyondBoundsLayout) focusTargetNode.k(providableModifierLocal))) {
                beyondBoundsLayout = (BeyondBoundsLayout) focusTargetNode.k(androidx.compose.ui.layout.BeyondBoundsLayoutKt.a);
                if (beyondBoundsLayout != null) {
                    i3 = 5;
                    if (i == 5) {
                        i2 = i3;
                    } else {
                        i3 = 6;
                        if (i == 6) {
                            i2 = i3;
                        } else {
                            i3 = 3;
                            if (i == 3) {
                                i2 = i3;
                            } else {
                                i3 = 4;
                                if (i == 4) {
                                    i2 = i3;
                                } else {
                                    i3 = 2;
                                    if (i == 1) {
                                        i2 = i3;
                                    } else if (i != 2) {
                                        j.m("Unsupported direction for beyond bounds layout");
                                    }
                                }
                            }
                        }
                    }
                    return beyondBoundsLayout.a(i2, function1);
                }
            }
        } else {
            beyondBoundsLayout = (BeyondBoundsLayout) focusTargetNode.k(androidx.compose.ui.layout.BeyondBoundsLayoutKt.a);
            if (beyondBoundsLayout != null) {
                i3 = 5;
                if (i == 5) {
                    i2 = i3;
                } else {
                    i3 = 6;
                    if (i == 6) {
                        i2 = i3;
                    } else {
                        i3 = 3;
                        if (i == 3) {
                            i2 = i3;
                        } else {
                            i3 = 4;
                            if (i == 4) {
                                i2 = i3;
                            } else {
                                i3 = 2;
                                if (i == 1) {
                                    i2 = i3;
                                } else if (i != 2) {
                                    j.m("Unsupported direction for beyond bounds layout");
                                }
                            }
                        }
                    }
                }
                return beyondBoundsLayout.a(i2, function1);
            }
        }
        return null;
    }
}
