package androidx.compose.ui.node;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import defpackage.j;
import defpackage.yb;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/node/LayoutNodeLayoutDelegate;", "", "LookaheadPassDelegate", "MeasurePassDelegate", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LayoutNodeLayoutDelegate {
    public final LayoutNode a;
    public boolean b;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public int j;
    public int k;
    public boolean l;
    public boolean m;
    public int n;
    public LookaheadPassDelegate p;
    public LayoutNode.LayoutState c = LayoutNode.LayoutState.j;
    public final MeasurePassDelegate o = new MeasurePassDelegate();
    public long q = ConstraintsKt.b(0, 0, 15);
    public final Function0 r = new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$performMeasureBlock$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = this.g;
            layoutNodeLayoutDelegate.a().v(layoutNodeLayoutDelegate.q);
            return Unit.a;
        }
    };

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$LookaheadPassDelegate;", "Landroidx/compose/ui/layout/Placeable;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/node/AlignmentLinesOwner;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class LookaheadPassDelegate extends Placeable implements Measurable, AlignmentLinesOwner {
        public Object A;
        public boolean B;
        public boolean k;
        public boolean o;
        public boolean p;
        public boolean q;
        public Constraints r;
        public Function1 t;
        public boolean u;
        public boolean y;
        public int l = Integer.MAX_VALUE;
        public int m = Integer.MAX_VALUE;
        public LayoutNode.UsageByParent n = LayoutNode.UsageByParent.h;
        public long s = IntOffset.b;
        public final LookaheadAlignmentLines v = new LookaheadAlignmentLines(this);
        public final MutableVector w = new MutableVector(new LookaheadPassDelegate[16]);
        public boolean x = true;
        public boolean z = true;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
        public /* synthetic */ class WhenMappings {
            static {
                int[] iArr = new int[LayoutNode.LayoutState.values().length];
                try {
                    iArr[1] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[0] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[2] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[3] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                int[] iArr2 = new int[LayoutNode.UsageByParent.values().length];
                try {
                    iArr2[0] = 1;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[1] = 2;
                } catch (NoSuchFieldError unused6) {
                }
            }
        }

        public LookaheadPassDelegate() {
            this.A = LayoutNodeLayoutDelegate.this.o.v;
        }

        @Override // androidx.compose.ui.layout.Measured
        public final int A(AlignmentLine alignmentLine) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            LayoutNode layoutNodeZ = layoutNodeLayoutDelegate.a.z();
            LayoutNode.LayoutState layoutState = layoutNodeZ != null ? layoutNodeZ.G.c : null;
            LayoutNode.LayoutState layoutState2 = LayoutNode.LayoutState.g;
            LookaheadAlignmentLines lookaheadAlignmentLines = this.v;
            if (layoutState == layoutState2) {
                lookaheadAlignmentLines.c = true;
            } else {
                LayoutNode layoutNodeZ2 = layoutNodeLayoutDelegate.a.z();
                if ((layoutNodeZ2 != null ? layoutNodeZ2.G.c : null) == LayoutNode.LayoutState.i) {
                    lookaheadAlignmentLines.d = true;
                }
            }
            this.o = true;
            LookaheadDelegate o = layoutNodeLayoutDelegate.a().getP();
            o.getClass();
            int iA = o.A(alignmentLine);
            this.o = false;
            return iA;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final void C() {
            MutableVector mutableVectorC;
            int i;
            this.y = true;
            LookaheadAlignmentLines lookaheadAlignmentLines = this.v;
            lookaheadAlignmentLines.i();
            final LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            boolean z = layoutNodeLayoutDelegate.h;
            LayoutNode layoutNode = layoutNodeLayoutDelegate.a;
            if (z && (i = (mutableVectorC = layoutNode.C()).h) > 0) {
                Object[] objArr = mutableVectorC.f;
                int i2 = 0;
                do {
                    LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
                    LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = layoutNode2.G;
                    if (layoutNodeLayoutDelegate2.g && layoutNode2.y() == LayoutNode.UsageByParent.f) {
                        LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate2.p;
                        lookaheadPassDelegate.getClass();
                        LookaheadPassDelegate lookaheadPassDelegate2 = layoutNodeLayoutDelegate2.p;
                        Constraints constraints = lookaheadPassDelegate2 != null ? lookaheadPassDelegate2.r : null;
                        constraints.getClass();
                        if (lookaheadPassDelegate.o0(constraints.a)) {
                            LayoutNode.X(layoutNode, false, 3);
                        }
                    }
                    i2++;
                } while (i2 < i);
            }
            final LookaheadDelegate lookaheadDelegate = i().O;
            lookaheadDelegate.getClass();
            if (layoutNodeLayoutDelegate.i || (!this.o && !lookaheadDelegate.l && layoutNodeLayoutDelegate.h)) {
                layoutNodeLayoutDelegate.h = false;
                LayoutNode.LayoutState layoutState = layoutNodeLayoutDelegate.c;
                layoutNodeLayoutDelegate.c = LayoutNode.LayoutState.i;
                Owner ownerA = LayoutNodeKt.a(layoutNode);
                layoutNodeLayoutDelegate.d(false);
                OwnerSnapshotObserver snapshotObserver = ownerA.getSnapshotObserver();
                Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate$layoutChildren$1

                    /* JADX INFO: renamed from: androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate$layoutChildren$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "child", "Landroidx/compose/ui/node/AlignmentLinesOwner;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    final class AnonymousClass1 extends Lambda implements Function1<AlignmentLinesOwner, Unit> {
                        public static final AnonymousClass1 g = new AnonymousClass1(1);

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj) {
                            ((AlignmentLinesOwner) obj).g().d = false;
                            return Unit.a;
                        }
                    }

                    /* JADX INFO: renamed from: androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate$layoutChildren$1$4, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "child", "Landroidx/compose/ui/node/AlignmentLinesOwner;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    final class AnonymousClass4 extends Lambda implements Function1<AlignmentLinesOwner, Unit> {
                        public static final AnonymousClass4 g = new AnonymousClass4(1);

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj) {
                            AlignmentLinesOwner alignmentLinesOwner = (AlignmentLinesOwner) obj;
                            alignmentLinesOwner.g().e = alignmentLinesOwner.g().d;
                            return Unit.a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate3 = this.g;
                        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate3 = LayoutNodeLayoutDelegate.this;
                        int i3 = 0;
                        layoutNodeLayoutDelegate3.j = 0;
                        MutableVector mutableVectorC2 = layoutNodeLayoutDelegate3.a.C();
                        int i4 = mutableVectorC2.h;
                        if (i4 > 0) {
                            Object[] objArr2 = mutableVectorC2.f;
                            int i5 = 0;
                            do {
                                LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate4 = ((LayoutNode) objArr2[i5]).G.p;
                                lookaheadPassDelegate4.getClass();
                                lookaheadPassDelegate4.l = lookaheadPassDelegate4.m;
                                lookaheadPassDelegate4.m = Integer.MAX_VALUE;
                                if (lookaheadPassDelegate4.n == LayoutNode.UsageByParent.g) {
                                    lookaheadPassDelegate4.n = LayoutNode.UsageByParent.h;
                                }
                                i5++;
                            } while (i5 < i4);
                        }
                        lookaheadPassDelegate3.K(AnonymousClass1.g);
                        LookaheadDelegate lookaheadDelegate2 = lookaheadPassDelegate3.i().O;
                        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate4 = layoutNodeLayoutDelegate;
                        if (lookaheadDelegate2 != null) {
                            boolean z2 = lookaheadDelegate2.l;
                            List listU = layoutNodeLayoutDelegate4.a.u();
                            int size = listU.size();
                            for (int i6 = 0; i6 < size; i6++) {
                                LookaheadDelegate p = ((LayoutNode) listU.get(i6)).F.c.getP();
                                if (p != null) {
                                    p.l = z2;
                                }
                            }
                        }
                        lookaheadDelegate.k0().h();
                        if (lookaheadPassDelegate3.i().O != null) {
                            List listU2 = layoutNodeLayoutDelegate4.a.u();
                            int size2 = listU2.size();
                            for (int i7 = 0; i7 < size2; i7++) {
                                LookaheadDelegate p2 = ((LayoutNode) listU2.get(i7)).F.c.getP();
                                if (p2 != null) {
                                    p2.l = false;
                                }
                            }
                        }
                        MutableVector mutableVectorC3 = layoutNodeLayoutDelegate3.a.C();
                        int i8 = mutableVectorC3.h;
                        if (i8 > 0) {
                            Object[] objArr3 = mutableVectorC3.f;
                            do {
                                LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate5 = ((LayoutNode) objArr3[i3]).G.p;
                                lookaheadPassDelegate5.getClass();
                                int i9 = lookaheadPassDelegate5.l;
                                int i10 = lookaheadPassDelegate5.m;
                                if (i9 != i10 && i10 == Integer.MAX_VALUE) {
                                    lookaheadPassDelegate5.i0();
                                }
                                i3++;
                            } while (i3 < i8);
                        }
                        lookaheadPassDelegate3.K(AnonymousClass4.g);
                        return Unit.a;
                    }
                };
                snapshotObserver.getClass();
                if (layoutNode.j != null) {
                    snapshotObserver.b(layoutNode, snapshotObserver.h, function0);
                } else {
                    snapshotObserver.b(layoutNode, snapshotObserver.e, function0);
                }
                layoutNodeLayoutDelegate.c = layoutState;
                if (layoutNodeLayoutDelegate.l && lookaheadDelegate.l) {
                    requestLayout();
                }
                layoutNodeLayoutDelegate.i = false;
            }
            if (lookaheadAlignmentLines.d) {
                lookaheadAlignmentLines.e = true;
            }
            if (lookaheadAlignmentLines.b && lookaheadAlignmentLines.f()) {
                lookaheadAlignmentLines.h();
            }
            this.y = false;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        /* JADX INFO: renamed from: E, reason: from getter */
        public final boolean getW() {
            return this.u;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final void K(Function1 function1) {
            MutableVector mutableVectorC = LayoutNodeLayoutDelegate.this.a.C();
            int i = mutableVectorC.h;
            if (i > 0) {
                Object[] objArr = mutableVectorC.f;
                int i2 = 0;
                do {
                    LookaheadPassDelegate lookaheadPassDelegate = ((LayoutNode) objArr[i2]).G.p;
                    lookaheadPassDelegate.getClass();
                    function1.i(lookaheadPassDelegate);
                    i2++;
                } while (i2 < i);
            }
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final void M() {
            LayoutNode.X(LayoutNodeLayoutDelegate.this.a, false, 3);
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int N(int i) {
            k0();
            LookaheadDelegate o = LayoutNodeLayoutDelegate.this.a().getP();
            o.getClass();
            return o.N(i);
        }

        @Override // androidx.compose.ui.layout.Placeable
        public final int O() {
            LookaheadDelegate o = LayoutNodeLayoutDelegate.this.a().getP();
            o.getClass();
            return o.O();
        }

        @Override // androidx.compose.ui.layout.Placeable
        public final int T() {
            LookaheadDelegate o = LayoutNodeLayoutDelegate.this.a().getP();
            o.getClass();
            return o.T();
        }

        @Override // androidx.compose.ui.layout.Placeable
        public final void X(final long j, float f, Function1 function1) {
            final LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            LayoutNode layoutNode = layoutNodeLayoutDelegate.a;
            LayoutNode layoutNode2 = layoutNodeLayoutDelegate.a;
            if (layoutNode.O) {
                j.x("place is called on a deactivated node");
                return;
            }
            layoutNodeLayoutDelegate.c = LayoutNode.LayoutState.i;
            this.p = true;
            this.B = false;
            if (!IntOffset.b(j, this.s)) {
                if (layoutNodeLayoutDelegate.m || layoutNodeLayoutDelegate.l) {
                    layoutNodeLayoutDelegate.h = true;
                }
                j0();
            }
            final Owner ownerA = LayoutNodeKt.a(layoutNode2);
            if (layoutNodeLayoutDelegate.h || !this.u) {
                layoutNodeLayoutDelegate.c(false);
                this.v.g = false;
                OwnerSnapshotObserver snapshotObserver = ownerA.getSnapshotObserver();
                Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate$placeAt$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        LookaheadDelegate p;
                        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = layoutNodeLayoutDelegate;
                        Placeable.PlacementScope placementScope = null;
                        if (LayoutNodeLayoutDelegateKt.a(layoutNodeLayoutDelegate2.a)) {
                            NodeCoordinator nodeCoordinator = layoutNodeLayoutDelegate2.a().p;
                            if (nodeCoordinator != null) {
                                placementScope = nodeCoordinator.m;
                            }
                        } else {
                            NodeCoordinator nodeCoordinator2 = layoutNodeLayoutDelegate2.a().p;
                            if (nodeCoordinator2 != null && (p = nodeCoordinator2.getP()) != null) {
                                placementScope = p.m;
                            }
                        }
                        if (placementScope == null) {
                            placementScope = ownerA.getPlacementScope();
                        }
                        LookaheadDelegate p2 = layoutNodeLayoutDelegate2.a().getP();
                        p2.getClass();
                        Placeable.PlacementScope.f(placementScope, p2, j);
                        return Unit.a;
                    }
                };
                snapshotObserver.getClass();
                if (layoutNode2.j != null) {
                    snapshotObserver.b(layoutNode2, snapshotObserver.g, function0);
                } else {
                    snapshotObserver.b(layoutNode2, snapshotObserver.f, function0);
                }
            } else {
                LookaheadDelegate o = layoutNodeLayoutDelegate.a().getP();
                o.getClass();
                long j2 = o.j;
                long jA = IntOffsetKt.a(((int) (j >> 32)) + ((int) (j2 >> 32)), ((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L)));
                NodeCoordinator nodeCoordinator = o.n;
                if (!IntOffset.b(o.o, jA)) {
                    o.o = jA;
                    LookaheadPassDelegate lookaheadPassDelegate = nodeCoordinator.n.G.p;
                    if (lookaheadPassDelegate != null) {
                        lookaheadPassDelegate.j0();
                    }
                    LookaheadCapablePlaceable.o0(nodeCoordinator);
                }
                n0();
            }
            this.s = j;
            this.t = function1;
            layoutNodeLayoutDelegate.c = LayoutNode.LayoutState.j;
        }

        @Override // androidx.compose.ui.layout.Measured, androidx.compose.ui.layout.IntrinsicMeasurable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final Object getV() {
            return this.A;
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int c(int i) {
            k0();
            LookaheadDelegate o = LayoutNodeLayoutDelegate.this.a().getP();
            o.getClass();
            return o.c(i);
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final AlignmentLines g() {
            return this.v;
        }

        public final void h0() {
            boolean z = this.u;
            this.u = true;
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            if (!z && layoutNodeLayoutDelegate.g) {
                LayoutNode.X(layoutNodeLayoutDelegate.a, true, 2);
            }
            MutableVector mutableVectorC = layoutNodeLayoutDelegate.a.C();
            int i = mutableVectorC.h;
            if (i > 0) {
                Object[] objArr = mutableVectorC.f;
                int i2 = 0;
                do {
                    LayoutNode layoutNode = (LayoutNode) objArr[i2];
                    if (layoutNode.A() != Integer.MAX_VALUE) {
                        LookaheadPassDelegate lookaheadPassDelegate = layoutNode.G.p;
                        lookaheadPassDelegate.getClass();
                        lookaheadPassDelegate.h0();
                        LayoutNode.a0(layoutNode);
                    }
                    i2++;
                } while (i2 < i);
            }
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final InnerNodeCoordinator i() {
            return LayoutNodeLayoutDelegate.this.a.F.b;
        }

        public final void i0() {
            if (this.u) {
                int i = 0;
                this.u = false;
                MutableVector mutableVectorC = LayoutNodeLayoutDelegate.this.a.C();
                int i2 = mutableVectorC.h;
                if (i2 > 0) {
                    Object[] objArr = mutableVectorC.f;
                    do {
                        LookaheadPassDelegate lookaheadPassDelegate = ((LayoutNode) objArr[i]).G.p;
                        lookaheadPassDelegate.getClass();
                        lookaheadPassDelegate.i0();
                        i++;
                    } while (i < i2);
                }
            }
        }

        public final void j0() {
            MutableVector mutableVectorC;
            int i;
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            if (layoutNodeLayoutDelegate.n <= 0 || (i = (mutableVectorC = layoutNodeLayoutDelegate.a.C()).h) <= 0) {
                return;
            }
            Object[] objArr = mutableVectorC.f;
            int i2 = 0;
            do {
                LayoutNode layoutNode = (LayoutNode) objArr[i2];
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = layoutNode.G;
                if ((layoutNodeLayoutDelegate2.l || layoutNodeLayoutDelegate2.m) && !layoutNodeLayoutDelegate2.e) {
                    layoutNode.W(false);
                }
                LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate2.p;
                if (lookaheadPassDelegate != null) {
                    lookaheadPassDelegate.j0();
                }
                i2++;
            } while (i2 < i);
        }

        public final void k0() {
            LayoutNode.UsageByParent usageByParent;
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            LayoutNode.X(layoutNodeLayoutDelegate.a, false, 3);
            LayoutNode layoutNode = layoutNodeLayoutDelegate.a;
            LayoutNode layoutNodeZ = layoutNode.z();
            if (layoutNodeZ == null || layoutNode.C != LayoutNode.UsageByParent.h) {
                return;
            }
            int iOrdinal = layoutNodeZ.G.c.ordinal();
            if (iOrdinal != 0) {
                usageByParent = iOrdinal != 2 ? layoutNodeZ.C : LayoutNode.UsageByParent.g;
            } else {
                usageByParent = LayoutNode.UsageByParent.f;
            }
            layoutNode.C = usageByParent;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final AlignmentLinesOwner m() {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate;
            LayoutNode layoutNodeZ = LayoutNodeLayoutDelegate.this.a.z();
            if (layoutNodeZ == null || (layoutNodeLayoutDelegate = layoutNodeZ.G) == null) {
                return null;
            }
            return layoutNodeLayoutDelegate.p;
        }

        public final void n0() {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate;
            LayoutNode.LayoutState layoutState;
            this.B = true;
            LayoutNode layoutNodeZ = LayoutNodeLayoutDelegate.this.a.z();
            if (!this.u) {
                h0();
                if (this.k && layoutNodeZ != null) {
                    layoutNodeZ.W(false);
                }
            }
            if (layoutNodeZ == null) {
                this.m = 0;
            } else if (!this.k && ((layoutState = (layoutNodeLayoutDelegate = layoutNodeZ.G).c) == LayoutNode.LayoutState.h || layoutState == LayoutNode.LayoutState.i)) {
                if (this.m != Integer.MAX_VALUE) {
                    j.m("Place was called on a node which was placed already");
                    return;
                } else {
                    int i = layoutNodeLayoutDelegate.j;
                    this.m = i;
                    layoutNodeLayoutDelegate.j = i + 1;
                }
            }
            C();
        }

        public final boolean o0(final long j) {
            final LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            LayoutNode layoutNode = layoutNodeLayoutDelegate.a;
            LayoutNode layoutNode2 = layoutNodeLayoutDelegate.a;
            if (layoutNode.O) {
                j.x("measure is called on a deactivated node");
                return false;
            }
            LayoutNode layoutNodeZ = layoutNode.z();
            layoutNode2.E = layoutNode2.E || (layoutNodeZ != null && layoutNodeZ.E);
            if (!layoutNode2.G.g) {
                Constraints constraints = this.r;
                if (constraints == null ? false : Constraints.c(constraints.a, j)) {
                    Owner owner = layoutNode2.p;
                    if (owner != null) {
                        owner.l(layoutNode2, true);
                    }
                    layoutNode2.c0();
                    return false;
                }
            }
            this.r = new Constraints(j);
            e0(j);
            this.v.f = false;
            K(LayoutNodeLayoutDelegate$LookaheadPassDelegate$remeasure$2.g);
            long jA = this.q ? this.h : IntSizeKt.a(Integer.MIN_VALUE, Integer.MIN_VALUE);
            this.q = true;
            LookaheadDelegate o = layoutNodeLayoutDelegate.a().getP();
            if (!(o != null)) {
                j.m("Lookahead result from lookaheadRemeasure cannot be null");
                return false;
            }
            layoutNodeLayoutDelegate.c = LayoutNode.LayoutState.g;
            layoutNodeLayoutDelegate.g = false;
            OwnerSnapshotObserver snapshotObserver = LayoutNodeKt.a(layoutNode2).getSnapshotObserver();
            Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$performLookaheadMeasure$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    LookaheadDelegate p = layoutNodeLayoutDelegate.a().getP();
                    p.getClass();
                    p.v(j);
                    return Unit.a;
                }
            };
            snapshotObserver.getClass();
            if (layoutNode2.j != null) {
                snapshotObserver.b(layoutNode2, snapshotObserver.b, function0);
            } else {
                snapshotObserver.b(layoutNode2, snapshotObserver.c, function0);
            }
            layoutNodeLayoutDelegate.h = true;
            layoutNodeLayoutDelegate.i = true;
            if (LayoutNodeLayoutDelegateKt.a(layoutNode2)) {
                layoutNodeLayoutDelegate.e = true;
                layoutNodeLayoutDelegate.f = true;
            } else {
                layoutNodeLayoutDelegate.d = true;
            }
            layoutNodeLayoutDelegate.c = LayoutNode.LayoutState.j;
            b0(IntSizeKt.a(o.f, o.g));
            return (((int) (jA >> 32)) == o.f && ((int) (4294967295L & jA)) == o.g) ? false : true;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final void requestLayout() {
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.a;
            LayoutNode$Companion$ErrorMeasurePolicy$1 layoutNode$Companion$ErrorMeasurePolicy$1 = LayoutNode.P;
            layoutNode.W(false);
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int s(int i) {
            k0();
            LookaheadDelegate o = LayoutNodeLayoutDelegate.this.a().getP();
            o.getClass();
            return o.s(i);
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int u(int i) {
            k0();
            LookaheadDelegate o = LayoutNodeLayoutDelegate.this.a().getP();
            o.getClass();
            return o.u(i);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0027  */
        @Override // androidx.compose.ui.layout.Measurable
        public final Placeable v(long j) {
            LayoutNode.UsageByParent usageByParent;
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            LayoutNode layoutNode = layoutNodeLayoutDelegate.a;
            LayoutNode layoutNode2 = layoutNodeLayoutDelegate.a;
            LayoutNode layoutNodeZ = layoutNode.z();
            if ((layoutNodeZ != null ? layoutNodeZ.G.c : null) == LayoutNode.LayoutState.g) {
                layoutNodeLayoutDelegate.b = false;
            } else {
                LayoutNode layoutNodeZ2 = layoutNode2.z();
                if ((layoutNodeZ2 != null ? layoutNodeZ2.G.c : null) == LayoutNode.LayoutState.i) {
                    layoutNodeLayoutDelegate.b = false;
                }
            }
            LayoutNode layoutNodeZ3 = layoutNode2.z();
            LayoutNode.UsageByParent usageByParent2 = LayoutNode.UsageByParent.h;
            if (layoutNodeZ3 != null) {
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = layoutNodeZ3.G;
                if (this.n != usageByParent2 && !layoutNode2.E) {
                    j.m("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
                    return null;
                }
                int iOrdinal = layoutNodeLayoutDelegate2.c.ordinal();
                if (iOrdinal == 0 || iOrdinal == 1) {
                    usageByParent = LayoutNode.UsageByParent.f;
                } else {
                    if (iOrdinal != 2 && iOrdinal != 3) {
                        yb.j(layoutNodeLayoutDelegate2.c, "Measurable could be only measured from the parent's measure or layout block. Parents state is ");
                        return null;
                    }
                    usageByParent = LayoutNode.UsageByParent.g;
                }
                this.n = usageByParent;
            } else {
                this.n = usageByParent2;
            }
            if (layoutNode2.C == usageByParent2) {
                layoutNode2.m();
            }
            o0(j);
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$MeasurePassDelegate;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/layout/Placeable;", "Landroidx/compose/ui/node/AlignmentLinesOwner;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class MeasurePassDelegate extends Placeable implements Measurable, AlignmentLinesOwner {
        public boolean A;
        public boolean B;
        public final Function0 C;
        public float D;
        public boolean E;
        public Function1 F;
        public long G;
        public float H;
        public final Function0 I;
        public boolean k;
        public boolean n;
        public boolean o;
        public boolean q;
        public long r;
        public Function1 s;
        public float t;
        public boolean u;
        public Object v;
        public boolean w;
        public boolean x;
        public final LayoutNodeAlignmentLines y;
        public final MutableVector z;
        public int l = Integer.MAX_VALUE;
        public int m = Integer.MAX_VALUE;
        public LayoutNode.UsageByParent p = LayoutNode.UsageByParent.h;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
        public /* synthetic */ class WhenMappings {
            static {
                int[] iArr = new int[LayoutNode.LayoutState.values().length];
                try {
                    iArr[0] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[2] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                int[] iArr2 = new int[LayoutNode.UsageByParent.values().length];
                try {
                    iArr2[0] = 1;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr2[1] = 2;
                } catch (NoSuchFieldError unused4) {
                }
            }
        }

        public MeasurePassDelegate() {
            long j = IntOffset.b;
            this.r = j;
            this.u = true;
            this.y = new LayoutNodeAlignmentLines(this);
            this.z = new MutableVector(new MeasurePassDelegate[16]);
            this.A = true;
            this.C = new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate$layoutChildrenBlock$1

                /* JADX INFO: renamed from: androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate$layoutChildrenBlock$1$1, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroidx/compose/ui/node/AlignmentLinesOwner;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                final class AnonymousClass1 extends Lambda implements Function1<AlignmentLinesOwner, Unit> {
                    public static final AnonymousClass1 g = new AnonymousClass1(1);

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        ((AlignmentLinesOwner) obj).g().d = false;
                        return Unit.a;
                    }
                }

                /* JADX INFO: renamed from: androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate$layoutChildrenBlock$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroidx/compose/ui/node/AlignmentLinesOwner;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                final class AnonymousClass2 extends Lambda implements Function1<AlignmentLinesOwner, Unit> {
                    public static final AnonymousClass2 g = new AnonymousClass2(1);

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        AlignmentLinesOwner alignmentLinesOwner = (AlignmentLinesOwner) obj;
                        alignmentLinesOwner.g().e = alignmentLinesOwner.g().d;
                        return Unit.a;
                    }
                }

                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate = this.g;
                    LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
                    int i = 0;
                    layoutNodeLayoutDelegate.k = 0;
                    MutableVector mutableVectorC = layoutNodeLayoutDelegate.a.C();
                    int i2 = mutableVectorC.h;
                    if (i2 > 0) {
                        Object[] objArr = mutableVectorC.f;
                        int i3 = 0;
                        do {
                            LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate2 = ((LayoutNode) objArr[i3]).G.o;
                            measurePassDelegate2.l = measurePassDelegate2.m;
                            measurePassDelegate2.m = Integer.MAX_VALUE;
                            measurePassDelegate2.x = false;
                            if (measurePassDelegate2.p == LayoutNode.UsageByParent.g) {
                                measurePassDelegate2.p = LayoutNode.UsageByParent.h;
                            }
                            i3++;
                        } while (i3 < i2);
                    }
                    measurePassDelegate.K(AnonymousClass1.g);
                    measurePassDelegate.i().k0().h();
                    LayoutNode layoutNode = layoutNodeLayoutDelegate.a;
                    MutableVector mutableVectorC2 = layoutNode.C();
                    int i4 = mutableVectorC2.h;
                    if (i4 > 0) {
                        Object[] objArr2 = mutableVectorC2.f;
                        do {
                            LayoutNode layoutNode2 = (LayoutNode) objArr2[i];
                            if (layoutNode2.G.o.l != layoutNode2.A()) {
                                layoutNode.R();
                                layoutNode.F();
                                if (layoutNode2.A() == Integer.MAX_VALUE) {
                                    layoutNode2.G.o.j0();
                                }
                            }
                            i++;
                        } while (i < i4);
                    }
                    measurePassDelegate.K(AnonymousClass2.g);
                    return Unit.a;
                }
            };
            this.G = j;
            this.I = new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate$placeOuterCoordinatorBlock$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Placeable.PlacementScope placementScope;
                    LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNodeLayoutDelegate;
                    NodeCoordinator nodeCoordinator = layoutNodeLayoutDelegate.a().p;
                    if (nodeCoordinator == null || (placementScope = nodeCoordinator.m) == null) {
                        placementScope = LayoutNodeKt.a(layoutNodeLayoutDelegate.a).getPlacementScope();
                    }
                    LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate = this;
                    Function1 function1 = measurePassDelegate.F;
                    if (function1 == null) {
                        NodeCoordinator nodeCoordinatorA = layoutNodeLayoutDelegate.a();
                        long j2 = measurePassDelegate.G;
                        float f = measurePassDelegate.H;
                        placementScope.getClass();
                        Placeable.PlacementScope.e(nodeCoordinatorA, j2, f);
                    } else {
                        NodeCoordinator nodeCoordinatorA2 = layoutNodeLayoutDelegate.a();
                        long j3 = measurePassDelegate.G;
                        float f2 = measurePassDelegate.H;
                        placementScope.getClass();
                        Placeable.PlacementScope.l(nodeCoordinatorA2, j3, f2, function1);
                    }
                    return Unit.a;
                }
            };
        }

        @Override // androidx.compose.ui.layout.Measured
        public final int A(AlignmentLine alignmentLine) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            LayoutNode layoutNode = layoutNodeLayoutDelegate.a;
            LayoutNode layoutNodeZ = layoutNode.z();
            LayoutNode.LayoutState layoutState = layoutNodeZ != null ? layoutNodeZ.G.c : null;
            LayoutNode.LayoutState layoutState2 = LayoutNode.LayoutState.f;
            LayoutNodeAlignmentLines layoutNodeAlignmentLines = this.y;
            if (layoutState == layoutState2) {
                layoutNodeAlignmentLines.c = true;
            } else {
                LayoutNode layoutNodeZ2 = layoutNode.z();
                if ((layoutNodeZ2 != null ? layoutNodeZ2.G.c : null) == LayoutNode.LayoutState.h) {
                    layoutNodeAlignmentLines.d = true;
                }
            }
            this.q = true;
            int iA = layoutNodeLayoutDelegate.a().A(alignmentLine);
            this.q = false;
            return iA;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final void C() {
            MutableVector mutableVectorC;
            int i;
            boolean zQ0;
            this.B = true;
            LayoutNodeAlignmentLines layoutNodeAlignmentLines = this.y;
            layoutNodeAlignmentLines.i();
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            LayoutNode layoutNode = layoutNodeLayoutDelegate.a;
            if (layoutNodeLayoutDelegate.e && (i = (mutableVectorC = layoutNode.C()).h) > 0) {
                Object[] objArr = mutableVectorC.f;
                int i2 = 0;
                do {
                    LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
                    LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = layoutNode2.G;
                    LayoutNodeLayoutDelegate layoutNodeLayoutDelegate3 = layoutNode2.G;
                    if (layoutNodeLayoutDelegate2.d && layoutNode2.x() == LayoutNode.UsageByParent.f) {
                        MeasurePassDelegate measurePassDelegate = layoutNodeLayoutDelegate3.o;
                        Constraints constraints = measurePassDelegate.n ? new Constraints(measurePassDelegate.i) : null;
                        if (constraints != null) {
                            if (layoutNode2.C == LayoutNode.UsageByParent.h) {
                                layoutNode2.m();
                            }
                            zQ0 = layoutNodeLayoutDelegate3.o.q0(constraints.a);
                        } else {
                            zQ0 = false;
                        }
                        if (zQ0) {
                            LayoutNode.Z(layoutNode, false, 3);
                        }
                    }
                    i2++;
                } while (i2 < i);
            }
            if (layoutNodeLayoutDelegate.f || (!this.q && !i().l && layoutNodeLayoutDelegate.e)) {
                layoutNodeLayoutDelegate.e = false;
                LayoutNode.LayoutState layoutState = layoutNodeLayoutDelegate.c;
                layoutNodeLayoutDelegate.c = LayoutNode.LayoutState.h;
                layoutNodeLayoutDelegate.d(false);
                OwnerSnapshotObserver snapshotObserver = LayoutNodeKt.a(layoutNode).getSnapshotObserver();
                snapshotObserver.getClass();
                snapshotObserver.b(layoutNode, snapshotObserver.e, this.C);
                layoutNodeLayoutDelegate.c = layoutState;
                if (i().l && layoutNodeLayoutDelegate.l) {
                    requestLayout();
                }
                layoutNodeLayoutDelegate.f = false;
            }
            if (layoutNodeAlignmentLines.d) {
                layoutNodeAlignmentLines.e = true;
            }
            if (layoutNodeAlignmentLines.b && layoutNodeAlignmentLines.f()) {
                layoutNodeAlignmentLines.h();
            }
            this.B = false;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        /* JADX INFO: renamed from: E, reason: from getter */
        public final boolean getW() {
            return this.w;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final void K(Function1 function1) {
            MutableVector mutableVectorC = LayoutNodeLayoutDelegate.this.a.C();
            int i = mutableVectorC.h;
            if (i > 0) {
                Object[] objArr = mutableVectorC.f;
                int i2 = 0;
                do {
                    function1.i(((LayoutNode) objArr[i2]).G.o);
                    i2++;
                } while (i2 < i);
            }
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final void M() {
            LayoutNode.Z(LayoutNodeLayoutDelegate.this.a, false, 3);
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int N(int i) {
            n0();
            return LayoutNodeLayoutDelegate.this.a().N(i);
        }

        @Override // androidx.compose.ui.layout.Placeable
        public final int O() {
            return LayoutNodeLayoutDelegate.this.a().O();
        }

        @Override // androidx.compose.ui.layout.Placeable
        public final int T() {
            return LayoutNodeLayoutDelegate.this.a().T();
        }

        @Override // androidx.compose.ui.layout.Placeable
        public final void X(long j, float f, Function1 function1) {
            Placeable.PlacementScope placementScope;
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            LayoutNode layoutNode = layoutNodeLayoutDelegate.a;
            this.x = true;
            if (!IntOffset.b(j, this.r)) {
                if (layoutNodeLayoutDelegate.m || layoutNodeLayoutDelegate.l) {
                    layoutNodeLayoutDelegate.e = true;
                }
                k0();
            }
            if (LayoutNodeLayoutDelegateKt.a(layoutNode)) {
                NodeCoordinator nodeCoordinator = layoutNodeLayoutDelegate.a().p;
                if (nodeCoordinator == null || (placementScope = nodeCoordinator.m) == null) {
                    placementScope = LayoutNodeKt.a(layoutNode).getPlacementScope();
                }
                LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate.p;
                lookaheadPassDelegate.getClass();
                LayoutNode layoutNodeZ = layoutNode.z();
                if (layoutNodeZ != null) {
                    layoutNodeZ.G.j = 0;
                }
                lookaheadPassDelegate.m = Integer.MAX_VALUE;
                Placeable.PlacementScope.d(placementScope, lookaheadPassDelegate, (int) (j >> 32), (int) (4294967295L & j));
            }
            LookaheadPassDelegate lookaheadPassDelegate2 = layoutNodeLayoutDelegate.p;
            if (lookaheadPassDelegate2 == null || lookaheadPassDelegate2.p) {
                p0(j, f, function1);
            } else {
                j.x("Error: Placement happened before lookahead.");
            }
        }

        @Override // androidx.compose.ui.layout.Measured, androidx.compose.ui.layout.IntrinsicMeasurable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final Object getV() {
            return this.v;
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int c(int i) {
            n0();
            return LayoutNodeLayoutDelegate.this.a().c(i);
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final AlignmentLines g() {
            return this.y;
        }

        public final List h0() {
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.a;
            layoutNode.e0();
            boolean z = this.A;
            MutableVector mutableVector = this.z;
            if (!z) {
                return mutableVector.g();
            }
            MutableVector mutableVectorC = layoutNode.C();
            int i = mutableVectorC.h;
            if (i > 0) {
                Object[] objArr = mutableVectorC.f;
                int i2 = 0;
                do {
                    LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
                    if (mutableVector.h <= i2) {
                        mutableVector.c(layoutNode2.G.o);
                    } else {
                        mutableVector.r(i2, layoutNode2.G.o);
                    }
                    i2++;
                } while (i2 < i);
            }
            mutableVector.q(layoutNode.u().size(), mutableVector.h);
            this.A = false;
            return mutableVector.g();
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final InnerNodeCoordinator i() {
            return LayoutNodeLayoutDelegate.this.a.F.b;
        }

        public final void i0() {
            boolean z = this.w;
            this.w = true;
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.a;
            if (!z) {
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.G;
                if (layoutNodeLayoutDelegate.d) {
                    LayoutNode.Z(layoutNode, true, 2);
                } else if (layoutNodeLayoutDelegate.g) {
                    LayoutNode.X(layoutNode, true, 2);
                }
            }
            NodeChain nodeChain = layoutNode.F;
            NodeCoordinator nodeCoordinator = nodeChain.b.o;
            for (NodeCoordinator nodeCoordinator2 = nodeChain.c; !Intrinsics.a(nodeCoordinator2, nodeCoordinator) && nodeCoordinator2 != null; nodeCoordinator2 = nodeCoordinator2.o) {
                if (nodeCoordinator2.E) {
                    nodeCoordinator2.n1();
                }
            }
            MutableVector mutableVectorC = layoutNode.C();
            int i = mutableVectorC.h;
            if (i > 0) {
                Object[] objArr = mutableVectorC.f;
                int i2 = 0;
                do {
                    LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
                    if (layoutNode2.A() != Integer.MAX_VALUE) {
                        layoutNode2.G.o.i0();
                        LayoutNode.a0(layoutNode2);
                    }
                    i2++;
                } while (i2 < i);
            }
        }

        public final void j0() {
            if (this.w) {
                int i = 0;
                this.w = false;
                MutableVector mutableVectorC = LayoutNodeLayoutDelegate.this.a.C();
                int i2 = mutableVectorC.h;
                if (i2 > 0) {
                    Object[] objArr = mutableVectorC.f;
                    do {
                        ((LayoutNode) objArr[i]).G.o.j0();
                        i++;
                    } while (i < i2);
                }
            }
        }

        public final void k0() {
            MutableVector mutableVectorC;
            int i;
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            if (layoutNodeLayoutDelegate.n <= 0 || (i = (mutableVectorC = layoutNodeLayoutDelegate.a.C()).h) <= 0) {
                return;
            }
            Object[] objArr = mutableVectorC.f;
            int i2 = 0;
            do {
                LayoutNode layoutNode = (LayoutNode) objArr[i2];
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = layoutNode.G;
                if ((layoutNodeLayoutDelegate2.l || layoutNodeLayoutDelegate2.m) && !layoutNodeLayoutDelegate2.e) {
                    layoutNode.Y(false);
                }
                layoutNodeLayoutDelegate2.o.k0();
                i2++;
            } while (i2 < i);
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final AlignmentLinesOwner m() {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate;
            LayoutNode layoutNodeZ = LayoutNodeLayoutDelegate.this.a.z();
            if (layoutNodeZ == null || (layoutNodeLayoutDelegate = layoutNodeZ.G) == null) {
                return null;
            }
            return layoutNodeLayoutDelegate.o;
        }

        public final void n0() {
            LayoutNode.UsageByParent usageByParent;
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.a;
            LayoutNode.Z(layoutNode, false, 3);
            LayoutNode layoutNodeZ = layoutNode.z();
            if (layoutNodeZ == null || layoutNode.C != LayoutNode.UsageByParent.h) {
                return;
            }
            int iOrdinal = layoutNodeZ.G.c.ordinal();
            if (iOrdinal != 0) {
                usageByParent = iOrdinal != 2 ? layoutNodeZ.C : LayoutNode.UsageByParent.g;
            } else {
                usageByParent = LayoutNode.UsageByParent.f;
            }
            layoutNode.C = usageByParent;
        }

        public final void o0() {
            this.E = true;
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.a;
            LayoutNode layoutNodeZ = layoutNode.z();
            float f = i().z;
            NodeChain nodeChain = layoutNode.F;
            NodeCoordinator nodeCoordinator = nodeChain.c;
            InnerNodeCoordinator innerNodeCoordinator = nodeChain.b;
            while (nodeCoordinator != innerNodeCoordinator) {
                nodeCoordinator.getClass();
                LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = (LayoutModifierNodeCoordinator) nodeCoordinator;
                f += layoutModifierNodeCoordinator.z;
                nodeCoordinator = layoutModifierNodeCoordinator.o;
            }
            if (f != this.D) {
                this.D = f;
                if (layoutNodeZ != null) {
                    layoutNodeZ.R();
                }
                if (layoutNodeZ != null) {
                    layoutNodeZ.F();
                }
            }
            if (!this.w) {
                if (layoutNodeZ != null) {
                    layoutNodeZ.F();
                }
                i0();
                if (this.k && layoutNodeZ != null) {
                    layoutNodeZ.Y(false);
                }
            }
            if (layoutNodeZ == null) {
                this.m = 0;
            } else if (!this.k) {
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNodeZ.G;
                if (layoutNodeLayoutDelegate.c == LayoutNode.LayoutState.h) {
                    if (this.m != Integer.MAX_VALUE) {
                        j.m("Place was called on a node which was placed already");
                        return;
                    } else {
                        int i = layoutNodeLayoutDelegate.k;
                        this.m = i;
                        layoutNodeLayoutDelegate.k = i + 1;
                    }
                }
            }
            C();
        }

        public final void p0(long j, float f, Function1 function1) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            LayoutNode layoutNode = layoutNodeLayoutDelegate.a;
            if (layoutNode.O) {
                j.x("place is called on a deactivated node");
                return;
            }
            layoutNodeLayoutDelegate.c = LayoutNode.LayoutState.h;
            this.r = j;
            this.t = f;
            this.s = function1;
            this.o = true;
            this.E = false;
            Owner ownerA = LayoutNodeKt.a(layoutNode);
            if (layoutNodeLayoutDelegate.e || !this.w) {
                this.y.g = false;
                layoutNodeLayoutDelegate.c(false);
                this.F = function1;
                this.G = j;
                this.H = f;
                OwnerSnapshotObserver snapshotObserver = ownerA.getSnapshotObserver();
                snapshotObserver.getClass();
                snapshotObserver.b(layoutNode, snapshotObserver.f, this.I);
                this.F = null;
            } else {
                NodeCoordinator nodeCoordinatorA = layoutNodeLayoutDelegate.a();
                long j2 = nodeCoordinatorA.j;
                int i = IntOffset.c;
                nodeCoordinatorA.B1(IntOffsetKt.a(((int) (j >> 32)) + ((int) (j2 >> 32)), ((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L))), f, function1);
                o0();
            }
            layoutNodeLayoutDelegate.c = LayoutNode.LayoutState.j;
        }

        public final boolean q0(long j) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            LayoutNode layoutNode = layoutNodeLayoutDelegate.a;
            if (layoutNode.O) {
                j.x("measure is called on a deactivated node");
                return false;
            }
            Owner ownerA = LayoutNodeKt.a(layoutNode);
            LayoutNode layoutNodeZ = layoutNode.z();
            layoutNode.E = layoutNode.E || (layoutNodeZ != null && layoutNodeZ.E);
            if (!layoutNode.G.d && Constraints.c(this.i, j)) {
                ownerA.l(layoutNode, false);
                layoutNode.c0();
                return false;
            }
            this.y.f = false;
            K(LayoutNodeLayoutDelegate$MeasurePassDelegate$remeasure$2.g);
            this.n = true;
            long j2 = layoutNodeLayoutDelegate.a().h;
            e0(j);
            LayoutNode.LayoutState layoutState = layoutNodeLayoutDelegate.c;
            LayoutNode.LayoutState layoutState2 = LayoutNode.LayoutState.j;
            if (layoutState != layoutState2) {
                j.m("layout state is not idle before measure starts");
                return false;
            }
            LayoutNode.LayoutState layoutState3 = LayoutNode.LayoutState.f;
            layoutNodeLayoutDelegate.c = layoutState3;
            layoutNodeLayoutDelegate.d = false;
            layoutNodeLayoutDelegate.q = j;
            OwnerSnapshotObserver snapshotObserver = LayoutNodeKt.a(layoutNode).getSnapshotObserver();
            Function0 function0 = layoutNodeLayoutDelegate.r;
            snapshotObserver.getClass();
            snapshotObserver.b(layoutNode, snapshotObserver.c, function0);
            if (layoutNodeLayoutDelegate.c == layoutState3) {
                layoutNodeLayoutDelegate.e = true;
                layoutNodeLayoutDelegate.f = true;
                layoutNodeLayoutDelegate.c = layoutState2;
            }
            boolean z = (IntSize.a(layoutNodeLayoutDelegate.a().h, j2) && layoutNodeLayoutDelegate.a().f == this.f && layoutNodeLayoutDelegate.a().g == this.g) ? false : true;
            b0(IntSizeKt.a(layoutNodeLayoutDelegate.a().f, layoutNodeLayoutDelegate.a().g));
            return z;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final void requestLayout() {
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.a;
            LayoutNode$Companion$ErrorMeasurePolicy$1 layoutNode$Companion$ErrorMeasurePolicy$1 = LayoutNode.P;
            layoutNode.Y(false);
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int s(int i) {
            n0();
            return LayoutNodeLayoutDelegate.this.a().s(i);
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int u(int i) {
            n0();
            return LayoutNodeLayoutDelegate.this.a().u(i);
        }

        @Override // androidx.compose.ui.layout.Measurable
        public final Placeable v(long j) {
            LayoutNode.UsageByParent usageByParent;
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            LayoutNode layoutNode = layoutNodeLayoutDelegate.a;
            LayoutNode.UsageByParent usageByParent2 = layoutNode.C;
            LayoutNode.UsageByParent usageByParent3 = LayoutNode.UsageByParent.h;
            if (usageByParent2 == usageByParent3) {
                layoutNode.m();
            }
            if (LayoutNodeLayoutDelegateKt.a(layoutNode)) {
                LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate.p;
                lookaheadPassDelegate.getClass();
                lookaheadPassDelegate.n = usageByParent3;
                lookaheadPassDelegate.v(j);
            }
            LayoutNode layoutNodeZ = layoutNode.z();
            if (layoutNodeZ != null) {
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = layoutNodeZ.G;
                if (this.p != usageByParent3 && !layoutNode.E) {
                    j.m("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
                    return null;
                }
                int iOrdinal = layoutNodeLayoutDelegate2.c.ordinal();
                if (iOrdinal == 0) {
                    usageByParent = LayoutNode.UsageByParent.f;
                } else {
                    if (iOrdinal != 2) {
                        yb.j(layoutNodeLayoutDelegate2.c, "Measurable could be only measured from the parent's measure or layout block. Parents state is ");
                        return null;
                    }
                    usageByParent = LayoutNode.UsageByParent.g;
                }
                this.p = usageByParent;
            } else {
                this.p = usageByParent3;
            }
            q0(j);
            return this;
        }
    }

    public LayoutNodeLayoutDelegate(LayoutNode layoutNode) {
        this.a = layoutNode;
    }

    public final NodeCoordinator a() {
        return this.a.F.c;
    }

    public final void b(int i) {
        int i2 = this.n;
        this.n = i;
        if ((i2 == 0) != (i == 0)) {
            LayoutNode layoutNodeZ = this.a.z();
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNodeZ != null ? layoutNodeZ.G : null;
            if (layoutNodeLayoutDelegate != null) {
                int i3 = layoutNodeLayoutDelegate.n;
                if (i == 0) {
                    layoutNodeLayoutDelegate.b(i3 - 1);
                } else {
                    layoutNodeLayoutDelegate.b(i3 + 1);
                }
            }
        }
    }

    public final void c(boolean z) {
        if (this.m != z) {
            this.m = z;
            if (z && !this.l) {
                b(this.n + 1);
            } else {
                if (z || this.l) {
                    return;
                }
                b(this.n - 1);
            }
        }
    }

    public final void d(boolean z) {
        if (this.l != z) {
            this.l = z;
            if (z && !this.m) {
                b(this.n + 1);
            } else {
                if (z || this.m) {
                    return;
                }
                b(this.n - 1);
            }
        }
    }

    public final void e() {
        MeasurePassDelegate measurePassDelegate = this.o;
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
        Object obj = measurePassDelegate.v;
        LayoutNode layoutNode = this.a;
        if ((obj != null || layoutNodeLayoutDelegate.a().getV() != null) && measurePassDelegate.u) {
            measurePassDelegate.u = false;
            measurePassDelegate.v = layoutNodeLayoutDelegate.a().getV();
            LayoutNode layoutNodeZ = layoutNode.z();
            if (layoutNodeZ != null) {
                LayoutNode.Z(layoutNodeZ, false, 3);
            }
        }
        LookaheadPassDelegate lookaheadPassDelegate = this.p;
        if (lookaheadPassDelegate != null) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = LayoutNodeLayoutDelegate.this;
            if (lookaheadPassDelegate.A == null) {
                LookaheadDelegate o = layoutNodeLayoutDelegate2.a().getP();
                o.getClass();
                if (o.n.getV() == null) {
                    return;
                }
            }
            if (lookaheadPassDelegate.z) {
                lookaheadPassDelegate.z = false;
                LookaheadDelegate o2 = layoutNodeLayoutDelegate2.a().getP();
                o2.getClass();
                lookaheadPassDelegate.A = o2.n.getV();
                if (LayoutNodeLayoutDelegateKt.a(layoutNode)) {
                    LayoutNode layoutNodeZ2 = layoutNode.z();
                    if (layoutNodeZ2 != null) {
                        LayoutNode.Z(layoutNodeZ2, false, 3);
                        return;
                    }
                    return;
                }
                LayoutNode layoutNodeZ3 = layoutNode.z();
                if (layoutNodeZ3 != null) {
                    LayoutNode.X(layoutNodeZ3, false, 3);
                }
            }
        }
    }
}
