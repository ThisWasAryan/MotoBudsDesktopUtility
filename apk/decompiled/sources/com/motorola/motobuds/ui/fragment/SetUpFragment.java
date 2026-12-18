package com.motorola.motobuds.ui.fragment;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.os.BundleCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import coil3.Extras;
import coil3.Image;
import coil3.Image_androidKt;
import coil3.SingletonImageLoader;
import coil3.request.ImageRequest;
import coil3.request.ImageRequests_androidKt;
import coil3.svg.SvgDecoder;
import coil3.target.Target;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.AssetManagerUtil;
import com.motorola.motobuds.common.DisplayUtil;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.common.WindowStateManager;
import com.motorola.motobuds.databinding.FragmentSetUpBinding;
import com.motorola.motobuds.ui.activity.BaseActivity;
import com.motorola.motobuds.ui.window.ParkerPostureRepository;
import com.motorola.motobuds.ui.window.PostureState;
import com.motorola.motobuds.viewmodel.BaseViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.r;
import defpackage.u4;
import java.io.IOException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/SetUpFragment;", "Lcom/motorola/motobuds/ui/fragment/BaseFragment;", "Lcom/motorola/motobuds/databinding/FragmentSetUpBinding;", "<init>", "()V", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class SetUpFragment extends Hilt_SetUpFragment<FragmentSetUpBinding> {
    public BluetoothDevice r0;
    public String s0 = "";
    public String t0 = "";

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws IOException {
        String name;
        layoutInflater.getClass();
        o0().o.i(Boolean.TRUE);
        ViewDataBinding viewDataBindingB = DataBindingUtil.b(layoutInflater, R.layout.fragment_set_up, viewGroup, false, null);
        this.l0 = viewDataBindingB;
        viewDataBindingB.getClass();
        ((FragmentSetUpBinding) viewDataBindingB).w(this);
        Bundle bundle2 = this.l;
        if (bundle2 != null) {
            BluetoothDevice bluetoothDevice = (BluetoothDevice) BundleCompat.a(bundle2, "android.bluetooth.device.extra.DEVICE", BluetoothDevice.class);
            if (bluetoothDevice != null) {
                this.r0 = bluetoothDevice;
            }
            String string = bundle2.getString("extra_model", "");
            this.s0 = string != null ? string : "";
            String string2 = bundle2.getString("extra_color", "0");
            this.t0 = string2 != null ? string2 : "0";
        }
        BluetoothDevice bluetoothDevice2 = this.r0;
        if (bluetoothDevice2 != null && (name = bluetoothDevice2.getName()) != null && name.length() != 0) {
            ViewDataBinding viewDataBinding = this.l0;
            viewDataBinding.getClass();
            AppCompatTextView appCompatTextView = ((FragmentSetUpBinding) viewDataBinding).D;
            BluetoothDevice bluetoothDevice3 = this.r0;
            if (bluetoothDevice3 == null) {
                Intrinsics.f("btDevice");
                throw null;
            }
            appCompatTextView.setText(bluetoothDevice3.getName());
        }
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        ((FragmentSetUpBinding) viewDataBinding2).z.d(this.s0, this.t0);
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        ((FragmentSetUpBinding) viewDataBinding3).B.setOnClickListener(new g(5, this));
        o0().t(false);
        ViewDataBinding viewDataBinding4 = this.l0;
        viewDataBinding4.getClass();
        View view = ((FragmentSetUpBinding) viewDataBinding4).j;
        view.getClass();
        return view;
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        o0().s(true);
        u0();
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        view.getClass();
        super.X(view, bundle);
        o0().r(false);
        o0().s(true);
        boolean z = (w().getConfiguration().uiMode & 48) == 32;
        final Drawable drawableB = ResourcesCompat.b(w(), R.drawable.buds_detail_bg, null);
        if (this.s0.length() > 0) {
            AssetManagerUtil assetManagerUtil = AssetManagerUtil.a;
            String strJ = AssetManagerUtil.j(d0(), this.s0, this.t0, z);
            ImageRequest.Builder builder = new ImageRequest.Builder(d0());
            builder.c = strJ;
            builder.f = new SvgDecoder.Factory();
            Extras.Key key = ImageRequests_androidKt.a;
            builder.g = new u4(28);
            builder.h = new u4(27);
            builder.i = new u4(26);
            builder.d = new Target() { // from class: com.motorola.motobuds.ui.fragment.SetUpFragment$updateDynamicBackground$$inlined$target$default$1
                @Override // coil3.target.Target
                public final void e(Image image) {
                    SetUpFragment setUpFragment = this.f;
                    Resources resourcesW = setUpFragment.w();
                    resourcesW.getClass();
                    Drawable drawableA = Image_androidKt.a(image, resourcesW);
                    ViewDataBinding viewDataBinding = setUpFragment.l0;
                    viewDataBinding.getClass();
                    Drawable background = ((FragmentSetUpBinding) viewDataBinding).C.getBackground();
                    if (background == null) {
                        background = drawableB;
                    }
                    if (background == null) {
                        ViewDataBinding viewDataBinding2 = setUpFragment.l0;
                        viewDataBinding2.getClass();
                        ((FragmentSetUpBinding) viewDataBinding2).C.setBackground(drawableA);
                    } else {
                        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{background, drawableA});
                        ViewDataBinding viewDataBinding3 = setUpFragment.l0;
                        viewDataBinding3.getClass();
                        ((FragmentSetUpBinding) viewDataBinding3).C.setBackground(transitionDrawable);
                        transitionDrawable.startTransition(250);
                    }
                }

                @Override // coil3.target.Target
                public final void a(Image image) {
                }

                @Override // coil3.target.Target
                public final void b(Image image) {
                }
            };
            SingletonImageLoader.a(d0()).a(builder.a());
        } else {
            ViewDataBinding viewDataBinding = this.l0;
            viewDataBinding.getClass();
            ((FragmentSetUpBinding) viewDataBinding).C.setBackground(drawableB);
        }
        u0();
        FragmentActivity fragmentActivityE = e();
        BaseActivity baseActivity = fragmentActivityE instanceof BaseActivity ? (BaseActivity) fragmentActivityE : null;
        if (baseActivity != null) {
            BaseViewModel baseViewModelH = baseActivity.H();
            LifecycleOwner lifecycleOwnerA = A();
            lifecycleOwnerA.getClass();
            BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA), null, null, new SetUpFragment$onViewCreated$1$1(this, baseViewModelH, null), 3);
        }
        LifecycleOwner lifecycleOwnerA2 = A();
        lifecycleOwnerA2.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA2), null, null, new SetUpFragment$onViewCreated$2(this, null), 3);
        view.post(new r(20, this));
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        u0();
    }

    public final void u0() {
        WindowStateManager.WindowState windowState;
        WindowStateManager.WindowState windowState2;
        int dimensionPixelSize;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        StateFlow stateFlow;
        WindowStateManager.WindowState windowState3;
        StateFlow stateFlow2;
        Context contextS = s();
        if (contextS == null) {
            return;
        }
        FragmentActivity fragmentActivityE = e();
        BaseActivity baseActivity = fragmentActivityE instanceof BaseActivity ? (BaseActivity) fragmentActivityE : null;
        BaseViewModel baseViewModelH = baseActivity != null ? baseActivity.H() : null;
        if (baseViewModelH == null || (stateFlow2 = baseViewModelH.h) == null || (windowState = (WindowStateManager.WindowState) stateFlow2.getValue()) == null) {
            windowState = (WindowStateManager.WindowState) ParkerPostureRepository.d.getValue();
        }
        PostureState postureStateA = PostureState.Companion.a(contextS, windowState);
        Set set = Utils.a;
        boolean zA = DisplayUtil.a(contextS);
        boolean z = true;
        boolean z2 = postureStateA.a || (Utils.m(contextS) && !zA);
        boolean zD = postureStateA.d();
        boolean zE = postureStateA.e();
        boolean zF = postureStateA.f();
        boolean z3 = !(baseViewModelH == null || (stateFlow = baseViewModelH.h) == null || (windowState3 = (WindowStateManager.WindowState) stateFlow.getValue()) == null || !windowState3.o) || ((windowState2 = (WindowStateManager.WindowState) ParkerPostureRepository.d.getValue()) != null && windowState2.o) || contextS.getResources().getConfiguration().smallestScreenWidthDp >= 600 || (zA && DisplayUtil.b(contextS));
        boolean z4 = zA && z3;
        boolean z5 = zD || (zE && !z4);
        boolean z6 = z2 || zA;
        if (!zD && (!zA || z3)) {
            z = false;
        }
        if (z4) {
            dimensionPixelSize = w().getDimensionPixelSize(R.dimen.screen_button_horizontal_padding_parker_unfold);
        } else if (zD) {
            dimensionPixelSize = w().getDimensionPixelSize(R.dimen.screen_button_horizontal_padding_parker_fold);
        } else if (zE) {
            dimensionPixelSize = w().getDimensionPixelSize(R.dimen.screen_button_horizontal_padding_parker_unfold_landscape);
        } else if (zF) {
            dimensionPixelSize = w().getDimensionPixelSize(R.dimen.screen_button_horizontal_padding_parker_unfold);
        } else {
            dimensionPixelSize = (z6 && z) ? w().getDimensionPixelSize(R.dimen.devices_list_horizontal_padding_closed) : w().getDimensionPixelSize(R.dimen.margin_32dp);
        }
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ViewGroup.LayoutParams layoutParams = ((FragmentSetUpBinding) viewDataBinding).B.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams2 != null && (marginLayoutParams2.getMarginStart() != dimensionPixelSize || marginLayoutParams2.getMarginEnd() != dimensionPixelSize)) {
            marginLayoutParams2.setMarginStart(dimensionPixelSize);
            marginLayoutParams2.setMarginEnd(dimensionPixelSize);
            ViewDataBinding viewDataBinding2 = this.l0;
            viewDataBinding2.getClass();
            ((FragmentSetUpBinding) viewDataBinding2).B.setLayoutParams(marginLayoutParams2);
        }
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        View childAt = ((FragmentSetUpBinding) viewDataBinding3).A.getChildAt(0);
        LinearLayoutCompat linearLayoutCompat = childAt instanceof LinearLayoutCompat ? (LinearLayoutCompat) childAt : null;
        if (!z5) {
            if (linearLayoutCompat != null) {
                linearLayoutCompat.setGravity(17);
            }
            ViewDataBinding viewDataBinding4 = this.l0;
            viewDataBinding4.getClass();
            ViewGroup.LayoutParams layoutParams2 = ((FragmentSetUpBinding) viewDataBinding4).z.getLayoutParams();
            marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams == null || marginLayoutParams.topMargin == 0) {
                return;
            }
            marginLayoutParams.topMargin = 0;
            ViewDataBinding viewDataBinding5 = this.l0;
            viewDataBinding5.getClass();
            ((FragmentSetUpBinding) viewDataBinding5).z.setLayoutParams(marginLayoutParams);
            return;
        }
        if (linearLayoutCompat != null) {
            linearLayoutCompat.setGravity(49);
        }
        int dimensionPixelSize2 = w().getDimensionPixelSize(R.dimen.margin_24dp);
        ViewDataBinding viewDataBinding6 = this.l0;
        viewDataBinding6.getClass();
        ViewGroup.LayoutParams layoutParams3 = ((FragmentSetUpBinding) viewDataBinding6).z.getLayoutParams();
        marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        if (marginLayoutParams == null || marginLayoutParams.topMargin == dimensionPixelSize2) {
            return;
        }
        marginLayoutParams.topMargin = dimensionPixelSize2;
        ViewDataBinding viewDataBinding7 = this.l0;
        viewDataBinding7.getClass();
        ((FragmentSetUpBinding) viewDataBinding7).z.setLayoutParams(marginLayoutParams);
    }
}
