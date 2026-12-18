package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.layouts.AutoScaleTextView;
import com.motorola.motobuds.layouts.MotoBudsButton;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentUpdateDetectionBottomSheetBinding extends ViewDataBinding {
    public final MotoBudsButton A;
    public final MotoBudsButton B;
    public final AutoScaleTextView C;
    public final TextView D;
    public final AppCompatImageView z;

    public FragmentUpdateDetectionBottomSheetBinding(DataBindingComponent dataBindingComponent, View view, AppCompatImageView appCompatImageView, MotoBudsButton motoBudsButton, MotoBudsButton motoBudsButton2, AutoScaleTextView autoScaleTextView, TextView textView) {
        super(dataBindingComponent, view, 0);
        this.z = appCompatImageView;
        this.A = motoBudsButton;
        this.B = motoBudsButton2;
        this.C = autoScaleTextView;
        this.D = textView;
    }
}
