package androidx.compose.ui.node;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifier;
import androidx.compose.ui.focus.FocusEventModifier;
import androidx.compose.ui.focus.FocusEventModifierNode;
import androidx.compose.ui.focus.FocusOrderModifier;
import androidx.compose.ui.focus.FocusPropertiesModifierNode;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.input.key.KeyInputModifierNode;
import androidx.compose.ui.input.key.SoftKeyboardInterceptionModifierNode;
import androidx.compose.ui.input.pointer.PointerInputModifier;
import androidx.compose.ui.input.rotary.RotaryInputModifierNode;
import androidx.compose.ui.layout.IntermediateLayoutModifierNode;
import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.OnGloballyPositionedModifier;
import androidx.compose.ui.layout.OnPlacedModifier;
import androidx.compose.ui.layout.OnRemeasuredModifier;
import androidx.compose.ui.layout.ParentDataModifier;
import androidx.compose.ui.modifier.ModifierLocalConsumer;
import androidx.compose.ui.modifier.ModifierLocalModifierNode;
import androidx.compose.ui.modifier.ModifierLocalProvider;
import androidx.compose.ui.semantics.SemanticsModifier;
import com.lenovo.quantum.core.apibridge.dataV1.LargeParcelableBase;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class NodeKindKt {
    public static final void a(Modifier.Node node) {
        if (node.r) {
            b(node, -1, 1);
        } else {
            j.m("autoInvalidateInsertedNode called on unattached node");
        }
    }

    public static final void b(Modifier.Node node, int i, int i2) {
        if (!(node instanceof DelegatingNode)) {
            c(node, i & node.h, i2);
            return;
        }
        DelegatingNode delegatingNode = (DelegatingNode) node;
        int i3 = delegatingNode.s;
        c(node, i3 & i, i2);
        int i4 = (~i3) & i;
        for (Modifier.Node node2 = delegatingNode.t; node2 != null; node2 = node2.k) {
            b(node2, i4, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(Modifier.Node node, int i, int i2) {
        if (i2 != 0 || node.D1()) {
            if ((i & 2) != 0 && (node instanceof LayoutModifierNode)) {
                DelegatableNodeKt.e((LayoutModifierNode) node).H();
                if (i2 == 2) {
                    NodeCoordinator nodeCoordinatorD = DelegatableNodeKt.d(node, 2);
                    nodeCoordinatorD.q = true;
                    ((NodeCoordinator$invalidateParentLayer$1) nodeCoordinatorD.D).invoke();
                    if (nodeCoordinatorD.F != null) {
                        nodeCoordinatorD.J1(null, false);
                    }
                }
            }
            if ((i & 256) != 0 && (node instanceof GlobalPositionAwareModifierNode)) {
                DelegatableNodeKt.e(node).H();
            }
            if ((i & 4) != 0 && (node instanceof DrawModifierNode)) {
                DrawModifierNodeKt.a((DrawModifierNode) node);
            }
            if ((i & 8) != 0 && (node instanceof SemanticsModifierNode)) {
                DelegatableNodeKt.e((SemanticsModifierNode) node).I();
            }
            if ((i & 64) != 0 && (node instanceof ParentDataModifierNode)) {
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = DelegatableNodeKt.e((ParentDataModifierNode) node).G;
                layoutNodeLayoutDelegate.o.u = true;
                LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate.p;
                if (lookaheadPassDelegate != null) {
                    lookaheadPassDelegate.z = true;
                }
            }
            if ((i & 1024) != 0 && (node instanceof FocusTargetNode)) {
                if (i2 == 2) {
                    node.I1();
                } else {
                    DelegatableNodeKt.f(node).getFocusOwner().c((FocusTargetNode) node);
                }
            }
            if ((i & 2048) != 0 && (node instanceof FocusPropertiesModifierNode)) {
                FocusPropertiesModifierNode focusPropertiesModifierNode = (FocusPropertiesModifierNode) node;
                CanFocusChecker.b = null;
                focusPropertiesModifierNode.W(CanFocusChecker.a);
                if (CanFocusChecker.b != null) {
                    if (i2 != 2) {
                        DelegatableNodeKt.f(focusPropertiesModifierNode).getFocusOwner().i(focusPropertiesModifierNode);
                    } else {
                        if (!focusPropertiesModifierNode.getF().r) {
                            j.m("visitChildren called on an unattached node");
                            return;
                        }
                        MutableVector mutableVector = new MutableVector(new Modifier.Node[16]);
                        Modifier.Node node2 = focusPropertiesModifierNode.getF().k;
                        if (node2 == null) {
                            DelegatableNodeKt.a(mutableVector, focusPropertiesModifierNode.getF());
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
                                                FocusTargetNode focusTargetNode = (FocusTargetNode) nodeB;
                                                DelegatableNodeKt.f(focusTargetNode).getFocusOwner().c(focusTargetNode);
                                            } else if ((nodeB.h & 1024) != 0 && (nodeB instanceof DelegatingNode)) {
                                                int i3 = 0;
                                                for (Modifier.Node node3 = ((DelegatingNode) nodeB).t; node3 != null; node3 = node3.k) {
                                                    if ((node3.h & 1024) != 0) {
                                                        i3++;
                                                        if (i3 == 1) {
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
                                                if (i3 == 1) {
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
                }
            }
            if ((i & 4096) == 0 || !(node instanceof FocusEventModifierNode)) {
                return;
            }
            FocusEventModifierNode focusEventModifierNode = (FocusEventModifierNode) node;
            DelegatableNodeKt.f(focusEventModifierNode).getFocusOwner().b(focusEventModifierNode);
        }
    }

    public static final void d(Modifier.Node node) {
        if (node.r) {
            b(node, -1, 0);
        } else {
            j.m("autoInvalidateUpdatedNode called on unattached node");
        }
    }

    public static final int e(Modifier.Element element) {
        int i = element instanceof LayoutModifier ? 3 : 1;
        if (element instanceof DrawModifier) {
            i |= 4;
        }
        if (element instanceof SemanticsModifier) {
            i |= 8;
        }
        if (element instanceof PointerInputModifier) {
            i |= 16;
        }
        if ((element instanceof ModifierLocalConsumer) || (element instanceof ModifierLocalProvider)) {
            i |= 32;
        }
        if (element instanceof FocusEventModifier) {
            i |= 4096;
        }
        if (element instanceof FocusOrderModifier) {
            i |= 2048;
        }
        if (element instanceof OnGloballyPositionedModifier) {
            i |= 256;
        }
        if (element instanceof ParentDataModifier) {
            i |= 64;
        }
        return ((element instanceof OnPlacedModifier) || (element instanceof OnRemeasuredModifier)) ? i | 128 : i;
    }

    public static final int f(Modifier.Node node) {
        int i = node.h;
        if (i != 0) {
            return i;
        }
        int i2 = node instanceof LayoutModifierNode ? 3 : 1;
        if (node instanceof DrawModifierNode) {
            i2 |= 4;
        }
        if (node instanceof SemanticsModifierNode) {
            i2 |= 8;
        }
        if (node instanceof PointerInputModifierNode) {
            i2 |= 16;
        }
        if (node instanceof ModifierLocalModifierNode) {
            i2 |= 32;
        }
        if (node instanceof ParentDataModifierNode) {
            i2 |= 64;
        }
        if (node instanceof LayoutAwareModifierNode) {
            i2 |= 128;
        }
        if (node instanceof GlobalPositionAwareModifierNode) {
            i2 |= 256;
        }
        if (node instanceof IntermediateLayoutModifierNode) {
            i2 |= 512;
        }
        if (node instanceof FocusTargetNode) {
            i2 |= 1024;
        }
        if (node instanceof FocusPropertiesModifierNode) {
            i2 |= 2048;
        }
        if (node instanceof FocusEventModifierNode) {
            i2 |= 4096;
        }
        if (node instanceof KeyInputModifierNode) {
            i2 |= 8192;
        }
        if (node instanceof RotaryInputModifierNode) {
            i2 |= 16384;
        }
        if (node instanceof CompositionLocalConsumerModifierNode) {
            i2 |= LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
        }
        if (node instanceof SoftKeyboardInterceptionModifierNode) {
            i2 |= 131072;
        }
        return node instanceof TraversableNode ? 262144 | i2 : i2;
    }

    public static final int g(Modifier.Node node) {
        if (!(node instanceof DelegatingNode)) {
            return f(node);
        }
        DelegatingNode delegatingNode = (DelegatingNode) node;
        int iG = delegatingNode.s;
        for (Modifier.Node node2 = delegatingNode.t; node2 != null; node2 = node2.k) {
            iG |= g(node2);
        }
        return iG;
    }

    public static final boolean h(int i) {
        return (i & 128) != 0;
    }
}
