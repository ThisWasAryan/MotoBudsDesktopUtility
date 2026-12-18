package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.button.MaterialButton;
import com.motorola.motobuds.layouts.MotoBudsAnimationView;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentGestureTutorialBinding extends ViewDataBinding {
    public final MaterialButton A;
    public final MaterialButton B;
    public final MaterialButton C;
    public final NestedScrollView D;
    public final NestedScrollView E;
    public final LottieAnimationView F;
    public final LinearLayout G;
    public final TextView H;
    public final TextView I;
    public final TextView J;
    public final ViewPager K;
    public BudsDetailedInfoViewModel L;
    public final MotoBudsAnimationView z;

    public FragmentGestureTutorialBinding(DataBindingComponent dataBindingComponent, View view, MotoBudsAnimationView motoBudsAnimationView, MaterialButton materialButton, MaterialButton materialButton2, MaterialButton materialButton3, NestedScrollView nestedScrollView, NestedScrollView nestedScrollView2, LottieAnimationView lottieAnimationView, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, ViewPager viewPager) {
        super(dataBindingComponent, view, 2);
        this.z = motoBudsAnimationView;
        this.A = materialButton;
        this.B = materialButton2;
        this.C = materialButton3;
        this.D = nestedScrollView;
        this.E = nestedScrollView2;
        this.F = lottieAnimationView;
        this.G = linearLayout;
        this.H = textView;
        this.I = textView2;
        this.J = textView3;
        this.K = viewPager;
    }

    public abstract void z(BudsDetailedInfoViewModel budsDetailedInfoViewModel);
}
