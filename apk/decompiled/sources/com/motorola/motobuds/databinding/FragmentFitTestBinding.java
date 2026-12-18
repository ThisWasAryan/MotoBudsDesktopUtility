package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.button.MaterialButton;
import com.motorola.motobuds.layouts.AutoScaleTextView;
import com.motorola.motobuds.layouts.MotoBudsImageView;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentFitTestBinding extends ViewDataBinding {
    public final AutoScaleTextView A;
    public final MotoBudsImageView B;
    public final ImageView C;
    public final MotoBudsImageView D;
    public final ImageView E;
    public final MaterialButton F;
    public final MaterialButton G;
    public BudsDetailedInfoViewModel H;
    public final MaterialButton z;

    public FragmentFitTestBinding(DataBindingComponent dataBindingComponent, View view, MaterialButton materialButton, AutoScaleTextView autoScaleTextView, MotoBudsImageView motoBudsImageView, ImageView imageView, MotoBudsImageView motoBudsImageView2, ImageView imageView2, MaterialButton materialButton2, MaterialButton materialButton3) {
        super(dataBindingComponent, view, 4);
        this.z = materialButton;
        this.A = autoScaleTextView;
        this.B = motoBudsImageView;
        this.C = imageView;
        this.D = motoBudsImageView2;
        this.E = imageView2;
        this.F = materialButton2;
        this.G = materialButton3;
    }

    public abstract void z(BudsDetailedInfoViewModel budsDetailedInfoViewModel);
}
