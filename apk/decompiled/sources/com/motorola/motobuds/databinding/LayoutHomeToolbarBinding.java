package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.appbar.MaterialToolbar;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LayoutHomeToolbarBinding extends ViewDataBinding {
    public final MaterialToolbar A;
    public final AppCompatImageView B;
    public final AppBarLayout C;
    public final CollapsingToolbarLayout z;

    public LayoutHomeToolbarBinding(DataBindingComponent dataBindingComponent, View view, CollapsingToolbarLayout collapsingToolbarLayout, MaterialToolbar materialToolbar, AppCompatImageView appCompatImageView, AppBarLayout appBarLayout) {
        super(dataBindingComponent, view, 0);
        this.z = collapsingToolbarLayout;
        this.A = materialToolbar;
        this.B = appCompatImageView;
        this.C = appBarLayout;
    }
}
