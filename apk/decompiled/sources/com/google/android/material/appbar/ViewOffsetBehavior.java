package com.google.android.material.appbar;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
class ViewOffsetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public ViewOffsetHelper f;
    public int g = 0;

    public ViewOffsetBehavior() {
    }

    public void A(CoordinatorLayout coordinatorLayout, View view, int i) {
        coordinatorLayout.s(view, i);
    }

    public boolean B(int i) {
        ViewOffsetHelper viewOffsetHelper = this.f;
        if (viewOffsetHelper != null) {
            return viewOffsetHelper.b(i);
        }
        this.g = i;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean n(CoordinatorLayout coordinatorLayout, View view, int i) {
        A(coordinatorLayout, view, i);
        if (this.f == null) {
            this.f = new ViewOffsetHelper(view);
        }
        ViewOffsetHelper viewOffsetHelper = this.f;
        View view2 = viewOffsetHelper.a;
        viewOffsetHelper.b = view2.getTop();
        viewOffsetHelper.c = view2.getLeft();
        this.f.a();
        int i2 = this.g;
        if (i2 == 0) {
            return true;
        }
        this.f.b(i2);
        this.g = 0;
        return true;
    }

    public int y() {
        ViewOffsetHelper viewOffsetHelper = this.f;
        if (viewOffsetHelper != null) {
            return viewOffsetHelper.d;
        }
        return 0;
    }

    public int z() {
        return y();
    }

    public ViewOffsetBehavior(int i) {
    }
}
