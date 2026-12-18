package androidx.compose.ui.node;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class NodeCoordinator$hitNear$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ NodeCoordinator g;
    public final /* synthetic */ Modifier.Node h;
    public final /* synthetic */ NodeCoordinator.HitTestSource i;
    public final /* synthetic */ long j;
    public final /* synthetic */ HitTestResult k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ float n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NodeCoordinator$hitNear$1(NodeCoordinator nodeCoordinator, Modifier.Node node, NodeCoordinator.HitTestSource hitTestSource, long j, HitTestResult hitTestResult, boolean z, boolean z2, float f) {
        super(0);
        this.g = nodeCoordinator;
        this.h = node;
        this.i = hitTestSource;
        this.j = j;
        this.k = hitTestResult;
        this.l = z;
        this.m = z2;
        this.n = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Modifier.Node nodeA = NodeCoordinatorKt.a(this.h, this.i.a());
        Function1 function1 = NodeCoordinator.G;
        NodeCoordinator nodeCoordinator = this.g;
        NodeCoordinator.HitTestSource hitTestSource = this.i;
        long j = this.j;
        HitTestResult hitTestResult = this.k;
        boolean z = this.l;
        boolean z2 = this.m;
        if (nodeA == null) {
            nodeCoordinator.m1(hitTestSource, j, hitTestResult, z, z2);
        } else {
            float f = this.n;
            hitTestResult.c(nodeA, f, z2, new NodeCoordinator$hitNear$1(nodeCoordinator, nodeA, hitTestSource, j, hitTestResult, z, z2, f));
        }
        return Unit.a;
    }
}
