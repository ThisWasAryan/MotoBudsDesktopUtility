package androidx.navigation.ui;

import android.content.Context;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.motobuds.ui.activity.BaseActivity;
import defpackage.j;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/navigation/ui/ActionBarOnDestinationChangedListener;", "Landroidx/navigation/ui/AbstractAppBarOnDestinationChangedListener;", "navigation-ui_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class ActionBarOnDestinationChangedListener extends AbstractAppBarOnDestinationChangedListener {
    public final BaseActivity f;

    /* JADX WARN: Illegal instructions before constructor call */
    public ActionBarOnDestinationChangedListener(BaseActivity baseActivity, AppBarConfiguration appBarConfiguration) {
        appBarConfiguration.getClass();
        Context contextA = baseActivity.A().g().a();
        contextA.getClass();
        super(contextA, appBarConfiguration);
        this.f = baseActivity;
    }

    @Override // androidx.navigation.ui.AbstractAppBarOnDestinationChangedListener
    public final void b(DrawerArrowDrawable drawerArrowDrawable, int i) {
        BaseActivity baseActivity = this.f;
        ActionBar actionBarB = baseActivity.B();
        if (actionBarB == null) {
            j.j(baseActivity, " does not have an ActionBar set via setSupportActionBar()", "Activity ");
        } else {
            actionBarB.q(drawerArrowDrawable != null);
            baseActivity.A().g().b(drawerArrowDrawable, i);
        }
    }

    @Override // androidx.navigation.ui.AbstractAppBarOnDestinationChangedListener
    public final void c(String str) {
        BaseActivity baseActivity = this.f;
        ActionBar actionBarB = baseActivity.B();
        if (actionBarB != null) {
            actionBarB.w(str);
        } else {
            j.j(baseActivity, " does not have an ActionBar set via setSupportActionBar()", "Activity ");
        }
    }
}
