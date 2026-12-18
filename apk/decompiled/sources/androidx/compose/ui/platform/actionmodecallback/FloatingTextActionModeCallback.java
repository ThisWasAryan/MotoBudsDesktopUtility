package androidx.compose.ui.platform.actionmodecallback;

import android.graphics.Rect;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.RequiresApi;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@RequiresApi
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/platform/actionmodecallback/FloatingTextActionModeCallback;", "Landroid/view/ActionMode$Callback2;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class FloatingTextActionModeCallback extends ActionMode.Callback2 {
    public final TextActionModeCallback a;

    public FloatingTextActionModeCallback(TextActionModeCallback textActionModeCallback) {
        this.a = textActionModeCallback;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        TextActionModeCallback textActionModeCallback = this.a;
        textActionModeCallback.getClass();
        menuItem.getClass();
        int itemId = menuItem.getItemId();
        if (itemId == 0) {
            Function0 function0 = textActionModeCallback.c;
            if (function0 != null) {
                function0.invoke();
            }
        } else if (itemId == 1) {
            Function0 function1 = textActionModeCallback.d;
            if (function1 != null) {
                function1.invoke();
            }
        } else if (itemId == 2) {
            Function0 function2 = textActionModeCallback.e;
            if (function2 != null) {
                function2.invoke();
            }
        } else {
            if (itemId != 3) {
                return false;
            }
            Function0 function3 = textActionModeCallback.f;
            if (function3 != null) {
                function3.invoke();
            }
        }
        if (actionMode != null) {
            actionMode.finish();
        }
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        TextActionModeCallback textActionModeCallback = this.a;
        textActionModeCallback.getClass();
        if (menu == null) {
            j.x("onCreateActionMode requires a non-null menu");
            return false;
        }
        if (actionMode == null) {
            j.x("onCreateActionMode requires a non-null mode");
            return false;
        }
        if (textActionModeCallback.c != null) {
            TextActionModeCallback.a(menu, MenuItemOption.Copy);
        }
        if (textActionModeCallback.d != null) {
            TextActionModeCallback.a(menu, MenuItemOption.Paste);
        }
        if (textActionModeCallback.e != null) {
            TextActionModeCallback.a(menu, MenuItemOption.Cut);
        }
        if (textActionModeCallback.f == null) {
            return true;
        }
        TextActionModeCallback.a(menu, MenuItemOption.SelectAll);
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        this.a.a.invoke();
    }

    @Override // android.view.ActionMode.Callback2
    public final void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
        androidx.compose.ui.geometry.Rect rect2 = this.a.b;
        if (rect != null) {
            rect.set((int) rect2.a, (int) rect2.b, (int) rect2.c, (int) rect2.d);
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        TextActionModeCallback textActionModeCallback = this.a;
        textActionModeCallback.getClass();
        if (actionMode == null || menu == null) {
            return false;
        }
        TextActionModeCallback.b(menu, MenuItemOption.Copy, textActionModeCallback.c);
        TextActionModeCallback.b(menu, MenuItemOption.Paste, textActionModeCallback.d);
        TextActionModeCallback.b(menu, MenuItemOption.Cut, textActionModeCallback.e);
        TextActionModeCallback.b(menu, MenuItemOption.SelectAll, textActionModeCallback.f);
        return true;
    }
}
