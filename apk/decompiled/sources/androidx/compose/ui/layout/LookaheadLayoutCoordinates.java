package androidx.compose.ui.layout;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.node.LookaheadDelegate;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSizeKt;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/layout/LookaheadLayoutCoordinates;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LookaheadLayoutCoordinates implements LayoutCoordinates {
    public final LookaheadDelegate f;

    public LookaheadLayoutCoordinates(LookaheadDelegate lookaheadDelegate) {
        this.f = lookaheadDelegate;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final LayoutCoordinates B() {
        LookaheadDelegate o;
        if (!p()) {
            j.m("LayoutCoordinate operations are only valid when isAttached is true");
            return null;
        }
        NodeCoordinator nodeCoordinator = this.f.n.n.F.c.p;
        if (nodeCoordinator == null || (o = nodeCoordinator.getO()) == null) {
            return null;
        }
        return o.q;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final long L(long j) {
        return this.f.n.L(Offset.g(j, b()));
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final long a() {
        LookaheadDelegate lookaheadDelegate = this.f;
        return IntSizeKt.a(lookaheadDelegate.f, lookaheadDelegate.g);
    }

    public final long b() {
        LookaheadDelegate lookaheadDelegate = this.f;
        LookaheadDelegate lookaheadDelegateA = LookaheadLayoutCoordinatesKt.a(lookaheadDelegate);
        LookaheadLayoutCoordinates lookaheadLayoutCoordinates = lookaheadDelegateA.q;
        long j = Offset.b;
        return Offset.f(j(lookaheadLayoutCoordinates, j), lookaheadDelegate.n.j(lookaheadDelegateA.n, j));
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final long e(long j) {
        return this.f.n.e(Offset.g(j, b()));
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final long j(LayoutCoordinates layoutCoordinates, long j) {
        boolean z = layoutCoordinates instanceof LookaheadLayoutCoordinates;
        LookaheadDelegate lookaheadDelegate = this.f;
        if (!z) {
            LookaheadDelegate lookaheadDelegateA = LookaheadLayoutCoordinatesKt.a(lookaheadDelegate);
            long j2 = j(lookaheadDelegateA.q, j);
            NodeCoordinator nodeCoordinator = lookaheadDelegateA.n;
            nodeCoordinator.getClass();
            return Offset.g(j2, nodeCoordinator.j(layoutCoordinates, Offset.b));
        }
        LookaheadDelegate lookaheadDelegate2 = ((LookaheadLayoutCoordinates) layoutCoordinates).f;
        NodeCoordinator nodeCoordinator2 = lookaheadDelegate2.n;
        nodeCoordinator2.u1();
        LookaheadDelegate o = lookaheadDelegate.n.F0(nodeCoordinator2).getO();
        if (o != null) {
            long jS0 = lookaheadDelegate2.s0(o);
            long jA = IntOffsetKt.a(MathKt.b(Offset.d(j)), MathKt.b(Offset.e(j)));
            long jA2 = IntOffsetKt.a(((int) (jS0 >> 32)) + ((int) (jA >> 32)), ((int) (jS0 & 4294967295L)) + ((int) (jA & 4294967295L)));
            long jS1 = lookaheadDelegate.s0(o);
            long jA3 = IntOffsetKt.a(((int) (jA2 >> 32)) - ((int) (jS1 >> 32)), ((int) (jA2 & 4294967295L)) - ((int) (jS1 & 4294967295L)));
            return OffsetKt.a((int) (jA3 >> 32), (int) (jA3 & 4294967295L));
        }
        LookaheadDelegate lookaheadDelegateA2 = LookaheadLayoutCoordinatesKt.a(lookaheadDelegate2);
        long jS2 = lookaheadDelegate2.s0(lookaheadDelegateA2);
        long j3 = lookaheadDelegateA2.o;
        long jA4 = IntOffsetKt.a(((int) (jS2 >> 32)) + ((int) (j3 >> 32)), ((int) (jS2 & 4294967295L)) + ((int) (j3 & 4294967295L)));
        long jA5 = IntOffsetKt.a(MathKt.b(Offset.d(j)), MathKt.b(Offset.e(j)));
        long jA6 = IntOffsetKt.a(((int) (jA4 >> 32)) + ((int) (jA5 >> 32)), ((int) (jA4 & 4294967295L)) + ((int) (jA5 & 4294967295L)));
        long jS3 = lookaheadDelegate.s0(LookaheadLayoutCoordinatesKt.a(lookaheadDelegate));
        long j4 = LookaheadLayoutCoordinatesKt.a(lookaheadDelegate).o;
        long jA7 = IntOffsetKt.a(((int) (jS3 >> 32)) + ((int) (j4 >> 32)), ((int) (jS3 & 4294967295L)) + ((int) (j4 & 4294967295L)));
        long jA8 = IntOffsetKt.a(((int) (jA6 >> 32)) - ((int) (jA7 >> 32)), ((int) (jA6 & 4294967295L)) - ((int) (jA7 & 4294967295L)));
        NodeCoordinator nodeCoordinator3 = LookaheadLayoutCoordinatesKt.a(lookaheadDelegate).n.p;
        nodeCoordinator3.getClass();
        NodeCoordinator nodeCoordinator4 = lookaheadDelegateA2.n.p;
        nodeCoordinator4.getClass();
        return nodeCoordinator3.j(nodeCoordinator4, OffsetKt.a((int) (jA8 >> 32), (int) (jA8 & 4294967295L)));
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final LayoutCoordinates k() {
        LookaheadDelegate o;
        if (!p()) {
            j.m("LayoutCoordinate operations are only valid when isAttached is true");
            return null;
        }
        NodeCoordinator nodeCoordinator = this.f.n.p;
        if (nodeCoordinator == null || (o = nodeCoordinator.getO()) == null) {
            return null;
        }
        return o.q;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final boolean p() {
        return this.f.n.Q0().r;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final Rect r(LayoutCoordinates layoutCoordinates, boolean z) {
        return this.f.n.r(layoutCoordinates, z);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final long x(long j) {
        return Offset.g(this.f.n.x(j), b());
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final void z(LayoutCoordinates layoutCoordinates, float[] fArr) {
        this.f.n.z(layoutCoordinates, fArr);
    }
}
