package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.motorola.motobuds.layouts.CustomPreference;
import com.motorola.motobuds.viewmodel.AboutActivityViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ActivityAboutAppBinding extends ViewDataBinding {
    public final LinearLayoutCompat A;
    public final CollapsingToolbarLayout B;
    public final CoordinatorLayout C;
    public final MaterialToolbar D;
    public final AppBarLayout E;
    public final CustomPreference F;
    public final CustomPreference G;
    public final CustomPreference H;
    public final LinearLayoutCompat I;
    public final CustomPreference J;
    public AboutActivityViewModel K;
    public final CustomPreference z;

    public ActivityAboutAppBinding(DataBindingComponent dataBindingComponent, View view, CustomPreference customPreference, LinearLayoutCompat linearLayoutCompat, CollapsingToolbarLayout collapsingToolbarLayout, CoordinatorLayout coordinatorLayout, MaterialToolbar materialToolbar, AppBarLayout appBarLayout, CustomPreference customPreference2, CustomPreference customPreference3, CustomPreference customPreference4, LinearLayoutCompat linearLayoutCompat2, CustomPreference customPreference5) {
        super(dataBindingComponent, view, 2);
        this.z = customPreference;
        this.A = linearLayoutCompat;
        this.B = collapsingToolbarLayout;
        this.C = coordinatorLayout;
        this.D = materialToolbar;
        this.E = appBarLayout;
        this.F = customPreference2;
        this.G = customPreference3;
        this.H = customPreference4;
        this.I = linearLayoutCompat2;
        this.J = customPreference5;
    }

    public abstract void z(AboutActivityViewModel aboutActivityViewModel);
}
