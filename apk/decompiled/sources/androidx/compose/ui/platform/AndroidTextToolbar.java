package androidx.compose.ui.platform;

import android.view.ActionMode;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.platform.actionmodecallback.FloatingTextActionModeCallback;
import androidx.compose.ui.platform.actionmodecallback.TextActionModeCallback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/platform/AndroidTextToolbar;", "Landroidx/compose/ui/platform/TextToolbar;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class AndroidTextToolbar implements TextToolbar {
    public final AndroidComposeView a;
    public ActionMode b;
    public final TextActionModeCallback c = new TextActionModeCallback(new Function0<Unit>() { // from class: androidx.compose.ui.platform.AndroidTextToolbar$textActionModeCallback$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            this.g.b = null;
            return Unit.a;
        }
    });
    public TextToolbarStatus d = TextToolbarStatus.g;

    public AndroidTextToolbar(AndroidComposeView androidComposeView) {
        this.a = androidComposeView;
    }

    @Override // androidx.compose.ui.platform.TextToolbar
    public final void a(Rect rect, Function0 function0, Function0 function1, Function0 function2, Function0 function3) {
        TextActionModeCallback textActionModeCallback = this.c;
        textActionModeCallback.b = rect;
        textActionModeCallback.c = function0;
        textActionModeCallback.e = function2;
        textActionModeCallback.d = function1;
        textActionModeCallback.f = function3;
        ActionMode actionMode = this.b;
        if (actionMode != null) {
            actionMode.invalidate();
            return;
        }
        this.d = TextToolbarStatus.f;
        this.b = TextToolbarHelperMethods.a.b(this.a, new FloatingTextActionModeCallback(textActionModeCallback), 1);
    }

    @Override // androidx.compose.ui.platform.TextToolbar
    public final void b() {
        this.d = TextToolbarStatus.g;
        ActionMode actionMode = this.b;
        if (actionMode != null) {
            actionMode.finish();
        }
        this.b = null;
    }

    @Override // androidx.compose.ui.platform.TextToolbar
    /* JADX INFO: renamed from: getStatus, reason: from getter */
    public final TextToolbarStatus getD() {
        return this.d;
    }
}
