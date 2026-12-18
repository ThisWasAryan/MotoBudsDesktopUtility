package androidx.navigation.ui;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.navigation.NavHostController;
import com.motorola.motobuds.ui.activity.BaseActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"navigation-ui_release"}, k = 2, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ActivityKt {
    public static final void a(BaseActivity baseActivity, NavHostController navHostController, AppBarConfiguration appBarConfiguration) {
        navHostController.getClass();
        appBarConfiguration.getClass();
        navHostController.a(new ActionBarOnDestinationChangedListener(baseActivity, appBarConfiguration));
    }
}
