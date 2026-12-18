package com.motorola.motobuds.databinding;

import android.view.View;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ActivityLandingPageBinding extends ViewDataBinding {
    public final NpsSurveyLayoutBinding A;
    public final LayoutAppPermissionBinding B;
    public final UserConsentLayoutBinding C;
    public final UserNoticeScreenLayoutBinding D;
    public final LandingPageLayoutBinding z;

    public ActivityLandingPageBinding(DataBindingComponent dataBindingComponent, View view, LandingPageLayoutBinding landingPageLayoutBinding, NpsSurveyLayoutBinding npsSurveyLayoutBinding, LayoutAppPermissionBinding layoutAppPermissionBinding, UserConsentLayoutBinding userConsentLayoutBinding, UserNoticeScreenLayoutBinding userNoticeScreenLayoutBinding) {
        super(dataBindingComponent, view, 5);
        this.z = landingPageLayoutBinding;
        this.A = npsSurveyLayoutBinding;
        this.B = layoutAppPermissionBinding;
        this.C = userConsentLayoutBinding;
        this.D = userNoticeScreenLayoutBinding;
    }
}
