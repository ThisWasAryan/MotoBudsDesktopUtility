package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentContainerView;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ActivityBudsDetailedInfoBinding extends ViewDataBinding {
    public final ImageView A;
    public final CoordinatorLayout B;
    public final FragmentContainerView C;
    public final LayoutMaterialToolbarBinding z;

    public ActivityBudsDetailedInfoBinding(DataBindingComponent dataBindingComponent, View view, LayoutMaterialToolbarBinding layoutMaterialToolbarBinding, ImageView imageView, CoordinatorLayout coordinatorLayout, FragmentContainerView fragmentContainerView) {
        super(dataBindingComponent, view, 1);
        this.z = layoutMaterialToolbarBinding;
        this.A = imageView;
        this.B = coordinatorLayout;
        this.C = fragmentContainerView;
    }

    public abstract void z(BudsDetailedInfoViewModel budsDetailedInfoViewModel);
}
