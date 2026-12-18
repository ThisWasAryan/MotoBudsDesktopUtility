package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DialogWarningDualConnectionBinding extends ViewDataBinding {
    public static final /* synthetic */ int D = 0;
    public final MaterialButton A;
    public final AppCompatTextView B;
    public final AppCompatTextView C;
    public final MaterialButton z;

    public DialogWarningDualConnectionBinding(DataBindingComponent dataBindingComponent, View view, MaterialButton materialButton, MaterialButton materialButton2, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        super(dataBindingComponent, view, 0);
        this.z = materialButton;
        this.A = materialButton2;
        this.B = appCompatTextView;
        this.C = appCompatTextView2;
    }
}
