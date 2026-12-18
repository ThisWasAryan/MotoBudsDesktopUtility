package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import com.motorola.motobuds.R;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class LayoutConnectSuccessBindingImpl extends LayoutConnectSuccessBinding {
    public static final SparseIntArray G;
    public long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.layout_connecting_success, 2);
        sparseIntArray.put(R.id.ll_text_container, 3);
        sparseIntArray.put(R.id.device_paired_tv, 4);
        sparseIntArray.put(R.id.device_paired_subtitle_tv, 5);
        sparseIntArray.put(R.id.setup_button, 6);
    }

    @Override // com.motorola.motobuds.databinding.LayoutConnectSuccessBinding
    public final void A(String str) throws Throwable {
        this.E = str;
        synchronized (this) {
            this.F |= 1;
        }
        c(8);
        t();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        long j;
        synchronized (this) {
            j = this.F;
            this.F = 0L;
        }
        String str = this.E;
        String str2 = this.D;
        long j2 = 5 & j;
        if ((j & 6) != 0) {
            this.z.setColorId(str2);
        }
        if (j2 != 0) {
            this.z.setModelId(str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                return this.F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.F = 4L;
        }
        t();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean q(int i, int i2, Object obj) {
        return false;
    }

    @Override // com.motorola.motobuds.databinding.LayoutConnectSuccessBinding
    public final void z(String str) throws Throwable {
        this.D = str;
        synchronized (this) {
            this.F |= 2;
        }
        c(3);
        t();
    }
}
