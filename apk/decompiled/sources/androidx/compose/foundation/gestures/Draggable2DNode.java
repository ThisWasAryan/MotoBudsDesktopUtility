package androidx.compose.foundation.gestures;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/gestures/Draggable2DNode;", "Landroidx/compose/foundation/gestures/AbstractDraggableNode;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class Draggable2DNode extends AbstractDraggableNode {
    public Drag2DScope I;
    public final Draggable2DNode$abstractDragScope$1 J;
    public final DragGestureDetectorKt$BidirectionalPointerDirectionConfig$1 K;

    /* JADX WARN: Type inference failed for: r8v2, types: [androidx.compose.foundation.gestures.Draggable2DNode$abstractDragScope$1] */
    public Draggable2DNode() {
        super(null, false, null, null, null, null, false);
        this.I = Draggable2DKt.a;
        this.J = new AbstractDragScope() { // from class: androidx.compose.foundation.gestures.Draggable2DNode$abstractDragScope$1
            @Override // androidx.compose.foundation.gestures.AbstractDragScope
            public final void a(long j) {
                this.a.I.a();
            }
        };
        this.K = DragGestureDetectorKt.c;
    }

    @Override // androidx.compose.foundation.gestures.AbstractDraggableNode
    public final Object S1(Function2 function2, Continuation continuation) {
        new Draggable2DNode$drag$2(this, function2, null);
        throw null;
    }

    @Override // androidx.compose.foundation.gestures.AbstractDraggableNode
    public final void T1(AbstractDragScope abstractDragScope, DragEvent.DragDelta dragDelta) {
        abstractDragScope.a(dragDelta.a);
    }

    @Override // androidx.compose.foundation.gestures.AbstractDraggableNode
    /* JADX INFO: renamed from: U1 */
    public final PointerDirectionConfig getM() {
        return this.K;
    }
}
