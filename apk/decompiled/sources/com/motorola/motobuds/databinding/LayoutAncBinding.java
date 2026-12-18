package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.motorola.motobuds.layouts.CustomSwitchPreference;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LayoutAncBinding extends ViewDataBinding {
    public final LinearLayoutCompat A;
    public final ConstraintLayout B;
    public final CardView C;
    public final View D;
    public final AppCompatImageView E;
    public final RadioButton F;
    public final RadioButton G;
    public final RadioButton H;
    public final RadioButton I;
    public final RadioGroup J;
    public final ConstraintLayout K;
    public final ConstraintLayout L;
    public final MaterialSwitch M;
    public final MaterialSwitch N;
    public Boolean O;
    public BudsDetailedInfoViewModel P;
    public final CustomSwitchPreference z;

    public LayoutAncBinding(DataBindingComponent dataBindingComponent, View view, CustomSwitchPreference customSwitchPreference, LinearLayoutCompat linearLayoutCompat, ConstraintLayout constraintLayout, CardView cardView, View view2, AppCompatImageView appCompatImageView, RadioButton radioButton, RadioButton radioButton2, RadioButton radioButton3, RadioButton radioButton4, RadioGroup radioGroup, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, MaterialSwitch materialSwitch, MaterialSwitch materialSwitch2) {
        super(dataBindingComponent, view, 3);
        this.z = customSwitchPreference;
        this.A = linearLayoutCompat;
        this.B = constraintLayout;
        this.C = cardView;
        this.D = view2;
        this.E = appCompatImageView;
        this.F = radioButton;
        this.G = radioButton2;
        this.H = radioButton3;
        this.I = radioButton4;
        this.J = radioGroup;
        this.K = constraintLayout2;
        this.L = constraintLayout3;
        this.M = materialSwitch;
        this.N = materialSwitch2;
    }

    public abstract void A(Boolean bool);

    public abstract void z(BudsDetailedInfoViewModel budsDetailedInfoViewModel);
}
