package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import com.motorola.motobuds.R;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class FragmentAddNewDeviceBindingImpl extends FragmentAddNewDeviceBinding {
    public static final ViewDataBinding.IncludedLayouts K;
    public static final SparseIntArray L;
    public long J;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(10);
        K = includedLayouts;
        includedLayouts.a(0, new String[]{"layout_scan_device", "layout_scan_fail", "layout_failed_to_connect", "layout_connecting_device_progress"}, new int[]{1, 2, 3, 4}, new int[]{R.layout.layout_scan_device, R.layout.layout_scan_fail, R.layout.layout_failed_to_connect, R.layout.layout_connecting_device_progress});
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.scanning_text, 5);
        sparseIntArray.put(R.id.scanning_animation, 6);
        sparseIntArray.put(R.id.device_recycler_view, 7);
        sparseIntArray.put(R.id.search_btn, 8);
        sparseIntArray.put(R.id.cancel_btn, 9);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        synchronized (this) {
            this.J = 0L;
        }
        this.G.f();
        this.E.f();
        this.A.f();
        this.B.f();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                if (this.J != 0) {
                    return true;
                }
                return this.G.l() || this.E.l() || this.A.l() || this.B.l();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.J = 16L;
        }
        this.G.n();
        this.E.n();
        this.A.n();
        this.B.n();
        t();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean q(int i, int i2, Object obj) {
        if (i == 0) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 1;
            }
            return true;
        }
        if (i == 1) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 2;
            }
            return true;
        }
        if (i == 2) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 4;
            }
            return true;
        }
        if (i != 3) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.J |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void w(LifecycleOwner lifecycleOwner) {
        super.w(lifecycleOwner);
        this.G.w(lifecycleOwner);
        this.E.w(lifecycleOwner);
        this.A.w(lifecycleOwner);
        this.B.w(lifecycleOwner);
    }
}
