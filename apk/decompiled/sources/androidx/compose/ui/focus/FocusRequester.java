package androidx.compose.ui.focus;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.ExperimentalComposeUiApi;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Stable
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/focus/FocusRequester;", "", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class FocusRequester {
    public static final FocusRequester b = new FocusRequester();
    public static final FocusRequester c = new FocusRequester();
    public final MutableVector a = new MutableVector(new FocusRequesterModifierNode[16]);

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/focus/FocusRequester$Companion;", "", "FocusRequesterFactory", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @StabilityInferred
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/focus/FocusRequester$Companion$FocusRequesterFactory;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
        @ExperimentalComposeUiApi
        public static final class FocusRequesterFactory {
        }
    }

    public final boolean a() {
        if (this == b) {
            j.m("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
            return false;
        }
        if (this == c) {
            j.m("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
            return false;
        }
        MutableVector mutableVector = this.a;
        if (!mutableVector.n()) {
            j.m("\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
            return false;
        }
        int i = mutableVector.h;
        if (i > 0) {
            Object[] objArr = mutableVector.f;
            int i2 = 0;
            boolean z = false;
            do {
                FocusRequesterModifierNode focusRequesterModifierNode = (FocusRequesterModifierNode) objArr[i2];
                if (focusRequesterModifierNode.getF().r) {
                    MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16]);
                    Modifier.Node node = focusRequesterModifierNode.getF().k;
                    if (node == null) {
                        DelegatableNodeKt.a(mutableVector2, focusRequesterModifierNode.getF());
                    } else {
                        mutableVector2.c(node);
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
                                            FocusTargetNode focusTargetNode = (FocusTargetNode) nodeB;
                                            if (focusTargetNode.N1().a ? FocusTransactionsKt.g(focusTargetNode) : TwoDimensionalFocusSearchKt.e(focusTargetNode, 7, FocusRequester$focus$1$1.g)) {
                                                z = true;
                                                break;
                                            }
                                        } else if (((nodeB.h & 1024) != 0) && (nodeB instanceof DelegatingNode)) {
                                            int i3 = 0;
                                            for (Modifier.Node node2 = ((DelegatingNode) nodeB).t; node2 != null; node2 = node2.k) {
                                                if ((node2.h & 1024) != 0) {
                                                    i3++;
                                                    if (i3 == 1) {
                                                        nodeB = node2;
                                                    } else {
                                                        if (mutableVector3 == null) {
                                                            mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                                        }
                                                        if (nodeB != null) {
                                                            mutableVector3.c(nodeB);
                                                            nodeB = null;
                                                        }
                                                        mutableVector3.c(node2);
                                                    }
                                                }
                                            }
                                            if (i3 == 1) {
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
                    i2++;
                } else {
                    j.m("visitChildren called on an unattached node");
                }
            } while (i2 < i);
            return z;
        }
        return false;
    }
}
