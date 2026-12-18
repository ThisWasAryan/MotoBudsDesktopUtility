package androidx.compose.ui.focus;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.LayoutNode;
import defpackage.j;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÂ\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/focus/FocusableChildrenComparator;", "Ljava/util/Comparator;", "Landroidx/compose/ui/focus/FocusTargetNode;", "Lkotlin/Comparator;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class FocusableChildrenComparator implements Comparator<FocusTargetNode> {
    public static final FocusableChildrenComparator f = new FocusableChildrenComparator();

    @Override // java.util.Comparator
    public final int compare(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2) {
        FocusTargetNode focusTargetNode3 = focusTargetNode;
        FocusTargetNode focusTargetNode4 = focusTargetNode2;
        if (focusTargetNode3 == null) {
            j.x("compare requires non-null focus targets");
            return 0;
        }
        if (focusTargetNode4 == null) {
            j.x("compare requires non-null focus targets");
            return 0;
        }
        if (FocusTraversalKt.d(focusTargetNode3) && FocusTraversalKt.d(focusTargetNode4)) {
            LayoutNode layoutNodeE = DelegatableNodeKt.e(focusTargetNode3);
            LayoutNode layoutNodeE2 = DelegatableNodeKt.e(focusTargetNode4);
            if (!Intrinsics.a(layoutNodeE, layoutNodeE2)) {
                MutableVector mutableVector = new MutableVector(new LayoutNode[16]);
                while (layoutNodeE != null) {
                    mutableVector.b(0, layoutNodeE);
                    layoutNodeE = layoutNodeE.z();
                }
                MutableVector mutableVector2 = new MutableVector(new LayoutNode[16]);
                while (layoutNodeE2 != null) {
                    mutableVector2.b(0, layoutNodeE2);
                    layoutNodeE2 = layoutNodeE2.z();
                }
                int iMin = Math.min(mutableVector.h - 1, mutableVector2.h - 1);
                if (iMin >= 0) {
                    int i = 0;
                    while (Intrinsics.a(mutableVector.f[i], mutableVector2.f[i])) {
                        if (i != iMin) {
                            i++;
                        }
                    }
                    return Intrinsics.b(((LayoutNode) mutableVector.f[i]).A(), ((LayoutNode) mutableVector2.f[i]).A());
                }
                j.m("Could not find a common ancestor between the two FocusModifiers.");
                return 0;
            }
        } else {
            if (FocusTraversalKt.d(focusTargetNode3)) {
                return -1;
            }
            if (FocusTraversalKt.d(focusTargetNode4)) {
                return 1;
            }
        }
        return 0;
    }
}
