package com.motorola.motobuds.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.R;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class ActivityLandingPageBindingImpl extends ActivityLandingPageBinding {
    public static final ViewDataBinding.IncludedLayouts F;
    public long E;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(6);
        F = includedLayouts;
        includedLayouts.a(0, new String[]{"landing_page_layout", "user_notice_screen_layout", "user_consent_layout", "nps_survey_layout", "layout_app_permission"}, new int[]{1, 2, 3, 4, 5}, new int[]{R.layout.landing_page_layout, R.layout.user_notice_screen_layout, R.layout.user_consent_layout, R.layout.nps_survey_layout, R.layout.layout_app_permission});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ActivityLandingPageBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        Object[] objArrP = ViewDataBinding.p(dataBindingComponent, view, 6, F, null);
        super(dataBindingComponent, view, (LandingPageLayoutBinding) objArrP[1], (NpsSurveyLayoutBinding) objArrP[4], (LayoutAppPermissionBinding) objArrP[5], (UserConsentLayoutBinding) objArrP[3], (UserNoticeScreenLayoutBinding) objArrP[2]);
        this.E = -1L;
        LandingPageLayoutBinding landingPageLayoutBinding = this.z;
        if (landingPageLayoutBinding != null) {
            landingPageLayoutBinding.p = this;
        }
        ((FrameLayout) objArrP[0]).setTag(null);
        NpsSurveyLayoutBinding npsSurveyLayoutBinding = this.A;
        if (npsSurveyLayoutBinding != null) {
            npsSurveyLayoutBinding.p = this;
        }
        LayoutAppPermissionBinding layoutAppPermissionBinding = this.B;
        if (layoutAppPermissionBinding != null) {
            layoutAppPermissionBinding.p = this;
        }
        UserConsentLayoutBinding userConsentLayoutBinding = this.C;
        if (userConsentLayoutBinding != null) {
            userConsentLayoutBinding.p = this;
        }
        UserNoticeScreenLayoutBinding userNoticeScreenLayoutBinding = this.D;
        if (userNoticeScreenLayoutBinding != null) {
            userNoticeScreenLayoutBinding.p = this;
        }
        view.setTag(R.id.dataBinding, this);
        n();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void e() {
        synchronized (this) {
            this.E = 0L;
        }
        this.z.f();
        this.D.f();
        this.C.f();
        this.A.f();
        this.B.f();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                if (this.E != 0) {
                    return true;
                }
                return this.z.l() || this.D.l() || this.C.l() || this.A.l() || this.B.l();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.E = 32L;
        }
        this.z.n();
        this.D.n();
        this.C.n();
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
                this.E |= 1;
            }
            return true;
        }
        if (i == 1) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 2;
            }
            return true;
        }
        if (i == 2) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 4;
            }
            return true;
        }
        if (i == 3) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 8;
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
            this.E |= 16;
        }
        return true;
    }
}
