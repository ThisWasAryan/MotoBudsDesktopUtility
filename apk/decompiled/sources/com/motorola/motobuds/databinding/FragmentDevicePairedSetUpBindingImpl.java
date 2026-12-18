package com.motorola.motobuds.databinding;

import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import com.motorola.motobuds.R;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class FragmentDevicePairedSetUpBindingImpl extends FragmentDevicePairedSetUpBinding {
    public static final ViewDataBinding.IncludedLayouts D;
    public long C;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(4);
        D = includedLayouts;
        includedLayouts.a(0, new String[]{"layout_connect_success", "layout_wearing_instruction", "layout_welcome_screen"}, new int[]{1, 2, 3}, new int[]{R.layout.layout_connect_success, R.layout.layout_wearing_instruction, R.layout.layout_welcome_screen});
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        synchronized (this) {
            this.C = 0L;
        }
        this.z.f();
        this.A.f();
        this.B.f();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                if (this.C != 0) {
                    return true;
                }
                return this.z.l() || this.A.l() || this.B.l();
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
        this.z.n();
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
                this.C |= 1;
            }
            return true;
        }
        if (i == 1) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 2;
            }
            return true;
        }
        if (i != 2) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.C |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void w(LifecycleOwner lifecycleOwner) {
        super.w(lifecycleOwner);
        this.z.w(lifecycleOwner);
        this.A.w(lifecycleOwner);
        this.B.w(lifecycleOwner);
    }
}
