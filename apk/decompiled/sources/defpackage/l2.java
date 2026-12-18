package defpackage;

import android.widget.ImageView;
import com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator;
import com.tbuonomo.viewpagerdotsindicator.OnPageChangeListenerHelper;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l2 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ BaseDotsIndicator g;

    public /* synthetic */ l2(BaseDotsIndicator baseDotsIndicator, int i) {
        this.f = i;
        this.g = baseDotsIndicator;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        BaseDotsIndicator baseDotsIndicator = this.g;
        switch (i) {
            case 0:
                int i2 = BaseDotsIndicator.m;
                baseDotsIndicator.e();
                break;
            case 1:
                int i3 = BaseDotsIndicator.m;
                ArrayList arrayList = baseDotsIndicator.f;
                int size = arrayList.size();
                BaseDotsIndicator.Pager pager = baseDotsIndicator.l;
                pager.getClass();
                int i4 = 0;
                if (size < pager.getCount()) {
                    BaseDotsIndicator.Pager pager2 = baseDotsIndicator.l;
                    pager2.getClass();
                    int count = pager2.getCount() - arrayList.size();
                    for (int i5 = 0; i5 < count; i5++) {
                        baseDotsIndicator.a(i5);
                    }
                } else {
                    int size2 = arrayList.size();
                    BaseDotsIndicator.Pager pager3 = baseDotsIndicator.l;
                    pager3.getClass();
                    if (size2 > pager3.getCount()) {
                        int size3 = arrayList.size();
                        BaseDotsIndicator.Pager pager4 = baseDotsIndicator.l;
                        pager4.getClass();
                        int count2 = size3 - pager4.getCount();
                        for (int i6 = 0; i6 < count2; i6++) {
                            baseDotsIndicator.g();
                        }
                    }
                }
                baseDotsIndicator.f();
                int size4 = arrayList.size();
                while (i4 < size4) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    ImageView imageView = (ImageView) obj;
                    int i7 = (int) baseDotsIndicator.i;
                    imageView.getClass();
                    imageView.getLayoutParams().width = i7;
                    imageView.requestLayout();
                }
                BaseDotsIndicator.Pager pager5 = baseDotsIndicator.l;
                pager5.getClass();
                if (pager5.e()) {
                    BaseDotsIndicator.Pager pager6 = baseDotsIndicator.l;
                    pager6.getClass();
                    pager6.c();
                    OnPageChangeListenerHelper onPageChangeListenerHelperC = baseDotsIndicator.c();
                    BaseDotsIndicator.Pager pager7 = baseDotsIndicator.l;
                    pager7.getClass();
                    pager7.d(onPageChangeListenerHelperC);
                    BaseDotsIndicator.Pager pager8 = baseDotsIndicator.l;
                    pager8.getClass();
                    onPageChangeListenerHelperC.b(pager8.a(), 0.0f);
                }
                break;
            case 2:
                int i8 = BaseDotsIndicator.m;
                baseDotsIndicator.e();
                break;
            default:
                baseDotsIndicator.e();
                break;
        }
    }
}
