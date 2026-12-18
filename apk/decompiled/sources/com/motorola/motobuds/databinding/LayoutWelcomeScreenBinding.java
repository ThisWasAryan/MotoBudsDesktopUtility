package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LayoutWelcomeScreenBinding extends ViewDataBinding {
    public final ConstraintLayout A;
    public final DotsIndicator B;
    public final ImageButton C;
    public final ImageButton D;
    public final ImageButton E;
    public final ImageButton F;
    public final ImageView G;
    public final DotsIndicator H;
    public final ViewPager2 I;
    public final FrameLayout J;
    public final ConstraintLayout z;

    public LayoutWelcomeScreenBinding(DataBindingComponent dataBindingComponent, View view, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, DotsIndicator dotsIndicator, ImageButton imageButton, ImageButton imageButton2, ImageButton imageButton3, ImageButton imageButton4, ImageView imageView, DotsIndicator dotsIndicator2, ViewPager2 viewPager2, FrameLayout frameLayout) {
        super(dataBindingComponent, view, 0);
        this.z = constraintLayout;
        this.A = constraintLayout2;
        this.B = dotsIndicator;
        this.C = imageButton;
        this.D = imageButton2;
        this.E = imageButton3;
        this.F = imageButton4;
        this.G = imageView;
        this.H = dotsIndicator2;
        this.I = viewPager2;
        this.J = frameLayout;
    }
}
