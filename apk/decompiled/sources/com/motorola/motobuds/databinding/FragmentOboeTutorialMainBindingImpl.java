package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import androidx.databinding.ObservableField;
import com.motorola.motobuds.R;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class FragmentOboeTutorialMainBindingImpl extends FragmentOboeTutorialMainBinding {
    public static final SparseIntArray R;
    public long Q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        R = sparseIntArray;
        sparseIntArray.put(R.id.clMain, 3);
        sparseIntArray.put(R.id.llSkip, 4);
        sparseIntArray.put(R.id.iv_skip, 5);
        sparseIntArray.put(R.id.llimage, 6);
        sparseIntArray.put(R.id.llLeftBud, 7);
        sparseIntArray.put(R.id.tvInEar, 8);
        sparseIntArray.put(R.id.rlPlayPause, 9);
        sparseIntArray.put(R.id.iv_play_pause, 10);
        sparseIntArray.put(R.id.av_play, 11);
        sparseIntArray.put(R.id.tvPlayPause, 12);
        sparseIntArray.put(R.id.pbStart, 13);
        sparseIntArray.put(R.id.clGestureCompleted, 14);
        sparseIntArray.put(R.id.ivDoneSmiley, 15);
        sparseIntArray.put(R.id.tvThatAll, 16);
        sparseIntArray.put(R.id.tvSubtitle, 17);
        sparseIntArray.put(R.id.btnGestureNavigate, 18);
        sparseIntArray.put(R.id.btnDone, 19);
        sparseIntArray.put(R.id.btnDone2, 20);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    @Override // androidx.databinding.ViewDataBinding
    public final void e() throws IOException {
        long j;
        String str;
        synchronized (this) {
            j = this.Q;
            this.Q = 0L;
        }
        BudsDetailedInfoViewModel budsDetailedInfoViewModel = this.P;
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
            this.G.setColorId(str2);
            this.I.setColorId(str2);
        }
        if ((j & 25) != 0) {
            this.G.setModelId(str);
            this.I.setModelId(str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                return this.Q != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.Q = 16L;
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
                this.Q |= 1;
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
            this.Q |= 2;
        }
        return true;
    }

    @Override // com.motorola.motobuds.databinding.FragmentOboeTutorialMainBinding
    public final void z(BudsDetailedInfoViewModel budsDetailedInfoViewModel) throws Throwable {
        this.P = budsDetailedInfoViewModel;
        synchronized (this) {
            this.Q |= 8;
        }
        c(5);
        t();
    }
}
