package androidx.compose.ui.focus;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class FocusEventModifierNodeKt {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[FocusStateImpl.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static final FocusStateImpl a(FocusEventModifierNode focusEventModifierNode) {
        Modifier.Node f = focusEventModifierNode.getF();
        MutableVector mutableVector = null;
        while (true) {
            int i = 0;
            if (f == null) {
                if (!focusEventModifierNode.getF().r) {
                    j.m("visitChildren called on an unattached node");
                    return null;
                }
                MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16]);
                Modifier.Node node = focusEventModifierNode.getF().k;
                if (node == null) {
                    DelegatableNodeKt.a(mutableVector2, focusEventModifierNode.getF());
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
                                        FocusStateImpl focusStateImplO1 = ((FocusTargetNode) nodeB).O1();
                                        int iOrdinal = focusStateImplO1.ordinal();
                                        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                                            return focusStateImplO1;
                                        }
                                    } else if ((nodeB.h & 1024) != 0 && (nodeB instanceof DelegatingNode)) {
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
                return FocusStateImpl.h;
            }
            if (f instanceof FocusTargetNode) {
                FocusStateImpl focusStateImplO2 = ((FocusTargetNode) f).O1();
                int iOrdinal2 = focusStateImplO2.ordinal();
                if (iOrdinal2 == 0 || iOrdinal2 == 1 || iOrdinal2 == 2) {
                    return focusStateImplO2;
                }
            } else if ((f.h & 1024) != 0 && (f instanceof DelegatingNode)) {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v5 */
    public static final void b(FocusTargetNode focusTargetNode) {
        NodeChain nodeChain;
        Modifier.Node node = focusTargetNode.f;
        if (!node.r) {
            j.m("visitAncestors called on an unattached node");
            return;
        }
        LayoutNode layoutNodeE = DelegatableNodeKt.e(focusTargetNode);
        Modifier.Node node2 = node;
        while (layoutNodeE != null) {
            if ((layoutNodeE.F.e.i & 5120) != 0) {
                while (node2 != null) {
                    int i = node2.h;
                    if ((i & 5120) != 0) {
                        if (node2 != node && (i & 1024) != 0) {
                            return;
                        }
                        if ((i & 4096) != 0) {
                            ?? B = node2;
                            ?? mutableVector = 0;
                            while (B != 0) {
                                if (B instanceof FocusEventModifierNode) {
                                    FocusEventModifierNode focusEventModifierNode = (FocusEventModifierNode) B;
                                    focusEventModifierNode.s(a(focusEventModifierNode));
                                } else if ((B.h & 4096) != 0 && (B instanceof DelegatingNode)) {
                                    Modifier.Node node3 = ((DelegatingNode) B).t;
                                    int i2 = 0;
                                    B = B;
                                    mutableVector = mutableVector;
                                    while (node3 != null) {
                                        if ((node3.h & 4096) != 0) {
                                            i2++;
                                            mutableVector = mutableVector;
                                            if (i2 == 1) {
                                                B = node3;
                                            } else {
                                                if (mutableVector == 0) {
                                                    mutableVector = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (B != 0) {
                                                    mutableVector.c(B);
                                                    B = 0;
                                                }
                                                mutableVector.c(node3);
                                            }
                                        }
                                        node3 = node3.k;
                                        B = B;
                                        mutableVector = mutableVector;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                B = DelegatableNodeKt.b(mutableVector);
                            }
                        }
                    }
                    node2 = node2.j;
                }
            }
            layoutNodeE = layoutNodeE.z();
            node2 = (layoutNodeE == null || (nodeChain = layoutNodeE.F) == null) ? null : nodeChain.d;
        }
    }
}
