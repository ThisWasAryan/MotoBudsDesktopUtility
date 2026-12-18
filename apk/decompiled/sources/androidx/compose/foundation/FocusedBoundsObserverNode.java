package androidx.compose.foundation;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.modifier.ModifierLocalMap;
import androidx.compose.ui.modifier.ModifierLocalModifierNode;
import androidx.compose.ui.modifier.ModifierLocalModifierNodeKt;
import androidx.compose.ui.modifier.SingleLocalMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/FocusedBoundsObserverNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class FocusedBoundsObserverNode extends Modifier.Node implements ModifierLocalModifierNode {
    public Function1 s;
    public final Function1 t;
    public final SingleLocalMap u = ModifierLocalModifierNodeKt.a(new Pair(FocusedBoundsKt.a, new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.foundation.FocusedBoundsObserverNode$focusBoundsObserver$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object i(Object obj) {
            LayoutCoordinates layoutCoordinates = (LayoutCoordinates) obj;
            FocusedBoundsObserverNode focusedBoundsObserverNode = this.g;
            if (focusedBoundsObserverNode.r) {
                focusedBoundsObserverNode.s.i(layoutCoordinates);
                Function1 function1 = focusedBoundsObserverNode.r ? (Function1) focusedBoundsObserverNode.k(FocusedBoundsKt.a) : null;
                if (function1 != null) {
                    function1.i(layoutCoordinates);
                }
            }
            return Unit.a;
        }
    }));

    public FocusedBoundsObserverNode(Function1 function1) {
        this.s = function1;
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode
    public final ModifierLocalMap x0() {
        return this.u;
    }
}
