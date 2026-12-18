package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.lifecycle.MutableLiveData;
import com.motorola.motobuds.R;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class FragmentForceOtaBindingImpl extends FragmentForceOtaBinding {
    public static final SparseIntArray D;
    public long C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R.id.constraint_10, 2);
        sparseIntArray.put(R.id.current_version_title, 3);
        sparseIntArray.put(R.id.ivDoneSmiley, 4);
        sparseIntArray.put(R.id.force_ota_substitle, 5);
        sparseIntArray.put(R.id.force_ota_description, 6);
        sparseIntArray.put(R.id.go_to_update, 7);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        long j;
        synchronized (this) {
            j = this.C;
            this.C = 0L;
        }
        BudsDetailedInfoViewModel budsDetailedInfoViewModel = this.B;
        long j2 = j & 13;
        String str = null;
        if (j2 != 0) {
            MutableLiveData mutableLiveData = budsDetailedInfoViewModel != null ? budsDetailedInfoViewModel.r0 : null;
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
        if (i != 0) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.C |= 1;
        }
        return true;
    }

    @Override // com.motorola.motobuds.databinding.FragmentForceOtaBinding
    public final void z(BudsDetailedInfoViewModel budsDetailedInfoViewModel) throws Throwable {
        this.B = budsDetailedInfoViewModel;
        synchronized (this) {
            this.C |= 4;
        }
        c(4);
        t();
    }
}
