package androidx.compose.foundation.gestures;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.node.DelegatingNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollableGesturesNode;", "Landroidx/compose/ui/node/DelegatingNode;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class ScrollableGesturesNode extends DelegatingNode {
    public final DraggableNode A;
    public final ScrollingLogic u;
    public final NestedScrollDispatcher v;
    public final MutableInteractionSource w;
    public final ScrollDraggableState x;
    public final Function0 y;
    public final Function3 z;

    public ScrollableGesturesNode(ScrollingLogic scrollingLogic, Orientation orientation, boolean z, NestedScrollDispatcher nestedScrollDispatcher, MutableInteractionSource mutableInteractionSource) {
        this.u = scrollingLogic;
        this.v = nestedScrollDispatcher;
        this.w = mutableInteractionSource;
        N1(new MouseWheelScrollNode(scrollingLogic));
        ScrollDraggableState scrollDraggableState = new ScrollDraggableState();
        scrollDraggableState.a = scrollingLogic;
        scrollDraggableState.b = ScrollableKt.c;
        this.x = scrollDraggableState;
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: androidx.compose.foundation.gestures.ScrollableGesturesNode$startDragImmediately$1
            {
                super(0);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x0027  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z2;
                ScrollingLogic scrollingLogic2 = this.g.u;
                if (!scrollingLogic2.a.b() && !((Boolean) scrollingLogic2.g.getF()).booleanValue()) {
                    OverscrollEffect overscrollEffect = scrollingLogic2.c;
                    z2 = overscrollEffect != null ? overscrollEffect.d() : false;
                }
                return Boolean.valueOf(z2);
            }
        };
        this.y = function0;
        ScrollableGesturesNode$onDragStopped$1 scrollableGesturesNode$onDragStopped$1 = new ScrollableGesturesNode$onDragStopped$1(this, null);
        this.z = scrollableGesturesNode$onDragStopped$1;
        DraggableNode draggableNode = new DraggableNode(scrollDraggableState, ScrollableKt$CanDragCalculation$1.g, orientation, z, mutableInteractionSource, function0, ScrollableKt.b, scrollableGesturesNode$onDragStopped$1, false);
        N1(draggableNode);
        this.A = draggableNode;
    }
}
