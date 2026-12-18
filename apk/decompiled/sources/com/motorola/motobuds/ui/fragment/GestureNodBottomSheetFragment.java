package com.motorola.motobuds.ui.fragment;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.databinding.DialogNodgestureSettingsBinding;
import com.motorola.motobuds.ui.fragment.GestureNodBottomSheetFragment;
import com.motorola.motobuds.viewmodel.GestureNodControlsViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.g7;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/GestureNodBottomSheetFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class GestureNodBottomSheetFragment extends Hilt_GestureNodBottomSheetFragment {
    public DialogNodgestureSettingsBinding C0;
    public final ViewModelLazy D0 = new ViewModelLazy(Reflection.a(GestureNodControlsViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.GestureNodBottomSheetFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.GestureNodBottomSheetFragment$special$$inlined$activityViewModels$default$3
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.GestureNodBottomSheetFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().j();
        }
    });
    public String E0 = "";
    public int F0 = 5;
    public int G0 = 5;
    public String H0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/GestureNodBottomSheetFragment$Companion;", "", "", "TAG", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        super.K(bundle);
        Bundle bundle2 = this.l;
        if (bundle2 != null) {
            String string = bundle2.getString("EXTRA_TITLE");
            if (string == null && (string = bundle2.getString("title")) == null) {
                string = "";
            }
            this.E0 = string;
            this.F0 = bundle2.getInt("EXTRA_GESTURE_ACTION", 5);
            this.G0 = bundle2.getInt("EXTRA_INITIAL_SELECTION", 5);
            this.H0 = bundle2.getString("macAddress");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        DialogNodgestureSettingsBinding dialogNodgestureSettingsBinding = (DialogNodgestureSettingsBinding) DataBindingUtil.b(layoutInflater, R.layout.dialog_nodgesture_settings, viewGroup, false, null);
        this.C0 = dialogNodgestureSettingsBinding;
        dialogNodgestureSettingsBinding.getClass();
        View view = dialogNodgestureSettingsBinding.j;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void N() {
        this.C0 = null;
        super.N();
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
        DialogNodgestureSettingsBinding dialogNodgestureSettingsBinding = this.C0;
        dialogNodgestureSettingsBinding.getClass();
        dialogNodgestureSettingsBinding.w(A());
        DialogNodgestureSettingsBinding dialogNodgestureSettingsBinding2 = this.C0;
        dialogNodgestureSettingsBinding2.getClass();
        dialogNodgestureSettingsBinding2.D.setText(this.E0);
        this.C0.getClass();
        DialogNodgestureSettingsBinding dialogNodgestureSettingsBinding3 = this.C0;
        dialogNodgestureSettingsBinding3.getClass();
        dialogNodgestureSettingsBinding3.z(u0());
        String str = this.H0;
        if (str != null) {
            u0().m = str;
            u0().p();
        }
        GestureNodControlsViewModel gestureNodControlsViewModelU0 = u0();
        gestureNodControlsViewModelU0.p.i(Integer.valueOf(this.G0));
        DialogNodgestureSettingsBinding dialogNodgestureSettingsBinding4 = this.C0;
        dialogNodgestureSettingsBinding4.getClass();
        dialogNodgestureSettingsBinding4.A(Integer.valueOf(this.G0));
        u0().p.e(A(), new GestureNodBottomSheetFragment$sam$androidx_lifecycle_Observer$0(new defpackage.c(24, this)));
        DialogNodgestureSettingsBinding dialogNodgestureSettingsBinding5 = this.C0;
        dialogNodgestureSettingsBinding5.getClass();
        final int i = 0;
        dialogNodgestureSettingsBinding5.B.setOnClickListener(new View.OnClickListener(this) { // from class: h7
            public final /* synthetic */ GestureNodBottomSheetFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i2 = i;
                GestureNodBottomSheetFragment gestureNodBottomSheetFragment = this.g;
                switch (i2) {
                    case 0:
                        Integer num = (Integer) gestureNodBottomSheetFragment.u0().p.d();
                        gestureNodBottomSheetFragment.u0().s(gestureNodBottomSheetFragment.F0, num != null ? num.intValue() : gestureNodBottomSheetFragment.G0);
                        gestureNodBottomSheetFragment.u0().p.i(null);
                        gestureNodBottomSheetFragment.m0();
                        break;
                    default:
                        gestureNodBottomSheetFragment.u0().p.i(null);
                        gestureNodBottomSheetFragment.m0();
                        break;
                }
            }
        });
        DialogNodgestureSettingsBinding dialogNodgestureSettingsBinding6 = this.C0;
        dialogNodgestureSettingsBinding6.getClass();
        final int i2 = 1;
        dialogNodgestureSettingsBinding6.A.setOnClickListener(new View.OnClickListener(this) { // from class: h7
            public final /* synthetic */ GestureNodBottomSheetFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i3 = i2;
                GestureNodBottomSheetFragment gestureNodBottomSheetFragment = this.g;
                switch (i3) {
                    case 0:
                        Integer num = (Integer) gestureNodBottomSheetFragment.u0().p.d();
                        gestureNodBottomSheetFragment.u0().s(gestureNodBottomSheetFragment.F0, num != null ? num.intValue() : gestureNodBottomSheetFragment.G0);
                        gestureNodBottomSheetFragment.u0().p.i(null);
                        gestureNodBottomSheetFragment.m0();
                        break;
                    default:
                        gestureNodBottomSheetFragment.u0().p.i(null);
                        gestureNodBottomSheetFragment.m0();
                        break;
                }
            }
        });
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog p0(Bundle bundle) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) super.p0(bundle);
        Utils.a(bottomSheetDialog, false);
        bottomSheetDialog.setOnShowListener(new g7(0));
        return bottomSheetDialog;
    }

    public final GestureNodControlsViewModel u0() {
        return (GestureNodControlsViewModel) this.D0.getValue();
    }
}
