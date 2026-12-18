package com.motorola.motobuds.ui.fragment;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.UpdateType;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.databinding.FragmentUpdateDetectionBottomSheetBinding;
import com.motorola.motobuds.layouts.MotoBudsButton;
import com.motorola.motobuds.ui.fragment.UpdateDetectionBottomSheetFragment;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.g7;
import defpackage.y5;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/UpdateDetectionBottomSheetFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class UpdateDetectionBottomSheetFragment extends Hilt_UpdateDetectionBottomSheetFragment {
    public FragmentUpdateDetectionBottomSheetBinding C0;
    public String D0 = "";
    public UpdateType E0;
    public MotoBudsPreferencesManager F0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/UpdateDetectionBottomSheetFragment$Companion;", "", "", "ARG_VERSION", "Ljava/lang/String;", "ARG_TYPE", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[UpdateType.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                UpdateType updateType = UpdateType.f;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                UpdateType updateType2 = UpdateType.f;
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        String string;
        UpdateType updateTypeValueOf;
        String string2;
        super.K(bundle);
        Bundle bundle2 = this.l;
        if (bundle2 == null || (string = bundle2.getString("arg_version_code")) == null) {
            string = "";
        }
        this.D0 = string;
        Bundle bundle3 = this.l;
        if (bundle3 == null || (string2 = bundle3.getString("arg_update_type")) == null || (updateTypeValueOf = UpdateType.valueOf(string2)) == null) {
            updateTypeValueOf = UpdateType.f;
        }
        this.E0 = updateTypeValueOf;
    }

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        FragmentUpdateDetectionBottomSheetBinding fragmentUpdateDetectionBottomSheetBinding = (FragmentUpdateDetectionBottomSheetBinding) DataBindingUtil.b(layoutInflater, R.layout.fragment_update_detection_bottom_sheet, viewGroup, false, null);
        this.C0 = fragmentUpdateDetectionBottomSheetBinding;
        fragmentUpdateDetectionBottomSheetBinding.getClass();
        View view = fragmentUpdateDetectionBottomSheetBinding.j;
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
        super.V();
        Dialog dialog = this.s0;
        BottomSheetDialog bottomSheetDialog = dialog instanceof BottomSheetDialog ? (BottomSheetDialog) dialog : null;
        if (bottomSheetDialog != null) {
            Utils.a(bottomSheetDialog, false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        view.getClass();
        UpdateType updateType = this.E0;
        if (updateType == null) {
            Intrinsics.f("updateType");
            throw null;
        }
        int iOrdinal = updateType.ordinal();
        final int i = 1;
        if (iOrdinal == 0) {
            FragmentUpdateDetectionBottomSheetBinding fragmentUpdateDetectionBottomSheetBinding = this.C0;
            fragmentUpdateDetectionBottomSheetBinding.getClass();
            fragmentUpdateDetectionBottomSheetBinding.D.setText(x(R.string.app_name));
            FragmentUpdateDetectionBottomSheetBinding fragmentUpdateDetectionBottomSheetBinding2 = this.C0;
            fragmentUpdateDetectionBottomSheetBinding2.getClass();
            fragmentUpdateDetectionBottomSheetBinding2.C.setText(x(R.string.app_update_desc));
            FragmentUpdateDetectionBottomSheetBinding fragmentUpdateDetectionBottomSheetBinding3 = this.C0;
            fragmentUpdateDetectionBottomSheetBinding3.getClass();
            fragmentUpdateDetectionBottomSheetBinding3.z.setImageResource(R.drawable.round_app_icon);
        } else if (iOrdinal == 1) {
            FragmentUpdateDetectionBottomSheetBinding fragmentUpdateDetectionBottomSheetBinding4 = this.C0;
            fragmentUpdateDetectionBottomSheetBinding4.getClass();
            fragmentUpdateDetectionBottomSheetBinding4.D.setText(x(R.string.iot_name_version));
            FragmentUpdateDetectionBottomSheetBinding fragmentUpdateDetectionBottomSheetBinding5 = this.C0;
            fragmentUpdateDetectionBottomSheetBinding5.getClass();
            fragmentUpdateDetectionBottomSheetBinding5.C.setText(x(R.string.iot_update_desc));
            FragmentUpdateDetectionBottomSheetBinding fragmentUpdateDetectionBottomSheetBinding6 = this.C0;
            fragmentUpdateDetectionBottomSheetBinding6.getClass();
            fragmentUpdateDetectionBottomSheetBinding6.z.setImageResource(R.drawable.ic_motoiotservice);
        } else {
            if (iOrdinal != 2) {
                y5.d();
                return;
            }
            FragmentUpdateDetectionBottomSheetBinding fragmentUpdateDetectionBottomSheetBinding7 = this.C0;
            fragmentUpdateDetectionBottomSheetBinding7.getClass();
            fragmentUpdateDetectionBottomSheetBinding7.D.setText(x(R.string.mfp_name_version));
            FragmentUpdateDetectionBottomSheetBinding fragmentUpdateDetectionBottomSheetBinding8 = this.C0;
            fragmentUpdateDetectionBottomSheetBinding8.getClass();
            fragmentUpdateDetectionBottomSheetBinding8.C.setText(x(R.string.mfp_update_desc));
            FragmentUpdateDetectionBottomSheetBinding fragmentUpdateDetectionBottomSheetBinding9 = this.C0;
            fragmentUpdateDetectionBottomSheetBinding9.getClass();
            fragmentUpdateDetectionBottomSheetBinding9.z.setImageResource(R.drawable.ic_mfp);
        }
        FragmentUpdateDetectionBottomSheetBinding fragmentUpdateDetectionBottomSheetBinding10 = this.C0;
        fragmentUpdateDetectionBottomSheetBinding10.getClass();
        final int i2 = 0;
        fragmentUpdateDetectionBottomSheetBinding10.A.setOnClickListener(new View.OnClickListener(this) { // from class: hd
            public final /* synthetic */ UpdateDetectionBottomSheetFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str;
                int i3 = i2;
                UpdateDetectionBottomSheetFragment updateDetectionBottomSheetFragment = this.g;
                switch (i3) {
                    case 0:
                        FragmentUpdateDetectionBottomSheetBinding fragmentUpdateDetectionBottomSheetBinding11 = updateDetectionBottomSheetFragment.C0;
                        fragmentUpdateDetectionBottomSheetBinding11.getClass();
                        MotoBudsButton motoBudsButton = fragmentUpdateDetectionBottomSheetBinding11.A;
                        motoBudsButton.getClass();
                        FragmentUpdateDetectionBottomSheetBinding fragmentUpdateDetectionBottomSheetBinding12 = updateDetectionBottomSheetFragment.C0;
                        fragmentUpdateDetectionBottomSheetBinding12.getClass();
                        MotoBudsButton motoBudsButton2 = fragmentUpdateDetectionBottomSheetBinding12.B;
                        motoBudsButton2.getClass();
                        updateDetectionBottomSheetFragment.u0(motoBudsButton, motoBudsButton2);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        MotoBudsPreferencesManager motoBudsPreferencesManager = updateDetectionBottomSheetFragment.F0;
                        if (motoBudsPreferencesManager == null) {
                            Intrinsics.f("mMotoBudsPreferencesManager");
                            throw null;
                        }
                        UpdateType updateType2 = updateDetectionBottomSheetFragment.E0;
                        if (updateType2 == null) {
                            Intrinsics.f("updateType");
                            throw null;
                        }
                        motoBudsPreferencesManager.G(updateType2, updateDetectionBottomSheetFragment.D0);
                        MotoBudsPreferencesManager motoBudsPreferencesManager2 = updateDetectionBottomSheetFragment.F0;
                        if (motoBudsPreferencesManager2 == null) {
                            Intrinsics.f("mMotoBudsPreferencesManager");
                            throw null;
                        }
                        UpdateType updateType3 = updateDetectionBottomSheetFragment.E0;
                        if (updateType3 == null) {
                            Intrinsics.f("updateType");
                            throw null;
                        }
                        motoBudsPreferencesManager2.v(updateType3, jCurrentTimeMillis);
                        MotoBudsPreferencesManager motoBudsPreferencesManager3 = updateDetectionBottomSheetFragment.F0;
                        if (motoBudsPreferencesManager3 == null) {
                            Intrinsics.f("mMotoBudsPreferencesManager");
                            throw null;
                        }
                        UpdateType updateType4 = updateDetectionBottomSheetFragment.E0;
                        if (updateType4 == null) {
                            Intrinsics.f("updateType");
                            throw null;
                        }
                        int i4 = motoBudsPreferencesManager3.f().getInt("dismiss_count_" + updateType4.name(), 0);
                        MotoBudsPreferencesManager motoBudsPreferencesManager4 = updateDetectionBottomSheetFragment.F0;
                        if (motoBudsPreferencesManager4 == null) {
                            Intrinsics.f("mMotoBudsPreferencesManager");
                            throw null;
                        }
                        UpdateType updateType5 = updateDetectionBottomSheetFragment.E0;
                        if (updateType5 == null) {
                            Intrinsics.f("updateType");
                            throw null;
                        }
                        motoBudsPreferencesManager4.F(updateType5, i4 + 1);
                        updateDetectionBottomSheetFragment.m0();
                        return;
                    default:
                        FragmentUpdateDetectionBottomSheetBinding fragmentUpdateDetectionBottomSheetBinding13 = updateDetectionBottomSheetFragment.C0;
                        fragmentUpdateDetectionBottomSheetBinding13.getClass();
                        MotoBudsButton motoBudsButton3 = fragmentUpdateDetectionBottomSheetBinding13.B;
                        motoBudsButton3.getClass();
                        FragmentUpdateDetectionBottomSheetBinding fragmentUpdateDetectionBottomSheetBinding14 = updateDetectionBottomSheetFragment.C0;
                        fragmentUpdateDetectionBottomSheetBinding14.getClass();
                        MotoBudsButton motoBudsButton4 = fragmentUpdateDetectionBottomSheetBinding14.A;
                        motoBudsButton4.getClass();
                        updateDetectionBottomSheetFragment.u0(motoBudsButton3, motoBudsButton4);
                        FragmentActivity fragmentActivityB0 = updateDetectionBottomSheetFragment.b0();
                        UpdateType updateType6 = updateDetectionBottomSheetFragment.E0;
                        if (updateType6 == null) {
                            Intrinsics.f("updateType");
                            throw null;
                        }
                        int iOrdinal2 = updateType6.ordinal();
                        if (iOrdinal2 == 0) {
                            Set set = Utils.a;
                            str = Utils.q(fragmentActivityB0) ? "leapp://ptn/appinfo.do?packagename=com.motorola.motobuds&versioncode=-1&source=motomover" : "https://3g.lenovomm.com/redsea/com.motorola.motobuds?rank_code=search_2_Moto%E6%8D%A2%E6%9C%BA&num=1";
                        } else if (iOrdinal2 == 1) {
                            Set set2 = Utils.a;
                            str = Utils.q(fragmentActivityB0) ? "leapp://ptn/appinfo.do?packagename=com.motorola.iotservice&versioncode=-1&source=motomover" : "https://3g.lenovomm.com/redsea/com.motorola.iotservice?rank_code=search_2_Moto%E6%8D%A2%E6%9C%BA&num=1";
                        } else if (iOrdinal2 != 2) {
                            y5.d();
                            return;
                        } else {
                            Set set3 = Utils.a;
                            str = Utils.q(fragmentActivityB0) ? "leapp://ptn/appinfo.do?packagename=com.motorola.wireless&versioncode=-1&source=motomover" : "https://3g.lenovomm.com/redsea/com.motorola.wireless?rank_code=search_2_Moto%E6%8D%A2%E6%9C%BA&num=1";
                        }
                        Uri uri = Uri.parse(str);
                        uri.getClass();
                        fragmentActivityB0.startActivity(new Intent("android.intent.action.VIEW", uri));
                        updateDetectionBottomSheetFragment.m0();
                        return;
                }
            }
        });
        FragmentUpdateDetectionBottomSheetBinding fragmentUpdateDetectionBottomSheetBinding11 = this.C0;
        fragmentUpdateDetectionBottomSheetBinding11.getClass();
        fragmentUpdateDetectionBottomSheetBinding11.B.setOnClickListener(new View.OnClickListener(this) { // from class: hd
            public final /* synthetic */ UpdateDetectionBottomSheetFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str;
                int i3 = i;
                UpdateDetectionBottomSheetFragment updateDetectionBottomSheetFragment = this.g;
                switch (i3) {
                    case 0:
                        FragmentUpdateDetectionBottomSheetBinding fragmentUpdateDetectionBottomSheetBinding12 = updateDetectionBottomSheetFragment.C0;
                        fragmentUpdateDetectionBottomSheetBinding12.getClass();
                        MotoBudsButton motoBudsButton = fragmentUpdateDetectionBottomSheetBinding12.A;
                        motoBudsButton.getClass();
                        FragmentUpdateDetectionBottomSheetBinding fragmentUpdateDetectionBottomSheetBinding13 = updateDetectionBottomSheetFragment.C0;
                        fragmentUpdateDetectionBottomSheetBinding13.getClass();
                        MotoBudsButton motoBudsButton2 = fragmentUpdateDetectionBottomSheetBinding13.B;
                        motoBudsButton2.getClass();
                        updateDetectionBottomSheetFragment.u0(motoBudsButton, motoBudsButton2);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        MotoBudsPreferencesManager motoBudsPreferencesManager = updateDetectionBottomSheetFragment.F0;
                        if (motoBudsPreferencesManager == null) {
                            Intrinsics.f("mMotoBudsPreferencesManager");
                            throw null;
                        }
                        UpdateType updateType2 = updateDetectionBottomSheetFragment.E0;
                        if (updateType2 == null) {
                            Intrinsics.f("updateType");
                            throw null;
                        }
                        motoBudsPreferencesManager.G(updateType2, updateDetectionBottomSheetFragment.D0);
                        MotoBudsPreferencesManager motoBudsPreferencesManager2 = updateDetectionBottomSheetFragment.F0;
                        if (motoBudsPreferencesManager2 == null) {
                            Intrinsics.f("mMotoBudsPreferencesManager");
                            throw null;
                        }
                        UpdateType updateType3 = updateDetectionBottomSheetFragment.E0;
                        if (updateType3 == null) {
                            Intrinsics.f("updateType");
                            throw null;
                        }
                        motoBudsPreferencesManager2.v(updateType3, jCurrentTimeMillis);
                        MotoBudsPreferencesManager motoBudsPreferencesManager3 = updateDetectionBottomSheetFragment.F0;
                        if (motoBudsPreferencesManager3 == null) {
                            Intrinsics.f("mMotoBudsPreferencesManager");
                            throw null;
                        }
                        UpdateType updateType4 = updateDetectionBottomSheetFragment.E0;
                        if (updateType4 == null) {
                            Intrinsics.f("updateType");
                            throw null;
                        }
                        int i4 = motoBudsPreferencesManager3.f().getInt("dismiss_count_" + updateType4.name(), 0);
                        MotoBudsPreferencesManager motoBudsPreferencesManager4 = updateDetectionBottomSheetFragment.F0;
                        if (motoBudsPreferencesManager4 == null) {
                            Intrinsics.f("mMotoBudsPreferencesManager");
                            throw null;
                        }
                        UpdateType updateType5 = updateDetectionBottomSheetFragment.E0;
                        if (updateType5 == null) {
                            Intrinsics.f("updateType");
                            throw null;
                        }
                        motoBudsPreferencesManager4.F(updateType5, i4 + 1);
                        updateDetectionBottomSheetFragment.m0();
                        return;
                    default:
                        FragmentUpdateDetectionBottomSheetBinding fragmentUpdateDetectionBottomSheetBinding14 = updateDetectionBottomSheetFragment.C0;
                        fragmentUpdateDetectionBottomSheetBinding14.getClass();
                        MotoBudsButton motoBudsButton3 = fragmentUpdateDetectionBottomSheetBinding14.B;
                        motoBudsButton3.getClass();
                        FragmentUpdateDetectionBottomSheetBinding fragmentUpdateDetectionBottomSheetBinding15 = updateDetectionBottomSheetFragment.C0;
                        fragmentUpdateDetectionBottomSheetBinding15.getClass();
                        MotoBudsButton motoBudsButton4 = fragmentUpdateDetectionBottomSheetBinding15.A;
                        motoBudsButton4.getClass();
                        updateDetectionBottomSheetFragment.u0(motoBudsButton3, motoBudsButton4);
                        FragmentActivity fragmentActivityB0 = updateDetectionBottomSheetFragment.b0();
                        UpdateType updateType6 = updateDetectionBottomSheetFragment.E0;
                        if (updateType6 == null) {
                            Intrinsics.f("updateType");
                            throw null;
                        }
                        int iOrdinal2 = updateType6.ordinal();
                        if (iOrdinal2 == 0) {
                            Set set = Utils.a;
                            str = Utils.q(fragmentActivityB0) ? "leapp://ptn/appinfo.do?packagename=com.motorola.motobuds&versioncode=-1&source=motomover" : "https://3g.lenovomm.com/redsea/com.motorola.motobuds?rank_code=search_2_Moto%E6%8D%A2%E6%9C%BA&num=1";
                        } else if (iOrdinal2 == 1) {
                            Set set2 = Utils.a;
                            str = Utils.q(fragmentActivityB0) ? "leapp://ptn/appinfo.do?packagename=com.motorola.iotservice&versioncode=-1&source=motomover" : "https://3g.lenovomm.com/redsea/com.motorola.iotservice?rank_code=search_2_Moto%E6%8D%A2%E6%9C%BA&num=1";
                        } else if (iOrdinal2 != 2) {
                            y5.d();
                            return;
                        } else {
                            Set set3 = Utils.a;
                            str = Utils.q(fragmentActivityB0) ? "leapp://ptn/appinfo.do?packagename=com.motorola.wireless&versioncode=-1&source=motomover" : "https://3g.lenovomm.com/redsea/com.motorola.wireless?rank_code=search_2_Moto%E6%8D%A2%E6%9C%BA&num=1";
                        }
                        Uri uri = Uri.parse(str);
                        uri.getClass();
                        fragmentActivityB0.startActivity(new Intent("android.intent.action.VIEW", uri));
                        updateDetectionBottomSheetFragment.m0();
                        return;
                }
            }
        });
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog p0(Bundle bundle) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) super.p0(bundle);
        bottomSheetDialog.setCanceledOnTouchOutside(false);
        bottomSheetDialog.setCancelable(false);
        Utils.a(bottomSheetDialog, false);
        bottomSheetDialog.setOnShowListener(new g7(5));
        return bottomSheetDialog;
    }

    public final void u0(MotoBudsButton motoBudsButton, MotoBudsButton motoBudsButton2) {
        motoBudsButton.setBackgroundResource(R.drawable.ic_app_rating_dialog_btn);
        motoBudsButton.setTextColor(ContextCompat.c(d0(), R.color.white));
        motoBudsButton2.setBackgroundResource(R.drawable.user_app_rating_button);
        motoBudsButton2.setTextColor(ContextCompat.c(d0(), R.color.black));
    }
}
