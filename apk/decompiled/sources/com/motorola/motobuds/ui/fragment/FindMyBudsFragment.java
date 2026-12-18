package com.motorola.motobuds.ui.fragment;

import android.bluetooth.BluetoothDevice;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.metrics.Attributes;
import com.motorola.buds.core.metrics.MetricsManager;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.AssetManagerUtil;
import com.motorola.motobuds.common.BudsAccentColorManager;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsModel;
import com.motorola.motobuds.databinding.FragmentFindMyEarbudsBinding;
import com.motorola.motobuds.ui.dialog.AdaptiveAlertDialog;
import com.motorola.motobuds.ui.fragment.FindMyBudsFragment;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import com.motorola.motobuds.viewmodel.FindMyBudsViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.b6;
import defpackage.c6;
import defpackage.o;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/FindMyBudsFragment;", "Lcom/motorola/motobuds/ui/fragment/BaseFragment;", "Lcom/motorola/motobuds/databinding/FragmentFindMyEarbudsBinding;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class FindMyBudsFragment extends Hilt_FindMyBudsFragment<FragmentFindMyEarbudsBinding> {
    public final ViewModelLazy r0 = new ViewModelLazy(Reflection.a(BudsDetailedInfoViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.FindMyBudsFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.FindMyBudsFragment$special$$inlined$activityViewModels$default$3
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.FindMyBudsFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().j();
        }
    });
    public final ViewModelLazy s0 = new ViewModelLazy(Reflection.a(FindMyBudsViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.FindMyBudsFragment$special$$inlined$activityViewModels$default$4
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.FindMyBudsFragment$special$$inlined$activityViewModels$default$6
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.FindMyBudsFragment$special$$inlined$activityViewModels$default$5
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().j();
        }
    });

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/FindMyBudsFragment$Companion;", "", "", "BATTERY_RANGE_COLOR_HIGH", "I", "BATTERY_RANGE_COLOR_MEDIUM", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        u0().k = v0().B();
        final int i = 0;
        this.l0 = DataBindingUtil.b(layoutInflater, R.layout.fragment_find_my_earbuds, viewGroup, false, null);
        v0().t0.e(A(), new FindMyBudsFragment$sam$androidx_lifecycle_Observer$0(new b6(this, 0)));
        final int i2 = 1;
        v0().G.e(A(), new FindMyBudsFragment$sam$androidx_lifecycle_Observer$0(new b6(this, 1)));
        v0().H.e(A(), new FindMyBudsFragment$sam$androidx_lifecycle_Observer$0(new b6(this, 2)));
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentFindMyEarbudsBinding) viewDataBinding).D.setOnClickListener(new c6(this, 0));
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        ((FragmentFindMyEarbudsBinding) viewDataBinding2).H.setOnClickListener(new c6(this, 1));
        Object obj = v0().n1.g;
        MotoBudsModel.Companion companion = MotoBudsModel.i;
        final boolean zA = Intrinsics.a(obj, "XT2441-1");
        (zA ? u0().i : v0().K).e(A(), new FindMyBudsFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: d6
            public final /* synthetic */ FindMyBudsFragment g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj2) {
                boolean z;
                Drawable drawableFindDrawableByLayerId;
                int i3 = i2;
                Unit unit = Unit.a;
                boolean z2 = zA;
                FindMyBudsFragment findMyBudsFragment = this.g;
                Boolean bool = (Boolean) obj2;
                switch (i3) {
                    case 0:
                        z = (findMyBudsFragment.w().getConfiguration().uiMode & 48) == 32;
                        ConcurrentHashMap concurrentHashMap = BudsAccentColorManager.a;
                        int iA = BudsAccentColorManager.a((String) findMyBudsFragment.v0().n1.g, (String) findMyBudsFragment.v0().p1.g, z);
                        boolean zBooleanValue = bool.booleanValue();
                        ViewDataBinding viewDataBinding3 = findMyBudsFragment.l0;
                        if (zBooleanValue) {
                            viewDataBinding3.getClass();
                            ((FragmentFindMyEarbudsBinding) viewDataBinding3).G.setImageResource(R.drawable.right_bud_base_active);
                            ViewDataBinding viewDataBinding4 = findMyBudsFragment.l0;
                            viewDataBinding4.getClass();
                            ((FragmentFindMyEarbudsBinding) viewDataBinding4).H.setImageResource(R.drawable.find_speaker_on_icon);
                            ViewDataBinding viewDataBinding5 = findMyBudsFragment.l0;
                            viewDataBinding5.getClass();
                            ((FragmentFindMyEarbudsBinding) viewDataBinding5).G.setColorFilter(iA);
                            AssetManagerUtil assetManagerUtil = AssetManagerUtil.a;
                            ViewDataBinding viewDataBinding6 = findMyBudsFragment.l0;
                            viewDataBinding6.getClass();
                            Drawable drawable = ((FragmentFindMyEarbudsBinding) viewDataBinding6).H.getDrawable();
                            LayerDrawable layerDrawable = drawable instanceof LayerDrawable ? (LayerDrawable) drawable : null;
                            drawableFindDrawableByLayerId = layerDrawable != null ? layerDrawable.findDrawableByLayerId(R.id.speaker_bg) : null;
                            if (drawableFindDrawableByLayerId != null) {
                                DrawableCompat.i(drawableFindDrawableByLayerId.mutate(), iA);
                            }
                        } else {
                            viewDataBinding3.getClass();
                            ((FragmentFindMyEarbudsBinding) viewDataBinding3).G.setImageResource(R.drawable.right_bud_base);
                            ViewDataBinding viewDataBinding7 = findMyBudsFragment.l0;
                            viewDataBinding7.getClass();
                            ((FragmentFindMyEarbudsBinding) viewDataBinding7).H.setImageResource(R.drawable.find_speaker_off_icon);
                            ViewDataBinding viewDataBinding8 = findMyBudsFragment.l0;
                            viewDataBinding8.getClass();
                            ((FragmentFindMyEarbudsBinding) viewDataBinding8).G.clearColorFilter();
                        }
                        if (!z2) {
                            findMyBudsFragment.u0().j.i(bool);
                        }
                        break;
                    default:
                        z = (findMyBudsFragment.w().getConfiguration().uiMode & 48) == 32;
                        ConcurrentHashMap concurrentHashMap2 = BudsAccentColorManager.a;
                        int iA2 = BudsAccentColorManager.a((String) findMyBudsFragment.v0().n1.g, (String) findMyBudsFragment.v0().p1.g, z);
                        boolean zBooleanValue2 = bool.booleanValue();
                        ViewDataBinding viewDataBinding9 = findMyBudsFragment.l0;
                        if (zBooleanValue2) {
                            viewDataBinding9.getClass();
                            ((FragmentFindMyEarbudsBinding) viewDataBinding9).C.setImageResource(R.drawable.left_bud_base_active);
                            ViewDataBinding viewDataBinding10 = findMyBudsFragment.l0;
                            viewDataBinding10.getClass();
                            ((FragmentFindMyEarbudsBinding) viewDataBinding10).D.setImageResource(R.drawable.find_speaker_on_icon);
                            ViewDataBinding viewDataBinding11 = findMyBudsFragment.l0;
                            viewDataBinding11.getClass();
                            ((FragmentFindMyEarbudsBinding) viewDataBinding11).C.setColorFilter(iA2);
                            AssetManagerUtil assetManagerUtil2 = AssetManagerUtil.a;
                            ViewDataBinding viewDataBinding12 = findMyBudsFragment.l0;
                            viewDataBinding12.getClass();
                            Drawable drawable2 = ((FragmentFindMyEarbudsBinding) viewDataBinding12).D.getDrawable();
                            LayerDrawable layerDrawable2 = drawable2 instanceof LayerDrawable ? (LayerDrawable) drawable2 : null;
                            drawableFindDrawableByLayerId = layerDrawable2 != null ? layerDrawable2.findDrawableByLayerId(R.id.speaker_bg) : null;
                            if (drawableFindDrawableByLayerId != null) {
                                DrawableCompat.i(drawableFindDrawableByLayerId.mutate(), iA2);
                            }
                        } else {
                            viewDataBinding9.getClass();
                            ((FragmentFindMyEarbudsBinding) viewDataBinding9).C.setImageResource(R.drawable.left_bud_base);
                            ViewDataBinding viewDataBinding13 = findMyBudsFragment.l0;
                            viewDataBinding13.getClass();
                            ((FragmentFindMyEarbudsBinding) viewDataBinding13).D.setImageResource(R.drawable.find_speaker_off_icon);
                            ViewDataBinding viewDataBinding14 = findMyBudsFragment.l0;
                            viewDataBinding14.getClass();
                            ((FragmentFindMyEarbudsBinding) viewDataBinding14).C.clearColorFilter();
                        }
                        if (!z2) {
                            findMyBudsFragment.u0().i.i(bool);
                        }
                        break;
                }
                return unit;
            }
        }));
        final boolean zA2 = Intrinsics.a(v0().n1.g, "XT2441-1");
        (zA2 ? u0().j : v0().L).e(A(), new FindMyBudsFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: d6
            public final /* synthetic */ FindMyBudsFragment g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj2) {
                boolean z;
                Drawable drawableFindDrawableByLayerId;
                int i3 = i;
                Unit unit = Unit.a;
                boolean z2 = zA2;
                FindMyBudsFragment findMyBudsFragment = this.g;
                Boolean bool = (Boolean) obj2;
                switch (i3) {
                    case 0:
                        z = (findMyBudsFragment.w().getConfiguration().uiMode & 48) == 32;
                        ConcurrentHashMap concurrentHashMap = BudsAccentColorManager.a;
                        int iA = BudsAccentColorManager.a((String) findMyBudsFragment.v0().n1.g, (String) findMyBudsFragment.v0().p1.g, z);
                        boolean zBooleanValue = bool.booleanValue();
                        ViewDataBinding viewDataBinding3 = findMyBudsFragment.l0;
                        if (zBooleanValue) {
                            viewDataBinding3.getClass();
                            ((FragmentFindMyEarbudsBinding) viewDataBinding3).G.setImageResource(R.drawable.right_bud_base_active);
                            ViewDataBinding viewDataBinding4 = findMyBudsFragment.l0;
                            viewDataBinding4.getClass();
                            ((FragmentFindMyEarbudsBinding) viewDataBinding4).H.setImageResource(R.drawable.find_speaker_on_icon);
                            ViewDataBinding viewDataBinding5 = findMyBudsFragment.l0;
                            viewDataBinding5.getClass();
                            ((FragmentFindMyEarbudsBinding) viewDataBinding5).G.setColorFilter(iA);
                            AssetManagerUtil assetManagerUtil = AssetManagerUtil.a;
                            ViewDataBinding viewDataBinding6 = findMyBudsFragment.l0;
                            viewDataBinding6.getClass();
                            Drawable drawable = ((FragmentFindMyEarbudsBinding) viewDataBinding6).H.getDrawable();
                            LayerDrawable layerDrawable = drawable instanceof LayerDrawable ? (LayerDrawable) drawable : null;
                            drawableFindDrawableByLayerId = layerDrawable != null ? layerDrawable.findDrawableByLayerId(R.id.speaker_bg) : null;
                            if (drawableFindDrawableByLayerId != null) {
                                DrawableCompat.i(drawableFindDrawableByLayerId.mutate(), iA);
                            }
                        } else {
                            viewDataBinding3.getClass();
                            ((FragmentFindMyEarbudsBinding) viewDataBinding3).G.setImageResource(R.drawable.right_bud_base);
                            ViewDataBinding viewDataBinding7 = findMyBudsFragment.l0;
                            viewDataBinding7.getClass();
                            ((FragmentFindMyEarbudsBinding) viewDataBinding7).H.setImageResource(R.drawable.find_speaker_off_icon);
                            ViewDataBinding viewDataBinding8 = findMyBudsFragment.l0;
                            viewDataBinding8.getClass();
                            ((FragmentFindMyEarbudsBinding) viewDataBinding8).G.clearColorFilter();
                        }
                        if (!z2) {
                            findMyBudsFragment.u0().j.i(bool);
                        }
                        break;
                    default:
                        z = (findMyBudsFragment.w().getConfiguration().uiMode & 48) == 32;
                        ConcurrentHashMap concurrentHashMap2 = BudsAccentColorManager.a;
                        int iA2 = BudsAccentColorManager.a((String) findMyBudsFragment.v0().n1.g, (String) findMyBudsFragment.v0().p1.g, z);
                        boolean zBooleanValue2 = bool.booleanValue();
                        ViewDataBinding viewDataBinding9 = findMyBudsFragment.l0;
                        if (zBooleanValue2) {
                            viewDataBinding9.getClass();
                            ((FragmentFindMyEarbudsBinding) viewDataBinding9).C.setImageResource(R.drawable.left_bud_base_active);
                            ViewDataBinding viewDataBinding10 = findMyBudsFragment.l0;
                            viewDataBinding10.getClass();
                            ((FragmentFindMyEarbudsBinding) viewDataBinding10).D.setImageResource(R.drawable.find_speaker_on_icon);
                            ViewDataBinding viewDataBinding11 = findMyBudsFragment.l0;
                            viewDataBinding11.getClass();
                            ((FragmentFindMyEarbudsBinding) viewDataBinding11).C.setColorFilter(iA2);
                            AssetManagerUtil assetManagerUtil2 = AssetManagerUtil.a;
                            ViewDataBinding viewDataBinding12 = findMyBudsFragment.l0;
                            viewDataBinding12.getClass();
                            Drawable drawable2 = ((FragmentFindMyEarbudsBinding) viewDataBinding12).D.getDrawable();
                            LayerDrawable layerDrawable2 = drawable2 instanceof LayerDrawable ? (LayerDrawable) drawable2 : null;
                            drawableFindDrawableByLayerId = layerDrawable2 != null ? layerDrawable2.findDrawableByLayerId(R.id.speaker_bg) : null;
                            if (drawableFindDrawableByLayerId != null) {
                                DrawableCompat.i(drawableFindDrawableByLayerId.mutate(), iA2);
                            }
                        } else {
                            viewDataBinding9.getClass();
                            ((FragmentFindMyEarbudsBinding) viewDataBinding9).C.setImageResource(R.drawable.left_bud_base);
                            ViewDataBinding viewDataBinding13 = findMyBudsFragment.l0;
                            viewDataBinding13.getClass();
                            ((FragmentFindMyEarbudsBinding) viewDataBinding13).D.setImageResource(R.drawable.find_speaker_off_icon);
                            ViewDataBinding viewDataBinding14 = findMyBudsFragment.l0;
                            viewDataBinding14.getClass();
                            ((FragmentFindMyEarbudsBinding) viewDataBinding14).C.clearColorFilter();
                        }
                        if (!z2) {
                            findMyBudsFragment.u0().i.i(bool);
                        }
                        break;
                }
                return unit;
            }
        }));
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        ((FragmentFindMyEarbudsBinding) viewDataBinding3).z(v0());
        ViewDataBinding viewDataBinding4 = this.l0;
        viewDataBinding4.getClass();
        ((FragmentFindMyEarbudsBinding) viewDataBinding4).w(A());
        ViewDataBinding viewDataBinding5 = this.l0;
        viewDataBinding5.getClass();
        View view = ((FragmentFindMyEarbudsBinding) viewDataBinding5).j;
        view.getClass();
        return view;
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        String address = v0().B().getAddress();
        MetricsManager metricsManagerA = BudsCore.Companion.a().a();
        address.getClass();
        metricsManagerA.m(address, Attributes.T0, "FindMyBuds");
    }

    @Override // androidx.fragment.app.Fragment
    public final void V() {
        this.M = true;
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentFindMyEarbudsBinding) viewDataBinding).C.setImageResource(R.drawable.left_bud_base);
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        ((FragmentFindMyEarbudsBinding) viewDataBinding2).D.setImageResource(R.drawable.find_speaker_off_icon);
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        ((FragmentFindMyEarbudsBinding) viewDataBinding3).C.clearColorFilter();
        ViewDataBinding viewDataBinding4 = this.l0;
        viewDataBinding4.getClass();
        ((FragmentFindMyEarbudsBinding) viewDataBinding4).G.setImageResource(R.drawable.right_bud_base);
        ViewDataBinding viewDataBinding5 = this.l0;
        viewDataBinding5.getClass();
        ((FragmentFindMyEarbudsBinding) viewDataBinding5).H.setImageResource(R.drawable.find_speaker_off_icon);
        ViewDataBinding viewDataBinding6 = this.l0;
        viewDataBinding6.getClass();
        ((FragmentFindMyEarbudsBinding) viewDataBinding6).G.clearColorFilter();
    }

    @Override // androidx.fragment.app.Fragment
    public final void W() {
        FindMyBudsViewModel findMyBudsViewModelU0;
        BluetoothDevice bluetoothDevice;
        String address;
        this.M = true;
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "onStop");
        Object objD = u0().i.d();
        Boolean bool = Boolean.TRUE;
        if ((!Intrinsics.a(objD, bool) && !Intrinsics.a(u0().j.d(), bool)) || (bluetoothDevice = (findMyBudsViewModelU0 = u0()).k) == null || (address = bluetoothDevice.getAddress()) == null) {
            return;
        }
        DeviceClientImpl deviceClientImpl = findMyBudsViewModelU0.g;
        if (deviceClientImpl != null) {
            deviceClientImpl.G(address, false, false);
        } else {
            Intrinsics.f("mTwsBudsManager");
            throw null;
        }
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        view.getClass();
        super.X(view, bundle);
        o0().r(true);
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        String strX = x(R.string.find_my_earbuds);
        strX.getClass();
        budsActivityViewModelO0.j.i(strX);
        BudsActivityViewModel budsActivityViewModelO1 = o0();
        Resources resourcesW = w();
        FragmentActivity fragmentActivityE = e();
        budsActivityViewModelO1.p(resourcesW.getColor(R.color.dynamic_surface, fragmentActivityE != null ? fragmentActivityE.getTheme() : null));
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment
    public final void r0(BudsActivityViewModel.DialogType dialogType) {
        dialogType.getClass();
        AdaptiveAlertDialog.Builder builder = new AdaptiveAlertDialog.Builder(d0());
        b6 b6Var = new b6(this, 3);
        builder.e = Integer.valueOf(R.layout.dialog_user_notice_generic);
        builder.f = b6Var;
        builder.i = false;
        builder.m = new o(15, this);
        this.k0 = builder.a();
    }

    public final FindMyBudsViewModel u0() {
        return (FindMyBudsViewModel) this.s0.getValue();
    }

    public final BudsDetailedInfoViewModel v0() {
        return (BudsDetailedInfoViewModel) this.r0.getValue();
    }
}
