package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.Button;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.materialswitch.MaterialSwitch;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentFindMyDeviceBinding extends ViewDataBinding {
    public static final /* synthetic */ int C = 0;
    public final Button A;
    public final MaterialSwitch B;
    public final MaterialCardView z;

    public FragmentFindMyDeviceBinding(DataBindingComponent dataBindingComponent, View view, MaterialCardView materialCardView, Button button, MaterialSwitch materialSwitch) {
        super(dataBindingComponent, view, 0);
        this.z = materialCardView;
        this.A = button;
        this.B = materialSwitch;
    }
}
