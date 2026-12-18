package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LookaheadCapablePlaceable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/AspectRatioNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class AspectRatioNode extends Modifier.Node implements LayoutModifierNode {
    public float s;

    public final long N1(long j, boolean z) {
        int iB;
        int iH = Constraints.h(j);
        if (iH == Integer.MAX_VALUE || (iB = MathKt.b(iH * this.s)) <= 0) {
            return 0L;
        }
        long jA = IntSizeKt.a(iB, iH);
        if (!z || ConstraintsKt.g(j, jA)) {
            return jA;
        }
        return 0L;
    }

    public final long O1(long j, boolean z) {
        int iB;
        int i = Constraints.i(j);
        if (i == Integer.MAX_VALUE || (iB = MathKt.b(i / this.s)) <= 0) {
            return 0L;
        }
        long jA = IntSizeKt.a(i, iB);
        if (!z || ConstraintsKt.g(j, jA)) {
            return jA;
        }
        return 0L;
    }

    public final long P1(long j, boolean z) {
        int iJ = Constraints.j(j);
        int iB = MathKt.b(iJ * this.s);
        if (iB <= 0) {
            return 0L;
        }
        long jA = IntSizeKt.a(iB, iJ);
        if (!z || ConstraintsKt.g(j, jA)) {
            return jA;
        }
        return 0L;
    }

    public final long Q1(long j, boolean z) {
        int iK = Constraints.k(j);
        int iB = MathKt.b(iK / this.s);
        if (iB <= 0) {
            return 0L;
        }
        long jA = IntSizeKt.a(iK, iB);
        if (!z || ConstraintsKt.g(j, jA)) {
            return jA;
        }
        return 0L;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int b(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return i != Integer.MAX_VALUE ? MathKt.b(i * this.s) : intrinsicMeasurable.s(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int e(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return i != Integer.MAX_VALUE ? MathKt.b(i / this.s) : intrinsicMeasurable.N(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int i(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return i != Integer.MAX_VALUE ? MathKt.b(i * this.s) : intrinsicMeasurable.u(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int j(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return i != Integer.MAX_VALUE ? MathKt.b(i / this.s) : intrinsicMeasurable.c(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult v(MeasureScope measureScope, Measurable measurable, long j) {
        long jO1 = O1(j, true);
        if (IntSize.a(jO1, 0L)) {
            jO1 = N1(j, true);
            if (IntSize.a(jO1, 0L)) {
                jO1 = Q1(j, true);
                if (IntSize.a(jO1, 0L)) {
                    jO1 = P1(j, true);
                    if (IntSize.a(jO1, 0L)) {
                        jO1 = O1(j, false);
                        if (IntSize.a(jO1, 0L)) {
                            jO1 = N1(j, false);
                            if (IntSize.a(jO1, 0L)) {
                                jO1 = Q1(j, false);
                                if (IntSize.a(jO1, 0L)) {
                                    jO1 = P1(j, false);
                                    if (IntSize.a(jO1, 0L)) {
                                        jO1 = 0;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!IntSize.a(jO1, 0L)) {
            j = Constraints.Companion.c((int) (jO1 >> 32), (int) (4294967295L & jO1));
        }
        final Placeable placeableV = measurable.v(j);
        return measureScope.V(placeableV.f, placeableV.g, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.AspectRatioNode$measure$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                Placeable.PlacementScope.g((Placeable.PlacementScope) obj, placeableV, 0, 0);
                return Unit.a;
            }
        });
    }
}
