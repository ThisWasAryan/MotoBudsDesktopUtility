package androidx.compose.foundation.gestures;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.node.ModifierNodeElement;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollableElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/gestures/ScrollableNode;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class ScrollableElement extends ModifierNodeElement<ScrollableNode> {
    public final ScrollableState f;
    public final Orientation g;
    public final OverscrollEffect h;
    public final boolean i;
    public final boolean j;
    public final FlingBehavior k;
    public final MutableInteractionSource l;
    public final BringIntoViewSpec m;

    public ScrollableElement(ScrollableState scrollableState, Orientation orientation, OverscrollEffect overscrollEffect, boolean z, boolean z2, FlingBehavior flingBehavior, MutableInteractionSource mutableInteractionSource, BringIntoViewSpec bringIntoViewSpec) {
        this.f = scrollableState;
        this.g = orientation;
        this.h = overscrollEffect;
        this.i = z;
        this.j = z2;
        this.k = flingBehavior;
        this.l = mutableInteractionSource;
        this.m = bringIntoViewSpec;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node a() {
        return new ScrollableNode(this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void d(Modifier.Node node) {
        ScrollableNode scrollableNode = (ScrollableNode) node;
        boolean z = scrollableNode.x;
        boolean z2 = this.i;
        if (z != z2) {
            scrollableNode.E.g = z2;
            scrollableNode.G.s = z2;
        }
        FlingBehavior flingBehavior = this.k;
        FlingBehavior flingBehavior2 = flingBehavior == null ? scrollableNode.C : flingBehavior;
        ScrollingLogic scrollingLogic = scrollableNode.D;
        NestedScrollDispatcher nestedScrollDispatcher = scrollableNode.B;
        ScrollableState scrollableState = this.f;
        scrollingLogic.a = scrollableState;
        Orientation orientation = this.g;
        scrollingLogic.b = orientation;
        OverscrollEffect overscrollEffect = this.h;
        scrollingLogic.c = overscrollEffect;
        boolean z3 = this.j;
        scrollingLogic.d = z3;
        scrollingLogic.e = flingBehavior2;
        scrollingLogic.f = nestedScrollDispatcher;
        ScrollableGesturesNode scrollableGesturesNode = scrollableNode.H;
        DraggableNode draggableNode = scrollableGesturesNode.A;
        ScrollDraggableState scrollDraggableState = scrollableGesturesNode.x;
        Function0 function0 = scrollableGesturesNode.y;
        Function3 function3 = ScrollableKt.b;
        Function3 function4 = scrollableGesturesNode.z;
        ScrollableKt$CanDragCalculation$1 scrollableKt$CanDragCalculation$1 = ScrollableKt$CanDragCalculation$1.g;
        MutableInteractionSource mutableInteractionSource = this.l;
        draggableNode.V1(scrollDraggableState, scrollableKt$CanDragCalculation$1, orientation, z2, mutableInteractionSource, function0, function3, function4, false);
        ContentInViewNode contentInViewNode = scrollableNode.F;
        contentInViewNode.s = orientation;
        contentInViewNode.t = scrollableState;
        contentInViewNode.u = z3;
        contentInViewNode.v = this.m;
        scrollableNode.u = scrollableState;
        scrollableNode.v = orientation;
        scrollableNode.w = overscrollEffect;
        scrollableNode.x = z2;
        scrollableNode.y = z3;
        scrollableNode.z = flingBehavior;
        scrollableNode.A = mutableInteractionSource;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollableElement)) {
            return false;
        }
        ScrollableElement scrollableElement = (ScrollableElement) obj;
        return Intrinsics.a(this.f, scrollableElement.f) && this.g == scrollableElement.g && Intrinsics.a(this.h, scrollableElement.h) && this.i == scrollableElement.i && this.j == scrollableElement.j && Intrinsics.a(this.k, scrollableElement.k) && Intrinsics.a(this.l, scrollableElement.l) && Intrinsics.a(this.m, scrollableElement.m);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final int hashCode() {
        int iHashCode = (this.g.hashCode() + (this.f.hashCode() * 31)) * 31;
        OverscrollEffect overscrollEffect = this.h;
        int iC = l.c(l.c((iHashCode + (overscrollEffect != null ? overscrollEffect.hashCode() : 0)) * 31, 31, this.i), 31, this.j);
        FlingBehavior flingBehavior = this.k;
        int iHashCode2 = (iC + (flingBehavior != null ? flingBehavior.hashCode() : 0)) * 31;
        MutableInteractionSource mutableInteractionSource = this.l;
        return this.m.hashCode() + ((iHashCode2 + (mutableInteractionSource != null ? mutableInteractionSource.hashCode() : 0)) * 31);
    }
}
