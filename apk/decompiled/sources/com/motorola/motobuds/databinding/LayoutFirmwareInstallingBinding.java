package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.motorola.motobuds.viewmodel.FirmwareUpdateViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LayoutFirmwareInstallingBinding extends ViewDataBinding {
    public final TextView A;
    public final CircularProgressIndicator B;
    public final TextView C;
    public final TextView D;
    public final TextView E;
    public final FrameLayout F;
    public FirmwareUpdateViewModel G;
    public final TextView z;

    public LayoutFirmwareInstallingBinding(DataBindingComponent dataBindingComponent, View view, TextView textView, TextView textView2, CircularProgressIndicator circularProgressIndicator, TextView textView3, TextView textView4, TextView textView5, FrameLayout frameLayout) {
        super(dataBindingComponent, view, 0);
        this.z = textView;
        this.A = textView2;
        this.B = circularProgressIndicator;
        this.C = textView3;
        this.D = textView4;
        this.E = textView5;
        this.F = frameLayout;
    }

    public abstract void z(FirmwareUpdateViewModel firmwareUpdateViewModel);
}
