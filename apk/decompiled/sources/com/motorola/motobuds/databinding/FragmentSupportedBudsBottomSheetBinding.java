package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentSupportedBudsBottomSheetBinding extends ViewDataBinding {
    public final RecyclerView A;
    public final ImageView z;

    public FragmentSupportedBudsBottomSheetBinding(DataBindingComponent dataBindingComponent, View view, ImageView imageView, RecyclerView recyclerView) {
        super(dataBindingComponent, view, 0);
        this.z = imageView;
        this.A = recyclerView;
    }
}
