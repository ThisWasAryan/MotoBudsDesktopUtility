package androidx.compose.ui.node;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "coordinator", "Landroidx/compose/ui/node/NodeCoordinator;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class NodeCoordinator$Companion$onCommitAffectingLayerParams$1 extends Lambda implements Function1<NodeCoordinator, Unit> {
    public static final NodeCoordinator$Companion$onCommitAffectingLayerParams$1 g = new NodeCoordinator$Companion$onCommitAffectingLayerParams$1(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        NodeCoordinator nodeCoordinator = (NodeCoordinator) obj;
        if (nodeCoordinator.P()) {
            LayerPositionalProperties layerPositionalProperties = nodeCoordinator.B;
            if (layerPositionalProperties == null) {
                nodeCoordinator.K1(true);
            } else {
                LayerPositionalProperties layerPositionalProperties2 = NodeCoordinator.J;
                layerPositionalProperties2.getClass();
                layerPositionalProperties2.a = layerPositionalProperties.a;
                layerPositionalProperties2.b = layerPositionalProperties.b;
                layerPositionalProperties2.c = layerPositionalProperties.c;
                layerPositionalProperties2.d = layerPositionalProperties.d;
                layerPositionalProperties2.e = layerPositionalProperties.e;
                layerPositionalProperties2.f = layerPositionalProperties.f;
                layerPositionalProperties2.g = layerPositionalProperties.g;
                layerPositionalProperties2.h = layerPositionalProperties.h;
                layerPositionalProperties2.i = layerPositionalProperties.i;
                nodeCoordinator.K1(true);
                if (layerPositionalProperties2.a != layerPositionalProperties.a || layerPositionalProperties2.b != layerPositionalProperties.b || layerPositionalProperties2.c != layerPositionalProperties.c || layerPositionalProperties2.d != layerPositionalProperties.d || layerPositionalProperties2.e != layerPositionalProperties.e || layerPositionalProperties2.f != layerPositionalProperties.f || layerPositionalProperties2.g != layerPositionalProperties.g || layerPositionalProperties2.h != layerPositionalProperties.h || layerPositionalProperties2.i != layerPositionalProperties.i) {
                    LayoutNode layoutNode = nodeCoordinator.n;
                    LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.G;
                    if (layoutNodeLayoutDelegate.n > 0) {
                        if (layoutNodeLayoutDelegate.m || layoutNodeLayoutDelegate.l) {
                            layoutNode.Y(false);
                        }
                        layoutNodeLayoutDelegate.o.k0();
                    }
                    Owner owner = layoutNode.p;
                    if (owner != null) {
                        owner.g(layoutNode);
                    }
                }
            }
        }
        return Unit.a;
    }
}
