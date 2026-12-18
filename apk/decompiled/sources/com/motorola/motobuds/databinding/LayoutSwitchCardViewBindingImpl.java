package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import com.motorola.motobuds.R;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class LayoutSwitchCardViewBindingImpl extends LayoutSwitchCardViewBinding {
    public static final SparseIntArray H;
    public long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.llTitle, 1);
        sparseIntArray.put(R.id.tvTapText, 2);
        sparseIntArray.put(R.id.tvTapSubText, 3);
        sparseIntArray.put(R.id.switch_layout, 4);
        sparseIntArray.put(R.id.switchTap, 5);
        sparseIntArray.put(R.id.tvWarningText, 6);
        sparseIntArray.put(R.id.tvBudsToneAi, 7);
        sparseIntArray.put(R.id.tvSummaryText, 8);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        synchronized (this) {
            this.G = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.G = 2L;
        }
        t();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean q(int i, int i2, Object obj) {
        return false;
    }
}
