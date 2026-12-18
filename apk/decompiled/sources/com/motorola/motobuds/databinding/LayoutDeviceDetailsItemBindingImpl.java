package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.google.android.material.card.MaterialCardView;
import com.motorola.motobuds.R;
import com.motorola.motobuds.data.BTDeviceDetails;
import com.motorola.motobuds.layouts.MarqueeTextView;
import com.motorola.motobuds.layouts.MotoBudsImageView;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class LayoutDeviceDetailsItemBindingImpl extends LayoutDeviceDetailsItemBinding {
    public static final SparseIntArray I;
    public final MarqueeTextView G;
    public long H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.device_detail, 2);
        sparseIntArray.put(R.id.icon, 3);
        sparseIntArray.put(R.id.details, 4);
        sparseIntArray.put(R.id.status, 5);
        sparseIntArray.put(R.id.setup_icon, 6);
        sparseIntArray.put(R.id.add_device, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LayoutDeviceDetailsItemBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        Object[] objArrP = ViewDataBinding.p(dataBindingComponent, view, 8, null, I);
        MaterialCardView materialCardView = (MaterialCardView) objArrP[7];
        super(dataBindingComponent, view, materialCardView, (MaterialCardView) objArrP[2], (MotoBudsImageView) objArrP[3], (AppCompatImageView) objArrP[6], (MarqueeTextView) objArrP[5]);
        this.H = -1L;
        ((ConstraintLayout) objArrP[0]).setTag(null);
        MarqueeTextView marqueeTextView = (MarqueeTextView) objArrP[1];
        this.G = marqueeTextView;
        marqueeTextView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        n();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        long j;
        synchronized (this) {
            j = this.H;
            this.H = 0L;
        }
        BTDeviceDetails bTDeviceDetails = this.E;
        long j2 = j & 3;
        String str = (j2 == 0 || bTDeviceDetails == null) ? null : bTDeviceDetails.g;
        if (j2 != 0) {
            TextViewBindingAdapter.a(this.G, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                return this.H != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.H = 2L;
        }
        t();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean q(int i, int i2, Object obj) {
        return false;
    }

    @Override // com.motorola.motobuds.databinding.LayoutDeviceDetailsItemBinding
    public final void z(BTDeviceDetails bTDeviceDetails) throws Throwable {
        this.E = bTDeviceDetails;
        synchronized (this) {
            this.H |= 1;
        }
        c(12);
        t();
    }
}
