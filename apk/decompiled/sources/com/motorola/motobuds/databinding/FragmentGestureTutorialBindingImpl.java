package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import androidx.databinding.ObservableField;
import com.motorola.motobuds.R;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class FragmentGestureTutorialBindingImpl extends FragmentGestureTutorialBinding {
    public static final SparseIntArray N;
    public long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R.id.clMain, 2);
        sparseIntArray.put(R.id.llBud, 3);
        sparseIntArray.put(R.id.tvStatus, 4);
        sparseIntArray.put(R.id.vpMain, 5);
        sparseIntArray.put(R.id.clGestureCompleted, 6);
        sparseIntArray.put(R.id.ivDoneSmiley, 7);
        sparseIntArray.put(R.id.tvThatAll, 8);
        sparseIntArray.put(R.id.tvSubtitle, 9);
        sparseIntArray.put(R.id.cslButtonBottom, 10);
        sparseIntArray.put(R.id.btnGestureNavigate, 11);
        sparseIntArray.put(R.id.btnDone, 12);
        sparseIntArray.put(R.id.btnDone2, 13);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        long j;
        String str;
        synchronized (this) {
            j = this.M;
            this.M = 0L;
        }
        BudsDetailedInfoViewModel budsDetailedInfoViewModel = this.L;
        String str2 = null;
        if ((27 & j) != 0) {
            if ((j & 25) == 0) {
                str = null;
            } else {
                ObservableField observableField = budsDetailedInfoViewModel != null ? budsDetailedInfoViewModel.n1 : null;
                y(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.g;
                } else {
                    str = null;
                }
            }
            if ((j & 26) != 0) {
                ObservableField observableField2 = budsDetailedInfoViewModel != null ? budsDetailedInfoViewModel.p1 : null;
                y(1, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.g;
                }
            }
        } else {
            str = null;
        }
        if ((26 & j) != 0) {
            this.z.setColorId(str2);
        }
        if ((j & 25) != 0) {
            this.z.setModelId(str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                return this.M != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.M = 16L;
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
                this.M |= 1;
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
            this.M |= 2;
        }
        return true;
    }

    @Override // com.motorola.motobuds.databinding.FragmentGestureTutorialBinding
    public final void z(BudsDetailedInfoViewModel budsDetailedInfoViewModel) throws Throwable {
        this.L = budsDetailedInfoViewModel;
        synchronized (this) {
            this.M |= 8;
        }
        c(5);
        t();
    }
}
