package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.progressindicator.LinearProgressIndicator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DialogLogProgressBinding extends ViewDataBinding {
    public static final /* synthetic */ int B = 0;
    public final LinearProgressIndicator A;
    public final MaterialCardView z;

    public DialogLogProgressBinding(DataBindingComponent dataBindingComponent, View view, MaterialCardView materialCardView, LinearProgressIndicator linearProgressIndicator) {
        super(dataBindingComponent, view, 0);
        this.z = materialCardView;
        this.A = linearProgressIndicator;
    }
}
