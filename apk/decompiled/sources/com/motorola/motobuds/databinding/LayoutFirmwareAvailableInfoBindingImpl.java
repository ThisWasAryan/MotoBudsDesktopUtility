package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.motorola.motobuds.R;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class LayoutFirmwareAvailableInfoBindingImpl extends LayoutFirmwareAvailableInfoBinding {
    public static final SparseIntArray C;
    public long B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(R.id.close_icon, 2);
        sparseIntArray.put(R.id.buttons_layout, 3);
        sparseIntArray.put(R.id.later_button, 4);
        sparseIntArray.put(R.id.view_update_button, 5);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        long j;
        synchronized (this) {
            j = this.B;
            this.B = 0L;
        }
        int i = 0;
        String string = null;
        if ((j & 11) != 0) {
            x(0, null);
            string = this.A.getResources().getString(R.string.firmware_available_notification_text, null);
        }
        long j2 = j & 12;
        if (j2 != 0) {
            if (j2 != 0) {
                j |= 16;
            }
            i = 8;
        }
        if ((12 & j) != 0) {
            this.z.setVisibility(i);
        }
        if ((j & 11) != 0) {
            TextViewBindingAdapter.a(this.A, string);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.B = 8L;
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
            this.B |= 1;
        }
        return true;
    }
}
