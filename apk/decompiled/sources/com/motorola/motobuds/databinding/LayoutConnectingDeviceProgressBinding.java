package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.layouts.MotoBudsImageView;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LayoutConnectingDeviceProgressBinding extends ViewDataBinding {
    public final ConstraintLayout A;
    public final MotoBudsImageView z;

    public LayoutConnectingDeviceProgressBinding(DataBindingComponent dataBindingComponent, View view, MotoBudsImageView motoBudsImageView, ConstraintLayout constraintLayout) {
        super(dataBindingComponent, view, 0);
        this.z = motoBudsImageView;
        this.A = constraintLayout;
    }
}
