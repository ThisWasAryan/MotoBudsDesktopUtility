package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.data.GestureDialogUiState;
import com.motorola.motobuds.layouts.MotoBudsButton;
import com.motorola.motobuds.viewmodel.GestureControlsViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DialogGestureSettingsBinding extends ViewDataBinding {
    public static final /* synthetic */ int g0 = 0;
    public final MotoBudsButton A;
    public final CheckBox B;
    public final CheckBox C;
    public final CheckBox D;
    public final ConstraintLayout E;
    public final ConstraintLayout F;
    public final ConstraintLayout G;
    public final ConstraintLayout H;
    public final ConstraintLayout I;
    public final ConstraintLayout J;
    public final ConstraintLayout K;
    public final ConstraintLayout L;
    public final ConstraintLayout M;
    public final ConstraintLayout N;
    public final ConstraintLayout O;
    public final ConstraintLayout P;
    public final RadioButton Q;
    public final RadioButton R;
    public final RadioButton S;
    public final RadioButton T;
    public final RadioButton U;
    public final RadioButton V;
    public final RadioButton W;
    public final RadioButton X;
    public final RadioButton Y;
    public final RadioButton Z;
    public final RadioButton a0;
    public final TextView b0;
    public final TextView c0;
    public final TextView d0;
    public GestureControlsViewModel e0;
    public GestureDialogUiState f0;
    public final MotoBudsButton z;

    public DialogGestureSettingsBinding(DataBindingComponent dataBindingComponent, View view, MotoBudsButton motoBudsButton, MotoBudsButton motoBudsButton2, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, ConstraintLayout constraintLayout6, ConstraintLayout constraintLayout7, ConstraintLayout constraintLayout8, ConstraintLayout constraintLayout9, ConstraintLayout constraintLayout10, ConstraintLayout constraintLayout11, ConstraintLayout constraintLayout12, RadioButton radioButton, RadioButton radioButton2, RadioButton radioButton3, RadioButton radioButton4, RadioButton radioButton5, RadioButton radioButton6, RadioButton radioButton7, RadioButton radioButton8, RadioButton radioButton9, RadioButton radioButton10, RadioButton radioButton11, TextView textView, TextView textView2, TextView textView3) {
        super(dataBindingComponent, view, 1);
        this.z = motoBudsButton;
        this.A = motoBudsButton2;
        this.B = checkBox;
        this.C = checkBox2;
        this.D = checkBox3;
        this.E = constraintLayout;
        this.F = constraintLayout2;
        this.G = constraintLayout3;
        this.H = constraintLayout4;
        this.I = constraintLayout5;
        this.J = constraintLayout6;
        this.K = constraintLayout7;
        this.L = constraintLayout8;
        this.M = constraintLayout9;
        this.N = constraintLayout10;
        this.O = constraintLayout11;
        this.P = constraintLayout12;
        this.Q = radioButton;
        this.R = radioButton2;
        this.S = radioButton3;
        this.T = radioButton4;
        this.U = radioButton5;
        this.V = radioButton6;
        this.W = radioButton7;
        this.X = radioButton8;
        this.Y = radioButton9;
        this.Z = radioButton10;
        this.a0 = radioButton11;
        this.b0 = textView;
        this.c0 = textView2;
        this.d0 = textView3;
    }

    public abstract void A(GestureDialogUiState gestureDialogUiState);

    public abstract void z(GestureControlsViewModel gestureControlsViewModel);
}
