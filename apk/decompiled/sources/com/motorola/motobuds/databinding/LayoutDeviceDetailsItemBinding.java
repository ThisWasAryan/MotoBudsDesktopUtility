package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.card.MaterialCardView;
import com.motorola.motobuds.data.BTDeviceDetails;
import com.motorola.motobuds.layouts.MarqueeTextView;
import com.motorola.motobuds.layouts.MotoBudsImageView;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LayoutDeviceDetailsItemBinding extends ViewDataBinding {
    public static final /* synthetic */ int F = 0;
    public final MaterialCardView A;
    public final MotoBudsImageView B;
    public final AppCompatImageView C;
    public final MarqueeTextView D;
    public BTDeviceDetails E;
    public final MaterialCardView z;

    public LayoutDeviceDetailsItemBinding(DataBindingComponent dataBindingComponent, View view, MaterialCardView materialCardView, MaterialCardView materialCardView2, MotoBudsImageView motoBudsImageView, AppCompatImageView appCompatImageView, MarqueeTextView marqueeTextView) {
        super(dataBindingComponent, view, 0);
        this.z = materialCardView;
        this.A = materialCardView2;
        this.B = motoBudsImageView;
        this.C = appCompatImageView;
        this.D = marqueeTextView;
    }

    public abstract void z(BTDeviceDetails bTDeviceDetails);
}
