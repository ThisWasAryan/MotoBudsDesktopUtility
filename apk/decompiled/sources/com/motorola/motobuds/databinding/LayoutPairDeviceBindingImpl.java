package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import com.motorola.motobuds.R;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class LayoutPairDeviceBindingImpl extends LayoutPairDeviceBinding {
    public static final SparseIntArray B;
    public long A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.scroll_container, 1);
        sparseIntArray.put(R.id.iv_main_icon, 2);
        sparseIntArray.put(R.id.lav_violin_animation, 3);
        sparseIntArray.put(R.id.card_setting_group, 4);
        sparseIntArray.put(R.id.ivPair, 5);
        sparseIntArray.put(R.id.tvPairIns, 6);
        sparseIntArray.put(R.id.ivBluetooth, 7);
        sparseIntArray.put(R.id.bottom_button_container, 8);
        sparseIntArray.put(R.id.rescan_button, 9);
        sparseIntArray.put(R.id.settings_btn, 10);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        synchronized (this) {
            this.A = 0L;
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
            this.A = 1L;
        }
        t();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean q(int i, int i2, Object obj) {
        return false;
    }
}
