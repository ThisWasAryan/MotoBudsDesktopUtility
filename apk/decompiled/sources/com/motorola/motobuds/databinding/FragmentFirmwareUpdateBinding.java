package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.button.MaterialButton;
import com.motorola.motobuds.layouts.MarqueeMaterialButton;
import com.motorola.motobuds.viewmodel.FirmwareUpdateViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentFirmwareUpdateBinding extends ViewDataBinding {
    public final MarqueeMaterialButton A;
    public final LottieAnimationView B;
    public final MarqueeMaterialButton C;
    public final LayoutFirmwareAvailableBinding D;
    public final LayoutFirmwareCheckBinding E;
    public final LayoutFirmwareFailBinding F;
    public final LayoutFirmwareInstallingBinding G;
    public final ConstraintLayout H;
    public final TextView I;
    public final TextView J;
    public final LayoutNoFirmwareBinding K;
    public final MaterialButton L;
    public final ConstraintLayout M;
    public final MarqueeMaterialButton N;
    public FirmwareUpdateViewModel O;
    public final ConstraintLayout z;

    public FragmentFirmwareUpdateBinding(DataBindingComponent dataBindingComponent, View view, ConstraintLayout constraintLayout, MarqueeMaterialButton marqueeMaterialButton, LottieAnimationView lottieAnimationView, MarqueeMaterialButton marqueeMaterialButton2, LayoutFirmwareAvailableBinding layoutFirmwareAvailableBinding, LayoutFirmwareCheckBinding layoutFirmwareCheckBinding, LayoutFirmwareFailBinding layoutFirmwareFailBinding, LayoutFirmwareInstallingBinding layoutFirmwareInstallingBinding, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, LayoutNoFirmwareBinding layoutNoFirmwareBinding, MaterialButton materialButton, ConstraintLayout constraintLayout3, MarqueeMaterialButton marqueeMaterialButton3) {
        super(dataBindingComponent, view, 5);
        this.z = constraintLayout;
        this.A = marqueeMaterialButton;
        this.B = lottieAnimationView;
        this.C = marqueeMaterialButton2;
        this.D = layoutFirmwareAvailableBinding;
        this.E = layoutFirmwareCheckBinding;
        this.F = layoutFirmwareFailBinding;
        this.G = layoutFirmwareInstallingBinding;
        this.H = constraintLayout2;
        this.I = textView;
        this.J = textView2;
        this.K = layoutNoFirmwareBinding;
        this.L = materialButton;
        this.M = constraintLayout3;
        this.N = marqueeMaterialButton3;
    }

    public abstract void z(FirmwareUpdateViewModel firmwareUpdateViewModel);
}
