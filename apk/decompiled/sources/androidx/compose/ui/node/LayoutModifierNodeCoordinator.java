package androidx.compose.ui.node;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidPaint;
import androidx.compose.ui.graphics.AndroidPaint_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.IntermediateLayoutModifierNode;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/node/LayoutModifierNodeCoordinator;", "Landroidx/compose/ui/node/NodeCoordinator;", "Companion", "LookaheadDelegateForLayoutModifierNode", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LayoutModifierNodeCoordinator extends NodeCoordinator {
    public static final AndroidPaint Q;
    public LayoutModifierNode N;
    public Constraints O;
    public LookaheadDelegate P;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/node/LayoutModifierNodeCoordinator$Companion;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/node/LayoutModifierNodeCoordinator$LookaheadDelegateForLayoutModifierNode;", "Landroidx/compose/ui/node/LookaheadDelegate;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class LookaheadDelegateForLayoutModifierNode extends LookaheadDelegate {
        public LookaheadDelegateForLayoutModifierNode() {
            super(LayoutModifierNodeCoordinator.this);
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public final int N(int i) {
            LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = LayoutModifierNodeCoordinator.this;
            LayoutModifierNode layoutModifierNode = layoutModifierNodeCoordinator.N;
            NodeCoordinator nodeCoordinator = layoutModifierNodeCoordinator.o;
            nodeCoordinator.getClass();
            LookaheadDelegate p = nodeCoordinator.getO();
            p.getClass();
            return layoutModifierNode.e(this, p, i);
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public final int c(int i) {
            LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = LayoutModifierNodeCoordinator.this;
            LayoutModifierNode layoutModifierNode = layoutModifierNodeCoordinator.N;
            NodeCoordinator nodeCoordinator = layoutModifierNodeCoordinator.o;
            nodeCoordinator.getClass();
            LookaheadDelegate p = nodeCoordinator.getO();
            p.getClass();
            return layoutModifierNode.j(this, p, i);
        }

        @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
        public final int h0(AlignmentLine alignmentLine) {
            int iA = LayoutModifierNodeCoordinatorKt.a(this, alignmentLine);
            this.s.put(alignmentLine, Integer.valueOf(iA));
            return iA;
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public final int s(int i) {
            LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = LayoutModifierNodeCoordinator.this;
            LayoutModifierNode layoutModifierNode = layoutModifierNodeCoordinator.N;
            NodeCoordinator nodeCoordinator = layoutModifierNodeCoordinator.o;
            nodeCoordinator.getClass();
            LookaheadDelegate p = nodeCoordinator.getO();
            p.getClass();
            return layoutModifierNode.b(this, p, i);
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public final int u(int i) {
            LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = LayoutModifierNodeCoordinator.this;
            LayoutModifierNode layoutModifierNode = layoutModifierNodeCoordinator.N;
            NodeCoordinator nodeCoordinator = layoutModifierNodeCoordinator.o;
            nodeCoordinator.getClass();
            LookaheadDelegate p = nodeCoordinator.getO();
            p.getClass();
            return layoutModifierNode.i(this, p, i);
        }

        @Override // androidx.compose.ui.layout.Measurable
        public final Placeable v(long j) {
            e0(j);
            Constraints constraints = new Constraints(j);
            LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = LayoutModifierNodeCoordinator.this;
            layoutModifierNodeCoordinator.O = constraints;
            LayoutModifierNode layoutModifierNode = layoutModifierNodeCoordinator.N;
            NodeCoordinator nodeCoordinator = layoutModifierNodeCoordinator.o;
            nodeCoordinator.getClass();
            LookaheadDelegate p = nodeCoordinator.getO();
            p.getClass();
            LookaheadDelegate.q0(this, layoutModifierNode.v(this, p, j));
            return this;
        }
    }

    static {
        AndroidPaint androidPaintA = AndroidPaint_androidKt.a();
        androidPaintA.f(Color.e);
        androidPaintA.o(1.0f);
        androidPaintA.p(1);
        Q = androidPaintA;
    }

    public LayoutModifierNodeCoordinator(LayoutNode layoutNode, LayoutModifierNode layoutModifierNode) {
        super(layoutNode);
        this.N = layoutModifierNode;
        this.P = layoutNode.j != null ? new LookaheadDelegateForLayoutModifierNode() : null;
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final void A1(Canvas canvas) {
        NodeCoordinator nodeCoordinator = this.o;
        nodeCoordinator.getClass();
        nodeCoordinator.x0(canvas);
        if (LayoutNodeKt.a(this.n).getShowLayoutBounds()) {
            y0(canvas, Q);
        }
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final void C0() {
        if (this.P == null) {
            this.P = new LookaheadDelegateForLayoutModifierNode();
        }
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    /* JADX INFO: renamed from: K0, reason: from getter */
    public final LookaheadDelegate getO() {
        return this.P;
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int N(int i) {
        LayoutModifierNode layoutModifierNode = this.N;
        IntermediateLayoutModifierNode intermediateLayoutModifierNode = layoutModifierNode instanceof IntermediateLayoutModifierNode ? (IntermediateLayoutModifierNode) layoutModifierNode : null;
        NodeCoordinator nodeCoordinator = this.o;
        if (intermediateLayoutModifierNode != null) {
            nodeCoordinator.getClass();
            return intermediateLayoutModifierNode.Q1(this, nodeCoordinator, i);
        }
        nodeCoordinator.getClass();
        return layoutModifierNode.e(this, nodeCoordinator, i);
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final Modifier.Node Q0() {
        return this.N.getF();
    }

    @Override // androidx.compose.ui.node.NodeCoordinator, androidx.compose.ui.layout.Placeable
    public final void X(long j, float f, Function1 function1) {
        B1(j, f, function1);
        if (this.k) {
            return;
        }
        z1();
        k0().h();
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int c(int i) {
        LayoutModifierNode layoutModifierNode = this.N;
        IntermediateLayoutModifierNode intermediateLayoutModifierNode = layoutModifierNode instanceof IntermediateLayoutModifierNode ? (IntermediateLayoutModifierNode) layoutModifierNode : null;
        NodeCoordinator nodeCoordinator = this.o;
        if (intermediateLayoutModifierNode != null) {
            nodeCoordinator.getClass();
            return intermediateLayoutModifierNode.O1(this, nodeCoordinator, i);
        }
        nodeCoordinator.getClass();
        return layoutModifierNode.j(this, nodeCoordinator, i);
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final int h0(AlignmentLine alignmentLine) {
        LookaheadDelegate lookaheadDelegate = this.P;
        if (lookaheadDelegate == null) {
            return LayoutModifierNodeCoordinatorKt.a(this, alignmentLine);
        }
        Integer num = (Integer) lookaheadDelegate.s.get(alignmentLine);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int s(int i) {
        LayoutModifierNode layoutModifierNode = this.N;
        IntermediateLayoutModifierNode intermediateLayoutModifierNode = layoutModifierNode instanceof IntermediateLayoutModifierNode ? (IntermediateLayoutModifierNode) layoutModifierNode : null;
        NodeCoordinator nodeCoordinator = this.o;
        if (intermediateLayoutModifierNode != null) {
            nodeCoordinator.getClass();
            return intermediateLayoutModifierNode.R1(this, nodeCoordinator, i);
        }
        nodeCoordinator.getClass();
        return layoutModifierNode.b(this, nodeCoordinator, i);
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int u(int i) {
        LayoutModifierNode layoutModifierNode = this.N;
        IntermediateLayoutModifierNode intermediateLayoutModifierNode = layoutModifierNode instanceof IntermediateLayoutModifierNode ? (IntermediateLayoutModifierNode) layoutModifierNode : null;
        NodeCoordinator nodeCoordinator = this.o;
        if (intermediateLayoutModifierNode != null) {
            nodeCoordinator.getClass();
            return intermediateLayoutModifierNode.P1(this, nodeCoordinator, i);
        }
        nodeCoordinator.getClass();
        return layoutModifierNode.i(this, nodeCoordinator, i);
    }

    @Override // androidx.compose.ui.layout.Measurable
    public final Placeable v(long j) {
        e0(j);
        LayoutModifierNode layoutModifierNode = this.N;
        boolean z = layoutModifierNode instanceof IntermediateLayoutModifierNode;
        NodeCoordinator nodeCoordinator = this.o;
        if (!z) {
            nodeCoordinator.getClass();
            E1(layoutModifierNode.v(this, nodeCoordinator, j));
            y1();
            return this;
        }
        IntermediateLayoutModifierNode intermediateLayoutModifierNode = (IntermediateLayoutModifierNode) layoutModifierNode;
        nodeCoordinator.getClass();
        LookaheadDelegate lookaheadDelegate = this.P;
        lookaheadDelegate.getClass();
        MeasureResult measureResultK0 = lookaheadDelegate.k0();
        long jA = IntSizeKt.a(measureResultK0.getA(), measureResultK0.getB());
        Constraints constraints = this.O;
        constraints.getClass();
        intermediateLayoutModifierNode.N1(nodeCoordinator, j, jA, constraints.a);
        throw null;
    }
}
