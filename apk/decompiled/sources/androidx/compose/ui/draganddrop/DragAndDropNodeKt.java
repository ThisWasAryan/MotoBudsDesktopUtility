package androidx.compose.ui.draganddrop;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.InnerNodeCoordinator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DragAndDropNodeKt {
    public static final DragAndDropNode a() {
        return new DragAndDropNode(DragAndDropNodeKt$DragAndDropModifierNode$1.g);
    }

    public static final DragAndDropNode b() {
        return new DragAndDropNode(new DragAndDropNodeKt$DragAndDropModifierNode$2(1));
    }

    public static final boolean c(DragAndDropModifierNode dragAndDropModifierNode, long j) {
        if (!dragAndDropModifierNode.getF().r) {
            return false;
        }
        InnerNodeCoordinator innerNodeCoordinator = DelegatableNodeKt.e(dragAndDropModifierNode).F.b;
        if (!innerNodeCoordinator.N.r) {
            return false;
        }
        long j2 = innerNodeCoordinator.h;
        long jE = LayoutCoordinatesKt.e(innerNodeCoordinator);
        float fD = Offset.d(jE);
        float fE = Offset.e(jE);
        float f = ((int) (j2 >> 32)) + fD;
        float f2 = ((int) (j2 & 4294967295L)) + fE;
        float fD2 = Offset.d(j);
        if (fD > fD2 || fD2 > f) {
            return false;
        }
        float fE2 = Offset.e(j);
        return fE <= fE2 && fE2 <= f2;
    }
}
