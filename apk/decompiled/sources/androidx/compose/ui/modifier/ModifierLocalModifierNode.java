package androidx.compose.ui.modifier;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0003À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "Landroidx/compose/ui/modifier/ModifierLocalReadScope;", "Landroidx/compose/ui/node/DelegatableNode;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public interface ModifierLocalModifierNode extends ModifierLocalReadScope, DelegatableNode {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // androidx.compose.ui.modifier.ModifierLocalReadScope
    default Object k(ModifierLocal modifierLocal) {
        NodeChain nodeChain;
        if (!getF().r) {
            j.x("ModifierLocal accessed from an unattached node");
            return null;
        }
        if (!getF().r) {
            j.m("visitAncestors called on an unattached node");
            return null;
        }
        Modifier.Node node = getF().j;
        LayoutNode layoutNodeE = DelegatableNodeKt.e(this);
        while (layoutNodeE != null) {
            if ((layoutNodeE.F.e.i & 32) != 0) {
                while (node != null) {
                    if ((node.h & 32) != 0) {
                        ?? B = node;
                        ?? mutableVector = 0;
                        while (B != 0) {
                            if (B instanceof ModifierLocalModifierNode) {
                                ModifierLocalModifierNode modifierLocalModifierNode = (ModifierLocalModifierNode) B;
                                if (modifierLocalModifierNode.x0().a(modifierLocal)) {
                                    return modifierLocalModifierNode.x0().b(modifierLocal);
                                }
                            } else if ((B.h & 32) != 0 && (B instanceof DelegatingNode)) {
                                Modifier.Node node2 = ((DelegatingNode) B).t;
                                int i = 0;
                                B = B;
                                mutableVector = mutableVector;
                                while (node2 != null) {
                                    if ((node2.h & 32) != 0) {
                                        i++;
                                        mutableVector = mutableVector;
                                        if (i == 1) {
                                            B = node2;
                                        } else {
                                            if (mutableVector == 0) {
                                                mutableVector = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (B != 0) {
                                                mutableVector.c(B);
                                                B = 0;
                                            }
                                            mutableVector.c(node2);
                                        }
                                    }
                                    node2 = node2.k;
                                    B = B;
                                    mutableVector = mutableVector;
                                }
                                if (i == 1) {
                                }
                            }
                            B = DelegatableNodeKt.b(mutableVector);
                        }
                    }
                    node = node.j;
                }
            }
            layoutNodeE = layoutNodeE.z();
            node = (layoutNodeE == null || (nodeChain = layoutNodeE.F) == null) ? null : nodeChain.d;
        }
        return modifierLocal.a.invoke();
    }

    default ModifierLocalMap x0() {
        return EmptyMap.a;
    }
}
