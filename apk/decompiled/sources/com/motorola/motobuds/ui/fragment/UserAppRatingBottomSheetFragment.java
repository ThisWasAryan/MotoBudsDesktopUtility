package com.motorola.motobuds.ui.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.tasks.Task;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.play.core.review.zzd;
import com.google.android.play.core.review.zzi;
import com.motorola.buds.core.metrics.UserFeedbackAction;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.databinding.FragmentUserAppRatingBottomSheetBinding;
import com.motorola.motobuds.layouts.MotoBudsButton;
import com.motorola.motobuds.metrics.BudsStats;
import com.motorola.motobuds.odf.ODFLogger;
import com.motorola.motobuds.odf.ODFManager;
import com.motorola.motobuds.ui.fragment.UserAppRatingBottomSheetFragment;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.e3;
import defpackage.g7;
import defpackage.h9;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/UserAppRatingBottomSheetFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class UserAppRatingBottomSheetFragment extends Hilt_UserAppRatingBottomSheetFragment {
    public static final String J0;
    public static final String K0;
    public FragmentUserAppRatingBottomSheetBinding C0;
    public zzd D0;
    public boolean E0;
    public ODFManager F0;
    public ODFLogger G0;
    public MotoBudsPreferencesManager H0;
    public BudsStats I0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/UserAppRatingBottomSheetFragment$Companion;", "", "", "TAG", "Ljava/lang/String;", "MOTOROLA_DEVICE_MANUFACTURER", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        boolean z = Logger.a;
        J0 = Logger.Companion.a();
        K0 = "motorola";
    }

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        final int i = 0;
        this.C0 = (FragmentUserAppRatingBottomSheetBinding) DataBindingUtil.b(layoutInflater, R.layout.fragment_user_app_rating_bottom_sheet, viewGroup, false, null);
        Context contextS = s();
        if (contextS != null) {
            Context applicationContext = contextS.getApplicationContext();
            if (applicationContext != null) {
                contextS = applicationContext;
            }
            this.D0 = new zzd(new zzi(contextS));
        }
        String str = Build.MANUFACTURER;
        boolean z = Logger.a;
        e3.z("Device manufacturer ", str, Logger.Companion.a());
        if (str.equals(K0)) {
            FragmentUserAppRatingBottomSheetBinding fragmentUserAppRatingBottomSheetBinding = this.C0;
            fragmentUserAppRatingBottomSheetBinding.getClass();
            fragmentUserAppRatingBottomSheetBinding.z.setVisibility(0);
        } else {
            int dimensionPixelSize = w().getDimensionPixelSize(R.dimen.size_20dp);
            FragmentUserAppRatingBottomSheetBinding fragmentUserAppRatingBottomSheetBinding2 = this.C0;
            fragmentUserAppRatingBottomSheetBinding2.getClass();
            MotoBudsButton motoBudsButton = fragmentUserAppRatingBottomSheetBinding2.A;
            motoBudsButton.getClass();
            ViewGroup.LayoutParams layoutParams = motoBudsButton.getLayoutParams();
            if (layoutParams == null) {
                h9.l("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return null;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMarginStart(dimensionPixelSize);
            motoBudsButton.setLayoutParams(marginLayoutParams);
        }
        FragmentUserAppRatingBottomSheetBinding fragmentUserAppRatingBottomSheetBinding3 = this.C0;
        fragmentUserAppRatingBottomSheetBinding3.getClass();
        fragmentUserAppRatingBottomSheetBinding3.z.setOnClickListener(new View.OnClickListener(this) { // from class: od
            public final /* synthetic */ UserAppRatingBottomSheetFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = i;
                UserAppRatingBottomSheetFragment userAppRatingBottomSheetFragment = this.g;
                switch (i2) {
                    case 0:
                        Log.d(UserAppRatingBottomSheetFragment.J0, "feedback clicked");
                        userAppRatingBottomSheetFragment.E0 = true;
                        ODFManager oDFManager = userAppRatingBottomSheetFragment.F0;
                        if (oDFManager == null) {
                            Intrinsics.f("mODFManager");
                            throw null;
                        }
                        Intent intentA = oDFManager.a();
                        if (intentA != null) {
                            userAppRatingBottomSheetFragment.l0(intentA);
                            ODFLogger oDFLogger = userAppRatingBottomSheetFragment.G0;
                            if (oDFLogger == null) {
                                Intrinsics.f("mODFLogger");
                                throw null;
                            }
                            oDFLogger.a();
                        }
                        userAppRatingBottomSheetFragment.u0().f().edit().putBoolean("user_app_review_shown", true).apply();
                        BudsStats budsStats = userAppRatingBottomSheetFragment.I0;
                        if (budsStats == null) {
                            Intrinsics.f("mBudsStats");
                            throw null;
                        }
                        budsStats.c(UserFeedbackAction.ODF);
                        userAppRatingBottomSheetFragment.v0();
                        return;
                    default:
                        Log.d(UserAppRatingBottomSheetFragment.J0, "rate us clicked");
                        userAppRatingBottomSheetFragment.E0 = true;
                        BudsStats budsStats2 = userAppRatingBottomSheetFragment.I0;
                        if (budsStats2 == null) {
                            Intrinsics.f("mBudsStats");
                            throw null;
                        }
                        budsStats2.c(UserFeedbackAction.PS);
                        zzd zzdVar = userAppRatingBottomSheetFragment.D0;
                        if (zzdVar == null) {
                            Intrinsics.f("reviewManager");
                            throw null;
                        }
                        Task taskB = zzdVar.b();
                        taskB.getClass();
                        taskB.b(new pd(userAppRatingBottomSheetFragment, 0));
                        return;
                }
            }
        });
        FragmentUserAppRatingBottomSheetBinding fragmentUserAppRatingBottomSheetBinding4 = this.C0;
        fragmentUserAppRatingBottomSheetBinding4.getClass();
        final int i2 = 1;
        fragmentUserAppRatingBottomSheetBinding4.A.setOnClickListener(new View.OnClickListener(this) { // from class: od
            public final /* synthetic */ UserAppRatingBottomSheetFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                UserAppRatingBottomSheetFragment userAppRatingBottomSheetFragment = this.g;
                switch (i3) {
                    case 0:
                        Log.d(UserAppRatingBottomSheetFragment.J0, "feedback clicked");
                        userAppRatingBottomSheetFragment.E0 = true;
                        ODFManager oDFManager = userAppRatingBottomSheetFragment.F0;
                        if (oDFManager == null) {
                            Intrinsics.f("mODFManager");
                            throw null;
                        }
                        Intent intentA = oDFManager.a();
                        if (intentA != null) {
                            userAppRatingBottomSheetFragment.l0(intentA);
                            ODFLogger oDFLogger = userAppRatingBottomSheetFragment.G0;
                            if (oDFLogger == null) {
                                Intrinsics.f("mODFLogger");
                                throw null;
                            }
                            oDFLogger.a();
                        }
                        userAppRatingBottomSheetFragment.u0().f().edit().putBoolean("user_app_review_shown", true).apply();
                        BudsStats budsStats = userAppRatingBottomSheetFragment.I0;
                        if (budsStats == null) {
                            Intrinsics.f("mBudsStats");
                            throw null;
                        }
                        budsStats.c(UserFeedbackAction.ODF);
                        userAppRatingBottomSheetFragment.v0();
                        return;
                    default:
                        Log.d(UserAppRatingBottomSheetFragment.J0, "rate us clicked");
                        userAppRatingBottomSheetFragment.E0 = true;
                        BudsStats budsStats2 = userAppRatingBottomSheetFragment.I0;
                        if (budsStats2 == null) {
                            Intrinsics.f("mBudsStats");
                            throw null;
                        }
                        budsStats2.c(UserFeedbackAction.PS);
                        zzd zzdVar = userAppRatingBottomSheetFragment.D0;
                        if (zzdVar == null) {
                            Intrinsics.f("reviewManager");
                            throw null;
                        }
                        Task taskB = zzdVar.b();
                        taskB.getClass();
                        taskB.b(new pd(userAppRatingBottomSheetFragment, 0));
                        return;
                }
            }
        });
        FragmentUserAppRatingBottomSheetBinding fragmentUserAppRatingBottomSheetBinding5 = this.C0;
        fragmentUserAppRatingBottomSheetBinding5.getClass();
        View view = fragmentUserAppRatingBottomSheetBinding5.j;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void N() {
        super.N();
        this.C0 = null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void V() {
        Window window;
        int dimensionPixelSize;
        super.V();
        Dialog dialog = this.s0;
        BottomSheetDialog bottomSheetDialog = dialog instanceof BottomSheetDialog ? (BottomSheetDialog) dialog : null;
        if (bottomSheetDialog != null) {
            Utils.a(bottomSheetDialog, false);
        }
        Dialog dialog2 = this.s0;
        if (dialog2 == null || (window = dialog2.getWindow()) == null || (dimensionPixelSize = w().getDimensionPixelSize(R.dimen.activity_horizontal_margin)) <= 0) {
            return;
        }
        window.setLayout(b0().getResources().getDisplayMetrics().widthPixels - (dimensionPixelSize * 2), -2);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
        boolean z = this.E0;
        String str = J0;
        if (z) {
            Log.d(str, "User Rating Bottom sheet dismissed intentionally by button click");
            this.E0 = false;
            return;
        }
        Log.d(str, "User Rating Bottom sheet dismissed by back button or swipe down");
        MotoBudsPreferencesManager motoBudsPreferencesManagerU0 = u0();
        motoBudsPreferencesManagerU0.f().edit().putInt("user_app_review_dismiss_count", motoBudsPreferencesManagerU0.f().getInt("user_app_review_dismiss_count", 0) + 1).apply();
        MotoBudsPreferencesManager motoBudsPreferencesManagerU1 = u0();
        motoBudsPreferencesManagerU1.f().edit().putLong("user_app_review_last_dismiss_time", System.currentTimeMillis()).apply();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog p0(Bundle bundle) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) super.p0(bundle);
        Utils.a(bottomSheetDialog, false);
        bottomSheetDialog.setOnShowListener(new g7(6));
        return bottomSheetDialog;
    }

    public final MotoBudsPreferencesManager u0() {
        MotoBudsPreferencesManager motoBudsPreferencesManager = this.H0;
        if (motoBudsPreferencesManager != null) {
            return motoBudsPreferencesManager;
        }
        Intrinsics.f("mMotoBudsPreferencesManager");
        throw null;
    }

    public final void v0() {
        if (D()) {
            FragmentManager fragmentManager = this.z;
            if (!(fragmentManager == null ? false : fragmentManager.U())) {
                m0();
                return;
            }
        }
        n0();
    }
}
