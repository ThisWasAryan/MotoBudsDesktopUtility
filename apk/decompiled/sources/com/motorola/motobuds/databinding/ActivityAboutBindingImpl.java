package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.lifecycle.MutableLiveData;
import com.motorola.buds.core.database.entities.HardwareDetails;
import com.motorola.motobuds.R;
import com.motorola.motobuds.viewmodel.AboutActivityViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class ActivityAboutBindingImpl extends ActivityAboutBinding {
    public static final SparseIntArray L;
    public long K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.moto_buds_appbar, 7);
        sparseIntArray.put(R.id.mb_collapsible_tbl, 8);
        sparseIntArray.put(R.id.mb_toolbar, 9);
        sparseIntArray.put(R.id.bud_data_layout, 10);
        sparseIntArray.put(R.id.media_layout, 11);
        sparseIntArray.put(R.id.name_layout, 12);
        sparseIntArray.put(R.id.name_title, 13);
        sparseIntArray.put(R.id.model_layout, 14);
        sparseIntArray.put(R.id.model_title, 15);
        sparseIntArray.put(R.id.serial_number_layout, 16);
        sparseIntArray.put(R.id.serial_title, 17);
        sparseIntArray.put(R.id.case_serial_number, 18);
        sparseIntArray.put(R.id.firmware_layout, 19);
        sparseIntArray.put(R.id.firmware_title, 20);
        sparseIntArray.put(R.id.app_layout, 21);
        sparseIntArray.put(R.id.user_agreement_layout, 22);
        sparseIntArray.put(R.id.user_agreement_title, 23);
        sparseIntArray.put(R.id.user_arrow_icon, 24);
        sparseIntArray.put(R.id.privacy_layout, 25);
        sparseIntArray.put(R.id.privacy_title, 26);
        sparseIntArray.put(R.id.privacy_arrow_icon, 27);
        sparseIntArray.put(R.id.open_source_layout, 28);
        sparseIntArray.put(R.id.open_source_title, 29);
        sparseIntArray.put(R.id.open_arrow_icon, 30);
        sparseIntArray.put(R.id.app_version_layout, 31);
        sparseIntArray.put(R.id.app_version_title, 32);
        sparseIntArray.put(R.id.app_version_subtitle, 33);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        long j;
        long j2;
        String str;
        String rightSerialNum;
        String fwVersion;
        String leftSerialNum;
        String modelId;
        String caseSerialNum;
        synchronized (this) {
            j = this.K;
            this.K = 0L;
        }
        AboutActivityViewModel aboutActivityViewModel = this.J;
        String str2 = null;
        if ((15 & j) != 0) {
            if ((j & 13) == 0) {
                rightSerialNum = null;
                caseSerialNum = null;
                fwVersion = null;
                leftSerialNum = null;
                modelId = null;
            } else {
                MutableLiveData mutableLiveData = aboutActivityViewModel != null ? aboutActivityViewModel.h : null;
                x(0, mutableLiveData);
                HardwareDetails hardwareDetails = mutableLiveData != null ? (HardwareDetails) mutableLiveData.d() : null;
                if (hardwareDetails != null) {
                    caseSerialNum = hardwareDetails.getCaseSerialNum();
                    fwVersion = hardwareDetails.getFwVersion();
                    leftSerialNum = hardwareDetails.getLeftSerialNum();
                    modelId = hardwareDetails.getModelId();
                    rightSerialNum = hardwareDetails.getRightSerialNum();
                } else {
                    rightSerialNum = null;
                    caseSerialNum = null;
                    fwVersion = null;
                    leftSerialNum = null;
                    modelId = null;
                }
            }
            if ((j & 14) != 0) {
                MutableLiveData mutableLiveData2 = aboutActivityViewModel != null ? aboutActivityViewModel.j : null;
                j2 = 0;
                x(1, mutableLiveData2);
                if (mutableLiveData2 != null) {
                    str2 = (String) mutableLiveData2.d();
                }
            } else {
                j2 = 0;
            }
            str = str2;
            str2 = caseSerialNum;
        } else {
            j2 = 0;
            str = null;
            rightSerialNum = null;
            fwVersion = null;
            leftSerialNum = null;
            modelId = null;
        }
        if ((j & 13) != j2) {
            TextViewBindingAdapter.a(this.A, str2);
            TextViewBindingAdapter.a(this.B, fwVersion);
            TextViewBindingAdapter.a(this.C, leftSerialNum);
            TextViewBindingAdapter.a(this.F, modelId);
            TextViewBindingAdapter.a(this.I, rightSerialNum);
        }
        if ((j & 14) != j2) {
            TextViewBindingAdapter.a(this.H, str);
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
            this.K = 8L;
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
                this.K |= 1;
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
            this.K |= 2;
        }
        return true;
    }

    @Override // com.motorola.motobuds.databinding.ActivityAboutBinding
    public final void z(AboutActivityViewModel aboutActivityViewModel) throws Throwable {
        this.J = aboutActivityViewModel;
        synchronized (this) {
            this.K |= 4;
        }
        c(1);
        t();
    }
}
