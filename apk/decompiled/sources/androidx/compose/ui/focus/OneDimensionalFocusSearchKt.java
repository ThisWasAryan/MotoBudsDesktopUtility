package androidx.compose.ui.focus;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.BeyondBoundsLayout;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import defpackage.j;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class OneDimensionalFocusSearchKt {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[FocusStateImpl.values().length];
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[0] = 2;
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

    /* JADX WARN: Code duplicated, block: B:38:0x007a A[RETURN] */
    public static final boolean a(FocusTargetNode focusTargetNode, Function1 function1) {
        int iOrdinal = focusTargetNode.O1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                FocusTargetNode focusTargetNodeC = FocusTraversalKt.c(focusTargetNode);
                if (focusTargetNodeC == null) {
                    j.m("ActiveParent must have a focusedChild");
                    return false;
                }
                int iOrdinal2 = focusTargetNodeC.O1().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        if (a(focusTargetNodeC, function1) || c(focusTargetNode, focusTargetNodeC, 2, function1) || (focusTargetNodeC.N1().a && ((Boolean) ((FocusOwnerImpl$moveFocus$foundNextItem$1) function1).i(focusTargetNodeC)).booleanValue())) {
                            return true;
                        }
                        return false;
                    }
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            y5.d();
                            return false;
                        }
                        j.m("ActiveParent must have a focusedChild");
                        return false;
                    }
                }
                return c(focusTargetNode, focusTargetNodeC, 2, function1);
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    y5.d();
                    return false;
                }
                if (!d(focusTargetNode, function1)) {
                    if (!(focusTargetNode.N1().a ? ((Boolean) ((FocusOwnerImpl$moveFocus$foundNextItem$1) function1).i(focusTargetNode)).booleanValue() : false)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return d(focusTargetNode, function1);
    }

    public static final boolean b(FocusTargetNode focusTargetNode, Function1 function1) {
        int iOrdinal = focusTargetNode.O1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                FocusTargetNode focusTargetNodeC = FocusTraversalKt.c(focusTargetNode);
                if (focusTargetNodeC != null) {
                    return b(focusTargetNodeC, function1) || c(focusTargetNode, focusTargetNodeC, 1, function1);
                }
                j.m("ActiveParent must have a focusedChild");
                return false;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return focusTargetNode.N1().a ? ((Boolean) ((FocusOwnerImpl$moveFocus$foundNextItem$1) function1).i(focusTargetNode)).booleanValue() : e(focusTargetNode, function1);
                }
                y5.d();
                return false;
            }
        }
        return e(focusTargetNode, function1);
    }

    public static final boolean c(final FocusTargetNode focusTargetNode, final FocusTargetNode focusTargetNode2, final int i, final Function1 function1) {
        if (f(focusTargetNode, focusTargetNode2, i, function1)) {
            return true;
        }
        Boolean bool = (Boolean) BeyondBoundsLayoutKt.a(focusTargetNode, i, new Function1<BeyondBoundsLayout.BeyondBoundsScope, Boolean>() { // from class: androidx.compose.ui.focus.OneDimensionalFocusSearchKt$generateAndSearchChildren$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                BeyondBoundsLayout.BeyondBoundsScope beyondBoundsScope = (BeyondBoundsLayout.BeyondBoundsScope) obj;
                boolean zF = OneDimensionalFocusSearchKt.f(focusTargetNode, focusTargetNode2, i, function1);
                Boolean boolValueOf = Boolean.valueOf(zF);
                if (zF || !beyondBoundsScope.a()) {
                    return boolValueOf;
                }
                return null;
            }
        });
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean d(FocusTargetNode focusTargetNode, Function1 function1) {
        MutableVector mutableVector = new MutableVector(new FocusTargetNode[16]);
        Modifier.Node node = focusTargetNode.f;
        if (!node.r) {
            j.m("visitChildren called on an unattached node");
            return false;
        }
        MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16]);
        Modifier.Node node2 = node.k;
        if (node2 == null) {
            DelegatableNodeKt.a(mutableVector2, node);
        } else {
            mutableVector2.c(node2);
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
                                mutableVector.c((FocusTargetNode) nodeB);
                            } else if ((nodeB.h & 1024) != 0 && (nodeB instanceof DelegatingNode)) {
                                int i = 0;
                                for (Modifier.Node node3 = ((DelegatingNode) nodeB).t; node3 != null; node3 = node3.k) {
                                    if ((node3.h & 1024) != 0) {
                                        i++;
                                        if (i == 1) {
                                            nodeB = node3;
                                        } else {
                                            if (mutableVector3 == null) {
                                                mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (nodeB != null) {
                                                mutableVector3.c(nodeB);
                                                nodeB = null;
                                            }
                                            mutableVector3.c(node3);
                                        }
                                    }
                                }
                                if (i == 1) {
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
        mutableVector.s(FocusableChildrenComparator.f);
        int i2 = mutableVector.h;
        if (i2 > 0) {
            int i3 = i2 - 1;
            Object[] objArr = mutableVector.f;
            do {
                FocusTargetNode focusTargetNode2 = (FocusTargetNode) objArr[i3];
                if (FocusTraversalKt.d(focusTargetNode2) && a(focusTargetNode2, function1)) {
                    return true;
                }
                i3--;
            } while (i3 >= 0);
        }
        return false;
    }

    public static final boolean e(FocusTargetNode focusTargetNode, Function1 function1) {
        MutableVector mutableVector = new MutableVector(new FocusTargetNode[16]);
        Modifier.Node node = focusTargetNode.f;
        if (!node.r) {
            j.m("visitChildren called on an unattached node");
            return false;
        }
        MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16]);
        Modifier.Node node2 = node.k;
        if (node2 == null) {
            DelegatableNodeKt.a(mutableVector2, node);
        } else {
            mutableVector2.c(node2);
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
                                mutableVector.c((FocusTargetNode) nodeB);
                            } else if ((nodeB.h & 1024) != 0 && (nodeB instanceof DelegatingNode)) {
                                int i = 0;
                                for (Modifier.Node node3 = ((DelegatingNode) nodeB).t; node3 != null; node3 = node3.k) {
                                    if ((node3.h & 1024) != 0) {
                                        i++;
                                        if (i == 1) {
                                            nodeB = node3;
                                        } else {
                                            if (mutableVector3 == null) {
                                                mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (nodeB != null) {
                                                mutableVector3.c(nodeB);
                                                nodeB = null;
                                            }
                                            mutableVector3.c(node3);
                                        }
                                    }
                                }
                                if (i == 1) {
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
        mutableVector.s(FocusableChildrenComparator.f);
        int i2 = mutableVector.h;
        if (i2 > 0) {
            Object[] objArr = mutableVector.f;
            int i3 = 0;
            do {
                FocusTargetNode focusTargetNode2 = (FocusTargetNode) objArr[i3];
                if (FocusTraversalKt.d(focusTargetNode2) && b(focusTargetNode2, function1)) {
                    return true;
                }
                i3++;
            } while (i3 < i2);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x018d  */
    /* JADX WARN: Code duplicated, block: B:125:0x019a  */
    /* JADX WARN: Code duplicated, block: B:156:0x013b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x0178 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0119  */
    /* JADX WARN: Code duplicated, block: B:84:0x0121  */
    /* JADX WARN: Code duplicated, block: B:86:0x012b A[ADDED_TO_REGION, LOOP:6: B:86:0x012b->B:114:0x0178, LOOP_START, PHI: r12
  0x012b: PHI (r12v10 androidx.compose.ui.Modifier$Node) = (r12v5 androidx.compose.ui.Modifier$Node), (r12v11 androidx.compose.ui.Modifier$Node) binds: [B:85:0x0129, B:114:0x0178] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:87:0x012d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0133  */
    /* JADX WARN: Code duplicated, block: B:91:0x0137  */
    /* JADX WARN: Code duplicated, block: B:94:0x013d  */
    public static final boolean f(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2, int i, Function1 function1) {
        Modifier.Node node;
        Modifier.Node node2;
        Modifier.Node node3;
        LayoutNode layoutNodeE;
        NodeChain nodeChain;
        Modifier.Node nodeB;
        MutableVector mutableVector;
        if (focusTargetNode.O1() != FocusStateImpl.g) {
            j.m("This function should only be used within a parent that has focus.");
            return false;
        }
        MutableVector mutableVector2 = new MutableVector(new FocusTargetNode[16]);
        Modifier.Node node4 = focusTargetNode.f;
        if (!node4.r) {
            j.m("visitChildren called on an unattached node");
            return false;
        }
        MutableVector mutableVector3 = new MutableVector(new Modifier.Node[16]);
        Modifier.Node node5 = node4.k;
        if (node5 == null) {
            DelegatableNodeKt.a(mutableVector3, node4);
        } else {
            mutableVector3.c(node5);
        }
        while (true) {
            node = null;
            if (!mutableVector3.n()) {
                break;
            }
            Modifier.Node nodeB2 = (Modifier.Node) mutableVector3.p(mutableVector3.h - 1);
            if ((nodeB2.i & 1024) == 0) {
                DelegatableNodeKt.a(mutableVector3, nodeB2);
            } else {
                while (nodeB2 != null) {
                    if ((nodeB2.h & 1024) != 0) {
                        MutableVector mutableVector4 = null;
                        while (nodeB2 != null) {
                            if (nodeB2 instanceof FocusTargetNode) {
                                mutableVector2.c((FocusTargetNode) nodeB2);
                            } else if ((nodeB2.h & 1024) != 0 && (nodeB2 instanceof DelegatingNode)) {
                                int i2 = 0;
                                for (Modifier.Node node6 = ((DelegatingNode) nodeB2).t; node6 != null; node6 = node6.k) {
                                    if ((node6.h & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            nodeB2 = node6;
                                        } else {
                                            if (mutableVector4 == null) {
                                                mutableVector4 = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (nodeB2 != null) {
                                                mutableVector4.c(nodeB2);
                                                nodeB2 = null;
                                            }
                                            mutableVector4.c(node6);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            nodeB2 = DelegatableNodeKt.b(mutableVector4);
                        }
                        break;
                    }
                    nodeB2 = nodeB2.k;
                }
            }
        }
        mutableVector2.s(FocusableChildrenComparator.f);
        if (i != 1) {
            if (i != 2) {
                j.m("This function should only be used for 1-D focus search");
                return false;
            }
            int i3 = new IntRange(0, mutableVector2.h - 1, 1).g;
            if (i3 >= 0) {
                boolean z = false;
                while (true) {
                    if (z) {
                        FocusTargetNode focusTargetNode3 = (FocusTargetNode) mutableVector2.f[i3];
                        if (FocusTraversalKt.d(focusTargetNode3) && a(focusTargetNode3, function1)) {
                            return true;
                        }
                    }
                    if (Intrinsics.a(mutableVector2.f[i3], focusTargetNode2)) {
                        z = true;
                    }
                    if (i3 == 0) {
                        break;
                    }
                    i3--;
                }
            }
            if (i != 1) {
                node2 = focusTargetNode.f;
                if (node2.r) {
                    node3 = node2.j;
                    layoutNodeE = DelegatableNodeKt.e(focusTargetNode);
                    loop5: while (layoutNodeE != null) {
                        if ((layoutNodeE.F.e.i & 1024) != 0) {
                            while (node3 != null) {
                                if ((node3.h & 1024) != 0) {
                                    nodeB = node3;
                                    mutableVector = null;
                                    while (nodeB != null) {
                                        if (nodeB instanceof FocusTargetNode) {
                                            node = nodeB;
                                            break loop5;
                                        }
                                        if ((nodeB.h & 1024) == 0) {
                                        }
                                        nodeB = DelegatableNodeKt.b(mutableVector);
                                    }
                                }
                                node3 = node3.j;
                            }
                        }
                        layoutNodeE = layoutNodeE.z();
                        if (layoutNodeE != null) {
                        }
                    }
                    if (node != null) {
                        return ((Boolean) ((FocusOwnerImpl$moveFocus$foundNextItem$1) function1).i(focusTargetNode)).booleanValue();
                    }
                } else {
                    j.m("visitAncestors called on an unattached node");
                }
            }
            return false;
        }
        int i4 = new IntRange(0, mutableVector2.h - 1, 1).g;
        if (i4 >= 0) {
            boolean z2 = false;
            int i5 = 0;
            while (true) {
                if (z2) {
                    FocusTargetNode focusTargetNode4 = (FocusTargetNode) mutableVector2.f[i5];
                    if (FocusTraversalKt.d(focusTargetNode4) && b(focusTargetNode4, function1)) {
                        return true;
                    }
                }
                if (Intrinsics.a(mutableVector2.f[i5], focusTargetNode2)) {
                    z2 = true;
                }
                if (i5 == i4) {
                    break;
                }
                i5++;
            }
        }
        if (i != 1 && focusTargetNode.N1().a) {
            node2 = focusTargetNode.f;
            if (node2.r) {
                node3 = node2.j;
                layoutNodeE = DelegatableNodeKt.e(focusTargetNode);
                loop5: while (layoutNodeE != null) {
                    if ((layoutNodeE.F.e.i & 1024) != 0) {
                        while (node3 != null) {
                            if ((node3.h & 1024) != 0) {
                                nodeB = node3;
                                mutableVector = null;
                                while (nodeB != null) {
                                    if (nodeB instanceof FocusTargetNode) {
                                        node = nodeB;
                                        break loop5;
                                    }
                                    if ((nodeB.h & 1024) == 0 && (nodeB instanceof DelegatingNode)) {
                                        int i6 = 0;
                                        for (Modifier.Node node7 = ((DelegatingNode) nodeB).t; node7 != null; node7 = node7.k) {
                                            if ((node7.h & 1024) != 0) {
                                                i6++;
                                                if (i6 == 1) {
                                                    nodeB = node7;
                                                } else {
                                                    if (mutableVector == null) {
                                                        mutableVector = new MutableVector(new Modifier.Node[16]);
                                                    }
                                                    if (nodeB != null) {
                                                        mutableVector.c(nodeB);
                                                        nodeB = null;
                                                    }
                                                    mutableVector.c(node7);
                                                }
                                            }
                                        }
                                        if (i6 == 1) {
                                        }
                                    }
                                    nodeB = DelegatableNodeKt.b(mutableVector);
                                }
                            }
                            node3 = node3.j;
                        }
                    }
                    layoutNodeE = layoutNodeE.z();
                    node3 = (layoutNodeE != null || (nodeChain = layoutNodeE.F) == null) ? null : nodeChain.d;
                }
                if (node != null) {
                    return ((Boolean) ((FocusOwnerImpl$moveFocus$foundNextItem$1) function1).i(focusTargetNode)).booleanValue();
                }
            } else {
                j.m("visitAncestors called on an unattached node");
            }
        }
        return false;
    }
}
