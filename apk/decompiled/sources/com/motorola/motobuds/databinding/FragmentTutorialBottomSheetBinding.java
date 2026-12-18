package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.button.MaterialButton;
import com.motorola.motobuds.layouts.MotoBudsImageView;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentTutorialBottomSheetBinding extends ViewDataBinding {
    public final View A;
    public final MaterialButton B;
    public final MotoBudsImageView C;
    public final ImageView D;
    public final MotoBudsImageView E;
    public final ProgressBar F;
    public final TextView G;
    public BudsDetailedInfoViewModel H;
    public final View z;

    public FragmentTutorialBottomSheetBinding(DataBindingComponent dataBindingComponent, View view, View view2, View view3, MaterialButton materialButton, MotoBudsImageView motoBudsImageView, ImageView imageView, MotoBudsImageView motoBudsImageView2, ProgressBar progressBar, TextView textView) {
        super(dataBindingComponent, view, 2);
        this.z = view2;
        this.A = view3;
        this.B = materialButton;
        this.C = motoBudsImageView;
        this.D = imageView;
        this.E = motoBudsImageView2;
        this.F = progressBar;
        this.G = textView;
    }

    public abstract void z(BudsDetailedInfoViewModel budsDetailedInfoViewModel);
}
