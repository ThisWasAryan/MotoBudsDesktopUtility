package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LayoutFirmwareAvailableInfoBinding extends ViewDataBinding {
    public final AppCompatTextView A;
    public final CardView z;

    public LayoutFirmwareAvailableInfoBinding(DataBindingComponent dataBindingComponent, View view, CardView cardView, AppCompatTextView appCompatTextView) {
        super(dataBindingComponent, view, 1);
        this.z = cardView;
        this.A = appCompatTextView;
    }
}
