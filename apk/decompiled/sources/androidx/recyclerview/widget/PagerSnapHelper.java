package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class PagerSnapHelper extends SnapHelper {
    public OrientationHelper d;
    public OrientationHelper e;

    public static int i(View view, OrientationHelper orientationHelper) {
        return ((orientationHelper.c(view) / 2) + orientationHelper.e(view)) - ((orientationHelper.l() / 2) + orientationHelper.k());
    }

    public static View j(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper) {
        int iV = layoutManager.v();
        View view = null;
        if (iV == 0) {
            return null;
        }
        int iL = (orientationHelper.l() / 2) + orientationHelper.k();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < iV; i2++) {
            View viewU = layoutManager.u(i2);
            int iAbs = Math.abs(((orientationHelper.c(viewU) / 2) + orientationHelper.e(viewU)) - iL);
            if (iAbs < i) {
                view = viewU;
                i = iAbs;
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public final int[] c(RecyclerView.LayoutManager layoutManager, View view) {
        int[] iArr = new int[2];
        if (layoutManager.d()) {
            iArr[0] = i(view, k(layoutManager));
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.e()) {
            iArr[1] = i(view, l(layoutManager));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public final LinearSmoothScroller e(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) {
            return new LinearSmoothScroller(this.a.getContext()) { // from class: androidx.recyclerview.widget.PagerSnapHelper.1
                @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
                public final void e(View view, RecyclerView.SmoothScroller.Action action) {
                    PagerSnapHelper pagerSnapHelper = PagerSnapHelper.this;
                    int[] iArrC = pagerSnapHelper.c(pagerSnapHelper.a.getLayoutManager(), view);
                    int i = iArrC[0];
                    int i2 = iArrC[1];
                    int iCeil = (int) Math.ceil(((double) k(Math.max(Math.abs(i), Math.abs(i2)))) / 0.3356d);
                    if (iCeil > 0) {
                        action.a = i;
                        action.b = i2;
                        action.c = iCeil;
                        action.e = this.j;
                        action.f = true;
                    }
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final float j(DisplayMetrics displayMetrics) {
                    return 100.0f / displayMetrics.densityDpi;
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final int k(int i) {
                    return Math.min(100, super.k(i));
                }
            };
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public View f(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.e()) {
            return j(layoutManager, l(layoutManager));
        }
        if (layoutManager.d()) {
            return j(layoutManager, k(layoutManager));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.SnapHelper
    public final int g(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        PointF pointFA;
        int iF = layoutManager.F();
        if (iF != 0) {
            View view = null;
            OrientationHelper orientationHelperL = layoutManager.e() ? l(layoutManager) : layoutManager.d() ? k(layoutManager) : null;
            if (orientationHelperL != null) {
                int iV = layoutManager.v();
                boolean z = false;
                int i3 = Integer.MAX_VALUE;
                int i4 = Integer.MIN_VALUE;
                View view2 = null;
                for (int i5 = 0; i5 < iV; i5++) {
                    View viewU = layoutManager.u(i5);
                    if (viewU != null) {
                        int i6 = i(viewU, orientationHelperL);
                        if (i6 <= 0 && i6 > i4) {
                            view2 = viewU;
                            i4 = i6;
                        }
                        if (i6 >= 0 && i6 < i3) {
                            view = viewU;
                            i3 = i6;
                        }
                    }
                }
                boolean z2 = !layoutManager.d() ? i2 <= 0 : i <= 0;
                if (z2 && view != null) {
                    return RecyclerView.LayoutManager.L(view);
                }
                if (!z2 && view2 != null) {
                    return RecyclerView.LayoutManager.L(view2);
                }
                if (z2) {
                    view = view2;
                }
                if (view != null) {
                    int iL = RecyclerView.LayoutManager.L(view);
                    int iF2 = layoutManager.F();
                    if ((layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) && (pointFA = ((RecyclerView.SmoothScroller.ScrollVectorProvider) layoutManager).a(iF2 - 1)) != null && (pointFA.x < 0.0f || pointFA.y < 0.0f)) {
                        z = true;
                    }
                    int i7 = iL + (z == z2 ? -1 : 1);
                    if (i7 >= 0 && i7 < iF) {
                        return i7;
                    }
                }
            }
        }
        return -1;
    }

    public final OrientationHelper k(RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this.e;
        if (orientationHelper == null || orientationHelper.a != layoutManager) {
            this.e = new OrientationHelper.AnonymousClass1(layoutManager);
        }
        return this.e;
    }

    public final OrientationHelper l(RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this.d;
        if (orientationHelper == null || orientationHelper.a != layoutManager) {
            this.d = new OrientationHelper.AnonymousClass2(layoutManager);
        }
        return this.d;
    }
}
