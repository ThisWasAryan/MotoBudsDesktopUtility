package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.materialswitch.MaterialSwitch;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CustomSwitchPreferenceBinding extends ViewDataBinding {
    public static final /* synthetic */ int D = 0;
    public final AppCompatTextView A;
    public final MaterialSwitch B;
    public final AppCompatTextView C;
    public final ConstraintLayout z;

    public CustomSwitchPreferenceBinding(DataBindingComponent dataBindingComponent, View view, ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, MaterialSwitch materialSwitch, AppCompatTextView appCompatTextView2) {
        super(dataBindingComponent, view, 0);
        this.z = constraintLayout;
        this.A = appCompatTextView;
        this.B = materialSwitch;
        this.C = appCompatTextView2;
    }
}
