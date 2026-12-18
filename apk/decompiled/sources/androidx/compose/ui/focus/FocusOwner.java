package androidx.compose.ui.focus;

import android.view.KeyEvent;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.input.rotary.RotaryScrollEvent;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/focus/FocusOwner;", "Landroidx/compose/ui/focus/FocusManager;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public interface FocusOwner extends FocusManager {
    void a(LayoutDirection layoutDirection);

    void b(FocusEventModifierNode focusEventModifierNode);

    void c(FocusTargetNode focusTargetNode);

    /* JADX INFO: renamed from: d */
    FocusOwnerImpl$modifier$1 getD();

    void e();

    boolean f(RotaryScrollEvent rotaryScrollEvent);

    void g(boolean z, boolean z2);

    /* JADX INFO: renamed from: h */
    FocusTransactionManager getC();

    void i(FocusPropertiesModifierNode focusPropertiesModifierNode);

    Rect j();

    boolean l(KeyEvent keyEvent);

    void m();

    boolean o(KeyEvent keyEvent);
}
