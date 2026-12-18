package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.layouts.CustomPreference;
import com.motorola.motobuds.layouts.CustomSwitchPreference;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentOthersBinding extends ViewDataBinding {
    public final CustomPreference A;
    public final CustomPreference B;
    public final CustomSwitchPreference C;
    public final CustomPreference z;

    public FragmentOthersBinding(DataBindingComponent dataBindingComponent, View view, CustomPreference customPreference, CustomPreference customPreference2, CustomPreference customPreference3, CustomSwitchPreference customSwitchPreference) {
        super(dataBindingComponent, view, 0);
        this.z = customPreference;
        this.A = customPreference2;
        this.B = customPreference3;
        this.C = customSwitchPreference;
    }
}
