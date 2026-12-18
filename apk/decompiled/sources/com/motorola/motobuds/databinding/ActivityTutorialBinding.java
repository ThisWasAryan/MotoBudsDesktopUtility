package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentContainerView;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ActivityTutorialBinding extends ViewDataBinding {
    public final LayoutHomeToolbarBinding A;
    public final FragmentContainerView B;
    public final MaterialButton z;

    public ActivityTutorialBinding(DataBindingComponent dataBindingComponent, View view, MaterialButton materialButton, LayoutHomeToolbarBinding layoutHomeToolbarBinding, FragmentContainerView fragmentContainerView) {
        super(dataBindingComponent, view, 1);
        this.z = materialButton;
        this.A = layoutHomeToolbarBinding;
        this.B = fragmentContainerView;
    }
}
