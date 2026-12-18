package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.card.MaterialCardView;
import com.motorola.motobuds.layouts.MarqueeTextView;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LandingPageLayoutBinding extends ViewDataBinding {
    public final NestedScrollView A;
    public final ConstraintLayout B;
    public final AppCompatImageView C;
    public final View D;
    public final AppCompatTextView E;
    public final AppCompatTextView F;
    public final View G;
    public final AppCompatImageView H;
    public final MaterialCardView I;
    public final MarqueeTextView J;
    public final ConstraintLayout K;
    public final View z;

    public LandingPageLayoutBinding(DataBindingComponent dataBindingComponent, View view, View view2, NestedScrollView nestedScrollView, ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, View view3, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, View view4, AppCompatImageView appCompatImageView2, MaterialCardView materialCardView, MarqueeTextView marqueeTextView, ConstraintLayout constraintLayout2) {
        super(dataBindingComponent, view, 0);
        this.z = view2;
        this.A = nestedScrollView;
        this.B = constraintLayout;
        this.C = appCompatImageView;
        this.D = view3;
        this.E = appCompatTextView;
        this.F = appCompatTextView2;
        this.G = view4;
        this.H = appCompatImageView2;
        this.I = materialCardView;
        this.J = marqueeTextView;
        this.K = constraintLayout2;
    }
}
