package androidx.compose.ui.focus;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import defpackage.j;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/focus/FocusInvalidationManager;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class FocusInvalidationManager {
    public final Function1 a;
    public final LinkedHashSet b = new LinkedHashSet();
    public final LinkedHashSet c = new LinkedHashSet();
    public final LinkedHashSet d = new LinkedHashSet();
    public final Function0 e = new Function0<Unit>() { // from class: androidx.compose.ui.focus.FocusInvalidationManager$invalidateNodes$1
        {
            super(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r14v0 */
        /* JADX WARN: Type inference failed for: r14v1 */
        /* JADX WARN: Type inference failed for: r14v14, types: [androidx.compose.runtime.collection.MutableVector] */
        /* JADX WARN: Type inference failed for: r14v15 */
        /* JADX WARN: Type inference failed for: r14v16 */
        /* JADX WARN: Type inference failed for: r14v17 */
        /* JADX WARN: Type inference failed for: r14v18, types: [androidx.compose.runtime.collection.MutableVector] */
        /* JADX WARN: Type inference failed for: r14v25 */
        /* JADX WARN: Type inference failed for: r14v26 */
        /* JADX WARN: Type inference failed for: r14v27 */
        /* JADX WARN: Type inference failed for: r14v28 */
        /* JADX WARN: Type inference failed for: r8v11 */
        /* JADX WARN: Type inference failed for: r8v12, types: [androidx.compose.runtime.collection.MutableVector] */
        /* JADX WARN: Type inference failed for: r8v17 */
        /* JADX WARN: Type inference failed for: r8v18 */
        /* JADX WARN: Type inference failed for: r8v19 */
        /* JADX WARN: Type inference failed for: r8v20 */
        /* JADX WARN: Type inference failed for: r8v21 */
        /* JADX WARN: Type inference failed for: r8v22 */
        /* JADX WARN: Type inference failed for: r8v23 */
        /* JADX WARN: Type inference failed for: r8v5 */
        /* JADX WARN: Type inference failed for: r8v6 */
        /* JADX WARN: Type inference failed for: r8v7 */
        /* JADX WARN: Type inference failed for: r8v8 */
        /* JADX WARN: Type inference failed for: r8v9, types: [androidx.compose.runtime.collection.MutableVector] */
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            FocusTargetNode focusTargetNode;
            LinkedHashSet linkedHashSet;
            int i;
            char c;
            FocusStateImpl focusStateImplA;
            ?? mutableVector;
            FocusInvalidationManager focusInvalidationManager = this.g;
            LinkedHashSet linkedHashSet2 = focusInvalidationManager.d;
            LinkedHashSet<FocusEventModifierNode> linkedHashSet3 = focusInvalidationManager.c;
            LinkedHashSet linkedHashSet4 = focusInvalidationManager.b;
            Iterator it = linkedHashSet2.iterator();
            while (true) {
                char c2 = 16;
                FocusTargetNode focusTargetNode2 = null;
                int i2 = 1;
                if (!it.hasNext()) {
                    linkedHashSet2.clear();
                    LinkedHashSet linkedHashSet5 = new LinkedHashSet();
                    for (FocusEventModifierNode focusEventModifierNode : linkedHashSet3) {
                        boolean z = focusEventModifierNode.getF().r;
                        FocusStateImpl focusStateImplO1 = FocusStateImpl.h;
                        if (z) {
                            Modifier.Node f = focusEventModifierNode.getF();
                            FocusTargetNode focusTargetNode3 = focusTargetNode2;
                            ?? mutableVector2 = focusTargetNode3;
                            int i3 = i2;
                            int i4 = 0;
                            while (f != null) {
                                focusTargetNode2 = focusTargetNode2;
                                if (f instanceof FocusTargetNode) {
                                    FocusTargetNode focusTargetNode4 = (FocusTargetNode) f;
                                    if (focusTargetNode3 != null) {
                                        i4 = i2;
                                    }
                                    if (linkedHashSet4.contains(focusTargetNode4)) {
                                        linkedHashSet5.add(focusTargetNode4);
                                        i3 = 0;
                                    }
                                    focusTargetNode3 = focusTargetNode4;
                                } else if ((f.h & 1024) != 0 && (f instanceof DelegatingNode)) {
                                    Modifier.Node node = ((DelegatingNode) f).t;
                                    int i5 = 0;
                                    mutableVector2 = mutableVector2;
                                    while (node != null) {
                                        if ((node.h & 1024) != 0) {
                                            i5++;
                                            mutableVector2 = mutableVector2;
                                            if (i5 == i2) {
                                                f = node;
                                            } else {
                                                if (mutableVector2 == 0) {
                                                    mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (f != null) {
                                                    mutableVector2.c(f);
                                                    f = focusTargetNode2;
                                                }
                                                mutableVector2.c(node);
                                            }
                                        }
                                        node = node.k;
                                        i2 = 1;
                                        mutableVector2 = mutableVector2;
                                    }
                                    int i6 = i2;
                                    if (i5 == i6) {
                                        i2 = i6;
                                    }
                                }
                                f = DelegatableNodeKt.b(mutableVector2);
                                i2 = 1;
                            }
                            focusTargetNode = focusTargetNode2;
                            if (!focusEventModifierNode.getF().r) {
                                j.m("visitChildren called on an unattached node");
                                return focusTargetNode;
                            }
                            MutableVector mutableVector3 = new MutableVector(new Modifier.Node[16]);
                            Modifier.Node node2 = focusEventModifierNode.getF().k;
                            if (node2 == null) {
                                DelegatableNodeKt.a(mutableVector3, focusEventModifierNode.getF());
                            } else {
                                mutableVector3.c(node2);
                            }
                            while (mutableVector3.n()) {
                                Modifier.Node nodeB = (Modifier.Node) mutableVector3.p(mutableVector3.h - 1);
                                if ((nodeB.i & 1024) == 0) {
                                    DelegatableNodeKt.a(mutableVector3, nodeB);
                                } else {
                                    while (true) {
                                        if (nodeB != null) {
                                            if ((nodeB.h & 1024) != 0) {
                                                ?? r8 = focusTargetNode;
                                                while (nodeB != null) {
                                                    if (nodeB instanceof FocusTargetNode) {
                                                        FocusTargetNode focusTargetNode5 = (FocusTargetNode) nodeB;
                                                        if (focusTargetNode3 != null) {
                                                            i4 = 1;
                                                        }
                                                        if (linkedHashSet4.contains(focusTargetNode5)) {
                                                            linkedHashSet5.add(focusTargetNode5);
                                                            i3 = 0;
                                                        }
                                                        focusTargetNode3 = focusTargetNode5;
                                                    } else {
                                                        if ((nodeB.h & 1024) != 0 && (nodeB instanceof DelegatingNode)) {
                                                            Modifier.Node node3 = ((DelegatingNode) nodeB).t;
                                                            int i7 = 0;
                                                            mutableVector = r8;
                                                            while (node3 != null) {
                                                                if ((node3.h & 1024) != 0) {
                                                                    i7++;
                                                                    if (i7 == 1) {
                                                                        nodeB = node3;
                                                                    } else {
                                                                        mutableVector = mutableVector == 0 ? new MutableVector(new Modifier.Node[16]) : mutableVector;
                                                                        if (nodeB != null) {
                                                                            mutableVector.c(nodeB);
                                                                            nodeB = focusTargetNode;
                                                                        }
                                                                        mutableVector.c(node3);
                                                                    }
                                                                    node3 = node3.k;
                                                                    linkedHashSet4 = linkedHashSet4;
                                                                    mutableVector = mutableVector;
                                                                }
                                                                node3 = node3.k;
                                                                linkedHashSet4 = linkedHashSet4;
                                                                mutableVector = mutableVector;
                                                            }
                                                            linkedHashSet4 = linkedHashSet4;
                                                            mutableVector = mutableVector;
                                                            if (i7 != 1) {
                                                                nodeB = DelegatableNodeKt.b(mutableVector);
                                                            }
                                                        }
                                                        linkedHashSet4 = linkedHashSet4;
                                                        r8 = mutableVector;
                                                    }
                                                    mutableVector = r8;
                                                    nodeB = DelegatableNodeKt.b(mutableVector);
                                                    linkedHashSet4 = linkedHashSet4;
                                                    r8 = mutableVector;
                                                }
                                            } else {
                                                nodeB = nodeB.k;
                                                linkedHashSet4 = linkedHashSet4;
                                            }
                                        }
                                    }
                                }
                                linkedHashSet4 = linkedHashSet4;
                            }
                            linkedHashSet = linkedHashSet4;
                            i = 1;
                            c = 16;
                            if (i3 != 0) {
                                if (i4 != 0) {
                                    focusStateImplA = FocusEventModifierNodeKt.a(focusEventModifierNode);
                                } else {
                                    if (focusTargetNode3 != null) {
                                        focusStateImplO1 = focusTargetNode3.O1();
                                    }
                                    focusStateImplA = focusStateImplO1;
                                }
                                focusEventModifierNode.s(focusStateImplA);
                            }
                        } else {
                            focusEventModifierNode.s(focusStateImplO1);
                            linkedHashSet = linkedHashSet4;
                            c = c2;
                            focusTargetNode = focusTargetNode2;
                            i = i2;
                        }
                        focusTargetNode2 = focusTargetNode;
                        i2 = i;
                        c2 = c;
                        linkedHashSet4 = linkedHashSet;
                    }
                    LinkedHashSet<FocusTargetNode> linkedHashSet6 = linkedHashSet4;
                    FocusTargetNode focusTargetNode6 = focusTargetNode2;
                    linkedHashSet3.clear();
                    for (FocusTargetNode focusTargetNode7 : linkedHashSet6) {
                        if (focusTargetNode7.r) {
                            FocusStateImpl focusStateImplO2 = focusTargetNode7.O1();
                            focusTargetNode7.P1();
                            if (focusStateImplO2 != focusTargetNode7.O1() || linkedHashSet5.contains(focusTargetNode7)) {
                                FocusEventModifierNodeKt.b(focusTargetNode7);
                            }
                        }
                    }
                    linkedHashSet6.clear();
                    linkedHashSet5.clear();
                    if (!linkedHashSet2.isEmpty()) {
                        j.m("Unprocessed FocusProperties nodes");
                        return focusTargetNode6;
                    }
                    if (!linkedHashSet3.isEmpty()) {
                        j.m("Unprocessed FocusEvent nodes");
                        return focusTargetNode6;
                    }
                    if (linkedHashSet6.isEmpty()) {
                        return Unit.a;
                    }
                    j.m("Unprocessed FocusTarget nodes");
                    return focusTargetNode6;
                }
                FocusPropertiesModifierNode focusPropertiesModifierNode = (FocusPropertiesModifierNode) it.next();
                if (focusPropertiesModifierNode.getF().r) {
                    Modifier.Node f2 = focusPropertiesModifierNode.getF();
                    MutableVector mutableVector4 = null;
                    while (f2 != null) {
                        if (f2 instanceof FocusTargetNode) {
                            linkedHashSet4.add((FocusTargetNode) f2);
                        } else if ((f2.h & 1024) != 0 && (f2 instanceof DelegatingNode)) {
                            int i8 = 0;
                            for (Modifier.Node node4 = ((DelegatingNode) f2).t; node4 != null; node4 = node4.k) {
                                if ((node4.h & 1024) != 0) {
                                    i8++;
                                    if (i8 == 1) {
                                        f2 = node4;
                                    } else {
                                        if (mutableVector4 == null) {
                                            mutableVector4 = new MutableVector(new Modifier.Node[16]);
                                        }
                                        if (f2 != null) {
                                            mutableVector4.c(f2);
                                            f2 = null;
                                        }
                                        mutableVector4.c(node4);
                                    }
                                }
                            }
                            if (i8 == 1) {
                            }
                        }
                        f2 = DelegatableNodeKt.b(mutableVector4);
                    }
                    if (!focusPropertiesModifierNode.getF().r) {
                        j.m("visitChildren called on an unattached node");
                        return null;
                    }
                    MutableVector mutableVector5 = new MutableVector(new Modifier.Node[16]);
                    Modifier.Node node5 = focusPropertiesModifierNode.getF().k;
                    if (node5 == null) {
                        DelegatableNodeKt.a(mutableVector5, focusPropertiesModifierNode.getF());
                    } else {
                        mutableVector5.c(node5);
                    }
                    while (mutableVector5.n()) {
                        Modifier.Node nodeB2 = (Modifier.Node) mutableVector5.p(mutableVector5.h - 1);
                        if ((nodeB2.i & 1024) == 0) {
                            DelegatableNodeKt.a(mutableVector5, nodeB2);
                        } else {
                            while (nodeB2 != null) {
                                if ((nodeB2.h & 1024) != 0) {
                                    MutableVector mutableVector6 = null;
                                    while (nodeB2 != null) {
                                        if (nodeB2 instanceof FocusTargetNode) {
                                            linkedHashSet4.add((FocusTargetNode) nodeB2);
                                        } else if ((nodeB2.h & 1024) != 0 && (nodeB2 instanceof DelegatingNode)) {
                                            int i9 = 0;
                                            for (Modifier.Node node6 = ((DelegatingNode) nodeB2).t; node6 != null; node6 = node6.k) {
                                                if ((node6.h & 1024) != 0) {
                                                    i9++;
                                                    if (i9 == 1) {
                                                        nodeB2 = node6;
                                                    } else {
                                                        if (mutableVector6 == null) {
                                                            mutableVector6 = new MutableVector(new Modifier.Node[16]);
                                                        }
                                                        if (nodeB2 != null) {
                                                            mutableVector6.c(nodeB2);
                                                            nodeB2 = null;
                                                        }
                                                        mutableVector6.c(node6);
                                                    }
                                                }
                                            }
                                            if (i9 == 1) {
                                            }
                                        }
                                        nodeB2 = DelegatableNodeKt.b(mutableVector6);
                                    }
                                    break;
                                }
                                nodeB2 = nodeB2.k;
                            }
                        }
                    }
                }
            }
        }
    };

    public FocusInvalidationManager(Function1 function1) {
        this.a = function1;
    }

    public final void a(LinkedHashSet linkedHashSet, DelegatableNode delegatableNode) {
        if (linkedHashSet.add(delegatableNode)) {
            if (this.d.size() + this.c.size() + this.b.size() == 1) {
                this.a.i(this.e);
            }
        }
    }
}
