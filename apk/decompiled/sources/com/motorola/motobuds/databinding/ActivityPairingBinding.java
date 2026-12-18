package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ActivityPairingBinding extends ViewDataBinding {
    public final CoordinatorLayout A;
    public final LayoutHomeToolbarBinding z;

    public ActivityPairingBinding(DataBindingComponent dataBindingComponent, View view, LayoutHomeToolbarBinding layoutHomeToolbarBinding, CoordinatorLayout coordinatorLayout) {
        super(dataBindingComponent, view, 1);
        this.z = layoutHomeToolbarBinding;
        this.A = coordinatorLayout;
    }
}
