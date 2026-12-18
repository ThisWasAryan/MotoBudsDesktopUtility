package com.motorola.motobuds.ui.fragment;

import android.app.Dialog;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.icu.util.MeasureUnit;
import android.icu.util.TimeUnit;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.os.BundleKt;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScopeImpl;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.ActionOnlyNavDirections;
import androidx.navigation.NavArgsLazy;
import androidx.navigation.fragment.FragmentKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import androidx.window.embedding.EmbeddingBackend;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.firmware.FirmwareController;
import com.motorola.buds.core.firmware.FirmwareDevice;
import com.motorola.buds.core.firmware.FirmwareStateCallback;
import com.motorola.buds.core.firmware.FirmwareUpgradeData;
import com.motorola.buds.core.metrics.Attributes;
import com.motorola.buds.core.metrics.MetricsManager;
import com.motorola.budslib.kmp.sdk.constant.configs.ConversationAwarenessConfig;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.BudsAccentColorManager;
import com.motorola.motobuds.common.ConnectionState;
import com.motorola.motobuds.common.DeviceStateTracker;
import com.motorola.motobuds.common.DisplayUtil;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsModel;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.QuantumUtils;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.common.WindowStateManager;
import com.motorola.motobuds.databinding.FragmentBudsDetailsBinding;
import com.motorola.motobuds.features.BudsFeature;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.layouts.AutoScaleTextView;
import com.motorola.motobuds.provider.CrystalTalkStatusProvider;
import com.motorola.motobuds.repository.GestureRepositoryImpl;
import com.motorola.motobuds.service.AmbientSoundService;
import com.motorola.motobuds.ui.activity.BaseActivity;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import com.motorola.motobuds.ui.activity.TransparentActivity;
import com.motorola.motobuds.ui.dialog.AdaptiveAlertDialog;
import com.motorola.motobuds.ui.fragment.BudsDetailFragment;
import com.motorola.motobuds.ui.window.ParkerPostureRepository;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.a3;
import defpackage.b3;
import defpackage.c3;
import defpackage.e3;
import defpackage.h9;
import defpackage.y1;
import defpackage.y2;
import defpackage.y5;
import defpackage.z2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005\u0005\u0006\u0007\b\tB\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\n"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/BudsDetailFragment;", "Lcom/motorola/motobuds/ui/fragment/BaseFragment;", "Lcom/motorola/motobuds/databinding/FragmentBudsDetailsBinding;", "<init>", "()V", "Companion", "BannerType", "BannerViewHolder", "BannerAdapter", "FirmwareUpdateCheckCallback", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class BudsDetailFragment extends Hilt_BudsDetailFragment<FragmentBudsDetailsBinding> {
    public static final String Q0;
    public static final String R0;
    public static final int S0;
    public static final int T0;
    public AdaptiveAlertDialog A0;
    public boolean B0;
    public boolean C0;
    public final ViewModelLazy D0;
    public final NavArgsLazy E0;
    public PackageInfo F0;
    public ConnectionState G0;
    public boolean H0;
    public boolean I0;
    public boolean J0;
    public final CrystalTalkStatusProvider K0;
    public BudsDetailFragment$registerCrystalTalkObserver$observer$1 L0;
    public boolean M0;
    public Job N0;
    public final BudsDetailFragment$mAmbientSoundConnection$1 O0;
    public final FirmwareUpdateCheckCallback P0;
    public boolean r0;
    public final Handler s0 = new Handler(Looper.getMainLooper());
    public boolean t0;
    public int u0;
    public MotoBudsPreferencesManager v0;
    public FirmwareController w0;
    public BudsFeatureManager x0;
    public GestureRepositoryImpl y0;
    public EarCanalTestDialog z0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/BudsDetailFragment$BannerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/motorola/motobuds/ui/fragment/BudsDetailFragment$BannerViewHolder;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public final class BannerAdapter extends RecyclerView.Adapter<BannerViewHolder> {
        public final ArrayList c;
        public final boolean d;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final /* synthetic */ class WhenMappings {
            static {
                int[] iArr = new int[BannerType.values().length];
                try {
                    iArr[0] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    BannerType bannerType = BannerType.f;
                    iArr[1] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    BannerType bannerType2 = BannerType.f;
                    iArr[2] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    BannerType bannerType3 = BannerType.f;
                    iArr[3] = 4;
                } catch (NoSuchFieldError unused4) {
                }
            }
        }

        public BannerAdapter(ArrayList arrayList, boolean z) {
            this.c = arrayList;
            this.d = z;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int e() {
            return this.c.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int g(int i) {
            return ((BannerType) this.c.get(i)).ordinal();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void n(RecyclerView.ViewHolder viewHolder, int i) {
            BannerType bannerType = (BannerType) this.c.get(i);
            View view = ((BannerViewHolder) viewHolder).a;
            view.getClass();
            BudsDetailFragment budsDetailFragment = BudsDetailFragment.this;
            int i2 = 0;
            boolean z = (budsDetailFragment.w().getConfiguration().uiMode & 48) == 32;
            ConcurrentHashMap concurrentHashMap = BudsAccentColorManager.a;
            int iA = BudsAccentColorManager.a(budsDetailFragment.z0(), (String) budsDetailFragment.B0().p1.g, z);
            int iOrdinal = bannerType.ordinal();
            if (iOrdinal == 0) {
                int iA2 = BudsAccentColorManager.a(budsDetailFragment.z0(), (String) budsDetailFragment.B0().p1.g, z);
                View viewFindViewById = view.findViewById(R.id.icon_cdm_permission);
                if (viewFindViewById != null) {
                    viewFindViewById.setBackgroundTintList(ColorStateList.valueOf(iA2));
                }
                TextView textView = (TextView) view.findViewById(R.id.title_cdm_permission);
                if (textView != null) {
                    textView.setText(budsDetailFragment.x(R.string.update_available));
                }
                String str = (String) budsDetailFragment.B0().r0.d();
                if (str == null) {
                    FirmwareUpgradeData firmwareUpgradeData = budsDetailFragment.B0().d1;
                    str = firmwareUpgradeData != null ? firmwareUpgradeData.a : null;
                    if (str == null) {
                        str = "";
                    }
                }
                TextView textView2 = (TextView) view.findViewById(R.id.subtext_gestures);
                if (textView2 != null) {
                    textView2.setText(budsDetailFragment.y(R.string.firmware_available_notification_text, str));
                }
                TextView textView3 = (TextView) view.findViewById(R.id.cdm_dismiss);
                if (textView3 != null) {
                    textView3.setVisibility(0);
                    textView3.setText(budsDetailFragment.x(R.string.firmware_available_notification_not_now));
                    textView3.setTextColor(iA2);
                    textView3.setOnClickListener(new a3(budsDetailFragment, 13));
                }
                TextView textView4 = (TextView) view.findViewById(R.id.cdm_grant_permission);
                if (textView4 != null) {
                    textView4.setVisibility(0);
                    textView4.setText(budsDetailFragment.x(R.string.firmware_available_notification_view_update));
                    textView4.setTextColor(iA2);
                    textView4.setOnClickListener(new e(budsDetailFragment, 5));
                    return;
                }
                return;
            }
            if (iOrdinal == 1) {
                TextView textView5 = (TextView) view.findViewById(R.id.subtext_gestures);
                TextView textView6 = (TextView) view.findViewById(R.id.title_cdm_permission);
                TextView textView7 = (TextView) view.findViewById(R.id.cdm_grant_permission);
                TextView textView8 = (TextView) view.findViewById(R.id.cdm_dismiss);
                view.findViewById(R.id.icon_cdm_permission).setBackgroundTintList(ColorStateList.valueOf(iA));
                textView5.setText(budsDetailFragment.x(R.string.gesture_tip_desc));
                textView6.setText(budsDetailFragment.x(R.string.gesture_tip_title));
                textView7.setVisibility(8);
                textView8.setText(budsDetailFragment.x(R.string.got_it));
                textView8.setTextColor(iA);
                textView8.setOnClickListener(new a3(budsDetailFragment, 14));
                return;
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    y5.d();
                    return;
                }
                View viewFindViewById2 = view.findViewById(R.id.icon_live_translation_close);
                View viewFindViewById3 = view.findViewById(R.id.live_translation_card);
                view.findViewById(R.id.icon_live_translation).setBackgroundTintList(ColorStateList.valueOf(iA));
                viewFindViewById2.setOnClickListener(new a3(budsDetailFragment, 16));
                viewFindViewById3.setOnClickListener(new e(budsDetailFragment, 6));
                return;
            }
            TextView textView9 = (TextView) view.findViewById(R.id.subtext_gestures);
            TextView textView10 = (TextView) view.findViewById(R.id.cdm_grant_permission);
            TextView textView11 = (TextView) view.findViewById(R.id.cdm_dismiss);
            view.findViewById(R.id.icon_cdm_permission).setBackgroundTintList(ColorStateList.valueOf(iA));
            textView9.setText(budsDetailFragment.x(R.string.please_note_some_gestures_are_not_available_due_to_not_granted_permissions));
            textView10.setVisibility(0);
            textView11.setText(budsDetailFragment.x(R.string.dismiss_cdm));
            textView11.setTextColor(iA);
            textView10.setTextColor(iA);
            textView11.setOnClickListener(new a3(budsDetailFragment, 15));
            textView10.setOnClickListener(new f(budsDetailFragment, i2, this));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder o(ViewGroup viewGroup, int i) {
            int i2;
            viewGroup.getClass();
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            int iOrdinal = BannerType.values()[i].ordinal();
            if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                i2 = R.layout.layout_cdm_permission_banner;
            } else {
                if (iOrdinal != 3) {
                    y5.d();
                    return null;
                }
                i2 = R.layout.layout_live_translation_banner;
            }
            View viewInflate = layoutInflaterFrom.inflate(i2, viewGroup, false);
            viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            return new BannerViewHolder(viewInflate);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/BudsDetailFragment$BannerType;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class BannerType {
        public static final BannerType f;
        public static final BannerType g;
        public static final BannerType h;
        public static final BannerType i;
        public static final /* synthetic */ BannerType[] j;
        public static final /* synthetic */ EnumEntries k;

        static {
            BannerType bannerType = new BannerType("FIRMWARE_UPDATE", 0);
            f = bannerType;
            BannerType bannerType2 = new BannerType("GESTURE_NOTE", 1);
            g = bannerType2;
            BannerType bannerType3 = new BannerType("CDM_PERMISSION", 2);
            h = bannerType3;
            BannerType bannerType4 = new BannerType("LIVE_TRANSLATION", 3);
            i = bannerType4;
            BannerType[] bannerTypeArr = {bannerType, bannerType2, bannerType3, bannerType4};
            j = bannerTypeArr;
            k = EnumEntriesKt.a(bannerTypeArr);
        }

        public static BannerType valueOf(String str) {
            return (BannerType) Enum.valueOf(BannerType.class, str);
        }

        public static BannerType[] values() {
            return (BannerType[]) j.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/BudsDetailFragment$BannerViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class BannerViewHolder extends RecyclerView.ViewHolder {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0004¨\u0006\r"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/BudsDetailFragment$Companion;", "", "", "TAG", "Ljava/lang/String;", "TUTORIAL_BOTTOM_SHEET", "SMART_CONNECT_BOTTOM_SHEET", "USER_APP_RATING_BOTTOM_SHEET", "", "sevenDaysInMillis", "I", "fiveDaysInMillis", "CRYSTAL_TALK_SYSTEM_POP", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/BudsDetailFragment$FirmwareUpdateCheckCallback;", "Lcom/motorola/buds/core/firmware/FirmwareStateCallback;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class FirmwareUpdateCheckCallback implements FirmwareStateCallback {
        public final WeakReference a;

        public FirmwareUpdateCheckCallback(BudsDetailFragment budsDetailFragment) {
            this.a = new WeakReference(budsDetailFragment);
        }

        @Override // com.motorola.buds.core.firmware.FirmwareStateCallback
        public final void a(FirmwareDevice firmwareDevice, int i) {
            firmwareDevice.getClass();
            BudsDetailFragment budsDetailFragment = (BudsDetailFragment) this.a.get();
            if (budsDetailFragment != null && budsDetailFragment.D()) {
                Log.d(BudsDetailFragment.Q0, "onCheckFail: device: " + firmwareDevice + " errorType: " + i);
                if (Intrinsics.a(firmwareDevice.a.a, budsDetailFragment.B0().B().getAddress())) {
                    if (budsDetailFragment.l0 != null && !budsDetailFragment.B0().R0) {
                        ViewDataBinding viewDataBinding = budsDetailFragment.l0;
                        viewDataBinding.getClass();
                        ((FragmentBudsDetailsBinding) viewDataBinding).A(Boolean.FALSE);
                    }
                    budsDetailFragment.K0(budsDetailFragment.u0());
                }
            }
        }

        @Override // com.motorola.buds.core.firmware.FirmwareStateCallback
        public final void d(FirmwareDevice firmwareDevice) {
            FragmentActivity fragmentActivityE;
            firmwareDevice.getClass();
            BudsDetailFragment budsDetailFragment = (BudsDetailFragment) this.a.get();
            if (budsDetailFragment != null && budsDetailFragment.D() && Intrinsics.a(firmwareDevice.a.a, budsDetailFragment.B0().B().getAddress()) && (fragmentActivityE = budsDetailFragment.e()) != null) {
                fragmentActivityE.runOnUiThread(new b3(budsDetailFragment, 1));
            }
        }

        @Override // com.motorola.buds.core.firmware.FirmwareStateCallback
        public final void e(FirmwareDevice firmwareDevice, FirmwareUpgradeData firmwareUpgradeData, boolean z) {
            firmwareDevice.getClass();
            BudsDetailFragment budsDetailFragment = (BudsDetailFragment) this.a.get();
            if (budsDetailFragment != null && budsDetailFragment.D()) {
                Log.d(BudsDetailFragment.Q0, "onUpdateAvailable: device: " + firmwareDevice + ", available: " + z + ", data: " + (firmwareUpgradeData != null ? firmwareUpgradeData.a : null));
                if (Intrinsics.a(firmwareDevice.a.a, budsDetailFragment.B0().B().getAddress())) {
                    budsDetailFragment.B0().d1 = firmwareUpgradeData;
                    budsDetailFragment.M0(firmwareUpgradeData, z);
                }
            }
        }

        @Override // com.motorola.buds.core.firmware.FirmwareStateCallback
        public final void h(FirmwareDevice firmwareDevice, int i) {
            FragmentActivity fragmentActivityE;
            firmwareDevice.getClass();
            BudsDetailFragment budsDetailFragment = (BudsDetailFragment) this.a.get();
            if (budsDetailFragment != null && budsDetailFragment.D() && Intrinsics.a(firmwareDevice.a.a, budsDetailFragment.B0().B().getAddress()) && (fragmentActivityE = budsDetailFragment.e()) != null) {
                fragmentActivityE.runOnUiThread(new b3(budsDetailFragment, 3));
            }
        }

        @Override // com.motorola.buds.core.firmware.FirmwareStateCallback
        public final void i(FirmwareDevice firmwareDevice) {
            FragmentActivity fragmentActivityE;
            firmwareDevice.getClass();
            BudsDetailFragment budsDetailFragment = (BudsDetailFragment) this.a.get();
            if (budsDetailFragment != null && budsDetailFragment.D() && Intrinsics.a(firmwareDevice.a.a, budsDetailFragment.B0().B().getAddress()) && (fragmentActivityE = budsDetailFragment.e()) != null) {
                fragmentActivityE.runOnUiThread(new b3(budsDetailFragment, 2));
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[BudsActivityViewModel.DialogType.values().length];
            try {
                iArr[5] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                BudsActivityViewModel.DialogType dialogType = BudsActivityViewModel.DialogType.f;
                iArr[6] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[ConnectionState.values().length];
            try {
                iArr2[0] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                ConnectionState connectionState = ConnectionState.f;
                iArr2[1] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                ConnectionState connectionState2 = ConnectionState.f;
                iArr2[2] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                ConnectionState connectionState3 = ConnectionState.f;
                iArr2[3] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    static {
        boolean z = Logger.a;
        Q0 = Logger.Companion.a();
        R0 = "UserAppRatingBottomSheet";
        S0 = 604800000;
        T0 = 432000000;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.motorola.motobuds.ui.fragment.BudsDetailFragment$mAmbientSoundConnection$1] */
    public BudsDetailFragment() {
        Reflection.a(BudsDetailedInfoViewModel.class);
        this.u0 = R.id.rbNoiseCancellationOff;
        this.D0 = new ViewModelLazy(Reflection.a(BudsDetailedInfoViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.BudsDetailFragment$special$$inlined$activityViewModels$default$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.g.b0().n();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.BudsDetailFragment$special$$inlined$activityViewModels$default$6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.g.b0().i();
            }
        }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.BudsDetailFragment$special$$inlined$activityViewModels$default$5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.g.b0().j();
            }
        });
        this.E0 = new NavArgsLazy(Reflection.a(BudsDetailFragmentArgs.class), new Function0<Bundle>() { // from class: com.motorola.motobuds.ui.fragment.BudsDetailFragment$special$$inlined$navArgs$1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                BudsDetailFragment budsDetailFragment = this.f;
                Bundle bundle = budsDetailFragment.l;
                if (bundle != null) {
                    return bundle;
                }
                h9.v(budsDetailFragment, " has null arguments", "Fragment ");
                return null;
            }
        });
        this.K0 = new CrystalTalkStatusProvider();
        this.O0 = new ServiceConnection() { // from class: com.motorola.motobuds.ui.fragment.BudsDetailFragment$mAmbientSoundConnection$1
            @Override // android.content.ServiceConnection
            public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                componentName.getClass();
                iBinder.getClass();
                BudsDetailFragment budsDetailFragment = this.a;
                if (((FragmentBudsDetailsBinding) budsDetailFragment.l0) == null) {
                    return;
                }
                try {
                    budsDetailFragment.A().getClass();
                    AmbientSoundService ambientSoundService = (AmbientSoundService) ((AmbientSoundService.LocalBinder) iBinder).k.get();
                    if (ambientSoundService != null) {
                        budsDetailFragment.M0 = true;
                        if (!budsDetailFragment.D() || budsDetailFragment.O == null) {
                            return;
                        }
                        Job job = budsDetailFragment.N0;
                        if (job != null) {
                            ((JobSupport) job).i(null);
                        }
                        LifecycleOwner lifecycleOwnerA = budsDetailFragment.A();
                        lifecycleOwnerA.getClass();
                        budsDetailFragment.N0 = BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA), null, null, new BudsDetailFragment$mAmbientSoundConnection$1$onServiceConnected$1(ambientSoundService, budsDetailFragment, null), 3);
                    }
                } catch (IllegalStateException unused) {
                }
            }

            @Override // android.content.ServiceConnection
            public final void onServiceDisconnected(ComponentName componentName) {
                componentName.getClass();
                String str = BudsDetailFragment.Q0;
                BudsDetailFragment budsDetailFragment = this.a;
                budsDetailFragment.M0 = false;
                Job job = budsDetailFragment.N0;
                if (job != null) {
                    ((JobSupport) job).i(null);
                }
                budsDetailFragment.N0 = null;
            }
        };
        this.P0 = new FirmwareUpdateCheckCallback(this);
    }

    public static void E0(MaterialSwitch materialSwitch, int i) {
        int[][] iArr = {new int[]{android.R.attr.state_checked}, new int[]{-16842912}};
        materialSwitch.setTrackTintList(new ColorStateList(iArr, new int[]{i, ContextCompat.c(materialSwitch.getContext(), R.color.color_rounded_switch_track_unchecked)}));
        materialSwitch.setThumbTintList(new ColorStateList(iArr, new int[]{ContextCompat.c(materialSwitch.getContext(), R.color.color_rounded_switch_thumb_checked), ContextCompat.c(materialSwitch.getContext(), R.color.color_rounded_switch_thumb_unchecked)}));
    }

    public final MotoBudsPreferencesManager A0() {
        MotoBudsPreferencesManager motoBudsPreferencesManager = this.v0;
        if (motoBudsPreferencesManager != null) {
            return motoBudsPreferencesManager;
        }
        Intrinsics.f("mMotoBudsPreferencesManager");
        throw null;
    }

    public final BudsDetailedInfoViewModel B0() {
        return (BudsDetailedInfoViewModel) this.D0.getValue();
    }

    public final void C0(boolean z) {
        boolean z2 = Logger.a;
        Log.d(Logger.Companion.a(), "bud current state " + this.G0);
        if (A0().f().getLong("init_review_time", 0L) == 0) {
            A0().f().edit().putLong("init_review_time", System.currentTimeMillis()).apply();
        }
        if (z) {
            Fragment fragmentH = r().H(R0);
            int i = A0().f().getInt("user_app_review_dismiss_count", 0);
            long j = A0().f().getLong("user_app_review_last_dismiss_time", 0L);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (fragmentH != null || A0().f().getBoolean("user_app_review_shown", false)) {
                return;
            }
            if (A0().f().getBoolean("firmware_update_complete", false) || (!A0().f().getBoolean("user_app_review_shown", false) && System.currentTimeMillis() - A0().f().getLong("init_review_time", 0L) >= 2592000000L)) {
                int i2 = S0;
                if (i < 2 || (i >= 2 && jCurrentTimeMillis - j >= i2)) {
                    Set set = Utils.a;
                    if (Utils.w()) {
                        return;
                    }
                    int i3 = TransparentActivity.d0;
                    l0(TransparentActivity.Companion.a(d0(), "SHEET_TYPE_USER_APP_RATING", null));
                    if (i < 2 || jCurrentTimeMillis - j < i2 || A0().f().getInt("user_app_review_dismiss_count", 0) < 2) {
                        return;
                    }
                    A0().f().edit().putInt("user_app_review_dismiss_count", 0).apply();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.database.ContentObserver, com.motorola.motobuds.ui.fragment.BudsDetailFragment$registerCrystalTalkObserver$observer$1] */
    public final void D0() {
        Context contextS;
        Context applicationContext;
        if (this.L0 != null || (contextS = s()) == null || (applicationContext = contextS.getApplicationContext()) == null) {
            return;
        }
        final Handler handler = new Handler(Looper.getMainLooper());
        ?? r2 = new ContentObserver(handler) { // from class: com.motorola.motobuds.ui.fragment.BudsDetailFragment$registerCrystalTalkObserver$observer$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri) {
                super.onChange(z, uri);
                Log.d(BudsDetailFragment.Q0, "CrystalTalk ContentObserver onChange: uri=" + uri);
                this.a.L0();
            }
        };
        String str = CrystalTalkStatusProvider.h;
        try {
            applicationContext.getContentResolver().registerContentObserver(CrystalTalkStatusProvider.Companion.a(x0().a), false, r2);
            this.L0 = r2;
        } catch (Exception e) {
            Log.e(Q0, "Failed to register CrystalTalk ContentObserver", e);
        }
    }

    public final void F0(boolean z) {
        Drawable.ConstantState constantState;
        String str = Q0;
        Log.d(str, "setUIEnabled: " + z + " ");
        if (!z) {
            ViewDataBinding viewDataBinding = this.l0;
            viewDataBinding.getClass();
            ((FragmentBudsDetailsBinding) viewDataBinding).A(Boolean.FALSE);
        }
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        if (Intrinsics.a(((FragmentBudsDetailsBinding) viewDataBinding2).J, Boolean.valueOf(z))) {
            Log.d(str, "setUIEnabled: Current state unchanged. Ignoring...");
            return;
        }
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        ((FragmentBudsDetailsBinding) viewDataBinding3).B(Boolean.valueOf(z));
        String str2 = (String) B0().n1.g;
        if (str2 != null) {
            o0().v.i(str2);
        }
        o0().u.i(Boolean.FALSE);
        int i = 0;
        o0().q(0);
        Log.d(str, "setDeviceConnected: isConnected: " + z);
        ViewDataBinding viewDataBinding4 = this.l0;
        int i2 = 8;
        if (z) {
            viewDataBinding4.getClass();
            ((FragmentBudsDetailsBinding) viewDataBinding4).C.B.I.setVisibility(0);
            ViewDataBinding viewDataBinding5 = this.l0;
            viewDataBinding5.getClass();
            ((FragmentBudsDetailsBinding) viewDataBinding5).C.B.N.setVisibility(0);
            ViewDataBinding viewDataBinding6 = this.l0;
            viewDataBinding6.getClass();
            ((FragmentBudsDetailsBinding) viewDataBinding6).C.B.D.setVisibility(0);
        } else {
            viewDataBinding4.getClass();
            ((FragmentBudsDetailsBinding) viewDataBinding4).C.B.I.setVisibility(8);
            ViewDataBinding viewDataBinding7 = this.l0;
            viewDataBinding7.getClass();
            ((FragmentBudsDetailsBinding) viewDataBinding7).C.B.N.setVisibility(8);
            ViewDataBinding viewDataBinding8 = this.l0;
            viewDataBinding8.getClass();
            ((FragmentBudsDetailsBinding) viewDataBinding8).C.B.D.setVisibility(8);
            ViewDataBinding viewDataBinding9 = this.l0;
            viewDataBinding9.getClass();
            ((FragmentBudsDetailsBinding) viewDataBinding9).C.B.z.setImageDrawable(AppCompatResources.a(d0(), R.drawable.ic_ble_disconnect));
        }
        ViewDataBinding viewDataBinding10 = this.l0;
        viewDataBinding10.getClass();
        ((FragmentBudsDetailsBinding) viewDataBinding10).H.setNestedScrollingEnabled(z);
        int i3 = 3;
        if (z) {
            Log.d(str, "setupDeviceDetails: ");
            Object obj = B0().n1.g;
            MotoBudsModel.Companion companion = MotoBudsModel.i;
            if (Intrinsics.a(obj, "XT2545-1")) {
                ViewDataBinding viewDataBinding11 = this.l0;
                viewDataBinding11.getClass();
                ((FragmentBudsDetailsBinding) viewDataBinding11).C.B.J.setImageDrawable(ResourcesCompat.b(w(), R.drawable.oboe_left_bud_icon, null));
                ViewDataBinding viewDataBinding12 = this.l0;
                viewDataBinding12.getClass();
                ((FragmentBudsDetailsBinding) viewDataBinding12).C.B.O.setImageDrawable(ResourcesCompat.b(w(), R.drawable.oboe_right_bud_icon, null));
            }
            B0().F.e(A(), new BudsDetailFragment$sam$androidx_lifecycle_Observer$0(new z2(this, 11)));
            B0().G.e(A(), new BudsDetailFragment$sam$androidx_lifecycle_Observer$0(new z2(this, 12)));
            B0().H.e(A(), new BudsDetailFragment$sam$androidx_lifecycle_Observer$0(new z2(this, 13)));
            B0().k0.e(A(), new BudsDetailFragment$sam$androidx_lifecycle_Observer$0(new z2(this, 14)));
            ViewDataBinding viewDataBinding13 = this.l0;
            viewDataBinding13.getClass();
            ((FragmentBudsDetailsBinding) viewDataBinding13).F.setOnClickListener(new c3(0));
            B0().h0.e(A(), new BudsDetailFragment$sam$androidx_lifecycle_Observer$0(new z2(this, 15)));
            Log.d(str, "setupDeviceSettingsView: ");
            boolean zC = DisplayUtil.c(d0());
            ViewDataBinding viewDataBinding14 = this.l0;
            viewDataBinding14.getClass();
            ((FragmentBudsDetailsBinding) viewDataBinding14).I.G.setSelected(zC);
            ViewDataBinding viewDataBinding15 = this.l0;
            viewDataBinding15.getClass();
            ((FragmentBudsDetailsBinding) viewDataBinding15).I.D.setSelected(zC);
            ViewDataBinding viewDataBinding16 = this.l0;
            viewDataBinding16.getClass();
            ((FragmentBudsDetailsBinding) viewDataBinding16).I.E.setSelected(zC);
            ViewDataBinding viewDataBinding17 = this.l0;
            viewDataBinding17.getClass();
            ((FragmentBudsDetailsBinding) viewDataBinding17).I.F.setSelected(zC);
            ViewDataBinding viewDataBinding18 = this.l0;
            viewDataBinding18.getClass();
            ((FragmentBudsDetailsBinding) viewDataBinding18).I.A.setOnClickListener(new e(this, i));
            ViewDataBinding viewDataBinding19 = this.l0;
            viewDataBinding19.getClass();
            char c = 1;
            ((FragmentBudsDetailsBinding) viewDataBinding19).I.B.setOnClickListener(new e(this, 1 == true ? 1 : 0));
            ViewDataBinding viewDataBinding20 = this.l0;
            viewDataBinding20.getClass();
            ((FragmentBudsDetailsBinding) viewDataBinding20).I.C.setOnClickListener(new e(this, 2));
            ViewDataBinding viewDataBinding21 = this.l0;
            viewDataBinding21.getClass();
            ((FragmentBudsDetailsBinding) viewDataBinding21).I.z.setOnClickListener(new e(this, i3));
            ViewDataBinding viewDataBinding22 = this.l0;
            viewDataBinding22.getClass();
            ((FragmentBudsDetailsBinding) viewDataBinding22).E.N.setOnClickListener(new a3(this, i2));
            Log.d(str, "setupANCSetting: ");
            if (y0().f(z0(), BudsFeature.ACTIVE_NOISE_CANCELLATION, null)) {
                boolean z2 = (w().getConfiguration().uiMode & 48) == 32;
                ConcurrentHashMap concurrentHashMap = BudsAccentColorManager.a;
                ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{android.R.attr.state_checked}, new int[0]}, new int[]{BudsAccentColorManager.a(z0(), (String) B0().p1.g, z2), z2 ? -1 : Color.parseColor("#5E5E5E")});
                Drawable drawableB = ResourcesCompat.b(w(), R.drawable.bg_anc_state_selected, null);
                Drawable drawableB2 = ResourcesCompat.b(w(), R.drawable.bg_anc_state_unselected, null);
                ViewDataBinding viewDataBinding23 = this.l0;
                viewDataBinding23.getClass();
                RadioButton radioButton = ((FragmentBudsDetailsBinding) viewDataBinding23).z.H;
                ViewDataBinding viewDataBinding24 = this.l0;
                viewDataBinding24.getClass();
                RadioButton radioButton2 = ((FragmentBudsDetailsBinding) viewDataBinding24).z.G;
                ViewDataBinding viewDataBinding25 = this.l0;
                viewDataBinding25.getClass();
                RadioButton radioButton3 = ((FragmentBudsDetailsBinding) viewDataBinding25).z.F;
                ViewDataBinding viewDataBinding26 = this.l0;
                viewDataBinding26.getClass();
                for (Object obj2 : CollectionsKt.H(radioButton, radioButton2, radioButton3, ((FragmentBudsDetailsBinding) viewDataBinding26).z.I)) {
                    obj2.getClass();
                    Drawable drawableMutate = ((RadioButton) obj2).getBackground().mutate();
                    LayerDrawable layerDrawable = drawableMutate instanceof LayerDrawable ? (LayerDrawable) drawableMutate : null;
                    if (layerDrawable != null) {
                        StateListDrawable stateListDrawable = new StateListDrawable();
                        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, (drawableB == null || (constantState = drawableB.getConstantState()) == null) ? null : constantState.newDrawable());
                        stateListDrawable.addState(new int[0], drawableB2);
                        layerDrawable.setDrawableByLayerId(R.id.anc_bg, stateListDrawable);
                        Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.anc_icon);
                        if (drawableFindDrawableByLayerId != null) {
                            DrawableCompat.j(drawableFindDrawableByLayerId.mutate(), colorStateList);
                        }
                    }
                }
                B0().k.e(A(), new BudsDetailFragment$sam$androidx_lifecycle_Observer$0(new z2(this, 21)));
                ViewDataBinding viewDataBinding27 = this.l0;
                viewDataBinding27.getClass();
                ((FragmentBudsDetailsBinding) viewDataBinding27).z.J.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: d3
                    @Override // android.widget.RadioGroup.OnCheckedChangeListener
                    public final void onCheckedChanged(RadioGroup radioGroup, int i4) {
                        String str3 = BudsDetailFragment.Q0;
                        radioGroup.getClass();
                        BudsDetailFragment budsDetailFragment = this.a;
                        if (budsDetailFragment.t0) {
                            return;
                        }
                        budsDetailFragment.t0 = true;
                        RadioButton radioButton4 = (RadioButton) radioGroup.findViewById(budsDetailFragment.u0);
                        if (radioButton4 == null || radioButton4.isChecked()) {
                            radioGroup.check(budsDetailFragment.u0);
                        } else {
                            radioButton4.setChecked(true);
                        }
                        budsDetailFragment.t0 = false;
                        if (i4 == R.id.rbNoiseCancellation) {
                            budsDetailFragment.B0().t(1, 3);
                            return;
                        }
                        if (i4 == R.id.rbNoiseCancellationOff) {
                            budsDetailFragment.B0().t(0, 0);
                        } else if (i4 == R.id.rbAdaptive) {
                            budsDetailFragment.B0().t(1, 1);
                        } else if (i4 == R.id.rbTransparency) {
                            budsDetailFragment.B0().t(2, 0);
                        }
                    }
                });
                ViewDataBinding viewDataBinding28 = this.l0;
                viewDataBinding28.getClass();
                LinearLayoutCompat linearLayoutCompat = ((FragmentBudsDetailsBinding) viewDataBinding28).z.A;
                linearLayoutCompat.getClass();
                WeakHashMap weakHashMap = ViewCompat.a;
                if (!linearLayoutCompat.isLaidOut() || linearLayoutCompat.isLayoutRequested()) {
                    linearLayoutCompat.addOnLayoutChangeListener(new BudsDetailFragment$setupANCSetting$$inlined$doOnLayout$1());
                } else {
                    int childCount = linearLayoutCompat.getChildCount();
                    float fMin = Float.MAX_VALUE;
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = linearLayoutCompat.getChildAt(i4);
                        childAt.getClass();
                        fMin = Math.min(((AutoScaleTextView) childAt).getTextSize(), fMin);
                    }
                    Log.d(str, "setupANCSetting: min " + fMin);
                    int childCount2 = linearLayoutCompat.getChildCount();
                    for (int i5 = 0; i5 < childCount2; i5++) {
                        View childAt2 = linearLayoutCompat.getChildAt(i5);
                        childAt2.getClass();
                        int i6 = (int) fMin;
                        TextViewCompat.b((AutoScaleTextView) childAt2, i6, i6 + 1, 0);
                    }
                }
            } else {
                ViewDataBinding viewDataBinding29 = this.l0;
                viewDataBinding29.getClass();
                ((FragmentBudsDetailsBinding) viewDataBinding29).z.B.setVisibility(8);
            }
            Log.d(str, "setupDualConnectionSetting: ");
            boolean z3 = (w().getConfiguration().uiMode & 48) == 32;
            ConcurrentHashMap concurrentHashMap2 = BudsAccentColorManager.a;
            int iA = BudsAccentColorManager.a(z0(), (String) B0().p1.g, z3);
            ViewDataBinding viewDataBinding30 = this.l0;
            viewDataBinding30.getClass();
            ((FragmentBudsDetailsBinding) viewDataBinding30).E.L.setSwitchTint(iA);
            ViewDataBinding viewDataBinding31 = this.l0;
            viewDataBinding31.getClass();
            ((FragmentBudsDetailsBinding) viewDataBinding31).E.K.setSwitchTint(iA);
            ViewDataBinding viewDataBinding32 = this.l0;
            viewDataBinding32.getClass();
            ((FragmentBudsDetailsBinding) viewDataBinding32).z.z.setSwitchTint(iA);
            ViewDataBinding viewDataBinding33 = this.l0;
            viewDataBinding33.getClass();
            ((FragmentBudsDetailsBinding) viewDataBinding33).E.I.setSwitchTint(iA);
            ViewDataBinding viewDataBinding34 = this.l0;
            viewDataBinding34.getClass();
            ((FragmentBudsDetailsBinding) viewDataBinding34).E.H.setSwitchTint(iA);
            ViewDataBinding viewDataBinding35 = this.l0;
            viewDataBinding35.getClass();
            ((FragmentBudsDetailsBinding) viewDataBinding35).E.J.setSwitchTint(iA);
            int i7 = 9;
            int i8 = 6;
            int i9 = 4;
            if (y0().f(z0(), BudsFeature.DUAL_CONNECTION, null)) {
                B0().e0.e(A(), new BudsDetailFragment$sam$androidx_lifecycle_Observer$0(new z2(this, i8)));
                B0().v0.e(A(), new BudsDetailFragment$sam$androidx_lifecycle_Observer$0(new z2(this, i2)));
                B0().z0.e(A(), new BudsDetailFragment$sam$androidx_lifecycle_Observer$0(new z2(this, i7)));
                ViewDataBinding viewDataBinding36 = this.l0;
                viewDataBinding36.getClass();
                ((FragmentBudsDetailsBinding) viewDataBinding36).E.K.setOnClickListener(new e(this, i9));
                ViewDataBinding viewDataBinding37 = this.l0;
                viewDataBinding37.getClass();
                ((FragmentBudsDetailsBinding) viewDataBinding37).E.L.setOnClickListener(new a3(this, c == true ? 1 : 0));
            } else {
                ViewDataBinding viewDataBinding38 = this.l0;
                viewDataBinding38.getClass();
                ((FragmentBudsDetailsBinding) viewDataBinding38).E.L.setVisibility(8);
            }
            L0();
            D0();
            ViewDataBinding viewDataBinding39 = this.l0;
            viewDataBinding39.getClass();
            ((FragmentBudsDetailsBinding) viewDataBinding39).E.J.setOnClickListener(new a3(this, i7));
            Log.d(str, "setupEarCanalTest: ");
            ViewDataBinding viewDataBinding40 = this.l0;
            viewDataBinding40.getClass();
            ((FragmentBudsDetailsBinding) viewDataBinding40).z.z.setVisibility(y0().f(z0(), BudsFeature.ADAPTIVE_HEARING, null) ? 0 : 8);
            B0().y.e(A(), new BudsDetailFragment$sam$androidx_lifecycle_Observer$0(new z2(this, 3)));
            B0().z.e(A(), new BudsDetailFragment$sam$androidx_lifecycle_Observer$0(new z2(this, i9)));
            int i10 = 5;
            B0().x.e(A(), new BudsDetailFragment$sam$androidx_lifecycle_Observer$0(new z2(this, i10)));
            ViewDataBinding viewDataBinding41 = this.l0;
            viewDataBinding41.getClass();
            ((FragmentBudsDetailsBinding) viewDataBinding41).z.z.setOnClickListener(new a3(this, i));
            String strZ0 = z0();
            MotoBudsModel.Companion companion2 = MotoBudsModel.i;
            if (strZ0.equals("XT2645-1")) {
                Log.d(str, "setupViolinFeatures: ");
                int iA2 = BudsAccentColorManager.a(z0(), (String) B0().p1.g, (w().getConfiguration().uiMode & 48) == 32);
                ViewDataBinding viewDataBinding42 = this.l0;
                viewDataBinding42.getClass();
                MaterialSwitch materialSwitch = ((FragmentBudsDetailsBinding) viewDataBinding42).z.N;
                materialSwitch.getClass();
                E0(materialSwitch, iA2);
                ViewDataBinding viewDataBinding43 = this.l0;
                viewDataBinding43.getClass();
                MaterialSwitch materialSwitch2 = ((FragmentBudsDetailsBinding) viewDataBinding43).z.M;
                materialSwitch2.getClass();
                E0(materialSwitch2, iA2);
                B0().H0.e(A(), new BudsDetailFragment$sam$androidx_lifecycle_Observer$0(new z2(this, 16)));
                ViewDataBinding viewDataBinding44 = this.l0;
                viewDataBinding44.getClass();
                ((FragmentBudsDetailsBinding) viewDataBinding44).z.E.setOnClickListener(new a3(this, 3));
                ViewDataBinding viewDataBinding45 = this.l0;
                viewDataBinding45.getClass();
                ((FragmentBudsDetailsBinding) viewDataBinding45).z.L.setOnClickListener(new a3(this, i9));
                B0().I0.e(A(), new BudsDetailFragment$sam$androidx_lifecycle_Observer$0(new z2(this, 17)));
                ViewDataBinding viewDataBinding46 = this.l0;
                viewDataBinding46.getClass();
                ((FragmentBudsDetailsBinding) viewDataBinding46).z.K.setOnClickListener(new a3(this, i10));
                B0().J0.e(A(), new BudsDetailFragment$sam$androidx_lifecycle_Observer$0(new z2(this, 18)));
                ViewDataBinding viewDataBinding47 = this.l0;
                viewDataBinding47.getClass();
                ((FragmentBudsDetailsBinding) viewDataBinding47).E.I.setOnClickListener(new a3(this, i8));
                B0().K0.e(A(), new BudsDetailFragment$sam$androidx_lifecycle_Observer$0(new z2(this, 19)));
                ViewDataBinding viewDataBinding48 = this.l0;
                viewDataBinding48.getClass();
                ((FragmentBudsDetailsBinding) viewDataBinding48).E.G.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.motorola.motobuds.ui.fragment.BudsDetailFragment$setupViolinFeatures$9
                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public final void onProgressChanged(SeekBar seekBar, int i11, boolean z4) {
                        String str3 = BudsDetailFragment.Q0;
                        BudsDetailFragment budsDetailFragment = this.a;
                        budsDetailFragment.B0();
                        String str4 = BudsDetailedInfoViewModel.D1;
                        int iC = RangesKt.c(i11, 0, 14) + 6;
                        ViewDataBinding viewDataBinding49 = budsDetailFragment.l0;
                        viewDataBinding49.getClass();
                        TextView textView = ((FragmentBudsDetailsBinding) viewDataBinding49).E.M;
                        Integer numValueOf = Integer.valueOf(iC);
                        TimeUnit timeUnit = MeasureUnit.SECOND;
                        timeUnit.getClass();
                        textView.setText(Utils.c(numValueOf, timeUnit));
                        if (z4) {
                            BudsDetailedInfoViewModel budsDetailedInfoViewModelB0 = budsDetailFragment.B0();
                            Log.d(BudsDetailedInfoViewModel.D1, "onOwnVoiceProgressChanged: " + i11 + " (fromUser: true)");
                            budsDetailedInfoViewModelB0.K0.i(Integer.valueOf(i11));
                            int iC2 = RangesKt.c(i11, 0, 14) + 6;
                            DeviceClientImpl deviceClientImplE = budsDetailedInfoViewModelB0.E();
                            String address = budsDetailedInfoViewModelB0.B().getAddress();
                            address.getClass();
                            ConversationAwarenessConfig conversationAwarenessConfigO = deviceClientImplE.o(address);
                            if (conversationAwarenessConfigO != null) {
                                conversationAwarenessConfigO.d = iC2;
                                conversationAwarenessConfigO.c = Intrinsics.a(budsDetailedInfoViewModelB0.J0.d(), Boolean.TRUE) ? 1 : 0;
                                DeviceClientImpl deviceClientImplE2 = budsDetailedInfoViewModelB0.E();
                                String address2 = budsDetailedInfoViewModelB0.B().getAddress();
                                address2.getClass();
                                deviceClientImplE2.C(address2, conversationAwarenessConfigO);
                            }
                        }
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public final void onStartTrackingTouch(SeekBar seekBar) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public final void onStopTrackingTouch(SeekBar seekBar) {
                    }
                });
            }
            boolean zF = y0().f(z0(), BudsFeature.CASE_RECORDING, null);
            Log.i(str, "isCaseRecordingSupported: " + zF);
            if (zF) {
                ViewDataBinding viewDataBinding49 = this.l0;
                viewDataBinding49.getClass();
                ((FragmentBudsDetailsBinding) viewDataBinding49).E.H.setVisibility(0);
                B0().y0.e(A(), new BudsDetailFragment$sam$androidx_lifecycle_Observer$0(new z2(this, 10)));
                ViewDataBinding viewDataBinding50 = this.l0;
                viewDataBinding50.getClass();
                ((FragmentBudsDetailsBinding) viewDataBinding50).E.H.setOnClickListener(new a3(this, 2));
            }
        }
        K0(u0());
        if (z) {
            String address = B0().B().getAddress();
            MotoBudsPreferencesManager motoBudsPreferencesManagerA0 = A0();
            address.getClass();
            boolean zJ = motoBudsPreferencesManagerA0.j(address);
            if (A0().m(address) || zJ) {
                G0(address, zJ);
                return;
            }
            LifecycleOwner lifecycleOwnerA = A();
            lifecycleOwnerA.getClass();
            BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA), null, null, new BudsDetailFragment$setUIEnabled$2(this, null), 3);
        }
    }

    public final void G0(String str, boolean z) {
        Set<String> stringSet = A0().f().getStringSet("qira_oobe_dismissed", null);
        if (!(stringSet != null ? stringSet.contains(str) : false) && !this.r0) {
            String str2 = QuantumUtils.a;
            if (QuantumUtils.e(d0(), z0()) && QuantumUtils.d(d0())) {
                d0();
                if (!(A0().f().getBoolean("qira_oobe_setup_completed", false))) {
                    this.r0 = true;
                    Log.d(Q0, "Triggering Qira OOBE immediately");
                    ActionOnlyNavDirections actionOnlyNavDirections = new ActionOnlyNavDirections(R.id.action_fragment_buds_details_to_fragment_oob_qira);
                    Set set = Utils.a;
                    Utils.D(FragmentKt.a(this), actionOnlyNavDirections);
                    return;
                }
            }
        }
        if (!this.B0 && !z) {
            this.B0 = true;
            int i = TransparentActivity.d0;
            Context contextD0 = d0();
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_GESTURE_TYPE", "tap");
            bundle.putString("macAddress", B0().B().getAddress());
            bundle.putString("EXTRA_MODEL_ID", (String) B0().n1.g);
            l0(TransparentActivity.Companion.a(contextD0, "SHEET_TYPE_TUTORIAL", bundle));
            return;
        }
        if (!A0().m(str)) {
            A0().s(str);
        }
        long j = A0().f().getLong("timestamp_smart_connect", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        if (this.C0 || A0().f().getBoolean("smart_connect_download_banner", false)) {
            return;
        }
        if (A0().f().getInt("app_launch_count", 0) >= 3 || (j != 0 && jCurrentTimeMillis >= T0)) {
            this.C0 = true;
            int i2 = TransparentActivity.d0;
            l0(TransparentActivity.Companion.a(d0(), "SHEET_TYPE_SMART_CONNECT", null));
        }
    }

    public final void H0(boolean z) {
        Log.d(Q0, "CaseRecordingButton: Toggling Case Recording. isChecked=" + z);
        B0().L(z);
    }

    public final void I0(boolean z) {
        Set set = Utils.a;
        boolean zS = Utils.s(d0());
        e3.A("CaseRecordingButton: Checking IoT Service Permission. granted=", Q0, zS);
        if (zS) {
            H0(z);
            return;
        }
        FragmentActivity fragmentActivityE = e();
        BudsDetailedInfoActivity budsDetailedInfoActivity = fragmentActivityE instanceof BudsDetailedInfoActivity ? (BudsDetailedInfoActivity) fragmentActivityE : null;
        if (budsDetailedInfoActivity != null) {
            budsDetailedInfoActivity.Y();
        }
        LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImplA = LifecycleOwnerKt.a(this);
        DefaultScheduler defaultScheduler = Dispatchers.a;
        BuildersKt.c(lifecycleCoroutineScopeImplA, MainDispatcherLoader.a, null, new BudsDetailFragment$toggleCaseRecordingWithPermissionCheck$1(this, z, null), 2);
    }

    public final void J0() {
        ContentResolver contentResolver;
        Context applicationContext;
        BudsDetailFragment$registerCrystalTalkObserver$observer$1 budsDetailFragment$registerCrystalTalkObserver$observer$1 = this.L0;
        if (budsDetailFragment$registerCrystalTalkObserver$observer$1 != null) {
            try {
                Context contextS = s();
                if (contextS == null || (applicationContext = contextS.getApplicationContext()) == null || (contentResolver = applicationContext.getContentResolver()) == null) {
                    Context contextS2 = s();
                    contentResolver = contextS2 != null ? contextS2.getContentResolver() : null;
                }
                if (contentResolver != null) {
                    contentResolver.unregisterContentObserver(budsDetailFragment$registerCrystalTalkObserver$observer$1);
                }
            } catch (Exception e) {
                Log.e(Q0, "Failed to unregister CrystalTalk ContentObserver", e);
            }
            this.L0 = null;
        }
    }

    public final void K0(boolean z) {
        FragmentBudsDetailsBinding fragmentBudsDetailsBinding = (FragmentBudsDetailsBinding) this.l0;
        if (fragmentBudsDetailsBinding == null) {
            return;
        }
        DotsIndicator dotsIndicator = fragmentBudsDetailsBinding.A;
        ViewPager2 viewPager2 = fragmentBudsDetailsBinding.B;
        boolean zI = y0().i(String.valueOf(B0().n1.g));
        MotoBudsPreferencesManager motoBudsPreferencesManagerA0 = A0();
        String str = x0().a;
        Set<String> stringSet = motoBudsPreferencesManagerA0.f().getStringSet("live_translation_card_dismissed", null);
        int i = 0;
        boolean z2 = zI && !(stringSet != null ? stringSet.contains(str) : false);
        MotoBudsPreferencesManager motoBudsPreferencesManagerA1 = A0();
        String str2 = x0().a;
        Set<String> stringSet2 = motoBudsPreferencesManagerA1.f().getStringSet("cdm_permission_banner_dismissed", null);
        boolean zContains = stringSet2 != null ? stringSet2.contains(str2) : false;
        MotoBudsPreferencesManager motoBudsPreferencesManagerA2 = A0();
        String str3 = x0().a;
        Set<String> stringSet3 = motoBudsPreferencesManagerA2.f().getStringSet("gesture_note_banner_dismissed", null);
        boolean zContains2 = stringSet3 != null ? stringSet3.contains(str3) : false;
        boolean z3 = (z || zContains || !y0().f(z0(), BudsFeature.AI, null)) ? false : true;
        ArrayList arrayList = new ArrayList();
        if (B0().R0 && Intrinsics.a(fragmentBudsDetailsBinding.J, Boolean.TRUE) && !B0().T0 && !this.I0) {
            arrayList.add(BannerType.f);
        }
        if (!B0().J() && !zContains2) {
            arrayList.add(BannerType.g);
        }
        if (z3) {
            arrayList.add(BannerType.h);
        }
        if (z2) {
            arrayList.add(BannerType.i);
        }
        boolean zIsEmpty = arrayList.isEmpty();
        ConstraintLayout constraintLayout = fragmentBudsDetailsBinding.G;
        if (zIsEmpty) {
            constraintLayout.setVisibility(8);
            return;
        }
        constraintLayout.setVisibility(0);
        viewPager2.setAdapter(new BannerAdapter(arrayList, z2));
        dotsIndicator.b(viewPager2);
        dotsIndicator.setVisibility(arrayList.size() > 1 ? 0 : 8);
        viewPager2.b(new ViewPager2.OnPageChangeCallback() { // from class: com.motorola.motobuds.ui.fragment.BudsDetailFragment$updateBannersBasedOnCdm$1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void c(final int i2) {
                ViewTreeObserver viewTreeObserver;
                final BudsDetailFragment budsDetailFragment = this.a;
                FragmentBudsDetailsBinding fragmentBudsDetailsBinding2 = (FragmentBudsDetailsBinding) budsDetailFragment.l0;
                if (fragmentBudsDetailsBinding2 == null) {
                    return;
                }
                ViewPager2 viewPager3 = fragmentBudsDetailsBinding2.B;
                View childAt = viewPager3.getChildAt(0);
                final RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
                final RecyclerView.LayoutManager layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
                View viewQ = layoutManager != null ? layoutManager.q(i2) : null;
                if (viewQ != null) {
                    String str4 = BudsDetailFragment.Q0;
                    viewQ.post(new y1(viewPager3, viewQ, 1));
                } else {
                    if (recyclerView == null || (viewTreeObserver = recyclerView.getViewTreeObserver()) == null) {
                        return;
                    }
                    viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.motorola.motobuds.ui.fragment.BudsDetailFragment$updateBannersBasedOnCdm$1$onPageSelected$1
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() {
                            BudsDetailFragment budsDetailFragment2 = budsDetailFragment;
                            if (((FragmentBudsDetailsBinding) budsDetailFragment2.l0) == null) {
                                return;
                            }
                            recyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                            FragmentBudsDetailsBinding fragmentBudsDetailsBinding3 = (FragmentBudsDetailsBinding) budsDetailFragment2.l0;
                            if (fragmentBudsDetailsBinding3 == null) {
                                return;
                            }
                            RecyclerView.LayoutManager layoutManager2 = layoutManager;
                            View viewQ2 = layoutManager2 != null ? layoutManager2.q(i2) : null;
                            if (viewQ2 != null) {
                                ViewPager2 viewPager4 = fragmentBudsDetailsBinding3.B;
                                viewPager4.getClass();
                                String str5 = BudsDetailFragment.Q0;
                                viewQ2.post(new y1(viewPager4, viewQ2, 1));
                            }
                        }
                    });
                }
            }
        });
        viewPager2.post(new b3(this, i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        this.l0 = DataBindingUtil.b(layoutInflater, R.layout.fragment_buds_details, viewGroup, false, null);
        F0(false);
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentBudsDetailsBinding) viewDataBinding).F.setOnClickListener(new c3(0));
        o0().u.i(Boolean.FALSE);
        C0(false);
        o0().g.e(A(), new BudsDetailFragment$sam$androidx_lifecycle_Observer$0(new z2(this, 0 == true ? 1 : 0)));
        o0().i.e(A(), new BudsDetailFragment$sam$androidx_lifecycle_Observer$0(new z2(this, 1)));
        B0().I.e(A(), new BudsDetailFragment$sam$androidx_lifecycle_Observer$0(new d(this, 0)));
        B0().f0.e(A(), new BudsDetailFragment$sam$androidx_lifecycle_Observer$0(new d(this, 1)));
        B0().t0.e(A(), new BudsDetailFragment$sam$androidx_lifecycle_Observer$0(new z2(this, 2)));
        MotoBudsPreferencesManager motoBudsPreferencesManagerA0 = A0();
        motoBudsPreferencesManagerA0.f().edit().putInt("app_launch_count", motoBudsPreferencesManagerA0.f().getInt("app_launch_count", 0) + 1).apply();
        this.F0 = d0().getPackageManager().getPackageInfo(d0().getPackageName(), 0);
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        ((FragmentBudsDetailsBinding) viewDataBinding2).z(B0());
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        ((FragmentBudsDetailsBinding) viewDataBinding3).C.B.A.setSelected(true);
        ViewDataBinding viewDataBinding4 = this.l0;
        viewDataBinding4.getClass();
        ((FragmentBudsDetailsBinding) viewDataBinding4).C.B.G.setOnClickListener(new a3(this, 10));
        A0().p();
        ViewDataBinding viewDataBinding5 = this.l0;
        viewDataBinding5.getClass();
        ((FragmentBudsDetailsBinding) viewDataBinding5).w(A());
        o0().t(true);
        ViewDataBinding viewDataBinding6 = this.l0;
        viewDataBinding6.getClass();
        ((FragmentBudsDetailsBinding) viewDataBinding6).E.z.setOnClickListener(new a3(this, 11));
        ViewDataBinding viewDataBinding7 = this.l0;
        viewDataBinding7.getClass();
        ((FragmentBudsDetailsBinding) viewDataBinding7).E.B.setOnClickListener(new a3(this, 12));
        d0().bindService(new Intent(d0(), (Class<?>) AmbientSoundService.class), this.O0, 1);
        B0().t1.e(A(), new BudsDetailFragment$sam$androidx_lifecycle_Observer$0(new z2(this, 22)));
        B0().l1.e(A(), new BudsDetailFragment$sam$androidx_lifecycle_Observer$0(new z2(this, 23)));
        ViewDataBinding viewDataBinding8 = this.l0;
        viewDataBinding8.getClass();
        ((FragmentBudsDetailsBinding) viewDataBinding8).z.B.setVisibility(y0().f(z0(), BudsFeature.ACTIVE_NOISE_CANCELLATION, null) ? 0 : 8);
        ViewDataBinding viewDataBinding9 = this.l0;
        viewDataBinding9.getClass();
        ((FragmentBudsDetailsBinding) viewDataBinding9).E.A.setVisibility(y0().f(z0(), BudsFeature.AMBIENT_SOUND, null) ? 0 : 8);
        ViewDataBinding viewDataBinding10 = this.l0;
        viewDataBinding10.getClass();
        AppCompatImageView appCompatImageView = ((FragmentBudsDetailsBinding) viewDataBinding10).C.B.Q;
        BudsFeatureManager budsFeatureManagerY0 = y0();
        String str = (String) B0().n1.g;
        if (str == null) {
            str = "";
        }
        appCompatImageView.setVisibility(budsFeatureManagerY0.k(str) ? 0 : 8);
        K0(this.H0 || u0());
        String address = B0().B().getAddress();
        MotoBudsPreferencesManager motoBudsPreferencesManagerA1 = A0();
        address.getClass();
        boolean zJ = motoBudsPreferencesManagerA1.j(address);
        LifecycleOwner lifecycleOwnerA = A();
        lifecycleOwnerA.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA), null, null, new BudsDetailFragment$setupBanners$1(this, address, zJ, null), 3);
        ViewDataBinding viewDataBinding11 = this.l0;
        viewDataBinding11.getClass();
        View view = ((FragmentBudsDetailsBinding) viewDataBinding11).j;
        view.getClass();
        return view;
    }

    public final void L0() {
        if (this.l0 == null || !D()) {
            return;
        }
        A0().p();
        boolean zA = A0().a(x0().a);
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentBudsDetailsBinding) viewDataBinding).E.J.setChecked(zA);
    }

    @Override // androidx.fragment.app.Fragment
    public final void M() {
        this.M = true;
        this.s0.removeCallbacksAndMessages(null);
    }

    public final void M0(FirmwareUpgradeData firmwareUpgradeData, boolean z) {
        Log.d(Q0, "updateFirmwareUI: data: " + firmwareUpgradeData + ", available: " + z);
        ViewDataBinding viewDataBinding = this.l0;
        if (viewDataBinding != null) {
            FragmentBudsDetailsBinding fragmentBudsDetailsBinding = (FragmentBudsDetailsBinding) viewDataBinding;
            viewDataBinding.getClass();
            fragmentBudsDetailsBinding.A(Boolean.valueOf(Intrinsics.a(((FragmentBudsDetailsBinding) viewDataBinding).J, Boolean.TRUE) && z && !B0().T0));
        }
        BudsDetailedInfoViewModel budsDetailedInfoViewModelB0 = B0();
        budsDetailedInfoViewModelB0.r0.i(firmwareUpgradeData != null ? firmwareUpgradeData.a : null);
        budsDetailedInfoViewModelB0.R0 = z;
        boolean z2 = firmwareUpgradeData != null ? firmwareUpgradeData.f : false;
        if (z && z2 && D()) {
            FragmentKt.a(this).c(R.id.fragment_forceOta, BundleKt.a(new Pair("macAddress", x0().a)), null);
        }
        K0(u0());
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseFragment, com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void N() {
        EarCanalTestDialog earCanalTestDialog;
        this.J0 = false;
        J0();
        FirmwareController firmwareController = this.w0;
        if (firmwareController == null) {
            Intrinsics.f("mFirmwareController");
            throw null;
        }
        firmwareController.q(this.P0);
        super.N();
        AdaptiveAlertDialog adaptiveAlertDialog = this.A0;
        if (adaptiveAlertDialog != null) {
            adaptiveAlertDialog.a();
        }
        AdaptiveAlertDialog adaptiveAlertDialog2 = this.A0;
        if (adaptiveAlertDialog2 != null) {
            adaptiveAlertDialog2.b();
        }
        this.A0 = null;
        EarCanalTestDialog earCanalTestDialog2 = this.z0;
        if (earCanalTestDialog2 != null && earCanalTestDialog2.D() && (earCanalTestDialog = this.z0) != null) {
            earCanalTestDialog.n0();
        }
        this.z0 = null;
        Job job = this.N0;
        if (job != null) {
            ((JobSupport) job).i(null);
        }
        this.N0 = null;
        if (this.M0) {
            d0().unbindService(this.O0);
            this.M0 = false;
        }
    }

    public final void N0(ConnectionState connectionState) {
        String string;
        Log.d(Q0, "updateState: newState: " + connectionState);
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        AutoScaleTextView autoScaleTextView = ((FragmentBudsDetailsBinding) viewDataBinding).C.z;
        int iOrdinal = connectionState.ordinal();
        if (iOrdinal == 0) {
            string = w().getString(R.string.connected);
        } else if (iOrdinal == 1) {
            string = w().getString(R.string.connecting);
        } else if (iOrdinal == 2) {
            string = w().getString(R.string.disconnecting);
        } else {
            if (iOrdinal != 3) {
                y5.d();
                return;
            }
            string = w().getString(R.string.disconnected);
        }
        autoScaleTextView.setText(string);
        this.G0 = connectionState;
    }

    @Override // androidx.fragment.app.Fragment
    public final void S() {
        this.M = true;
        Log.d(Q0, "onPause");
        BudsActivityViewModel.DialogType dialogType = (BudsActivityViewModel.DialogType) o0().z.d();
        if (dialogType == BudsActivityViewModel.DialogType.h || dialogType == BudsActivityViewModel.DialogType.g || this.J0) {
            return;
        }
        MutableStateFlow mutableStateFlow = ParkerPostureRepository.a;
        ParkerPostureRepository.c(false);
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        Log.d(Q0, "onResume");
        this.J0 = false;
        L0();
        FragmentActivity fragmentActivityE = e();
        BudsDetailedInfoActivity budsDetailedInfoActivity = fragmentActivityE instanceof BudsDetailedInfoActivity ? (BudsDetailedInfoActivity) fragmentActivityE : null;
        if (budsDetailedInfoActivity != null) {
            budsDetailedInfoActivity.N();
        }
        MutableStateFlow mutableStateFlow = ParkerPostureRepository.a;
        ParkerPostureRepository.c(true);
        K0(u0());
        LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImplA = LifecycleOwnerKt.a(this);
        DefaultScheduler defaultScheduler = Dispatchers.a;
        BuildersKt.c(lifecycleCoroutineScopeImplA, DefaultIoScheduler.h, null, new BudsDetailFragment$onResume$1(this, null), 2);
        String address = B0().B().getAddress();
        MetricsManager metricsManagerA = BudsCore.Companion.a().a();
        address.getClass();
        metricsManagerA.m(address, Attributes.T0, "BudsDetail");
        boolean z = Logger.a;
        String strA = Logger.Companion.a();
        String name = B0().B().getName();
        Object objD = B0().g0.d();
        PackageInfo packageInfo = this.F0;
        Log.i(strA, "Bud name: " + name + " Firmware version: " + objD + " App Version: " + (packageInfo != null ? packageInfo.versionName : null));
    }

    @Override // androidx.fragment.app.Fragment
    public final void V() {
        this.M = true;
        D0();
    }

    @Override // androidx.fragment.app.Fragment
    public final void W() {
        this.M = true;
        J0();
        Log.d(Q0, "onStop- Dismiss the dialog");
        EarCanalTestDialog earCanalTestDialog = this.z0;
        if (earCanalTestDialog == null || !earCanalTestDialog.D()) {
            return;
        }
        B0().V(4);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b3  */
    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        boolean zB;
        boolean zY;
        StateFlow stateFlow;
        WindowStateManager.WindowState windowState;
        view.getClass();
        super.X(view, bundle);
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        Resources resourcesW = w();
        FragmentActivity fragmentActivityE = e();
        budsActivityViewModelO0.p(resourcesW.getColor(android.R.color.transparent, fragmentActivityE != null ? fragmentActivityE.getTheme() : null));
        o0().r(false);
        Set set = Utils.a;
        boolean zV = Utils.v(d0());
        boolean zA = DisplayUtil.a(d0());
        boolean z = true;
        boolean z2 = zV || zA;
        int i = w().getConfiguration().orientation;
        try {
            FragmentActivity fragmentActivityB0 = b0();
            EmbeddingBackend.a.getClass();
            zB = EmbeddingBackend.Companion.a(fragmentActivityB0).b(b0());
        } catch (Exception unused) {
            zB = false;
        }
        Set set2 = Utils.a;
        try {
            zY = Utils.y(b0());
        } catch (Exception unused2) {
            zY = false;
        }
        FragmentActivity fragmentActivityE2 = e();
        BaseActivity baseActivity = fragmentActivityE2 instanceof BaseActivity ? (BaseActivity) fragmentActivityE2 : null;
        if (baseActivity == null || (stateFlow = baseActivity.H().h) == null || (windowState = (WindowStateManager.WindowState) stateFlow.getValue()) == null || !windowState.o) {
            if (zA) {
                Set set3 = Utils.a;
                if (!DisplayUtil.b(d0())) {
                    MutableStateFlow mutableStateFlow = ParkerPostureRepository.a;
                    if (!ParkerPostureRepository.b().b()) {
                        z = false;
                    }
                }
            } else {
                MutableStateFlow mutableStateFlow2 = ParkerPostureRepository.a;
                if (!ParkerPostureRepository.b().b()) {
                    z = false;
                }
            }
        }
        if (z2) {
            if (zY || zB) {
                o0().q(0);
            }
            int dimensionPixelSize = (!z || zY || zB) ? w().getDimensionPixelSize(R.dimen.buds_detail_content_horizontal_margin) : w().getDimensionPixelSize(R.dimen.margin_64dp);
            ViewDataBinding viewDataBinding = this.l0;
            viewDataBinding.getClass();
            ViewGroup.LayoutParams layoutParams = ((FragmentBudsDetailsBinding) viewDataBinding).C.j.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(dimensionPixelSize);
                marginLayoutParams.setMarginEnd(dimensionPixelSize);
                ViewDataBinding viewDataBinding2 = this.l0;
                viewDataBinding2.getClass();
                ((FragmentBudsDetailsBinding) viewDataBinding2).C.j.setLayoutParams(marginLayoutParams);
            }
            ViewDataBinding viewDataBinding3 = this.l0;
            viewDataBinding3.getClass();
            ViewGroup.LayoutParams layoutParams2 = ((FragmentBudsDetailsBinding) viewDataBinding3).G.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.setMarginStart(dimensionPixelSize);
                marginLayoutParams2.setMarginEnd(dimensionPixelSize);
                ViewDataBinding viewDataBinding4 = this.l0;
                viewDataBinding4.getClass();
                ((FragmentBudsDetailsBinding) viewDataBinding4).G.setLayoutParams(marginLayoutParams2);
            }
            ViewDataBinding viewDataBinding5 = this.l0;
            viewDataBinding5.getClass();
            ViewGroup.LayoutParams layoutParams3 = ((FragmentBudsDetailsBinding) viewDataBinding5).z.j.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            if (marginLayoutParams3 != null) {
                marginLayoutParams3.setMarginStart(dimensionPixelSize);
                marginLayoutParams3.setMarginEnd(dimensionPixelSize);
                ViewDataBinding viewDataBinding6 = this.l0;
                viewDataBinding6.getClass();
                ((FragmentBudsDetailsBinding) viewDataBinding6).z.j.setLayoutParams(marginLayoutParams3);
            }
            ViewDataBinding viewDataBinding7 = this.l0;
            viewDataBinding7.getClass();
            ViewGroup.LayoutParams layoutParams4 = ((FragmentBudsDetailsBinding) viewDataBinding7).I.j.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
            if (marginLayoutParams4 != null) {
                marginLayoutParams4.setMarginStart(dimensionPixelSize);
                marginLayoutParams4.setMarginEnd(dimensionPixelSize);
                ViewDataBinding viewDataBinding8 = this.l0;
                viewDataBinding8.getClass();
                ((FragmentBudsDetailsBinding) viewDataBinding8).I.j.setLayoutParams(marginLayoutParams4);
            }
            ViewDataBinding viewDataBinding9 = this.l0;
            viewDataBinding9.getClass();
            ViewGroup.LayoutParams layoutParams5 = ((FragmentBudsDetailsBinding) viewDataBinding9).E.j.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
            if (marginLayoutParams5 != null) {
                marginLayoutParams5.setMarginStart(dimensionPixelSize);
                marginLayoutParams5.setMarginEnd(dimensionPixelSize);
                ViewDataBinding viewDataBinding10 = this.l0;
                viewDataBinding10.getClass();
                ((FragmentBudsDetailsBinding) viewDataBinding10).E.j.setLayoutParams(marginLayoutParams5);
            }
        } else {
            ViewDataBinding viewDataBinding11 = this.l0;
            viewDataBinding11.getClass();
            if (Intrinsics.a(((FragmentBudsDetailsBinding) viewDataBinding11).J, Boolean.TRUE)) {
                o0().q(R.attr.colorOnPrimary);
            } else {
                o0().q(0);
            }
        }
        FragmentActivity fragmentActivityE3 = e();
        BudsDetailedInfoActivity budsDetailedInfoActivity = fragmentActivityE3 instanceof BudsDetailedInfoActivity ? (BudsDetailedInfoActivity) fragmentActivityE3 : null;
        if (budsDetailedInfoActivity != null) {
            budsDetailedInfoActivity.N();
        }
        Log.d(Q0, "triggerManualDeviceAppearanceEvent: address : ".concat(x0().a));
        LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImplA = LifecycleOwnerKt.a(this);
        DefaultScheduler defaultScheduler = Dispatchers.a;
        BuildersKt.c(lifecycleCoroutineScopeImplA, DefaultIoScheduler.h, null, new BudsDetailFragment$triggerManualDeviceAppearanceEvent$1(this, null), 2);
        B0().o1.e(A(), new BudsDetailFragment$sam$androidx_lifecycle_Observer$0(new z2(this, 7)));
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment
    public final void r0(BudsActivityViewModel.DialogType dialogType) {
        Pair pair;
        dialogType.getClass();
        int iOrdinal = dialogType.ordinal();
        int i = 0;
        int i2 = 1;
        int i3 = 5;
        if (iOrdinal != 5) {
            if (iOrdinal == 6 && this.k0 == null) {
                AdaptiveAlertDialog.Builder builder = new AdaptiveAlertDialog.Builder(d0());
                String strX = x(R.string.title_case_recording_enable_dialog);
                strX.getClass();
                builder.b = strX;
                String strX2 = x(R.string.desc_case_recording_enable_dialog);
                strX2.getClass();
                builder.c = strX2;
                builder.d = true;
                String strX3 = x(R.string.continue_text);
                strX3.getClass();
                y2 y2Var = new y2(this, 3);
                builder.g = strX3;
                builder.k = y2Var;
                String strX4 = x(R.string.cancel_title);
                strX4.getClass();
                y2 y2Var2 = new y2(this, 4);
                builder.h = strX4;
                builder.l = y2Var2;
                builder.i = false;
                builder.m = new y2(this, i3);
                this.k0 = builder.a();
                return;
            }
            return;
        }
        if (this.k0 != null) {
            return;
        }
        boolean z = B0().G() == 15;
        boolean zA = Intrinsics.a(B0().y0.d(), Boolean.TRUE);
        String str = QuantumUtils.a;
        GestureRepositoryImpl gestureRepositoryImpl = this.y0;
        if (gestureRepositoryImpl == null) {
            Intrinsics.f("gestureRepository");
            throw null;
        }
        String strX5 = x(QuantumUtils.a(gestureRepositoryImpl));
        strX5.getClass();
        if (z && zA) {
            pair = new Pair(y(R.string.title_dual_conn_enable_with_moto_ai_case_recording_enabled_dialog, strX5), y(R.string.desc_dual_conn_enable_with_moto_ai_case_recording_enabled_dialog, strX5));
        } else if (z) {
            pair = new Pair(y(R.string.title_dual_conn_enable_with_moto_ai_enabled_dialog, strX5), y(R.string.desc_dual_conn_enable_with_moto_ai_enabled_dialog, strX5));
        } else {
            pair = zA ? new Pair(x(R.string.title_dual_conn_enable_with_case_recording_enabled_dialog), x(R.string.desc_dual_conn_enable_with_case_recording_enabled_dialog)) : new Pair(x(R.string.title_dual_conn_enable_with_case_recording_enabled_dialog), x(R.string.desc_dual_conn_enable_with_case_recording_enabled_dialog));
        }
        Object obj = pair.f;
        obj.getClass();
        Object obj2 = pair.g;
        obj2.getClass();
        AdaptiveAlertDialog.Builder builder2 = new AdaptiveAlertDialog.Builder(d0());
        builder2.b = (String) obj;
        builder2.c = (String) obj2;
        builder2.d = true;
        String strX6 = x(R.string.continue_text);
        strX6.getClass();
        y2 y2Var3 = new y2(this, i);
        builder2.g = strX6;
        builder2.k = y2Var3;
        String strX7 = x(R.string.cancel_title);
        strX7.getClass();
        y2 y2Var4 = new y2(this, i2);
        builder2.h = strX7;
        builder2.l = y2Var4;
        builder2.i = false;
        builder2.m = new y2(this, 2);
        this.k0 = builder2.a();
    }

    public final boolean u0() {
        Set set = Utils.a;
        return Utils.k(d0(), x0().a);
    }

    public final void v0(int i) {
        String str = Q0;
        e3.y("EarCanalTest. doNegativeClick: ", i, str);
        if (i == 1) {
            Log.d(str, "EarCanalTest. Scheme present. Start fresh test");
            A0().D(false);
            if (Intrinsics.a(B0().h0.d(), Boolean.FALSE)) {
                this.z0 = EarCanalTestDialog.Companion.a(8);
            } else if (new DeviceStateTracker(d0()).a()) {
                this.z0 = EarCanalTestDialog.Companion.a(10);
            } else if (new DeviceStateTracker(d0()).b()) {
                this.z0 = EarCanalTestDialog.Companion.a(9);
            } else {
                this.z0 = EarCanalTestDialog.Companion.a(i);
                B0().V(1);
                Integer num = (Integer) B0().y.d();
                if (num != null && num.intValue() == 4) {
                    return;
                }
            }
            EarCanalTestDialog earCanalTestDialog = this.z0;
            if (earCanalTestDialog != null) {
                earCanalTestDialog.n0 = false;
                Dialog dialog = earCanalTestDialog.s0;
                if (dialog != null) {
                    dialog.setCancelable(false);
                }
            }
            EarCanalTestDialog earCanalTestDialog2 = this.z0;
            if (earCanalTestDialog2 != null) {
                earCanalTestDialog2.s0(r(), "EarCanalTestDialog");
            }
        }
    }

    public final void w0(int i) {
        String str = Q0;
        e3.y("EarCanalTest. doPositiveClick: ", i, str);
        if (i == 0) {
            boolean z = Logger.a;
            Log.d(Logger.Companion.a(), "EarCanalTest. Cancel testing when progress");
            B0().V(0);
            return;
        }
        if (i != 1) {
            if (i != 2) {
                return;
            }
            boolean z2 = Logger.a;
            Log.d(Logger.Companion.a(), "EarCanalTest. Scheme already present use it");
            ViewDataBinding viewDataBinding = this.l0;
            viewDataBinding.getClass();
            ((FragmentBudsDetailsBinding) viewDataBinding).z.z.setChecked(true);
            B0().V(2);
            return;
        }
        Log.d(str, "EarCanalTest. Scheme absent. Start test");
        A0().D(false);
        if (Intrinsics.a(B0().h0.d(), Boolean.FALSE)) {
            this.z0 = EarCanalTestDialog.Companion.a(8);
        } else if (new DeviceStateTracker(d0()).a()) {
            this.z0 = EarCanalTestDialog.Companion.a(10);
        } else if (new DeviceStateTracker(d0()).b()) {
            this.z0 = EarCanalTestDialog.Companion.a(9);
        } else {
            this.z0 = EarCanalTestDialog.Companion.a(1);
            B0().V(1);
            Integer num = (Integer) B0().y.d();
            if (num != null && num.intValue() == 4) {
                return;
            }
        }
        EarCanalTestDialog earCanalTestDialog = this.z0;
        if (earCanalTestDialog != null) {
            earCanalTestDialog.n0 = false;
            Dialog dialog = earCanalTestDialog.s0;
            if (dialog != null) {
                dialog.setCancelable(false);
            }
        }
        EarCanalTestDialog earCanalTestDialog2 = this.z0;
        if (earCanalTestDialog2 != null) {
            earCanalTestDialog2.s0(r(), "EarCanalTestDialog");
        }
    }

    public final BudsDetailFragmentArgs x0() {
        return (BudsDetailFragmentArgs) this.E0.getValue();
    }

    public final BudsFeatureManager y0() {
        BudsFeatureManager budsFeatureManager = this.x0;
        if (budsFeatureManager != null) {
            return budsFeatureManager;
        }
        Intrinsics.f("budsFeatureManager");
        throw null;
    }

    public final String z0() {
        String str = (String) B0().n1.g;
        return str == null ? "" : str;
    }
}
