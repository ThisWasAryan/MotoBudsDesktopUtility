package com.motorola.motobuds.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.lifecycle.MutableLiveData;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.motorola.buds.core.database.entities.HardwareDetails;
import com.motorola.motobuds.R;
import com.motorola.motobuds.layouts.CustomPreference;
import com.motorola.motobuds.layouts.ViewUtils;
import com.motorola.motobuds.viewmodel.AboutActivityViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class ActivityAboutAppBindingImpl extends ActivityAboutAppBinding {
    public static final SparseIntArray S;
    public final CustomPreference L;
    public final CustomPreference M;
    public final AppCompatTextView N;
    public final AppCompatTextView O;
    public final AppCompatTextView P;
    public final CustomPreference Q;
    public long R;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        S = sparseIntArray;
        sparseIntArray.put(R.id.moto_buds_appbar, 8);
        sparseIntArray.put(R.id.mb_collapsible_tbl, 9);
        sparseIntArray.put(R.id.mb_toolbar, 10);
        sparseIntArray.put(R.id.nestedScrollView, 11);
        sparseIntArray.put(R.id.media_layout, 12);
        sparseIntArray.put(R.id.serial_number_layout, 13);
        sparseIntArray.put(R.id.open_source_page_firmware, 14);
        sparseIntArray.put(R.id.app_section, 15);
        sparseIntArray.put(R.id.app_layout, 16);
        sparseIntArray.put(R.id.user_agreement, 17);
        sparseIntArray.put(R.id.open_source_page, 18);
        sparseIntArray.put(R.id.privacy_link, 19);
        sparseIntArray.put(R.id.app_version, 20);
        sparseIntArray.put(R.id.fragment_container, 21);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ActivityAboutAppBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        Object[] objArrP = ViewDataBinding.p(dataBindingComponent, view, 22, null, S);
        CustomPreference customPreference = (CustomPreference) objArrP[20];
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArrP[1];
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) objArrP[9];
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrP[0];
        MaterialToolbar materialToolbar = (MaterialToolbar) objArrP[10];
        AppBarLayout appBarLayout = (AppBarLayout) objArrP[8];
        super(dataBindingComponent, view, customPreference, linearLayoutCompat, collapsingToolbarLayout, coordinatorLayout, materialToolbar, appBarLayout, (CustomPreference) objArrP[18], (CustomPreference) objArrP[14], (CustomPreference) objArrP[19], (LinearLayoutCompat) objArrP[13], (CustomPreference) objArrP[17]);
        this.R = -1L;
        this.A.setTag(null);
        this.C.setTag(null);
        CustomPreference customPreference2 = (CustomPreference) objArrP[2];
        this.L = customPreference2;
        customPreference2.setTag((String) null);
        CustomPreference customPreference3 = (CustomPreference) objArrP[3];
        this.M = customPreference3;
        customPreference3.setTag((String) null);
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrP[4];
        this.N = appCompatTextView;
        appCompatTextView.setTag(null);
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrP[5];
        this.O = appCompatTextView2;
        appCompatTextView2.setTag(null);
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrP[6];
        this.P = appCompatTextView3;
        appCompatTextView3.setTag(null);
        CustomPreference customPreference4 = (CustomPreference) objArrP[7];
        this.Q = customPreference4;
        customPreference4.setTag((String) null);
        view.setTag(R.id.dataBinding, this);
        n();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        long j;
        long j2;
        long j3;
        String str;
        String string;
        String string2;
        String string3;
        String str2;
        String fwVersion;
        String modelId;
        String caseSerialNum;
        String leftSerialNum;
        String rightSerialNum;
        synchronized (this) {
            j = this.R;
            this.R = 0L;
        }
        AboutActivityViewModel aboutActivityViewModel = this.K;
        int i = 0;
        String str3 = null;
        if ((15 & j) != 0) {
            long j4 = j & 13;
            if (j4 != 0) {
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
                    caseSerialNum = null;
                    fwVersion = null;
                    leftSerialNum = null;
                    modelId = null;
                    rightSerialNum = null;
                }
                boolean z = hardwareDetails != null;
                if (j4 != 0) {
                    j |= z ? 32L : 16L;
                }
                j2 = 0;
                string = this.P.getResources().getString(R.string.serial_case, caseSerialNum);
                string2 = this.N.getResources().getString(R.string.serial_left, leftSerialNum);
                j3 = 14;
                string3 = this.O.getResources().getString(R.string.serial_right, rightSerialNum);
                if (!z) {
                    i = 8;
                }
            } else {
                j2 = 0;
                j3 = 14;
                string = null;
                string2 = null;
                string3 = null;
                fwVersion = null;
                modelId = null;
            }
            if ((j & j3) != j2) {
                MutableLiveData mutableLiveData2 = aboutActivityViewModel != null ? aboutActivityViewModel.j : null;
                x(1, mutableLiveData2);
                if (mutableLiveData2 != null) {
                    str3 = (String) mutableLiveData2.d();
                }
            }
            str2 = str3;
            str = fwVersion;
            str3 = modelId;
        } else {
            j2 = 0;
            j3 = 14;
            str = null;
            string = null;
            string2 = null;
            string3 = null;
            str2 = null;
        }
        if ((j & 13) != j2) {
            this.A.setVisibility(i);
            ViewUtils.c(this.M, str3);
            TextViewBindingAdapter.a(this.N, string2);
            TextViewBindingAdapter.a(this.O, string3);
            TextViewBindingAdapter.a(this.P, string);
            ViewUtils.c(this.Q, str);
        }
        if ((j & j3) != j2) {
            ViewUtils.c(this.L, str2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                return this.R != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.R = 8L;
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
                this.R |= 1;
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
            this.R |= 2;
        }
        return true;
    }

    @Override // com.motorola.motobuds.databinding.ActivityAboutAppBinding
    public final void z(AboutActivityViewModel aboutActivityViewModel) throws Throwable {
        this.K = aboutActivityViewModel;
        synchronized (this) {
            this.R |= 4;
        }
        c(1);
        t();
    }
}
