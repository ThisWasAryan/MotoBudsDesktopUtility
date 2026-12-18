package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentBudsDetailsBinding extends ViewDataBinding {
    public final DotsIndicator A;
    public final ViewPager2 B;
    public final LayoutBatteryInfoBinding C;
    public final LinearLayoutCompat D;
    public final LayoutConnectedDeviceSectionBinding E;
    public final View F;
    public final ConstraintLayout G;
    public final NestedScrollView H;
    public final LayoutSoundGestureOthersBinding I;
    public Boolean J;
    public Boolean K;
    public BudsDetailedInfoViewModel L;
    public final LayoutAncBinding z;

    public FragmentBudsDetailsBinding(DataBindingComponent dataBindingComponent, View view, LayoutAncBinding layoutAncBinding, DotsIndicator dotsIndicator, ViewPager2 viewPager2, LayoutBatteryInfoBinding layoutBatteryInfoBinding, LinearLayoutCompat linearLayoutCompat, LayoutConnectedDeviceSectionBinding layoutConnectedDeviceSectionBinding, View view2, ConstraintLayout constraintLayout, NestedScrollView nestedScrollView, LayoutSoundGestureOthersBinding layoutSoundGestureOthersBinding) {
        super(dataBindingComponent, view, 4);
        this.z = layoutAncBinding;
        this.A = dotsIndicator;
        this.B = viewPager2;
        this.C = layoutBatteryInfoBinding;
        this.D = linearLayoutCompat;
        this.E = layoutConnectedDeviceSectionBinding;
        this.F = view2;
        this.G = constraintLayout;
        this.H = nestedScrollView;
        this.I = layoutSoundGestureOthersBinding;
    }

    public abstract void A(Boolean bool);

    public abstract void B(Boolean bool);

    public abstract void z(BudsDetailedInfoViewModel budsDetailedInfoViewModel);
}
