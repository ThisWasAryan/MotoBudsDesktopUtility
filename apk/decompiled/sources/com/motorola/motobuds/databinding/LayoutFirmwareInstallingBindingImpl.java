package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.motorola.buds.core.firmware.FirmwareUpgradeData;
import com.motorola.motobuds.R;
import com.motorola.motobuds.viewmodel.FirmwareUpdateViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class LayoutFirmwareInstallingBindingImpl extends LayoutFirmwareInstallingBinding {
    public static final SparseIntArray I;
    public long H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.current_version_title, 2);
        sparseIntArray.put(R.id.current_version_content, 3);
        sparseIntArray.put(R.id.status_card, 4);
        sparseIntArray.put(R.id.icon_container, 5);
        sparseIntArray.put(R.id.progress_container, 6);
        sparseIntArray.put(R.id.linear_progress, 7);
        sparseIntArray.put(R.id.download_progress, 8);
        sparseIntArray.put(R.id.ota_version_info, 9);
        sparseIntArray.put(R.id.about_update_title, 10);
        sparseIntArray.put(R.id.ota_version_about, 11);
        sparseIntArray.put(R.id.notice_icon, 12);
        sparseIntArray.put(R.id.ota_version_detail, 13);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        long j;
        synchronized (this) {
            j = this.H;
            this.H = 0L;
        }
        FirmwareUpdateViewModel firmwareUpdateViewModel = this.G;
        long j2 = j & 3;
        String str = null;
        if (j2 != 0) {
            FirmwareUpgradeData firmwareUpgradeData = firmwareUpdateViewModel != null ? firmwareUpdateViewModel.k : null;
            if (firmwareUpgradeData != null) {
                str = firmwareUpgradeData.a;
            }
        }
        if (j2 != 0) {
            TextViewBindingAdapter.a(this.C, str);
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

    @Override // com.motorola.motobuds.databinding.LayoutFirmwareInstallingBinding
    public final void z(FirmwareUpdateViewModel firmwareUpdateViewModel) throws Throwable {
        this.G = firmwareUpdateViewModel;
        synchronized (this) {
            this.H |= 1;
        }
        c(14);
        t();
    }
}
