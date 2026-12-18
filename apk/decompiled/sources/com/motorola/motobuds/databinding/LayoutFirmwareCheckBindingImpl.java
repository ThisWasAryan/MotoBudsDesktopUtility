package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.lifecycle.MutableLiveData;
import com.motorola.motobuds.R;
import com.motorola.motobuds.viewmodel.FirmwareUpdateViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class LayoutFirmwareCheckBindingImpl extends LayoutFirmwareCheckBinding {
    public static final SparseIntArray C;
    public long B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(R.id.current_version_title, 2);
        sparseIntArray.put(R.id.status_card, 3);
        sparseIntArray.put(R.id.icon_container, 4);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        long j;
        synchronized (this) {
            j = this.B;
            this.B = 0L;
        }
        FirmwareUpdateViewModel firmwareUpdateViewModel = this.A;
        long j2 = j & 7;
        String str = null;
        if (j2 != 0) {
            MutableLiveData mutableLiveData = firmwareUpdateViewModel != null ? firmwareUpdateViewModel.i : null;
            x(0, mutableLiveData);
            if (mutableLiveData != null) {
                str = (String) mutableLiveData.d();
            }
        }
        if (j2 != 0) {
            TextViewBindingAdapter.a(this.z, str);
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
            this.B = 4L;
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

    @Override // com.motorola.motobuds.databinding.LayoutFirmwareCheckBinding
    public final void z(FirmwareUpdateViewModel firmwareUpdateViewModel) throws Throwable {
        this.A = firmwareUpdateViewModel;
        synchronized (this) {
            this.B |= 2;
        }
        c(14);
        t();
    }
}
