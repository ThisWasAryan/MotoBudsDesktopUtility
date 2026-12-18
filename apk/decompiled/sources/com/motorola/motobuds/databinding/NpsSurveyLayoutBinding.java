package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NpsSurveyLayoutBinding extends ViewDataBinding {
    public final LinearLayout A;
    public final EditText B;
    public final LinearLayout C;
    public final TextView D;
    public final LinearLayout E;
    public final ConstraintLayout F;
    public final LinearLayoutCompat G;
    public final ConstraintLayout H;
    public final NestedScrollView I;
    public final MaterialButton J;
    public final CommonLayoutToolbarBinding K;
    public final ImageView L;
    public final AppCompatTextView M;
    public final TextView N;
    public final MaterialButton O;
    public final CardView z;

    public NpsSurveyLayoutBinding(DataBindingComponent dataBindingComponent, View view, CardView cardView, LinearLayout linearLayout, EditText editText, LinearLayout linearLayout2, TextView textView, LinearLayout linearLayout3, ConstraintLayout constraintLayout, LinearLayoutCompat linearLayoutCompat, ConstraintLayout constraintLayout2, NestedScrollView nestedScrollView, MaterialButton materialButton, CommonLayoutToolbarBinding commonLayoutToolbarBinding, ImageView imageView, AppCompatTextView appCompatTextView, TextView textView2, MaterialButton materialButton2) {
        super(dataBindingComponent, view, 1);
        this.z = cardView;
        this.A = linearLayout;
        this.B = editText;
        this.C = linearLayout2;
        this.D = textView;
        this.E = linearLayout3;
        this.F = constraintLayout;
        this.G = linearLayoutCompat;
        this.H = constraintLayout2;
        this.I = nestedScrollView;
        this.J = materialButton;
        this.K = commonLayoutToolbarBinding;
        this.L = imageView;
        this.M = appCompatTextView;
        this.N = textView2;
        this.O = materialButton2;
    }
}
