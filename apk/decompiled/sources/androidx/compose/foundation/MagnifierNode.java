package androidx.compose.foundation;

import android.view.View;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.GlobalPositionAwareModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/MagnifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "Landroidx/compose/ui/node/ObserverModifierNode;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MagnifierNode extends Modifier.Node implements CompositionLocalConsumerModifierNode, GlobalPositionAwareModifierNode, DrawModifierNode, SemanticsModifierNode, ObserverModifierNode {
    public PlatformMagnifierFactory A;
    public View B;
    public Density C;
    public PlatformMagnifier D;
    public final ParcelableSnapshotMutableState E;
    public long F;
    public IntSize G;
    public Function1 s;
    public Function1 t;
    public long w;
    public float u = Float.NaN;
    public boolean v = true;
    public float x = Float.NaN;
    public float y = Float.NaN;
    public boolean z = true;

    public MagnifierNode(Function1 function1, Function1 function2, long j, PlatformMagnifierFactory platformMagnifierFactory) {
        this.s = function1;
        this.t = function2;
        this.w = j;
        this.A = platformMagnifierFactory;
        long j2 = Offset.d;
        this.E = SnapshotStateKt.e(new Offset(j2), StructuralEqualityPolicy.a);
        this.F = j2;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void G1() {
        T0();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void H1() {
        PlatformMagnifier platformMagnifier = this.D;
        if (platformMagnifier != null) {
            platformMagnifier.dismiss();
        }
        this.D = null;
    }

    public final void N1() {
        Density density;
        PlatformMagnifier platformMagnifier = this.D;
        if (platformMagnifier != null) {
            platformMagnifier.dismiss();
        }
        View view = this.B;
        if (view == null || (density = this.C) == null) {
            return;
        }
        this.D = this.A.a(view, this.v, this.w, this.x, this.y, this.z, density, this.u);
        P1();
    }

    public final void O1() {
        Density density;
        PlatformMagnifier platformMagnifier = this.D;
        if (platformMagnifier == null || (density = this.C) == null) {
            return;
        }
        long j = ((Offset) this.s.i(density)).a;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.E;
        long jG = (OffsetKt.c(((Offset) parcelableSnapshotMutableState.getF()).a) && OffsetKt.c(j)) ? Offset.g(((Offset) parcelableSnapshotMutableState.getF()).a, j) : Offset.d;
        this.F = jG;
        if (!OffsetKt.c(jG)) {
            platformMagnifier.dismiss();
        } else {
            platformMagnifier.b(this.F, Offset.d, this.u);
            P1();
        }
    }

    public final void P1() {
        Density density;
        PlatformMagnifier platformMagnifier = this.D;
        if (platformMagnifier == null || (density = this.C) == null) {
            return;
        }
        long jA = platformMagnifier.a();
        IntSize intSize = this.G;
        if (intSize != null && jA == intSize.a) {
            return;
        }
        Function1 function1 = this.t;
        if (function1 != null) {
            function1.i(new DpSize(density.f(IntSizeKt.c(platformMagnifier.a()))));
        }
        this.G = new IntSize(platformMagnifier.a());
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void T0() {
        ObserverModifierNodeKt.a(this, new Function0<Unit>() { // from class: androidx.compose.foundation.MagnifierNode$onObservedReadsChanged$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                MagnifierNode magnifierNode = this.g;
                View view = magnifierNode.B;
                View view2 = (View) CompositionLocalConsumerModifierNodeKt.a(magnifierNode, AndroidCompositionLocals_androidKt.f);
                magnifierNode.B = view2;
                Density density = magnifierNode.C;
                Density density2 = (Density) CompositionLocalConsumerModifierNodeKt.a(magnifierNode, CompositionLocalsKt.e);
                magnifierNode.C = density2;
                if (magnifierNode.D == null || !Intrinsics.a(view2, view) || !Intrinsics.a(density2, density)) {
                    magnifierNode.N1();
                }
                magnifierNode.O1();
                return Unit.a;
            }
        });
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void m1(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        semanticsPropertyReceiver.b(Magnifier_androidKt.a, new Function0<Offset>() { // from class: androidx.compose.foundation.MagnifierNode$applySemantics$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return new Offset(this.g.F);
            }
        });
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void r(LayoutNodeDrawScope layoutNodeDrawScope) {
        layoutNodeDrawScope.v1();
        BuildersKt.c(B1(), null, null, new MagnifierNode$draw$1(this, null), 3);
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public final void x(NodeCoordinator nodeCoordinator) {
        this.E.setValue(new Offset(LayoutCoordinatesKt.e(nodeCoordinator)));
    }
}
