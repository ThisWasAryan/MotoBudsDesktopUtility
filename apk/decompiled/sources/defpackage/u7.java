package defpackage;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;
import com.motorola.motobuds.ui.activity.HomeActivity;
import com.motorola.motobuds.ui.activity.LandingPageActivity;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u7 implements View.OnApplyWindowInsetsListener {
    public final /* synthetic */ int a;

    public /* synthetic */ u7(int i) {
        this.a = i;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        switch (this.a) {
            case 0:
                String str = HomeActivity.c0;
                view.getClass();
                windowInsets.getClass();
                view.setPaddingRelative(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), windowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom);
                break;
            default:
                String str2 = LandingPageActivity.c0;
                view.getClass();
                windowInsets.getClass();
                Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars());
                insets.getClass();
                view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), insets.bottom);
                break;
        }
        return windowInsets;
    }
}
