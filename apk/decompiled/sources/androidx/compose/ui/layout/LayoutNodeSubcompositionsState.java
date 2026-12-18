package androidx.compose.ui.layout;

import android.view.ViewGroup;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ComposeNodeLifecycleCallback;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.CompositionImpl;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.ReusableComposition;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeKt;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.node.LookaheadDelegate;
import androidx.compose.ui.node.UiApplier;
import androidx.compose.ui.platform.Wrapper_androidKt;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.e3;
import defpackage.h9;
import defpackage.j;
import defpackage.wa;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;", "Landroidx/compose/runtime/ComposeNodeLifecycleCallback;", "NodeState", "PostLookaheadMeasureScopeImpl", "Scope", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LayoutNodeSubcompositionsState implements ComposeNodeLifecycleCallback {
    public final LayoutNode f;
    public CompositionContext g;
    public SubcomposeSlotReusePolicy h;
    public int i;
    public int j;
    public int s;
    public int t;
    public final HashMap k = new HashMap();
    public final HashMap l = new HashMap();
    public final Scope m = new Scope();
    public final PostLookaheadMeasureScopeImpl n = new PostLookaheadMeasureScopeImpl();
    public final HashMap o = new HashMap();
    public final SubcomposeSlotReusePolicy.SlotIdsSet p = new SubcomposeSlotReusePolicy.SlotIdsSet();
    public final LinkedHashMap q = new LinkedHashMap();
    public final MutableVector r = new MutableVector(new Object[16]);
    public final String u = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$NodeState;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class NodeState {
        public Object a;
        public Function2 b;
        public ReusableComposition c;
        public boolean d;
        public boolean e;
        public ParcelableSnapshotMutableState f;
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$PostLookaheadMeasureScopeImpl;", "Landroidx/compose/ui/layout/SubcomposeMeasureScope;", "Landroidx/compose/ui/layout/MeasureScope;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public final class PostLookaheadMeasureScopeImpl implements SubcomposeMeasureScope, MeasureScope {
        public final /* synthetic */ Scope f;

        public PostLookaheadMeasureScopeImpl() {
            this.f = LayoutNodeSubcompositionsState.this.m;
        }

        @Override // androidx.compose.ui.unit.FontScaling
        /* JADX INFO: renamed from: B0 */
        public final float getG() {
            return this.f.h;
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
        public final boolean D0() {
            return this.f.D0();
        }

        @Override // androidx.compose.ui.layout.SubcomposeMeasureScope
        public final List F(Object obj, Function2 function2) {
            LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = LayoutNodeSubcompositionsState.this;
            LayoutNode layoutNode = (LayoutNode) layoutNodeSubcompositionsState.l.get(obj);
            List listT = layoutNode != null ? layoutNode.t() : null;
            if (listT != null) {
                return listT;
            }
            HashMap map = layoutNodeSubcompositionsState.o;
            MutableVector mutableVector = layoutNodeSubcompositionsState.r;
            int i = mutableVector.h;
            int i2 = layoutNodeSubcompositionsState.j;
            if (i < i2) {
                j.x("Error: currentPostLookaheadIndex cannot be greater than the size of thepostLookaheadComposedSlotIds list.");
                return null;
            }
            if (i == i2) {
                mutableVector.c(obj);
            } else {
                mutableVector.r(i2, obj);
            }
            layoutNodeSubcompositionsState.j++;
            if (!map.containsKey(obj)) {
                layoutNodeSubcompositionsState.q.put(obj, layoutNodeSubcompositionsState.d(obj, function2));
                LayoutNode layoutNode2 = layoutNodeSubcompositionsState.f;
                if (layoutNode2.G.c == LayoutNode.LayoutState.h) {
                    layoutNode2.W(true);
                } else {
                    LayoutNode.X(layoutNode2, true, 2);
                }
            }
            LayoutNode layoutNode3 = (LayoutNode) map.get(obj);
            if (layoutNode3 == null) {
                return EmptyList.f;
            }
            List listH0 = layoutNode3.G.o.h0();
            int size = listH0.size();
            for (int i3 = 0; i3 < size; i3++) {
                LayoutNodeLayoutDelegate.this.b = true;
            }
            return listH0;
        }

        @Override // androidx.compose.ui.unit.Density
        public final float G0(float f) {
            return this.f.getF() * f;
        }

        @Override // androidx.compose.ui.unit.Density
        public final int U0(long j) {
            return this.f.U0(j);
        }

        @Override // androidx.compose.ui.layout.MeasureScope
        public final MeasureResult V(int i, int i2, Map map, Function1 function1) {
            return this.f.V(i, i2, map, function1);
        }

        @Override // androidx.compose.ui.unit.Density
        public final int b1(float f) {
            return this.f.b1(f);
        }

        @Override // androidx.compose.ui.unit.FontScaling
        public final long d(float f) {
            return this.f.d(f);
        }

        @Override // androidx.compose.ui.unit.Density
        public final long f(long j) {
            return this.f.f(j);
        }

        @Override // androidx.compose.ui.unit.Density
        /* JADX INFO: renamed from: getDensity */
        public final float getF() {
            return this.f.g;
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
        /* JADX INFO: renamed from: getLayoutDirection */
        public final LayoutDirection getF() {
            return this.f.f;
        }

        @Override // androidx.compose.ui.unit.FontScaling
        public final float h(long j) {
            return this.f.h(j);
        }

        @Override // androidx.compose.ui.unit.Density
        public final long l(float f) {
            return this.f.l(f);
        }

        @Override // androidx.compose.ui.unit.Density
        public final float n(int i) {
            return this.f.n(i);
        }

        @Override // androidx.compose.ui.unit.Density
        public final float o(float f) {
            return f / this.f.getF();
        }

        @Override // androidx.compose.ui.unit.Density
        public final float p1(long j) {
            return this.f.p1(j);
        }

        @Override // androidx.compose.ui.unit.Density
        public final long w(long j) {
            return this.f.w(j);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$Scope;", "Landroidx/compose/ui/layout/SubcomposeMeasureScope;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class Scope implements SubcomposeMeasureScope {
        public LayoutDirection f = LayoutDirection.g;
        public float g;
        public float h;

        public Scope() {
        }

        @Override // androidx.compose.ui.unit.FontScaling
        /* JADX INFO: renamed from: B0, reason: from getter */
        public final float getG() {
            return this.h;
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
        public final boolean D0() {
            LayoutNode.LayoutState layoutState = LayoutNodeSubcompositionsState.this.f.G.c;
            return layoutState == LayoutNode.LayoutState.i || layoutState == LayoutNode.LayoutState.g;
        }

        @Override // androidx.compose.ui.layout.SubcomposeMeasureScope
        public final List F(Object obj, Function2 function2) {
            LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = LayoutNodeSubcompositionsState.this;
            layoutNodeSubcompositionsState.b();
            LayoutNode layoutNode = layoutNodeSubcompositionsState.f;
            LayoutNode.LayoutState layoutState = layoutNode.G.c;
            LayoutNode.LayoutState layoutState2 = LayoutNode.LayoutState.h;
            LayoutNode.LayoutState layoutState3 = LayoutNode.LayoutState.f;
            if (layoutState != layoutState3 && layoutState != layoutState2 && layoutState != LayoutNode.LayoutState.g && layoutState != LayoutNode.LayoutState.i) {
                j.m("subcompose can only be used inside the measure or layout blocks");
                return null;
            }
            HashMap map = layoutNodeSubcompositionsState.l;
            Object objG = map.get(obj);
            if (objG == null) {
                objG = (LayoutNode) layoutNodeSubcompositionsState.o.remove(obj);
                if (objG != null) {
                    int i = layoutNodeSubcompositionsState.t;
                    if (i <= 0) {
                        j.m("Check failed.");
                        return null;
                    }
                    layoutNodeSubcompositionsState.t = i - 1;
                } else {
                    objG = layoutNodeSubcompositionsState.g(obj);
                    if (objG == null) {
                        int i2 = layoutNodeSubcompositionsState.i;
                        LayoutNode layoutNode2 = new LayoutNode(2);
                        layoutNode.s = true;
                        layoutNode.E(i2, layoutNode2);
                        layoutNode.s = false;
                        objG = layoutNode2;
                    }
                }
                map.put(obj, objG);
            }
            LayoutNode layoutNode3 = (LayoutNode) objG;
            if (CollectionsKt.B(layoutNodeSubcompositionsState.i, layoutNode.w()) != layoutNode3) {
                int iIndexOf = layoutNode.w().indexOf(layoutNode3);
                int i3 = layoutNodeSubcompositionsState.i;
                if (iIndexOf < i3) {
                    h9.j(obj, "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.", "Key \"");
                    return null;
                }
                if (i3 != iIndexOf) {
                    layoutNode.s = true;
                    layoutNode.O(iIndexOf, i3, 1);
                    layoutNode.s = false;
                }
            }
            layoutNodeSubcompositionsState.i++;
            layoutNodeSubcompositionsState.f(layoutNode3, obj, function2);
            return (layoutState == layoutState3 || layoutState == layoutState2) ? layoutNode3.t() : layoutNode3.s();
        }

        @Override // androidx.compose.ui.layout.MeasureScope
        public final MeasureResult V(final int i, final int i2, final Map map, final Function1 function1) {
            if ((i & (-16777216)) == 0 && ((-16777216) & i2) == 0) {
                final LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = LayoutNodeSubcompositionsState.this;
                return new MeasureResult() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$Scope$layout$1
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
                        LookaheadDelegate lookaheadDelegate;
                        LayoutNode layoutNode = layoutNodeSubcompositionsState.f;
                        boolean zD0 = this.D0();
                        Function1 function2 = function1;
                        if (!zD0 || (lookaheadDelegate = layoutNode.F.b.O) == null) {
                            function2.i(layoutNode.F.b.m);
                        } else {
                            function2.i(lookaheadDelegate.m);
                        }
                    }
                };
            }
            h9.g(wa.d(i, i2, "Size(", " x ", ") is out of range. Each dimension must be between 0 and 16777215."));
            return null;
        }

        @Override // androidx.compose.ui.unit.Density
        /* JADX INFO: renamed from: getDensity, reason: from getter */
        public final float getF() {
            return this.g;
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
        /* JADX INFO: renamed from: getLayoutDirection, reason: from getter */
        public final LayoutDirection getF() {
            return this.f;
        }
    }

    public LayoutNodeSubcompositionsState(LayoutNode layoutNode, SubcomposeSlotReusePolicy subcomposeSlotReusePolicy) {
        this.f = layoutNode;
        this.h = subcomposeSlotReusePolicy;
    }

    public final void a(int i) {
        boolean z = false;
        this.s = 0;
        LayoutNode layoutNode = this.f;
        int size = (layoutNode.w().size() - this.t) - 1;
        if (i <= size) {
            SubcomposeSlotReusePolicy.SlotIdsSet slotIdsSet = this.p;
            slotIdsSet.clear();
            LinkedHashSet linkedHashSet = slotIdsSet.f;
            HashMap map = this.k;
            if (i <= size) {
                int i2 = i;
                while (true) {
                    Object obj = map.get((LayoutNode) layoutNode.w().get(i2));
                    obj.getClass();
                    linkedHashSet.add(((NodeState) obj).a);
                    if (i2 == size) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.h.a(slotIdsSet);
            Snapshot snapshotA = Snapshot.Companion.a();
            try {
                Snapshot snapshotJ = snapshotA.j();
                boolean z2 = false;
                while (size >= i) {
                    try {
                        LayoutNode layoutNode2 = (LayoutNode) layoutNode.w().get(size);
                        Object obj2 = map.get(layoutNode2);
                        obj2.getClass();
                        NodeState nodeState = (NodeState) obj2;
                        Object obj3 = nodeState.a;
                        if (linkedHashSet.contains(obj3)) {
                            this.s++;
                            if (((Boolean) nodeState.f.getF()).booleanValue()) {
                                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode2.G;
                                LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate = layoutNodeLayoutDelegate.o;
                                LayoutNode.UsageByParent usageByParent = LayoutNode.UsageByParent.h;
                                measurePassDelegate.p = usageByParent;
                                LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate.p;
                                if (lookaheadPassDelegate != null) {
                                    lookaheadPassDelegate.n = usageByParent;
                                }
                                nodeState.f.setValue(Boolean.FALSE);
                                z2 = true;
                            }
                        } else {
                            layoutNode.s = true;
                            map.remove(layoutNode2);
                            ReusableComposition reusableComposition = nodeState.c;
                            if (reusableComposition != null) {
                                reusableComposition.b();
                            }
                            layoutNode.U(size, 1);
                            layoutNode.s = false;
                        }
                        this.l.remove(obj3);
                        size--;
                    } catch (Throwable th) {
                        Snapshot.p(snapshotJ);
                        throw th;
                    }
                }
                Snapshot.p(snapshotJ);
                snapshotA.c();
                z = z2;
            } catch (Throwable th2) {
                snapshotA.c();
                throw th2;
            }
        }
        if (z) {
            Snapshot.Companion.d();
        }
        b();
    }

    public final void b() {
        int size = this.f.w().size();
        HashMap map = this.k;
        if (map.size() != size) {
            j.o("Inconsistency between the count of nodes tracked by the state (", map.size(), ") and the children count on the SubcomposeLayout (", size, "). Are you trying to use the state of the disposed SubcomposeLayout?");
            return;
        }
        if ((size - this.s) - this.t < 0) {
            StringBuilder sbP = e3.p("Incorrect state. Total children ", size, ". Reusable children ");
            sbP.append(this.s);
            sbP.append(". Precomposed children ");
            j.h(this.t, sbP);
            return;
        }
        HashMap map2 = this.o;
        if (map2.size() == this.t) {
            return;
        }
        throw new IllegalArgumentException(("Incorrect state. Precomposed children " + this.t + ". Map size " + map2.size()).toString());
    }

    public final void c(boolean z) {
        this.t = 0;
        this.o.clear();
        LayoutNode layoutNode = this.f;
        int size = layoutNode.w().size();
        if (this.s != size) {
            this.s = size;
            Snapshot snapshotA = Snapshot.Companion.a();
            try {
                Snapshot snapshotJ = snapshotA.j();
                for (int i = 0; i < size; i++) {
                    try {
                        LayoutNode layoutNode2 = (LayoutNode) layoutNode.w().get(i);
                        NodeState nodeState = (NodeState) this.k.get(layoutNode2);
                        if (nodeState != null && ((Boolean) nodeState.f.getF()).booleanValue()) {
                            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode2.G;
                            LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate = layoutNodeLayoutDelegate.o;
                            LayoutNode.UsageByParent usageByParent = LayoutNode.UsageByParent.h;
                            measurePassDelegate.p = usageByParent;
                            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate.p;
                            if (lookaheadPassDelegate != null) {
                                lookaheadPassDelegate.n = usageByParent;
                            }
                            if (z) {
                                ReusableComposition reusableComposition = nodeState.c;
                                if (reusableComposition != null) {
                                    reusableComposition.deactivate();
                                }
                                nodeState.f = SnapshotStateKt.e(Boolean.FALSE, StructuralEqualityPolicy.a);
                            } else {
                                nodeState.f.setValue(Boolean.FALSE);
                            }
                            nodeState.a = SubcomposeLayoutKt.a;
                        }
                    } catch (Throwable th) {
                        Snapshot.p(snapshotJ);
                        throw th;
                    }
                }
                Snapshot.p(snapshotJ);
                snapshotA.c();
                this.l.clear();
            } catch (Throwable th2) {
                snapshotA.c();
                throw th2;
            }
        }
        b();
    }

    public final SubcomposeLayoutState.PrecomposedSlotHandle d(final Object obj, Function2 function2) {
        LayoutNode layoutNode = this.f;
        if (!layoutNode.K()) {
            return new LayoutNodeSubcompositionsState$precompose$1();
        }
        b();
        if (!this.l.containsKey(obj)) {
            this.q.remove(obj);
            HashMap map = this.o;
            Object objG = map.get(obj);
            if (objG == null) {
                objG = g(obj);
                if (objG != null) {
                    int iIndexOf = layoutNode.w().indexOf(objG);
                    int size = layoutNode.w().size();
                    layoutNode.s = true;
                    layoutNode.O(iIndexOf, size, 1);
                    layoutNode.s = false;
                    this.t++;
                } else {
                    int size2 = layoutNode.w().size();
                    LayoutNode layoutNode2 = new LayoutNode(2);
                    layoutNode.s = true;
                    layoutNode.E(size2, layoutNode2);
                    layoutNode.s = false;
                    this.t++;
                    objG = layoutNode2;
                }
                map.put(obj, objG);
            }
            f((LayoutNode) objG, obj, function2);
        }
        return new SubcomposeLayoutState.PrecomposedSlotHandle() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$precompose$2
            @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
            public final int a() {
                LayoutNode layoutNode3 = (LayoutNode) this.a.o.get(obj);
                if (layoutNode3 != null) {
                    return layoutNode3.u().size();
                }
                return 0;
            }

            @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
            public final void b() {
                LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.a;
                LayoutNode layoutNode3 = layoutNodeSubcompositionsState.f;
                layoutNodeSubcompositionsState.b();
                LayoutNode layoutNode4 = (LayoutNode) layoutNodeSubcompositionsState.o.remove(obj);
                if (layoutNode4 != null) {
                    if (layoutNodeSubcompositionsState.t <= 0) {
                        j.m("No pre-composed items to dispose");
                        return;
                    }
                    int iIndexOf2 = layoutNode3.w().indexOf(layoutNode4);
                    int size3 = layoutNode3.w().size();
                    int i = layoutNodeSubcompositionsState.t;
                    if (iIndexOf2 < size3 - i) {
                        j.m("Item is not in pre-composed item range");
                        return;
                    }
                    layoutNodeSubcompositionsState.s++;
                    layoutNodeSubcompositionsState.t = i - 1;
                    int size4 = (layoutNode3.w().size() - layoutNodeSubcompositionsState.t) - layoutNodeSubcompositionsState.s;
                    layoutNode3.s = true;
                    layoutNode3.O(iIndexOf2, size4, 1);
                    layoutNode3.s = false;
                    layoutNodeSubcompositionsState.a(size4);
                }
            }

            @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
            public final void c(long j, int i) {
                LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.a;
                LayoutNode layoutNode3 = (LayoutNode) layoutNodeSubcompositionsState.o.get(obj);
                if (layoutNode3 == null || !layoutNode3.K()) {
                    return;
                }
                int size3 = layoutNode3.u().size();
                if (i < 0 || i >= size3) {
                    h9.c(i, size3, ") is out of bound of [0, ", "Index (");
                    return;
                }
                if (layoutNode3.L()) {
                    j.x("Pre-measure called on node that is not placed");
                    return;
                }
                LayoutNode layoutNode4 = layoutNodeSubcompositionsState.f;
                layoutNode4.s = true;
                LayoutNodeKt.a(layoutNode3).c((LayoutNode) layoutNode3.u().get(i), j);
                layoutNode4.s = false;
            }
        };
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public final void e() {
        LayoutNode layoutNode = this.f;
        layoutNode.s = true;
        HashMap map = this.k;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ReusableComposition reusableComposition = ((NodeState) it.next()).c;
            if (reusableComposition != null) {
                reusableComposition.b();
            }
        }
        layoutNode.T();
        layoutNode.s = false;
        map.clear();
        this.l.clear();
        this.t = 0;
        this.s = 0;
        this.o.clear();
        b();
    }

    public final void f(LayoutNode layoutNode, Object obj, Function2 function2) {
        HashMap map = this.k;
        Object obj2 = map.get(layoutNode);
        Object obj3 = obj2;
        if (obj2 == null) {
            ComposableLambdaImpl composableLambdaImpl = ComposableSingletons$SubcomposeLayoutKt.a;
            NodeState nodeState = new NodeState();
            nodeState.a = obj;
            nodeState.b = composableLambdaImpl;
            nodeState.c = null;
            nodeState.f = SnapshotStateKt.e(Boolean.TRUE, StructuralEqualityPolicy.a);
            map.put(layoutNode, nodeState);
            obj3 = nodeState;
        }
        final NodeState nodeState2 = (NodeState) obj3;
        ReusableComposition reusableComposition = nodeState2.c;
        boolean zP = reusableComposition != null ? reusableComposition.p() : true;
        if (nodeState2.b != function2 || zP || nodeState2.d) {
            nodeState2.b = function2;
            Snapshot snapshotA = Snapshot.Companion.a();
            try {
                Snapshot snapshotJ = snapshotA.j();
                try {
                    LayoutNode layoutNode2 = this.f;
                    layoutNode2.s = true;
                    final Function2 function3 = nodeState2.b;
                    ReusableComposition compositionImpl = nodeState2.c;
                    CompositionContext compositionContext = this.g;
                    if (compositionContext == null) {
                        throw new IllegalStateException("parent composition reference not set");
                    }
                    boolean z = nodeState2.e;
                    ComposableLambdaImpl composableLambdaImpl2 = new ComposableLambdaImpl(-1750409193, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$subcompose$3$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj4, Object obj5) {
                            Composer composer = (Composer) obj4;
                            if ((((Number) obj5).intValue() & 11) == 2 && composer.r()) {
                                composer.v();
                            } else {
                                Boolean bool = (Boolean) nodeState2.f.getF();
                                boolean zBooleanValue = bool.booleanValue();
                                composer.m(bool);
                                boolean zC = composer.c(zBooleanValue);
                                if (zBooleanValue) {
                                    function3.invoke(composer, 0);
                                } else {
                                    composer.n(zC);
                                }
                                composer.d();
                            }
                            return Unit.a;
                        }
                    }, true);
                    if (compositionImpl == null || compositionImpl.getX()) {
                        ViewGroup.LayoutParams layoutParams = Wrapper_androidKt.a;
                        compositionImpl = new CompositionImpl(compositionContext, new UiApplier(layoutNode));
                    }
                    if (z) {
                        compositionImpl.r(composableLambdaImpl2);
                    } else {
                        compositionImpl.m(composableLambdaImpl2);
                    }
                    nodeState2.c = compositionImpl;
                    nodeState2.e = false;
                    layoutNode2.s = false;
                    Snapshot.p(snapshotJ);
                    snapshotA.c();
                    nodeState2.d = false;
                } catch (Throwable th) {
                    Snapshot.p(snapshotJ);
                    throw th;
                }
            } catch (Throwable th2) {
                snapshotA.c();
                throw th2;
            }
        }
    }

    public final LayoutNode g(Object obj) {
        HashMap map;
        int i;
        if (this.s == 0) {
            return null;
        }
        LayoutNode layoutNode = this.f;
        int size = layoutNode.w().size() - this.t;
        int i2 = size - this.s;
        int i3 = size - 1;
        int i4 = i3;
        while (true) {
            map = this.k;
            if (i4 < i2) {
                i = -1;
                break;
            }
            Object obj2 = map.get((LayoutNode) layoutNode.w().get(i4));
            obj2.getClass();
            if (Intrinsics.a(((NodeState) obj2).a, obj)) {
                i = i4;
                break;
            }
            i4--;
        }
        if (i == -1) {
            while (true) {
                if (i3 < i2) {
                    i4 = i3;
                    break;
                }
                Object obj3 = map.get((LayoutNode) layoutNode.w().get(i3));
                obj3.getClass();
                NodeState nodeState = (NodeState) obj3;
                Object obj4 = nodeState.a;
                if (obj4 == SubcomposeLayoutKt.a || this.h.b(obj, obj4)) {
                    nodeState.a = obj;
                    i4 = i3;
                    i = i4;
                    break;
                }
                i3--;
            }
        }
        if (i == -1) {
            return null;
        }
        if (i4 != i2) {
            layoutNode.s = true;
            layoutNode.O(i4, i2, 1);
            layoutNode.s = false;
        }
        this.s--;
        LayoutNode layoutNode2 = (LayoutNode) layoutNode.w().get(i2);
        Object obj5 = map.get(layoutNode2);
        obj5.getClass();
        NodeState nodeState2 = (NodeState) obj5;
        nodeState2.f = SnapshotStateKt.e(Boolean.TRUE, StructuralEqualityPolicy.a);
        nodeState2.e = true;
        nodeState2.d = true;
        return layoutNode2;
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public final void h() {
        c(true);
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public final void p() {
        c(false);
    }
}
