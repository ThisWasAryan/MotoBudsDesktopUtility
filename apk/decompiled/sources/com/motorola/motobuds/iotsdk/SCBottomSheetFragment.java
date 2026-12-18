package com.motorola.motobuds.iotsdk;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.databinding.FragmentScBottomSheetBinding;
import com.motorola.motobuds.iotsdk.SCBottomSheetFragment;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.e3;
import defpackage.g7;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/motobuds/iotsdk/SCBottomSheetFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class SCBottomSheetFragment extends Hilt_SCBottomSheetFragment {
    public final int C0 = 432000000;
    public boolean D0;
    public MotoBudsPreferencesManager E0;
    public FragmentScBottomSheetBinding F0;

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        FragmentScBottomSheetBinding fragmentScBottomSheetBinding = (FragmentScBottomSheetBinding) DataBindingUtil.b(layoutInflater, R.layout.fragment_sc_bottom_sheet, viewGroup, false, null);
        this.F0 = fragmentScBottomSheetBinding;
        fragmentScBottomSheetBinding.getClass();
        View view = fragmentScBottomSheetBinding.j;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void N() {
        this.F0 = null;
        MotoBudsPreferencesManager motoBudsPreferencesManager = this.E0;
        if (motoBudsPreferencesManager == null) {
            Intrinsics.f("mMotoBudsPreferencesManager");
            throw null;
        }
        e3.x(motoBudsPreferencesManager, "smart_connect_download_banner", true);
        if (!this.D0) {
            MotoBudsPreferencesManager motoBudsPreferencesManager2 = this.E0;
            if (motoBudsPreferencesManager2 == null) {
                Intrinsics.f("mMotoBudsPreferencesManager");
                throw null;
            }
            long j = motoBudsPreferencesManager2.f().getLong("timestamp_smart_connect", 0L);
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            if (j != 0 && jCurrentTimeMillis <= this.C0) {
                MotoBudsPreferencesManager motoBudsPreferencesManager3 = this.E0;
                if (motoBudsPreferencesManager3 == null) {
                    Intrinsics.f("mMotoBudsPreferencesManager");
                    throw null;
                }
                motoBudsPreferencesManager3.f().edit().putLong("timestamp_smart_connect", System.currentTimeMillis()).apply();
            }
        }
        super.N();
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

    @Override // androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        PackageManager packageManager;
        view.getClass();
        FragmentScBottomSheetBinding fragmentScBottomSheetBinding = this.F0;
        fragmentScBottomSheetBinding.getClass();
        final int i = 0;
        fragmentScBottomSheetBinding.A.setOnClickListener(new View.OnClickListener(this) { // from class: cc
            public final /* synthetic */ SCBottomSheetFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                Intent launchIntentForPackage;
                int i2 = i;
                SCBottomSheetFragment sCBottomSheetFragment = this.g;
                switch (i2) {
                    case 0:
                        sCBottomSheetFragment.m0();
                        break;
                    case 1:
                        sCBottomSheetFragment.D0 = true;
                        Context contextS = sCBottomSheetFragment.s();
                        if (contextS != null && (launchIntentForPackage = contextS.getPackageManager().getLaunchIntentForPackage("com.motorola.mobiledesktop")) != null) {
                            contextS.startActivity(launchIntentForPackage);
                        }
                        sCBottomSheetFragment.m0();
                        break;
                    default:
                        Context contextS2 = sCBottomSheetFragment.s();
                        if (contextS2 != null) {
                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.motorola.mobiledesktop"));
                            intent.addFlags(268435456);
                            contextS2.startActivity(intent);
                        }
                        sCBottomSheetFragment.m0();
                        break;
                }
            }
        });
        FragmentActivity fragmentActivityE = e();
        if (fragmentActivityE != null && (packageManager = fragmentActivityE.getPackageManager()) != null) {
            final int i2 = 1;
            try {
                packageManager.getPackageInfo("com.motorola.mobiledesktop", 1);
                FragmentScBottomSheetBinding fragmentScBottomSheetBinding2 = this.F0;
                fragmentScBottomSheetBinding2.getClass();
                fragmentScBottomSheetBinding2.z.setText(R.string.open_smart_connect_button);
                FragmentScBottomSheetBinding fragmentScBottomSheetBinding3 = this.F0;
                fragmentScBottomSheetBinding3.getClass();
                fragmentScBottomSheetBinding3.z.setOnClickListener(new View.OnClickListener(this) { // from class: cc
                    public final /* synthetic */ SCBottomSheetFragment g;

                    {
                        this.g = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        Intent launchIntentForPackage;
                        int i3 = i2;
                        SCBottomSheetFragment sCBottomSheetFragment = this.g;
                        switch (i3) {
                            case 0:
                                sCBottomSheetFragment.m0();
                                break;
                            case 1:
                                sCBottomSheetFragment.D0 = true;
                                Context contextS = sCBottomSheetFragment.s();
                                if (contextS != null && (launchIntentForPackage = contextS.getPackageManager().getLaunchIntentForPackage("com.motorola.mobiledesktop")) != null) {
                                    contextS.startActivity(launchIntentForPackage);
                                }
                                sCBottomSheetFragment.m0();
                                break;
                            default:
                                Context contextS2 = sCBottomSheetFragment.s();
                                if (contextS2 != null) {
                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.motorola.mobiledesktop"));
                                    intent.addFlags(268435456);
                                    contextS2.startActivity(intent);
                                }
                                sCBottomSheetFragment.m0();
                                break;
                        }
                    }
                });
                return;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        FragmentScBottomSheetBinding fragmentScBottomSheetBinding4 = this.F0;
        fragmentScBottomSheetBinding4.getClass();
        fragmentScBottomSheetBinding4.z.setText(R.string.download_smart_connect_button);
        FragmentScBottomSheetBinding fragmentScBottomSheetBinding5 = this.F0;
        fragmentScBottomSheetBinding5.getClass();
        final int i3 = 2;
        fragmentScBottomSheetBinding5.z.setOnClickListener(new View.OnClickListener(this) { // from class: cc
            public final /* synthetic */ SCBottomSheetFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                Intent launchIntentForPackage;
                int i4 = i3;
                SCBottomSheetFragment sCBottomSheetFragment = this.g;
                switch (i4) {
                    case 0:
                        sCBottomSheetFragment.m0();
                        break;
                    case 1:
                        sCBottomSheetFragment.D0 = true;
                        Context contextS = sCBottomSheetFragment.s();
                        if (contextS != null && (launchIntentForPackage = contextS.getPackageManager().getLaunchIntentForPackage("com.motorola.mobiledesktop")) != null) {
                            contextS.startActivity(launchIntentForPackage);
                        }
                        sCBottomSheetFragment.m0();
                        break;
                    default:
                        Context contextS2 = sCBottomSheetFragment.s();
                        if (contextS2 != null) {
                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.motorola.mobiledesktop"));
                            intent.addFlags(268435456);
                            contextS2.startActivity(intent);
                        }
                        sCBottomSheetFragment.m0();
                        break;
                }
            }
        });
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog p0(Bundle bundle) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) super.p0(bundle);
        Utils.a(bottomSheetDialog, false);
        bottomSheetDialog.setOnShowListener(new g7(2));
        return bottomSheetDialog;
    }
}
