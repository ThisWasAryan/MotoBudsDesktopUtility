package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.lifecycle.MutableLiveData;
import com.motorola.motobuds.R;
import com.motorola.motobuds.viewmodel.FirmwareUpdateViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class LayoutNoFirmwareBindingImpl extends LayoutNoFirmwareBinding {
    public static final SparseIntArray D;
    public long C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R.id.current_version_title, 3);
        sparseIntArray.put(R.id.status_card, 4);
        sparseIntArray.put(R.id.icon_container, 5);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        long j;
        String str;
        synchronized (this) {
            j = this.C;
            this.C = 0L;
        }
        FirmwareUpdateViewModel firmwareUpdateViewModel = this.B;
        String str2 = null;
        if ((15 & j) != 0) {
            if ((j & 13) == 0) {
                str = null;
            } else {
                MutableLiveData mutableLiveData = firmwareUpdateViewModel != null ? firmwareUpdateViewModel.j : null;
                x(0, mutableLiveData);
                if (mutableLiveData != null) {
                    str = (String) mutableLiveData.d();
                } else {
                    str = null;
                }
            }
            if ((j & 14) != 0) {
                MutableLiveData mutableLiveData2 = firmwareUpdateViewModel != null ? firmwareUpdateViewModel.i : null;
                x(1, mutableLiveData2);
                if (mutableLiveData2 != null) {
                    str2 = (String) mutableLiveData2.d();
                }
            }
        } else {
            str = null;
        }
        if ((14 & j) != 0) {
            TextViewBindingAdapter.a(this.z, str2);
        }
        if ((j & 13) != 0) {
            TextViewBindingAdapter.a(this.A, str);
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
            this.C = 8L;
        }
        t();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean q(int i, int i2, Object obj) {
        if (i == 0) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 1;
            }
            return true;
        }
        if (i != 1) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.C |= 2;
        }
        return true;
    }

    @Override // com.motorola.motobuds.databinding.LayoutNoFirmwareBinding
    public final void z(FirmwareUpdateViewModel firmwareUpdateViewModel) throws Throwable {
        this.B = firmwareUpdateViewModel;
        synchronized (this) {
            this.C |= 4;
        }
        c(14);
        t();
    }
}
