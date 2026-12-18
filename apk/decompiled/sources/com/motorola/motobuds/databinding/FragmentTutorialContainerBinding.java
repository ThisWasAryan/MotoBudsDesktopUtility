package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.card.MaterialCardView;
import com.motorola.motobuds.layouts.MarqueeMaterialButton;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentTutorialContainerBinding extends ViewDataBinding {
    public final MarqueeMaterialButton A;
    public final LinearLayoutCompat B;
    public final MaterialCardView z;

    public FragmentTutorialContainerBinding(DataBindingComponent dataBindingComponent, View view, MaterialCardView materialCardView, MarqueeMaterialButton marqueeMaterialButton, LinearLayoutCompat linearLayoutCompat) {
        super(dataBindingComponent, view, 0);
        this.z = materialCardView;
        this.A = marqueeMaterialButton;
        this.B = linearLayoutCompat;
    }
}
