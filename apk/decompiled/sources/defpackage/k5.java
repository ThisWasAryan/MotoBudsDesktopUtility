package defpackage;

import android.view.View;
import com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;
import com.tbuonomo.viewpagerdotsindicator.SpringDotsIndicator;
import com.tbuonomo.viewpagerdotsindicator.WormDotsIndicator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k5 implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;
    public final /* synthetic */ BaseDotsIndicator h;

    public /* synthetic */ k5(BaseDotsIndicator baseDotsIndicator, int i, int i2) {
        this.f = i2;
        this.h = baseDotsIndicator;
        this.g = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f;
        int i2 = this.g;
        BaseDotsIndicator baseDotsIndicator = this.h;
        switch (i) {
            case 0:
                DotsIndicator dotsIndicator = (DotsIndicator) baseDotsIndicator;
                int i3 = DotsIndicator.t;
                if (dotsIndicator.getDotsClickable()) {
                    BaseDotsIndicator.Pager pager = dotsIndicator.getPager();
                    if (i2 < (pager != null ? pager.getCount() : 0)) {
                        BaseDotsIndicator.Pager pager2 = dotsIndicator.getPager();
                        pager2.getClass();
                        pager2.b(i2);
                    }
                }
                break;
            case 1:
                SpringDotsIndicator springDotsIndicator = (SpringDotsIndicator) baseDotsIndicator;
                int i4 = SpringDotsIndicator.p;
                if (springDotsIndicator.getDotsClickable()) {
                    BaseDotsIndicator.Pager pager3 = springDotsIndicator.getPager();
                    if (i2 < (pager3 != null ? pager3.getCount() : 0)) {
                        BaseDotsIndicator.Pager pager4 = springDotsIndicator.getPager();
                        pager4.getClass();
                        pager4.b(i2);
                    }
                }
                break;
            default:
                WormDotsIndicator wormDotsIndicator = (WormDotsIndicator) baseDotsIndicator;
                int i5 = WormDotsIndicator.p;
                if (wormDotsIndicator.getDotsClickable()) {
                    BaseDotsIndicator.Pager pager5 = wormDotsIndicator.getPager();
                    if (i2 < (pager5 != null ? pager5.getCount() : 0)) {
                        BaseDotsIndicator.Pager pager6 = wormDotsIndicator.getPager();
                        pager6.getClass();
                        pager6.b(i2);
                    }
                }
                break;
        }
    }
}
