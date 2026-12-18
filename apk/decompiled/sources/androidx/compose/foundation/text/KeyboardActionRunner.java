package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text/KeyboardActionRunner;", "Landroidx/compose/foundation/text/KeyboardActionScope;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class KeyboardActionRunner implements KeyboardActionScope {
    public final SoftwareKeyboardController a;
    public KeyboardActions b;
    public FocusManager c;

    public KeyboardActionRunner(SoftwareKeyboardController softwareKeyboardController) {
        this.a = softwareKeyboardController;
    }

    @Override // androidx.compose.foundation.text.KeyboardActionScope
    public final void a(int i) {
        SoftwareKeyboardController softwareKeyboardController;
        if (i == 6) {
            FocusManager focusManager = this.c;
            if (focusManager != null) {
                focusManager.k(1);
                return;
            } else {
                Intrinsics.f("focusManager");
                throw null;
            }
        }
        if (i != 5) {
            if (i != 7 || (softwareKeyboardController = this.a) == null) {
                return;
            }
            softwareKeyboardController.b();
            return;
        }
        FocusManager focusManager2 = this.c;
        if (focusManager2 != null) {
            focusManager2.k(2);
        } else {
            Intrinsics.f("focusManager");
            throw null;
        }
    }

    public final KeyboardActions b() {
        KeyboardActions keyboardActions = this.b;
        if (keyboardActions != null) {
            return keyboardActions;
        }
        Intrinsics.f("keyboardActions");
        throw null;
    }
}
