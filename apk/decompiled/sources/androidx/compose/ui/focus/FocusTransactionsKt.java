package androidx.compose.ui.focus;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.node.Owner;
import defpackage.j;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class FocusTransactionsKt {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[CustomDestinationResult.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[FocusStateImpl.values().length];
            try {
                iArr2[0] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[2] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[1] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[3] = 4;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public static final boolean a(FocusTargetNode focusTargetNode, boolean z, boolean z2) {
        int iOrdinal = focusTargetNode.O1().ordinal();
        FocusStateImpl focusStateImpl = FocusStateImpl.h;
        if (iOrdinal == 0) {
            focusTargetNode.R1(focusStateImpl);
            if (z2) {
                FocusEventModifierNodeKt.b(focusTargetNode);
            }
        } else if (iOrdinal == 1) {
            FocusTargetNode focusTargetNodeC = FocusTraversalKt.c(focusTargetNode);
            if (!(focusTargetNodeC != null ? a(focusTargetNodeC, z, z2) : true)) {
                return false;
            }
            focusTargetNode.R1(focusStateImpl);
            if (z2) {
                FocusEventModifierNodeKt.b(focusTargetNode);
                return true;
            }
        } else {
            if (iOrdinal == 2) {
                if (z) {
                    focusTargetNode.R1(focusStateImpl);
                    if (z2) {
                        FocusEventModifierNodeKt.b(focusTargetNode);
                    }
                }
                return z;
            }
            if (iOrdinal != 3) {
                y5.d();
                return false;
            }
        }
        return true;
    }

    public static final void b(final FocusTargetNode focusTargetNode) {
        ObserverModifierNodeKt.a(focusTargetNode, new Function0<Unit>() { // from class: androidx.compose.ui.focus.FocusTransactionsKt$grantFocus$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                focusTargetNode.N1();
                return Unit.a;
            }
        });
        int iOrdinal = focusTargetNode.O1().ordinal();
        if (iOrdinal == 1 || iOrdinal == 3) {
            focusTargetNode.R1(FocusStateImpl.f);
        }
    }

    public static final CustomDestinationResult c(FocusTargetNode focusTargetNode, int i) {
        int iOrdinal = focusTargetNode.O1().ordinal();
        CustomDestinationResult customDestinationResult = CustomDestinationResult.f;
        if (iOrdinal != 0) {
            CustomDestinationResult customDestinationResult2 = CustomDestinationResult.g;
            if (iOrdinal == 1) {
                FocusTargetNode focusTargetNodeC = FocusTraversalKt.c(focusTargetNode);
                if (focusTargetNodeC == null) {
                    j.x("ActiveParent with no focused child");
                    return null;
                }
                CustomDestinationResult customDestinationResultC = c(focusTargetNodeC, i);
                CustomDestinationResult customDestinationResult3 = customDestinationResultC != customDestinationResult ? customDestinationResultC : null;
                if (customDestinationResult3 != null) {
                    return customDestinationResult3;
                }
                if (!focusTargetNode.s) {
                    focusTargetNode.s = true;
                    try {
                        FocusRequester focusRequester = (FocusRequester) focusTargetNode.N1().k.i(new FocusDirection(i));
                        if (focusRequester == FocusRequester.b) {
                            return customDestinationResult;
                        }
                        if (focusRequester == FocusRequester.c) {
                            return customDestinationResult2;
                        }
                        return focusRequester.a() ? CustomDestinationResult.h : CustomDestinationResult.i;
                    } finally {
                        focusTargetNode.s = false;
                    }
                }
            } else {
                if (iOrdinal == 2) {
                    return customDestinationResult2;
                }
                if (iOrdinal != 3) {
                    y5.d();
                    return null;
                }
            }
        }
        return customDestinationResult;
    }

    public static final CustomDestinationResult d(FocusTargetNode focusTargetNode, int i) {
        if (!focusTargetNode.t) {
            focusTargetNode.t = true;
            try {
                FocusRequester focusRequester = (FocusRequester) focusTargetNode.N1().j.i(new FocusDirection(i));
                if (focusRequester != FocusRequester.b) {
                    if (focusRequester == FocusRequester.c) {
                        return CustomDestinationResult.g;
                    }
                    return focusRequester.a() ? CustomDestinationResult.h : CustomDestinationResult.i;
                }
            } finally {
                focusTargetNode.t = false;
            }
        }
        return CustomDestinationResult.f;
    }

    public static final CustomDestinationResult e(FocusTargetNode focusTargetNode, int i) {
        Modifier.Node nodeB;
        NodeChain nodeChain;
        int iOrdinal = focusTargetNode.O1().ordinal();
        CustomDestinationResult customDestinationResult = CustomDestinationResult.f;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                FocusTargetNode focusTargetNodeC = FocusTraversalKt.c(focusTargetNode);
                if (focusTargetNodeC != null) {
                    return c(focusTargetNodeC, i);
                }
                j.x("ActiveParent with no focused child");
                return null;
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    y5.d();
                    return null;
                }
                Modifier.Node node = focusTargetNode.f;
                if (!node.r) {
                    j.m("visitAncestors called on an unattached node");
                    return null;
                }
                Modifier.Node node2 = node.j;
                LayoutNode layoutNodeE = DelegatableNodeKt.e(focusTargetNode);
                loop0: while (true) {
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
                                        int i2 = 0;
                                        for (Modifier.Node node3 = ((DelegatingNode) nodeB).t; node3 != null; node3 = node3.k) {
                                            if ((node3.h & 1024) != 0) {
                                                i2++;
                                                if (i2 == 1) {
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
                                        if (i2 == 1) {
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
                    int iOrdinal2 = focusTargetNode2.O1().ordinal();
                    if (iOrdinal2 == 0) {
                        return d(focusTargetNode2, i);
                    }
                    if (iOrdinal2 == 1) {
                        return e(focusTargetNode2, i);
                    }
                    if (iOrdinal2 == 2) {
                        return CustomDestinationResult.g;
                    }
                    if (iOrdinal2 != 3) {
                        y5.d();
                        return null;
                    }
                    CustomDestinationResult customDestinationResultE = e(focusTargetNode2, i);
                    CustomDestinationResult customDestinationResult2 = customDestinationResultE != customDestinationResult ? customDestinationResultE : null;
                    return customDestinationResult2 == null ? d(focusTargetNode2, i) : customDestinationResult2;
                }
            }
        }
        return customDestinationResult;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x00bc  */
    public static final boolean f(FocusTargetNode focusTargetNode) {
        Modifier.Node node;
        LayoutNode layoutNode;
        Owner owner;
        NodeChain nodeChain;
        int iOrdinal = focusTargetNode.O1().ordinal();
        boolean zH = true;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                FocusTargetNode focusTargetNodeC = FocusTraversalKt.c(focusTargetNode);
                if (focusTargetNodeC != null ? a(focusTargetNodeC, false, true) : true) {
                    b(focusTargetNode);
                } else {
                    zH = false;
                }
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    y5.d();
                    return false;
                }
                Modifier.Node node2 = focusTargetNode.f;
                if (!node2.r) {
                    j.m("visitAncestors called on an unattached node");
                    return false;
                }
                Modifier.Node node3 = node2.j;
                LayoutNode layoutNodeE = DelegatableNodeKt.e(focusTargetNode);
                loop0: while (true) {
                    node = null;
                    if (layoutNodeE == null) {
                        break;
                    }
                    if ((layoutNodeE.F.e.i & 1024) != 0) {
                        while (node3 != null) {
                            if ((node3.h & 1024) != 0) {
                                Modifier.Node nodeB = node3;
                                MutableVector mutableVector = null;
                                while (nodeB != null) {
                                    if (nodeB instanceof FocusTargetNode) {
                                        node = nodeB;
                                        break loop0;
                                    }
                                    if ((nodeB.h & 1024) != 0 && (nodeB instanceof DelegatingNode)) {
                                        int i = 0;
                                        for (Modifier.Node node4 = ((DelegatingNode) nodeB).t; node4 != null; node4 = node4.k) {
                                            if ((node4.h & 1024) != 0) {
                                                i++;
                                                if (i == 1) {
                                                    nodeB = node4;
                                                } else {
                                                    if (mutableVector == null) {
                                                        mutableVector = new MutableVector(new Modifier.Node[16]);
                                                    }
                                                    if (nodeB != null) {
                                                        mutableVector.c(nodeB);
                                                        nodeB = null;
                                                    }
                                                    mutableVector.c(node4);
                                                }
                                            }
                                        }
                                        if (i == 1) {
                                        }
                                    }
                                    nodeB = DelegatableNodeKt.b(mutableVector);
                                }
                            }
                            node3 = node3.j;
                        }
                    }
                    layoutNodeE = layoutNodeE.z();
                    node3 = (layoutNodeE == null || (nodeChain = layoutNodeE.F) == null) ? null : nodeChain.d;
                }
                FocusTargetNode focusTargetNode2 = (FocusTargetNode) node;
                if (focusTargetNode2 != null) {
                    FocusStateImpl focusStateImplO1 = focusTargetNode2.O1();
                    zH = h(focusTargetNode2, focusTargetNode);
                    if (zH && focusStateImplO1 != focusTargetNode2.O1()) {
                        FocusEventModifierNodeKt.b(focusTargetNode2);
                    }
                } else {
                    NodeCoordinator nodeCoordinator = focusTargetNode.m;
                    if (nodeCoordinator == null || (layoutNode = nodeCoordinator.n) == null || (owner = layoutNode.p) == null) {
                        j.m("Owner not initialized.");
                        return false;
                    }
                    if (owner.requestFocus()) {
                        b(focusTargetNode);
                    } else {
                        zH = false;
                    }
                }
            }
        }
        if (zH) {
            FocusEventModifierNodeKt.b(focusTargetNode);
        }
        return zH;
    }

    public static final boolean g(FocusTargetNode focusTargetNode) {
        FocusTransactionManager focusTransactionManagerH = DelegatableNodeKt.f(focusTargetNode).getFocusOwner().h();
        try {
            if (focusTransactionManagerH.c) {
                FocusTransactionManager.a(focusTransactionManagerH);
            }
            boolean zF = true;
            focusTransactionManagerH.c = true;
            int iOrdinal = e(focusTargetNode, 7).ordinal();
            if (iOrdinal == 0) {
                zF = f(focusTargetNode);
            } else if (iOrdinal == 1) {
                zF = false;
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                zF = false;
            }
            FocusTransactionManager.b(focusTransactionManagerH);
            return zF;
        } catch (Throwable th) {
            FocusTransactionManager.b(focusTransactionManagerH);
            throw th;
        }
    }

    public static final boolean h(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2) {
        Modifier.Node node;
        Modifier.Node nodeB;
        LayoutNode layoutNode;
        Owner owner;
        NodeChain nodeChain;
        NodeChain nodeChain2;
        Modifier.Node node2 = focusTargetNode2.f;
        if (!node2.r) {
            j.m("visitAncestors called on an unattached node");
            return false;
        }
        Modifier.Node node3 = node2.j;
        LayoutNode layoutNodeE = DelegatableNodeKt.e(focusTargetNode2);
        loop0: while (true) {
            node = null;
            if (layoutNodeE == null) {
                nodeB = null;
                break;
            }
            if ((layoutNodeE.F.e.i & 1024) != 0) {
                while (node3 != null) {
                    if ((node3.h & 1024) != 0) {
                        nodeB = node3;
                        MutableVector mutableVector = null;
                        while (nodeB != null) {
                            if (nodeB instanceof FocusTargetNode) {
                                break loop0;
                            }
                            if ((nodeB.h & 1024) != 0 && (nodeB instanceof DelegatingNode)) {
                                int i = 0;
                                for (Modifier.Node node4 = ((DelegatingNode) nodeB).t; node4 != null; node4 = node4.k) {
                                    if ((node4.h & 1024) != 0) {
                                        i++;
                                        if (i == 1) {
                                            nodeB = node4;
                                        } else {
                                            if (mutableVector == null) {
                                                mutableVector = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (nodeB != null) {
                                                mutableVector.c(nodeB);
                                                nodeB = null;
                                            }
                                            mutableVector.c(node4);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            nodeB = DelegatableNodeKt.b(mutableVector);
                        }
                    }
                    node3 = node3.j;
                }
            }
            layoutNodeE = layoutNodeE.z();
            node3 = (layoutNodeE == null || (nodeChain2 = layoutNodeE.F) == null) ? null : nodeChain2.d;
        }
        if (!Intrinsics.a(nodeB, focusTargetNode)) {
            j.m("Non child node cannot request focus.");
            return false;
        }
        int iOrdinal = focusTargetNode.O1().ordinal();
        FocusStateImpl focusStateImpl = FocusStateImpl.g;
        if (iOrdinal == 0) {
            b(focusTargetNode2);
            focusTargetNode.R1(focusStateImpl);
            return true;
        }
        if (iOrdinal == 1) {
            if (FocusTraversalKt.c(focusTargetNode) == null) {
                j.x("ActiveParent with no focused child");
                return false;
            }
            FocusTargetNode focusTargetNodeC = FocusTraversalKt.c(focusTargetNode);
            if (focusTargetNodeC != null ? a(focusTargetNodeC, false, true) : true) {
                b(focusTargetNode2);
                return true;
            }
        } else if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                y5.d();
                return false;
            }
            Modifier.Node node5 = focusTargetNode.f;
            if (!node5.r) {
                j.m("visitAncestors called on an unattached node");
                return false;
            }
            Modifier.Node node6 = node5.j;
            LayoutNode layoutNodeE2 = DelegatableNodeKt.e(focusTargetNode);
            loop4: while (layoutNodeE2 != null) {
                if ((layoutNodeE2.F.e.i & 1024) != 0) {
                    while (node6 != null) {
                        if ((node6.h & 1024) != 0) {
                            Modifier.Node nodeB2 = node6;
                            MutableVector mutableVector2 = null;
                            while (nodeB2 != null) {
                                if (nodeB2 instanceof FocusTargetNode) {
                                    node = nodeB2;
                                    break loop4;
                                }
                                if ((nodeB2.h & 1024) != 0 && (nodeB2 instanceof DelegatingNode)) {
                                    int i2 = 0;
                                    for (Modifier.Node node7 = ((DelegatingNode) nodeB2).t; node7 != null; node7 = node7.k) {
                                        if ((node7.h & 1024) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                nodeB2 = node7;
                                            } else {
                                                if (mutableVector2 == null) {
                                                    mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (nodeB2 != null) {
                                                    mutableVector2.c(nodeB2);
                                                    nodeB2 = null;
                                                }
                                                mutableVector2.c(node7);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                nodeB2 = DelegatableNodeKt.b(mutableVector2);
                            }
                        }
                        node6 = node6.j;
                    }
                }
                layoutNodeE2 = layoutNodeE2.z();
                node6 = (layoutNodeE2 == null || (nodeChain = layoutNodeE2.F) == null) ? null : nodeChain.d;
            }
            FocusTargetNode focusTargetNode3 = (FocusTargetNode) node;
            if (focusTargetNode3 == null) {
                NodeCoordinator nodeCoordinator = focusTargetNode.m;
                if (nodeCoordinator == null || (layoutNode = nodeCoordinator.n) == null || (owner = layoutNode.p) == null) {
                    j.m("Owner not initialized.");
                    return false;
                }
                if (owner.requestFocus()) {
                    focusTargetNode.R1(FocusStateImpl.f);
                    return h(focusTargetNode, focusTargetNode2);
                }
            }
            if (focusTargetNode3 != null && h(focusTargetNode3, focusTargetNode)) {
                boolean zH = h(focusTargetNode, focusTargetNode2);
                if (focusTargetNode.O1() != focusStateImpl) {
                    j.m("Deactivated node is focused");
                    return false;
                }
                if (zH) {
                    FocusEventModifierNodeKt.b(focusTargetNode3);
                }
                return zH;
            }
        }
        return false;
    }
}
