package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.layouts.MotoBudsImageView;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentFindMyEarbudsBinding extends ViewDataBinding {
    public final AppCompatTextView A;
    public final MotoBudsImageView B;
    public final ImageView C;
    public final ImageView D;
    public final LinearLayoutCompat E;
    public final MotoBudsImageView F;
    public final ImageView G;
    public final ImageView H;
    public final LinearLayoutCompat I;
    public BudsDetailedInfoViewModel J;
    public Boolean K;
    public Boolean L;
    public Boolean M;
    public final AppCompatTextView z;

    public FragmentFindMyEarbudsBinding(DataBindingComponent dataBindingComponent, View view, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, MotoBudsImageView motoBudsImageView, ImageView imageView, ImageView imageView2, LinearLayoutCompat linearLayoutCompat, MotoBudsImageView motoBudsImageView2, ImageView imageView3, ImageView imageView4, LinearLayoutCompat linearLayoutCompat2) {
        super(dataBindingComponent, view, 5);
        this.z = appCompatTextView;
        this.A = appCompatTextView2;
        this.B = motoBudsImageView;
        this.C = imageView;
        this.D = imageView2;
        this.E = linearLayoutCompat;
        this.F = motoBudsImageView2;
        this.G = imageView3;
        this.H = imageView4;
        this.I = linearLayoutCompat2;
    }

    public abstract void A(Boolean bool);

    public abstract void B(Boolean bool);

    public abstract void C(Boolean bool);

    public abstract void z(BudsDetailedInfoViewModel budsDetailedInfoViewModel);
}
