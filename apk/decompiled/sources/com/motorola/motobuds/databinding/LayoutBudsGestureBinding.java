package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.layouts.MotoBudsAnimationView;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LayoutBudsGestureBinding extends ViewDataBinding {
    public final MotoBudsAnimationView z;

    public LayoutBudsGestureBinding(DataBindingComponent dataBindingComponent, View view, MotoBudsAnimationView motoBudsAnimationView) {
        super(dataBindingComponent, view, 0);
        this.z = motoBudsAnimationView;
    }
}
