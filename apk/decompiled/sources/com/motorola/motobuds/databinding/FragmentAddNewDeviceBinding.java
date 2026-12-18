package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentAddNewDeviceBinding extends ViewDataBinding {
    public final LayoutFailedToConnectBinding A;
    public final LayoutConnectingDeviceProgressBinding B;
    public final RecyclerView C;
    public final ConstraintLayout D;
    public final LayoutScanFailBinding E;
    public final LottieAnimationView F;
    public final LayoutScanDeviceBinding G;
    public final AppCompatTextView H;
    public final MaterialButton I;
    public final MaterialButton z;

    public FragmentAddNewDeviceBinding(DataBindingComponent dataBindingComponent, View view, MaterialButton materialButton, LayoutFailedToConnectBinding layoutFailedToConnectBinding, LayoutConnectingDeviceProgressBinding layoutConnectingDeviceProgressBinding, RecyclerView recyclerView, ConstraintLayout constraintLayout, LayoutScanFailBinding layoutScanFailBinding, LottieAnimationView lottieAnimationView, LayoutScanDeviceBinding layoutScanDeviceBinding, AppCompatTextView appCompatTextView, MaterialButton materialButton2) {
        super(dataBindingComponent, view, 4);
        this.z = materialButton;
        this.A = layoutFailedToConnectBinding;
        this.B = layoutConnectingDeviceProgressBinding;
        this.C = recyclerView;
        this.D = constraintLayout;
        this.E = layoutScanFailBinding;
        this.F = lottieAnimationView;
        this.G = layoutScanDeviceBinding;
        this.H = appCompatTextView;
        this.I = materialButton2;
    }
}
