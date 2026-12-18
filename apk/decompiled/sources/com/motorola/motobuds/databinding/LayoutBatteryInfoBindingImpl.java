package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import com.motorola.motobuds.R;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class LayoutBatteryInfoBindingImpl extends LayoutBatteryInfoBinding {
    public static final ViewDataBinding.IncludedLayouts I;
    public static final SparseIntArray J;
    public long H;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(9);
        I = includedLayouts;
        includedLayouts.a(0, new String[]{"case_open_layout"}, new int[]{1}, new int[]{R.layout.case_open_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.activeState, 2);
        sparseIntArray.put(R.id.active, 3);
        sparseIntArray.put(R.id.activeText, 4);
        sparseIntArray.put(R.id.guideline_left, 5);
        sparseIntArray.put(R.id.guideline_right, 6);
        sparseIntArray.put(R.id.guideline_buds_left, 7);
        sparseIntArray.put(R.id.guideline_buds_right, 8);
    }

    @Override // com.motorola.motobuds.databinding.LayoutBatteryInfoBinding
    public final void A(Boolean bool) throws Throwable {
        this.C = bool;
        synchronized (this) {
            this.H |= 256;
        }
        c(18);
        t();
    }

    @Override // com.motorola.motobuds.databinding.LayoutBatteryInfoBinding
    public final void B(Boolean bool) throws Throwable {
        this.D = bool;
        synchronized (this) {
            this.H |= 4;
        }
        c(19);
        t();
    }

    @Override // com.motorola.motobuds.databinding.LayoutBatteryInfoBinding
    public final void C(Boolean bool) throws Throwable {
        this.E = bool;
        synchronized (this) {
            this.H |= 8;
        }
        c(21);
        t();
    }

    @Override // com.motorola.motobuds.databinding.LayoutBatteryInfoBinding
    public final void D(Boolean bool) throws Throwable {
        this.F = bool;
        synchronized (this) {
            this.H |= 64;
        }
        c(23);
        t();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        long j;
        synchronized (this) {
            j = this.H;
            this.H = 0L;
        }
        Boolean bool = this.D;
        Boolean bool2 = this.E;
        Boolean bool3 = this.F;
        BudsDetailedInfoViewModel budsDetailedInfoViewModel = this.G;
        Boolean bool4 = this.C;
        if ((768 & j) != 0) {
            this.B.A(bool4);
        }
        if ((640 & j) != 0) {
            this.B.z(budsDetailedInfoViewModel);
        }
        if ((516 & j) != 0) {
            this.B.B(bool);
        }
        if ((520 & j) != 0) {
            this.B.C(bool2);
        }
        if ((576 & j) != 0) {
            this.B.D(bool3);
        }
        if ((528 & j) != 0) {
            this.B.getClass();
        }
        if ((544 & j) != 0) {
            this.B.getClass();
        }
        if ((j & 514) != 0) {
            this.B.getClass();
        }
        this.B.f();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                if (this.H != 0) {
                    return true;
                }
                return this.B.l();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.H = 512L;
        }
        this.B.n();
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
            this.H |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void w(LifecycleOwner lifecycleOwner) {
        super.w(lifecycleOwner);
        this.B.w(lifecycleOwner);
    }

    @Override // com.motorola.motobuds.databinding.LayoutBatteryInfoBinding
    public final void z(BudsDetailedInfoViewModel budsDetailedInfoViewModel) throws Throwable {
        this.G = budsDetailedInfoViewModel;
        synchronized (this) {
            this.H |= 128;
        }
        c(5);
        t();
    }
}
