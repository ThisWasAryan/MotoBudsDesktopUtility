package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentSendBugBinding extends ViewDataBinding {
    public final MaterialButton A;
    public final AppCompatTextView z;

    public FragmentSendBugBinding(DataBindingComponent dataBindingComponent, View view, AppCompatTextView appCompatTextView, MaterialButton materialButton) {
        super(dataBindingComponent, view, 0);
        this.z = appCompatTextView;
        this.A = materialButton;
    }
}
