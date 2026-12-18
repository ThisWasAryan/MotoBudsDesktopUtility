package androidx.core.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public interface MenuProvider {
    boolean a(MenuItem menuItem);

    void c(Menu menu, MenuInflater menuInflater);

    default void b(Menu menu) {
    }

    default void d(Menu menu) {
    }
}
