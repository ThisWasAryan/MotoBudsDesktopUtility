package androidx.compose.ui.focus;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class FocusRequesterModifierNodeKt {
    public static final boolean a(FocusRequesterModifierNode focusRequesterModifierNode) {
        Modifier.Node f = focusRequesterModifierNode.getF();
        MutableVector mutableVector = null;
        while (true) {
            FocusRequesterModifierNodeKt$requestFocus$1$1 focusRequesterModifierNodeKt$requestFocus$1$1 = FocusRequesterModifierNodeKt$requestFocus$1$1.g;
            int i = 0;
            if (f == null) {
                if (!focusRequesterModifierNode.getF().r) {
                    j.m("visitChildren called on an unattached node");
                    return false;
                }
                MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16]);
                Modifier.Node node = focusRequesterModifierNode.getF().k;
                if (node == null) {
                    DelegatableNodeKt.a(mutableVector2, focusRequesterModifierNode.getF());
                } else {
                    mutableVector2.c(node);
                }
                while (mutableVector2.n()) {
                    Modifier.Node nodeB = (Modifier.Node) mutableVector2.p(mutableVector2.h - 1);
                    if ((nodeB.i & 1024) == 0) {
                        DelegatableNodeKt.a(mutableVector2, nodeB);
                    } else {
                        while (nodeB != null) {
                            if ((nodeB.h & 1024) != 0) {
                                MutableVector mutableVector3 = null;
                                while (nodeB != null) {
                                    if (nodeB instanceof FocusTargetNode) {
                                        FocusTargetNode focusTargetNode = (FocusTargetNode) nodeB;
                                        return focusTargetNode.N1().a ? FocusTransactionsKt.g(focusTargetNode) : TwoDimensionalFocusSearchKt.e(focusTargetNode, 7, focusRequesterModifierNodeKt$requestFocus$1$1);
                                    }
                                    if ((nodeB.h & 1024) != 0 && (nodeB instanceof DelegatingNode)) {
                                        int i2 = 0;
                                        for (Modifier.Node node2 = ((DelegatingNode) nodeB).t; node2 != null; node2 = node2.k) {
                                            if ((node2.h & 1024) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    nodeB = node2;
                                                } else {
                                                    if (mutableVector3 == null) {
                                                        mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                                    }
                                                    if (nodeB != null) {
                                                        mutableVector3.c(nodeB);
                                                        nodeB = null;
                                                    }
                                                    mutableVector3.c(node2);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    nodeB = DelegatableNodeKt.b(mutableVector3);
                                }
                                break;
                            }
                            nodeB = nodeB.k;
                        }
                    }
                }
                return false;
            }
            if (f instanceof FocusTargetNode) {
                FocusTargetNode focusTargetNode2 = (FocusTargetNode) f;
                return focusTargetNode2.N1().a ? FocusTransactionsKt.g(focusTargetNode2) : TwoDimensionalFocusSearchKt.e(focusTargetNode2, 7, focusRequesterModifierNodeKt$requestFocus$1$1);
            }
            if ((f.h & 1024) != 0 && (f instanceof DelegatingNode)) {
                for (Modifier.Node node3 = ((DelegatingNode) f).t; node3 != null; node3 = node3.k) {
                    if ((node3.h & 1024) != 0) {
                        i++;
                        if (i == 1) {
                            f = node3;
                        } else {
                            if (mutableVector == null) {
                                mutableVector = new MutableVector(new Modifier.Node[16]);
                            }
                            if (f != null) {
                                mutableVector.c(f);
                                f = null;
                            }
                            mutableVector.c(node3);
                        }
                    }
                }
                if (i == 1) {
                }
            }
            f = DelegatableNodeKt.b(mutableVector);
        }
    }
}
