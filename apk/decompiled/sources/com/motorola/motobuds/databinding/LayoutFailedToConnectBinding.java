package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LayoutFailedToConnectBinding extends ViewDataBinding {
    public final MaterialButton A;
    public final ConstraintLayout B;
    public final MaterialButton z;

    public LayoutFailedToConnectBinding(DataBindingComponent dataBindingComponent, View view, MaterialButton materialButton, MaterialButton materialButton2, ConstraintLayout constraintLayout) {
        super(dataBindingComponent, view, 0);
        this.z = materialButton;
        this.A = materialButton2;
        this.B = constraintLayout;
    }
}
