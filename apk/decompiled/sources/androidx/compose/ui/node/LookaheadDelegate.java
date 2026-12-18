package androidx.compose.ui.node;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.layout.LookaheadLayoutCoordinates;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.j;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b \u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/node/LookaheadDelegate;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/node/LookaheadCapablePlaceable;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class LookaheadDelegate extends LookaheadCapablePlaceable implements Measurable {
    public final NodeCoordinator n;
    public LinkedHashMap p;
    public MeasureResult r;
    public long o = IntOffset.b;
    public final LookaheadLayoutCoordinates q = new LookaheadLayoutCoordinates(this);
    public final LinkedHashMap s = new LinkedHashMap();

    public LookaheadDelegate(NodeCoordinator nodeCoordinator) {
        this.n = nodeCoordinator;
    }

    public static final void q0(LookaheadDelegate lookaheadDelegate, MeasureResult measureResult) {
        Unit unit;
        LinkedHashMap linkedHashMap;
        if (measureResult != null) {
            lookaheadDelegate.b0(IntSizeKt.a(measureResult.getA(), measureResult.getB()));
            unit = Unit.a;
        } else {
            unit = null;
        }
        if (unit == null) {
            lookaheadDelegate.b0(0L);
        }
        if (!Intrinsics.a(lookaheadDelegate.r, measureResult) && measureResult != null && ((((linkedHashMap = lookaheadDelegate.p) != null && !linkedHashMap.isEmpty()) || !measureResult.getA().isEmpty()) && !Intrinsics.a(measureResult.getA(), lookaheadDelegate.p))) {
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = lookaheadDelegate.n.n.G.p;
            lookaheadPassDelegate.getClass();
            lookaheadPassDelegate.v.g();
            LinkedHashMap linkedHashMap2 = lookaheadDelegate.p;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                lookaheadDelegate.p = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(measureResult.getA());
        }
        lookaheadDelegate.r = measureResult;
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* JADX INFO: renamed from: B0 */
    public final float getH() {
        return this.n.getH();
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable, androidx.compose.ui.layout.IntrinsicMeasureScope
    public final boolean D0() {
        return true;
    }

    public int N(int i) {
        NodeCoordinator nodeCoordinator = this.n.o;
        nodeCoordinator.getClass();
        LookaheadDelegate p = nodeCoordinator.getP();
        p.getClass();
        return p.N(i);
    }

    @Override // androidx.compose.ui.layout.Placeable
    public final void X(long j, float f, Function1 function1) {
        if (!IntOffset.b(this.o, j)) {
            this.o = j;
            NodeCoordinator nodeCoordinator = this.n;
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = nodeCoordinator.n.G.p;
            if (lookaheadPassDelegate != null) {
                lookaheadPassDelegate.j0();
            }
            LookaheadCapablePlaceable.o0(nodeCoordinator);
        }
        if (this.k) {
            return;
        }
        r0();
    }

    @Override // androidx.compose.ui.layout.Measured, androidx.compose.ui.layout.IntrinsicMeasurable
    /* JADX INFO: renamed from: b */
    public final Object getV() {
        return this.n.getV();
    }

    public int c(int i) {
        NodeCoordinator nodeCoordinator = this.n.o;
        nodeCoordinator.getClass();
        LookaheadDelegate p = nodeCoordinator.getP();
        p.getClass();
        return p.c(i);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: getDensity */
    public final float getG() {
        return this.n.getG();
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
    /* JADX INFO: renamed from: getLayoutDirection */
    public final LayoutDirection getF() {
        return this.n.n.z;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final LookaheadCapablePlaceable i0() {
        NodeCoordinator nodeCoordinator = this.n.o;
        if (nodeCoordinator != null) {
            return nodeCoordinator.getP();
        }
        return null;
    }

    @Override // androidx.compose.ui.node.MeasureScopeWithLayoutNode
    /* JADX INFO: renamed from: i1 */
    public final LayoutNode getN() {
        return this.n.n;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final boolean j0() {
        return this.r != null;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final MeasureResult k0() {
        MeasureResult measureResult = this.r;
        if (measureResult != null) {
            return measureResult;
        }
        j.m("LookaheadDelegate has not been measured yet when measureResult is requested.");
        return null;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    /* JADX INFO: renamed from: n0, reason: from getter */
    public final long getY() {
        return this.o;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final void p0() {
        X(this.o, 0.0f, null);
    }

    public void r0() {
        k0().h();
    }

    public int s(int i) {
        NodeCoordinator nodeCoordinator = this.n.o;
        nodeCoordinator.getClass();
        LookaheadDelegate p = nodeCoordinator.getP();
        p.getClass();
        return p.s(i);
    }

    public final long s0(LookaheadDelegate lookaheadDelegate) {
        long jA = IntOffset.b;
        while (!this.equals(lookaheadDelegate)) {
            long j = this.o;
            jA = IntOffsetKt.a(((int) (jA >> 32)) + ((int) (j >> 32)), ((int) (jA & 4294967295L)) + ((int) (j & 4294967295L)));
            NodeCoordinator nodeCoordinator = this.n.p;
            nodeCoordinator.getClass();
            this = nodeCoordinator.getP();
            this.getClass();
        }
        return jA;
    }

    public int u(int i) {
        NodeCoordinator nodeCoordinator = this.n.o;
        nodeCoordinator.getClass();
        LookaheadDelegate p = nodeCoordinator.getP();
        p.getClass();
        return p.u(i);
    }
}
