package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import com.motorola.motobuds.R;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class LayoutWelcomeScreenBindingImpl extends LayoutWelcomeScreenBinding {
    public static final SparseIntArray L;
    public long K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.iv_background, 1);
        sparseIntArray.put(R.id.vpParent, 2);
        sparseIntArray.put(R.id.clltrBottom, 3);
        sparseIntArray.put(R.id.dots_indicator, 4);
        sparseIntArray.put(R.id.ibRight, 5);
        sparseIntArray.put(R.id.ibLeft, 6);
        sparseIntArray.put(R.id.clrtlBottom, 7);
        sparseIntArray.put(R.id.rtl_dots_indicator, 8);
        sparseIntArray.put(R.id.ibRtlLeft, 9);
        sparseIntArray.put(R.id.ibRtlRight, 10);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        synchronized (this) {
            this.K = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                return this.K != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.K = 1L;
        }
        t();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean q(int i, int i2, Object obj) {
        return false;
    }
}
