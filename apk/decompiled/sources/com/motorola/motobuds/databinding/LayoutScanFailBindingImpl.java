package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import com.motorola.motobuds.R;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class LayoutScanFailBindingImpl extends LayoutScanFailBinding {
    public static final SparseIntArray J;
    public long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.scan_fail_scroll_view, 1);
        sparseIntArray.put(R.id.scan_fail_content_container, 2);
        sparseIntArray.put(R.id.lottieAnimationView, 3);
        sparseIntArray.put(R.id.tv_scan_fail_title, 4);
        sparseIntArray.put(R.id.tv_scan_fail_desc, 5);
        sparseIntArray.put(R.id.supported_device_btn, 6);
        sparseIntArray.put(R.id.scan_fail_settings_btn, 7);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        synchronized (this) {
            this.I = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                return this.I != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.I = 1L;
        }
        t();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean q(int i, int i2, Object obj) {
        return false;
    }
}
