package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.button.MaterialButton;
import com.motorola.motobuds.layouts.MotoBudsImageView;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentOboeTutorialMainBinding extends ViewDataBinding {
    public final MaterialButton A;
    public final MaterialButton B;
    public final MaterialButton C;
    public final NestedScrollView D;
    public final NestedScrollView E;
    public final LottieAnimationView F;
    public final MotoBudsImageView G;
    public final ImageView H;
    public final MotoBudsImageView I;
    public final LinearLayout J;
    public final RelativeLayout K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final TextView O;
    public BudsDetailedInfoViewModel P;
    public final LottieAnimationView z;

    public FragmentOboeTutorialMainBinding(DataBindingComponent dataBindingComponent, View view, LottieAnimationView lottieAnimationView, MaterialButton materialButton, MaterialButton materialButton2, MaterialButton materialButton3, NestedScrollView nestedScrollView, NestedScrollView nestedScrollView2, LottieAnimationView lottieAnimationView2, MotoBudsImageView motoBudsImageView, ImageView imageView, MotoBudsImageView motoBudsImageView2, LinearLayout linearLayout, RelativeLayout relativeLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(dataBindingComponent, view, 2);
        this.z = lottieAnimationView;
        this.A = materialButton;
        this.B = materialButton2;
        this.C = materialButton3;
        this.D = nestedScrollView;
        this.E = nestedScrollView2;
        this.F = lottieAnimationView2;
        this.G = motoBudsImageView;
        this.H = imageView;
        this.I = motoBudsImageView2;
        this.J = linearLayout;
        this.K = relativeLayout;
        this.L = textView;
        this.M = textView2;
        this.N = textView3;
        this.O = textView4;
    }

    public abstract void z(BudsDetailedInfoViewModel budsDetailedInfoViewModel);
}
