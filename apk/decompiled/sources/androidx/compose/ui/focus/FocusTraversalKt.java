package androidx.compose.ui.focus;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.j;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class FocusTraversalKt {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[LayoutDirection.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[FocusStateImpl.values().length];
            try {
                iArr2[0] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[1] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[2] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[3] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static final FocusTargetNode a(FocusTargetNode focusTargetNode) {
        int iOrdinal = focusTargetNode.O1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                Modifier.Node node = focusTargetNode.f;
                if (!node.r) {
                    j.m("visitChildren called on an unattached node");
                    return null;
                }
                MutableVector mutableVector = new MutableVector(new Modifier.Node[16]);
                Modifier.Node node2 = node.k;
                if (node2 == null) {
                    DelegatableNodeKt.a(mutableVector, node);
                } else {
                    mutableVector.c(node2);
                }
                while (mutableVector.n()) {
                    Modifier.Node nodeB = (Modifier.Node) mutableVector.p(mutableVector.h - 1);
                    if ((nodeB.i & 1024) == 0) {
                        DelegatableNodeKt.a(mutableVector, nodeB);
                    } else {
                        while (nodeB != null) {
                            if ((nodeB.h & 1024) != 0) {
                                MutableVector mutableVector2 = null;
                                while (nodeB != null) {
                                    if (nodeB instanceof FocusTargetNode) {
                                        FocusTargetNode focusTargetNodeA = a((FocusTargetNode) nodeB);
                                        if (focusTargetNodeA != null) {
                                            return focusTargetNodeA;
                                        }
                                    } else if ((nodeB.h & 1024) != 0 && (nodeB instanceof DelegatingNode)) {
                                        int i = 0;
                                        for (Modifier.Node node3 = ((DelegatingNode) nodeB).t; node3 != null; node3 = node3.k) {
                                            if ((node3.h & 1024) != 0) {
                                                i++;
                                                if (i == 1) {
                                                    nodeB = node3;
                                                } else {
                                                    if (mutableVector2 == null) {
                                                        mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                                    }
                                                    if (nodeB != null) {
                                                        mutableVector2.c(nodeB);
                                                        nodeB = null;
                                                    }
                                                    mutableVector2.c(node3);
                                                }
                                            }
                                        }
                                        if (i == 1) {
                                        }
                                    }
                                    nodeB = DelegatableNodeKt.b(mutableVector2);
                                }
                                break;
                            }
                            nodeB = nodeB.k;
                        }
                    }
                }
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    y5.d();
                    return null;
                }
            }
            return null;
        }
        return focusTargetNode;
    }

    public static final Rect b(FocusTargetNode focusTargetNode) {
        NodeCoordinator nodeCoordinator = focusTargetNode.m;
        return nodeCoordinator != null ? LayoutCoordinatesKt.c(nodeCoordinator).r(nodeCoordinator, false) : Rect.e;
    }

    public static final FocusTargetNode c(FocusTargetNode focusTargetNode) {
        int iOrdinal;
        Modifier.Node node = focusTargetNode.f;
        boolean z = node.r;
        if (z) {
            if (!z) {
                j.m("visitChildren called on an unattached node");
                return null;
            }
            MutableVector mutableVector = new MutableVector(new Modifier.Node[16]);
            Modifier.Node node2 = node.k;
            if (node2 == null) {
                DelegatableNodeKt.a(mutableVector, node);
            } else {
                mutableVector.c(node2);
            }
            while (mutableVector.n()) {
                Modifier.Node nodeB = (Modifier.Node) mutableVector.p(mutableVector.h - 1);
                if ((nodeB.i & 1024) == 0) {
                    DelegatableNodeKt.a(mutableVector, nodeB);
                } else {
                    while (nodeB != null) {
                        if ((nodeB.h & 1024) != 0) {
                            MutableVector mutableVector2 = null;
                            while (nodeB != null) {
                                if (nodeB instanceof FocusTargetNode) {
                                    FocusTargetNode focusTargetNode2 = (FocusTargetNode) nodeB;
                                    if (focusTargetNode2.f.r && ((iOrdinal = focusTargetNode2.O1().ordinal()) == 0 || iOrdinal == 1 || iOrdinal == 2)) {
                                        return focusTargetNode2;
                                    }
                                } else if ((nodeB.h & 1024) != 0 && (nodeB instanceof DelegatingNode)) {
                                    int i = 0;
                                    for (Modifier.Node node3 = ((DelegatingNode) nodeB).t; node3 != null; node3 = node3.k) {
                                        if ((node3.h & 1024) != 0) {
                                            i++;
                                            if (i == 1) {
                                                nodeB = node3;
                                            } else {
                                                if (mutableVector2 == null) {
                                                    mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (nodeB != null) {
                                                    mutableVector2.c(nodeB);
                                                    nodeB = null;
                                                }
                                                mutableVector2.c(node3);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                nodeB = DelegatableNodeKt.b(mutableVector2);
                            }
                            break;
                        }
                        nodeB = nodeB.k;
                    }
                }
            }
        }
        return null;
    }

    public static final boolean d(FocusTargetNode focusTargetNode) {
        LayoutNode layoutNode;
        NodeCoordinator nodeCoordinator;
        LayoutNode layoutNode2;
        NodeCoordinator nodeCoordinator2 = focusTargetNode.m;
        return (nodeCoordinator2 == null || (layoutNode = nodeCoordinator2.n) == null || !layoutNode.L() || (nodeCoordinator = focusTargetNode.m) == null || (layoutNode2 = nodeCoordinator.n) == null || !layoutNode2.K()) ? false : true;
    }
}
