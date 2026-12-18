package androidx.compose.ui.draganddrop;

import android.view.DragEvent;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.node.TraversableNodeKt;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/draganddrop/DragAndDropNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/TraversableNode;", "Landroidx/compose/ui/draganddrop/DragAndDropModifierNode;", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DragAndDropNode extends Modifier.Node implements TraversableNode, DragAndDropModifierNode {
    public final Function1 s;
    public final Object t = Companion.DragAndDropTraversableKey.a;
    public DragAndDropModifierNode u;
    public DragAndDropTarget v;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/draganddrop/DragAndDropNode$Companion;", "", "DragAndDropTraversableKey", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/draganddrop/DragAndDropNode$Companion$DragAndDropTraversableKey;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
        public static final class DragAndDropTraversableKey {
            public static final DragAndDropTraversableKey a = new DragAndDropTraversableKey();
        }
    }

    public DragAndDropNode(Function1 function1) {
        this.s = function1;
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public final void B(DragAndDropEvent dragAndDropEvent) {
        DragAndDropTarget dragAndDropTarget = this.v;
        if (dragAndDropTarget != null) {
            dragAndDropTarget.B(dragAndDropEvent);
            return;
        }
        DragAndDropModifierNode dragAndDropModifierNode = this.u;
        if (dragAndDropModifierNode != null) {
            dragAndDropModifierNode.B(dragAndDropEvent);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x006f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    /* JADX WARN: Code duplicated, block: B:12:0x0035  */
    /* JADX WARN: Code duplicated, block: B:14:0x0042  */
    /* JADX WARN: Code duplicated, block: B:15:0x0046  */
    /* JADX WARN: Code duplicated, block: B:18:0x004f  */
    /* JADX WARN: Code duplicated, block: B:20:0x005f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:24:0x0067  */
    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0079  */
    /* JADX WARN: Code duplicated, block: B:31:0x007c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0087  */
    /* JADX WARN: Code duplicated, block: B:38:0x008c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    /* JADX WARN: Code duplicated, block: B:85:0x011a  */
    /* JADX WARN: Code duplicated, block: B:88:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00cd A[EDGE_INSN: B:90:0x00cd->B:60:0x00cd BREAK  A[LOOP:0: B:16:0x0049->B:91:0x0049, LOOP_LABEL: LOOP:0: B:16:0x0049->B:91:0x0049], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0049 A[EDGE_INSN: B:92:0x0049->B:91:0x0049 BREAK  A[LOOP:1: B:21:0x0060->B:58:0x00c5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r12v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v7 */
    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public final void C(final DragAndDropEvent dragAndDropEvent) {
        Modifier.Node node;
        boolean z;
        final Ref.ObjectRef objectRef;
        Function1<TraversableNode, TraversableNode.Companion.TraverseDescendantsAction> function1;
        MutableVector mutableVector;
        Modifier.Node node2;
        DragAndDropModifierNode dragAndDropModifierNode;
        Modifier.Node node3;
        Modifier.Node node4;
        ?? B;
        ?? mutableVector2;
        TraversableNode traversableNode;
        TraversableNode.Companion.TraverseDescendantsAction traverseDescendantsAction;
        DragAndDropModifierNode dragAndDropModifierNode2 = this.u;
        if (dragAndDropModifierNode2 != null) {
            DragEvent dragEvent = dragAndDropEvent.a;
            if (DragAndDropNodeKt.c(dragAndDropModifierNode2, OffsetKt.a(dragEvent.getX(), dragEvent.getY()))) {
                dragAndDropModifierNode = dragAndDropModifierNode2;
            } else {
                node = this.f;
                z = node.r;
                if (z) {
                    objectRef = new Ref.ObjectRef();
                    function1 = new Function1<TraversableNode, TraversableNode.Companion.TraverseDescendantsAction>() { // from class: androidx.compose.ui.draganddrop.DragAndDropNode$onMoved$$inlined$firstChildOrNull$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj) {
                            TraversableNode traversableNode2 = (TraversableNode) obj;
                            if (traversableNode2 instanceof DragAndDropModifierNode) {
                                DragAndDropModifierNode dragAndDropModifierNode3 = (DragAndDropModifierNode) traversableNode2;
                                if (DelegatableNodeKt.f(this).getDragAndDropManager().a(dragAndDropModifierNode3)) {
                                    DragEvent dragEvent2 = dragAndDropEvent.a;
                                    if (DragAndDropNodeKt.c(dragAndDropModifierNode3, OffsetKt.a(dragEvent2.getX(), dragEvent2.getY()))) {
                                        objectRef.f = traversableNode2;
                                        return TraversableNode.Companion.TraverseDescendantsAction.h;
                                    }
                                }
                            }
                            return TraversableNode.Companion.TraverseDescendantsAction.f;
                        }
                    };
                    if (z) {
                        j.m("visitSubtreeIf called on an unattached node");
                        return;
                    }
                    mutableVector = new MutableVector(new Modifier.Node[16]);
                    node2 = node.k;
                    if (node2 == null) {
                        DelegatableNodeKt.a(mutableVector, node);
                    } else {
                        mutableVector.c(node2);
                    }
                    loop0: while (mutableVector.n()) {
                        node3 = (Modifier.Node) mutableVector.p(mutableVector.h - 1);
                        if ((node3.i & 262144) != 0) {
                            node4 = node3;
                            while (true) {
                                if (node4 != null) {
                                    if ((node4.h & 262144) != 0) {
                                        B = node4;
                                        mutableVector2 = 0;
                                        while (B != 0) {
                                            if (B instanceof TraversableNode) {
                                                traversableNode = (TraversableNode) B;
                                                if (Companion.DragAndDropTraversableKey.a != traversableNode.E()) {
                                                    traverseDescendantsAction = TraversableNode.Companion.TraverseDescendantsAction.f;
                                                } else {
                                                    traverseDescendantsAction = (TraversableNode.Companion.TraverseDescendantsAction) function1.i(traversableNode);
                                                }
                                                if (traverseDescendantsAction == TraversableNode.Companion.TraverseDescendantsAction.h) {
                                                    if (traverseDescendantsAction == TraversableNode.Companion.TraverseDescendantsAction.g) {
                                                        break;
                                                    }
                                                } else {
                                                    break loop0;
                                                }
                                            } else if ((B.h & 262144) == 0 && (B instanceof DelegatingNode)) {
                                                Modifier.Node node5 = ((DelegatingNode) B).t;
                                                int i = 0;
                                                B = B;
                                                mutableVector2 = mutableVector2;
                                                while (node5 != null) {
                                                    if ((node5.h & 262144) != 0) {
                                                        i++;
                                                        mutableVector2 = mutableVector2;
                                                        if (i == 1) {
                                                            B = node5;
                                                        } else {
                                                            if (mutableVector2 == 0) {
                                                                mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                                            }
                                                            if (B != 0) {
                                                                mutableVector2.c(B);
                                                                B = 0;
                                                            }
                                                            mutableVector2.c(node5);
                                                        }
                                                    }
                                                    node5 = node5.k;
                                                    B = B;
                                                    mutableVector2 = mutableVector2;
                                                }
                                                if (i == 1) {
                                                }
                                            }
                                            B = DelegatableNodeKt.b(mutableVector2);
                                        }
                                    }
                                    node4 = node4.k;
                                }
                            }
                        }
                        DelegatableNodeKt.a(mutableVector, node3);
                    }
                    dragAndDropModifierNode = (DragAndDropModifierNode) objectRef.f;
                } else {
                    dragAndDropModifierNode = null;
                }
            }
        } else {
            node = this.f;
            z = node.r;
            if (z) {
                dragAndDropModifierNode = null;
            } else {
                objectRef = new Ref.ObjectRef();
                function1 = new Function1<TraversableNode, TraversableNode.Companion.TraverseDescendantsAction>() { // from class: androidx.compose.ui.draganddrop.DragAndDropNode$onMoved$$inlined$firstChildOrNull$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        TraversableNode traversableNode2 = (TraversableNode) obj;
                        if (traversableNode2 instanceof DragAndDropModifierNode) {
                            DragAndDropModifierNode dragAndDropModifierNode3 = (DragAndDropModifierNode) traversableNode2;
                            if (DelegatableNodeKt.f(this).getDragAndDropManager().a(dragAndDropModifierNode3)) {
                                DragEvent dragEvent2 = dragAndDropEvent.a;
                                if (DragAndDropNodeKt.c(dragAndDropModifierNode3, OffsetKt.a(dragEvent2.getX(), dragEvent2.getY()))) {
                                    objectRef.f = traversableNode2;
                                    return TraversableNode.Companion.TraverseDescendantsAction.h;
                                }
                            }
                        }
                        return TraversableNode.Companion.TraverseDescendantsAction.f;
                    }
                };
                if (z) {
                    j.m("visitSubtreeIf called on an unattached node");
                    return;
                }
                mutableVector = new MutableVector(new Modifier.Node[16]);
                node2 = node.k;
                if (node2 == null) {
                    DelegatableNodeKt.a(mutableVector, node);
                } else {
                    mutableVector.c(node2);
                }
                loop0: while (mutableVector.n()) {
                    node3 = (Modifier.Node) mutableVector.p(mutableVector.h - 1);
                    if ((node3.i & 262144) != 0) {
                        node4 = node3;
                        while (true) {
                            if (node4 != null) {
                                if ((node4.h & 262144) != 0) {
                                    B = node4;
                                    mutableVector2 = 0;
                                    while (B != 0) {
                                        if (B instanceof TraversableNode) {
                                            traversableNode = (TraversableNode) B;
                                            if (Companion.DragAndDropTraversableKey.a != traversableNode.E()) {
                                                traverseDescendantsAction = TraversableNode.Companion.TraverseDescendantsAction.f;
                                            } else {
                                                traverseDescendantsAction = (TraversableNode.Companion.TraverseDescendantsAction) function1.i(traversableNode);
                                            }
                                            if (traverseDescendantsAction == TraversableNode.Companion.TraverseDescendantsAction.h) {
                                                if (traverseDescendantsAction == TraversableNode.Companion.TraverseDescendantsAction.g) {
                                                    break;
                                                    break;
                                                }
                                            } else {
                                                break loop0;
                                                break loop0;
                                            }
                                        } else if ((B.h & 262144) == 0) {
                                        }
                                        B = DelegatableNodeKt.b(mutableVector2);
                                    }
                                }
                                node4 = node4.k;
                            }
                        }
                    }
                    DelegatableNodeKt.a(mutableVector, node3);
                }
                dragAndDropModifierNode = (DragAndDropModifierNode) objectRef.f;
            }
        }
        if (dragAndDropModifierNode != null && dragAndDropModifierNode2 == null) {
            DragAndDropTarget dragAndDropTarget = this.v;
            if (dragAndDropTarget != null) {
                dragAndDropTarget.h0(dragAndDropEvent);
            }
            dragAndDropModifierNode.Y0(dragAndDropEvent);
            dragAndDropModifierNode.C(dragAndDropEvent);
        } else if (dragAndDropModifierNode == null && dragAndDropModifierNode2 != null) {
            dragAndDropModifierNode2.h0(dragAndDropEvent);
            DragAndDropTarget dragAndDropTarget2 = this.v;
            if (dragAndDropTarget2 != null) {
                dragAndDropTarget2.Y0(dragAndDropEvent);
                dragAndDropTarget2.C(dragAndDropEvent);
            }
        } else if (!Intrinsics.a(dragAndDropModifierNode, dragAndDropModifierNode2)) {
            if (dragAndDropModifierNode2 != null) {
                dragAndDropModifierNode2.h0(dragAndDropEvent);
            }
            if (dragAndDropModifierNode != null) {
                dragAndDropModifierNode.Y0(dragAndDropEvent);
                dragAndDropModifierNode.C(dragAndDropEvent);
            }
        } else if (dragAndDropModifierNode != null) {
            dragAndDropModifierNode.C(dragAndDropEvent);
        } else {
            DragAndDropTarget dragAndDropTarget3 = this.v;
            if (dragAndDropTarget3 != null) {
                dragAndDropTarget3.C(dragAndDropEvent);
            }
        }
        this.u = dragAndDropModifierNode;
    }

    @Override // androidx.compose.ui.node.TraversableNode
    public final Object E() {
        return Companion.DragAndDropTraversableKey.a;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void H1() {
        this.v = null;
        this.u = null;
    }

    public final boolean N1(final DragAndDropEvent dragAndDropEvent) {
        if (this.r) {
            if (this.v != null) {
                j.m("DragAndDropTarget self reference must be null at the start of a drag and drop session");
                return false;
            }
            this.v = (DragAndDropTarget) this.s.i(dragAndDropEvent);
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            TraversableNodeKt.b(this, new Function1<DragAndDropNode, Boolean>() { // from class: androidx.compose.ui.draganddrop.DragAndDropNode$acceptDragAndDropTransfer$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    DragAndDropNode dragAndDropNode = (DragAndDropNode) obj;
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    boolean z = booleanRef2.f;
                    boolean zN1 = dragAndDropNode.N1(dragAndDropEvent);
                    if (zN1) {
                        DelegatableNodeKt.f(this).getDragAndDropManager().b(dragAndDropNode);
                    }
                    booleanRef2.f = z | zN1;
                    return Boolean.TRUE;
                }
            });
            if (booleanRef.f || this.v != null) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public final void Y0(DragAndDropEvent dragAndDropEvent) {
        DragAndDropTarget dragAndDropTarget = this.v;
        if (dragAndDropTarget != null) {
            dragAndDropTarget.Y0(dragAndDropEvent);
            return;
        }
        DragAndDropModifierNode dragAndDropModifierNode = this.u;
        if (dragAndDropModifierNode != null) {
            dragAndDropModifierNode.Y0(dragAndDropEvent);
        }
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public final void h0(DragAndDropEvent dragAndDropEvent) {
        DragAndDropTarget dragAndDropTarget = this.v;
        if (dragAndDropTarget != null) {
            dragAndDropTarget.h0(dragAndDropEvent);
        }
        DragAndDropModifierNode dragAndDropModifierNode = this.u;
        if (dragAndDropModifierNode != null) {
            dragAndDropModifierNode.h0(dragAndDropEvent);
        }
        this.u = null;
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public final boolean z(DragAndDropEvent dragAndDropEvent) {
        DragAndDropModifierNode dragAndDropModifierNode = this.u;
        if (dragAndDropModifierNode != null) {
            return dragAndDropModifierNode.z(dragAndDropEvent);
        }
        DragAndDropTarget dragAndDropTarget = this.v;
        if (dragAndDropTarget != null) {
            return dragAndDropTarget.z(dragAndDropEvent);
        }
        return false;
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public final void z1(final DragAndDropEvent dragAndDropEvent) {
        if (this.f.r) {
            TraversableNodeKt.b(this, new Function1<DragAndDropNode, Boolean>() { // from class: androidx.compose.ui.draganddrop.DragAndDropNode$onEnded$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    ((DragAndDropNode) obj).z1(dragAndDropEvent);
                    return Boolean.TRUE;
                }
            });
            DragAndDropTarget dragAndDropTarget = this.v;
            if (dragAndDropTarget != null) {
                dragAndDropTarget.z1(dragAndDropEvent);
            }
            this.v = null;
            this.u = null;
        }
    }
}
