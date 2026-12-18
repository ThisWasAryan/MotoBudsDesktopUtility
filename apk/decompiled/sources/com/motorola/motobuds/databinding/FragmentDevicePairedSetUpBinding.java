package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentDevicePairedSetUpBinding extends ViewDataBinding {
    public final LayoutWearingInstructionBinding A;
    public final LayoutWelcomeScreenBinding B;
    public final LayoutConnectSuccessBinding z;

    public FragmentDevicePairedSetUpBinding(DataBindingComponent dataBindingComponent, View view, LayoutConnectSuccessBinding layoutConnectSuccessBinding, LayoutWearingInstructionBinding layoutWearingInstructionBinding, LayoutWelcomeScreenBinding layoutWelcomeScreenBinding) {
        super(dataBindingComponent, view, 3);
        this.z = layoutConnectSuccessBinding;
        this.A = layoutWearingInstructionBinding;
        this.B = layoutWelcomeScreenBinding;
    }
}
