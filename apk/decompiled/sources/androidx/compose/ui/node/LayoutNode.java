package androidx.compose.ui.node;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ComposeNodeLifecycleCallback;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.CombinedModifier;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutInfo;
import androidx.compose.ui.layout.LayoutNodeSubcompositionsState;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.Remeasurement;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.JvmActuals_jvmKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import com.lenovo.quantum.core.apibridge.dataV1.LargeParcelableBase;
import defpackage.d1;
import defpackage.e3;
import defpackage.j;
import defpackage.yb;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/runtime/ComposeNodeLifecycleCallback;", "Landroidx/compose/ui/layout/Remeasurement;", "Landroidx/compose/ui/node/OwnerScope;", "Landroidx/compose/ui/layout/LayoutInfo;", "Landroidx/compose/ui/node/ComposeUiNode;", "Landroidx/compose/ui/node/InteroperableComposeUiNode;", "Landroidx/compose/ui/node/Owner$OnLayoutCompletedListener;", "Companion", "LayoutState", "NoIntrinsicsMeasurePolicy", "UsageByParent", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LayoutNode implements ComposeNodeLifecycleCallback, Remeasurement, OwnerScope, LayoutInfo, ComposeUiNode, InteroperableComposeUiNode, Owner.OnLayoutCompletedListener {
    public static final Function0 Q = null;
    public ViewConfiguration A;
    public CompositionLocalMap B;
    public UsageByParent C;
    public UsageByParent D;
    public boolean E;
    public final NodeChain F;
    public final LayoutNodeLayoutDelegate G;
    public LayoutNodeSubcompositionsState H;
    public NodeCoordinator I;
    public boolean J;
    public Modifier K;
    public Function1 L;
    public Function1 M;
    public boolean N;
    public boolean O;
    public final boolean f;
    public int g;
    public int h;
    public boolean i;
    public LayoutNode j;
    public int k;
    public final MutableVectorWithMutationTracking l;
    public MutableVector m;
    public boolean n;
    public LayoutNode o;
    public Owner p;
    public AndroidViewHolder q;
    public int r;
    public boolean s;
    public SemanticsConfiguration t;
    public final MutableVector u;
    public boolean v;
    public MeasurePolicy w;
    public final IntrinsicsPolicy x;
    public Density y;
    public LayoutDirection z;
    public static final LayoutNode$Companion$ErrorMeasurePolicy$1 P = new LayoutNode$Companion$ErrorMeasurePolicy$1("Undefined intrinsics block and it is required");
    public static final LayoutNode$Companion$DummyViewConfiguration$1 R = new LayoutNode$Companion$DummyViewConfiguration$1();
    public static final d1 S = new d1(3);

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/node/LayoutNode$Companion;", "", "Landroidx/compose/ui/node/LayoutNode$NoIntrinsicsMeasurePolicy;", "ErrorMeasurePolicy", "Landroidx/compose/ui/node/LayoutNode$NoIntrinsicsMeasurePolicy;", "", "NotPlacedPlaceOrder", "I", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static Function0 a() {
            LayoutNode$Companion$ErrorMeasurePolicy$1 layoutNode$Companion$ErrorMeasurePolicy$1 = LayoutNode.P;
            return LayoutNode$Companion$Constructor$1.g;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/node/LayoutNode$LayoutState;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class LayoutState {
        public static final LayoutState f;
        public static final LayoutState g;
        public static final LayoutState h;
        public static final LayoutState i;
        public static final LayoutState j;
        public static final /* synthetic */ LayoutState[] k;

        static {
            LayoutState layoutState = new LayoutState("Measuring", 0);
            f = layoutState;
            LayoutState layoutState2 = new LayoutState("LookaheadMeasuring", 1);
            g = layoutState2;
            LayoutState layoutState3 = new LayoutState("LayingOut", 2);
            h = layoutState3;
            LayoutState layoutState4 = new LayoutState("LookaheadLayingOut", 3);
            i = layoutState4;
            LayoutState layoutState5 = new LayoutState("Idle", 4);
            j = layoutState5;
            k = new LayoutState[]{layoutState, layoutState2, layoutState3, layoutState4, layoutState5};
        }

        public static LayoutState valueOf(String str) {
            return (LayoutState) Enum.valueOf(LayoutState.class, str);
        }

        public static LayoutState[] values() {
            return (LayoutState[]) k.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b \u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/node/LayoutNode$NoIntrinsicsMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static abstract class NoIntrinsicsMeasurePolicy implements MeasurePolicy {
        public final String a;

        public NoIntrinsicsMeasurePolicy(String str) {
            this.a = str;
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        public final int b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
            throw new IllegalStateException(this.a.toString());
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        public final int c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
            throw new IllegalStateException(this.a.toString());
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        public final int d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
            throw new IllegalStateException(this.a.toString());
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        public final int e(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
            throw new IllegalStateException(this.a.toString());
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/node/LayoutNode$UsageByParent;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class UsageByParent {
        public static final UsageByParent f;
        public static final UsageByParent g;
        public static final UsageByParent h;
        public static final /* synthetic */ UsageByParent[] i;

        static {
            UsageByParent usageByParent = new UsageByParent("InMeasureBlock", 0);
            f = usageByParent;
            UsageByParent usageByParent2 = new UsageByParent("InLayoutBlock", 1);
            g = usageByParent2;
            UsageByParent usageByParent3 = new UsageByParent("NotUsed", 2);
            h = usageByParent3;
            i = new UsageByParent[]{usageByParent, usageByParent2, usageByParent3};
        }

        public static UsageByParent valueOf(String str) {
            return (UsageByParent) Enum.valueOf(UsageByParent.class, str);
        }

        public static UsageByParent[] values() {
            return (UsageByParent[]) i.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LayoutState.values().length];
            try {
                iArr[4] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    public LayoutNode(int i, boolean z) {
        this.f = z;
        this.g = i;
        this.l = new MutableVectorWithMutationTracking(new MutableVector(new LayoutNode[16]), new LayoutNode$_foldedChildren$1(this));
        this.u = new MutableVector(new LayoutNode[16]);
        this.v = true;
        this.w = P;
        this.x = new IntrinsicsPolicy(this);
        this.y = LayoutNodeKt.a;
        this.z = LayoutDirection.f;
        this.A = R;
        CompositionLocalMap.a.getClass();
        this.B = CompositionLocalMap.Companion.b;
        UsageByParent usageByParent = UsageByParent.h;
        this.C = usageByParent;
        this.D = usageByParent;
        this.F = new NodeChain(this);
        this.G = new LayoutNodeLayoutDelegate(this);
        this.J = true;
        this.K = Modifier.Companion.f;
    }

    public static boolean S(LayoutNode layoutNode) {
        LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate = layoutNode.G.o;
        Constraints constraints = measurePassDelegate.n ? new Constraints(measurePassDelegate.i) : null;
        if (constraints == null) {
            layoutNode.getClass();
            return false;
        }
        if (layoutNode.C == UsageByParent.h) {
            layoutNode.m();
        }
        return layoutNode.G.o.q0(constraints.a);
    }

    public static void X(LayoutNode layoutNode, boolean z, int i) {
        LayoutNode layoutNodeZ;
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        if (layoutNode.j == null) {
            j.m("Lookahead measure cannot be requested on a node that is not a part of theLookaheadScope");
            return;
        }
        Owner owner = layoutNode.p;
        if (owner == null || layoutNode.s || layoutNode.f) {
            return;
        }
        owner.j(layoutNode, true, z, z2);
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNode.G.p;
        lookaheadPassDelegate.getClass();
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
        LayoutNode layoutNodeZ2 = layoutNodeLayoutDelegate.a.z();
        UsageByParent usageByParent = layoutNodeLayoutDelegate.a.C;
        if (layoutNodeZ2 == null || usageByParent == UsageByParent.h) {
            return;
        }
        while (layoutNodeZ2.C == usageByParent && (layoutNodeZ = layoutNodeZ2.z()) != null) {
            layoutNodeZ2 = layoutNodeZ;
        }
        int iOrdinal = usageByParent.ordinal();
        if (iOrdinal == 0) {
            if (layoutNodeZ2.j != null) {
                X(layoutNodeZ2, z, 2);
                return;
            } else {
                Z(layoutNodeZ2, z, 2);
                return;
            }
        }
        if (iOrdinal != 1) {
            j.m("Intrinsics isn't used by the parent");
        } else if (layoutNodeZ2.j != null) {
            layoutNodeZ2.W(z);
        } else {
            layoutNodeZ2.Y(z);
        }
    }

    public static void Z(LayoutNode layoutNode, boolean z, int i) {
        Owner owner;
        LayoutNode layoutNodeZ;
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        if (layoutNode.s || layoutNode.f || (owner = layoutNode.p) == null) {
            return;
        }
        owner.j(layoutNode, false, z, z2);
        LayoutNode layoutNode2 = LayoutNodeLayoutDelegate.this.a;
        LayoutNode layoutNodeZ2 = layoutNode2.z();
        UsageByParent usageByParent = layoutNode2.C;
        if (layoutNodeZ2 == null || usageByParent == UsageByParent.h) {
            return;
        }
        while (layoutNodeZ2.C == usageByParent && (layoutNodeZ = layoutNodeZ2.z()) != null) {
            layoutNodeZ2 = layoutNodeZ;
        }
        int iOrdinal = usageByParent.ordinal();
        if (iOrdinal == 0) {
            Z(layoutNodeZ2, z, 2);
        } else if (iOrdinal == 1) {
            layoutNodeZ2.Y(z);
        } else {
            j.m("Intrinsics isn't used by the parent");
        }
    }

    public static void a0(LayoutNode layoutNode) {
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.G;
        if (WhenMappings.a[layoutNodeLayoutDelegate.c.ordinal()] != 1) {
            yb.j(layoutNodeLayoutDelegate.c, "Unexpected state ");
            return;
        }
        if (layoutNodeLayoutDelegate.g) {
            X(layoutNode, true, 2);
            return;
        }
        if (layoutNodeLayoutDelegate.h) {
            layoutNode.W(true);
        }
        if (layoutNodeLayoutDelegate.d) {
            Z(layoutNode, true, 2);
        } else if (layoutNodeLayoutDelegate.e) {
            layoutNode.Y(true);
        }
    }

    public final int A() {
        return this.G.o.m;
    }

    public final MutableVector B() {
        boolean z = this.v;
        MutableVector mutableVector = this.u;
        if (z) {
            mutableVector.h();
            mutableVector.d(mutableVector.h, C());
            mutableVector.s(S);
            this.v = false;
        }
        return mutableVector;
    }

    public final MutableVector C() {
        e0();
        if (this.k == 0) {
            return this.l.a;
        }
        MutableVector mutableVector = this.m;
        mutableVector.getClass();
        return mutableVector;
    }

    public final void D(long j, HitTestResult hitTestResult, boolean z, boolean z2) {
        NodeChain nodeChain = this.F;
        nodeChain.c.f1(NodeCoordinator.L, nodeChain.c.H0(j), hitTestResult, z, z2);
    }

    public final void E(int i, LayoutNode layoutNode) {
        if (layoutNode.o != null) {
            StringBuilder sb = new StringBuilder("Cannot insert ");
            sb.append(layoutNode);
            sb.append(" because it already has a parent. This tree: ");
            sb.append(o(0));
            sb.append(" Other tree: ");
            LayoutNode layoutNode2 = layoutNode.o;
            sb.append(layoutNode2 != null ? layoutNode2.o(0) : null);
            throw new IllegalStateException(sb.toString().toString());
        }
        if (layoutNode.p != null) {
            StringBuilder sb2 = new StringBuilder("Cannot insert ");
            sb2.append(layoutNode);
            String strO = o(0);
            String strO2 = layoutNode.o(0);
            sb2.append(" because it already has an owner. This tree: ");
            sb2.append(strO);
            sb2.append(" Other tree: ");
            sb2.append(strO2);
            throw new IllegalStateException(sb2.toString().toString());
        }
        layoutNode.o = this;
        MutableVectorWithMutationTracking mutableVectorWithMutationTracking = this.l;
        mutableVectorWithMutationTracking.a.b(i, layoutNode);
        ((LayoutNode$_foldedChildren$1) mutableVectorWithMutationTracking.b).invoke();
        R();
        if (layoutNode.f) {
            this.k++;
        }
        J();
        Owner owner = this.p;
        if (owner != null) {
            layoutNode.l(owner);
        }
        if (layoutNode.G.n > 0) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = this.G;
            layoutNodeLayoutDelegate.b(layoutNodeLayoutDelegate.n + 1);
        }
    }

    public final void F() {
        if (this.J) {
            NodeChain nodeChain = this.F;
            NodeCoordinator nodeCoordinator = nodeChain.b;
            NodeCoordinator nodeCoordinator2 = nodeChain.c.p;
            this.I = null;
            while (!Intrinsics.a(nodeCoordinator, nodeCoordinator2)) {
                if ((nodeCoordinator != null ? nodeCoordinator.F : null) != null) {
                    this.I = nodeCoordinator;
                    break;
                }
                nodeCoordinator = nodeCoordinator != null ? nodeCoordinator.p : null;
            }
        }
        NodeCoordinator nodeCoordinator3 = this.I;
        if (nodeCoordinator3 != null && nodeCoordinator3.F == null) {
            j.m("layer was not set");
            return;
        }
        if (nodeCoordinator3 != null) {
            nodeCoordinator3.n1();
            return;
        }
        LayoutNode layoutNodeZ = z();
        if (layoutNodeZ != null) {
            layoutNodeZ.F();
        }
    }

    public final void G() {
        NodeChain nodeChain = this.F;
        NodeCoordinator nodeCoordinator = nodeChain.c;
        InnerNodeCoordinator innerNodeCoordinator = nodeChain.b;
        while (nodeCoordinator != innerNodeCoordinator) {
            nodeCoordinator.getClass();
            LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = (LayoutModifierNodeCoordinator) nodeCoordinator;
            OwnedLayer ownedLayer = layoutModifierNodeCoordinator.F;
            if (ownedLayer != null) {
                ownedLayer.invalidate();
            }
            nodeCoordinator = layoutModifierNodeCoordinator.o;
        }
        OwnedLayer ownedLayer2 = nodeChain.b.F;
        if (ownedLayer2 != null) {
            ownedLayer2.invalidate();
        }
    }

    public final void H() {
        if (this.j != null) {
            X(this, false, 3);
        } else {
            Z(this, false, 3);
        }
    }

    public final void I() {
        this.t = null;
        LayoutNodeKt.a(this).p();
    }

    public final void J() {
        LayoutNode layoutNode;
        if (this.k > 0) {
            this.n = true;
        }
        if (!this.f || (layoutNode = this.o) == null) {
            return;
        }
        layoutNode.J();
    }

    public final boolean K() {
        return this.p != null;
    }

    public final boolean L() {
        return this.G.o.w;
    }

    public final Boolean M() {
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = this.G.p;
        if (lookaheadPassDelegate != null) {
            return Boolean.valueOf(lookaheadPassDelegate.u);
        }
        return null;
    }

    public final void N() {
        LayoutNode layoutNodeZ;
        if (this.C == UsageByParent.h) {
            n();
        }
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = this.G.p;
        lookaheadPassDelegate.getClass();
        try {
            lookaheadPassDelegate.k = true;
            if (!lookaheadPassDelegate.p) {
                throw new IllegalStateException("replace() called on item that was not placed");
            }
            lookaheadPassDelegate.B = false;
            boolean z = lookaheadPassDelegate.u;
            lookaheadPassDelegate.X(lookaheadPassDelegate.s, 0.0f, null);
            if (z && !lookaheadPassDelegate.B && (layoutNodeZ = LayoutNodeLayoutDelegate.this.a.z()) != null) {
                layoutNodeZ.W(false);
            }
            lookaheadPassDelegate.k = false;
        } catch (Throwable th) {
            lookaheadPassDelegate.k = false;
            throw th;
        }
    }

    public final void O(int i, int i2, int i3) {
        if (i == i2) {
            return;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i > i2 ? i + i4 : i;
            int i6 = i > i2 ? i2 + i4 : (i2 + i3) - 2;
            MutableVectorWithMutationTracking mutableVectorWithMutationTracking = this.l;
            MutableVector mutableVector = mutableVectorWithMutationTracking.a;
            Function0 function0 = mutableVectorWithMutationTracking.b;
            Object objP = mutableVector.p(i5);
            ((LayoutNode$_foldedChildren$1) function0).invoke();
            mutableVectorWithMutationTracking.a.b(i6, (LayoutNode) objP);
            ((LayoutNode$_foldedChildren$1) function0).invoke();
        }
        R();
        J();
        H();
    }

    @Override // androidx.compose.ui.node.OwnerScope
    public final boolean P() {
        return K();
    }

    public final void Q(LayoutNode layoutNode) {
        if (layoutNode.G.n > 0) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = this.G;
            layoutNodeLayoutDelegate.b(layoutNodeLayoutDelegate.n - 1);
        }
        if (this.p != null) {
            layoutNode.q();
        }
        layoutNode.o = null;
        layoutNode.F.c.p = null;
        if (layoutNode.f) {
            this.k--;
            MutableVector mutableVector = layoutNode.l.a;
            int i = mutableVector.h;
            if (i > 0) {
                Object[] objArr = mutableVector.f;
                int i2 = 0;
                do {
                    ((LayoutNode) objArr[i2]).F.c.p = null;
                    i2++;
                } while (i2 < i);
            }
        }
        J();
        R();
    }

    public final void R() {
        if (!this.f) {
            this.v = true;
            return;
        }
        LayoutNode layoutNodeZ = z();
        if (layoutNodeZ != null) {
            layoutNodeZ.R();
        }
    }

    public final void T() {
        MutableVectorWithMutationTracking mutableVectorWithMutationTracking = this.l;
        int i = mutableVectorWithMutationTracking.a.h;
        while (true) {
            i--;
            MutableVector mutableVector = mutableVectorWithMutationTracking.a;
            if (-1 >= i) {
                mutableVector.h();
                ((LayoutNode$_foldedChildren$1) mutableVectorWithMutationTracking.b).invoke();
                return;
            }
            Q((LayoutNode) mutableVector.f[i]);
        }
    }

    public final void U(int i, int i2) {
        if (i2 < 0) {
            j.v(e3.j("count (", i2, ") must be greater than 0"));
            return;
        }
        int i3 = (i2 + i) - 1;
        if (i > i3) {
            return;
        }
        while (true) {
            MutableVectorWithMutationTracking mutableVectorWithMutationTracking = this.l;
            Object objP = mutableVectorWithMutationTracking.a.p(i3);
            ((LayoutNode$_foldedChildren$1) mutableVectorWithMutationTracking.b).invoke();
            Q((LayoutNode) objP);
            if (i3 == i) {
                return;
            } else {
                i3--;
            }
        }
    }

    public final void V() {
        LayoutNode layoutNodeZ;
        if (this.C == UsageByParent.h) {
            n();
        }
        LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate = this.G.o;
        measurePassDelegate.getClass();
        try {
            measurePassDelegate.k = true;
            if (!measurePassDelegate.o) {
                throw new IllegalStateException("replace called on unplaced item");
            }
            boolean z = measurePassDelegate.w;
            measurePassDelegate.p0(measurePassDelegate.r, measurePassDelegate.t, measurePassDelegate.s);
            if (z && !measurePassDelegate.E && (layoutNodeZ = LayoutNodeLayoutDelegate.this.a.z()) != null) {
                layoutNodeZ.Y(false);
            }
            measurePassDelegate.k = false;
        } catch (Throwable th) {
            measurePassDelegate.k = false;
            throw th;
        }
    }

    public final void W(boolean z) {
        Owner owner;
        if (this.f || (owner = this.p) == null) {
            return;
        }
        owner.d(this, true, z);
    }

    public final void Y(boolean z) {
        Owner owner;
        if (this.f || (owner = this.p) == null) {
            return;
        }
        owner.d(this, false, z);
    }

    @Override // androidx.compose.ui.node.ComposeUiNode
    public final void a(LayoutDirection layoutDirection) {
        if (this.z != layoutDirection) {
            this.z = layoutDirection;
            H();
            LayoutNode layoutNodeZ = z();
            if (layoutNodeZ != null) {
                layoutNodeZ.F();
            }
            G();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    @Override // androidx.compose.ui.node.Owner.OnLayoutCompletedListener
    public final void b() {
        Modifier.Node node;
        NodeChain nodeChain = this.F;
        InnerNodeCoordinator innerNodeCoordinator = nodeChain.b;
        boolean zH = NodeKindKt.h(128);
        if (zH) {
            node = innerNodeCoordinator.N;
        } else {
            node = innerNodeCoordinator.N.j;
            if (node == null) {
                return;
            }
        }
        Function1 function1 = NodeCoordinator.G;
        for (Modifier.Node nodeY0 = innerNodeCoordinator.Y0(zH); nodeY0 != null && (nodeY0.i & 128) != 0; nodeY0 = nodeY0.k) {
            if ((nodeY0.h & 128) != 0) {
                ?? B = nodeY0;
                ?? mutableVector = 0;
                while (B != 0) {
                    if (B instanceof LayoutAwareModifierNode) {
                        ((LayoutAwareModifierNode) B).g(nodeChain.b);
                    } else if ((B.h & 128) != 0 && (B instanceof DelegatingNode)) {
                        Modifier.Node node2 = ((DelegatingNode) B).t;
                        int i = 0;
                        B = B;
                        mutableVector = mutableVector;
                        while (node2 != null) {
                            if ((node2.h & 128) != 0) {
                                i++;
                                mutableVector = mutableVector;
                                if (i == 1) {
                                    B = node2;
                                } else {
                                    if (mutableVector == 0) {
                                        mutableVector = new MutableVector(new Modifier.Node[16]);
                                    }
                                    if (B != 0) {
                                        mutableVector.c(B);
                                        B = 0;
                                    }
                                    mutableVector.c(node2);
                                }
                            }
                            node2 = node2.k;
                            B = B;
                            mutableVector = mutableVector;
                        }
                        if (i == 1) {
                        }
                    }
                    B = DelegatableNodeKt.b(mutableVector);
                }
            }
            if (nodeY0 == node) {
                return;
            }
        }
    }

    public final void b0() {
        int i;
        NodeChain nodeChain = this.F;
        Modifier.Node node = nodeChain.d;
        for (Modifier.Node node2 = nodeChain.d; node2 != null; node2 = node2.j) {
            if (node2.r) {
                node2.J1();
            }
        }
        MutableVector mutableVector = nodeChain.f;
        if (mutableVector != null && (i = mutableVector.h) > 0) {
            Object[] objArr = mutableVector.f;
            int i2 = 0;
            do {
                Modifier.Element element = (Modifier.Element) objArr[i2];
                if (element instanceof SuspendPointerInputElement) {
                    mutableVector.r(i2, new ForceUpdateElement((ModifierNodeElement) element));
                }
                i2++;
            } while (i2 < i);
        }
        for (Modifier.Node node3 = node; node3 != null; node3 = node3.j) {
            if (node3.r) {
                node3.L1();
            }
        }
        while (node != null) {
            if (node.r) {
                node.F1();
            }
            node = node.j;
        }
    }

    @Override // androidx.compose.ui.node.ComposeUiNode
    public final void c(MeasurePolicy measurePolicy) {
        if (Intrinsics.a(this.w, measurePolicy)) {
            return;
        }
        this.w = measurePolicy;
        this.x.b.setValue(measurePolicy);
        H();
    }

    public final void c0() {
        MutableVector mutableVectorC = C();
        int i = mutableVectorC.h;
        if (i > 0) {
            Object[] objArr = mutableVectorC.f;
            int i2 = 0;
            do {
                LayoutNode layoutNode = (LayoutNode) objArr[i2];
                UsageByParent usageByParent = layoutNode.D;
                layoutNode.C = usageByParent;
                if (usageByParent != UsageByParent.h) {
                    layoutNode.c0();
                }
                i2++;
            } while (i2 < i);
        }
    }

    @Override // androidx.compose.ui.node.ComposeUiNode
    public final void d(int i) {
        this.h = i;
    }

    public final void d0(LayoutNode layoutNode) {
        if (Intrinsics.a(layoutNode, this.j)) {
            return;
        }
        this.j = layoutNode;
        if (layoutNode != null) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = this.G;
            if (layoutNodeLayoutDelegate.p == null) {
                layoutNodeLayoutDelegate.p = layoutNodeLayoutDelegate.new LookaheadPassDelegate();
            }
            NodeChain nodeChain = this.F;
            NodeCoordinator nodeCoordinator = nodeChain.b.o;
            for (NodeCoordinator nodeCoordinator2 = nodeChain.c; !Intrinsics.a(nodeCoordinator2, nodeCoordinator) && nodeCoordinator2 != null; nodeCoordinator2 = nodeCoordinator2.o) {
                nodeCoordinator2.C0();
            }
        }
        H();
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public final void e() {
        AndroidViewHolder androidViewHolder = this.q;
        if (androidViewHolder != null) {
            androidViewHolder.e();
        }
        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.H;
        if (layoutNodeSubcompositionsState != null) {
            layoutNodeSubcompositionsState.e();
        }
        NodeChain nodeChain = this.F;
        NodeCoordinator nodeCoordinator = nodeChain.b.o;
        for (NodeCoordinator nodeCoordinator2 = nodeChain.c; !Intrinsics.a(nodeCoordinator2, nodeCoordinator) && nodeCoordinator2 != null; nodeCoordinator2 = nodeCoordinator2.o) {
            nodeCoordinator2.q = true;
            ((NodeCoordinator$invalidateParentLayer$1) nodeCoordinator2.D).invoke();
            if (nodeCoordinator2.F != null) {
                nodeCoordinator2.J1(null, false);
            }
        }
    }

    public final void e0() {
        if (this.k <= 0 || !this.n) {
            return;
        }
        int i = 0;
        this.n = false;
        MutableVector mutableVector = this.m;
        if (mutableVector == null) {
            mutableVector = new MutableVector(new LayoutNode[16]);
            this.m = mutableVector;
        }
        mutableVector.h();
        MutableVector mutableVector2 = this.l.a;
        int i2 = mutableVector2.h;
        if (i2 > 0) {
            Object[] objArr = mutableVector2.f;
            do {
                LayoutNode layoutNode = (LayoutNode) objArr[i];
                if (layoutNode.f) {
                    mutableVector.d(mutableVector.h, layoutNode.C());
                } else {
                    mutableVector.c(layoutNode);
                }
                i++;
            } while (i < i2);
        }
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = this.G;
        layoutNodeLayoutDelegate.o.A = true;
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate.p;
        if (lookaheadPassDelegate != null) {
            lookaheadPassDelegate.x = true;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.compose.ui.node.ComposeUiNode
    public final void f(Modifier modifier) {
        boolean z;
        MutableVector mutableVector;
        if (this.f && this.K != Modifier.Companion.f) {
            j.x("Modifiers are not supported on virtual LayoutNodes");
            return;
        }
        if (this.O) {
            j.x("modifier is updated when deactivated");
            return;
        }
        this.K = modifier;
        NodeChain nodeChain = this.F;
        InnerNodeCoordinator innerNodeCoordinator = nodeChain.b;
        Modifier.Node node = nodeChain.d;
        LayoutNode layoutNode = nodeChain.a;
        Modifier.Node node2 = nodeChain.e;
        Modifier.Node nodeB = NodeChainKt.a;
        if (node2 == nodeB) {
            j.m("padChain called on already padded chain");
            return;
        }
        node2.j = nodeB;
        nodeB.k = node2;
        MutableVector mutableVector2 = nodeChain.f;
        int i = 0;
        int i2 = mutableVector2 != null ? mutableVector2.h : 0;
        final MutableVector mutableVector3 = nodeChain.g;
        if (mutableVector3 == null) {
            mutableVector3 = new MutableVector(new Modifier.Element[16]);
        }
        int i3 = mutableVector3.h;
        if (i3 < 16) {
            i3 = 16;
        }
        MutableVector mutableVector4 = new MutableVector(new Modifier[i3]);
        mutableVector4.c(modifier);
        Function1<Modifier.Element, Boolean> function1 = null;
        while (true) {
            z = true;
            if (!mutableVector4.n()) {
                break;
            }
            Modifier modifier2 = (Modifier) mutableVector4.p(mutableVector4.h - 1);
            if (modifier2 instanceof CombinedModifier) {
                CombinedModifier combinedModifier = (CombinedModifier) modifier2;
                mutableVector4.c(combinedModifier.g);
                mutableVector4.c(combinedModifier.f);
            } else if (modifier2 instanceof Modifier.Element) {
                mutableVector3.c(modifier2);
            } else {
                if (function1 == null) {
                    function1 = new Function1<Modifier.Element, Boolean>() { // from class: androidx.compose.ui.node.NodeChainKt$fillVector$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj) {
                            mutableVector3.c((Modifier.Element) obj);
                            return Boolean.TRUE;
                        }
                    };
                }
                modifier2.u(function1);
                function1 = function1;
            }
        }
        if (mutableVector3.h == i2) {
            Modifier.Node node3 = nodeB.k;
            int i4 = 0;
            while (node3 != null && i4 < i2) {
                if (mutableVector2 == null) {
                    j.m("expected prior modifier list to be non-empty");
                    return;
                }
                Modifier.Element element = (Modifier.Element) mutableVector2.f[i4];
                Modifier.Element element2 = (Modifier.Element) mutableVector3.f[i4];
                int iA = NodeChainKt.a(element, element2);
                if (iA == 0) {
                    node3 = node3.j;
                    break;
                }
                if (iA == 1) {
                    NodeChain.h(element, element2, node3);
                }
                node3 = node3.k;
                i4++;
            }
            Modifier.Node node4 = node3;
            if (i4 >= i2) {
                z = false;
                mutableVector = mutableVector3;
            } else if (mutableVector2 == null) {
                j.m("expected prior modifier list to be non-empty");
                return;
            } else if (node4 == null) {
                j.m("structuralUpdate requires a non-null tail");
                return;
            } else {
                mutableVector = mutableVector3;
                nodeChain.f(i4, mutableVector2, mutableVector, node4, layoutNode.K());
            }
        } else if (!layoutNode.K() && i2 == 0) {
            for (int i5 = 0; i5 < mutableVector3.h; i5++) {
                nodeB = NodeChain.b((Modifier.Element) mutableVector3.f[i5], nodeB);
            }
            for (Modifier.Node node5 = node.j; node5 != null && node5 != NodeChainKt.a; node5 = node5.j) {
                i |= node5.h;
                node5.i = i;
            }
            mutableVector = mutableVector3;
        } else if (mutableVector3.h != 0) {
            if (mutableVector2 == null) {
                mutableVector2 = new MutableVector(new Modifier.Element[16]);
            }
            mutableVector = mutableVector3;
            nodeChain.f(0, mutableVector2, mutableVector, nodeB, layoutNode.K());
        } else {
            if (mutableVector2 == null) {
                j.m("expected prior modifier list to be non-empty");
                return;
            }
            Modifier.Node node6 = nodeB.k;
            for (int i6 = 0; node6 != null && i6 < mutableVector2.h; i6++) {
                node6 = NodeChain.c(node6).k;
            }
            LayoutNode layoutNodeZ = layoutNode.z();
            innerNodeCoordinator.p = layoutNodeZ != null ? layoutNodeZ.F.b : null;
            nodeChain.c = innerNodeCoordinator;
            z = false;
            mutableVector = mutableVector3;
        }
        nodeChain.f = mutableVector;
        if (mutableVector2 != null) {
            mutableVector2.h();
        } else {
            mutableVector2 = null;
        }
        nodeChain.g = mutableVector2;
        NodeChainKt$SentinelHead$1 nodeChainKt$SentinelHead$1 = NodeChainKt.a;
        Modifier.Node node7 = nodeChainKt$SentinelHead$1.k;
        if (node7 != null) {
            node = node7;
        }
        node.j = null;
        nodeChainKt$SentinelHead$1.k = null;
        nodeChainKt$SentinelHead$1.i = -1;
        nodeChainKt$SentinelHead$1.m = null;
        if (node == nodeChainKt$SentinelHead$1) {
            j.m("trimChain did not update the head");
            return;
        }
        nodeChain.e = node;
        if (z) {
            nodeChain.g();
        }
        this.G.e();
        if (nodeChain.d(512) && this.j == null) {
            d0(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v4 */
    @Override // androidx.compose.ui.node.ComposeUiNode
    public final void g(Density density) {
        if (Intrinsics.a(this.y, density)) {
            return;
        }
        this.y = density;
        H();
        LayoutNode layoutNodeZ = z();
        if (layoutNodeZ != null) {
            layoutNodeZ.F();
        }
        G();
        Modifier.Node node = this.F.e;
        if ((node.i & 16) != 0) {
            while (node != null) {
                if ((node.h & 16) != 0) {
                    ?? B = node;
                    ?? mutableVector = 0;
                    while (B != 0) {
                        if (B instanceof PointerInputModifierNode) {
                            ((PointerInputModifierNode) B).y0();
                        } else if ((B.h & 16) != 0 && (B instanceof DelegatingNode)) {
                            Modifier.Node node2 = ((DelegatingNode) B).t;
                            int i = 0;
                            B = B;
                            mutableVector = mutableVector;
                            while (node2 != null) {
                                if ((node2.h & 16) != 0) {
                                    i++;
                                    mutableVector = mutableVector;
                                    if (i == 1) {
                                        B = node2;
                                    } else {
                                        if (mutableVector == 0) {
                                            mutableVector = new MutableVector(new Modifier.Node[16]);
                                        }
                                        if (B != 0) {
                                            mutableVector.c(B);
                                            B = 0;
                                        }
                                        mutableVector.c(node2);
                                    }
                                }
                                node2 = node2.k;
                                B = B;
                                mutableVector = mutableVector;
                            }
                            if (i == 1) {
                            }
                        }
                        B = DelegatableNodeKt.b(mutableVector);
                    }
                }
                if ((node.i & 16) == 0) {
                    return;
                } else {
                    node = node.k;
                }
            }
        }
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public final void h() {
        AndroidViewHolder androidViewHolder = this.q;
        if (androidViewHolder != null) {
            androidViewHolder.h();
        }
        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.H;
        if (layoutNodeSubcompositionsState != null) {
            layoutNodeSubcompositionsState.c(true);
        }
        this.O = true;
        b0();
        if (K()) {
            I();
        }
    }

    @Override // androidx.compose.ui.layout.Remeasurement
    public final void i() {
        if (this.j != null) {
            X(this, false, 1);
        } else {
            Z(this, false, 1);
        }
        LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate = this.G.o;
        Constraints constraints = measurePassDelegate.n ? new Constraints(measurePassDelegate.i) : null;
        Owner owner = this.p;
        if (constraints != null) {
            if (owner != null) {
                owner.c(this, constraints.a);
            }
        } else if (owner != null) {
            owner.a(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v4 */
    @Override // androidx.compose.ui.node.ComposeUiNode
    public final void j(ViewConfiguration viewConfiguration) {
        if (Intrinsics.a(this.A, viewConfiguration)) {
            return;
        }
        this.A = viewConfiguration;
        Modifier.Node node = this.F.e;
        if ((node.i & 16) != 0) {
            while (node != null) {
                if ((node.h & 16) != 0) {
                    ?? B = node;
                    ?? mutableVector = 0;
                    while (B != 0) {
                        if (B instanceof PointerInputModifierNode) {
                            ((PointerInputModifierNode) B).n1();
                        } else if ((B.h & 16) != 0 && (B instanceof DelegatingNode)) {
                            Modifier.Node node2 = ((DelegatingNode) B).t;
                            int i = 0;
                            B = B;
                            mutableVector = mutableVector;
                            while (node2 != null) {
                                if ((node2.h & 16) != 0) {
                                    i++;
                                    mutableVector = mutableVector;
                                    if (i == 1) {
                                        B = node2;
                                    } else {
                                        if (mutableVector == 0) {
                                            mutableVector = new MutableVector(new Modifier.Node[16]);
                                        }
                                        if (B != 0) {
                                            mutableVector.c(B);
                                            B = 0;
                                        }
                                        mutableVector.c(node2);
                                    }
                                }
                                node2 = node2.k;
                                B = B;
                                mutableVector = mutableVector;
                            }
                            if (i == 1) {
                            }
                        }
                        B = DelegatableNodeKt.b(mutableVector);
                    }
                }
                if ((node.i & 16) == 0) {
                    return;
                } else {
                    node = node.k;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v5 */
    @Override // androidx.compose.ui.node.ComposeUiNode
    public final void k(CompositionLocalMap compositionLocalMap) {
        this.B = compositionLocalMap;
        g((Density) compositionLocalMap.a(CompositionLocalsKt.e));
        a((LayoutDirection) compositionLocalMap.a(CompositionLocalsKt.k));
        j((ViewConfiguration) compositionLocalMap.a(CompositionLocalsKt.p));
        Modifier.Node node = this.F.e;
        if ((node.i & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) != 0) {
            while (node != null) {
                if ((node.h & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) != 0) {
                    ?? B = node;
                    ?? mutableVector = 0;
                    while (B != 0) {
                        if (B instanceof CompositionLocalConsumerModifierNode) {
                            Modifier.Node f = ((CompositionLocalConsumerModifierNode) B).getF();
                            if (f.r) {
                                NodeKindKt.d(f);
                            } else {
                                f.o = true;
                            }
                        } else if ((B.h & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) != 0 && (B instanceof DelegatingNode)) {
                            Modifier.Node node2 = ((DelegatingNode) B).t;
                            int i = 0;
                            B = B;
                            mutableVector = mutableVector;
                            while (node2 != null) {
                                if ((node2.h & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) != 0) {
                                    i++;
                                    mutableVector = mutableVector;
                                    if (i == 1) {
                                        B = node2;
                                    } else {
                                        if (mutableVector == 0) {
                                            mutableVector = new MutableVector(new Modifier.Node[16]);
                                        }
                                        if (B != 0) {
                                            mutableVector.c(B);
                                            B = 0;
                                        }
                                        mutableVector.c(node2);
                                    }
                                }
                                node2 = node2.k;
                                B = B;
                                mutableVector = mutableVector;
                            }
                            if (i == 1) {
                            }
                        }
                        B = DelegatableNodeKt.b(mutableVector);
                    }
                }
                if ((node.i & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) == 0) {
                    return;
                } else {
                    node = node.k;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(Owner owner) {
        LayoutNode layoutNode;
        if (this.p != null) {
            StringBuilder sb = new StringBuilder("Cannot attach ");
            sb.append(this);
            String strO = o(0);
            sb.append(" as it already is attached.  Tree: ");
            sb.append(strO);
            throw new IllegalStateException(sb.toString().toString());
        }
        LayoutNode layoutNode2 = this.o;
        if (layoutNode2 != null && !Intrinsics.a(layoutNode2.p, owner)) {
            StringBuilder sb2 = new StringBuilder("Attaching to a different owner(");
            sb2.append(owner);
            sb2.append(") than the parent's owner(");
            LayoutNode layoutNodeZ = z();
            sb2.append(layoutNodeZ != null ? layoutNodeZ.p : null);
            sb2.append("). This tree: ");
            sb2.append(o(0));
            sb2.append(" Parent tree: ");
            LayoutNode layoutNode3 = this.o;
            sb2.append(layoutNode3 != null ? layoutNode3.o(0) : null);
            throw new IllegalStateException(sb2.toString().toString());
        }
        LayoutNode layoutNodeZ2 = z();
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = this.G;
        if (layoutNodeZ2 == null) {
            layoutNodeLayoutDelegate.o.w = true;
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate.p;
            if (lookaheadPassDelegate != null) {
                lookaheadPassDelegate.u = true;
            }
        }
        NodeChain nodeChain = this.F;
        nodeChain.c.p = layoutNodeZ2 != null ? layoutNodeZ2.F.b : null;
        this.p = owner;
        this.r = (layoutNodeZ2 != null ? layoutNodeZ2.r : -1) + 1;
        if (nodeChain.d(8)) {
            I();
        }
        owner.getClass();
        if (this.i) {
            d0(this);
        } else {
            LayoutNode layoutNode4 = this.o;
            if (layoutNode4 == null || (layoutNode = layoutNode4.j) == null) {
                layoutNode = this.j;
            }
            d0(layoutNode);
        }
        if (!this.O) {
            for (Modifier.Node node = nodeChain.e; node != null; node = node.k) {
                node.E1();
            }
        }
        MutableVector mutableVector = this.l.a;
        int i = mutableVector.h;
        if (i > 0) {
            Object[] objArr = mutableVector.f;
            int i2 = 0;
            do {
                ((LayoutNode) objArr[i2]).l(owner);
                i2++;
            } while (i2 < i);
        }
        if (!this.O) {
            nodeChain.e();
        }
        H();
        if (layoutNodeZ2 != null) {
            layoutNodeZ2.H();
        }
        NodeCoordinator nodeCoordinator = nodeChain.b.o;
        for (NodeCoordinator nodeCoordinator2 = nodeChain.c; !Intrinsics.a(nodeCoordinator2, nodeCoordinator) && nodeCoordinator2 != null; nodeCoordinator2 = nodeCoordinator2.o) {
            nodeCoordinator2.J1(nodeCoordinator2.s, true);
            OwnedLayer ownedLayer = nodeCoordinator2.F;
            if (ownedLayer != null) {
                ownedLayer.invalidate();
            }
        }
        Function1 function1 = this.L;
        if (function1 != null) {
            function1.i(owner);
        }
        layoutNodeLayoutDelegate.e();
        if (this.O) {
            return;
        }
        Modifier.Node node2 = nodeChain.e;
        if ((node2.i & 7168) != 0) {
            while (node2 != null) {
                int i3 = node2.h;
                if (((i3 & 4096) != 0) | (((i3 & 1024) != 0) | ((i3 & 2048) != 0) ? 1 : 0)) {
                    NodeKindKt.a(node2);
                }
                node2 = node2.k;
            }
        }
    }

    public final void m() {
        this.D = this.C;
        UsageByParent usageByParent = UsageByParent.h;
        this.C = usageByParent;
        MutableVector mutableVectorC = C();
        int i = mutableVectorC.h;
        if (i > 0) {
            Object[] objArr = mutableVectorC.f;
            int i2 = 0;
            do {
                LayoutNode layoutNode = (LayoutNode) objArr[i2];
                if (layoutNode.C != usageByParent) {
                    layoutNode.m();
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final void n() {
        this.D = this.C;
        this.C = UsageByParent.h;
        MutableVector mutableVectorC = C();
        int i = mutableVectorC.h;
        if (i > 0) {
            Object[] objArr = mutableVectorC.f;
            int i2 = 0;
            do {
                LayoutNode layoutNode = (LayoutNode) objArr[i2];
                if (layoutNode.C == UsageByParent.g) {
                    layoutNode.n();
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final String o(int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        MutableVector mutableVectorC = C();
        int i3 = mutableVectorC.h;
        if (i3 > 0) {
            Object[] objArr = mutableVectorC.f;
            int i4 = 0;
            do {
                sb.append(((LayoutNode) objArr[i4]).o(i + 1));
                i4++;
            } while (i4 < i3);
        }
        String string = sb.toString();
        return i == 0 ? string.substring(0, string.length() - 1) : string;
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public final void p() {
        if (!K()) {
            j.x("onReuse is only expected on attached node");
            return;
        }
        AndroidViewHolder androidViewHolder = this.q;
        if (androidViewHolder != null) {
            androidViewHolder.p();
        }
        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.H;
        if (layoutNodeSubcompositionsState != null) {
            layoutNodeSubcompositionsState.c(false);
        }
        if (this.O) {
            this.O = false;
            I();
        } else {
            b0();
        }
        this.g = SemanticsModifierKt.a.addAndGet(1);
        NodeChain nodeChain = this.F;
        for (Modifier.Node node = nodeChain.e; node != null; node = node.k) {
            node.E1();
        }
        nodeChain.e();
        a0(this);
    }

    public final void q() {
        LookaheadAlignmentLines lookaheadAlignmentLines;
        Owner owner = this.p;
        if (owner == null) {
            StringBuilder sb = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
            LayoutNode layoutNodeZ = z();
            sb.append(layoutNodeZ != null ? layoutNodeZ.o(0) : null);
            throw new IllegalStateException(sb.toString().toString());
        }
        NodeChain nodeChain = this.F;
        Modifier.Node node = nodeChain.e;
        Modifier.Node node2 = nodeChain.d;
        if ((node.i & 1024) != 0) {
            for (Modifier.Node node3 = node2; node3 != null; node3 = node3.j) {
                if ((node3.h & 1024) != 0) {
                    MutableVector mutableVector = null;
                    Modifier.Node nodeB = node3;
                    while (nodeB != null) {
                        if (nodeB instanceof FocusTargetNode) {
                            FocusTargetNode focusTargetNode = (FocusTargetNode) nodeB;
                            if (focusTargetNode.O1().a()) {
                                LayoutNodeKt.a(this).getFocusOwner().g(true, false);
                                focusTargetNode.Q1();
                            }
                        } else if ((nodeB.h & 1024) != 0 && (nodeB instanceof DelegatingNode)) {
                            int i = 0;
                            for (Modifier.Node node4 = ((DelegatingNode) nodeB).t; node4 != null; node4 = node4.k) {
                                if ((node4.h & 1024) != 0) {
                                    i++;
                                    if (i == 1) {
                                        nodeB = node4;
                                    } else {
                                        if (mutableVector == null) {
                                            mutableVector = new MutableVector(new Modifier.Node[16]);
                                        }
                                        if (nodeB != null) {
                                            mutableVector.c(nodeB);
                                            nodeB = null;
                                        }
                                        mutableVector.c(node4);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        nodeB = DelegatableNodeKt.b(mutableVector);
                    }
                }
            }
        }
        LayoutNode layoutNodeZ2 = z();
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = this.G;
        if (layoutNodeZ2 != null) {
            layoutNodeZ2.F();
            layoutNodeZ2.H();
            LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate = layoutNodeLayoutDelegate.o;
            UsageByParent usageByParent = UsageByParent.h;
            measurePassDelegate.p = usageByParent;
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate.p;
            if (lookaheadPassDelegate != null) {
                lookaheadPassDelegate.n = usageByParent;
            }
        }
        LayoutNodeAlignmentLines layoutNodeAlignmentLines = layoutNodeLayoutDelegate.o.y;
        layoutNodeAlignmentLines.b = true;
        layoutNodeAlignmentLines.c = false;
        layoutNodeAlignmentLines.e = false;
        layoutNodeAlignmentLines.d = false;
        layoutNodeAlignmentLines.f = false;
        layoutNodeAlignmentLines.g = false;
        layoutNodeAlignmentLines.h = null;
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate2 = layoutNodeLayoutDelegate.p;
        if (lookaheadPassDelegate2 != null && (lookaheadAlignmentLines = lookaheadPassDelegate2.v) != null) {
            lookaheadAlignmentLines.b = true;
            lookaheadAlignmentLines.c = false;
            lookaheadAlignmentLines.e = false;
            lookaheadAlignmentLines.d = false;
            lookaheadAlignmentLines.f = false;
            lookaheadAlignmentLines.g = false;
            lookaheadAlignmentLines.h = null;
        }
        Function1 function1 = this.M;
        if (function1 != null) {
            function1.i(owner);
        }
        if (nodeChain.d(8)) {
            I();
        }
        for (Modifier.Node node5 = node2; node5 != null; node5 = node5.j) {
            if (node5.r) {
                node5.L1();
            }
        }
        this.s = true;
        MutableVector mutableVector2 = this.l.a;
        int i2 = mutableVector2.h;
        if (i2 > 0) {
            Object[] objArr = mutableVector2.f;
            int i3 = 0;
            do {
                ((LayoutNode) objArr[i3]).q();
                i3++;
            } while (i3 < i2);
        }
        this.s = false;
        while (node2 != null) {
            if (node2.r) {
                node2.F1();
            }
            node2 = node2.j;
        }
        owner.m(this);
        this.p = null;
        d0(null);
        this.r = 0;
        LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate2 = layoutNodeLayoutDelegate.o;
        measurePassDelegate2.m = Integer.MAX_VALUE;
        measurePassDelegate2.l = Integer.MAX_VALUE;
        measurePassDelegate2.w = false;
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate3 = layoutNodeLayoutDelegate.p;
        if (lookaheadPassDelegate3 != null) {
            lookaheadPassDelegate3.m = Integer.MAX_VALUE;
            lookaheadPassDelegate3.l = Integer.MAX_VALUE;
            lookaheadPassDelegate3.u = false;
        }
    }

    public final void r(Canvas canvas) {
        this.F.c.x0(canvas);
    }

    public final List s() {
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = this.G.p;
        lookaheadPassDelegate.getClass();
        MutableVector mutableVector = lookaheadPassDelegate.w;
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
        layoutNodeLayoutDelegate.a.u();
        if (!lookaheadPassDelegate.x) {
            return mutableVector.g();
        }
        LayoutNode layoutNode = layoutNodeLayoutDelegate.a;
        MutableVector mutableVectorC = layoutNode.C();
        int i = mutableVectorC.h;
        if (i > 0) {
            Object[] objArr = mutableVectorC.f;
            int i2 = 0;
            do {
                LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
                if (mutableVector.h <= i2) {
                    LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate2 = layoutNode2.G.p;
                    lookaheadPassDelegate2.getClass();
                    mutableVector.c(lookaheadPassDelegate2);
                } else {
                    LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate3 = layoutNode2.G.p;
                    lookaheadPassDelegate3.getClass();
                    mutableVector.r(i2, lookaheadPassDelegate3);
                }
                i2++;
            } while (i2 < i);
        }
        mutableVector.q(layoutNode.u().size(), mutableVector.h);
        lookaheadPassDelegate.x = false;
        return mutableVector.g();
    }

    public final List t() {
        return this.G.o.h0();
    }

    public final String toString() {
        return JvmActuals_jvmKt.a(this) + " children: " + u().size() + " measurePolicy: " + this.w;
    }

    public final List u() {
        return C().g();
    }

    public final SemanticsConfiguration v() {
        if (!this.F.d(8) || this.t != null) {
            return this.t;
        }
        final kotlin.jvm.internal.Ref.ObjectRef objectRef = new kotlin.jvm.internal.Ref.ObjectRef();
        objectRef.f = new SemanticsConfiguration();
        OwnerSnapshotObserver snapshotObserver = LayoutNodeKt.a(this).getSnapshotObserver();
        snapshotObserver.b(this, snapshotObserver.d, new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNode$collapsedSemantics$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v0 */
            /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.ui.Modifier$Node] */
            /* JADX WARN: Type inference failed for: r2v10 */
            /* JADX WARN: Type inference failed for: r2v11 */
            /* JADX WARN: Type inference failed for: r2v3 */
            /* JADX WARN: Type inference failed for: r2v4, types: [androidx.compose.ui.Modifier$Node] */
            /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r2v6 */
            /* JADX WARN: Type inference failed for: r2v7 */
            /* JADX WARN: Type inference failed for: r2v8 */
            /* JADX WARN: Type inference failed for: r2v9 */
            /* JADX WARN: Type inference failed for: r3v0 */
            /* JADX WARN: Type inference failed for: r3v1 */
            /* JADX WARN: Type inference failed for: r3v10 */
            /* JADX WARN: Type inference failed for: r3v11 */
            /* JADX WARN: Type inference failed for: r3v2 */
            /* JADX WARN: Type inference failed for: r3v3, types: [androidx.compose.runtime.collection.MutableVector] */
            /* JADX WARN: Type inference failed for: r3v4 */
            /* JADX WARN: Type inference failed for: r3v5 */
            /* JADX WARN: Type inference failed for: r3v6, types: [androidx.compose.runtime.collection.MutableVector] */
            /* JADX WARN: Type inference failed for: r3v8 */
            /* JADX WARN: Type inference failed for: r3v9 */
            /* JADX WARN: Type inference failed for: r4v11 */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                NodeChain nodeChain = this.g.F;
                if ((nodeChain.e.i & 8) != 0) {
                    for (Modifier.Node node = nodeChain.d; node != null; node = node.j) {
                        if ((node.h & 8) != 0) {
                            ?? B = node;
                            ?? mutableVector = 0;
                            while (B != 0) {
                                if (B instanceof SemanticsModifierNode) {
                                    SemanticsModifierNode semanticsModifierNode = (SemanticsModifierNode) B;
                                    boolean t = semanticsModifierNode.getT();
                                    kotlin.jvm.internal.Ref.ObjectRef objectRef2 = objectRef;
                                    if (t) {
                                        SemanticsConfiguration semanticsConfiguration = new SemanticsConfiguration();
                                        objectRef2.f = semanticsConfiguration;
                                        semanticsConfiguration.h = true;
                                    }
                                    if (semanticsModifierNode.getS()) {
                                        ((SemanticsConfiguration) objectRef2.f).g = true;
                                    }
                                    semanticsModifierNode.m1((SemanticsConfiguration) objectRef2.f);
                                } else if ((B.h & 8) != 0 && (B instanceof DelegatingNode)) {
                                    Modifier.Node node2 = ((DelegatingNode) B).t;
                                    int i = 0;
                                    B = B;
                                    mutableVector = mutableVector;
                                    while (node2 != null) {
                                        if ((node2.h & 8) != 0) {
                                            i++;
                                            mutableVector = mutableVector;
                                            if (i == 1) {
                                                B = node2;
                                            } else {
                                                if (mutableVector == 0) {
                                                    mutableVector = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (B != 0) {
                                                    mutableVector.c(B);
                                                    B = 0;
                                                }
                                                mutableVector.c(node2);
                                            }
                                        }
                                        node2 = node2.k;
                                        B = B;
                                        mutableVector = mutableVector;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                B = DelegatableNodeKt.b(mutableVector);
                            }
                        }
                    }
                }
                return Unit.a;
            }
        });
        SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) objectRef.f;
        this.t = semanticsConfiguration;
        return semanticsConfiguration;
    }

    public final List w() {
        return this.l.a.g();
    }

    public final UsageByParent x() {
        return this.G.o.p;
    }

    public final UsageByParent y() {
        UsageByParent usageByParent;
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = this.G.p;
        return (lookaheadPassDelegate == null || (usageByParent = lookaheadPassDelegate.n) == null) ? UsageByParent.h : usageByParent;
    }

    public final LayoutNode z() {
        LayoutNode layoutNode = this.o;
        while (layoutNode != null && layoutNode.f) {
            layoutNode = layoutNode.o;
        }
        return layoutNode;
    }

    public LayoutNode(int i) {
        this(SemanticsModifierKt.a.addAndGet(1), (i & 1) == 0);
    }
}
