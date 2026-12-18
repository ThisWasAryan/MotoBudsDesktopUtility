package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class UserConsentLayoutBinding extends ViewDataBinding {
    public final MaterialButton A;
    public final CommonLayoutToolbarBinding B;
    public final ImageView C;
    public final TextView D;
    public final LinearLayout E;
    public final ImageView F;
    public final ConstraintLayout G;
    public final LinearLayout H;
    public final LinearLayout I;
    public final TextView J;
    public final TextView K;
    public final ConstraintLayout L;
    public final MaterialButton z;

    public UserConsentLayoutBinding(DataBindingComponent dataBindingComponent, View view, MaterialButton materialButton, MaterialButton materialButton2, CommonLayoutToolbarBinding commonLayoutToolbarBinding, ImageView imageView, TextView textView, LinearLayout linearLayout, ImageView imageView2, ConstraintLayout constraintLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView2, TextView textView3, ConstraintLayout constraintLayout2) {
        super(dataBindingComponent, view, 1);
        this.z = materialButton;
        this.A = materialButton2;
        this.B = commonLayoutToolbarBinding;
        this.C = imageView;
        this.D = textView;
        this.E = linearLayout;
        this.F = imageView2;
        this.G = constraintLayout;
        this.H = linearLayout2;
        this.I = linearLayout3;
        this.J = textView2;
        this.K = textView3;
        this.L = constraintLayout2;
    }
}
