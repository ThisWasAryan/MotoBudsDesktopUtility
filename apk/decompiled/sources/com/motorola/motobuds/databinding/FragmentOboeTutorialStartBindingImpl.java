package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.R;
import com.motorola.motobuds.layouts.MotoBudsImageView;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class FragmentOboeTutorialStartBindingImpl extends FragmentOboeTutorialStartBinding {
    public static final SparseIntArray C;
    public long B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(R.id.clMain, 3);
        sparseIntArray.put(R.id.tvSubtitle, 4);
        sparseIntArray.put(R.id.llimage, 5);
        sparseIntArray.put(R.id.llLeftBud, 6);
        sparseIntArray.put(R.id.tvLeftBud, 7);
        sparseIntArray.put(R.id.tvRightBud, 8);
        sparseIntArray.put(R.id.tvInEar, 9);
        sparseIntArray.put(R.id.btStart, 10);
        sparseIntArray.put(R.id.pbStart, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FragmentOboeTutorialStartBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        Object[] objArrP = ViewDataBinding.p(dataBindingComponent, view, 12, null, C);
        MotoBudsImageView motoBudsImageView = (MotoBudsImageView) objArrP[1];
        MotoBudsImageView motoBudsImageView2 = (MotoBudsImageView) objArrP[2];
        super(dataBindingComponent, view, motoBudsImageView, motoBudsImageView2);
        this.B = -1L;
        this.z.setTag(null);
        this.A.setTag(null);
        ((LinearLayout) objArrP[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        n();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() throws IOException {
        long j;
        synchronized (this) {
            j = this.B;
            this.B = 0L;
        }
        if ((27 & j) != 0) {
            if ((j & 25) != 0) {
                y(0, null);
            }
            if ((j & 26) != 0) {
                y(1, null);
            }
        }
        if ((j & 26) != 0) {
            this.z.setColorId(null);
            this.A.setColorId(null);
        }
        if ((j & 25) != 0) {
            this.z.setModelId(null);
            this.A.setModelId(null);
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
            this.B = 16L;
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
                this.B |= 1;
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
            this.B |= 2;
        }
        return true;
    }
}
