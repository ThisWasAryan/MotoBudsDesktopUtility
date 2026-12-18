package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.motorola.motobuds.R;
import com.motorola.motobuds.data.BTDeviceDetails;
import com.motorola.motobuds.layouts.MotoBudsImageView;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class LayoutScanDeviceDetailsItemBindingImpl extends LayoutScanDeviceDetailsItemBinding {
    public static final SparseIntArray G;
    public final AppCompatTextView E;
    public long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.device_detail, 2);
        sparseIntArray.put(R.id.icon, 3);
        sparseIntArray.put(R.id.available_tv, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LayoutScanDeviceDetailsItemBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        Object[] objArrP = ViewDataBinding.p(dataBindingComponent, view, 5, null, G);
        super(dataBindingComponent, view, (AppCompatTextView) objArrP[4], (CardView) objArrP[2], (MotoBudsImageView) objArrP[3]);
        this.F = -1L;
        ((ConstraintLayout) objArrP[0]).setTag(null);
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrP[1];
        this.E = appCompatTextView;
        appCompatTextView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        n();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        long j;
        synchronized (this) {
            j = this.F;
            this.F = 0L;
        }
        BTDeviceDetails bTDeviceDetails = this.C;
        long j2 = j & 3;
        String str = (j2 == 0 || bTDeviceDetails == null) ? null : bTDeviceDetails.g;
        if (j2 != 0) {
            TextViewBindingAdapter.a(this.E, str);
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
            this.F = 2L;
        }
        t();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean q(int i, int i2, Object obj) {
        return false;
    }

    @Override // com.motorola.motobuds.databinding.LayoutScanDeviceDetailsItemBinding
    public final void z(BTDeviceDetails bTDeviceDetails) throws Throwable {
        this.C = bTDeviceDetails;
        synchronized (this) {
            this.F |= 1;
        }
        c(2);
        t();
    }
}
