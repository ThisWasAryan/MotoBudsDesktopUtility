package androidx.compose.ui.input.pointer;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.TextPointerIcon_androidKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.PointerInputModifierNode;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.node.TraversableNodeKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import defpackage.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerHoverIconModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/TraversableNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class PointerHoverIconModifierNode extends Modifier.Node implements TraversableNode, PointerInputModifierNode, CompositionLocalConsumerModifierNode {
    public boolean s;

    @Override // androidx.compose.ui.node.TraversableNode
    public final /* bridge */ /* synthetic */ Object E() {
        return "androidx.compose.ui.input.pointer.PointerHoverIcon";
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void H1() {
        this.s = false;
        O1();
    }

    public final void N1() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        TraversableNodeKt.a(this, new PointerHoverIconModifierNode$findOverridingAncestorNode$1(1));
        PointerIconService pointerIconService = (PointerIconService) CompositionLocalConsumerModifierNodeKt.a(this, CompositionLocalsKt.r);
        if (pointerIconService != null) {
            pointerIconService.a(TextPointerIcon_androidKt.a);
        }
    }

    public final void O1() {
        Unit unit;
        PointerIconService pointerIconService;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        TraversableNodeKt.a(this, new Function1<PointerHoverIconModifierNode, Boolean>() { // from class: androidx.compose.ui.input.pointer.PointerHoverIconModifierNode$displayIconFromAncestorNodeWithCursorInBoundsOrDefaultIcon$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                PointerHoverIconModifierNode pointerHoverIconModifierNode = (PointerHoverIconModifierNode) obj;
                Ref.ObjectRef objectRef2 = objectRef;
                Object obj2 = objectRef2.f;
                if (obj2 == null && pointerHoverIconModifierNode.s) {
                    objectRef2.f = pointerHoverIconModifierNode;
                } else if (obj2 != null) {
                    pointerHoverIconModifierNode.getClass();
                }
                return Boolean.TRUE;
            }
        });
        PointerHoverIconModifierNode pointerHoverIconModifierNode = (PointerHoverIconModifierNode) objectRef.f;
        if (pointerHoverIconModifierNode != null) {
            pointerHoverIconModifierNode.N1();
            unit = Unit.a;
        } else {
            unit = null;
        }
        if (unit != null || (pointerIconService = (PointerIconService) CompositionLocalConsumerModifierNodeKt.a(this, CompositionLocalsKt.r)) == null) {
            return;
        }
        pointerIconService.a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.lang.Object] */
    public final void P1() {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.f = true;
        Function1<PointerHoverIconModifierNode, TraversableNode.Companion.TraverseDescendantsAction> function1 = new Function1<PointerHoverIconModifierNode, TraversableNode.Companion.TraverseDescendantsAction>() { // from class: androidx.compose.ui.input.pointer.PointerHoverIconModifierNode$displayIconIfDescendantsDoNotHavePriority$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                if (!((PointerHoverIconModifierNode) obj).s) {
                    return TraversableNode.Companion.TraverseDescendantsAction.f;
                }
                booleanRef.f = false;
                return TraversableNode.Companion.TraverseDescendantsAction.h;
            }
        };
        Modifier.Node node = this.f;
        if (node.r) {
            MutableVector mutableVector = new MutableVector(new Modifier.Node[16]);
            Modifier.Node node2 = node.k;
            if (node2 == null) {
                DelegatableNodeKt.a(mutableVector, node);
            } else {
                mutableVector.c(node2);
            }
            loop0: while (mutableVector.n()) {
                Modifier.Node node3 = (Modifier.Node) mutableVector.p(mutableVector.h - 1);
                if ((node3.i & 262144) != 0) {
                    Modifier.Node node4 = node3;
                    while (true) {
                        if (node4 != null) {
                            if ((node4.h & 262144) != 0) {
                                ?? B = node4;
                                ?? mutableVector2 = 0;
                                while (B != 0) {
                                    if (B instanceof TraversableNode) {
                                        TraversableNode traversableNode = (TraversableNode) B;
                                        TraversableNode.Companion.TraverseDescendantsAction traverseDescendantsAction = ("androidx.compose.ui.input.pointer.PointerHoverIcon".equals(traversableNode.E()) && Actual_jvmKt.a(this, traversableNode)) ? (TraversableNode.Companion.TraverseDescendantsAction) function1.i(traversableNode) : TraversableNode.Companion.TraverseDescendantsAction.f;
                                        if (traverseDescendantsAction != TraversableNode.Companion.TraverseDescendantsAction.h) {
                                            if (traverseDescendantsAction == TraversableNode.Companion.TraverseDescendantsAction.g) {
                                                break;
                                            }
                                        } else {
                                            break loop0;
                                        }
                                    } else if ((B.h & 262144) != 0 && (B instanceof DelegatingNode)) {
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
        } else {
            j.m("visitSubtreeIf called on an unattached node");
        }
        if (booleanRef.f) {
            N1();
        }
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void k0(PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j) {
        if (pointerEventPass == PointerEventPass.g) {
            int i = pointerEvent.d;
            if (i == 4) {
                this.s = true;
                P1();
            } else if (i == 5) {
                this.s = false;
                O1();
            }
        }
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void n0() {
    }
}
