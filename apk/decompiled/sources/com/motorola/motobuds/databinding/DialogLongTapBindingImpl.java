package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.button.MaterialButton;
import com.motorola.motobuds.R;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class DialogLongTapBindingImpl extends DialogLongTapBinding {
    public static final SparseIntArray B;
    public long A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.iv_long_tap, 2);
        sparseIntArray.put(R.id.tv_long_tap, 3);
        sparseIntArray.put(R.id.tv_long_tap_desc, 4);
        sparseIntArray.put(R.id.clAI, 5);
        sparseIntArray.put(R.id.rbAI, 6);
        sparseIntArray.put(R.id.clVoiceAssistance, 7);
        sparseIntArray.put(R.id.rbVoiceAssistance, 8);
        sparseIntArray.put(R.id.tvVoiceAssistance, 9);
        sparseIntArray.put(R.id.clNoiseControl, 10);
        sparseIntArray.put(R.id.rbNoiseControl, 11);
        sparseIntArray.put(R.id.tvNoiseControl, 12);
        sparseIntArray.put(R.id.clNone, 13);
        sparseIntArray.put(R.id.rbNone, 14);
        sparseIntArray.put(R.id.tvNone, 15);
        sparseIntArray.put(R.id.btn_apply, 16);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DialogLongTapBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        Object[] objArrP = ViewDataBinding.p(dataBindingComponent, view, 17, null, B);
        MaterialButton materialButton = (MaterialButton) objArrP[16];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrP[10];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrP[13];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrP[7];
        RadioButton radioButton = (RadioButton) objArrP[6];
        RadioButton radioButton2 = (RadioButton) objArrP[11];
        RadioButton radioButton3 = (RadioButton) objArrP[14];
        RadioButton radioButton4 = (RadioButton) objArrP[8];
        TextView textView = (TextView) objArrP[1];
        super(dataBindingComponent, view, materialButton, constraintLayout, constraintLayout2, constraintLayout3, radioButton, radioButton2, radioButton3, radioButton4, textView);
        this.A = -1L;
        ((NestedScrollView) objArrP[0]).setTag(null);
        this.z.setTag(null);
        view.setTag(R.id.dataBinding, this);
        n();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        long j;
        synchronized (this) {
            j = this.A;
            this.A = 0L;
        }
        long j2 = j & 7;
        int iU = 0;
        if (j2 != 0) {
            x(0, null);
            iU = ViewDataBinding.u(null);
        }
        if (j2 != 0) {
            this.z.setText(iU);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.A = 4L;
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
            this.A |= 1;
        }
        return true;
    }
}
