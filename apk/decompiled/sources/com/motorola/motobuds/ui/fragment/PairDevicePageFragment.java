package com.motorola.motobuds.ui.fragment;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.navigation.ActionOnlyNavDirections;
import androidx.navigation.NavArgsLazy;
import androidx.navigation.NavController;
import androidx.navigation.NavOptions;
import androidx.navigation.fragment.FragmentKt;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.button.MaterialButton;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.BluetoothUtils;
import com.motorola.motobuds.common.DisplayUtil;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsModel;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.common.WindowStateManager;
import com.motorola.motobuds.databinding.FragmentPairDevicePageBinding;
import com.motorola.motobuds.databinding.LayoutPairDeviceBinding;
import com.motorola.motobuds.databinding.LayoutScanDeviceBinding;
import com.motorola.motobuds.databinding.LayoutScanFailBinding;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.layouts.MotoBudsImageView;
import com.motorola.motobuds.ui.activity.BaseActivity;
import com.motorola.motobuds.ui.fragment.PairDevicePageFragment;
import com.motorola.motobuds.ui.window.ParkerPostureRepository;
import com.motorola.motobuds.ui.window.PostureState;
import com.motorola.motobuds.viewmodel.BaseViewModel;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.cb;
import defpackage.e3;
import defpackage.h9;
import defpackage.y5;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.AbstractCollection;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/PairDevicePageFragment;", "Lcom/motorola/motobuds/ui/fragment/BaseFragment;", "Lcom/motorola/motobuds/databinding/FragmentPairDevicePageBinding;", "<init>", "()V", "Companion", "PAGE", "ScanDeviceAdapter", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class PairDevicePageFragment extends Hilt_PairDevicePageFragment<FragmentPairDevicePageBinding> {
    public static final String z0;
    public final Handler r0 = new Handler(Looper.getMainLooper());
    public int s0;
    public final NavArgsLazy t0;
    public BluetoothUtils u0;
    public BudsFeatureManager v0;
    public ArrayList w0;
    public final ActivityResultLauncher x0;
    public final cb y0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/PairDevicePageFragment$Companion;", "", "", "TAG", "Ljava/lang/String;", "", "SCANNING_TIMEOUT", "J", "KEY_PAGE_NUMBER", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/PairDevicePageFragment$PAGE;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class PAGE {
        public static final PAGE f;
        public static final PAGE g;
        public static final PAGE h;
        public static final /* synthetic */ PAGE[] i;
        public static final /* synthetic */ EnumEntries j;

        static {
            PAGE page = new PAGE("PAGE_SCANNING", 0);
            f = page;
            PAGE page2 = new PAGE("PAGE_SCAN_FAIL", 1);
            g = page2;
            PAGE page3 = new PAGE("PAGE_PAIR", 2);
            h = page3;
            PAGE[] pageArr = {page, page2, page3};
            i = pageArr;
            j = EnumEntriesKt.a(pageArr);
        }

        public static PAGE valueOf(String str) {
            return (PAGE) Enum.valueOf(PAGE.class, str);
        }

        public static PAGE[] values() {
            return (PAGE[]) i.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u0010\u0012\f\u0012\n0\u0002R\u00060\u0000R\u00020\u00030\u0001:\u0001\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/PairDevicePageFragment$ScanDeviceAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/motorola/motobuds/ui/fragment/PairDevicePageFragment$ScanDeviceAdapter$ViewHolder;", "Lcom/motorola/motobuds/ui/fragment/PairDevicePageFragment;", "ViewHolder", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class ScanDeviceAdapter extends RecyclerView.Adapter<ViewHolder> {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/PairDevicePageFragment$ScanDeviceAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public final class ViewHolder extends RecyclerView.ViewHolder {
            public final View t;
            public final /* synthetic */ ScanDeviceAdapter u;

            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
            public static final /* synthetic */ class WhenMappings {
                static {
                    int[] iArr = new int[PAGE.values().length];
                    try {
                        iArr[0] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        PAGE page = PAGE.f;
                        iArr[1] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        PAGE page2 = PAGE.f;
                        iArr[2] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ViewHolder(ScanDeviceAdapter scanDeviceAdapter, View view) {
                super(view);
                view.getClass();
                this.u = scanDeviceAdapter;
                this.t = view;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final /* synthetic */ class WhenMappings {
            static {
                int[] iArr = new int[PAGE.values().length];
                try {
                    iArr[0] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    PAGE page = PAGE.f;
                    iArr[1] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    PAGE page2 = PAGE.f;
                    iArr[2] = 3;
                } catch (NoSuchFieldError unused3) {
                }
            }
        }

        public ScanDeviceAdapter() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int e() {
            return ((AbstractCollection) PAGE.j).getG();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int g(int i) {
            if (i == 0) {
                PAGE page = PAGE.f;
                return 0;
            }
            if (i != 1) {
                PAGE page2 = PAGE.f;
                return 2;
            }
            PAGE page3 = PAGE.f;
            return 1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void n(RecyclerView.ViewHolder viewHolder, int i) throws IOException {
            PAGE page;
            int i2;
            ViewHolder viewHolder2 = (ViewHolder) viewHolder;
            final int i3 = 1;
            if (i != 0) {
                page = i != 1 ? PAGE.h : PAGE.g;
            } else {
                page = PAGE.f;
            }
            View view = viewHolder2.t;
            final PairDevicePageFragment pairDevicePageFragment = PairDevicePageFragment.this;
            int iOrdinal = page.ordinal();
            if (iOrdinal == 0) {
                BudsActivityViewModel budsActivityViewModelO0 = pairDevicePageFragment.o0();
                cb cbVar = pairDevicePageFragment.y0;
                Handler handler = pairDevicePageFragment.r0;
                budsActivityViewModelO0.j.i(" ");
                LottieAnimationView lottieAnimationView = (LottieAnimationView) view.findViewById(R.id.scanning_animation);
                if ((view.getContext().getResources().getConfiguration().uiMode & 48) == 32) {
                    lottieAnimationView.setAnimation(R.raw.scanning_dark);
                } else {
                    lottieAnimationView.setAnimation(R.raw.scanning_light);
                }
                if (pairDevicePageFragment.s0 == 0) {
                    handler.removeCallbacks(cbVar);
                    handler.postDelayed(cbVar, 5000L);
                    return;
                }
                return;
            }
            final int i4 = 0;
            if (iOrdinal == 1) {
                view.setVisibility(0);
                pairDevicePageFragment.o0().j.i(" ");
                MaterialButton materialButton = (MaterialButton) view.findViewById(R.id.scan_fail_settings_btn);
                MaterialButton materialButton2 = (MaterialButton) view.findViewById(R.id.negative_button);
                if (materialButton != null) {
                    materialButton.setOnClickListener(new View.OnClickListener() { // from class: db
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) throws Throwable {
                            int i5 = i4;
                            PairDevicePageFragment pairDevicePageFragment2 = pairDevicePageFragment;
                            switch (i5) {
                                case 0:
                                    PairDevicePageFragment.u0(pairDevicePageFragment2);
                                    break;
                                case 1:
                                    FragmentKt.a(pairDevicePageFragment2).e();
                                    break;
                                case 2:
                                    PairDevicePageFragment.u0(pairDevicePageFragment2);
                                    break;
                                default:
                                    ActionOnlyNavDirections actionOnlyNavDirections = new ActionOnlyNavDirections(R.id.action_launch_add_new_device);
                                    NavOptions.Builder builder = new NavOptions.Builder();
                                    builder.b(R.id.fragment_devices_list, false, false);
                                    NavOptions navOptionsA = builder.a();
                                    NavController navControllerA = FragmentKt.a(pairDevicePageFragment2);
                                    navControllerA.getClass();
                                    navControllerA.c(R.id.action_launch_add_new_device, actionOnlyNavDirections.b, navOptionsA);
                                    break;
                            }
                        }
                    });
                }
                if (materialButton2 != null) {
                    materialButton2.setOnClickListener(new View.OnClickListener() { // from class: db
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) throws Throwable {
                            int i5 = i3;
                            PairDevicePageFragment pairDevicePageFragment2 = pairDevicePageFragment;
                            switch (i5) {
                                case 0:
                                    PairDevicePageFragment.u0(pairDevicePageFragment2);
                                    break;
                                case 1:
                                    FragmentKt.a(pairDevicePageFragment2).e();
                                    break;
                                case 2:
                                    PairDevicePageFragment.u0(pairDevicePageFragment2);
                                    break;
                                default:
                                    ActionOnlyNavDirections actionOnlyNavDirections = new ActionOnlyNavDirections(R.id.action_launch_add_new_device);
                                    NavOptions.Builder builder = new NavOptions.Builder();
                                    builder.b(R.id.fragment_devices_list, false, false);
                                    NavOptions navOptionsA = builder.a();
                                    NavController navControllerA = FragmentKt.a(pairDevicePageFragment2);
                                    navControllerA.getClass();
                                    navControllerA.c(R.id.action_launch_add_new_device, actionOnlyNavDirections.b, navOptionsA);
                                    break;
                            }
                        }
                    });
                    return;
                }
                return;
            }
            final int i5 = 2;
            if (iOrdinal != 2) {
                y5.d();
                return;
            }
            NavArgsLazy navArgsLazy = pairDevicePageFragment.t0;
            String str = PairDevicePageFragment.z0;
            pairDevicePageFragment.w0(view);
            MaterialButton materialButton3 = (MaterialButton) view.findViewById(R.id.settings_btn);
            MaterialButton materialButton4 = (MaterialButton) view.findViewById(R.id.rescan_button);
            MotoBudsImageView motoBudsImageView = (MotoBudsImageView) view.findViewById(R.id.iv_main_icon);
            AppCompatTextView appCompatTextView = (AppCompatTextView) view.findViewById(R.id.tvPairIns);
            if (Build.VERSION.SDK_INT == 35) {
                ViewGroup.LayoutParams layoutParams = materialButton3 != null ? materialButton3.getLayoutParams() : null;
                ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin += 60;
                    materialButton3.setLayoutParams(layoutParams2);
                }
            }
            if (materialButton3 != null) {
                materialButton3.setOnClickListener(new View.OnClickListener() { // from class: db
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) throws Throwable {
                        int i6 = i5;
                        PairDevicePageFragment pairDevicePageFragment2 = pairDevicePageFragment;
                        switch (i6) {
                            case 0:
                                PairDevicePageFragment.u0(pairDevicePageFragment2);
                                break;
                            case 1:
                                FragmentKt.a(pairDevicePageFragment2).e();
                                break;
                            case 2:
                                PairDevicePageFragment.u0(pairDevicePageFragment2);
                                break;
                            default:
                                ActionOnlyNavDirections actionOnlyNavDirections = new ActionOnlyNavDirections(R.id.action_launch_add_new_device);
                                NavOptions.Builder builder = new NavOptions.Builder();
                                builder.b(R.id.fragment_devices_list, false, false);
                                NavOptions navOptionsA = builder.a();
                                NavController navControllerA = FragmentKt.a(pairDevicePageFragment2);
                                navControllerA.getClass();
                                navControllerA.c(R.id.action_launch_add_new_device, actionOnlyNavDirections.b, navOptionsA);
                                break;
                        }
                    }
                });
            }
            if (materialButton4 != null) {
                final int i6 = 3;
                materialButton4.setOnClickListener(new View.OnClickListener() { // from class: db
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) throws Throwable {
                        int i7 = i6;
                        PairDevicePageFragment pairDevicePageFragment2 = pairDevicePageFragment;
                        switch (i7) {
                            case 0:
                                PairDevicePageFragment.u0(pairDevicePageFragment2);
                                break;
                            case 1:
                                FragmentKt.a(pairDevicePageFragment2).e();
                                break;
                            case 2:
                                PairDevicePageFragment.u0(pairDevicePageFragment2);
                                break;
                            default:
                                ActionOnlyNavDirections actionOnlyNavDirections = new ActionOnlyNavDirections(R.id.action_launch_add_new_device);
                                NavOptions.Builder builder = new NavOptions.Builder();
                                builder.b(R.id.fragment_devices_list, false, false);
                                NavOptions navOptionsA = builder.a();
                                NavController navControllerA = FragmentKt.a(pairDevicePageFragment2);
                                navControllerA.getClass();
                                navControllerA.c(R.id.action_launch_add_new_device, actionOnlyNavDirections.b, navOptionsA);
                                break;
                        }
                    }
                });
            }
            String str2 = ((PairDevicePageFragmentArgs) navArgsLazy.getValue()).a;
            String str3 = ((PairDevicePageFragmentArgs) navArgsLazy.getValue()).b;
            Log.d(PairDevicePageFragment.z0, "setupPairView: modelId: " + str2 + ", colorId: " + str3);
            MotoBudsModel.Companion companion = MotoBudsModel.i;
            if (Intrinsics.a(str2, "XT2645-1")) {
                if (motoBudsImageView != null) {
                    motoBudsImageView.setVisibility(8);
                }
                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) view.findViewById(R.id.lav_violin_animation);
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.setVisibility(0);
                }
            } else if (motoBudsImageView != null) {
                motoBudsImageView.d(str2 == null ? "" : str2, str3 == null ? "0" : str3);
            }
            BudsFeatureManager budsFeatureManager = pairDevicePageFragment.v0;
            if (budsFeatureManager == null) {
                Intrinsics.f("budsFeatureManager");
                throw null;
            }
            String str4 = str2 == null ? "" : str2;
            if (str3 == null) {
                str3 = "";
            }
            pairDevicePageFragment.o0().j.i(budsFeatureManager.a(str4, str3));
            if (Intrinsics.a(str2, "XT2545-1")) {
                i2 = R.string.enter_pairing_mode_subtitle_oboe;
            } else if (Intrinsics.a(str2, "XT2643-1") || Intrinsics.a(str2, "XT2641-1")) {
                i2 = R.string.enter_pairing_mode_subtitle_bass_uke;
            } else {
                i2 = Intrinsics.a(str2, "XT2645-1") ? R.string.violin_manual_pairing_desc : R.string.enter_pairing_mode_subtitle;
            }
            if (appCompatTextView != null) {
                appCompatTextView.setText(pairDevicePageFragment.w().getString(i2));
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder o(ViewGroup viewGroup, int i) {
            PAGE page;
            ViewDataBinding viewDataBinding;
            viewGroup.getClass();
            if (i != 0) {
                page = i != 1 ? PAGE.h : PAGE.g;
            } else {
                page = PAGE.f;
            }
            int iOrdinal = page.ordinal();
            if (iOrdinal == 0) {
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
                int i2 = LayoutScanDeviceBinding.G;
                DataBinderMapperImpl dataBinderMapperImpl = DataBindingUtil.a;
                viewDataBinding = (LayoutScanDeviceBinding) ViewDataBinding.m(layoutInflaterFrom, R.layout.layout_scan_device, viewGroup, false, null);
                viewDataBinding.getClass();
            } else if (iOrdinal == 1) {
                LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(viewGroup.getContext());
                int i3 = LayoutScanFailBinding.H;
                DataBinderMapperImpl dataBinderMapperImpl2 = DataBindingUtil.a;
                viewDataBinding = (LayoutScanFailBinding) ViewDataBinding.m(layoutInflaterFrom2, R.layout.layout_scan_fail, viewGroup, false, null);
                viewDataBinding.getClass();
            } else {
                if (iOrdinal != 2) {
                    y5.d();
                    return null;
                }
                LayoutInflater layoutInflaterFrom3 = LayoutInflater.from(viewGroup.getContext());
                int i4 = LayoutPairDeviceBinding.z;
                DataBinderMapperImpl dataBinderMapperImpl3 = DataBindingUtil.a;
                viewDataBinding = (LayoutPairDeviceBinding) ViewDataBinding.m(layoutInflaterFrom3, R.layout.layout_pair_device, viewGroup, false, null);
                viewDataBinding.getClass();
            }
            View view = viewDataBinding.j;
            view.getClass();
            return new ViewHolder(this, view);
        }
    }

    static {
        boolean z = Logger.a;
        z0 = Logger.Companion.a();
    }

    public PairDevicePageFragment() {
        PAGE page = PAGE.f;
        this.s0 = 0;
        this.t0 = new NavArgsLazy(Reflection.a(PairDevicePageFragmentArgs.class), new Function0<Bundle>() { // from class: com.motorola.motobuds.ui.fragment.PairDevicePageFragment$special$$inlined$navArgs$1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                PairDevicePageFragment pairDevicePageFragment = this.f;
                Bundle bundle = pairDevicePageFragment.l;
                if (bundle != null) {
                    return bundle;
                }
                h9.v(pairDevicePageFragment, " has null arguments", "Fragment ");
                return null;
            }
        });
        this.w0 = new ArrayList();
        this.x0 = a0(new defpackage.f(10, this), new ActivityResultContracts.StartActivityForResult());
        this.y0 = new cb(this, 2);
    }

    public static final void u0(PairDevicePageFragment pairDevicePageFragment) {
        Log.d(z0, "launchConnectedDevices: ");
        BluetoothUtils bluetoothUtils = pairDevicePageFragment.u0;
        if (bluetoothUtils == null) {
            Intrinsics.f("mBluetoothUtils");
            throw null;
        }
        pairDevicePageFragment.w0 = bluetoothUtils.c();
        pairDevicePageFragment.x0.a(new Intent("android.settings.BLUETOOTH_SETTINGS"));
    }

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        layoutInflater.getClass();
        ViewDataBinding viewDataBindingB = DataBindingUtil.b(layoutInflater, R.layout.fragment_pair_device_page, viewGroup, false, null);
        this.l0 = viewDataBindingB;
        viewDataBindingB.getClass();
        ((FragmentPairDevicePageBinding) viewDataBindingB).w(this);
        if (bundle != null) {
            PAGE page = PAGE.f;
            i = bundle.getInt("page_number", 0);
        } else {
            i = ((PairDevicePageFragmentArgs) this.t0.getValue()).c;
        }
        e3.y("setupViewPager: startPageNumber=", i, z0);
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentPairDevicePageBinding) viewDataBinding).z.setUserInputEnabled(false);
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        ((FragmentPairDevicePageBinding) viewDataBinding2).z.setAdapter(new ScanDeviceAdapter());
        if (i >= ((AbstractCollection) PAGE.j).getG()) {
            i = 2;
        }
        this.s0 = i;
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        ((FragmentPairDevicePageBinding) viewDataBinding3).z.post(new cb(this, 3));
        ViewDataBinding viewDataBinding4 = this.l0;
        viewDataBinding4.getClass();
        View view = ((FragmentPairDevicePageBinding) viewDataBinding4).j;
        view.getClass();
        return view;
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseFragment, com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void N() {
        this.r0.removeCallbacks(this.y0);
        super.N();
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentPairDevicePageBinding) viewDataBinding).z.post(new cb(this, 1));
    }

    @Override // androidx.fragment.app.Fragment
    public final void U(Bundle bundle) {
        bundle.putInt("page_number", this.s0);
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        view.getClass();
        super.X(view, bundle);
        int i = this.s0;
        PAGE page = PAGE.f;
        if (i == 2) {
            o0().q(R.attr.colorOnMainPage);
            o0().p(R.attr.colorOnMainPage);
        } else {
            o0().q(R.attr.colorSurface);
            o0().p(R.color.dynamic_surface);
        }
        o0().r(false);
        FragmentActivity fragmentActivityE = e();
        BaseActivity baseActivity = fragmentActivityE instanceof BaseActivity ? (BaseActivity) fragmentActivityE : null;
        if (baseActivity != null) {
            BaseViewModel baseViewModelH = baseActivity.H();
            LifecycleOwner lifecycleOwnerA = A();
            lifecycleOwnerA.getClass();
            BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA), null, null, new PairDevicePageFragment$onViewCreated$1$1(this, baseViewModelH, null), 3);
            LifecycleOwner lifecycleOwnerA2 = A();
            lifecycleOwnerA2.getClass();
            BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA2), null, null, new PairDevicePageFragment$onViewCreated$1$2(this, baseViewModelH, null), 3);
        }
        LifecycleOwner lifecycleOwnerA3 = A();
        lifecycleOwnerA3.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA3), null, null, new PairDevicePageFragment$onViewCreated$2(this, null), 3);
        LifecycleOwner lifecycleOwnerA4 = A();
        lifecycleOwnerA4.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA4), null, null, new PairDevicePageFragment$onViewCreated$3(this, null), 3);
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentPairDevicePageBinding) viewDataBinding).z.post(new cb(this, 0));
    }

    public final void v0() {
        RecyclerView.ViewHolder viewHolderF;
        if (D()) {
            ViewDataBinding viewDataBinding = this.l0;
            viewDataBinding.getClass();
            View childAt = ((FragmentPairDevicePageBinding) viewDataBinding).z.getChildAt(0);
            View view = null;
            RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
            if (recyclerView != null && (viewHolderF = recyclerView.F(this.s0)) != null) {
                view = viewHolderF.a;
            }
            if (view != null) {
                int i = this.s0;
                PAGE page = PAGE.f;
                if (i == 2) {
                    w0(view);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0061  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    public final void w0(View view) {
        WindowStateManager.WindowState windowState;
        boolean z;
        boolean z2;
        boolean z3;
        int dimensionPixelSize;
        int dimensionPixelSize2;
        StateFlow stateFlow;
        Context contextS = s();
        if (contextS == null && (contextS = view.getContext()) == null) {
            return;
        }
        FragmentActivity fragmentActivityE = e();
        BaseActivity baseActivity = fragmentActivityE instanceof BaseActivity ? (BaseActivity) fragmentActivityE : null;
        BaseViewModel baseViewModelH = baseActivity != null ? baseActivity.H() : null;
        if (baseViewModelH == null || (stateFlow = baseViewModelH.h) == null || (windowState = (WindowStateManager.WindowState) stateFlow.getValue()) == null) {
            windowState = (WindowStateManager.WindowState) ParkerPostureRepository.d.getValue();
        }
        PostureState postureStateA = PostureState.Companion.a(contextS, windowState);
        boolean z4 = true;
        if (postureStateA.e) {
            z = true;
        } else {
            Set set = Utils.a;
            if (DisplayUtil.a(contextS)) {
                z = true;
            } else {
                z = false;
            }
        }
        if (postureStateA.a) {
            z2 = true;
        } else {
            Set set2 = Utils.a;
            if (Utils.v(contextS) || z) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        if (postureStateA.b()) {
            z3 = true;
        } else {
            if (z) {
                Set set3 = Utils.a;
                if (DisplayUtil.b(contextS)) {
                    z3 = true;
                }
            }
            z3 = false;
        }
        if (!postureStateA.b) {
            if (z) {
                Set set4 = Utils.a;
                if (DisplayUtil.b(contextS)) {
                    z4 = false;
                }
            } else {
                z4 = false;
            }
        }
        if (z2 && z3) {
            dimensionPixelSize = w().getDimensionPixelSize(R.dimen.scan_button_horizontal_margin_landscape);
        } else {
            dimensionPixelSize = (z2 && z4) ? w().getDimensionPixelSize(R.dimen.devices_list_horizontal_padding_closed) : w().getDimensionPixelSize(R.dimen.margin_24dp);
        }
        if (z2 && z3) {
            dimensionPixelSize2 = w().getDimensionPixelSize(R.dimen.scan_button_horizontal_margin_landscape);
        } else {
            dimensionPixelSize2 = (z2 && z4) ? w().getDimensionPixelSize(R.dimen.devices_list_horizontal_padding_closed) : w().getDimensionPixelSize(R.dimen.margin_20dp);
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.bottom_button_container);
        if (linearLayout != null) {
            linearLayout.setPaddingRelative(dimensionPixelSize, linearLayout.getPaddingTop(), dimensionPixelSize, linearLayout.getPaddingBottom());
        }
        CardView cardView = (CardView) view.findViewById(R.id.card_setting_group);
        ViewGroup.LayoutParams layoutParams = cardView != null ? cardView.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            if (marginLayoutParams.getMarginStart() == dimensionPixelSize2 && marginLayoutParams.getMarginEnd() == dimensionPixelSize2) {
                return;
            }
            marginLayoutParams.setMarginStart(dimensionPixelSize2);
            marginLayoutParams.setMarginEnd(dimensionPixelSize2);
            cardView.setLayoutParams(marginLayoutParams);
        }
    }
}
