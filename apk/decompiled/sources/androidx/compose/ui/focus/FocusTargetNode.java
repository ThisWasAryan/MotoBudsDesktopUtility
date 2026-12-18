package androidx.compose.ui.focus;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.modifier.ModifierLocalModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.node.Owner;
import defpackage.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/focus/FocusTargetModifierNode;", "Landroidx/compose/ui/node/ObserverModifierNode;", "Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "FocusTargetElement", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class FocusTargetNode extends Modifier.Node implements CompositionLocalConsumerModifierNode, FocusTargetModifierNode, ObserverModifierNode, ModifierLocalModifierNode {
    public boolean s;
    public boolean t;
    public FocusStateImpl u = FocusStateImpl.h;
    public int v;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/focus/FocusTargetNode$FocusTargetElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/focus/FocusTargetNode;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class FocusTargetElement extends ModifierNodeElement<FocusTargetNode> {
        public static final FocusTargetElement f = new FocusTargetElement();

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public final Modifier.Node a() {
            return new FocusTargetNode();
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public final /* bridge */ /* synthetic */ void d(Modifier.Node node) {
        }

        public final boolean equals(Object obj) {
            return obj == this;
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public final int hashCode() {
            return 1739042953;
        }
    }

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
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void I1() {
        int iOrdinal = O1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                Q1();
                FocusTransactionManager focusTransactionManagerH = DelegatableNodeKt.f(this).getFocusOwner().h();
                try {
                    if (focusTransactionManagerH.c) {
                        FocusTransactionManager.a(focusTransactionManagerH);
                    }
                    focusTransactionManagerH.c = true;
                    R1(FocusStateImpl.h);
                    return;
                } finally {
                    FocusTransactionManager.b(focusTransactionManagerH);
                }
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    return;
                }
                Q1();
                return;
            }
        }
        DelegatableNodeKt.f(this).getFocusOwner().n(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r7v4 */
    public final FocusPropertiesImpl N1() {
        NodeChain nodeChain;
        FocusPropertiesImpl focusPropertiesImpl = new FocusPropertiesImpl();
        focusPropertiesImpl.a = true;
        FocusRequester focusRequester = FocusRequester.b;
        focusPropertiesImpl.b = focusRequester;
        focusPropertiesImpl.c = focusRequester;
        focusPropertiesImpl.d = focusRequester;
        focusPropertiesImpl.e = focusRequester;
        focusPropertiesImpl.f = focusRequester;
        focusPropertiesImpl.g = focusRequester;
        focusPropertiesImpl.h = focusRequester;
        focusPropertiesImpl.i = focusRequester;
        focusPropertiesImpl.j = FocusPropertiesImpl$enter$1.g;
        focusPropertiesImpl.k = FocusPropertiesImpl$exit$1.g;
        Modifier.Node node = this.f;
        if (!node.r) {
            j.m("visitAncestors called on an unattached node");
            return null;
        }
        LayoutNode layoutNodeE = DelegatableNodeKt.e(this);
        Modifier.Node node2 = node;
        loop0: while (layoutNodeE != null) {
            if ((layoutNodeE.F.e.i & 3072) != 0) {
                while (node2 != null) {
                    int i = node2.h;
                    if ((i & 3072) != 0) {
                        if (node2 != node && (i & 1024) != 0) {
                            break loop0;
                        }
                        if ((i & 2048) != 0) {
                            ?? B = node2;
                            ?? mutableVector = 0;
                            while (B != 0) {
                                if (B instanceof FocusPropertiesModifierNode) {
                                    ((FocusPropertiesModifierNode) B).W(focusPropertiesImpl);
                                } else if ((B.h & 2048) != 0 && (B instanceof DelegatingNode)) {
                                    Modifier.Node node3 = ((DelegatingNode) B).t;
                                    int i2 = 0;
                                    B = B;
                                    mutableVector = mutableVector;
                                    while (node3 != null) {
                                        if ((node3.h & 2048) != 0) {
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
        return focusPropertiesImpl;
    }

    public final FocusStateImpl O1() {
        FocusStateImpl focusStateImpl;
        LayoutNode layoutNode;
        Owner owner;
        FocusOwner focusOwner;
        NodeCoordinator nodeCoordinator = this.f.m;
        FocusTransactionManager focusTransactionManagerH = (nodeCoordinator == null || (layoutNode = nodeCoordinator.n) == null || (owner = layoutNode.p) == null || (focusOwner = owner.getFocusOwner()) == null) ? null : focusOwner.h();
        return (focusTransactionManagerH == null || (focusStateImpl = (FocusStateImpl) focusTransactionManagerH.a.get(this)) == null) ? this.u : focusStateImpl;
    }

    public final void P1() {
        int iOrdinal = O1().ordinal();
        if (iOrdinal == 0 || iOrdinal == 2) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ObserverModifierNodeKt.a(this, new Function0<Unit>() { // from class: androidx.compose.ui.focus.FocusTargetNode$invalidateFocus$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    objectRef.f = this.N1();
                    return Unit.a;
                }
            });
            Object obj = objectRef.f;
            if (obj == null) {
                Intrinsics.f("focusProperties");
                throw null;
            }
            if (((FocusProperties) obj).getA()) {
                return;
            }
            DelegatableNodeKt.f(this).getFocusOwner().n(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r7v6 */
    public final void Q1() {
        NodeChain nodeChain;
        ?? B = this.f;
        ?? mutableVector = 0;
        while (true) {
            int i = 0;
            if (B == 0) {
                break;
            }
            if (B instanceof FocusEventModifierNode) {
                FocusEventModifierNode focusEventModifierNode = (FocusEventModifierNode) B;
                DelegatableNodeKt.f(focusEventModifierNode).getFocusOwner().b(focusEventModifierNode);
            } else if ((B.h & 4096) != 0 && (B instanceof DelegatingNode)) {
                Modifier.Node node = ((DelegatingNode) B).t;
                B = B;
                mutableVector = mutableVector;
                while (node != null) {
                    if ((node.h & 4096) != 0) {
                        i++;
                        mutableVector = mutableVector;
                        if (i == 1) {
                            B = node;
                        } else {
                            if (mutableVector == 0) {
                                mutableVector = new MutableVector(new Modifier.Node[16]);
                            }
                            if (B != 0) {
                                mutableVector.c(B);
                                B = 0;
                            }
                            mutableVector.c(node);
                        }
                    }
                    node = node.k;
                    B = B;
                    mutableVector = mutableVector;
                }
                if (i == 1) {
                }
            }
            B = DelegatableNodeKt.b(mutableVector);
        }
        Modifier.Node node2 = this.f;
        if (!node2.r) {
            j.m("visitAncestors called on an unattached node");
            return;
        }
        Modifier.Node node3 = node2.j;
        LayoutNode layoutNodeE = DelegatableNodeKt.e(this);
        while (layoutNodeE != null) {
            if ((layoutNodeE.F.e.i & 5120) != 0) {
                while (node3 != null) {
                    int i2 = node3.h;
                    if ((i2 & 5120) != 0 && (i2 & 1024) == 0 && node3.r) {
                        ?? B2 = node3;
                        ?? mutableVector2 = 0;
                        while (B2 != 0) {
                            if (B2 instanceof FocusEventModifierNode) {
                                FocusEventModifierNode focusEventModifierNode2 = (FocusEventModifierNode) B2;
                                DelegatableNodeKt.f(focusEventModifierNode2).getFocusOwner().b(focusEventModifierNode2);
                            } else if ((B2.h & 4096) != 0 && (B2 instanceof DelegatingNode)) {
                                Modifier.Node node4 = ((DelegatingNode) B2).t;
                                int i3 = 0;
                                B2 = B2;
                                mutableVector2 = mutableVector2;
                                while (node4 != null) {
                                    if ((node4.h & 4096) != 0) {
                                        i3++;
                                        mutableVector2 = mutableVector2;
                                        if (i3 == 1) {
                                            B2 = node4;
                                        } else {
                                            if (mutableVector2 == 0) {
                                                mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (B2 != 0) {
                                                mutableVector2.c(B2);
                                                B2 = 0;
                                            }
                                            mutableVector2.c(node4);
                                        }
                                    }
                                    node4 = node4.k;
                                    B2 = B2;
                                    mutableVector2 = mutableVector2;
                                }
                                if (i3 == 1) {
                                }
                            }
                            B2 = DelegatableNodeKt.b(mutableVector2);
                        }
                    }
                    node3 = node3.j;
                }
            }
            layoutNodeE = layoutNodeE.z();
            node3 = (layoutNodeE == null || (nodeChain = layoutNodeE.F) == null) ? null : nodeChain.d;
        }
    }

    public final void R1(FocusStateImpl focusStateImpl) {
        DelegatableNodeKt.f(this).getFocusOwner().h().a.put(this, focusStateImpl);
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void T0() {
        FocusStateImpl focusStateImplO1 = O1();
        P1();
        if (focusStateImplO1 != O1()) {
            FocusEventModifierNodeKt.b(this);
        }
    }
}
