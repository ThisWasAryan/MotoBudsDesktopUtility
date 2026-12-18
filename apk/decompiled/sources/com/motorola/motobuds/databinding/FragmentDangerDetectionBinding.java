package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.materialswitch.MaterialSwitch;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentDangerDetectionBinding extends ViewDataBinding {
    public final MaterialSwitch A;
    public final MaterialCardView z;

    public FragmentDangerDetectionBinding(DataBindingComponent dataBindingComponent, View view, MaterialCardView materialCardView, MaterialSwitch materialSwitch) {
        super(dataBindingComponent, view, 0);
        this.z = materialCardView;
        this.A = materialSwitch;
    }
}
