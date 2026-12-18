package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.card.MaterialCardView;
import com.motorola.motobuds.R;
import com.motorola.motobuds.layouts.MarqueeTextView;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class LayoutSoundGestureOthersBindingImpl extends LayoutSoundGestureOthersBinding {
    public static final SparseIntArray R;
    public final LinearLayoutCompat J;
    public final LinearLayoutCompat K;
    public final LinearLayoutCompat L;
    public final LinearLayoutCompat M;
    public final LinearLayoutCompat N;
    public final AppCompatImageView O;
    public final AppCompatImageView P;
    public long Q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        R = sparseIntArray;
        sparseIntArray.put(R.id.tvSoundMaster, 10);
        sparseIntArray.put(R.id.tvGesture, 11);
        sparseIntArray.put(R.id.tvMore, 12);
        sparseIntArray.put(R.id.others_row_2, 13);
        sparseIntArray.put(R.id.tvMoreRow2, 14);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LayoutSoundGestureOthersBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        Object[] objArrP = ViewDataBinding.p(dataBindingComponent, view, 15, null, R);
        super(dataBindingComponent, view, (CardView) objArrP[4], (CardView) objArrP[6], (MaterialCardView) objArrP[13], (CardView) objArrP[2], (MarqueeTextView) objArrP[11], (MarqueeTextView) objArrP[12], (MarqueeTextView) objArrP[14], (MarqueeTextView) objArrP[10]);
        this.Q = -1L;
        this.z.setTag(null);
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArrP[0];
        this.J = linearLayoutCompat;
        linearLayoutCompat.setTag(null);
        LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) objArrP[1];
        this.K = linearLayoutCompat2;
        linearLayoutCompat2.setTag(null);
        LinearLayoutCompat linearLayoutCompat3 = (LinearLayoutCompat) objArrP[3];
        this.L = linearLayoutCompat3;
        linearLayoutCompat3.setTag(null);
        LinearLayoutCompat linearLayoutCompat4 = (LinearLayoutCompat) objArrP[5];
        this.M = linearLayoutCompat4;
        linearLayoutCompat4.setTag(null);
        LinearLayoutCompat linearLayoutCompat5 = (LinearLayoutCompat) objArrP[7];
        this.N = linearLayoutCompat5;
        linearLayoutCompat5.setTag(null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrP[8];
        this.O = appCompatImageView;
        appCompatImageView.setTag(null);
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrP[9];
        this.P = appCompatImageView2;
        appCompatImageView2.setTag(null);
        this.A.setTag(null);
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        n();
    }

    @Override // com.motorola.motobuds.databinding.LayoutSoundGestureOthersBinding
    public final void A() throws Throwable {
        synchronized (this) {
            this.Q |= 1;
        }
        c(22);
        t();
    }

    @Override // com.motorola.motobuds.databinding.LayoutSoundGestureOthersBinding
    public final void B(Boolean bool) throws Throwable {
        this.I = bool;
        synchronized (this) {
            this.Q |= 2;
        }
        c(24);
        t();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x005f A[PHI: r2
  0x005f: PHI (r2v3 long) = (r2v2 long), (r2v6 long) binds: [B:25:0x0047, B:32:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        long j;
        int i;
        float f;
        boolean zV;
        int i2;
        synchronized (this) {
            j = this.Q;
            this.Q = 0L;
        }
        Boolean bool = this.I;
        Boolean bool2 = this.H;
        long j2 = j & 17;
        if (j2 != 0) {
            if (j2 != 0) {
                j |= 2080;
            }
            i = 3;
        } else {
            i = 0;
        }
        long j3 = j & 18;
        if (j3 != 0) {
            zV = ViewDataBinding.v(bool);
            if (j3 != 0) {
                j |= zV ? 256L : 128L;
            }
            f = zV ? 1.0f : 0.42f;
        } else {
            f = 0.0f;
            zV = false;
        }
        long j4 = j & 24;
        if (j4 != 0) {
            boolean zV2 = ViewDataBinding.v(bool2);
            if (j4 != 0) {
                j |= zV2 ? 1024L : 512L;
            }
            if (zV2) {
                i2 = 0;
            } else {
                i2 = 8;
            }
        } else {
            i2 = 0;
        }
        if ((18 & j) != 0) {
            this.z.setEnabled(zV);
            this.z.setClickable(zV);
            this.J.setEnabled(zV);
            this.L.setEnabled(zV);
            this.M.setEnabled(zV);
            this.N.setEnabled(zV);
            this.A.setEnabled(zV);
            this.A.setClickable(zV);
            this.C.setEnabled(zV);
            this.C.setClickable(zV);
            if (ViewDataBinding.t >= 11) {
                this.J.setAlpha(f);
            }
        }
        if ((17 & j) != 0) {
            this.K.setWeightSum(i);
            this.A.setVisibility(0);
        }
        if ((j & 24) != 0) {
            this.O.setVisibility(i2);
            this.P.setVisibility(i2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                return this.Q != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.Q = 16L;
        }
        t();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean q(int i, int i2, Object obj) {
        return false;
    }

    @Override // com.motorola.motobuds.databinding.LayoutSoundGestureOthersBinding
    public final void z(Boolean bool) throws Throwable {
        this.H = bool;
        synchronized (this) {
            this.Q |= 8;
        }
        c(20);
        t();
    }
}
