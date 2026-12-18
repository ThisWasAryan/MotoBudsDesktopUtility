package defpackage;

import android.app.ActivityManager;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.Intent;
import android.content.UriMatcher;
import android.os.Bundle;
import androidx.appfunctions.service.internal.AggregatedAppFunctionInvoker;
import androidx.compose.runtime.MutableIntState;
import androidx.core.content.ContextCompat;
import androidx.core.os.BundleCompat;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.CoroutineLiveData;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.InitializerViewModelFactory;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavBackStackEntryState;
import androidx.navigation.NavControllerViewModel;
import androidx.navigation.NavControllerViewModelKt;
import androidx.navigation.NavDeepLink;
import androidx.navigation.NavHostController;
import androidx.navigation.NavInflater;
import androidx.navigation.NavigatorProvider;
import androidx.navigation.fragment.DialogFragmentNavigator;
import androidx.navigation.fragment.FragmentNavigator;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.internal.NavControllerImpl;
import androidx.os.SavedStateReader;
import androidx.os.SavedStateReaderKt;
import androidx.room.BaseRoomConnectionManager;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import coil3.ImageLoader;
import coil3.RealImageLoader;
import coil3.disk.DiskCache;
import coil3.memory.EmptyStrongMemoryCache;
import coil3.memory.MemoryCache;
import coil3.memory.RealMemoryCache;
import coil3.memory.RealStrongMemoryCache;
import coil3.memory.RealWeakMemoryCache;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.analytics.AndroidFirmwareAnalyticsDeviceClient;
import com.motorola.buds.core.metrics.MetricsManager;
import com.motorola.buds.core.metrics.MetricsPlatformProxy;
import com.motorola.buds.core.prefs.MetricsPreferences;
import com.motorola.budslib.kmp.api.AndroidBudsClient;
import com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport;
import com.motorola.budslib.kmp.bluetooth.gatt.AndroidBudsGattTransport;
import com.motorola.dfulib.sdk.AndroidDfuTransport;
import com.motorola.motobuds.MotoBudsApplication;
import com.motorola.motobuds.MotoBudsBLEScanner;
import com.motorola.motobuds.R;
import com.motorola.motobuds.adapters.BondedDevicesAdapter;
import com.motorola.motobuds.appfunctions.deviceassistance.DeviceStateAppFunctions;
import com.motorola.motobuds.audioshare.MotoBudsAudioShareBLEScanner;
import com.motorola.motobuds.common.BluetoothUtils;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.provider.MotoBudsProvider;
import com.motorola.motobuds.ui.activity.BaseActivity;
import com.motorola.motobuds.ui.activity.PairingActivity;
import com.motorola.motobuds.ui.fragment.AddNewDeviceFragment;
import com.motorola.motobuds.ui.fragment.AudioSharerFragment;
import com.motorola.motobuds.ui.fragment.DevicesListFragment;
import com.motorola.motobuds.ui.fragment.FindMyBudsFragment;
import com.motorola.otalib.main.LibCussm;
import com.motorola.otalib.main.checkUpdate.CheckUpdateHandler;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.KTypeParameterBase;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Settings;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o implements Function0 {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ o(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    /* JADX WARN: Type inference failed for: r4v13, types: [m9] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MetricsManager metricsManager;
        Lazy lazy;
        Bundle[] bundleArr;
        ArrayList arrayList;
        String str;
        LifecycleRegistry f;
        switch (this.f) {
            case 0:
                AddNewDeviceFragment addNewDeviceFragment = (AddNewDeviceFragment) this.g;
                String str2 = AddNewDeviceFragment.G0;
                return (BluetoothManager) addNewDeviceFragment.d0().getSystemService(BluetoothManager.class);
            case 1:
                return AggregatedAppFunctionInvoker.supportedFunctionIds_delegate$lambda$0((AggregatedAppFunctionInvoker) this.g);
            case 2:
                AndroidBudsGattTransport androidBudsGattTransport = (AndroidBudsGattTransport) this.g;
                Iterator it = androidBudsGattTransport.j.iterator();
                while (it.hasNext()) {
                    ((BudsBluetoothTransport.Listener) it.next()).a();
                }
                AndroidDfuTransport androidDfuTransport = androidBudsGattTransport.k;
                if (androidDfuTransport != null) {
                    androidDfuTransport.a();
                }
                return Unit.a;
            case 3:
                return AndroidBudsClient.c.a(((AndroidFirmwareAnalyticsDeviceClient) this.g).a);
            case 4:
                return ArrayIteratorKt.a((Object[]) this.g);
            case 5:
                MutableIntState mutableIntState = (MutableIntState) this.g;
                int i = AudioSharerFragment.x0;
                mutableIntState.m(1);
                return Unit.a;
            case 6:
                BaseActivity baseActivity = (BaseActivity) this.g;
                String str3 = BaseActivity.N;
                return (BluetoothManager) baseActivity.getApplicationContext().getSystemService(BluetoothManager.class);
            case 7:
                BluetoothUtils bluetoothUtils = (BluetoothUtils) this.g;
                String str4 = BluetoothUtils.h;
                BudsFeatureManager budsFeatureManager = bluetoothUtils.b;
                if (budsFeatureManager != null) {
                    return budsFeatureManager.e();
                }
                Intrinsics.f("mBudsFeatureManager");
                throw null;
            case 8:
                Context contextS = ((BondedDevicesAdapter) this.g).c.s();
                if (contextS != null) {
                    return (BluetoothManager) contextS.getSystemService(BluetoothManager.class);
                }
                return null;
            case 9:
                BudsCore budsCore = (BudsCore) this.g;
                MetricsPreferences metricsPreferences = budsCore.f;
                MetricsPlatformProxy metricsPlatformProxy = new MetricsPlatformProxy();
                metricsPlatformProxy.a = "motoBuds";
                metricsPlatformProxy.b = "Android";
                synchronized (MetricsManager.p) {
                    metricsManager = MetricsManager.q;
                    if (metricsManager == null) {
                        metricsManager = new MetricsManager(budsCore, metricsPreferences, metricsPlatformProxy);
                        MetricsManager.q = metricsManager;
                    }
                    break;
                }
                return metricsManager;
            case 10:
                return CollectionsKt.G((Pair) this.g);
            case 11:
                ((Ref.BooleanRef) this.g).f = true;
                return Unit.a;
            case 12:
                return ((BaseRoomConnectionManager.DriverWrapper) this.g).a(":memory:");
            case 13:
                ((CoroutineLiveData) this.g).m = null;
                return Unit.a;
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                DevicesListFragment devicesListFragment = (DevicesListFragment) this.g;
                String str5 = DevicesListFragment.E0;
                if (devicesListFragment.D() && devicesListFragment.O != null) {
                    devicesListFragment.l0(new Intent(devicesListFragment.d0(), (Class<?>) PairingActivity.class));
                }
                return Unit.a;
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                ((FindMyBudsFragment) this.g).n0();
                return Unit.a;
            case 16:
                try {
                    return (List) ((Function0) this.g).invoke();
                } catch (SSLPeerUnverifiedException unused) {
                    return EmptyList.f;
                }
            case 17:
                Http2Connection http2Connection = (Http2Connection) this.g;
                Settings settings = Http2Connection.E;
                http2Connection.getClass();
                try {
                    http2Connection.B.g(2, 0, false);
                    break;
                } catch (IOException e) {
                    ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
                    http2Connection.a(errorCode, errorCode, e);
                }
                return Unit.a;
            case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                ImageLoader.Builder builder = (ImageLoader.Builder) this.g;
                MemoryCache.Builder builder2 = new MemoryCache.Builder();
                final Context context = builder.a;
                final double d = 0.2d;
                try {
                    Object objH = ContextCompat.h(context, ActivityManager.class);
                    objH.getClass();
                    if (((ActivityManager) objH).isLowRamDevice()) {
                        d = 0.15d;
                    }
                } catch (Exception unused2) {
                }
                if (0.0d > d || d > 1.0d) {
                    j.x("percent must be in the range [0.0, 1.0].");
                } else {
                    builder2.a = new Function0() { // from class: m9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int largeMemoryClass;
                            Context context2 = context;
                            try {
                                Object objH2 = ContextCompat.h(context2, ActivityManager.class);
                                objH2.getClass();
                                ActivityManager activityManager = (ActivityManager) objH2;
                                largeMemoryClass = (context2.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
                            } catch (Exception unused3) {
                                largeMemoryClass = 256;
                            }
                            return Long.valueOf((long) (d * ((long) largeMemoryClass) * 1048576));
                        }
                    };
                    RealWeakMemoryCache realWeakMemoryCache = new RealWeakMemoryCache();
                    m9 m9Var = builder2.a;
                    if (m9Var != null) {
                        long jLongValue = ((Number) m9Var.invoke()).longValue();
                        return new RealMemoryCache(jLongValue > 0 ? new RealStrongMemoryCache(jLongValue, realWeakMemoryCache) : new EmptyStrongMemoryCache(realWeakMemoryCache), realWeakMemoryCache);
                    }
                    j.m("maxSizeBytesFactory == null");
                }
                return null;
            case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                RoomDatabase roomDatabase = ((InvalidationTracker) this.g).a;
                return Boolean.valueOf(!roomDatabase.r() || roomDatabase.u());
            case 20:
                return ((KTypeParameterBase) this.g).f.f();
            case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                LibCussm libCussm = (LibCussm) this.g;
                return new CheckUpdateHandler(libCussm.e, libCussm.b, libCussm, libCussm.c);
            case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                DeviceStateAppFunctions deviceStateAppFunctions = ((MotoBudsApplication) this.g).h;
                if (deviceStateAppFunctions != null) {
                    return deviceStateAppFunctions;
                }
                Intrinsics.f("deviceStateAppFunctions");
                throw null;
            case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                return (BluetoothManager) ((MotoBudsAudioShareBLEScanner) this.g).a.getSystemService(BluetoothManager.class);
            case 24:
                return (BluetoothManager) ((MotoBudsBLEScanner) this.g).a.getSystemService(BluetoothManager.class);
            case 25:
                MotoBudsProvider motoBudsProvider = (MotoBudsProvider) this.g;
                UriMatcher uriMatcher = MotoBudsProvider.j;
                Context context2 = motoBudsProvider.getContext();
                if (context2 != null) {
                    return (BluetoothManager) context2.getSystemService(BluetoothManager.class);
                }
                return null;
            case 26:
                return ((NavBackStackEntry) this.g).m.b();
            case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                String str6 = (String) this.g;
                NavDeepLink.Builder builder3 = new NavDeepLink.Builder();
                builder3.a = str6;
                return new NavDeepLink(builder3.a, builder3.b, builder3.c);
            case 28:
                Class<Bundle> cls = Bundle.class;
                NavHostFragment navHostFragment = (NavHostFragment) this.g;
                Context contextS2 = navHostFragment.s();
                if (contextS2 != null) {
                    NavHostController navHostController = new NavHostController(contextS2);
                    Lazy lazy2 = navHostController.h;
                    NavControllerImpl navControllerImpl = navHostController.b;
                    h4 h4Var = navControllerImpl.s;
                    NavigatorProvider navigatorProvider = navControllerImpl.t;
                    LifecycleOwner lifecycleOwner = navControllerImpl.o;
                    if (navHostFragment != lifecycleOwner) {
                        if (lifecycleOwner != null && (f = lifecycleOwner.getK()) != null) {
                            f.c(h4Var);
                        }
                        navControllerImpl.o = navHostFragment;
                        navHostFragment.Y.a(h4Var);
                    }
                    ViewModelStore viewModelStoreN = navHostFragment.n();
                    NavControllerViewModel navControllerViewModel = navControllerImpl.p;
                    InitializerViewModelFactory initializerViewModelFactory = NavControllerViewModelKt.a;
                    CreationExtras.Empty empty = CreationExtras.Empty.b;
                    initializerViewModelFactory.getClass();
                    empty.getClass();
                    if (!Intrinsics.a(navControllerViewModel, (NavControllerViewModel) new ViewModelProvider(viewModelStoreN, initializerViewModelFactory, empty).a(Reflection.a(NavControllerViewModel.class)))) {
                        if (navControllerImpl.f.isEmpty()) {
                            initializerViewModelFactory.getClass();
                            empty.getClass();
                            navControllerImpl.p = (NavControllerViewModel) new ViewModelProvider(viewModelStoreN, initializerViewModelFactory, empty).a(Reflection.a(NavControllerViewModel.class));
                        } else {
                            j.m("ViewModelStore should be set before setGraph call");
                        }
                    }
                    Context contextD0 = navHostFragment.d0();
                    FragmentManager fragmentManagerR = navHostFragment.r();
                    fragmentManagerR.getClass();
                    navigatorProvider.a(new DialogFragmentNavigator(contextD0, fragmentManagerR));
                    Context contextD1 = navHostFragment.d0();
                    FragmentManager fragmentManagerR2 = navHostFragment.r();
                    fragmentManagerR2.getClass();
                    int i2 = navHostFragment.D;
                    if (i2 == 0 || i2 == -1) {
                        i2 = R.id.nav_host_fragment_container;
                    }
                    navigatorProvider.a(new FragmentNavigator(contextD1, fragmentManagerR2, i2));
                    Bundle bundleA = navHostFragment.c0.b.a("android-support-nav:fragment:navControllerState");
                    if (bundleA != null) {
                        bundleA.setClassLoader(contextS2.getClassLoader());
                        String str7 = "android-support-nav:controller:backStackStates:";
                        LinkedHashMap linkedHashMap = navControllerImpl.n;
                        navControllerImpl.d = bundleA.containsKey("android-support-nav:controller:navigatorState") ? SavedStateReader.i("android-support-nav:controller:navigatorState", bundleA) : null;
                        if (bundleA.containsKey("android-support-nav:controller:backStack")) {
                            ArrayList arrayListB = BundleCompat.b(bundleA, "android-support-nav:controller:backStack", JvmClassMappingKt.a(Reflection.a(cls)));
                            if (arrayListB == null) {
                                SavedStateReaderKt.a("android-support-nav:controller:backStack");
                                throw null;
                            }
                            bundleArr = (Bundle[]) arrayListB.toArray(new Bundle[0]);
                        } else {
                            bundleArr = null;
                        }
                        navControllerImpl.e = bundleArr;
                        linkedHashMap.clear();
                        if (bundleA.containsKey("android-support-nav:controller:backStackDestIds") && bundleA.containsKey("android-support-nav:controller:backStackIds")) {
                            int[] iArrG = SavedStateReader.g("android-support-nav:controller:backStackDestIds", bundleA);
                            ArrayList arrayListL = SavedStateReader.l("android-support-nav:controller:backStackIds", bundleA);
                            int length = iArrG.length;
                            int i3 = 0;
                            int i4 = 0;
                            while (i3 < length) {
                                int i5 = i4 + 1;
                                Class<Bundle> cls2 = cls;
                                int[] iArr = iArrG;
                                Lazy lazy3 = lazy2;
                                int i6 = length;
                                navControllerImpl.m.put(Integer.valueOf(iArrG[i3]), !Intrinsics.a(arrayListL.get(i4), "") ? (String) arrayListL.get(i4) : null);
                                i3++;
                                iArrG = iArr;
                                lazy2 = lazy3;
                                i4 = i5;
                                cls = cls2;
                                length = i6;
                            }
                        }
                        Class<Bundle> cls3 = cls;
                        lazy = lazy2;
                        if (bundleA.containsKey("android-support-nav:controller:backStackStates")) {
                            ArrayList arrayListL2 = SavedStateReader.l("android-support-nav:controller:backStackStates", bundleA);
                            int size = arrayListL2.size();
                            int i7 = 0;
                            while (i7 < size) {
                                Object obj = arrayListL2.get(i7);
                                i7++;
                                String str8 = (String) obj;
                                if (bundleA.containsKey(str7 + str8)) {
                                    String strJ = l.j(str7, str8);
                                    ArrayList arrayListB2 = BundleCompat.b(bundleA, strJ, JvmClassMappingKt.a(Reflection.a(cls3)));
                                    if (arrayListB2 == null) {
                                        SavedStateReaderKt.a(strJ);
                                        throw null;
                                    }
                                    ArrayDeque arrayDeque = new ArrayDeque(arrayListB2.size());
                                    int size2 = arrayListB2.size();
                                    int i8 = 0;
                                    while (i8 < size2) {
                                        Object obj2 = arrayListB2.get(i8);
                                        i8++;
                                        arrayDeque.addLast(new NavBackStackEntryState((Bundle) obj2));
                                        arrayListL2 = arrayListL2;
                                        str7 = str7;
                                    }
                                    arrayList = arrayListL2;
                                    str = str7;
                                    linkedHashMap.put(str8, arrayDeque);
                                } else {
                                    arrayList = arrayListL2;
                                    str = str7;
                                }
                                arrayListL2 = arrayList;
                                str7 = str;
                            }
                        }
                        boolean z = bundleA.getBoolean("android-support-nav:controller:deepLinkHandled", false);
                        Boolean boolValueOf = (z || !bundleA.getBoolean("android-support-nav:controller:deepLinkHandled", true)) ? Boolean.valueOf(z) : null;
                        navHostController.e = boolValueOf != null ? boolValueOf.booleanValue() : false;
                    } else {
                        lazy = lazy2;
                    }
                    navHostFragment.c0.b.c("android-support-nav:fragment:navControllerState", new i4(4, navHostController));
                    Bundle bundleA2 = navHostFragment.c0.b.a("android-support-nav:fragment:graphId");
                    if (bundleA2 != null) {
                        navHostFragment.j0 = bundleA2.getInt("android-support-nav:fragment:graphId");
                    }
                    navHostFragment.c0.b.c("android-support-nav:fragment:graphId", new i4(5, navHostFragment));
                    int i9 = navHostFragment.j0;
                    if (i9 != 0) {
                        navControllerImpl.r(((NavInflater) lazy.getValue()).b(i9), null);
                    } else {
                        Bundle bundle = navHostFragment.l;
                        int i10 = bundle != null ? bundle.getInt("android-support-nav:fragment:graphId") : 0;
                        Bundle bundle2 = bundle != null ? bundle.getBundle("android-support-nav:fragment:startDestinationArgs") : null;
                        if (i10 != 0) {
                            navControllerImpl.r(((NavInflater) lazy.getValue()).b(i10), bundle2);
                        }
                    }
                    return navHostController;
                }
                j.m("NavController cannot be created before the fragment is attached");
                return null;
            default:
                return (DiskCache) ((RealImageLoader) this.g).a.d.getValue();
        }
    }
}
