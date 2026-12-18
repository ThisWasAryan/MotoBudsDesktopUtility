package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager2.widget.ViewPager2;
import com.motorola.motobuds.ui.fragment.AudioSharerFragment;
import com.motorola.motobuds.ui.fragment.BudsDetailFragment;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y1 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ ViewPager2 g;
    public final /* synthetic */ View h;

    public /* synthetic */ y1(ViewPager2 viewPager2, View view, int i) {
        this.f = i;
        this.g = viewPager2;
        this.h = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View childAt;
        int i = this.f;
        View view = this.h;
        ViewPager2 viewPager2 = this.g;
        switch (i) {
            case 0:
                int i2 = AudioSharerFragment.x0;
                ViewGroup.LayoutParams layoutParams = viewPager2.getLayoutParams();
                if (layoutParams != null) {
                    int width = view.getWidth() > 0 ? view.getWidth() : viewPager2.getWidth();
                    if (width > 0) {
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(width, 1073741824);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                        if (viewGroup == null || (childAt = viewGroup.getChildAt(0)) == null) {
                            childAt = view;
                        }
                        childAt.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        int iMin = Math.min(Math.max(childAt.getMeasuredHeight(), view.getMeasuredHeight()), (int) (((double) viewPager2.getContext().getResources().getDisplayMetrics().heightPixels) * 0.65d));
                        if (iMin > layoutParams.height) {
                            layoutParams.height = iMin;
                            viewPager2.setLayoutParams(layoutParams);
                            viewPager2.requestLayout();
                        }
                        break;
                    }
                }
                break;
            default:
                String str = BudsDetailFragment.Q0;
                ViewGroup.LayoutParams layoutParams2 = viewPager2.getLayoutParams();
                if (layoutParams2 != null) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                    if (layoutParams2.height != view.getMeasuredHeight()) {
                        layoutParams2.height = view.getMeasuredHeight();
                        viewPager2.setLayoutParams(layoutParams2);
                    }
                    break;
                }
                break;
        }
    }
}
