package com.tbuonomo.viewpagerdotsindicator.attacher;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.recyclerview.widget.RecyclerView;
import com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator;
import com.tbuonomo.viewpagerdotsindicator.OnPageChangeListenerHelper;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0001¨\u0006\u0004"}, d2 = {"Lcom/tbuonomo/viewpagerdotsindicator/attacher/RecyclerAttacher;", "Lcom/tbuonomo/viewpagerdotsindicator/attacher/DotsIndicatorAttacher;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "viewpagerdotsindicator_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class RecyclerAttacher extends DotsIndicatorAttacher<RecyclerView, RecyclerView.Adapter<?>> {
    @Override // com.tbuonomo.viewpagerdotsindicator.attacher.DotsIndicatorAttacher
    public final BaseDotsIndicator.Pager a(Object obj, Object obj2) {
        final RecyclerView recyclerView = (RecyclerView) obj;
        final RecyclerView.Adapter adapter = (RecyclerView.Adapter) obj2;
        recyclerView.getClass();
        return new BaseDotsIndicator.Pager() { // from class: com.tbuonomo.viewpagerdotsindicator.attacher.RecyclerAttacher$buildPager$1
            public RecyclerAttacher$buildPager$1$addOnPageChangeListener$1 a;

            @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator.Pager
            public final int a() {
                recyclerView.getLayoutManager();
                throw null;
            }

            @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator.Pager
            public final void b(int i) {
                recyclerView.h0(i);
            }

            @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator.Pager
            public final void c() {
                ArrayList arrayList;
                RecyclerAttacher$buildPager$1$addOnPageChangeListener$1 recyclerAttacher$buildPager$1$addOnPageChangeListener$1 = this.a;
                if (recyclerAttacher$buildPager$1$addOnPageChangeListener$1 == null || (arrayList = recyclerView.n0) == null) {
                    return;
                }
                arrayList.remove(recyclerAttacher$buildPager$1$addOnPageChangeListener$1);
            }

            @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator.Pager
            public final void d(OnPageChangeListenerHelper onPageChangeListenerHelper) {
                onPageChangeListenerHelper.getClass();
                RecyclerAttacher$buildPager$1$addOnPageChangeListener$1 recyclerAttacher$buildPager$1$addOnPageChangeListener$1 = new RecyclerAttacher$buildPager$1$addOnPageChangeListener$1();
                this.a = recyclerAttacher$buildPager$1$addOnPageChangeListener$1;
                recyclerView.h(recyclerAttacher$buildPager$1$addOnPageChangeListener$1);
            }

            @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator.Pager
            public final boolean e() {
                return adapter.e() > 0;
            }

            @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator.Pager
            public final int getCount() {
                return adapter.e();
            }
        };
    }

    @Override // com.tbuonomo.viewpagerdotsindicator.attacher.DotsIndicatorAttacher
    public final Object b(Object obj) {
        RecyclerView recyclerView = (RecyclerView) obj;
        recyclerView.getClass();
        return recyclerView.getAdapter();
    }

    @Override // com.tbuonomo.viewpagerdotsindicator.attacher.DotsIndicatorAttacher
    public final void c(Object obj, Object obj2, final Function0 function0) {
        ((RecyclerView) obj).getClass();
        ((RecyclerView.Adapter) obj2).t(new RecyclerView.AdapterDataObserver() { // from class: com.tbuonomo.viewpagerdotsindicator.attacher.RecyclerAttacher$registerAdapterDataChangedObserver$1
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void a() {
                ((DotsIndicatorAttacher$setup$1) function0).invoke();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void b() {
                ((DotsIndicatorAttacher$setup$1) function0).invoke();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void c(int i, int i2, Object obj3) {
                b();
                ((DotsIndicatorAttacher$setup$1) function0).invoke();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void d(int i, int i2) {
                ((DotsIndicatorAttacher$setup$1) function0).invoke();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void e(int i, int i2) {
                ((DotsIndicatorAttacher$setup$1) function0).invoke();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void f(int i, int i2) {
                ((DotsIndicatorAttacher$setup$1) function0).invoke();
            }
        });
    }
}
