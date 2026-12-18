package androidx.compose.foundation;

import android.graphics.Rect;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.GlobalPositionAwareModifierNode;
import androidx.compose.ui.node.NodeCoordinator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/foundation/RectListNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class RectListNode extends Modifier.Node implements GlobalPositionAwareModifierNode, CompositionLocalConsumerModifierNode {
    public Rect s;

    @Override // androidx.compose.ui.Modifier.Node
    public final void H1() {
        MutableVector mutableVectorN1 = N1();
        Rect rect = this.s;
        if (rect != null) {
            mutableVectorN1.o(rect);
        }
        O1(mutableVectorN1);
        this.s = null;
    }

    public abstract MutableVector N1();

    public abstract void O1(MutableVector mutableVector);

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public final void x(NodeCoordinator nodeCoordinator) {
        androidx.compose.ui.geometry.Rect rectR = LayoutCoordinatesKt.c(nodeCoordinator).r(nodeCoordinator, true);
        Rect rect = new Rect(MathKt.b(rectR.a), MathKt.b(rectR.b), MathKt.b(rectR.c), MathKt.b(rectR.d));
        MutableVector mutableVectorN1 = N1();
        Object obj = this.s;
        if (obj != null) {
            mutableVectorN1.o(obj);
        }
        if (!rect.isEmpty()) {
            mutableVectorN1.c(rect);
        }
        O1(mutableVectorN1);
        this.s = rect;
    }
}
