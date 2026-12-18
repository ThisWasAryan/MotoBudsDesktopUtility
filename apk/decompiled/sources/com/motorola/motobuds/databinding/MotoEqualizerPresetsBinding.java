package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.RadioButton;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.viewmodel.EqualizerViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MotoEqualizerPresetsBinding extends ViewDataBinding {
    public final CardView A;
    public final CardView B;
    public final RadioButton C;
    public final CardView D;
    public EqualizerViewModel E;
    public final CardView z;

    public MotoEqualizerPresetsBinding(DataBindingComponent dataBindingComponent, View view, CardView cardView, CardView cardView2, CardView cardView3, RadioButton radioButton, CardView cardView4) {
        super(dataBindingComponent, view, 3);
        this.z = cardView;
        this.A = cardView2;
        this.B = cardView3;
        this.C = radioButton;
        this.D = cardView4;
    }

    public abstract void z(EqualizerViewModel equalizerViewModel);
}
