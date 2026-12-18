package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LayoutAppPermissionBinding extends ViewDataBinding {
    public final MaterialCardView A;
    public final AppCompatImageView B;
    public final LinearLayout C;
    public final ConstraintLayout D;
    public final ConstraintLayout E;
    public final LinearLayout F;
    public final ConstraintLayout G;
    public final LinearLayoutCompat H;
    public final ConstraintLayout I;
    public final NestedScrollView J;
    public final MaterialCardView K;
    public final AppCompatImageView L;
    public final TextView M;
    public final TextView N;
    public final CommonLayoutToolbarBinding O;
    public final ImageView P;
    public final MaterialButton z;

    public LayoutAppPermissionBinding(DataBindingComponent dataBindingComponent, View view, MaterialButton materialButton, MaterialCardView materialCardView, AppCompatImageView appCompatImageView, LinearLayout linearLayout, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, LinearLayout linearLayout2, ConstraintLayout constraintLayout3, LinearLayoutCompat linearLayoutCompat, ConstraintLayout constraintLayout4, NestedScrollView nestedScrollView, MaterialCardView materialCardView2, AppCompatImageView appCompatImageView2, TextView textView, TextView textView2, CommonLayoutToolbarBinding commonLayoutToolbarBinding, ImageView imageView) {
        super(dataBindingComponent, view, 1);
        this.z = materialButton;
        this.A = materialCardView;
        this.B = appCompatImageView;
        this.C = linearLayout;
        this.D = constraintLayout;
        this.E = constraintLayout2;
        this.F = linearLayout2;
        this.G = constraintLayout3;
        this.H = linearLayoutCompat;
        this.I = constraintLayout4;
        this.J = nestedScrollView;
        this.K = materialCardView2;
        this.L = appCompatImageView2;
        this.M = textView;
        this.N = textView2;
        this.O = commonLayoutToolbarBinding;
        this.P = imageView;
    }
}
