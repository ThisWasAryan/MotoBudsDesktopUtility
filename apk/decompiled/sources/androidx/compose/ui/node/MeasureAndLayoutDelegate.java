package androidx.compose.ui.node;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import defpackage.j;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/node/MeasureAndLayoutDelegate;", "", "PostponedRequest", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MeasureAndLayoutDelegate {
    public final LayoutNode a;
    public boolean c;
    public Constraints h;
    public final DepthSortedSetsForDifferentPasses b = new DepthSortedSetsForDifferentPasses();
    public final OnPositionedDispatcher d = new OnPositionedDispatcher();
    public final MutableVector e = new MutableVector(new Owner.OnLayoutCompletedListener[16]);
    public final long f = 1;
    public final MutableVector g = new MutableVector(new PostponedRequest[16]);

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/node/MeasureAndLayoutDelegate$PostponedRequest;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class PostponedRequest {
        public final LayoutNode a;
        public final boolean b;
        public final boolean c;

        public PostponedRequest(LayoutNode layoutNode, boolean z, boolean z2) {
            this.a = layoutNode;
            this.b = z;
            this.c = z2;
        }
    }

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
                iArr[3] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[2] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[4] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public MeasureAndLayoutDelegate(LayoutNode layoutNode) {
        this.a = layoutNode;
    }

    public static boolean f(LayoutNode layoutNode) {
        return layoutNode.x() == LayoutNode.UsageByParent.f || layoutNode.G.o.y.f();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0021  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(boolean z) {
        LayoutNode[] layoutNodeArr;
        OnPositionedDispatcher onPositionedDispatcher = this.d;
        if (z) {
            MutableVector mutableVector = onPositionedDispatcher.a;
            mutableVector.h();
            LayoutNode layoutNode = this.a;
            mutableVector.c(layoutNode);
            layoutNode.N = true;
        }
        MutableVector mutableVector2 = onPositionedDispatcher.a;
        mutableVector2.s(OnPositionedDispatcher.Companion.DepthComparator.f);
        int i = mutableVector2.h;
        LayoutNode[] layoutNodeArr2 = onPositionedDispatcher.b;
        if (layoutNodeArr2 != null) {
            int length = layoutNodeArr2.length;
            layoutNodeArr = layoutNodeArr2;
            if (length < i) {
                layoutNodeArr = new LayoutNode[Math.max(16, i)];
            }
        } else {
            layoutNodeArr = new LayoutNode[Math.max(16, i)];
        }
        onPositionedDispatcher.b = null;
        for (int i2 = 0; i2 < i; i2++) {
            layoutNodeArr[i2] = mutableVector2.f[i2];
        }
        mutableVector2.h();
        for (int i3 = i - 1; -1 < i3; i3--) {
            LayoutNode layoutNode2 = layoutNodeArr[i3];
            layoutNode2.getClass();
            if (layoutNode2.N) {
                OnPositionedDispatcher.a(layoutNode2);
            }
        }
        onPositionedDispatcher.b = layoutNodeArr;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final boolean b(LayoutNode layoutNode, Constraints constraints) {
        boolean zO0;
        LayoutNode layoutNode2 = layoutNode.j;
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.G;
        if (layoutNode2 == null) {
            return false;
        }
        if (constraints == null) {
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate.p;
            Constraints constraints2 = lookaheadPassDelegate != null ? lookaheadPassDelegate.r : null;
            if (constraints2 == null || layoutNode2 == null) {
                zO0 = false;
            } else {
                lookaheadPassDelegate.getClass();
                zO0 = lookaheadPassDelegate.o0(constraints2.a);
            }
        } else if (layoutNode2 != null) {
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate2 = layoutNodeLayoutDelegate.p;
            lookaheadPassDelegate2.getClass();
            zO0 = lookaheadPassDelegate2.o0(constraints.a);
        } else {
            zO0 = false;
        }
        LayoutNode layoutNodeZ = layoutNode.z();
        if (zO0 && layoutNodeZ != null) {
            if (layoutNodeZ.j == null) {
                p(layoutNodeZ, false);
                return zO0;
            }
            if (layoutNode.y() == LayoutNode.UsageByParent.f) {
                n(layoutNodeZ, false);
                return zO0;
            }
            if (layoutNode.y() == LayoutNode.UsageByParent.g) {
                m(layoutNodeZ, false);
            }
        }
        return zO0;
    }

    public final boolean c(LayoutNode layoutNode, Constraints constraints) {
        boolean zS;
        if (constraints != null) {
            if (layoutNode.C == LayoutNode.UsageByParent.h) {
                layoutNode.m();
            }
            zS = layoutNode.G.o.q0(constraints.a);
        } else {
            zS = LayoutNode.S(layoutNode);
        }
        LayoutNode layoutNodeZ = layoutNode.z();
        if (zS && layoutNodeZ != null) {
            if (layoutNode.x() == LayoutNode.UsageByParent.f) {
                p(layoutNodeZ, false);
                return zS;
            }
            if (layoutNode.x() == LayoutNode.UsageByParent.g) {
                o(layoutNodeZ, false);
            }
        }
        return zS;
    }

    public final void d(LayoutNode layoutNode, boolean z) {
        DepthSortedSetsForDifferentPasses depthSortedSetsForDifferentPasses = this.b;
        if ((z ? depthSortedSetsForDifferentPasses.a : depthSortedSetsForDifferentPasses.b).b.isEmpty()) {
            return;
        }
        if (!this.c) {
            j.m("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
            return;
        }
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.G;
        if (z ? layoutNodeLayoutDelegate.g : layoutNodeLayoutDelegate.d) {
            j.x("node not yet measured");
        } else {
            e(layoutNode, z);
        }
    }

    public final void e(LayoutNode layoutNode, boolean z) {
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate;
        LookaheadAlignmentLines lookaheadAlignmentLines;
        MutableVector mutableVectorC = layoutNode.C();
        int i = mutableVectorC.h;
        DepthSortedSetsForDifferentPasses depthSortedSetsForDifferentPasses = this.b;
        if (i > 0) {
            Object[] objArr = mutableVectorC.f;
            int i2 = 0;
            do {
                LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
                if ((!z && f(layoutNode2)) || (z && (layoutNode2.y() == LayoutNode.UsageByParent.f || ((lookaheadPassDelegate = layoutNode2.G.p) != null && (lookaheadAlignmentLines = lookaheadPassDelegate.v) != null && lookaheadAlignmentLines.f())))) {
                    boolean zA = LayoutNodeLayoutDelegateKt.a(layoutNode2);
                    LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode2.G;
                    if (zA && !z) {
                        if (layoutNodeLayoutDelegate.g && depthSortedSetsForDifferentPasses.b(layoutNode2, true)) {
                            j(layoutNode2, true, false);
                        } else {
                            d(layoutNode2, true);
                        }
                    }
                    if ((z ? layoutNodeLayoutDelegate.g : layoutNodeLayoutDelegate.d) && depthSortedSetsForDifferentPasses.b(layoutNode2, z)) {
                        j(layoutNode2, z, false);
                    }
                    if (!(z ? layoutNodeLayoutDelegate.g : layoutNodeLayoutDelegate.d)) {
                        e(layoutNode2, z);
                    }
                }
                i2++;
            } while (i2 < i);
        }
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = layoutNode.G;
        if ((z ? layoutNodeLayoutDelegate2.g : layoutNodeLayoutDelegate2.d) && depthSortedSetsForDifferentPasses.b(layoutNode, z)) {
            j(layoutNode, z, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean g(Function0 function0) {
        boolean z;
        LayoutNode layoutNode;
        DepthSortedSetsForDifferentPasses depthSortedSetsForDifferentPasses = this.b;
        LayoutNode layoutNode2 = this.a;
        int i = 0;
        if (!layoutNode2.K()) {
            j.x("performMeasureAndLayout called with unattached root");
            return false;
        }
        if (!layoutNode2.L()) {
            j.x("performMeasureAndLayout called with unplaced root");
            return false;
        }
        if (this.c) {
            j.x("performMeasureAndLayout called during measure layout");
            return false;
        }
        if (this.h != null) {
            this.c = true;
            try {
                if (depthSortedSetsForDifferentPasses.c()) {
                    z = false;
                    while (true) {
                        boolean zC = depthSortedSetsForDifferentPasses.c();
                        DepthSortedSet depthSortedSet = depthSortedSetsForDifferentPasses.a;
                        if (!zC) {
                            break;
                        }
                        boolean zIsEmpty = depthSortedSet.b.isEmpty();
                        boolean z2 = !zIsEmpty;
                        if (zIsEmpty) {
                            DepthSortedSet depthSortedSet2 = depthSortedSetsForDifferentPasses.b;
                            LayoutNode layoutNode3 = (LayoutNode) depthSortedSet2.b.first();
                            depthSortedSet2.b(layoutNode3);
                            layoutNode = layoutNode3;
                        } else {
                            layoutNode = (LayoutNode) depthSortedSet.b.first();
                            depthSortedSet.b(layoutNode);
                        }
                        boolean zJ = j(layoutNode, z2, true);
                        if (layoutNode == layoutNode2 && zJ) {
                            z = true;
                        }
                    }
                    if (function0 != null) {
                        function0.invoke();
                    }
                } else {
                    z = false;
                }
                this.c = false;
            } catch (Throwable th) {
                this.c = false;
                throw th;
            }
        } else {
            z = false;
        }
        MutableVector mutableVector = this.e;
        int i2 = mutableVector.h;
        if (i2 > 0) {
            Object[] objArr = mutableVector.f;
            do {
                ((Owner.OnLayoutCompletedListener) objArr[i]).b();
                i++;
            } while (i < i2);
        }
        mutableVector.h();
        return z;
    }

    public final void h(LayoutNode layoutNode, long j) {
        boolean z = layoutNode.O;
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.G;
        if (z) {
            return;
        }
        LayoutNode layoutNode2 = this.a;
        if (layoutNode == layoutNode2) {
            j.x("measureAndLayout called on root");
            return;
        }
        if (!layoutNode2.K()) {
            j.x("performMeasureAndLayout called with unattached root");
            return;
        }
        if (!layoutNode2.L()) {
            j.x("performMeasureAndLayout called with unplaced root");
            return;
        }
        if (this.c) {
            j.x("performMeasureAndLayout called during measure layout");
            return;
        }
        int i = 0;
        if (this.h != null) {
            this.c = true;
            try {
                DepthSortedSetsForDifferentPasses depthSortedSetsForDifferentPasses = this.b;
                depthSortedSetsForDifferentPasses.a.b(layoutNode);
                depthSortedSetsForDifferentPasses.b.b(layoutNode);
                boolean zB = b(layoutNode, new Constraints(j));
                c(layoutNode, new Constraints(j));
                if (zB || layoutNodeLayoutDelegate.h) {
                    if (Intrinsics.a(layoutNode.M(), Boolean.TRUE)) {
                        layoutNode.N();
                    }
                }
                if (layoutNodeLayoutDelegate.e && layoutNode.L()) {
                    layoutNode.V();
                    this.d.a.c(layoutNode);
                    layoutNode.N = true;
                }
                this.c = false;
            } catch (Throwable th) {
                this.c = false;
                throw th;
            }
        }
        MutableVector mutableVector = this.e;
        int i2 = mutableVector.h;
        if (i2 > 0) {
            Object[] objArr = mutableVector.f;
            do {
                ((Owner.OnLayoutCompletedListener) objArr[i]).b();
                i++;
            } while (i < i2);
        }
        mutableVector.h();
    }

    public final void i() {
        DepthSortedSetsForDifferentPasses depthSortedSetsForDifferentPasses = this.b;
        if (depthSortedSetsForDifferentPasses.c()) {
            LayoutNode layoutNode = this.a;
            if (!layoutNode.K()) {
                j.x("performMeasureAndLayout called with unattached root");
                return;
            }
            if (!layoutNode.L()) {
                j.x("performMeasureAndLayout called with unplaced root");
                return;
            }
            if (this.c) {
                j.x("performMeasureAndLayout called during measure layout");
                return;
            }
            if (this.h != null) {
                this.c = true;
                try {
                    if (!depthSortedSetsForDifferentPasses.a.b.isEmpty()) {
                        if (layoutNode.j != null) {
                            l(layoutNode, true);
                        } else {
                            k(layoutNode);
                        }
                    }
                    l(layoutNode, false);
                } finally {
                    this.c = false;
                }
            }
        }
    }

    public final boolean j(LayoutNode layoutNode, boolean z, boolean z2) {
        Constraints constraints;
        boolean zB;
        boolean zC;
        Placeable.PlacementScope placementScope;
        InnerNodeCoordinator innerNodeCoordinator;
        LayoutNode layoutNodeZ;
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate;
        LookaheadAlignmentLines lookaheadAlignmentLines;
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate2;
        LookaheadAlignmentLines lookaheadAlignmentLines2;
        boolean z3 = layoutNode.O;
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.G;
        int i = 0;
        if (z3 || (!layoutNode.L() && !layoutNodeLayoutDelegate.o.x && ((!layoutNodeLayoutDelegate.d || !f(layoutNode)) && !Intrinsics.a(layoutNode.M(), Boolean.TRUE) && ((!layoutNodeLayoutDelegate.g || (layoutNode.y() != LayoutNode.UsageByParent.f && ((lookaheadPassDelegate2 = layoutNodeLayoutDelegate.p) == null || (lookaheadAlignmentLines2 = lookaheadPassDelegate2.v) == null || !lookaheadAlignmentLines2.f()))) && !layoutNodeLayoutDelegate.o.y.f() && ((lookaheadPassDelegate = layoutNodeLayoutDelegate.p) == null || (lookaheadAlignmentLines = lookaheadPassDelegate.v) == null || !lookaheadAlignmentLines.f()))))) {
            return false;
        }
        boolean z4 = layoutNodeLayoutDelegate.g;
        LayoutNode layoutNode2 = this.a;
        if (z4 || layoutNodeLayoutDelegate.d) {
            if (layoutNode == layoutNode2) {
                constraints = this.h;
                constraints.getClass();
            } else {
                constraints = null;
            }
            zB = (layoutNodeLayoutDelegate.g && z) ? b(layoutNode, constraints) : false;
            zC = c(layoutNode, constraints);
        } else {
            zC = false;
            zB = false;
        }
        if (z2) {
            if ((zB || layoutNodeLayoutDelegate.h) && Intrinsics.a(layoutNode.M(), Boolean.TRUE) && z) {
                layoutNode.N();
            }
            if (layoutNodeLayoutDelegate.e && (layoutNode == layoutNode2 || ((layoutNodeZ = layoutNode.z()) != null && layoutNodeZ.L() && layoutNodeLayoutDelegate.o.x))) {
                if (layoutNode == layoutNode2) {
                    if (layoutNode.C == LayoutNode.UsageByParent.h) {
                        layoutNode.n();
                    }
                    LayoutNode layoutNodeZ2 = layoutNode.z();
                    if (layoutNodeZ2 == null || (innerNodeCoordinator = layoutNodeZ2.F.b) == null || (placementScope = innerNodeCoordinator.m) == null) {
                        placementScope = LayoutNodeKt.a(layoutNode).getPlacementScope();
                    }
                    Placeable.PlacementScope.g(placementScope, layoutNodeLayoutDelegate.o, 0, 0);
                } else {
                    layoutNode.V();
                }
                this.d.a.c(layoutNode);
                layoutNode.N = true;
            }
        }
        MutableVector mutableVector = this.g;
        if (mutableVector.n()) {
            int i2 = mutableVector.h;
            if (i2 > 0) {
                Object[] objArr = mutableVector.f;
                do {
                    PostponedRequest postponedRequest = (PostponedRequest) objArr[i];
                    LayoutNode layoutNode3 = postponedRequest.a;
                    boolean z5 = postponedRequest.c;
                    if (layoutNode3.K()) {
                        boolean z6 = postponedRequest.b;
                        LayoutNode layoutNode4 = postponedRequest.a;
                        if (z6) {
                            n(layoutNode4, z5);
                        } else {
                            p(layoutNode4, z5);
                        }
                    }
                    i++;
                } while (i < i2);
            }
            mutableVector.h();
        }
        return zC;
    }

    public final void k(LayoutNode layoutNode) {
        MutableVector mutableVectorC = layoutNode.C();
        int i = mutableVectorC.h;
        if (i > 0) {
            Object[] objArr = mutableVectorC.f;
            int i2 = 0;
            do {
                LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
                if (f(layoutNode2)) {
                    if (LayoutNodeLayoutDelegateKt.a(layoutNode2)) {
                        l(layoutNode2, true);
                    } else {
                        k(layoutNode2);
                    }
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final void l(LayoutNode layoutNode, boolean z) {
        Constraints constraints;
        if (layoutNode == this.a) {
            constraints = this.h;
            constraints.getClass();
        } else {
            constraints = null;
        }
        if (z) {
            b(layoutNode, constraints);
        } else {
            c(layoutNode, constraints);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001c  */
    /* JADX WARN: Code duplicated, block: B:16:0x0020  */
    /* JADX WARN: Code duplicated, block: B:18:0x0024 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:23:0x0034  */
    /* JADX WARN: Code duplicated, block: B:25:0x0046 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0062 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:47:0x007b A[RETURN] */
    public final boolean m(LayoutNode layoutNode, boolean z) {
        boolean zA;
        DepthSortedSetsForDifferentPasses depthSortedSetsForDifferentPasses;
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.G;
        int iOrdinal = layoutNodeLayoutDelegate.c.ordinal();
        if (iOrdinal == 0) {
            if ((layoutNodeLayoutDelegate.g && !layoutNodeLayoutDelegate.h) || z) {
                layoutNodeLayoutDelegate.h = true;
                layoutNodeLayoutDelegate.i = true;
                layoutNodeLayoutDelegate.e = true;
                layoutNodeLayoutDelegate.f = true;
                if (!layoutNode.O) {
                    LayoutNode layoutNodeZ = layoutNode.z();
                    zA = Intrinsics.a(layoutNode.M(), Boolean.TRUE);
                    depthSortedSetsForDifferentPasses = this.b;
                    if (!zA && ((layoutNodeZ == null || !layoutNodeZ.G.g) && (layoutNodeZ == null || !layoutNodeZ.G.h))) {
                        depthSortedSetsForDifferentPasses.a(layoutNode, true);
                    } else if (layoutNode.L() && ((layoutNodeZ == null || !layoutNodeZ.G.e) && (layoutNodeZ == null || !layoutNodeZ.G.d))) {
                        depthSortedSetsForDifferentPasses.a(layoutNode, false);
                    }
                    if (!this.c) {
                        return true;
                    }
                }
            }
        } else if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                if (layoutNodeLayoutDelegate.g) {
                    layoutNodeLayoutDelegate.h = true;
                    layoutNodeLayoutDelegate.i = true;
                    layoutNodeLayoutDelegate.e = true;
                    layoutNodeLayoutDelegate.f = true;
                    if (!layoutNode.O) {
                        LayoutNode layoutNodeZ2 = layoutNode.z();
                        zA = Intrinsics.a(layoutNode.M(), Boolean.TRUE);
                        depthSortedSetsForDifferentPasses = this.b;
                        if (!zA) {
                            if (layoutNode.L()) {
                                depthSortedSetsForDifferentPasses.a(layoutNode, false);
                            }
                        } else if (layoutNode.L()) {
                            depthSortedSetsForDifferentPasses.a(layoutNode, false);
                        }
                        if (!this.c) {
                            return true;
                        }
                    }
                } else {
                    layoutNodeLayoutDelegate.h = true;
                    layoutNodeLayoutDelegate.i = true;
                    layoutNodeLayoutDelegate.e = true;
                    layoutNodeLayoutDelegate.f = true;
                    if (!layoutNode.O) {
                        LayoutNode layoutNodeZ3 = layoutNode.z();
                        zA = Intrinsics.a(layoutNode.M(), Boolean.TRUE);
                        depthSortedSetsForDifferentPasses = this.b;
                        if (!zA) {
                            if (layoutNode.L()) {
                                depthSortedSetsForDifferentPasses.a(layoutNode, false);
                            }
                        } else if (layoutNode.L()) {
                            depthSortedSetsForDifferentPasses.a(layoutNode, false);
                        }
                        if (!this.c) {
                            return true;
                        }
                    }
                }
            } else if (iOrdinal != 3) {
                if (iOrdinal != 4) {
                    y5.d();
                    return false;
                }
                if (layoutNodeLayoutDelegate.g) {
                    layoutNodeLayoutDelegate.h = true;
                    layoutNodeLayoutDelegate.i = true;
                    layoutNodeLayoutDelegate.e = true;
                    layoutNodeLayoutDelegate.f = true;
                    if (!layoutNode.O) {
                        LayoutNode layoutNodeZ4 = layoutNode.z();
                        zA = Intrinsics.a(layoutNode.M(), Boolean.TRUE);
                        depthSortedSetsForDifferentPasses = this.b;
                        if (!zA) {
                            if (layoutNode.L()) {
                                depthSortedSetsForDifferentPasses.a(layoutNode, false);
                            }
                        } else if (layoutNode.L()) {
                            depthSortedSetsForDifferentPasses.a(layoutNode, false);
                        }
                        if (!this.c) {
                            return true;
                        }
                    }
                } else {
                    layoutNodeLayoutDelegate.h = true;
                    layoutNodeLayoutDelegate.i = true;
                    layoutNodeLayoutDelegate.e = true;
                    layoutNodeLayoutDelegate.f = true;
                    if (!layoutNode.O) {
                        LayoutNode layoutNodeZ5 = layoutNode.z();
                        zA = Intrinsics.a(layoutNode.M(), Boolean.TRUE);
                        depthSortedSetsForDifferentPasses = this.b;
                        if (!zA) {
                            if (layoutNode.L()) {
                                depthSortedSetsForDifferentPasses.a(layoutNode, false);
                            }
                        } else if (layoutNode.L()) {
                            depthSortedSetsForDifferentPasses.a(layoutNode, false);
                        }
                        if (!this.c) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean n(LayoutNode layoutNode, boolean z) {
        LayoutNode layoutNodeZ;
        LayoutNode layoutNodeZ2;
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate;
        LookaheadAlignmentLines lookaheadAlignmentLines;
        LayoutNode layoutNode2 = layoutNode.j;
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.G;
        if (layoutNode2 == null) {
            j.m("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
            return false;
        }
        int iOrdinal = layoutNodeLayoutDelegate.c.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2 && iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        y5.d();
                    } else if (!layoutNodeLayoutDelegate.g || z) {
                        layoutNodeLayoutDelegate.g = true;
                        layoutNodeLayoutDelegate.d = true;
                        if (!layoutNode.O) {
                            boolean zA = Intrinsics.a(layoutNode.M(), Boolean.TRUE);
                            DepthSortedSetsForDifferentPasses depthSortedSetsForDifferentPasses = this.b;
                            if ((zA || (layoutNodeLayoutDelegate.g && (layoutNode.y() == LayoutNode.UsageByParent.f || !((lookaheadPassDelegate = layoutNodeLayoutDelegate.p) == null || (lookaheadAlignmentLines = lookaheadPassDelegate.v) == null || !lookaheadAlignmentLines.f())))) && ((layoutNodeZ = layoutNode.z()) == null || !layoutNodeZ.G.g)) {
                                depthSortedSetsForDifferentPasses.a(layoutNode, true);
                            } else if ((layoutNode.L() || (layoutNodeLayoutDelegate.d && f(layoutNode))) && ((layoutNodeZ2 = layoutNode.z()) == null || !layoutNodeZ2.G.d)) {
                                depthSortedSetsForDifferentPasses.a(layoutNode, false);
                            }
                            if (!this.c) {
                                return true;
                            }
                        }
                    }
                }
            }
            return false;
        }
        this.g.c(new PostponedRequest(layoutNode, true, z));
        return false;
    }

    public final boolean o(LayoutNode layoutNode, boolean z) {
        LayoutNode layoutNodeZ;
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.G;
        int iOrdinal = layoutNodeLayoutDelegate.c.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
            if (iOrdinal != 4) {
                y5.d();
            } else if (z || layoutNode.L() != layoutNodeLayoutDelegate.o.x || (!layoutNodeLayoutDelegate.d && !layoutNodeLayoutDelegate.e)) {
                layoutNodeLayoutDelegate.e = true;
                layoutNodeLayoutDelegate.f = true;
                if (!layoutNode.O) {
                    if (layoutNodeLayoutDelegate.o.x && (((layoutNodeZ = layoutNode.z()) == null || !layoutNodeZ.G.e) && (layoutNodeZ == null || !layoutNodeZ.G.d))) {
                        this.b.a(layoutNode, false);
                    }
                    if (!this.c) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean p(LayoutNode layoutNode, boolean z) {
        LayoutNode layoutNodeZ;
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.G;
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = layoutNode.G;
        int iOrdinal = layoutNodeLayoutDelegate.c.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2 || iOrdinal == 3) {
                this.g.c(new PostponedRequest(layoutNode, false, z));
            } else {
                if (iOrdinal != 4) {
                    y5.d();
                    return false;
                }
                if (!layoutNodeLayoutDelegate2.d || z) {
                    layoutNodeLayoutDelegate2.d = true;
                    if (!layoutNode.O) {
                        if ((layoutNode.L() || (layoutNodeLayoutDelegate2.d && f(layoutNode))) && ((layoutNodeZ = layoutNode.z()) == null || !layoutNodeZ.G.d)) {
                            this.b.a(layoutNode, false);
                        }
                        if (!this.c) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void q(long j) {
        Constraints constraints = this.h;
        if (constraints == null ? false : Constraints.c(constraints.a, j)) {
            return;
        }
        if (this.c) {
            j.x("updateRootConstraints called while measuring");
            return;
        }
        this.h = new Constraints(j);
        LayoutNode layoutNode = this.a;
        LayoutNode layoutNode2 = layoutNode.j;
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.G;
        if (layoutNode2 != null) {
            layoutNodeLayoutDelegate.g = true;
        }
        layoutNodeLayoutDelegate.d = true;
        this.b.a(layoutNode, layoutNode2 != null);
    }
}
