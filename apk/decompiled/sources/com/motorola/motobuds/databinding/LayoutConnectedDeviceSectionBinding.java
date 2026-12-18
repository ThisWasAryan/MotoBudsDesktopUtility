package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.layouts.CustomPreference;
import com.motorola.motobuds.layouts.CustomSwitchPreference;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LayoutConnectedDeviceSectionBinding extends ViewDataBinding {
    public final RelativeLayout A;
    public final CustomPreference B;
    public final AppCompatImageView C;
    public final LinearLayout D;
    public final View E;
    public final LinearLayout F;
    public final SeekBar G;
    public final CustomSwitchPreference H;
    public final CustomSwitchPreference I;
    public final CustomSwitchPreference J;
    public final CustomSwitchPreference K;
    public final CustomSwitchPreference L;
    public final TextView M;
    public final CustomPreference N;
    public Boolean O;
    public BudsDetailedInfoViewModel P;
    public final CustomPreference z;

    public LayoutConnectedDeviceSectionBinding(DataBindingComponent dataBindingComponent, View view, CustomPreference customPreference, RelativeLayout relativeLayout, CustomPreference customPreference2, AppCompatImageView appCompatImageView, LinearLayout linearLayout, View view2, LinearLayout linearLayout2, SeekBar seekBar, CustomSwitchPreference customSwitchPreference, CustomSwitchPreference customSwitchPreference2, CustomSwitchPreference customSwitchPreference3, CustomSwitchPreference customSwitchPreference4, CustomSwitchPreference customSwitchPreference5, TextView textView, CustomPreference customPreference3) {
        super(dataBindingComponent, view, 5);
        this.z = customPreference;
        this.A = relativeLayout;
        this.B = customPreference2;
        this.C = appCompatImageView;
        this.D = linearLayout;
        this.E = view2;
        this.F = linearLayout2;
        this.G = seekBar;
        this.H = customSwitchPreference;
        this.I = customSwitchPreference2;
        this.J = customSwitchPreference3;
        this.K = customSwitchPreference4;
        this.L = customSwitchPreference5;
        this.M = textView;
        this.N = customPreference3;
    }

    public abstract void A(Boolean bool);

    public abstract void z(BudsDetailedInfoViewModel budsDetailedInfoViewModel);
}
