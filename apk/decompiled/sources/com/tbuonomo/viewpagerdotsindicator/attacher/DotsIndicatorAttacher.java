package com.tbuonomo.viewpagerdotsindicator.attacher;

import android.view.ViewGroup;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\b \u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Lcom/tbuonomo/viewpagerdotsindicator/attacher/DotsIndicatorAttacher;", "Attachable", "Adapter", "", "viewpagerdotsindicator_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public abstract class DotsIndicatorAttacher<Attachable, Adapter> {
    public abstract BaseDotsIndicator.Pager a(Object obj, Object obj2);

    public abstract Object b(Object obj);

    public abstract void c(Object obj, Object obj2, Function0 function0);

    public final void d(BaseDotsIndicator baseDotsIndicator, ViewGroup viewGroup) {
        Object objB = b(viewGroup);
        if (objB == null) {
            j.m("Please set an adapter to the view pager (1 or 2) or the recycler before initializing the dots indicator");
            return;
        }
        c(viewGroup, objB, new DotsIndicatorAttacher$setup$1(baseDotsIndicator));
        baseDotsIndicator.setPager(a(viewGroup, objB));
        baseDotsIndicator.e();
    }
}
