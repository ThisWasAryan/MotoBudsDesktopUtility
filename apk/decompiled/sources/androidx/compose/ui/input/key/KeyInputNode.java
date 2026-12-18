package androidx.compose.ui.input.key;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/key/KeyInputNode;", "Landroidx/compose/ui/input/key/KeyInputModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class KeyInputNode extends Modifier.Node implements KeyInputModifierNode {
    public Function1 s;
    public Function1 t;

    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    public final boolean A(android.view.KeyEvent keyEvent) {
        Function1 function1 = this.t;
        if (function1 != null) {
            return ((Boolean) function1.i(new KeyEvent(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    public final boolean e0(android.view.KeyEvent keyEvent) {
        Function1 function1 = this.s;
        if (function1 != null) {
            return ((Boolean) function1.i(new KeyEvent(keyEvent))).booleanValue();
        }
        return false;
    }
}
