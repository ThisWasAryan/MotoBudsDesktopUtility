package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.motorola.motobuds.R;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class CustomDialogViewBindingImpl extends CustomDialogViewBinding {
    public static final SparseIntArray L;
    public long K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.ibClose, 1);
        sparseIntArray.put(R.id.vpParent, 2);
        sparseIntArray.put(R.id.clltrBottom, 3);
        sparseIntArray.put(R.id.dots_indicator, 4);
        sparseIntArray.put(R.id.ibRight, 5);
        sparseIntArray.put(R.id.ibLeft, 6);
        sparseIntArray.put(R.id.clrtlBottom, 7);
        sparseIntArray.put(R.id.rtl_dots_indicator, 8);
        sparseIntArray.put(R.id.ibRtlLeft, 9);
        sparseIntArray.put(R.id.ibRtlRight, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CustomDialogViewBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        Object[] objArrP = ViewDataBinding.p(dataBindingComponent, view, 11, null, L);
        super(dataBindingComponent, view, (ConstraintLayout) objArrP[3], (ConstraintLayout) objArrP[7], (DotsIndicator) objArrP[4], (ImageButton) objArrP[1], (ImageButton) objArrP[6], (ImageButton) objArrP[5], (ImageButton) objArrP[9], (ImageButton) objArrP[10], (DotsIndicator) objArrP[8], (ViewPager2) objArrP[2]);
        this.K = -1L;
        ((NestedScrollView) objArrP[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        n();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        synchronized (this) {
            this.K = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                return this.K != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.K = 1L;
        }
        t();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean q(int i, int i2, Object obj) {
        return false;
    }
}
