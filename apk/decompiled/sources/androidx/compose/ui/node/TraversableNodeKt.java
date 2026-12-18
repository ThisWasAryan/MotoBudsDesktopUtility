package androidx.compose.ui.node;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draganddrop.DragAndDropNode;
import androidx.compose.ui.input.pointer.PointerHoverIconModifierNode;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TraversableNodeKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static final void a(PointerHoverIconModifierNode pointerHoverIconModifierNode, Function1 function1) {
        NodeChain nodeChain;
        Modifier.Node node = pointerHoverIconModifierNode.f;
        if (!node.r) {
            j.m("visitAncestors called on an unattached node");
            return;
        }
        Modifier.Node node2 = node.j;
        LayoutNode layoutNodeE = DelegatableNodeKt.e(pointerHoverIconModifierNode);
        while (layoutNodeE != null) {
            if ((layoutNodeE.F.e.i & 262144) != 0) {
                while (node2 != null) {
                    if ((node2.h & 262144) != 0) {
                        ?? B = node2;
                        ?? mutableVector = 0;
                        while (B != 0) {
                            boolean zBooleanValue = true;
                            if (B instanceof TraversableNode) {
                                TraversableNode traversableNode = (TraversableNode) B;
                                if ("androidx.compose.ui.input.pointer.PointerHoverIcon".equals(traversableNode.E()) && Actual_jvmKt.a(pointerHoverIconModifierNode, traversableNode)) {
                                    zBooleanValue = ((Boolean) function1.i(traversableNode)).booleanValue();
                                }
                                if (!zBooleanValue) {
                                    return;
                                }
                            } else {
                                if (((B.h & 262144) != 0) && (B instanceof DelegatingNode)) {
                                    Modifier.Node node3 = ((DelegatingNode) B).t;
                                    int i = 0;
                                    B = B;
                                    mutableVector = mutableVector;
                                    while (node3 != null) {
                                        if ((node3.h & 262144) != 0) {
                                            i++;
                                            mutableVector = mutableVector;
                                            if (i == 1) {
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
                                    if (i == 1) {
                                    }
                                }
                            }
                            B = DelegatableNodeKt.b(mutableVector);
                        }
                    }
                    node2 = node2.j;
                }
            }
            layoutNodeE = layoutNodeE.z();
            node2 = (layoutNodeE == null || (nodeChain = layoutNodeE.F) == null) ? null : nodeChain.d;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v6, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v7, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r12v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v8 */
    public static final void b(DragAndDropNode dragAndDropNode, Function1 function1) {
        Modifier.Node node = dragAndDropNode.f;
        if (!node.r) {
            j.m("visitChildren called on an unattached node");
            return;
        }
        MutableVector mutableVector = new MutableVector(new Modifier.Node[16]);
        Modifier.Node node2 = node.k;
        if (node2 == null) {
            DelegatableNodeKt.a(mutableVector, node);
        } else {
            mutableVector.c(node2);
        }
        while (mutableVector.n()) {
            ?? B = (Modifier.Node) mutableVector.p(mutableVector.h - 1);
            if ((B.i & 262144) == 0) {
                DelegatableNodeKt.a(mutableVector, B);
            } else {
                while (B != 0) {
                    if ((B.h & 262144) != 0) {
                        ?? mutableVector2 = 0;
                        while (B != 0) {
                            if (B instanceof TraversableNode) {
                                TraversableNode traversableNode = (TraversableNode) B;
                                if (!((dragAndDropNode.E() == traversableNode.E() && Actual_jvmKt.a(dragAndDropNode, traversableNode)) ? ((Boolean) function1.i(traversableNode)).booleanValue() : true)) {
                                    return;
                                }
                            } else {
                                if (((B.h & 262144) != 0) && (B instanceof DelegatingNode)) {
                                    Modifier.Node node3 = ((DelegatingNode) B).t;
                                    int i = 0;
                                    B = B;
                                    mutableVector2 = mutableVector2;
                                    while (node3 != null) {
                                        if ((node3.h & 262144) != 0) {
                                            i++;
                                            mutableVector2 = mutableVector2;
                                            if (i == 1) {
                                                B = node3;
                                            } else {
                                                if (mutableVector2 == 0) {
                                                    mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (B != 0) {
                                                    mutableVector2.c(B);
                                                    B = 0;
                                                }
                                                mutableVector2.c(node3);
                                            }
                                        }
                                        node3 = node3.k;
                                        B = B;
                                        mutableVector2 = mutableVector2;
                                    }
                                    if (i == 1) {
                                    }
                                }
                            }
                            B = DelegatableNodeKt.b(mutableVector2);
                        }
                        break;
                    }
                    B = B.k;
                }
            }
        }
    }
}
