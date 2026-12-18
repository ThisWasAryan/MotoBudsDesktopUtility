package androidx.compose.ui.node;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.BuildDrawCacheParams;
import androidx.compose.ui.draw.DrawCacheModifier;
import androidx.compose.ui.draw.DrawModifier;
import androidx.compose.ui.focus.FocusEventModifier;
import androidx.compose.ui.focus.FocusEventModifierNode;
import androidx.compose.ui.focus.FocusOrderModifier;
import androidx.compose.ui.focus.FocusProperties;
import androidx.compose.ui.focus.FocusPropertiesModifierNode;
import androidx.compose.ui.focus.FocusRequesterModifier;
import androidx.compose.ui.focus.FocusRequesterModifierNode;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputModifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.OnGloballyPositionedModifier;
import androidx.compose.ui.layout.OnPlacedModifier;
import androidx.compose.ui.layout.OnRemeasuredModifier;
import androidx.compose.ui.layout.ParentDataModifier;
import androidx.compose.ui.layout.RemeasurementModifier;
import androidx.compose.ui.modifier.BackwardsCompatLocalMap;
import androidx.compose.ui.modifier.EmptyMap;
import androidx.compose.ui.modifier.ModifierLocal;
import androidx.compose.ui.modifier.ModifierLocalConsumer;
import androidx.compose.ui.modifier.ModifierLocalManager;
import androidx.compose.ui.modifier.ModifierLocalMap;
import androidx.compose.ui.modifier.ModifierLocalModifierNode;
import androidx.compose.ui.modifier.ModifierLocalProvider;
import androidx.compose.ui.modifier.ModifierLocalReadScope;
import androidx.compose.ui.modifier.ProvidableModifierLocal;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsModifier;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.j;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\r2\u00020\u000e2\u00020\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/node/BackwardsCompatNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "Landroidx/compose/ui/modifier/ModifierLocalReadScope;", "Landroidx/compose/ui/node/ParentDataModifierNode;", "Landroidx/compose/ui/node/LayoutAwareModifierNode;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "Landroidx/compose/ui/focus/FocusPropertiesModifierNode;", "Landroidx/compose/ui/focus/FocusRequesterModifierNode;", "Landroidx/compose/ui/node/OwnerScope;", "Landroidx/compose/ui/draw/BuildDrawCacheParams;", "Landroidx/compose/ui/Modifier$Node;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BackwardsCompatNode extends Modifier.Node implements LayoutModifierNode, DrawModifierNode, SemanticsModifierNode, PointerInputModifierNode, ModifierLocalModifierNode, ModifierLocalReadScope, ParentDataModifierNode, LayoutAwareModifierNode, GlobalPositionAwareModifierNode, FocusEventModifierNode, FocusPropertiesModifierNode, FocusRequesterModifierNode, OwnerScope, BuildDrawCacheParams {
    public Modifier.Element s;
    public boolean t;
    public BackwardsCompatLocalMap u;
    public HashSet v;
    public LayoutCoordinates w;

    @Override // androidx.compose.ui.Modifier.Node
    public final void G1() {
        N1(true);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void H1() {
        O1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [androidx.compose.ui.node.BackwardsCompatNode$initializeModifier$3] */
    public final void N1(boolean z) {
        if (!this.r) {
            j.m("initializeModifier called on unattached node");
            return;
        }
        Modifier.Element element = this.s;
        if ((this.h & 32) != 0) {
            if (element instanceof ModifierLocalConsumer) {
                DelegatableNodeKt.f(this).n(new Function0<Unit>() { // from class: androidx.compose.ui.node.BackwardsCompatNode$initializeModifier$2
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        this.g.P1();
                        return Unit.a;
                    }
                });
            }
            if (element instanceof ModifierLocalProvider) {
                ModifierLocalProvider modifierLocalProvider = (ModifierLocalProvider) element;
                BackwardsCompatLocalMap backwardsCompatLocalMap = this.u;
                if (backwardsCompatLocalMap == null || !backwardsCompatLocalMap.a(modifierLocalProvider.getKey())) {
                    BackwardsCompatLocalMap backwardsCompatLocalMap2 = new BackwardsCompatLocalMap();
                    backwardsCompatLocalMap2.a = modifierLocalProvider;
                    this.u = backwardsCompatLocalMap2;
                    if (BackwardsCompatNodeKt.a(this)) {
                        ModifierLocalManager modifierLocalManager = DelegatableNodeKt.f(this).getModifierLocalManager();
                        ProvidableModifierLocal key = modifierLocalProvider.getKey();
                        modifierLocalManager.b.c(this);
                        modifierLocalManager.c.c(key);
                        modifierLocalManager.a();
                    }
                } else {
                    backwardsCompatLocalMap.a = modifierLocalProvider;
                    ModifierLocalManager modifierLocalManager2 = DelegatableNodeKt.f(this).getModifierLocalManager();
                    ProvidableModifierLocal key2 = modifierLocalProvider.getKey();
                    modifierLocalManager2.b.c(this);
                    modifierLocalManager2.c.c(key2);
                    modifierLocalManager2.a();
                }
            }
        }
        if ((this.h & 4) != 0) {
            if (element instanceof DrawCacheModifier) {
                this.t = true;
            }
            if (!z) {
                DelegatableNodeKt.d(this, 2).n1();
            }
        }
        if ((this.h & 2) != 0) {
            if (BackwardsCompatNodeKt.a(this)) {
                NodeCoordinator nodeCoordinator = this.m;
                nodeCoordinator.getClass();
                ((LayoutModifierNodeCoordinator) nodeCoordinator).N = this;
                OwnedLayer ownedLayer = nodeCoordinator.F;
                if (ownedLayer != null) {
                    ownedLayer.invalidate();
                }
            }
            if (!z) {
                DelegatableNodeKt.d(this, 2).n1();
                DelegatableNodeKt.e(this).H();
            }
        }
        if (element instanceof RemeasurementModifier) {
            ((RemeasurementModifier) element).C0(DelegatableNodeKt.e(this));
        }
        if ((this.h & 128) != 0) {
            if ((element instanceof OnRemeasuredModifier) && BackwardsCompatNodeKt.a(this)) {
                DelegatableNodeKt.e(this).H();
            }
            if (element instanceof OnPlacedModifier) {
                this.w = null;
                if (BackwardsCompatNodeKt.a(this)) {
                    DelegatableNodeKt.f(this).r(new Owner.OnLayoutCompletedListener() { // from class: androidx.compose.ui.node.BackwardsCompatNode$initializeModifier$3
                        @Override // androidx.compose.ui.node.Owner.OnLayoutCompletedListener
                        public final void b() {
                            BackwardsCompatNode backwardsCompatNode = this.f;
                            if (backwardsCompatNode.w == null) {
                                backwardsCompatNode.g(DelegatableNodeKt.d(backwardsCompatNode, 128));
                            }
                        }
                    });
                }
            }
        }
        if ((this.h & 256) != 0 && (element instanceof OnGloballyPositionedModifier) && BackwardsCompatNodeKt.a(this)) {
            DelegatableNodeKt.e(this).H();
        }
        if (element instanceof FocusRequesterModifier) {
            ((FocusRequesterModifier) element).q0().a.c(this);
        }
        if ((this.h & 16) != 0 && (element instanceof PointerInputModifier)) {
            ((PointerInputModifier) element).getI().a = this.m;
        }
        if ((this.h & 8) != 0) {
            DelegatableNodeKt.f(this).p();
        }
    }

    public final void O1() {
        if (!this.r) {
            j.m("unInitializeModifier called on unattached node");
            return;
        }
        Modifier.Element element = this.s;
        if ((this.h & 32) != 0) {
            if (element instanceof ModifierLocalProvider) {
                ModifierLocalManager modifierLocalManager = DelegatableNodeKt.f(this).getModifierLocalManager();
                ProvidableModifierLocal key = ((ModifierLocalProvider) element).getKey();
                modifierLocalManager.d.c(DelegatableNodeKt.e(this));
                modifierLocalManager.e.c(key);
                modifierLocalManager.a();
            }
            if (element instanceof ModifierLocalConsumer) {
                ((ModifierLocalConsumer) element).b0(BackwardsCompatNodeKt.a);
            }
        }
        if ((this.h & 8) != 0) {
            DelegatableNodeKt.f(this).p();
        }
        if (element instanceof FocusRequesterModifier) {
            ((FocusRequesterModifier) element).q0().a.o(this);
        }
    }

    @Override // androidx.compose.ui.node.OwnerScope
    public final boolean P() {
        return this.r;
    }

    public final void P1() {
        if (this.r) {
            this.v.clear();
            OwnerSnapshotObserver snapshotObserver = DelegatableNodeKt.f(this).getSnapshotObserver();
            BackwardsCompatNodeKt$DetachedModifierLocalReadScope$1 backwardsCompatNodeKt$DetachedModifierLocalReadScope$1 = BackwardsCompatNodeKt.a;
            snapshotObserver.b(this, BackwardsCompatNodeKt$updateModifierLocalConsumer$1.g, new Function0<Unit>() { // from class: androidx.compose.ui.node.BackwardsCompatNode$updateModifierLocalConsumer$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    BackwardsCompatNode backwardsCompatNode = this.g;
                    Modifier.Element element = backwardsCompatNode.s;
                    element.getClass();
                    ((ModifierLocalConsumer) element).b0(backwardsCompatNode);
                    return Unit.a;
                }
            });
        }
    }

    @Override // androidx.compose.ui.focus.FocusPropertiesModifierNode
    public final void W(FocusProperties focusProperties) {
        Modifier.Element element = this.s;
        if (element instanceof FocusOrderModifier) {
            ((FocusOrderModifier) element).y1();
        } else {
            j.m("applyFocusProperties called on wrong node");
        }
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int b(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        Modifier.Element element = this.s;
        element.getClass();
        return ((LayoutModifier) element).b(lookaheadCapablePlaceable, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    public final void c(long j) {
        Modifier.Element element = this.s;
        if (element instanceof OnRemeasuredModifier) {
            ((OnRemeasuredModifier) element).c(j);
        }
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int e(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        Modifier.Element element = this.s;
        element.getClass();
        return ((LayoutModifier) element).e(lookaheadCapablePlaceable, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final boolean f1() {
        Modifier.Element element = this.s;
        element.getClass();
        ((PointerInputModifier) element).getI().getClass();
        return true;
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    public final void g(LayoutCoordinates layoutCoordinates) {
        this.w = layoutCoordinates;
        Modifier.Element element = this.s;
        if (element instanceof OnPlacedModifier) {
            ((OnPlacedModifier) element).g(layoutCoordinates);
        }
    }

    @Override // androidx.compose.ui.draw.BuildDrawCacheParams
    public final Density getDensity() {
        return DelegatableNodeKt.e(this).y;
    }

    @Override // androidx.compose.ui.draw.BuildDrawCacheParams
    public final LayoutDirection getLayoutDirection() {
        return DelegatableNodeKt.e(this).z;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int i(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        Modifier.Element element = this.s;
        element.getClass();
        return ((LayoutModifier) element).i(lookaheadCapablePlaceable, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int j(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        Modifier.Element element = this.s;
        element.getClass();
        return ((LayoutModifier) element).j(lookaheadCapablePlaceable, intrinsicMeasurable, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [androidx.compose.ui.Modifier$Node] */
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
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode, androidx.compose.ui.modifier.ModifierLocalReadScope
    public final Object k(ModifierLocal modifierLocal) {
        NodeChain nodeChain;
        this.v.add(modifierLocal);
        Modifier.Node node = this.f;
        if (!node.r) {
            j.m("visitAncestors called on an unattached node");
            return null;
        }
        Modifier.Node node2 = node.j;
        LayoutNode layoutNodeE = DelegatableNodeKt.e(this);
        while (layoutNodeE != null) {
            if ((layoutNodeE.F.e.i & 32) != 0) {
                while (node2 != null) {
                    if ((node2.h & 32) != 0) {
                        ?? B = node2;
                        ?? mutableVector = 0;
                        while (B != 0) {
                            if (B instanceof ModifierLocalModifierNode) {
                                ModifierLocalModifierNode modifierLocalModifierNode = (ModifierLocalModifierNode) B;
                                if (modifierLocalModifierNode.x0().a(modifierLocal)) {
                                    return modifierLocalModifierNode.x0().b(modifierLocal);
                                }
                            } else if ((B.h & 32) != 0 && (B instanceof DelegatingNode)) {
                                Modifier.Node node3 = ((DelegatingNode) B).t;
                                int i = 0;
                                B = B;
                                mutableVector = mutableVector;
                                while (node3 != null) {
                                    if ((node3.h & 32) != 0) {
                                        i++;
                                        mutableVector = mutableVector;
                                        if (i == 1) {
                                            B = node3;
                                        } else {
                                            if (mutableVector == 0) {
                                                mutableVector = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (B != 0) {
                                                mutableVector.c(B);
                                                B = 0;
                                            }
                                            mutableVector.c(node3);
                                        }
                                    }
                                    node3 = node3.k;
                                    B = B;
                                    mutableVector = mutableVector;
                                }
                                if (i == 1) {
                                }
                            }
                            B = DelegatableNodeKt.b(mutableVector);
                        }
                    }
                    node2 = node2.j;
                }
            }
            layoutNodeE = layoutNodeE.z();
            node2 = (layoutNodeE == null || (nodeChain = layoutNodeE.F) == null) ? null : nodeChain.d;
        }
        return modifierLocal.a.invoke();
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void k0(PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j) {
        Modifier.Element element = this.s;
        element.getClass();
        ((PointerInputModifier) element).getI().c(pointerEvent, pointerEventPass);
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void m1(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        Modifier.Element element = this.s;
        element.getClass();
        SemanticsConfiguration semanticsConfigurationU1 = ((SemanticsModifier) element).u1();
        semanticsPropertyReceiver.getClass();
        SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) semanticsPropertyReceiver;
        LinkedHashMap linkedHashMap = semanticsConfiguration.f;
        if (semanticsConfigurationU1.g) {
            semanticsConfiguration.g = true;
        }
        if (semanticsConfigurationU1.h) {
            semanticsConfiguration.h = true;
        }
        for (Map.Entry entry : semanticsConfigurationU1.f.entrySet()) {
            SemanticsPropertyKey semanticsPropertyKey = (SemanticsPropertyKey) entry.getKey();
            Object value = entry.getValue();
            if (!linkedHashMap.containsKey(semanticsPropertyKey)) {
                linkedHashMap.put(semanticsPropertyKey, value);
            } else if (value instanceof AccessibilityAction) {
                Object obj = linkedHashMap.get(semanticsPropertyKey);
                obj.getClass();
                AccessibilityAction accessibilityAction = (AccessibilityAction) obj;
                String str = accessibilityAction.a;
                if (str == null) {
                    str = ((AccessibilityAction) value).a;
                }
                Function function = accessibilityAction.b;
                if (function == null) {
                    function = ((AccessibilityAction) value).b;
                }
                linkedHashMap.put(semanticsPropertyKey, new AccessibilityAction(str, function));
            }
        }
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void n0() {
        Modifier.Element element = this.s;
        element.getClass();
        ((PointerInputModifier) element).getI().b();
    }

    @Override // androidx.compose.ui.node.ParentDataModifierNode
    public final Object p(Density density, Object obj) {
        Modifier.Element element = this.s;
        element.getClass();
        return ((ParentDataModifier) element).p(density, obj);
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void r(LayoutNodeDrawScope layoutNodeDrawScope) {
        Modifier.Element element = this.s;
        element.getClass();
        DrawModifier drawModifier = (DrawModifier) element;
        if (this.t && (element instanceof DrawCacheModifier)) {
            final Modifier.Element element2 = this.s;
            if (element2 instanceof DrawCacheModifier) {
                OwnerSnapshotObserver snapshotObserver = DelegatableNodeKt.f(this).getSnapshotObserver();
                BackwardsCompatNodeKt$DetachedModifierLocalReadScope$1 backwardsCompatNodeKt$DetachedModifierLocalReadScope$1 = BackwardsCompatNodeKt.a;
                snapshotObserver.b(this, BackwardsCompatNodeKt$onDrawCacheReadsChanged$1.g, new Function0<Unit>(this) { // from class: androidx.compose.ui.node.BackwardsCompatNode$updateDrawCache$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        ((DrawCacheModifier) this.g).K0();
                        return Unit.a;
                    }
                });
            }
            this.t = false;
        }
        drawModifier.r(layoutNodeDrawScope);
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void r0() {
        this.t = true;
        DrawModifierNodeKt.a(this);
    }

    @Override // androidx.compose.ui.focus.FocusEventModifierNode
    public final void s(FocusStateImpl focusStateImpl) {
        Modifier.Element element = this.s;
        if (element instanceof FocusEventModifier) {
            ((FocusEventModifier) element).s(focusStateImpl);
        } else {
            j.m("onFocusEvent called on wrong node");
        }
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void s0() {
        Modifier.Element element = this.s;
        element.getClass();
        ((PointerInputModifier) element).getI().getClass();
    }

    @Override // androidx.compose.ui.draw.BuildDrawCacheParams
    public final long t() {
        return IntSizeKt.c(DelegatableNodeKt.d(this, 128).h);
    }

    public final String toString() {
        return this.s.toString();
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult v(MeasureScope measureScope, Measurable measurable, long j) {
        Modifier.Element element = this.s;
        element.getClass();
        return ((LayoutModifier) element).v(measureScope, measurable, j);
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public final void x(NodeCoordinator nodeCoordinator) {
        Modifier.Element element = this.s;
        element.getClass();
        ((OnGloballyPositionedModifier) element).x(nodeCoordinator);
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode
    public final ModifierLocalMap x0() {
        BackwardsCompatLocalMap backwardsCompatLocalMap = this.u;
        return backwardsCompatLocalMap != null ? backwardsCompatLocalMap : EmptyMap.a;
    }
}
