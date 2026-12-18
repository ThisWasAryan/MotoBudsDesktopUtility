package androidx.compose.ui.node;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import defpackage.j;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/node/NodeChain;", "", "Differ", "Logger", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class NodeChain {
    public final LayoutNode a;
    public final InnerNodeCoordinator b;
    public NodeCoordinator c;
    public final TailModifierNode d;
    public Modifier.Node e;
    public MutableVector f;
    public MutableVector g;
    public Differ h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/node/NodeChain$Differ;", "Landroidx/compose/ui/node/DiffCallback;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class Differ implements DiffCallback {
        public Modifier.Node a;
        public int b;
        public MutableVector c;
        public MutableVector d;
        public boolean e;

        public Differ(Modifier.Node node, int i, MutableVector mutableVector, MutableVector mutableVector2, boolean z) {
            this.a = node;
            this.b = i;
            this.c = mutableVector;
            this.d = mutableVector2;
            this.e = z;
        }

        public final boolean a(int i, int i2) {
            MutableVector mutableVector = this.c;
            int i3 = this.b;
            return NodeChainKt.a((Modifier.Element) mutableVector.f[i + i3], (Modifier.Element) this.d.f[i3 + i2]) != 0;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b`\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/node/NodeChain$Logger;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public interface Logger {
    }

    public NodeChain(LayoutNode layoutNode) {
        this.a = layoutNode;
        InnerNodeCoordinator innerNodeCoordinator = new InnerNodeCoordinator(layoutNode);
        this.b = innerNodeCoordinator;
        this.c = innerNodeCoordinator;
        TailModifierNode tailModifierNode = innerNodeCoordinator.N;
        this.d = tailModifierNode;
        this.e = tailModifierNode;
    }

    public static final void a(NodeChain nodeChain, Modifier.Node node, NodeCoordinator nodeCoordinator) {
        for (Modifier.Node node2 = node.j; node2 != null; node2 = node2.j) {
            if (node2 == NodeChainKt.a) {
                LayoutNode layoutNodeZ = nodeChain.a.z();
                nodeCoordinator.p = layoutNodeZ != null ? layoutNodeZ.F.b : null;
                nodeChain.c = nodeCoordinator;
                return;
            } else {
                if ((node2.h & 2) != 0) {
                    return;
                }
                node2.M1(nodeCoordinator);
            }
        }
    }

    public static Modifier.Node b(Modifier.Element element, Modifier.Node node) {
        Modifier.Node nodeA;
        if (element instanceof ModifierNodeElement) {
            nodeA = ((ModifierNodeElement) element).a();
            nodeA.h = NodeKindKt.g(nodeA);
        } else {
            BackwardsCompatNode backwardsCompatNode = new BackwardsCompatNode();
            backwardsCompatNode.h = NodeKindKt.e(element);
            backwardsCompatNode.s = element;
            backwardsCompatNode.t = true;
            backwardsCompatNode.v = new HashSet();
            nodeA = backwardsCompatNode;
        }
        if (nodeA.r) {
            j.m("A ModifierNodeElement cannot return an already attached node from create() ");
            return null;
        }
        nodeA.n = true;
        Modifier.Node node2 = node.k;
        if (node2 != null) {
            node2.j = nodeA;
            nodeA.k = node2;
        }
        node.k = nodeA;
        nodeA.j = node;
        return nodeA;
    }

    public static Modifier.Node c(Modifier.Node node) {
        boolean z = node.r;
        if (z) {
            if (!z) {
                j.m("autoInvalidateRemovedNode called on unattached node");
                return null;
            }
            NodeKindKt.b(node, -1, 2);
            node.L1();
            node.F1();
        }
        Modifier.Node node2 = node.k;
        Modifier.Node node3 = node.j;
        if (node2 != null) {
            node2.j = node3;
            node.k = null;
        }
        if (node3 != null) {
            node3.k = node2;
            node.j = null;
        }
        node3.getClass();
        return node3;
    }

    public static void h(Modifier.Element element, Modifier.Element element2, Modifier.Node node) {
        if ((element instanceof ModifierNodeElement) && (element2 instanceof ModifierNodeElement)) {
            NodeChainKt$SentinelHead$1 nodeChainKt$SentinelHead$1 = NodeChainKt.a;
            node.getClass();
            ((ModifierNodeElement) element2).d(node);
            if (node.r) {
                NodeKindKt.d(node);
                return;
            } else {
                node.o = true;
                return;
            }
        }
        if (!(node instanceof BackwardsCompatNode)) {
            j.m("Unknown Modifier.Node type");
            return;
        }
        BackwardsCompatNode backwardsCompatNode = (BackwardsCompatNode) node;
        if (backwardsCompatNode.r) {
            backwardsCompatNode.O1();
        }
        backwardsCompatNode.s = element2;
        backwardsCompatNode.h = NodeKindKt.e(element2);
        if (backwardsCompatNode.r) {
            backwardsCompatNode.N1(false);
        }
        if (node.r) {
            NodeKindKt.d(node);
        } else {
            node.o = true;
        }
    }

    public final boolean d(int i) {
        return (this.e.i & i) != 0;
    }

    public final void e() {
        for (Modifier.Node node = this.e; node != null; node = node.k) {
            node.K1();
            if (node.n) {
                NodeKindKt.a(node);
            }
            if (node.o) {
                NodeKindKt.d(node);
            }
            node.n = false;
            node.o = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:158:0x0135 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ee A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:36:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fe A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x0111  */
    /* JADX WARN: Code duplicated, block: B:47:0x011b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0133  */
    /* JADX WARN: Code duplicated, block: B:74:0x0183  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:76:0x018b
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void f(int r32, androidx.compose.runtime.collection.MutableVector r33, androidx.compose.runtime.collection.MutableVector r34, androidx.compose.ui.Modifier.Node r35, boolean r36) {
        /*
            Method dump skipped, instruction units count: 835
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.NodeChain.f(int, androidx.compose.runtime.collection.MutableVector, androidx.compose.runtime.collection.MutableVector, androidx.compose.ui.Modifier$Node, boolean):void");
    }

    public final void g() {
        LayoutNode layoutNode;
        LayoutModifierNodeCoordinator layoutModifierNodeCoordinator;
        OwnedLayer ownedLayer;
        Modifier.Node node = this.d.j;
        NodeCoordinator nodeCoordinator = this.b;
        while (true) {
            layoutNode = this.a;
            if (node == null) {
                break;
            }
            LayoutModifierNode layoutModifierNodeC = DelegatableNodeKt.c(node);
            if (layoutModifierNodeC != null) {
                NodeCoordinator nodeCoordinator2 = node.m;
                if (nodeCoordinator2 != null) {
                    layoutModifierNodeCoordinator = (LayoutModifierNodeCoordinator) nodeCoordinator2;
                    LayoutModifierNode layoutModifierNode = layoutModifierNodeCoordinator.N;
                    layoutModifierNodeCoordinator.N = layoutModifierNodeC;
                    if (layoutModifierNode != node && (ownedLayer = layoutModifierNodeCoordinator.F) != null) {
                        ownedLayer.invalidate();
                    }
                } else {
                    layoutModifierNodeCoordinator = new LayoutModifierNodeCoordinator(layoutNode, layoutModifierNodeC);
                    node.M1(layoutModifierNodeCoordinator);
                }
                nodeCoordinator.p = layoutModifierNodeCoordinator;
                layoutModifierNodeCoordinator.o = nodeCoordinator;
                nodeCoordinator = layoutModifierNodeCoordinator;
            } else {
                node.M1(nodeCoordinator);
            }
            node = node.j;
        }
        LayoutNode layoutNodeZ = layoutNode.z();
        nodeCoordinator.p = layoutNodeZ != null ? layoutNodeZ.F.b : null;
        this.c = nodeCoordinator;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Modifier.Node node = this.e;
        TailModifierNode tailModifierNode = this.d;
        if (node == tailModifierNode) {
            sb.append("]");
        } else {
            while (node != null && node != tailModifierNode) {
                sb.append(String.valueOf(node));
                if (node.k == tailModifierNode) {
                    sb.append("]");
                    break;
                }
                sb.append(",");
                node = node.k;
            }
        }
        return sb.toString();
    }
}
