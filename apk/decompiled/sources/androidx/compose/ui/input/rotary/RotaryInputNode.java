package androidx.compose.ui.input.rotary;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/rotary/RotaryInputNode;", "Landroidx/compose/ui/input/rotary/RotaryInputModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class RotaryInputNode extends Modifier.Node implements RotaryInputModifierNode {
    public Function1 s;

    @Override // androidx.compose.ui.input.rotary.RotaryInputModifierNode
    public final boolean i0(RotaryScrollEvent rotaryScrollEvent) {
        Function1 function1 = this.s;
        if (function1 == null) {
            return false;
        }
        function1.i(rotaryScrollEvent);
        return Boolean.FALSE.booleanValue();
    }

    @Override // androidx.compose.ui.input.rotary.RotaryInputModifierNode
    public final boolean j0(RotaryScrollEvent rotaryScrollEvent) {
        return false;
    }
}
