package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.motorola.motobuds.layouts.AutoScaleTextView;
import com.motorola.motobuds.layouts.MarqueeMaterialButton;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LayoutScanFailBinding extends ViewDataBinding {
    public static final /* synthetic */ int H = 0;
    public final LottieAnimationView A;
    public final ConstraintLayout B;
    public final ScrollView C;
    public final MarqueeMaterialButton D;
    public final FrameLayout E;
    public final AutoScaleTextView F;
    public final AutoScaleTextView G;
    public final ConstraintLayout z;

    public LayoutScanFailBinding(DataBindingComponent dataBindingComponent, View view, ConstraintLayout constraintLayout, LottieAnimationView lottieAnimationView, ConstraintLayout constraintLayout2, ScrollView scrollView, MarqueeMaterialButton marqueeMaterialButton, FrameLayout frameLayout, AutoScaleTextView autoScaleTextView, AutoScaleTextView autoScaleTextView2) {
        super(dataBindingComponent, view, 0);
        this.z = constraintLayout;
        this.A = lottieAnimationView;
        this.B = constraintLayout2;
        this.C = scrollView;
        this.D = marqueeMaterialButton;
        this.E = frameLayout;
        this.F = autoScaleTextView;
        this.G = autoScaleTextView2;
    }
}
