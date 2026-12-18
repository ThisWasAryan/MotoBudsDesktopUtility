package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentSupportedBudsBinding extends ViewDataBinding {
    public final ConstraintLayout A;
    public final RecyclerView z;

    public FragmentSupportedBudsBinding(DataBindingComponent dataBindingComponent, View view, RecyclerView recyclerView, ConstraintLayout constraintLayout) {
        super(dataBindingComponent, view, 0);
        this.z = recyclerView;
        this.A = constraintLayout;
    }
}
