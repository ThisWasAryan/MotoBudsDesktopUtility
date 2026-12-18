package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.layouts.AutoScaleTextView;
import com.motorola.motobuds.layouts.MarqueeMaterialButton;
import com.motorola.motobuds.layouts.MotoBudsAnimationView;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LayoutConnectSuccessBinding extends ViewDataBinding {
    public final AutoScaleTextView A;
    public final ConstraintLayout B;
    public final MarqueeMaterialButton C;
    public String D;
    public String E;
    public final MotoBudsAnimationView z;

    public LayoutConnectSuccessBinding(DataBindingComponent dataBindingComponent, View view, MotoBudsAnimationView motoBudsAnimationView, AutoScaleTextView autoScaleTextView, ConstraintLayout constraintLayout, MarqueeMaterialButton marqueeMaterialButton) {
        super(dataBindingComponent, view, 0);
        this.z = motoBudsAnimationView;
        this.A = autoScaleTextView;
        this.B = constraintLayout;
        this.C = marqueeMaterialButton;
    }

    public abstract void A(String str);

    public abstract void z(String str);
}
