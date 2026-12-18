package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.layouts.CustomPreference;
import com.motorola.motobuds.layouts.CustomSwitchPreference;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentSoundBinding extends ViewDataBinding {
    public final CustomPreference A;
    public final LinearLayoutCompat B;
    public final CardView C;
    public final CustomSwitchPreference D;
    public final CustomSwitchPreference E;
    public final CustomSwitchPreference F;
    public final CustomSwitchPreference G;
    public final CustomSwitchPreference H;
    public final CustomPreference I;
    public final CustomSwitchPreference J;
    public Boolean K;
    public final View z;

    public FragmentSoundBinding(DataBindingComponent dataBindingComponent, View view, View view2, CustomPreference customPreference, LinearLayoutCompat linearLayoutCompat, CardView cardView, CustomSwitchPreference customSwitchPreference, CustomSwitchPreference customSwitchPreference2, CustomSwitchPreference customSwitchPreference3, CustomSwitchPreference customSwitchPreference4, CustomSwitchPreference customSwitchPreference5, CustomPreference customPreference2, CustomSwitchPreference customSwitchPreference6) {
        super(dataBindingComponent, view, 0);
        this.z = view2;
        this.A = customPreference;
        this.B = linearLayoutCompat;
        this.C = cardView;
        this.D = customSwitchPreference;
        this.E = customSwitchPreference2;
        this.F = customSwitchPreference3;
        this.G = customSwitchPreference4;
        this.H = customSwitchPreference5;
        this.I = customPreference2;
        this.J = customSwitchPreference6;
    }

    public abstract void z(Boolean bool);
}
