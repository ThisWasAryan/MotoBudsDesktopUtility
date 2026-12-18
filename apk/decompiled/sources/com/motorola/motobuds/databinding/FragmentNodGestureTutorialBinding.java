package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.button.MaterialButton;
import com.motorola.motobuds.layouts.WebpAnimationView;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentNodGestureTutorialBinding extends ViewDataBinding {
    public final MaterialButton A;
    public final ImageView B;
    public final NestedScrollView C;
    public final TextView D;
    public final MaterialButton E;
    public final FrameLayout F;
    public final LinearLayout G;
    public final LottieAnimationView H;
    public final ConstraintLayout I;
    public final WebpAnimationView J;
    public final TextView K;
    public final TextView L;
    public final MaterialButton z;

    public FragmentNodGestureTutorialBinding(DataBindingComponent dataBindingComponent, View view, MaterialButton materialButton, MaterialButton materialButton2, ImageView imageView, NestedScrollView nestedScrollView, TextView textView, MaterialButton materialButton3, FrameLayout frameLayout, LinearLayout linearLayout, LottieAnimationView lottieAnimationView, ConstraintLayout constraintLayout, WebpAnimationView webpAnimationView, TextView textView2, TextView textView3) {
        super(dataBindingComponent, view, 0);
        this.z = materialButton;
        this.A = materialButton2;
        this.B = imageView;
        this.C = nestedScrollView;
        this.D = textView;
        this.E = materialButton3;
        this.F = frameLayout;
        this.G = linearLayout;
        this.H = lottieAnimationView;
        this.I = constraintLayout;
        this.J = webpAnimationView;
        this.K = textView2;
        this.L = textView3;
    }
}
