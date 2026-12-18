package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.motorola.motobuds.layouts.AutoScaleTextView;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LayoutMaterialToolbarBinding extends ViewDataBinding {
    public final AutoScaleTextView A;
    public final CollapsingToolbarLayout B;
    public final MaterialToolbar C;
    public final AppCompatImageView D;
    public final AppBarLayout E;
    public final AppCompatImageView F;
    public final LinearLayout z;

    public LayoutMaterialToolbarBinding(DataBindingComponent dataBindingComponent, View view, LinearLayout linearLayout, AutoScaleTextView autoScaleTextView, CollapsingToolbarLayout collapsingToolbarLayout, MaterialToolbar materialToolbar, AppCompatImageView appCompatImageView, AppBarLayout appBarLayout, AppCompatImageView appCompatImageView2) {
        super(dataBindingComponent, view, 0);
        this.z = linearLayout;
        this.A = autoScaleTextView;
        this.B = collapsingToolbarLayout;
        this.C = materialToolbar;
        this.D = appCompatImageView;
        this.E = appBarLayout;
        this.F = appCompatImageView2;
    }
}
