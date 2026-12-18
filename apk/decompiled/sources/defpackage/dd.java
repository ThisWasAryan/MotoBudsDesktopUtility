package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.Window;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.motorola.motobuds.R;
import com.motorola.motobuds.ui.fragment.TutorialContainerFragment;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dd implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ TutorialContainerFragment g;

    public /* synthetic */ dd(TutorialContainerFragment tutorialContainerFragment, int i) {
        this.f = i;
        this.g = tutorialContainerFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        TutorialContainerFragment tutorialContainerFragment = this.g;
        switch (i) {
            case 0:
                tutorialContainerFragment.u0();
                break;
            default:
                if (tutorialContainerFragment.D()) {
                    final FragmentActivity fragmentActivityB0 = tutorialContainerFragment.b0();
                    final Window window = fragmentActivityB0.getWindow();
                    final View viewFindViewById = fragmentActivityB0.findViewById(R.id.moto_buds_home_appbar);
                    final View viewFindViewById2 = fragmentActivityB0.findViewById(R.id.mb_collapsible_tbl);
                    final int statusBarColor = window.getStatusBarColor();
                    final int navigationBarColor = window.getNavigationBarColor();
                    final Drawable background = viewFindViewById != null ? viewFindViewById.getBackground() : null;
                    final Drawable background2 = viewFindViewById2 != null ? viewFindViewById2.getBackground() : null;
                    tutorialContainerFragment.A().getK().a(new DefaultLifecycleObserver() { // from class: com.motorola.motobuds.ui.fragment.TutorialContainerFragment$onViewCreated$5$1
                        @Override // androidx.lifecycle.DefaultLifecycleObserver
                        public final void F(LifecycleOwner lifecycleOwner) {
                            if (fragmentActivityB0.isChangingConfigurations()) {
                                return;
                            }
                            int i2 = statusBarColor;
                            Window window2 = window;
                            window2.setStatusBarColor(i2);
                            window2.setNavigationBarColor(navigationBarColor);
                            View view = viewFindViewById;
                            if (view != null) {
                                view.setBackground(background);
                            }
                            View view2 = viewFindViewById2;
                            if (view2 != null) {
                                view2.setBackground(background2);
                            }
                        }
                    });
                    int iC = ContextCompat.c(tutorialContainerFragment.d0(), R.color.dynamic_surface);
                    if (viewFindViewById != null) {
                        viewFindViewById.setBackgroundColor(iC);
                    }
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setBackgroundColor(iC);
                    }
                    window.setStatusBarColor(iC);
                    window.setNavigationBarColor(iC);
                }
                break;
        }
    }
}
