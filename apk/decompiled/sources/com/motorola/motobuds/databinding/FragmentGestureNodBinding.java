package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.motorola.motobuds.layouts.CustomSwitchCardView;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentGestureNodBinding extends ViewDataBinding {
    public final CustomSwitchCardView A;
    public final CustomSwitchCardView B;
    public final LottieAnimationView C;
    public final LinearLayout D;
    public final CustomSwitchCardView z;

    public FragmentGestureNodBinding(DataBindingComponent dataBindingComponent, View view, CustomSwitchCardView customSwitchCardView, CustomSwitchCardView customSwitchCardView2, CustomSwitchCardView customSwitchCardView3, LottieAnimationView lottieAnimationView, LinearLayout linearLayout) {
        super(dataBindingComponent, view, 0);
        this.z = customSwitchCardView;
        this.A = customSwitchCardView2;
        this.B = customSwitchCardView3;
        this.C = lottieAnimationView;
        this.D = linearLayout;
    }
}
