package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.motorola.motobuds.viewmodel.GestureControlsViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentGestureBinding extends ViewDataBinding {
    public final LayoutBudsGestureBinding A;
    public final TabLayout B;
    public final ViewPager2 C;
    public final ConstraintLayout z;

    public FragmentGestureBinding(DataBindingComponent dataBindingComponent, View view, ConstraintLayout constraintLayout, LayoutBudsGestureBinding layoutBudsGestureBinding, TabLayout tabLayout, ViewPager2 viewPager2) {
        super(dataBindingComponent, view, 1);
        this.z = constraintLayout;
        this.A = layoutBudsGestureBinding;
        this.B = tabLayout;
        this.C = viewPager2;
    }

    public abstract void z(GestureControlsViewModel gestureControlsViewModel);
}
