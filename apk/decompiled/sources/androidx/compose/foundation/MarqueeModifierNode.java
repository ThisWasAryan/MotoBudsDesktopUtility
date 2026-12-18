package androidx.compose.foundation;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusEventModifierNode;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.LookaheadCapablePlaceable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/MarqueeModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class MarqueeModifierNode extends Modifier.Node implements LayoutModifierNode, DrawModifierNode, FocusEventModifierNode {
    public Job v;
    public final ParcelableSnapshotMutableIntState s = SnapshotIntStateKt.a(0);
    public final ParcelableSnapshotMutableIntState t = SnapshotIntStateKt.a(0);
    public final ParcelableSnapshotMutableState u = SnapshotStateKt.e(Boolean.FALSE, StructuralEqualityPolicy.a);
    public final ParcelableSnapshotMutableState w = SnapshotStateKt.e(null, StructuralEqualityPolicy.a);
    public final ParcelableSnapshotMutableState x = SnapshotStateKt.e(new MarqueeAnimationMode(), StructuralEqualityPolicy.a);
    public final Animatable y = AnimatableKt.a(0.0f);
    public final State z = SnapshotStateKt.d(new Function0<Integer>() { // from class: androidx.compose.foundation.MarqueeModifierNode$spacingPx$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            MarqueeModifierNode marqueeModifierNode = this.g;
            Density density = DelegatableNodeKt.e(marqueeModifierNode).y;
            marqueeModifierNode.s.f();
            marqueeModifierNode.t.f();
            throw null;
        }
    });

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[LayoutDirection.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void G1() {
        P1();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void H1() {
        Job job = this.v;
        if (job != null) {
            ((JobSupport) job).i(null);
        }
        this.v = null;
    }

    public final float N1() {
        float fSignum = Math.signum(0.0f);
        int iOrdinal = DelegatableNodeKt.e(this).z.ordinal();
        int i = 1;
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                y5.d();
                return 0.0f;
            }
            i = -1;
        }
        return fSignum * i;
    }

    public final int O1() {
        return ((Number) this.z.getF()).intValue();
    }

    public final void P1() {
        Job job = this.v;
        if (job != null) {
            ((JobSupport) job).i(null);
        }
        if (this.r) {
            this.v = BuildersKt.c(B1(), null, null, new MarqueeModifierNode$restartAnimation$1(job, this, null), 3);
        }
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int b(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return 0;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int e(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return intrinsicMeasurable.N(Integer.MAX_VALUE);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int i(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return intrinsicMeasurable.u(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int j(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return intrinsicMeasurable.c(Integer.MAX_VALUE);
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void r(LayoutNodeDrawScope layoutNodeDrawScope) {
        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.f;
        Animatable animatable = this.y;
        float fFloatValue = ((Number) animatable.d()).floatValue() * N1();
        float fN1 = N1();
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = this.t;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState2 = this.s;
        boolean z = fN1 != 1.0f ? ((Number) animatable.d()).floatValue() < ((float) parcelableSnapshotMutableIntState.f()) : ((Number) animatable.d()).floatValue() < ((float) parcelableSnapshotMutableIntState2.f());
        boolean z2 = N1() != 1.0f ? ((Number) animatable.d()).floatValue() > ((float) O1()) : ((Number) animatable.d()).floatValue() > ((float) ((parcelableSnapshotMutableIntState2.f() + O1()) - parcelableSnapshotMutableIntState.f()));
        float f = N1() == 1.0f ? parcelableSnapshotMutableIntState2.f() + O1() : (-parcelableSnapshotMutableIntState2.f()) - O1();
        float f2 = fFloatValue + parcelableSnapshotMutableIntState.f();
        float fB = Size.b(canvasDrawScope.t());
        CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = canvasDrawScope.g;
        long jB = canvasDrawScope$drawContext$1.b();
        canvasDrawScope$drawContext$1.a().i();
        canvasDrawScope$drawContext$1.a.a(fFloatValue, 0.0f, f2, fB, 1);
        if (z) {
            layoutNodeDrawScope.v1();
        }
        if (z2) {
            canvasDrawScope.g.a.e(f, 0.0f);
            layoutNodeDrawScope.v1();
            canvasDrawScope.g.a.e(-f, -0.0f);
        }
        canvasDrawScope$drawContext$1.a().r();
        canvasDrawScope$drawContext$1.f(jB);
    }

    @Override // androidx.compose.ui.focus.FocusEventModifierNode
    public final void s(FocusStateImpl focusStateImpl) {
        this.u.setValue(Boolean.valueOf(focusStateImpl.b()));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult v(MeasureScope measureScope, Measurable measurable, long j) {
        final Placeable placeableV = measurable.v(Constraints.b(j, 0, Integer.MAX_VALUE, 0, 0, 13));
        int iF = ConstraintsKt.f(j, placeableV.f);
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = this.t;
        parcelableSnapshotMutableIntState.m(iF);
        this.s.m(placeableV.f);
        return measureScope.V(parcelableSnapshotMutableIntState.f(), placeableV.g, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.MarqueeModifierNode$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                MarqueeModifierNode marqueeModifierNode = this;
                Placeable.PlacementScope.k(placementScope, placeableV, MathKt.b((-((Number) marqueeModifierNode.y.d()).floatValue()) * marqueeModifierNode.N1()), 0, null, 12);
                return Unit.a;
            }
        });
    }
}
