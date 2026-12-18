package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.ScrollView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LayoutScanDeviceBinding extends ViewDataBinding {
    public static final /* synthetic */ int G = 0;
    public final ConstraintLayout A;
    public final ConstraintLayout B;
    public final ScrollView C;
    public final LottieAnimationView D;
    public final AppCompatTextView E;
    public final AppCompatTextView F;
    public final MaterialButton z;

    public LayoutScanDeviceBinding(DataBindingComponent dataBindingComponent, View view, MaterialButton materialButton, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ScrollView scrollView, LottieAnimationView lottieAnimationView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        super(dataBindingComponent, view, 0);
        this.z = materialButton;
        this.A = constraintLayout;
        this.B = constraintLayout2;
        this.C = scrollView;
        this.D = lottieAnimationView;
        this.E = appCompatTextView;
        this.F = appCompatTextView2;
    }
}
