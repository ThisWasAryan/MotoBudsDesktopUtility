package androidx.appcompat.view.menu;

import android.content.Context;
import androidx.annotation.RestrictTo;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public interface MenuPresenter {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface Callback {
        void c(MenuBuilder menuBuilder, boolean z);

        boolean d(MenuBuilder menuBuilder);
    }

    void c(MenuBuilder menuBuilder, boolean z);

    void d(boolean z);

    boolean e();

    void f(Callback callback);

    boolean g(MenuItemImpl menuItemImpl);

    void h(Context context, MenuBuilder menuBuilder);

    boolean j(SubMenuBuilder subMenuBuilder);

    boolean k(MenuItemImpl menuItemImpl);
}
