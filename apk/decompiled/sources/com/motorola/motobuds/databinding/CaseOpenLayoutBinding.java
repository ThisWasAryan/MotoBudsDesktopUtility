package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.layouts.AutoScaleTextView;
import com.motorola.motobuds.layouts.MotoBudsImageView;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CaseOpenLayoutBinding extends ViewDataBinding {
    public final AutoScaleTextView A;
    public final AutoScaleTextView B;
    public final AppCompatImageView C;
    public final LinearLayout D;
    public final AppCompatImageView E;
    public final MotoBudsImageView F;
    public final AppCompatImageView G;
    public final AppCompatImageView H;
    public final LinearLayout I;
    public final AppCompatImageView J;
    public final AutoScaleTextView K;
    public final LinearLayoutCompat L;
    public final AppCompatImageView M;
    public final LinearLayout N;
    public final AppCompatImageView O;
    public final AutoScaleTextView P;
    public final AppCompatImageView Q;
    public Boolean R;
    public Boolean S;
    public Boolean T;
    public Boolean U;
    public BudsDetailedInfoViewModel V;
    public final AppCompatImageView z;

    public CaseOpenLayoutBinding(DataBindingComponent dataBindingComponent, View view, AppCompatImageView appCompatImageView, AutoScaleTextView autoScaleTextView, AutoScaleTextView autoScaleTextView2, AppCompatImageView appCompatImageView2, LinearLayout linearLayout, AppCompatImageView appCompatImageView3, MotoBudsImageView motoBudsImageView, AppCompatImageView appCompatImageView4, AppCompatImageView appCompatImageView5, LinearLayout linearLayout2, AppCompatImageView appCompatImageView6, AutoScaleTextView autoScaleTextView3, LinearLayoutCompat linearLayoutCompat, AppCompatImageView appCompatImageView7, LinearLayout linearLayout3, AppCompatImageView appCompatImageView8, AutoScaleTextView autoScaleTextView4, AppCompatImageView appCompatImageView9) {
        super(dataBindingComponent, view, 9);
        this.z = appCompatImageView;
        this.A = autoScaleTextView;
        this.B = autoScaleTextView2;
        this.C = appCompatImageView2;
        this.D = linearLayout;
        this.E = appCompatImageView3;
        this.F = motoBudsImageView;
        this.G = appCompatImageView4;
        this.H = appCompatImageView5;
        this.I = linearLayout2;
        this.J = appCompatImageView6;
        this.K = autoScaleTextView3;
        this.L = linearLayoutCompat;
        this.M = appCompatImageView7;
        this.N = linearLayout3;
        this.O = appCompatImageView8;
        this.P = autoScaleTextView4;
        this.Q = appCompatImageView9;
    }

    public abstract void A(Boolean bool);

    public abstract void B(Boolean bool);

    public abstract void C(Boolean bool);

    public abstract void D(Boolean bool);

    public abstract void z(BudsDetailedInfoViewModel budsDetailedInfoViewModel);
}
