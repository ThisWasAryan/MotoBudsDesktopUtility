package androidx.compose.foundation.gestures;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/DraggableElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/gestures/DraggableNode;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class DraggableElement extends ModifierNodeElement<DraggableNode> {
    public final DraggableState f;
    public final Function1 g = DraggableKt$draggable$3.g;
    public final Orientation h;
    public final boolean i;
    public final MutableInteractionSource j;
    public final Function0 k;
    public final Function3 l;
    public final Function3 m;
    public final boolean n;

    public DraggableElement(DraggableState draggableState, Orientation orientation, boolean z, MutableInteractionSource mutableInteractionSource, Function0 function0, Function3 function3, Function3 function4, boolean z2) {
        this.f = draggableState;
        this.h = orientation;
        this.i = z;
        this.j = mutableInteractionSource;
        this.k = function0;
        this.l = function3;
        this.m = function4;
        this.n = z2;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node a() {
        return new DraggableNode(this.f, DraggableKt$draggable$3.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void d(Modifier.Node node) {
        ((DraggableNode) node).V1(this.f, DraggableKt$draggable$3.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && DraggableElement.class == obj.getClass()) {
            DraggableElement draggableElement = (DraggableElement) obj;
            if (Intrinsics.a(this.f, draggableElement.f) && this.h == draggableElement.h && this.i == draggableElement.i && Intrinsics.a(this.j, draggableElement.j) && this.k == draggableElement.k && this.l == draggableElement.l && this.m == draggableElement.m && this.n == draggableElement.n) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final int hashCode() {
        int iC = l.c((this.h.hashCode() + ((DraggableKt$draggable$3.g.hashCode() + (this.f.hashCode() * 31)) * 31)) * 31, 31, this.i);
        MutableInteractionSource mutableInteractionSource = this.j;
        return Boolean.hashCode(this.n) + ((this.m.hashCode() + ((this.l.hashCode() + ((this.k.hashCode() + ((iC + (mutableInteractionSource != null ? mutableInteractionSource.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }
}
