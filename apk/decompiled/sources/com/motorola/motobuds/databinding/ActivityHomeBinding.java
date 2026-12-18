package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentContainerView;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ActivityHomeBinding extends ViewDataBinding {
    public final View A;
    public final CoordinatorLayout B;
    public final FragmentContainerView C;
    public final LayoutHomeToolbarBinding z;

    public ActivityHomeBinding(DataBindingComponent dataBindingComponent, View view, LayoutHomeToolbarBinding layoutHomeToolbarBinding, View view2, CoordinatorLayout coordinatorLayout, FragmentContainerView fragmentContainerView) {
        super(dataBindingComponent, view, 1);
        this.z = layoutHomeToolbarBinding;
        this.A = view2;
        this.B = coordinatorLayout;
        this.C = fragmentContainerView;
    }
}
