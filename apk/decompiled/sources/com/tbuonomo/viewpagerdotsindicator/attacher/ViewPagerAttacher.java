package com.tbuonomo.viewpagerdotsindicator.attacher;

import android.database.DataSetObserver;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator;
import com.tbuonomo.viewpagerdotsindicator.OnPageChangeListenerHelper;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"Lcom/tbuonomo/viewpagerdotsindicator/attacher/ViewPagerAttacher;", "Lcom/tbuonomo/viewpagerdotsindicator/attacher/DotsIndicatorAttacher;", "Landroidx/viewpager/widget/ViewPager;", "Landroidx/viewpager/widget/PagerAdapter;", "viewpagerdotsindicator_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class ViewPagerAttacher extends DotsIndicatorAttacher<ViewPager, PagerAdapter> {
    @Override // com.tbuonomo.viewpagerdotsindicator.attacher.DotsIndicatorAttacher
    public final BaseDotsIndicator.Pager a(Object obj, Object obj2) {
        final ViewPager viewPager = (ViewPager) obj;
        viewPager.getClass();
        return new BaseDotsIndicator.Pager() { // from class: com.tbuonomo.viewpagerdotsindicator.attacher.ViewPagerAttacher$buildPager$1
            public ViewPagerAttacher$buildPager$1$addOnPageChangeListener$1 a;

            @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator.Pager
            public final int a() {
                return viewPager.getCurrentItem();
            }

            @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator.Pager
            public final void b(int i) {
                ViewPager viewPager2 = viewPager;
                viewPager2.A = false;
                viewPager2.v(i, 0, true, false);
            }

            @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator.Pager
            public final void c() {
                ArrayList arrayList;
                ViewPagerAttacher$buildPager$1$addOnPageChangeListener$1 viewPagerAttacher$buildPager$1$addOnPageChangeListener$1 = this.a;
                if (viewPagerAttacher$buildPager$1$addOnPageChangeListener$1 == null || (arrayList = viewPager.W) == null) {
                    return;
                }
                arrayList.remove(viewPagerAttacher$buildPager$1$addOnPageChangeListener$1);
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [com.tbuonomo.viewpagerdotsindicator.attacher.ViewPagerAttacher$buildPager$1$addOnPageChangeListener$1, java.lang.Object] */
            @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator.Pager
            public final void d(final OnPageChangeListenerHelper onPageChangeListenerHelper) {
                onPageChangeListenerHelper.getClass();
                ?? r0 = new ViewPager.OnPageChangeListener() { // from class: com.tbuonomo.viewpagerdotsindicator.attacher.ViewPagerAttacher$buildPager$1$addOnPageChangeListener$1
                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void d(int i, float f) {
                        onPageChangeListenerHelper.b(i, f);
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void b(int i) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void c(int i) {
                    }
                };
                this.a = r0;
                ViewPager viewPager2 = viewPager;
                if (viewPager2.W == null) {
                    viewPager2.W = new ArrayList();
                }
                viewPager2.W.add(r0);
            }

            @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator.Pager
            public final boolean e() {
                ViewPager viewPager2 = viewPager;
                viewPager2.getClass();
                PagerAdapter adapter = viewPager2.getAdapter();
                return (adapter != null ? adapter.c() : 0) > 0;
            }

            @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator.Pager
            public final int getCount() {
                PagerAdapter adapter = viewPager.getAdapter();
                if (adapter != null) {
                    return adapter.c();
                }
                return 0;
            }
        };
    }

    @Override // com.tbuonomo.viewpagerdotsindicator.attacher.DotsIndicatorAttacher
    public final Object b(Object obj) {
        ViewPager viewPager = (ViewPager) obj;
        viewPager.getClass();
        return viewPager.getAdapter();
    }

    @Override // com.tbuonomo.viewpagerdotsindicator.attacher.DotsIndicatorAttacher
    public final void c(Object obj, Object obj2, final Function0 function0) {
        ((ViewPager) obj).getClass();
        ((PagerAdapter) obj2).a.registerObserver(new DataSetObserver() { // from class: com.tbuonomo.viewpagerdotsindicator.attacher.ViewPagerAttacher$registerAdapterDataChangedObserver$1
            @Override // android.database.DataSetObserver
            public final void onChanged() {
                super.onChanged();
                ((DotsIndicatorAttacher$setup$1) function0).invoke();
            }
        });
    }
}
