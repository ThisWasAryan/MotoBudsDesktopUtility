package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.data.BTDeviceDetails;
import com.motorola.motobuds.layouts.MotoBudsImageView;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LayoutScanDeviceDetailsItemBinding extends ViewDataBinding {
    public static final /* synthetic */ int D = 0;
    public final CardView A;
    public final MotoBudsImageView B;
    public BTDeviceDetails C;
    public final AppCompatTextView z;

    public LayoutScanDeviceDetailsItemBinding(DataBindingComponent dataBindingComponent, View view, AppCompatTextView appCompatTextView, CardView cardView, MotoBudsImageView motoBudsImageView) {
        super(dataBindingComponent, view, 0);
        this.z = appCompatTextView;
        this.A = cardView;
        this.B = motoBudsImageView;
    }

    public abstract void z(BTDeviceDetails bTDeviceDetails);
}
