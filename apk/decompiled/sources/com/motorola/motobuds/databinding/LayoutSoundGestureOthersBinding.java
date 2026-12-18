package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.card.MaterialCardView;
import com.motorola.motobuds.layouts.MarqueeTextView;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LayoutSoundGestureOthersBinding extends ViewDataBinding {
    public final CardView A;
    public final MaterialCardView B;
    public final CardView C;
    public final MarqueeTextView D;
    public final MarqueeTextView E;
    public final MarqueeTextView F;
    public final MarqueeTextView G;
    public Boolean H;
    public Boolean I;
    public final CardView z;

    public LayoutSoundGestureOthersBinding(DataBindingComponent dataBindingComponent, View view, CardView cardView, CardView cardView2, MaterialCardView materialCardView, CardView cardView3, MarqueeTextView marqueeTextView, MarqueeTextView marqueeTextView2, MarqueeTextView marqueeTextView3, MarqueeTextView marqueeTextView4) {
        super(dataBindingComponent, view, 0);
        this.z = cardView;
        this.A = cardView2;
        this.B = materialCardView;
        this.C = cardView3;
        this.D = marqueeTextView;
        this.E = marqueeTextView2;
        this.F = marqueeTextView3;
        this.G = marqueeTextView4;
    }

    public abstract void A();

    public abstract void B(Boolean bool);

    public abstract void z(Boolean bool);
}
