package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class LinearSnapHelper extends SnapHelper {
    public OrientationHelper d;
    public OrientationHelper e;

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
            OrientationHelper orientationHelperK = k(layoutManager);
            iArr[0] = ((orientationHelperK.c(view) / 2) + orientationHelperK.e(view)) - ((orientationHelperK.l() / 2) + orientationHelperK.k());
        } else {
            iArr[0] = 0;
        }
        if (!layoutManager.e()) {
            iArr[1] = 0;
            return iArr;
        }
        OrientationHelper orientationHelperL = l(layoutManager);
        iArr[1] = ((orientationHelperL.c(view) / 2) + orientationHelperL.e(view)) - ((orientationHelperL.l() / 2) + orientationHelperL.k());
        return iArr;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public final View f(RecyclerView.LayoutManager layoutManager) {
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
        int iF;
        View viewF;
        int iL;
        int i3;
        PointF pointFA;
        int i4;
        int i5;
        if ((layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) && (iF = layoutManager.F()) != 0 && (viewF = f(layoutManager)) != null && (iL = RecyclerView.LayoutManager.L(viewF)) != -1 && (pointFA = ((RecyclerView.SmoothScroller.ScrollVectorProvider) layoutManager).a((i3 = iF - 1))) != null) {
            if (layoutManager.d()) {
                i4 = i(layoutManager, k(layoutManager), i, 0);
                if (pointFA.x < 0.0f) {
                    i4 = -i4;
                }
            } else {
                i4 = 0;
            }
            if (layoutManager.e()) {
                i5 = i(layoutManager, l(layoutManager), 0, i2);
                if (pointFA.y < 0.0f) {
                    i5 = -i5;
                }
            } else {
                i5 = 0;
            }
            if (layoutManager.e()) {
                i4 = i5;
            }
            if (i4 != 0) {
                int i6 = iL + i4;
                int i7 = i6 >= 0 ? i6 : 0;
                return i7 >= iF ? i3 : i7;
            }
        }
        return -1;
    }

    public final int i(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper, int i, int i2) {
        this.b.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        int[] iArr = {this.b.getFinalX(), this.b.getFinalY()};
        int iV = layoutManager.v();
        float f = 1.0f;
        if (iV != 0) {
            View view = null;
            int i3 = Integer.MIN_VALUE;
            int i4 = Integer.MAX_VALUE;
            View view2 = null;
            for (int i5 = 0; i5 < iV; i5++) {
                View viewU = layoutManager.u(i5);
                int iL = RecyclerView.LayoutManager.L(viewU);
                if (iL != -1) {
                    if (iL < i4) {
                        view = viewU;
                        i4 = iL;
                    }
                    if (iL > i3) {
                        view2 = viewU;
                        i3 = iL;
                    }
                }
            }
            if (view != null && view2 != null) {
                int iMax = Math.max(orientationHelper.b(view), orientationHelper.b(view2)) - Math.min(orientationHelper.e(view), orientationHelper.e(view2));
                if (iMax != 0) {
                    f = (iMax * 1.0f) / ((i3 - i4) + 1);
                }
            }
        }
        if (f <= 0.0f) {
            return 0;
        }
        return Math.round((Math.abs(iArr[0]) > Math.abs(iArr[1]) ? iArr[0] : iArr[1]) / f);
    }

    public final OrientationHelper k(RecyclerView.LayoutManager layoutManager) {
        if (this.e.a != layoutManager) {
            this.e = new OrientationHelper.AnonymousClass1(layoutManager);
        }
        return this.e;
    }

    public final OrientationHelper l(RecyclerView.LayoutManager layoutManager) {
        if (this.d.a != layoutManager) {
            this.d = new OrientationHelper.AnonymousClass2(layoutManager);
        }
        return this.d;
    }
}
