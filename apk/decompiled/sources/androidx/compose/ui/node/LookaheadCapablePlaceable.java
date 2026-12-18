package androidx.compose.ui.node;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.PlaceableKt;
import androidx.compose.ui.layout.VerticalAlignmentLine;
import androidx.compose.ui.unit.IntOffset;
import defpackage.h9;
import defpackage.wa;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b \u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/node/LookaheadCapablePlaceable;", "Landroidx/compose/ui/layout/Placeable;", "Landroidx/compose/ui/node/MeasureScopeWithLayoutNode;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class LookaheadCapablePlaceable extends Placeable implements MeasureScopeWithLayoutNode {
    public boolean k;
    public boolean l;
    public final Placeable.PlacementScope m = PlaceableKt.a(this);

    public static void o0(NodeCoordinator nodeCoordinator) {
        LayoutNodeAlignmentLines layoutNodeAlignmentLines;
        NodeCoordinator nodeCoordinator2 = nodeCoordinator.o;
        LayoutNode layoutNode = nodeCoordinator.n;
        if (!Intrinsics.a(nodeCoordinator2 != null ? nodeCoordinator2.n : null, layoutNode)) {
            layoutNode.G.o.y.g();
            return;
        }
        AlignmentLinesOwner alignmentLinesOwnerM = layoutNode.G.o.m();
        if (alignmentLinesOwnerM == null || (layoutNodeAlignmentLines = ((LayoutNodeLayoutDelegate.MeasurePassDelegate) alignmentLinesOwnerM).y) == null) {
            return;
        }
        layoutNodeAlignmentLines.g();
    }

    @Override // androidx.compose.ui.layout.Measured
    public final int A(AlignmentLine alignmentLine) {
        int iH0;
        long j;
        if (!j0() || (iH0 = h0(alignmentLine)) == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        boolean z = alignmentLine instanceof VerticalAlignmentLine;
        long j2 = this.j;
        if (z) {
            int i = IntOffset.c;
            j = j2 >> 32;
        } else {
            int i2 = IntOffset.c;
            j = 4294967295L & j2;
        }
        return iH0 + ((int) j);
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
    public boolean D0() {
        return false;
    }

    @Override // androidx.compose.ui.layout.MeasureScope
    public final MeasureResult V(final int i, final int i2, final Map map, final Function1 function1) {
        if ((i & (-16777216)) == 0 && ((-16777216) & i2) == 0) {
            return new MeasureResult() { // from class: androidx.compose.ui.node.LookaheadCapablePlaceable$layout$1
                @Override // androidx.compose.ui.layout.MeasureResult
                /* JADX INFO: renamed from: b, reason: from getter */
                public final int getB() {
                    return i2;
                }

                @Override // androidx.compose.ui.layout.MeasureResult
                /* JADX INFO: renamed from: c, reason: from getter */
                public final int getA() {
                    return i;
                }

                @Override // androidx.compose.ui.layout.MeasureResult
                /* JADX INFO: renamed from: g, reason: from getter */
                public final Map getC() {
                    return map;
                }

                @Override // androidx.compose.ui.layout.MeasureResult
                public final void h() {
                    function1.i(this.m);
                }
            };
        }
        h9.g(wa.d(i, i2, "Size(", " x ", ") is out of range. Each dimension must be between 0 and 16777215."));
        return null;
    }

    public abstract int h0(AlignmentLine alignmentLine);

    public abstract LookaheadCapablePlaceable i0();

    public abstract boolean j0();

    public abstract MeasureResult k0();

    /* JADX INFO: renamed from: n0 */
    public abstract long getY();

    public abstract void p0();
}
