package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.appbar.MaterialToolbar;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CommonLayoutToolbarBinding extends ViewDataBinding {
    public final MaterialToolbar A;
    public final AppBarLayout B;
    public final CollapsingToolbarLayout z;

    public CommonLayoutToolbarBinding(DataBindingComponent dataBindingComponent, View view, CollapsingToolbarLayout collapsingToolbarLayout, MaterialToolbar materialToolbar, AppBarLayout appBarLayout) {
        super(dataBindingComponent, view, 0);
        this.z = collapsingToolbarLayout;
        this.A = materialToolbar;
        this.B = appBarLayout;
    }
}
