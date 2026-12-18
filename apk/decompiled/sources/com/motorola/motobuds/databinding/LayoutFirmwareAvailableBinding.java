package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.viewmodel.FirmwareUpdateViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LayoutFirmwareAvailableBinding extends ViewDataBinding {
    public final TextView A;
    public final TextView B;
    public final TextView C;
    public FirmwareUpdateViewModel D;
    public final TextView z;

    public LayoutFirmwareAvailableBinding(DataBindingComponent dataBindingComponent, View view, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(dataBindingComponent, view, 0);
        this.z = textView;
        this.A = textView2;
        this.B = textView3;
        this.C = textView4;
    }

    public abstract void z(FirmwareUpdateViewModel firmwareUpdateViewModel);
}
