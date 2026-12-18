package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.viewmodel.FirmwareUpdateViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LayoutFirmwareCheckBinding extends ViewDataBinding {
    public FirmwareUpdateViewModel A;
    public final TextView z;

    public LayoutFirmwareCheckBinding(DataBindingComponent dataBindingComponent, View view, TextView textView) {
        super(dataBindingComponent, view, 1);
        this.z = textView;
    }

    public abstract void z(FirmwareUpdateViewModel firmwareUpdateViewModel);
}
