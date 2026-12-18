package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import com.motorola.motobuds.R;
import com.motorola.motobuds.viewmodel.FirmwareUpdateViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class FragmentFirmwareUpdateBindingImpl extends FragmentFirmwareUpdateBinding {
    public static final ViewDataBinding.IncludedLayouts Q;
    public static final SparseIntArray R;
    public long P;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(18);
        Q = includedLayouts;
        includedLayouts.a(1, new String[]{"layout_no_firmware", "layout_firmware_check", "layout_firmware_available", "layout_firmware_installing", "layout_firmware_fail"}, new int[]{2, 3, 4, 5, 6}, new int[]{R.layout.layout_no_firmware, R.layout.layout_firmware_check, R.layout.layout_firmware_available, R.layout.layout_firmware_installing, R.layout.layout_firmware_fail});
        SparseIntArray sparseIntArray = new SparseIntArray();
        R = sparseIntArray;
        sparseIntArray.put(R.id.scroll_content, 7);
        sparseIntArray.put(R.id.header_icon, 8);
        sparseIntArray.put(R.id.header_headline, 9);
        sparseIntArray.put(R.id.header_subheadline, 10);
        sparseIntArray.put(R.id.checking_update_progress, 11);
        sparseIntArray.put(R.id.bottom_buttons_layout, 12);
        sparseIntArray.put(R.id.check_updates, 13);
        sparseIntArray.put(R.id.try_again, 14);
        sparseIntArray.put(R.id.done_button, 15);
        sparseIntArray.put(R.id.start_local_OTA, 16);
        sparseIntArray.put(R.id.buttons_barrier, 17);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        long j;
        synchronized (this) {
            j = this.P;
            this.P = 0L;
        }
        FirmwareUpdateViewModel firmwareUpdateViewModel = this.O;
        if ((j & 96) != 0) {
            this.D.z(firmwareUpdateViewModel);
            this.E.z(firmwareUpdateViewModel);
            this.G.z(firmwareUpdateViewModel);
            this.K.z(firmwareUpdateViewModel);
        }
        this.K.f();
        this.E.f();
        this.D.f();
        this.G.f();
        this.F.f();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                if (this.P != 0) {
                    return true;
                }
                return this.K.l() || this.E.l() || this.D.l() || this.G.l() || this.F.l();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.P = 64L;
        }
        this.K.n();
        this.E.n();
        this.D.n();
        this.G.n();
        this.F.n();
        t();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean q(int i, int i2, Object obj) {
        if (i == 0) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.P |= 1;
            }
            return true;
        }
        if (i == 1) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.P |= 2;
            }
            return true;
        }
        if (i == 2) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.P |= 4;
            }
            return true;
        }
        if (i == 3) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.P |= 8;
            }
            return true;
        }
        if (i != 4) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void w(LifecycleOwner lifecycleOwner) {
        super.w(lifecycleOwner);
        this.K.w(lifecycleOwner);
        this.E.w(lifecycleOwner);
        this.D.w(lifecycleOwner);
        this.G.w(lifecycleOwner);
        this.F.w(lifecycleOwner);
    }

    @Override // com.motorola.motobuds.databinding.FragmentFirmwareUpdateBinding
    public final void z(FirmwareUpdateViewModel firmwareUpdateViewModel) throws Throwable {
        this.O = firmwareUpdateViewModel;
        synchronized (this) {
            this.P |= 32;
        }
        c(14);
        t();
    }
}
