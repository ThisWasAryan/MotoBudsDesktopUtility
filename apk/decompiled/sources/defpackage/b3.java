package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.motorola.motobuds.databinding.FragmentBudsDetailsBinding;
import com.motorola.motobuds.ui.fragment.BudsDetailFragment;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b3 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ BudsDetailFragment g;

    public /* synthetic */ b3(BudsDetailFragment budsDetailFragment, int i) {
        this.f = i;
        this.g = budsDetailFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView.LayoutManager layoutManager;
        int i = this.f;
        int i2 = 1;
        BudsDetailFragment budsDetailFragment = this.g;
        switch (i) {
            case 0:
                String str = BudsDetailFragment.Q0;
                FragmentBudsDetailsBinding fragmentBudsDetailsBinding = (FragmentBudsDetailsBinding) budsDetailFragment.l0;
                if (fragmentBudsDetailsBinding != null) {
                    ViewPager2 viewPager2 = fragmentBudsDetailsBinding.B;
                    View childAt = viewPager2.getChildAt(0);
                    View viewQ = null;
                    RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
                    if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
                        viewQ = layoutManager.q(viewPager2.getCurrentItem());
                    }
                    if (viewQ != null) {
                        viewQ.post(new y1(viewPager2, viewQ, i2));
                    }
                    break;
                }
                break;
            case 1:
                if (budsDetailFragment.D()) {
                    budsDetailFragment.B0().T0 = false;
                    budsDetailFragment.K0(budsDetailFragment.u0());
                    break;
                }
                break;
            case 2:
                if (budsDetailFragment.D()) {
                    budsDetailFragment.B0().T0 = false;
                    budsDetailFragment.K0(budsDetailFragment.u0());
                    break;
                }
                break;
            default:
                if (budsDetailFragment.D()) {
                    budsDetailFragment.B0().T0 = true;
                    budsDetailFragment.K0(budsDetailFragment.u0());
                    break;
                }
                break;
        }
    }
}
