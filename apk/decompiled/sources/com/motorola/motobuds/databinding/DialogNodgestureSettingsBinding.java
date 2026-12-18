package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.layouts.MotoBudsButton;
import com.motorola.motobuds.viewmodel.GestureNodControlsViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DialogNodgestureSettingsBinding extends ViewDataBinding {
    public final MotoBudsButton A;
    public final MotoBudsButton B;
    public final RadioButton C;
    public final TextView D;
    public Integer E;
    public GestureNodControlsViewModel F;
    public final RadioButton z;

    public DialogNodgestureSettingsBinding(DataBindingComponent dataBindingComponent, View view, RadioButton radioButton, MotoBudsButton motoBudsButton, MotoBudsButton motoBudsButton2, RadioButton radioButton2, TextView textView) {
        super(dataBindingComponent, view, 0);
        this.z = radioButton;
        this.A = motoBudsButton;
        this.B = motoBudsButton2;
        this.C = radioButton2;
        this.D = textView;
    }

    public abstract void A(Integer num);

    public abstract void z(GestureNodControlsViewModel gestureNodControlsViewModel);
}
