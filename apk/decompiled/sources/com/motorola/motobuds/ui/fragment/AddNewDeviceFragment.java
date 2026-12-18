package com.motorola.motobuds.ui.fragment;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.content.ContextCompat;
import androidx.core.content.IntentCompat;
import androidx.core.view.ViewCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.ActionOnlyNavDirections;
import androidx.navigation.fragment.FragmentKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.button.MaterialButton;
import com.motorola.motobuds.MotoBudsBLEScanner;
import com.motorola.motobuds.R;
import com.motorola.motobuds.cloudcmf.DailyFeatureSyncWorker;
import com.motorola.motobuds.common.DisplayUtil;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.data.BTDeviceDetails;
import com.motorola.motobuds.databinding.FragmentAddNewDeviceBinding;
import com.motorola.motobuds.databinding.LayoutConnectingDeviceProgressBinding;
import com.motorola.motobuds.databinding.LayoutScanDeviceBinding;
import com.motorola.motobuds.databinding.LayoutScanFailBinding;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.interfaces.DevicePairingListener;
import com.motorola.motobuds.layouts.AutoScaleTextView;
import com.motorola.motobuds.layouts.MarqueeMaterialButton;
import com.motorola.motobuds.layouts.MotoBudsImageView;
import com.motorola.motobuds.metrics.BudsStats;
import com.motorola.motobuds.ui.activity.BaseActivity;
import com.motorola.motobuds.ui.activity.TransparentActivity;
import com.motorola.motobuds.ui.activity.TutorialActivity;
import com.motorola.motobuds.ui.fragment.AddNewDeviceFragment;
import com.motorola.motobuds.ui.fragment.PairDevicePageFragment;
import com.motorola.motobuds.ui.window.ParkerPostureRepository;
import com.motorola.motobuds.ui.window.PostureState;
import com.motorola.motobuds.viewmodel.AddNewDeviceViewModel;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.o;
import defpackage.p;
import defpackage.q;
import defpackage.v9;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.Timer;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001\u0007B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/AddNewDeviceFragment;", "Lcom/motorola/motobuds/ui/fragment/BaseFragment;", "Lcom/motorola/motobuds/databinding/FragmentAddNewDeviceBinding;", "Lcom/motorola/motobuds/interfaces/DevicePairingListener;", "Lcom/motorola/motobuds/MotoBudsBLEScanner$BLEScannerCallback;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class AddNewDeviceFragment extends Hilt_AddNewDeviceFragment<FragmentAddNewDeviceBinding> implements DevicePairingListener, MotoBudsBLEScanner.BLEScannerCallback {
    public static final String G0;
    public static final String H0;
    public BudsStats A0;
    public MotoBudsPreferencesManager B0;
    public BudsFeatureManager C0;
    public final ViewModelLazy E0;
    public final AddNewDeviceFragment$pairingNewDeviceReceiver$1 F0;
    public boolean u0;
    public boolean v0;
    public String w0;
    public Timer x0;
    public MotoBudsBLEScanner z0;
    public final BluetoothAdapter r0 = BluetoothAdapter.getDefaultAdapter();
    public final Lazy s0 = LazyKt.b(new o(0, this));
    public final long t0 = 20000;
    public final ArrayList y0 = new ArrayList();
    public final IntentFilter D0 = new IntentFilter("android.bluetooth.device.action.BOND_STATE_CHANGED");

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/AddNewDeviceFragment$Companion;", "", "", "TAG", "Ljava/lang/String;", "SUPPORTED_BUDS_BOTTOM_SHEET", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        boolean z = Logger.a;
        G0 = Logger.Companion.a();
        H0 = "SupportedBudsBottomSheet";
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [com.motorola.motobuds.ui.fragment.AddNewDeviceFragment$pairingNewDeviceReceiver$1] */
    public AddNewDeviceFragment() {
        final AddNewDeviceFragment$special$$inlined$viewModels$default$1 addNewDeviceFragment$special$$inlined$viewModels$default$1 = new AddNewDeviceFragment$special$$inlined$viewModels$default$1(this);
        final Lazy lazyA = LazyKt.a(LazyThreadSafetyMode.g, new Function0<ViewModelStoreOwner>() { // from class: com.motorola.motobuds.ui.fragment.AddNewDeviceFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return (ViewModelStoreOwner) addNewDeviceFragment$special$$inlined$viewModels$default$1.invoke();
            }
        });
        this.E0 = new ViewModelLazy(Reflection.a(AddNewDeviceViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.AddNewDeviceFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ((ViewModelStoreOwner) lazyA.getValue()).n();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.AddNewDeviceFragment$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ViewModelProvider.Factory factoryI;
                ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) lazyA.getValue();
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwner instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwner : null;
                return (hasDefaultViewModelProviderFactory == null || (factoryI = hasDefaultViewModelProviderFactory.i()) == null) ? this.g.i() : factoryI;
            }
        }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.AddNewDeviceFragment$special$$inlined$viewModels$default$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) lazyA.getValue();
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwner instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwner : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.j() : CreationExtras.Empty.b;
            }
        });
        this.F0 = new BroadcastReceiver() { // from class: com.motorola.motobuds.ui.fragment.AddNewDeviceFragment$pairingNewDeviceReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                BluetoothDevice bluetoothDevice = intent != null ? (BluetoothDevice) IntentCompat.a(intent, "android.bluetooth.device.extra.DEVICE", BluetoothDevice.class) : null;
                String str = AddNewDeviceFragment.G0;
                AddNewDeviceFragment addNewDeviceFragment = this.a;
                if (!addNewDeviceFragment.w0()) {
                    Log.e(AddNewDeviceFragment.G0, "Requires Bluetooth Connect permission");
                    return;
                }
                if (Intrinsics.a(bluetoothDevice != null ? bluetoothDevice.getAddress() : null, addNewDeviceFragment.w0)) {
                    Integer numValueOf = bluetoothDevice != null ? Integer.valueOf(bluetoothDevice.getBondState()) : null;
                    if (numValueOf != null && numValueOf.intValue() == 11) {
                        Log.d(AddNewDeviceFragment.G0, "Pairing in progress...");
                        addNewDeviceFragment.o0().j.i("");
                        ViewDataBinding viewDataBinding = addNewDeviceFragment.l0;
                        viewDataBinding.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding).H.setVisibility(8);
                        ViewDataBinding viewDataBinding2 = addNewDeviceFragment.l0;
                        viewDataBinding2.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding2).F.setVisibility(8);
                        ViewDataBinding viewDataBinding3 = addNewDeviceFragment.l0;
                        viewDataBinding3.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding3).C.setVisibility(8);
                        ViewDataBinding viewDataBinding4 = addNewDeviceFragment.l0;
                        viewDataBinding4.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding4).I.setVisibility(8);
                        ViewDataBinding viewDataBinding5 = addNewDeviceFragment.l0;
                        viewDataBinding5.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding5).z.setVisibility(8);
                        ViewDataBinding viewDataBinding6 = addNewDeviceFragment.l0;
                        viewDataBinding6.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding6).B.A.setVisibility(0);
                        return;
                    }
                    if (numValueOf == null || numValueOf.intValue() != 12) {
                        if (numValueOf != null && numValueOf.intValue() == 10) {
                            Log.d(AddNewDeviceFragment.G0, "Pairing failed!");
                            ViewDataBinding viewDataBinding7 = addNewDeviceFragment.l0;
                            viewDataBinding7.getClass();
                            ((FragmentAddNewDeviceBinding) viewDataBinding7).B.A.setVisibility(8);
                            ViewDataBinding viewDataBinding8 = addNewDeviceFragment.l0;
                            viewDataBinding8.getClass();
                            ((FragmentAddNewDeviceBinding) viewDataBinding8).A.B.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    bluetoothDevice.fetchUuidsWithSdp();
                    BudsActivityViewModel budsActivityViewModelO0 = addNewDeviceFragment.o0();
                    String strX = addNewDeviceFragment.x(R.string.pair_your_device_toolbar_txt);
                    strX.getClass();
                    budsActivityViewModelO0.j.i(strX);
                    addNewDeviceFragment.d0().unregisterReceiver(this);
                    MotoBudsBLEScanner motoBudsBLEScanner = addNewDeviceFragment.z0;
                    if (motoBudsBLEScanner == null) {
                        Intrinsics.f("motoBudsBleScanner");
                        throw null;
                    }
                    Log.d(MotoBudsBLEScanner.l, "unregisterCallback: ");
                    motoBudsBLEScanner.b().post(new q(motoBudsBLEScanner, 13, addNewDeviceFragment));
                    DefaultScheduler defaultScheduler = Dispatchers.a;
                    BuildersKt.c(CoroutineScopeKt.a(DefaultIoScheduler.h), null, null, new AddNewDeviceFragment$pairingNewDeviceReceiver$1$onReceive$1(addNewDeviceFragment, bluetoothDevice, null), 3);
                    ViewDataBinding viewDataBinding9 = addNewDeviceFragment.l0;
                    viewDataBinding9.getClass();
                    ((FragmentAddNewDeviceBinding) viewDataBinding9).B.A.setVisibility(8);
                    MotoBudsPreferencesManager motoBudsPreferencesManager = addNewDeviceFragment.B0;
                    if (motoBudsPreferencesManager == null) {
                        Intrinsics.f("mMotoBudsPreferencesManager");
                        throw null;
                    }
                    String address = bluetoothDevice.getAddress();
                    address.getClass();
                    Set<String> stringSet = motoBudsPreferencesManager.f().getStringSet("device_is_paired_from_in_app", new LinkedHashSet());
                    if (stringSet == null) {
                        stringSet = new LinkedHashSet<>();
                    }
                    HashSet hashSet = new HashSet(stringSet);
                    hashSet.add(address);
                    SharedPreferences.Editor editorEdit = motoBudsPreferencesManager.f().edit();
                    editorEdit.putStringSet("device_is_paired_from_in_app", hashSet);
                    editorEdit.apply();
                    Intent intent2 = new Intent(addNewDeviceFragment.d0(), (Class<?>) TutorialActivity.class);
                    intent2.putExtra("paired_device_details", (Parcelable) addNewDeviceFragment.y0.get(0));
                    intent2.setAction("action_launch_from_pairing");
                    addNewDeviceFragment.l0(intent2);
                    addNewDeviceFragment.b0().finish();
                }
            }
        };
    }

    public final void A0(final ScrollView scrollView, View view) {
        WeakHashMap weakHashMap = ViewCompat.a;
        if (!view.isLaidOut() || view.isLayoutRequested()) {
            view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.motorola.motobuds.ui.fragment.AddNewDeviceFragment$triggerScrollToBottomOnFold$$inlined$doOnLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    view2.getClass();
                    view2.removeOnLayoutChangeListener(this);
                    AddNewDeviceFragment addNewDeviceFragment = this.a;
                    if (!addNewDeviceFragment.D() || addNewDeviceFragment.l0 == null) {
                        return;
                    }
                    scrollView.fullScroll(130);
                }
            });
        } else if (D() && this.l0 != null) {
            scrollView.fullScroll(130);
        }
        if (this.O == null || !D()) {
            return;
        }
        LifecycleOwner lifecycleOwnerA = A();
        lifecycleOwnerA.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA), null, null, new AddNewDeviceFragment$triggerScrollToBottomOnFold$2(this, scrollView, null), 3);
    }

    public final void B0() {
        FragmentAddNewDeviceBinding fragmentAddNewDeviceBinding;
        LayoutConnectingDeviceProgressBinding layoutConnectingDeviceProgressBinding;
        if (s() == null || (fragmentAddNewDeviceBinding = (FragmentAddNewDeviceBinding) this.l0) == null || (layoutConnectingDeviceProgressBinding = fragmentAddNewDeviceBinding.B) == null) {
            return;
        }
        MotoBudsImageView motoBudsImageView = layoutConnectingDeviceProgressBinding.z;
        int dimensionPixelSize = w().getDimensionPixelSize(R.dimen.connecting_icon_size_default);
        ViewGroup.LayoutParams layoutParams = motoBudsImageView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.width = dimensionPixelSize;
            marginLayoutParams.height = dimensionPixelSize;
            motoBudsImageView.setLayoutParams(marginLayoutParams);
        }
    }

    public final void C0() {
        PostureState postureStateB;
        int dimensionPixelSize;
        int dimensionPixelSize2;
        int dimensionPixelSize3;
        LayoutScanFailBinding layoutScanFailBinding;
        StateFlow stateFlow;
        if (s() == null) {
            return;
        }
        FragmentActivity fragmentActivityE = e();
        BaseActivity baseActivity = fragmentActivityE instanceof BaseActivity ? (BaseActivity) fragmentActivityE : null;
        if (baseActivity == null || (stateFlow = baseActivity.H().j) == null || (postureStateB = (PostureState) stateFlow.getValue()) == null) {
            MutableStateFlow mutableStateFlow = ParkerPostureRepository.a;
            postureStateB = ParkerPostureRepository.b();
        }
        postureStateB.getClass();
        boolean zD = postureStateB.d();
        boolean zF = postureStateB.f();
        boolean zE = postureStateB.e();
        int dimensionPixelSize4 = zF ? w().getDimensionPixelSize(R.dimen.scan_device_animation_size_unfold_portrait) : w().getDimensionPixelSize(R.dimen.scan_device_animation_size_default);
        int dimensionPixelSize5 = zF ? w().getDimensionPixelSize(R.dimen.scan_animation_horizontal_margin_parker_unfold) : w().getDimensionPixelSize(R.dimen.margin_32dp);
        if (zF) {
            dimensionPixelSize = w().getDimensionPixelSize(R.dimen.scan_text_horizontal_margin_parker_unfold);
        } else {
            dimensionPixelSize = zE ? w().getDimensionPixelSize(R.dimen.scan_button_horizontal_margin_landscape) : w().getDimensionPixelSize(R.dimen.margin_32dp);
        }
        if (zD) {
            dimensionPixelSize2 = w().getDimensionPixelSize(R.dimen.scan_desc_horizontal_margin_parker_fold);
        } else if (zF) {
            dimensionPixelSize2 = w().getDimensionPixelSize(R.dimen.scan_text_horizontal_margin_parker_unfold);
        } else {
            dimensionPixelSize2 = zE ? w().getDimensionPixelSize(R.dimen.scan_button_horizontal_margin_landscape) : w().getDimensionPixelSize(R.dimen.margin_32dp);
        }
        if (zD) {
            dimensionPixelSize3 = w().getDimensionPixelSize(R.dimen.screen_button_horizontal_padding_parker_fold);
        } else if (zF) {
            dimensionPixelSize3 = w().getDimensionPixelSize(R.dimen.scan_button_horizontal_margin_parker_unfold);
        } else {
            dimensionPixelSize3 = zE ? w().getDimensionPixelSize(R.dimen.scan_button_horizontal_margin_landscape) : w().getDimensionPixelSize(R.dimen.margin_16dp);
        }
        int dimensionPixelSize6 = zD ? 0 : w().getDimensionPixelSize(R.dimen.margin_32dp);
        FragmentAddNewDeviceBinding fragmentAddNewDeviceBinding = (FragmentAddNewDeviceBinding) this.l0;
        if (fragmentAddNewDeviceBinding == null || (layoutScanFailBinding = fragmentAddNewDeviceBinding.E) == null) {
            return;
        }
        ConstraintLayout constraintLayout = layoutScanFailBinding.B;
        LottieAnimationView lottieAnimationView = layoutScanFailBinding.A;
        ViewGroup.LayoutParams layoutParams = lottieAnimationView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.width = dimensionPixelSize4;
            marginLayoutParams.height = dimensionPixelSize4;
            marginLayoutParams.setMarginStart(dimensionPixelSize5);
            marginLayoutParams.setMarginEnd(dimensionPixelSize5);
            marginLayoutParams.bottomMargin = zD ? 0 : w().getDimensionPixelSize(R.dimen.margin_24dp);
            lottieAnimationView.setLayoutParams(marginLayoutParams);
        }
        constraintLayout.setPadding(constraintLayout.getPaddingLeft(), zD ? 0 : w().getDimensionPixelSize(R.dimen.margin_16dp), constraintLayout.getPaddingRight(), zD ? 0 : w().getDimensionPixelSize(R.dimen.margin_16dp));
        AutoScaleTextView autoScaleTextView = layoutScanFailBinding.G;
        ViewGroup.LayoutParams layoutParams2 = autoScaleTextView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.setMarginStart(dimensionPixelSize);
            marginLayoutParams2.setMarginEnd(dimensionPixelSize);
            marginLayoutParams2.bottomMargin = 0;
            autoScaleTextView.setLayoutParams(marginLayoutParams2);
        }
        AutoScaleTextView autoScaleTextView2 = layoutScanFailBinding.F;
        ViewGroup.LayoutParams layoutParams3 = autoScaleTextView2.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        if (marginLayoutParams3 != null) {
            marginLayoutParams3.setMarginStart(dimensionPixelSize2);
            marginLayoutParams3.setMarginEnd(dimensionPixelSize2);
            marginLayoutParams3.topMargin = w().getDimensionPixelSize(R.dimen.margin_12dp);
            autoScaleTextView2.setLayoutParams(marginLayoutParams3);
        }
        MarqueeMaterialButton marqueeMaterialButton = layoutScanFailBinding.D;
        ViewGroup.LayoutParams layoutParams4 = marqueeMaterialButton.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
        if (marginLayoutParams4 != null) {
            marginLayoutParams4.setMarginStart(dimensionPixelSize3);
            marginLayoutParams4.setMarginEnd(dimensionPixelSize3);
            marginLayoutParams4.bottomMargin = dimensionPixelSize6;
            marqueeMaterialButton.setLayoutParams(marginLayoutParams4);
        }
        if (zD) {
            ScrollView scrollView = layoutScanFailBinding.C;
            scrollView.getClass();
            A0(scrollView, constraintLayout);
        }
    }

    public final void D0() {
        PostureState postureStateB;
        int dimensionPixelSize;
        int dimensionPixelSize2;
        int dimensionPixelSize3;
        LayoutScanDeviceBinding layoutScanDeviceBinding;
        StateFlow stateFlow;
        Context contextS = s();
        if (contextS == null) {
            return;
        }
        FragmentActivity fragmentActivityE = e();
        BaseActivity baseActivity = fragmentActivityE instanceof BaseActivity ? (BaseActivity) fragmentActivityE : null;
        if (baseActivity == null || (stateFlow = baseActivity.H().j) == null || (postureStateB = (PostureState) stateFlow.getValue()) == null) {
            MutableStateFlow mutableStateFlow = ParkerPostureRepository.a;
            postureStateB = ParkerPostureRepository.b();
        }
        Set set = Utils.a;
        boolean zA = DisplayUtil.a(contextS);
        boolean z = true;
        boolean z2 = postureStateB.a || (Utils.m(contextS) && !zA);
        boolean z3 = postureStateB.b() || (zA && DisplayUtil.b(contextS));
        boolean zD = postureStateB.d();
        boolean zF = postureStateB.f();
        boolean zE = postureStateB.e();
        boolean z4 = zF || (zA && z3);
        int dimensionPixelSize4 = z4 ? w().getDimensionPixelSize(R.dimen.scan_device_animation_size_unfold_portrait) : w().getDimensionPixelSize(R.dimen.scan_device_animation_size_default);
        int dimensionPixelSize5 = z4 ? w().getDimensionPixelSize(R.dimen.scan_animation_horizontal_margin_parker_unfold) : w().getDimensionPixelSize(R.dimen.margin_32dp);
        if (z4) {
            dimensionPixelSize = w().getDimensionPixelSize(R.dimen.scan_text_horizontal_margin_parker_unfold);
        } else {
            dimensionPixelSize = zE ? w().getDimensionPixelSize(R.dimen.scan_button_horizontal_margin_landscape) : w().getDimensionPixelSize(R.dimen.margin_32dp);
        }
        if (zD) {
            dimensionPixelSize2 = w().getDimensionPixelSize(R.dimen.scan_desc_horizontal_margin_parker_fold);
        } else if (z4) {
            dimensionPixelSize2 = w().getDimensionPixelSize(R.dimen.scan_text_horizontal_margin_parker_unfold);
        } else {
            dimensionPixelSize2 = zE ? w().getDimensionPixelSize(R.dimen.scan_button_horizontal_margin_landscape) : w().getDimensionPixelSize(R.dimen.margin_32dp);
        }
        boolean z5 = z2 || zA;
        if (!zD && (!zA || z3)) {
            z = false;
        }
        if (zD) {
            dimensionPixelSize3 = w().getDimensionPixelSize(R.dimen.screen_button_horizontal_padding_parker_fold);
        } else if (z4) {
            dimensionPixelSize3 = w().getDimensionPixelSize(R.dimen.scan_button_horizontal_margin_parker_unfold);
        } else if (zE) {
            dimensionPixelSize3 = w().getDimensionPixelSize(R.dimen.scan_button_horizontal_margin_landscape);
        } else {
            dimensionPixelSize3 = (z5 && z) ? w().getDimensionPixelSize(R.dimen.devices_list_horizontal_padding_closed) : w().getDimensionPixelSize(R.dimen.margin_16dp);
        }
        int dimensionPixelSize6 = zD ? 0 : w().getDimensionPixelSize(R.dimen.margin_32dp);
        FragmentAddNewDeviceBinding fragmentAddNewDeviceBinding = (FragmentAddNewDeviceBinding) this.l0;
        if (fragmentAddNewDeviceBinding == null || (layoutScanDeviceBinding = fragmentAddNewDeviceBinding.G) == null) {
            return;
        }
        ConstraintLayout constraintLayout = layoutScanDeviceBinding.B;
        LottieAnimationView lottieAnimationView = layoutScanDeviceBinding.D;
        ViewGroup.LayoutParams layoutParams = lottieAnimationView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.width = dimensionPixelSize4;
            marginLayoutParams.height = dimensionPixelSize4;
            marginLayoutParams.setMarginStart(dimensionPixelSize5);
            marginLayoutParams.setMarginEnd(dimensionPixelSize5);
            marginLayoutParams.bottomMargin = zD ? 0 : w().getDimensionPixelSize(R.dimen.margin_24dp);
            lottieAnimationView.setLayoutParams(marginLayoutParams);
        }
        constraintLayout.setPadding(constraintLayout.getPaddingLeft(), zD ? 0 : w().getDimensionPixelSize(R.dimen.margin_16dp), constraintLayout.getPaddingRight(), zD ? 0 : w().getDimensionPixelSize(R.dimen.margin_16dp));
        AppCompatTextView appCompatTextView = layoutScanDeviceBinding.F;
        ViewGroup.LayoutParams layoutParams2 = appCompatTextView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.setMarginStart(dimensionPixelSize);
            marginLayoutParams2.setMarginEnd(dimensionPixelSize);
            marginLayoutParams2.bottomMargin = 0;
            appCompatTextView.setLayoutParams(marginLayoutParams2);
        }
        AppCompatTextView appCompatTextView2 = layoutScanDeviceBinding.E;
        ViewGroup.LayoutParams layoutParams3 = appCompatTextView2.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        if (marginLayoutParams3 != null) {
            marginLayoutParams3.setMarginStart(dimensionPixelSize2);
            marginLayoutParams3.setMarginEnd(dimensionPixelSize2);
            marginLayoutParams3.topMargin = w().getDimensionPixelSize(R.dimen.margin_12dp);
            appCompatTextView2.setLayoutParams(marginLayoutParams3);
        }
        MaterialButton materialButton = layoutScanDeviceBinding.z;
        ViewGroup.LayoutParams layoutParams4 = materialButton.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
        if (marginLayoutParams4 != null) {
            marginLayoutParams4.setMarginStart(dimensionPixelSize3);
            marginLayoutParams4.setMarginEnd(dimensionPixelSize3);
            marginLayoutParams4.bottomMargin = dimensionPixelSize6;
            marginLayoutParams4.topMargin = zD ? 0 : w().getDimensionPixelSize(R.dimen.margin_16dp);
            materialButton.setLayoutParams(marginLayoutParams4);
        }
        if (zD) {
            ScrollView scrollView = layoutScanDeviceBinding.C;
            scrollView.getClass();
            A0(scrollView, constraintLayout);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        super.K(bundle);
        if (bundle == null) {
            ((AddNewDeviceViewModel) this.E0.getValue()).g.k(Boolean.FALSE);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        ViewDataBinding viewDataBindingB = DataBindingUtil.b(layoutInflater, R.layout.fragment_add_new_device, viewGroup, false, null);
        this.l0 = viewDataBindingB;
        viewDataBindingB.getClass();
        ((FragmentAddNewDeviceBinding) viewDataBindingB).w(A());
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        MaterialButton materialButton = ((FragmentAddNewDeviceBinding) viewDataBinding).G.z;
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        MaterialButton materialButton2 = ((FragmentAddNewDeviceBinding) viewDataBinding2).z;
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        MaterialButton materialButton3 = ((FragmentAddNewDeviceBinding) viewDataBinding3).A.A;
        ViewDataBinding viewDataBinding4 = this.l0;
        viewDataBinding4.getClass();
        List listH = CollectionsKt.H(materialButton, materialButton2, materialButton3, ((FragmentAddNewDeviceBinding) viewDataBinding4).E.D);
        ViewDataBinding viewDataBinding5 = this.l0;
        viewDataBinding5.getClass();
        ViewCompat.E(((FragmentAddNewDeviceBinding) viewDataBinding5).j, new p(listH, 0, this));
        BluetoothAdapter bluetoothAdapter = this.r0;
        if (bluetoothAdapter == null || !bluetoothAdapter.isEnabled()) {
            Log.e(G0, "Bluetooth is not available or disabled");
        } else {
            bluetoothAdapter.getBluetoothLeScanner();
        }
        o0().t(false);
        o0().s(false);
        o0().r(false);
        ViewDataBinding viewDataBinding6 = this.l0;
        viewDataBinding6.getClass();
        View view = ((FragmentAddNewDeviceBinding) viewDataBinding6).j;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final void M() {
        this.M = true;
        this.y0.clear();
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseFragment, com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void N() {
        super.N();
        Timer timer = this.x0;
        if (timer != null) {
            timer.cancel();
        }
        this.x0 = null;
        v0();
        MotoBudsBLEScanner motoBudsBLEScanner = this.z0;
        if (motoBudsBLEScanner == null) {
            Intrinsics.f("motoBudsBleScanner");
            throw null;
        }
        Log.d(MotoBudsBLEScanner.l, "unregisterCallback: ");
        motoBudsBLEScanner.b().post(new q(motoBudsBLEScanner, 13, this));
        o0().s(false);
        try {
            d0().unregisterReceiver(this.F0);
        } catch (IllegalArgumentException unused) {
            Log.w(G0, "Receiver not registered or already unregistered");
        }
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        D0();
        C0();
        B0();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x009b  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        String str = G0;
        view.getClass();
        super.X(view, bundle);
        MotoBudsBLEScanner motoBudsBLEScanner = this.z0;
        if (motoBudsBLEScanner == null) {
            Intrinsics.f("motoBudsBleScanner");
            throw null;
        }
        Log.d(MotoBudsBLEScanner.l, "registerCallBack: ");
        Object[] objArr = 0;
        motoBudsBLEScanner.b().post(new q(14, motoBudsBLEScanner, this, false));
        try {
            if (d0().getResources().getBoolean(R.bool.IS_FEATURE_NEW_MODEL_CLOUD_SUPPORT)) {
                Log.d(str, "onViewCreated: triggering active background feature sync (Add New Device screen visited)");
                DailyFeatureSyncWorker.Companion.a(d0());
            }
        } catch (Exception e) {
            Log.e(str, "Failed to trigger sync in onViewCreated", e);
        }
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        RecyclerView recyclerView = ((FragmentAddNewDeviceBinding) viewDataBinding).C;
        s();
        final int i = 1;
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        if (Intrinsics.a(((AddNewDeviceViewModel) this.E0.getValue()).h.d(), Boolean.TRUE)) {
            y0();
        } else if (!w0()) {
            Log.e(str, "Requires Bluetooth Connect permission");
        } else if (r().H(H0) != null) {
            ViewDataBinding viewDataBinding2 = this.l0;
            viewDataBinding2.getClass();
            if (((FragmentAddNewDeviceBinding) viewDataBinding2).E.z.getVisibility() == 8) {
                z0();
            }
        } else {
            z0();
        }
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        FrameLayout frameLayout = ((FragmentAddNewDeviceBinding) viewDataBinding3).E.E;
        final Object[] objArr2 = objArr == true ? 1 : 0;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: n
            public final /* synthetic */ AddNewDeviceFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i2 = objArr2;
                AddNewDeviceFragment addNewDeviceFragment = this.g;
                switch (i2) {
                    case 0:
                        String str2 = AddNewDeviceFragment.G0;
                        int i3 = TransparentActivity.d0;
                        addNewDeviceFragment.l0(TransparentActivity.Companion.a(addNewDeviceFragment.d0(), "SHEET_TYPE_SUPPORTED_BUDS", null));
                        break;
                    case 1:
                        Log.d(AddNewDeviceFragment.G0, "launchConnectedDevices: ");
                        Intent intent = new Intent("android.settings.BLUETOOTH_SETTINGS");
                        FragmentActivity fragmentActivityE = addNewDeviceFragment.e();
                        if (fragmentActivityE != null) {
                            fragmentActivityE.startActivity(intent);
                        }
                        break;
                    case 2:
                        Log.d(AddNewDeviceFragment.G0, "launchConnectedDevices: ");
                        Intent intent2 = new Intent("android.settings.BLUETOOTH_SETTINGS");
                        FragmentActivity fragmentActivityE2 = addNewDeviceFragment.e();
                        if (fragmentActivityE2 != null) {
                            fragmentActivityE2.startActivity(intent2);
                        }
                        break;
                    case 3:
                        String str3 = ((BTDeviceDetails) addNewDeviceFragment.y0.get(0)).i;
                        FragmentKt.a(addNewDeviceFragment).g();
                        Bundle bundle2 = new Bundle();
                        PairDevicePageFragment.PAGE page = PairDevicePageFragment.PAGE.f;
                        bundle2.putInt("page_number", 2);
                        bundle2.putString("extra_model", str3);
                        FragmentKt.a(addNewDeviceFragment).c(R.id.fragment_pair_device, bundle2, null);
                        break;
                    case 4:
                        String str4 = AddNewDeviceFragment.G0;
                        addNewDeviceFragment.z0();
                        addNewDeviceFragment.u0 = false;
                        ViewDataBinding viewDataBinding4 = addNewDeviceFragment.l0;
                        viewDataBinding4.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding4).H.setText(addNewDeviceFragment.w().getString(R.string.scanning_devices_title));
                        ViewDataBinding viewDataBinding5 = addNewDeviceFragment.l0;
                        viewDataBinding5.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding5).I.setVisibility(8);
                        ViewDataBinding viewDataBinding6 = addNewDeviceFragment.l0;
                        viewDataBinding6.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding6).z.setVisibility(8);
                        ViewDataBinding viewDataBinding7 = addNewDeviceFragment.l0;
                        viewDataBinding7.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding7).G.A.setVisibility(0);
                        ViewDataBinding viewDataBinding8 = addNewDeviceFragment.l0;
                        viewDataBinding8.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding8).H.setVisibility(8);
                        ViewDataBinding viewDataBinding9 = addNewDeviceFragment.l0;
                        viewDataBinding9.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding9).C.setVisibility(8);
                        ViewDataBinding viewDataBinding10 = addNewDeviceFragment.l0;
                        viewDataBinding10.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding10).C.setAdapter(null);
                        break;
                    case 5:
                        String str5 = AddNewDeviceFragment.G0;
                        if (!FragmentKt.a(addNewDeviceFragment).g()) {
                            addNewDeviceFragment.b0().finish();
                        }
                        break;
                    default:
                        String str6 = AddNewDeviceFragment.G0;
                        ActionOnlyNavDirections actionOnlyNavDirections = new ActionOnlyNavDirections(R.id.action_fragment_supported_buds);
                        Set set = Utils.a;
                        Utils.D(FragmentKt.a(addNewDeviceFragment), actionOnlyNavDirections);
                        break;
                }
            }
        });
        ViewDataBinding viewDataBinding4 = this.l0;
        viewDataBinding4.getClass();
        ((FragmentAddNewDeviceBinding) viewDataBinding4).E.D.setSelected(DisplayUtil.c(d0()));
        ViewDataBinding viewDataBinding5 = this.l0;
        viewDataBinding5.getClass();
        ((FragmentAddNewDeviceBinding) viewDataBinding5).E.D.setOnClickListener(new View.OnClickListener(this) { // from class: n
            public final /* synthetic */ AddNewDeviceFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i2 = i;
                AddNewDeviceFragment addNewDeviceFragment = this.g;
                switch (i2) {
                    case 0:
                        String str2 = AddNewDeviceFragment.G0;
                        int i3 = TransparentActivity.d0;
                        addNewDeviceFragment.l0(TransparentActivity.Companion.a(addNewDeviceFragment.d0(), "SHEET_TYPE_SUPPORTED_BUDS", null));
                        break;
                    case 1:
                        Log.d(AddNewDeviceFragment.G0, "launchConnectedDevices: ");
                        Intent intent = new Intent("android.settings.BLUETOOTH_SETTINGS");
                        FragmentActivity fragmentActivityE = addNewDeviceFragment.e();
                        if (fragmentActivityE != null) {
                            fragmentActivityE.startActivity(intent);
                        }
                        break;
                    case 2:
                        Log.d(AddNewDeviceFragment.G0, "launchConnectedDevices: ");
                        Intent intent2 = new Intent("android.settings.BLUETOOTH_SETTINGS");
                        FragmentActivity fragmentActivityE2 = addNewDeviceFragment.e();
                        if (fragmentActivityE2 != null) {
                            fragmentActivityE2.startActivity(intent2);
                        }
                        break;
                    case 3:
                        String str3 = ((BTDeviceDetails) addNewDeviceFragment.y0.get(0)).i;
                        FragmentKt.a(addNewDeviceFragment).g();
                        Bundle bundle2 = new Bundle();
                        PairDevicePageFragment.PAGE page = PairDevicePageFragment.PAGE.f;
                        bundle2.putInt("page_number", 2);
                        bundle2.putString("extra_model", str3);
                        FragmentKt.a(addNewDeviceFragment).c(R.id.fragment_pair_device, bundle2, null);
                        break;
                    case 4:
                        String str4 = AddNewDeviceFragment.G0;
                        addNewDeviceFragment.z0();
                        addNewDeviceFragment.u0 = false;
                        ViewDataBinding viewDataBinding6 = addNewDeviceFragment.l0;
                        viewDataBinding6.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding6).H.setText(addNewDeviceFragment.w().getString(R.string.scanning_devices_title));
                        ViewDataBinding viewDataBinding7 = addNewDeviceFragment.l0;
                        viewDataBinding7.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding7).I.setVisibility(8);
                        ViewDataBinding viewDataBinding8 = addNewDeviceFragment.l0;
                        viewDataBinding8.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding8).z.setVisibility(8);
                        ViewDataBinding viewDataBinding9 = addNewDeviceFragment.l0;
                        viewDataBinding9.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding9).G.A.setVisibility(0);
                        ViewDataBinding viewDataBinding10 = addNewDeviceFragment.l0;
                        viewDataBinding10.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding10).H.setVisibility(8);
                        ViewDataBinding viewDataBinding11 = addNewDeviceFragment.l0;
                        viewDataBinding11.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding11).C.setVisibility(8);
                        ViewDataBinding viewDataBinding12 = addNewDeviceFragment.l0;
                        viewDataBinding12.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding12).C.setAdapter(null);
                        break;
                    case 5:
                        String str5 = AddNewDeviceFragment.G0;
                        if (!FragmentKt.a(addNewDeviceFragment).g()) {
                            addNewDeviceFragment.b0().finish();
                        }
                        break;
                    default:
                        String str6 = AddNewDeviceFragment.G0;
                        ActionOnlyNavDirections actionOnlyNavDirections = new ActionOnlyNavDirections(R.id.action_fragment_supported_buds);
                        Set set = Utils.a;
                        Utils.D(FragmentKt.a(addNewDeviceFragment), actionOnlyNavDirections);
                        break;
                }
            }
        });
        ViewDataBinding viewDataBinding6 = this.l0;
        viewDataBinding6.getClass();
        final int i2 = 2;
        ((FragmentAddNewDeviceBinding) viewDataBinding6).A.z.setOnClickListener(new View.OnClickListener(this) { // from class: n
            public final /* synthetic */ AddNewDeviceFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i3 = i2;
                AddNewDeviceFragment addNewDeviceFragment = this.g;
                switch (i3) {
                    case 0:
                        String str2 = AddNewDeviceFragment.G0;
                        int i4 = TransparentActivity.d0;
                        addNewDeviceFragment.l0(TransparentActivity.Companion.a(addNewDeviceFragment.d0(), "SHEET_TYPE_SUPPORTED_BUDS", null));
                        break;
                    case 1:
                        Log.d(AddNewDeviceFragment.G0, "launchConnectedDevices: ");
                        Intent intent = new Intent("android.settings.BLUETOOTH_SETTINGS");
                        FragmentActivity fragmentActivityE = addNewDeviceFragment.e();
                        if (fragmentActivityE != null) {
                            fragmentActivityE.startActivity(intent);
                        }
                        break;
                    case 2:
                        Log.d(AddNewDeviceFragment.G0, "launchConnectedDevices: ");
                        Intent intent2 = new Intent("android.settings.BLUETOOTH_SETTINGS");
                        FragmentActivity fragmentActivityE2 = addNewDeviceFragment.e();
                        if (fragmentActivityE2 != null) {
                            fragmentActivityE2.startActivity(intent2);
                        }
                        break;
                    case 3:
                        String str3 = ((BTDeviceDetails) addNewDeviceFragment.y0.get(0)).i;
                        FragmentKt.a(addNewDeviceFragment).g();
                        Bundle bundle2 = new Bundle();
                        PairDevicePageFragment.PAGE page = PairDevicePageFragment.PAGE.f;
                        bundle2.putInt("page_number", 2);
                        bundle2.putString("extra_model", str3);
                        FragmentKt.a(addNewDeviceFragment).c(R.id.fragment_pair_device, bundle2, null);
                        break;
                    case 4:
                        String str4 = AddNewDeviceFragment.G0;
                        addNewDeviceFragment.z0();
                        addNewDeviceFragment.u0 = false;
                        ViewDataBinding viewDataBinding7 = addNewDeviceFragment.l0;
                        viewDataBinding7.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding7).H.setText(addNewDeviceFragment.w().getString(R.string.scanning_devices_title));
                        ViewDataBinding viewDataBinding8 = addNewDeviceFragment.l0;
                        viewDataBinding8.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding8).I.setVisibility(8);
                        ViewDataBinding viewDataBinding9 = addNewDeviceFragment.l0;
                        viewDataBinding9.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding9).z.setVisibility(8);
                        ViewDataBinding viewDataBinding10 = addNewDeviceFragment.l0;
                        viewDataBinding10.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding10).G.A.setVisibility(0);
                        ViewDataBinding viewDataBinding11 = addNewDeviceFragment.l0;
                        viewDataBinding11.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding11).H.setVisibility(8);
                        ViewDataBinding viewDataBinding12 = addNewDeviceFragment.l0;
                        viewDataBinding12.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding12).C.setVisibility(8);
                        ViewDataBinding viewDataBinding13 = addNewDeviceFragment.l0;
                        viewDataBinding13.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding13).C.setAdapter(null);
                        break;
                    case 5:
                        String str5 = AddNewDeviceFragment.G0;
                        if (!FragmentKt.a(addNewDeviceFragment).g()) {
                            addNewDeviceFragment.b0().finish();
                        }
                        break;
                    default:
                        String str6 = AddNewDeviceFragment.G0;
                        ActionOnlyNavDirections actionOnlyNavDirections = new ActionOnlyNavDirections(R.id.action_fragment_supported_buds);
                        Set set = Utils.a;
                        Utils.D(FragmentKt.a(addNewDeviceFragment), actionOnlyNavDirections);
                        break;
                }
            }
        });
        ViewDataBinding viewDataBinding7 = this.l0;
        viewDataBinding7.getClass();
        final int i3 = 3;
        ((FragmentAddNewDeviceBinding) viewDataBinding7).A.A.setOnClickListener(new View.OnClickListener(this) { // from class: n
            public final /* synthetic */ AddNewDeviceFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i4 = i3;
                AddNewDeviceFragment addNewDeviceFragment = this.g;
                switch (i4) {
                    case 0:
                        String str2 = AddNewDeviceFragment.G0;
                        int i5 = TransparentActivity.d0;
                        addNewDeviceFragment.l0(TransparentActivity.Companion.a(addNewDeviceFragment.d0(), "SHEET_TYPE_SUPPORTED_BUDS", null));
                        break;
                    case 1:
                        Log.d(AddNewDeviceFragment.G0, "launchConnectedDevices: ");
                        Intent intent = new Intent("android.settings.BLUETOOTH_SETTINGS");
                        FragmentActivity fragmentActivityE = addNewDeviceFragment.e();
                        if (fragmentActivityE != null) {
                            fragmentActivityE.startActivity(intent);
                        }
                        break;
                    case 2:
                        Log.d(AddNewDeviceFragment.G0, "launchConnectedDevices: ");
                        Intent intent2 = new Intent("android.settings.BLUETOOTH_SETTINGS");
                        FragmentActivity fragmentActivityE2 = addNewDeviceFragment.e();
                        if (fragmentActivityE2 != null) {
                            fragmentActivityE2.startActivity(intent2);
                        }
                        break;
                    case 3:
                        String str3 = ((BTDeviceDetails) addNewDeviceFragment.y0.get(0)).i;
                        FragmentKt.a(addNewDeviceFragment).g();
                        Bundle bundle2 = new Bundle();
                        PairDevicePageFragment.PAGE page = PairDevicePageFragment.PAGE.f;
                        bundle2.putInt("page_number", 2);
                        bundle2.putString("extra_model", str3);
                        FragmentKt.a(addNewDeviceFragment).c(R.id.fragment_pair_device, bundle2, null);
                        break;
                    case 4:
                        String str4 = AddNewDeviceFragment.G0;
                        addNewDeviceFragment.z0();
                        addNewDeviceFragment.u0 = false;
                        ViewDataBinding viewDataBinding8 = addNewDeviceFragment.l0;
                        viewDataBinding8.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding8).H.setText(addNewDeviceFragment.w().getString(R.string.scanning_devices_title));
                        ViewDataBinding viewDataBinding9 = addNewDeviceFragment.l0;
                        viewDataBinding9.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding9).I.setVisibility(8);
                        ViewDataBinding viewDataBinding10 = addNewDeviceFragment.l0;
                        viewDataBinding10.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding10).z.setVisibility(8);
                        ViewDataBinding viewDataBinding11 = addNewDeviceFragment.l0;
                        viewDataBinding11.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding11).G.A.setVisibility(0);
                        ViewDataBinding viewDataBinding12 = addNewDeviceFragment.l0;
                        viewDataBinding12.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding12).H.setVisibility(8);
                        ViewDataBinding viewDataBinding13 = addNewDeviceFragment.l0;
                        viewDataBinding13.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding13).C.setVisibility(8);
                        ViewDataBinding viewDataBinding14 = addNewDeviceFragment.l0;
                        viewDataBinding14.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding14).C.setAdapter(null);
                        break;
                    case 5:
                        String str5 = AddNewDeviceFragment.G0;
                        if (!FragmentKt.a(addNewDeviceFragment).g()) {
                            addNewDeviceFragment.b0().finish();
                        }
                        break;
                    default:
                        String str6 = AddNewDeviceFragment.G0;
                        ActionOnlyNavDirections actionOnlyNavDirections = new ActionOnlyNavDirections(R.id.action_fragment_supported_buds);
                        Set set = Utils.a;
                        Utils.D(FragmentKt.a(addNewDeviceFragment), actionOnlyNavDirections);
                        break;
                }
            }
        });
        ViewDataBinding viewDataBinding8 = this.l0;
        viewDataBinding8.getClass();
        final int i4 = 4;
        ((FragmentAddNewDeviceBinding) viewDataBinding8).I.setOnClickListener(new View.OnClickListener(this) { // from class: n
            public final /* synthetic */ AddNewDeviceFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i5 = i4;
                AddNewDeviceFragment addNewDeviceFragment = this.g;
                switch (i5) {
                    case 0:
                        String str2 = AddNewDeviceFragment.G0;
                        int i6 = TransparentActivity.d0;
                        addNewDeviceFragment.l0(TransparentActivity.Companion.a(addNewDeviceFragment.d0(), "SHEET_TYPE_SUPPORTED_BUDS", null));
                        break;
                    case 1:
                        Log.d(AddNewDeviceFragment.G0, "launchConnectedDevices: ");
                        Intent intent = new Intent("android.settings.BLUETOOTH_SETTINGS");
                        FragmentActivity fragmentActivityE = addNewDeviceFragment.e();
                        if (fragmentActivityE != null) {
                            fragmentActivityE.startActivity(intent);
                        }
                        break;
                    case 2:
                        Log.d(AddNewDeviceFragment.G0, "launchConnectedDevices: ");
                        Intent intent2 = new Intent("android.settings.BLUETOOTH_SETTINGS");
                        FragmentActivity fragmentActivityE2 = addNewDeviceFragment.e();
                        if (fragmentActivityE2 != null) {
                            fragmentActivityE2.startActivity(intent2);
                        }
                        break;
                    case 3:
                        String str3 = ((BTDeviceDetails) addNewDeviceFragment.y0.get(0)).i;
                        FragmentKt.a(addNewDeviceFragment).g();
                        Bundle bundle2 = new Bundle();
                        PairDevicePageFragment.PAGE page = PairDevicePageFragment.PAGE.f;
                        bundle2.putInt("page_number", 2);
                        bundle2.putString("extra_model", str3);
                        FragmentKt.a(addNewDeviceFragment).c(R.id.fragment_pair_device, bundle2, null);
                        break;
                    case 4:
                        String str4 = AddNewDeviceFragment.G0;
                        addNewDeviceFragment.z0();
                        addNewDeviceFragment.u0 = false;
                        ViewDataBinding viewDataBinding9 = addNewDeviceFragment.l0;
                        viewDataBinding9.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding9).H.setText(addNewDeviceFragment.w().getString(R.string.scanning_devices_title));
                        ViewDataBinding viewDataBinding10 = addNewDeviceFragment.l0;
                        viewDataBinding10.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding10).I.setVisibility(8);
                        ViewDataBinding viewDataBinding11 = addNewDeviceFragment.l0;
                        viewDataBinding11.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding11).z.setVisibility(8);
                        ViewDataBinding viewDataBinding12 = addNewDeviceFragment.l0;
                        viewDataBinding12.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding12).G.A.setVisibility(0);
                        ViewDataBinding viewDataBinding13 = addNewDeviceFragment.l0;
                        viewDataBinding13.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding13).H.setVisibility(8);
                        ViewDataBinding viewDataBinding14 = addNewDeviceFragment.l0;
                        viewDataBinding14.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding14).C.setVisibility(8);
                        ViewDataBinding viewDataBinding15 = addNewDeviceFragment.l0;
                        viewDataBinding15.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding15).C.setAdapter(null);
                        break;
                    case 5:
                        String str5 = AddNewDeviceFragment.G0;
                        if (!FragmentKt.a(addNewDeviceFragment).g()) {
                            addNewDeviceFragment.b0().finish();
                        }
                        break;
                    default:
                        String str6 = AddNewDeviceFragment.G0;
                        ActionOnlyNavDirections actionOnlyNavDirections = new ActionOnlyNavDirections(R.id.action_fragment_supported_buds);
                        Set set = Utils.a;
                        Utils.D(FragmentKt.a(addNewDeviceFragment), actionOnlyNavDirections);
                        break;
                }
            }
        });
        ViewDataBinding viewDataBinding9 = this.l0;
        viewDataBinding9.getClass();
        final int i5 = 5;
        ((FragmentAddNewDeviceBinding) viewDataBinding9).z.setOnClickListener(new View.OnClickListener(this) { // from class: n
            public final /* synthetic */ AddNewDeviceFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i6 = i5;
                AddNewDeviceFragment addNewDeviceFragment = this.g;
                switch (i6) {
                    case 0:
                        String str2 = AddNewDeviceFragment.G0;
                        int i7 = TransparentActivity.d0;
                        addNewDeviceFragment.l0(TransparentActivity.Companion.a(addNewDeviceFragment.d0(), "SHEET_TYPE_SUPPORTED_BUDS", null));
                        break;
                    case 1:
                        Log.d(AddNewDeviceFragment.G0, "launchConnectedDevices: ");
                        Intent intent = new Intent("android.settings.BLUETOOTH_SETTINGS");
                        FragmentActivity fragmentActivityE = addNewDeviceFragment.e();
                        if (fragmentActivityE != null) {
                            fragmentActivityE.startActivity(intent);
                        }
                        break;
                    case 2:
                        Log.d(AddNewDeviceFragment.G0, "launchConnectedDevices: ");
                        Intent intent2 = new Intent("android.settings.BLUETOOTH_SETTINGS");
                        FragmentActivity fragmentActivityE2 = addNewDeviceFragment.e();
                        if (fragmentActivityE2 != null) {
                            fragmentActivityE2.startActivity(intent2);
                        }
                        break;
                    case 3:
                        String str3 = ((BTDeviceDetails) addNewDeviceFragment.y0.get(0)).i;
                        FragmentKt.a(addNewDeviceFragment).g();
                        Bundle bundle2 = new Bundle();
                        PairDevicePageFragment.PAGE page = PairDevicePageFragment.PAGE.f;
                        bundle2.putInt("page_number", 2);
                        bundle2.putString("extra_model", str3);
                        FragmentKt.a(addNewDeviceFragment).c(R.id.fragment_pair_device, bundle2, null);
                        break;
                    case 4:
                        String str4 = AddNewDeviceFragment.G0;
                        addNewDeviceFragment.z0();
                        addNewDeviceFragment.u0 = false;
                        ViewDataBinding viewDataBinding10 = addNewDeviceFragment.l0;
                        viewDataBinding10.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding10).H.setText(addNewDeviceFragment.w().getString(R.string.scanning_devices_title));
                        ViewDataBinding viewDataBinding11 = addNewDeviceFragment.l0;
                        viewDataBinding11.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding11).I.setVisibility(8);
                        ViewDataBinding viewDataBinding12 = addNewDeviceFragment.l0;
                        viewDataBinding12.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding12).z.setVisibility(8);
                        ViewDataBinding viewDataBinding13 = addNewDeviceFragment.l0;
                        viewDataBinding13.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding13).G.A.setVisibility(0);
                        ViewDataBinding viewDataBinding14 = addNewDeviceFragment.l0;
                        viewDataBinding14.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding14).H.setVisibility(8);
                        ViewDataBinding viewDataBinding15 = addNewDeviceFragment.l0;
                        viewDataBinding15.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding15).C.setVisibility(8);
                        ViewDataBinding viewDataBinding16 = addNewDeviceFragment.l0;
                        viewDataBinding16.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding16).C.setAdapter(null);
                        break;
                    case 5:
                        String str5 = AddNewDeviceFragment.G0;
                        if (!FragmentKt.a(addNewDeviceFragment).g()) {
                            addNewDeviceFragment.b0().finish();
                        }
                        break;
                    default:
                        String str6 = AddNewDeviceFragment.G0;
                        ActionOnlyNavDirections actionOnlyNavDirections = new ActionOnlyNavDirections(R.id.action_fragment_supported_buds);
                        Set set = Utils.a;
                        Utils.D(FragmentKt.a(addNewDeviceFragment), actionOnlyNavDirections);
                        break;
                }
            }
        });
        ViewDataBinding viewDataBinding10 = this.l0;
        viewDataBinding10.getClass();
        final int i6 = 6;
        ((FragmentAddNewDeviceBinding) viewDataBinding10).G.z.setOnClickListener(new View.OnClickListener(this) { // from class: n
            public final /* synthetic */ AddNewDeviceFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i7 = i6;
                AddNewDeviceFragment addNewDeviceFragment = this.g;
                switch (i7) {
                    case 0:
                        String str2 = AddNewDeviceFragment.G0;
                        int i8 = TransparentActivity.d0;
                        addNewDeviceFragment.l0(TransparentActivity.Companion.a(addNewDeviceFragment.d0(), "SHEET_TYPE_SUPPORTED_BUDS", null));
                        break;
                    case 1:
                        Log.d(AddNewDeviceFragment.G0, "launchConnectedDevices: ");
                        Intent intent = new Intent("android.settings.BLUETOOTH_SETTINGS");
                        FragmentActivity fragmentActivityE = addNewDeviceFragment.e();
                        if (fragmentActivityE != null) {
                            fragmentActivityE.startActivity(intent);
                        }
                        break;
                    case 2:
                        Log.d(AddNewDeviceFragment.G0, "launchConnectedDevices: ");
                        Intent intent2 = new Intent("android.settings.BLUETOOTH_SETTINGS");
                        FragmentActivity fragmentActivityE2 = addNewDeviceFragment.e();
                        if (fragmentActivityE2 != null) {
                            fragmentActivityE2.startActivity(intent2);
                        }
                        break;
                    case 3:
                        String str3 = ((BTDeviceDetails) addNewDeviceFragment.y0.get(0)).i;
                        FragmentKt.a(addNewDeviceFragment).g();
                        Bundle bundle2 = new Bundle();
                        PairDevicePageFragment.PAGE page = PairDevicePageFragment.PAGE.f;
                        bundle2.putInt("page_number", 2);
                        bundle2.putString("extra_model", str3);
                        FragmentKt.a(addNewDeviceFragment).c(R.id.fragment_pair_device, bundle2, null);
                        break;
                    case 4:
                        String str4 = AddNewDeviceFragment.G0;
                        addNewDeviceFragment.z0();
                        addNewDeviceFragment.u0 = false;
                        ViewDataBinding viewDataBinding11 = addNewDeviceFragment.l0;
                        viewDataBinding11.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding11).H.setText(addNewDeviceFragment.w().getString(R.string.scanning_devices_title));
                        ViewDataBinding viewDataBinding12 = addNewDeviceFragment.l0;
                        viewDataBinding12.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding12).I.setVisibility(8);
                        ViewDataBinding viewDataBinding13 = addNewDeviceFragment.l0;
                        viewDataBinding13.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding13).z.setVisibility(8);
                        ViewDataBinding viewDataBinding14 = addNewDeviceFragment.l0;
                        viewDataBinding14.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding14).G.A.setVisibility(0);
                        ViewDataBinding viewDataBinding15 = addNewDeviceFragment.l0;
                        viewDataBinding15.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding15).H.setVisibility(8);
                        ViewDataBinding viewDataBinding16 = addNewDeviceFragment.l0;
                        viewDataBinding16.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding16).C.setVisibility(8);
                        ViewDataBinding viewDataBinding17 = addNewDeviceFragment.l0;
                        viewDataBinding17.getClass();
                        ((FragmentAddNewDeviceBinding) viewDataBinding17).C.setAdapter(null);
                        break;
                    case 5:
                        String str5 = AddNewDeviceFragment.G0;
                        if (!FragmentKt.a(addNewDeviceFragment).g()) {
                            addNewDeviceFragment.b0().finish();
                        }
                        break;
                    default:
                        String str6 = AddNewDeviceFragment.G0;
                        ActionOnlyNavDirections actionOnlyNavDirections = new ActionOnlyNavDirections(R.id.action_fragment_supported_buds);
                        Set set = Utils.a;
                        Utils.D(FragmentKt.a(addNewDeviceFragment), actionOnlyNavDirections);
                        break;
                }
            }
        });
        D0();
        C0();
        B0();
        ViewDataBinding viewDataBinding11 = this.l0;
        viewDataBinding11.getClass();
        LottieAnimationView lottieAnimationView = ((FragmentAddNewDeviceBinding) viewDataBinding11).G.D;
        lottieAnimationView.getClass();
        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) lottieAnimationView.findViewById(R.id.scanning_animation);
        if ((lottieAnimationView.getContext().getResources().getConfiguration().uiMode & 48) == 32) {
            lottieAnimationView2.setAnimation(R.raw.scanning_dark);
        } else {
            lottieAnimationView2.setAnimation(R.raw.scanning_light);
        }
        lottieAnimationView2.e();
        LifecycleOwner lifecycleOwnerA = A();
        lifecycleOwnerA.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA), null, null, new AddNewDeviceFragment$onViewCreated$8(this, null), 3);
        LifecycleOwner lifecycleOwnerA2 = A();
        lifecycleOwnerA2.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA2), null, null, new AddNewDeviceFragment$onViewCreated$9(this, null), 3);
    }

    @Override // com.motorola.motobuds.MotoBudsBLEScanner.BLEScannerCallback
    public final void c(List list) {
        FragmentActivity fragmentActivityE = e();
        if (fragmentActivityE != null) {
            fragmentActivityE.runOnUiThread(new q(this, 0, list));
        }
    }

    @Override // com.motorola.motobuds.interfaces.DevicePairingListener
    public final void g(BluetoothDevice bluetoothDevice, String str, String str2) throws IOException {
        bluetoothDevice.getClass();
        str.getClass();
        str2.getClass();
        B0();
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentAddNewDeviceBinding) viewDataBinding).B.z.d(str, str2);
        this.v0 = true;
        String alias = bluetoothDevice.getAlias();
        if (alias == null) {
            alias = "";
        }
        if (StringsKt.B(alias) && (alias = bluetoothDevice.getName()) == null) {
            BudsFeatureManager budsFeatureManager = this.C0;
            if (budsFeatureManager == null) {
                Intrinsics.f("budsFeatureManager");
                throw null;
            }
            alias = budsFeatureManager.a(str, str2);
        }
        String address = bluetoothDevice.getAddress();
        address.getClass();
        this.y0.add(new BTDeviceDetails(bluetoothDevice, alias, address, str, str2, null, 32, null));
        try {
            this.w0 = bluetoothDevice.getAddress();
            d0().registerReceiver(this.F0, this.D0);
            v0();
            if (w0()) {
                Method method = BluetoothDevice.class.getMethod("createBond", null);
                method.getClass();
                method.invoke(bluetoothDevice, null);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ViewDataBinding viewDataBinding2 = this.l0;
            viewDataBinding2.getClass();
            Toast.makeText(((FragmentAddNewDeviceBinding) viewDataBinding2).j.getContext(), "Error during pairing", 0).show();
        }
    }

    @Override // com.motorola.motobuds.MotoBudsBLEScanner.BLEScannerCallback
    public final void h() {
        v0();
        y0();
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        D0();
        C0();
        B0();
    }

    public final void u0() {
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ConstraintLayout constraintLayout = ((FragmentAddNewDeviceBinding) viewDataBinding).D;
        constraintLayout.getClass();
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.d(constraintLayout);
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        int visibility = ((FragmentAddNewDeviceBinding) viewDataBinding2).F.getVisibility();
        ViewDataBinding viewDataBinding3 = this.l0;
        if (visibility == 0) {
            viewDataBinding3.getClass();
            int id = ((FragmentAddNewDeviceBinding) viewDataBinding3).C.getId();
            ViewDataBinding viewDataBinding4 = this.l0;
            viewDataBinding4.getClass();
            constraintSet.f(id, 3, ((FragmentAddNewDeviceBinding) viewDataBinding4).F.getId(), 4, w().getDimensionPixelSize(R.dimen.size_24dp));
        } else {
            viewDataBinding3.getClass();
            int id2 = ((FragmentAddNewDeviceBinding) viewDataBinding3).C.getId();
            ViewDataBinding viewDataBinding5 = this.l0;
            viewDataBinding5.getClass();
            constraintSet.f(id2, 3, ((FragmentAddNewDeviceBinding) viewDataBinding5).H.getId(), 4, w().getDimensionPixelSize(R.dimen.size_40dp));
        }
        constraintSet.a(constraintLayout);
    }

    public final void v0() {
        if (ContextCompat.a(d0(), "android.permission.BLUETOOTH_SCAN") == 0) {
            try {
                BluetoothAdapter adapter = ((BluetoothManager) this.s0.getValue()).getAdapter();
                if (adapter != null && adapter.isEnabled() && adapter.isDiscovering()) {
                    adapter.cancelDiscovery();
                }
            } catch (SecurityException e) {
                Log.e(G0, "SecurityException cancelling classic discovery", e);
            }
        }
    }

    public final boolean w0() {
        return ContextCompat.a(d0(), "android.permission.BLUETOOTH_CONNECT") == 0;
    }

    public final boolean x0(BluetoothDevice bluetoothDevice) {
        if (!w0()) {
            Log.d(G0, "isDeviceBonded: connect permission denied");
            return false;
        }
        Iterator<BluetoothDevice> it = ((BluetoothManager) this.s0.getValue()).getAdapter().getBondedDevices().iterator();
        while (it.hasNext()) {
            if (it.next().equals(bluetoothDevice)) {
                return true;
            }
        }
        return false;
    }

    public final void y0() {
        ((AddNewDeviceViewModel) this.E0.getValue()).g.k(Boolean.TRUE);
        o0().r(false);
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        String strX = x(R.string.pair_your_device_txt);
        strX.getClass();
        budsActivityViewModelO0.j.i(strX);
        if (this.u0) {
            return;
        }
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentAddNewDeviceBinding) viewDataBinding).G.A.setVisibility(8);
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        ((FragmentAddNewDeviceBinding) viewDataBinding2).E.z.setVisibility(0);
        C0();
    }

    public final void z0() {
        o0().r(false);
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        String strX = x(R.string.pair_your_device_txt);
        strX.getClass();
        budsActivityViewModelO0.j.i(strX);
        boolean zW0 = w0();
        String str = G0;
        if (!zW0) {
            Log.e(str, "Requires Bluetooth Connect permission");
            return;
        }
        int i = 1;
        if (ContextCompat.a(d0(), "android.permission.BLUETOOTH_SCAN") == 0) {
            try {
                BluetoothAdapter adapter = ((BluetoothManager) this.s0.getValue()).getAdapter();
                if (adapter != null && adapter.isEnabled() && !adapter.isDiscovering()) {
                    adapter.startDiscovery();
                }
            } catch (SecurityException e) {
                Log.e(str, "SecurityException starting classic discovery", e);
            }
        } else {
            Log.e(str, "Requires Bluetooth Scan permission for classic discovery");
        }
        MotoBudsBLEScanner motoBudsBLEScanner = this.z0;
        if (motoBudsBLEScanner == null) {
            Intrinsics.f("motoBudsBleScanner");
            throw null;
        }
        String str2 = MotoBudsBLEScanner.l;
        if (!((BluetoothManager) motoBudsBLEScanner.c.getValue()).getAdapter().isEnabled()) {
            Log.d(str2, "scanBluetoothDevices: adapter is off");
            return;
        }
        if (ContextCompat.a(motoBudsBLEScanner.a, "android.permission.BLUETOOTH_SCAN") != 0) {
            Log.d(str2, "scanBluetoothDevices: scan permission denied");
            return;
        }
        if (motoBudsBLEScanner.g) {
            Log.d(str2, "scanBluetoothDevices: scan already running");
            return;
        }
        Log.d(str2, "scanBluetoothDevices: ");
        new ScanSettings.Builder().setCallbackType(1).setScanMode(1).build();
        new ArrayList().add(new ScanFilter.Builder().setManufacturerData(8, new byte[0]).build());
        motoBudsBLEScanner.b().post(new v9(motoBudsBLEScanner, i));
        motoBudsBLEScanner.b().post(motoBudsBLEScanner.k);
        motoBudsBLEScanner.b().postDelayed(new v9(motoBudsBLEScanner, 2), 20000L);
    }
}
