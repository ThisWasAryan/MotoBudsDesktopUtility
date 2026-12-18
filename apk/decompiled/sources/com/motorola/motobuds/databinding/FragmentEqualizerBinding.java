package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.layouts.GeqView;
import com.motorola.motobuds.viewmodel.EqualizerViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentEqualizerBinding extends ViewDataBinding {
    public final GeqView A;
    public EqualizerViewModel B;
    public final MotoEqualizerPresetsBinding z;

    public FragmentEqualizerBinding(DataBindingComponent dataBindingComponent, View view, MotoEqualizerPresetsBinding motoEqualizerPresetsBinding, GeqView geqView) {
        super(dataBindingComponent, view, 4);
        this.z = motoEqualizerPresetsBinding;
        this.A = geqView;
    }

    public abstract void z(EqualizerViewModel equalizerViewModel);
}
