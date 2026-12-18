package com.motorola.motobuds.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.motorola.motobuds.R;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class DialogAiGestureBindingSw600dpImpl extends DialogAiGestureBinding {
    public static final SparseIntArray D;
    public long C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R.id.cl_buttons_container, 3);
        sparseIntArray.put(R.id.fl_ai_gesture_container, 4);
        sparseIntArray.put(R.id.tv_ai_gesture, 5);
        sparseIntArray.put(R.id.tv_ai_gesture_desc, 6);
        sparseIntArray.put(R.id.clAI, 7);
        sparseIntArray.put(R.id.rbAI, 8);
        sparseIntArray.put(R.id.clVoiceAssistance, 9);
        sparseIntArray.put(R.id.rbVoiceAssistance, 10);
        sparseIntArray.put(R.id.tvVoiceAssistance, 11);
        sparseIntArray.put(R.id.clNoiseControl, 12);
        sparseIntArray.put(R.id.rbNoiseControl, 13);
        sparseIntArray.put(R.id.tvNoiseControl, 14);
        sparseIntArray.put(R.id.clNone, 15);
        sparseIntArray.put(R.id.rbNone, 16);
        sparseIntArray.put(R.id.tvNone, 17);
        sparseIntArray.put(R.id.btn_mayBeLater, 18);
        sparseIntArray.put(R.id.btn_enable, 19);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DialogAiGestureBindingSw600dpImpl(DataBindingComponent dataBindingComponent, View view) {
        Object[] objArrP = ViewDataBinding.p(dataBindingComponent, view, 20, null, D);
        MaterialButton materialButton = (MaterialButton) objArrP[19];
        MaterialButton materialButton2 = (MaterialButton) objArrP[18];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrP[7];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrP[12];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrP[15];
        ConstraintLayout constraintLayout4 = (ConstraintLayout) objArrP[9];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrP[1];
        RadioButton radioButton = (RadioButton) objArrP[8];
        RadioButton radioButton2 = (RadioButton) objArrP[13];
        RadioButton radioButton3 = (RadioButton) objArrP[16];
        RadioButton radioButton4 = (RadioButton) objArrP[10];
        TextView textView = (TextView) objArrP[2];
        super(dataBindingComponent, view, materialButton, materialButton2, constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4, null, appCompatImageView, radioButton, radioButton2, radioButton3, radioButton4, textView, (TextView) objArrP[14], (TextView) objArrP[17], (TextView) objArrP[11]);
        this.C = -1L;
        this.A.setTag(null);
        ((MaterialCardView) objArrP[0]).setTag(null);
        this.B.setTag(null);
        view.setTag(R.id.dataBinding, this);
        n();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0044 A[PHI: r9
  0x0044: PHI (r9v1 int) = (r9v0 int), (r9v3 int) binds: [B:6:0x0012, B:8:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        long j;
        Drawable drawable;
        synchronized (this) {
            j = this.C;
            this.C = 0L;
        }
        int iU = 0;
        Drawable drawableA = null;
        if ((j & 7) != 0) {
            x(0, null);
            iU = ViewDataBinding.u(null);
            long j2 = j & 6;
            if (j2 != 0) {
                if (j2 != 0) {
                    j |= 40;
                }
                Drawable drawableA2 = AppCompatResources.a(this.A.getContext(), R.drawable.moto_ai_gesture);
                drawableA = AppCompatResources.a(this.A.getContext(), R.drawable.gradient_ai_gesture);
                drawable = drawableA2;
            } else {
                drawable = null;
            }
        } else {
            drawable = null;
        }
        if ((6 & j) != 0) {
            this.A.setBackground(drawableA);
            this.A.setImageDrawable(drawable);
        }
        if ((j & 7) != 0) {
            this.B.setText(iU);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.C = 4L;
        }
        t();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean q(int i, int i2, Object obj) {
        if (i != 0) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.C |= 1;
        }
        return true;
    }
}
