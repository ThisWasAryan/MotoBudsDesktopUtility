package androidx.compose.foundation.gestures;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/gestures/DraggableNode;", "Landroidx/compose/foundation/gestures/AbstractDraggableNode;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class DraggableNode extends AbstractDraggableNode {
    public DraggableState I;
    public Orientation J;
    public DragScope K;
    public final DraggableNode$abstractDragScope$1 L;
    public final PointerDirectionConfig M;

    /* JADX WARN: Type inference failed for: r9v2, types: [androidx.compose.foundation.gestures.DraggableNode$abstractDragScope$1] */
    public DraggableNode(DraggableState draggableState, Function1 function1, Orientation orientation, boolean z, MutableInteractionSource mutableInteractionSource, Function0 function0, Function3 function3, Function3 function4, boolean z2) {
        super(function1, z, mutableInteractionSource, function0, function3, function4, z2);
        this.I = draggableState;
        this.J = orientation;
        this.K = DraggableKt.a;
        this.L = new AbstractDragScope() { // from class: androidx.compose.foundation.gestures.DraggableNode$abstractDragScope$1
            @Override // androidx.compose.foundation.gestures.AbstractDragScope
            public final void a(long j) {
                DraggableNode draggableNode = this.a;
                draggableNode.K.b(draggableNode.J == Orientation.f ? Offset.e(j) : Offset.d(j));
            }
        };
        this.M = orientation == Orientation.f ? DragGestureDetectorKt.b : DragGestureDetectorKt.a;
    }

    @Override // androidx.compose.foundation.gestures.AbstractDraggableNode
    public final Object S1(Function2 function2, Continuation continuation) {
        Object objA = this.I.a(new DraggableNode$drag$2(this, function2, null), continuation);
        return objA == CoroutineSingletons.f ? objA : Unit.a;
    }

    @Override // androidx.compose.foundation.gestures.AbstractDraggableNode
    public final void T1(AbstractDragScope abstractDragScope, DragEvent.DragDelta dragDelta) {
        abstractDragScope.a(dragDelta.a);
    }

    @Override // androidx.compose.foundation.gestures.AbstractDraggableNode
    /* JADX INFO: renamed from: U1, reason: from getter */
    public final PointerDirectionConfig getM() {
        return this.M;
    }

    public final void V1(DraggableState draggableState, Function1 function1, Orientation orientation, boolean z, MutableInteractionSource mutableInteractionSource, Function0 function0, Function3 function3, Function3 function4, boolean z2) {
        boolean z3;
        boolean z4 = true;
        if (Intrinsics.a(this.I, draggableState)) {
            z3 = false;
        } else {
            this.I = draggableState;
            z3 = true;
        }
        this.u = function1;
        if (this.J != orientation) {
            this.J = orientation;
            z3 = true;
        }
        if (this.v != z) {
            this.v = z;
            if (!z) {
                R1();
            }
            z3 = true;
        }
        if (!Intrinsics.a(this.w, mutableInteractionSource)) {
            R1();
            this.w = mutableInteractionSource;
        }
        this.x = function0;
        this.y = function3;
        this.z = function4;
        if (this.A != z2) {
            this.A = z2;
        } else {
            z4 = z3;
        }
        if (z4) {
            this.F.A1();
        }
    }
}
