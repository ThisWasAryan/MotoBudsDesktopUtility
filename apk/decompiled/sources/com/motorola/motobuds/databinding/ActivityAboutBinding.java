package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.motorola.motobuds.viewmodel.AboutActivityViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ActivityAboutBinding extends ViewDataBinding {
    public final TextView A;
    public final TextView B;
    public final TextView C;
    public final CoordinatorLayout D;
    public final MaterialToolbar E;
    public final TextView F;
    public final AppBarLayout G;
    public final TextView H;
    public final TextView I;
    public AboutActivityViewModel J;
    public final LinearLayout z;

    public ActivityAboutBinding(DataBindingComponent dataBindingComponent, View view, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, CoordinatorLayout coordinatorLayout, MaterialToolbar materialToolbar, TextView textView4, AppBarLayout appBarLayout, TextView textView5, TextView textView6) {
        super(dataBindingComponent, view, 2);
        this.z = linearLayout;
        this.A = textView;
        this.B = textView2;
        this.C = textView3;
        this.D = coordinatorLayout;
        this.E = materialToolbar;
        this.F = textView4;
        this.G = appBarLayout;
        this.H = textView5;
        this.I = textView6;
    }

    public abstract void z(AboutActivityViewModel aboutActivityViewModel);
}
