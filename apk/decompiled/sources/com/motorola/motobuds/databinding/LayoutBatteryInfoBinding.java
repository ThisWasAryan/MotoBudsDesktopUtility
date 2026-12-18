package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.layouts.AutoScaleTextView;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LayoutBatteryInfoBinding extends ViewDataBinding {
    public final ConstraintLayout A;
    public final CaseOpenLayoutBinding B;
    public Boolean C;
    public Boolean D;
    public Boolean E;
    public Boolean F;
    public BudsDetailedInfoViewModel G;
    public final AutoScaleTextView z;

    public LayoutBatteryInfoBinding(DataBindingComponent dataBindingComponent, View view, AutoScaleTextView autoScaleTextView, ConstraintLayout constraintLayout, CaseOpenLayoutBinding caseOpenLayoutBinding) {
        super(dataBindingComponent, view, 1);
        this.z = autoScaleTextView;
        this.A = constraintLayout;
        this.B = caseOpenLayoutBinding;
    }

    public abstract void A(Boolean bool);

    public abstract void B(Boolean bool);

    public abstract void C(Boolean bool);

    public abstract void D(Boolean bool);

    public abstract void z(BudsDetailedInfoViewModel budsDetailedInfoViewModel);
}
