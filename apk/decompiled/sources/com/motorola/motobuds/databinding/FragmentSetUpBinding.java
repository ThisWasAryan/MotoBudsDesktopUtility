package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.button.MaterialButton;
import com.motorola.motobuds.layouts.MotoBudsImageView;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentSetUpBinding extends ViewDataBinding {
    public final NestedScrollView A;
    public final MaterialButton B;
    public final ConstraintLayout C;
    public final AppCompatTextView D;
    public final MotoBudsImageView z;

    public FragmentSetUpBinding(DataBindingComponent dataBindingComponent, View view, MotoBudsImageView motoBudsImageView, NestedScrollView nestedScrollView, MaterialButton materialButton, ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView) {
        super(dataBindingComponent, view, 0);
        this.z = motoBudsImageView;
        this.A = nestedScrollView;
        this.B = materialButton;
        this.C = constraintLayout;
        this.D = appCompatTextView;
    }
}
