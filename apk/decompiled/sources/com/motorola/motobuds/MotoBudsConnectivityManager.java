package com.motorola.motobuds;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.bluetooth.BluetoothProfile;
import android.companion.CompanionDeviceManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.work.ExistingWorkPolicy;
import androidx.work.OneTimeWorkRequest;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.WorkSpec;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.buds.core.database.entities.ScanBudsEntity;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.budslib.kmp.sdk.BudsStateListener;
import com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo;
import com.motorola.motobuds.MotoBudsConnectivityManager;
import com.motorola.motobuds.audioshare.AudioShareCleanupWorker;
import com.motorola.motobuds.clients.BudsStateListenerClient;
import com.motorola.motobuds.common.BluetoothUtils;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.features.BudsFeature;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.features.DeviceVariation;
import com.motorola.motobuds.interfaces.BudConnectionStateListener;
import com.motorola.motobuds.widget.WidgetUtil;
import defpackage.e3;
import defpackage.g8;
import defpackage.p9;
import defpackage.q;
import defpackage.r2;
import defpackage.w9;
import defpackage.x9;
import defpackage.y9;
import defpackage.z;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.inject.Singleton;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/MotoBudsConnectivityManager;", "", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Singleton
@SourceDebugExtension
public final class MotoBudsConnectivityManager {
    public static final String z;
    public final Context a;
    public BudsDatabaseManager b;
    public MotoBudsPreferencesManager c;
    public BluetoothUtils d;
    public DeviceClientImpl e;
    public BudsListenManager f;
    public BudsFeatureManager g;
    public final Lazy h;
    public final Lazy i = LazyKt.b(new p9(3));
    public final ContextScope j;
    public final HashSet k;
    public final ArrayList l;
    public final ArrayList m;
    public final ConcurrentHashMap n;
    public final ConcurrentHashMap o;
    public final Lazy p;
    public final ConcurrentHashMap q;
    public final ConcurrentHashMap r;
    public final ConcurrentHashMap s;
    public final ConcurrentHashMap t;
    public final MotoBudsConnectivityManager$mBudsStateListener$1 u;
    public z v;
    public final CopyOnWriteArrayList w;
    public Function1 x;
    public final MotoBudsConnectivityManager$mBluetoothStateReceiver$1 y;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0007R\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/motorola/motobuds/MotoBudsConnectivityManager$Companion;", "", "", "TAG", "Ljava/lang/String;", "", "MOTO_MANUFACTURER_ID", "I", "MOTO_ID", "MODEL_ID_LENGTH", "COLOR_DATA_LENGTH", "CAPABILITY_DATA_LENGTH", "BR_EDR_ADDRESS_LENGTH", "sppUUID", "PROFILE_BLE_GATT", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        boolean z2 = Logger.a;
        z = Logger.Companion.a();
    }

    /* JADX WARN: Type inference failed for: r2v19, types: [com.motorola.motobuds.MotoBudsConnectivityManager$mBudsStateListener$1] */
    /* JADX WARN: Type inference failed for: r2v21, types: [com.motorola.motobuds.MotoBudsConnectivityManager$mBluetoothStateReceiver$1] */
    public MotoBudsConnectivityManager(Context context) {
        this.a = context;
        final int i = 0;
        this.h = LazyKt.b(new Function0(this) { // from class: z9
            public final /* synthetic */ MotoBudsConnectivityManager g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = i;
                MotoBudsConnectivityManager motoBudsConnectivityManager = this.g;
                switch (i2) {
                    case 0:
                        return (BluetoothManager) motoBudsConnectivityManager.a.getSystemService(BluetoothManager.class);
                    default:
                        Object systemService = motoBudsConnectivityManager.a.getSystemService("companiondevice");
                        systemService.getClass();
                        return (CompanionDeviceManager) systemService;
                }
            }
        });
        DefaultScheduler defaultScheduler = Dispatchers.a;
        this.j = CoroutineScopeKt.a(DefaultIoScheduler.h);
        this.k = new HashSet();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.n = new ConcurrentHashMap();
        this.o = new ConcurrentHashMap();
        final int i2 = 1;
        this.p = LazyKt.b(new Function0(this) { // from class: z9
            public final /* synthetic */ MotoBudsConnectivityManager g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                MotoBudsConnectivityManager motoBudsConnectivityManager = this.g;
                switch (i3) {
                    case 0:
                        return (BluetoothManager) motoBudsConnectivityManager.a.getSystemService(BluetoothManager.class);
                    default:
                        Object systemService = motoBudsConnectivityManager.a.getSystemService("companiondevice");
                        systemService.getClass();
                        return (CompanionDeviceManager) systemService;
                }
            }
        });
        this.q = new ConcurrentHashMap();
        this.r = new ConcurrentHashMap();
        this.s = new ConcurrentHashMap();
        this.t = new ConcurrentHashMap();
        this.u = new BudsStateListener() { // from class: com.motorola.motobuds.MotoBudsConnectivityManager$mBudsStateListener$1
            @Override // com.motorola.budslib.kmp.sdk.BudsStateListener
            public final void b(CommonBluetoothDevice commonBluetoothDevice, BudsInfo budsInfo) {
                commonBluetoothDevice.getClass();
                budsInfo.getClass();
            }

            @Override // com.motorola.budslib.kmp.sdk.BudsStateListener
            public final void g(CommonBluetoothDevice commonBluetoothDevice) {
                commonBluetoothDevice.getClass();
                String str = MotoBudsConnectivityManager.z;
                String str2 = commonBluetoothDevice.a;
                Log.i(str, "[APP-CONN-FLOW] mBudsStateListener.onReady: device=" + str2);
                MotoBudsConnectivityManager motoBudsConnectivityManager = this.a;
                Context context2 = motoBudsConnectivityManager.a;
                motoBudsConnectivityManager.t.put(str2, 0);
                if (MotoBudsConnectivityManager.a(motoBudsConnectivityManager, str2)) {
                    motoBudsConnectivityManager.n(context2, str2, 999, 2);
                }
                motoBudsConnectivityManager.o(str2, true);
                WidgetUtil.j(context2, commonBluetoothDevice);
            }

            /* JADX WARN: Code duplicated, block: B:6:0x002c  */
            @Override // com.motorola.budslib.kmp.sdk.BudsStateListener
            public final void j(CommonBluetoothDevice commonBluetoothDevice, int i3, int i4) {
                int i5;
                Integer num;
                Integer num2;
                Integer num3;
                MotoBudsConnectivityManager motoBudsConnectivityManager = this.a;
                ConcurrentHashMap concurrentHashMap = motoBudsConnectivityManager.n;
                ConcurrentHashMap concurrentHashMap2 = motoBudsConnectivityManager.t;
                Context context2 = motoBudsConnectivityManager.a;
                commonBluetoothDevice.getClass();
                String str = MotoBudsConnectivityManager.z;
                String str2 = commonBluetoothDevice.a;
                StringBuilder sbQ = e3.q("[APP-CONN-FLOW] mBudsStateListener.onConnectStateChanged: device=", i3, str2, ", state=", ", reason=");
                sbQ.append(i4);
                Log.i(str, sbQ.toString());
                if (i3 == 0) {
                    i5 = 0;
                } else if (i3 == 1) {
                    i5 = 1;
                } else if (i3 != 2) {
                    i5 = 0;
                } else {
                    concurrentHashMap2.put(str2, 0);
                    i5 = 2;
                }
                boolean zA = MotoBudsConnectivityManager.a(motoBudsConnectivityManager, str2);
                if (zA) {
                    motoBudsConnectivityManager.n(context2, str2, 999, i5);
                }
                if (i5 != 0) {
                    if (i5 != 2) {
                        return;
                    }
                    motoBudsConnectivityManager.o(str2, true);
                    return;
                }
                if (!zA) {
                    Log.i(str, "[APP-CONN-FLOW] mBudsStateListener.onConnectStateChanged: SPP connection disconnected, checking to disconnect classic profiles.");
                    motoBudsConnectivityManager.e(context2, str2);
                    return;
                }
                Map map = (Map) concurrentHashMap.get(str2);
                int iIntValue = (map == null || (num3 = (Integer) map.get(2)) == null) ? 0 : num3.intValue();
                Map map2 = (Map) concurrentHashMap.get(str2);
                int iIntValue2 = (map2 == null || (num2 = (Integer) map2.get(1)) == null) ? 0 : num2.intValue();
                Map map3 = (Map) concurrentHashMap.get(str2);
                int iIntValue3 = (map3 == null || (num = (Integer) map3.get(22)) == null) ? 0 : num.intValue();
                if (iIntValue != 2 && iIntValue2 != 2 && iIntValue3 != 2) {
                    motoBudsConnectivityManager.e(context2, str2);
                    return;
                }
                Integer num4 = (Integer) concurrentHashMap2.get(str2);
                int iIntValue4 = num4 != null ? num4.intValue() : 0;
                if (iIntValue4 >= 3) {
                    Log.w(str, "[APP-CONN-FLOW] mBudsStateListener.onConnectStateChanged: Max consecutive rescue attempts reached for " + str2 + ". Aborting rescue to prevent loops.");
                    motoBudsConnectivityManager.e(context2, str2);
                    return;
                }
                int i6 = iIntValue4 + 1;
                concurrentHashMap2.put(str2, Integer.valueOf(i6));
                Log.i(str, "[APP-CONN-FLOW] mBudsStateListener.onConnectStateChanged: Control channel disconnected but audio profile is still active. Rescuing connection immediately (bypassing throttle, attempt " + i6 + ")...");
                MotoBudsConnectivityManager.f(motoBudsConnectivityManager, motoBudsConnectivityManager.i().b(str2), 2);
            }
        };
        this.w = new CopyOnWriteArrayList();
        this.y = new BroadcastReceiver() { // from class: com.motorola.motobuds.MotoBudsConnectivityManager$mBluetoothStateReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                String action = intent != null ? intent.getAction() : null;
                if (action != null && action.hashCode() == -1530327060 && action.equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                    Bundle extras = intent.getExtras();
                    Integer numValueOf = extras != null ? Integer.valueOf(extras.getInt("android.bluetooth.adapter.extra.STATE")) : null;
                    Log.d(MotoBudsConnectivityManager.z, "onReceive: BluetoothAdapter.ACTION_STATE_CHANGED state: " + numValueOf);
                    MotoBudsConnectivityManager motoBudsConnectivityManager = this.a;
                    if (motoBudsConnectivityManager.g().getAdapter().isEnabled()) {
                        motoBudsConnectivityManager.r();
                    }
                    ((Handler) motoBudsConnectivityManager.i.getValue()).post(new w9(motoBudsConnectivityManager, 2));
                }
            }
        };
    }

    public static final boolean a(MotoBudsConnectivityManager motoBudsConnectivityManager, String str) {
        ScanBudsEntity scanBudsEntityG = motoBudsConnectivityManager.i().g(str);
        String modelId = scanBudsEntityG != null ? scanBudsEntityG.getModelId() : null;
        if (modelId == null || modelId.length() == 0) {
            return false;
        }
        List listB = motoBudsConnectivityManager.k().t().b(modelId);
        if (listB.isEmpty()) {
            return false;
        }
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            if (Intrinsics.a(((DeviceVariation) it.next()).getTransportType(), "kmp_ble")) {
                return true;
            }
        }
        return false;
    }

    public static final void b(MotoBudsConnectivityManager motoBudsConnectivityManager) {
        Log.d(z, "updateBluetoothDeviceList: ");
        ArrayList arrayList = motoBudsConnectivityManager.l;
        arrayList.clear();
        ArrayList arrayList2 = motoBudsConnectivityManager.m;
        arrayList2.clear();
        Iterator it = motoBudsConnectivityManager.k.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            BluetoothDevice bluetoothDevice = (BluetoothDevice) next;
            motoBudsConnectivityManager.i();
            if (BluetoothUtils.h(bluetoothDevice)) {
                arrayList.add(bluetoothDevice);
            } else {
                arrayList2.add(bluetoothDevice);
            }
        }
        ((Handler) motoBudsConnectivityManager.i.getValue()).post(new w9(motoBudsConnectivityManager, 0));
    }

    public static void f(MotoBudsConnectivityManager motoBudsConnectivityManager, BluetoothDevice bluetoothDevice, int i) {
        boolean z2 = (i & 2) == 0;
        boolean z3 = (i & 4) == 0;
        Object objComputeIfAbsent = motoBudsConnectivityManager.s.computeIfAbsent(bluetoothDevice.getAddress(), new r2(3, new g8(28)));
        objComputeIfAbsent.getClass();
        synchronized (objComputeIfAbsent) {
            try {
                String str = z;
                Log.i(str, "[APP-CONN-FLOW] MotoBudsConnectivityManager.connectToBuds: device=" + bluetoothDevice.getAddress() + ", notify=" + z2 + ", force=" + z3);
                DeviceClientImpl deviceClientImplK = motoBudsConnectivityManager.k();
                String address = bluetoothDevice.getAddress();
                address.getClass();
                int iN = deviceClientImplK.n(address);
                if (iN == 1 || iN == 2) {
                    Log.i(str, "[APP-CONN-FLOW] MotoBudsConnectivityManager.connectToBuds: Ignored - already connected or connecting (state=" + iN + ") for " + bluetoothDevice.getAddress());
                    return;
                }
                Long l = (Long) motoBudsConnectivityManager.o.get(bluetoothDevice.getAddress());
                long jCurrentTimeMillis = System.currentTimeMillis() - (l != null ? l.longValue() : 0L);
                if (!z3 && jCurrentTimeMillis < 5000) {
                    Log.i(str, "[APP-CONN-FLOW] MotoBudsConnectivityManager.connectToBuds: Ignored - connection throttle active (last attempt was " + jCurrentTimeMillis + "ms ago) for " + bluetoothDevice.getAddress());
                    return;
                }
                motoBudsConnectivityManager.o.put(bluetoothDevice.getAddress(), Long.valueOf(System.currentTimeMillis()));
                BudsStateListenerClient budsStateListenerClient = BudsStateListenerClient.a;
                String address2 = bluetoothDevice.getAddress();
                address2.getClass();
                BudsStateListenerClient.a(address2, motoBudsConnectivityManager.u);
                if (ContextCompat.a(motoBudsConnectivityManager.a, "android.permission.BLUETOOTH_CONNECT") == 0) {
                    Set set = Utils.a;
                    Context context = motoBudsConnectivityManager.a;
                    String address3 = bluetoothDevice.getAddress();
                    address3.getClass();
                    if (Utils.k(context, address3)) {
                        Context context2 = motoBudsConnectivityManager.a;
                        try {
                            Log.d(str, "startCDMService: ");
                            context2.startService(new Intent(context2, (Class<?>) MotoBudBindCompanionService.class));
                        } catch (Exception e) {
                            Log.e(str, "error in startCDMService:", e);
                        }
                    }
                    String str2 = z;
                    Log.i(str2, "[APP-CONN-FLOW] MotoBudsConnectivityManager.connectToBuds: Invoking fetchUuidsWithSdp for " + bluetoothDevice.getAddress());
                    bluetoothDevice.fetchUuidsWithSdp();
                    Log.i(str2, "[APP-CONN-FLOW] MotoBudsConnectivityManager.connectToBuds: invoking mBudListenManager.initTwsLib for " + bluetoothDevice.getAddress());
                    BuildersKt.c(motoBudsConnectivityManager.j, null, null, new MotoBudsConnectivityManager$connectToBuds$1$1(motoBudsConnectivityManager, bluetoothDevice, null), 3);
                    if (z2) {
                        String address4 = bluetoothDevice.getAddress();
                        address4.getClass();
                        motoBudsConnectivityManager.o(address4, true);
                    }
                    motoBudsConnectivityManager.s();
                    motoBudsConnectivityManager.r();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void q(Context context) {
        OneTimeWorkRequest.Builder builder = new OneTimeWorkRequest.Builder(AudioShareCleanupWorker.class);
        WorkSpec workSpec = builder.c;
        workSpec.expedited = true;
        workSpec.outOfQuotaPolicy = OutOfQuotaPolicy.f;
        builder.d.add("AudioShareCleanup");
        OneTimeWorkRequest oneTimeWorkRequest = (OneTimeWorkRequest) builder.a();
        WorkManagerImpl workManagerImplC = WorkManagerImpl.c(context);
        workManagerImplC.getClass();
        workManagerImplC.a("AudioShareCleanup", ExistingWorkPolicy.f, oneTimeWorkRequest);
    }

    public final void c(BudConnectionStateListener budConnectionStateListener) {
        budConnectionStateListener.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = this.w;
        if (copyOnWriteArrayList.contains(budConnectionStateListener)) {
            return;
        }
        copyOnWriteArrayList.add(budConnectionStateListener);
        for (Map.Entry entry : this.q.entrySet()) {
            budConnectionStateListener.b((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue());
        }
        for (Map.Entry entry2 : this.r.entrySet()) {
            budConnectionStateListener.a((String) entry2.getKey(), ((Boolean) entry2.getValue()).booleanValue());
        }
    }

    public final void d(final BluetoothDevice bluetoothDevice, int i, final Function1 function1) {
        Context context = this.a;
        Object systemService = context.getSystemService("bluetooth");
        systemService.getClass();
        final BluetoothAdapter adapter = ((BluetoothManager) systemService).getAdapter();
        adapter.getProfileProxy(context, new BluetoothProfile.ServiceListener() { // from class: com.motorola.motobuds.MotoBudsConnectivityManager$checkProfile$profileListener$1
            @Override // android.bluetooth.BluetoothProfile.ServiceListener
            public final void onServiceConnected(int i2, BluetoothProfile bluetoothProfile) {
                BluetoothDevice bluetoothDevice2 = bluetoothDevice;
                int connectionState = bluetoothProfile != null ? bluetoothProfile.getConnectionState(bluetoothDevice2) : -1;
                Log.d(MotoBudsConnectivityManager.z, "checkProfile: onServiceConnected profile=" + i2 + ", device=" + bluetoothDevice2.getAddress() + ", state=" + connectionState);
                if (bluetoothProfile != null) {
                    function1.i(Integer.valueOf(bluetoothProfile.getConnectionState(bluetoothDevice2)));
                }
                adapter.closeProfileProxy(i2, bluetoothProfile);
            }

            @Override // android.bluetooth.BluetoothProfile.ServiceListener
            public final void onServiceDisconnected(int i2) {
            }
        }, i);
    }

    public final void e(Context context, String str) {
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        String str2 = z;
        Log.i(str2, "[APP-CONN-FLOW] MotoBudsConnectivityManager.checkToDisconnectProfile: address=" + str);
        boolean z2 = Logger.a;
        String strA = Logger.Companion.a();
        StringBuilder sb = new StringBuilder("current state map ");
        ConcurrentHashMap concurrentHashMap = this.n;
        sb.append(concurrentHashMap);
        Log.d(strA, sb.toString());
        Map map = (Map) concurrentHashMap.get(str);
        int iIntValue = (map == null || (num4 = (Integer) map.get(2)) == null) ? 0 : num4.intValue();
        Map map2 = (Map) concurrentHashMap.get(str);
        int iIntValue2 = (map2 == null || (num3 = (Integer) map2.get(1)) == null) ? 0 : num3.intValue();
        Map map3 = (Map) concurrentHashMap.get(str);
        int iIntValue3 = (map3 == null || (num2 = (Integer) map3.get(22)) == null) ? 0 : num2.intValue();
        Map map4 = (Map) concurrentHashMap.get(str);
        int iIntValue4 = (map4 == null || (num = (Integer) map4.get(999)) == null) ? 0 : num.intValue();
        if (iIntValue == 0 && iIntValue2 == 0 && iIntValue3 == 0 && iIntValue4 == 0) {
            Log.d(Logger.Companion.a(), "checkAllProfileDisconnected: All disconnected");
            concurrentHashMap.remove(str);
            BudsStateListenerClient budsStateListenerClient = BudsStateListenerClient.a;
            BudsStateListenerClient.c(str, this.u);
            this.q.remove(str);
            this.r.remove(str);
            this.t.remove(str);
            int iN = k().n(str);
            if (iN == 0 && iN != 3) {
                Log.i(str2, "[APP-CONN-FLOW] MotoBudsConnectivityManager.checkToDisconnectProfile: profile disconnected, triggering notifyBTProfileStateListener(false)");
                o(str, false);
                return;
            }
            Log.i(str2, "[APP-CONN-FLOW] MotoBudsConnectivityManager.checkToDisconnectProfile: profile disconnected, calling disconnectBuds");
            BluetoothDevice bluetoothDeviceB = i().b(str);
            Log.i(str2, "[APP-CONN-FLOW] MotoBudsConnectivityManager.disconnectBuds: device=" + bluetoothDeviceB.getAddress());
            if (ContextCompat.a(context, "android.permission.BLUETOOTH_CONNECT") == 0) {
                Log.d(Logger.Companion.a(), "device disconnected : " + bluetoothDeviceB.getName());
                if (i().c().isEmpty()) {
                    Log.i(str2, "[APP-CONN-FLOW] MotoBudsConnectivityManager.disconnectBuds: No connected devices left, unbinding twslib service");
                    k().d();
                } else {
                    Log.i(str2, "[APP-CONN-FLOW] MotoBudsConnectivityManager.disconnectBuds: Active connections exist, calling mDeviceClientImpl.disconnectBudsProfile");
                    Log.d(Logger.Companion.a(), "disconnecting spp from btstate receiver");
                    DeviceClientImpl deviceClientImplK = k();
                    Log.d(Logger.Companion.a(), "[disconnectBudsProfile] Called for device: " + bluetoothDeviceB + " (address=" + bluetoothDeviceB.getAddress() + ", name=" + bluetoothDeviceB.getName() + ")");
                    if (bluetoothDeviceB.getAddress() != null) {
                        String address = bluetoothDeviceB.getAddress();
                        address.getClass();
                        deviceClientImplK.c(address);
                    } else {
                        Log.d(Logger.Companion.a(), "[disconnectBudsProfile] Device or address is null, skipping");
                    }
                }
                String address2 = bluetoothDeviceB.getAddress();
                address2.getClass();
                o(address2, false);
                WidgetUtil.i(context);
            }
        }
    }

    public final BluetoothManager g() {
        return (BluetoothManager) this.h.getValue();
    }

    public final void h(BluetoothDevice bluetoothDevice, boolean z2) {
        Log.i(z, "[APP-CONN-FLOW] MotoBudsConnectivityManager.getDeviceProfileStates: device=" + bluetoothDevice.getAddress() + ", connectToBuds=" + z2);
        d(bluetoothDevice, 2, new x9(this, bluetoothDevice, z2, 2));
        d(bluetoothDevice, 22, new x9(this, bluetoothDevice, z2, 0));
    }

    public final BluetoothUtils i() {
        BluetoothUtils bluetoothUtils = this.d;
        if (bluetoothUtils != null) {
            return bluetoothUtils;
        }
        Intrinsics.f("mBluetoothUtils");
        throw null;
    }

    public final BudsDatabaseManager j() {
        BudsDatabaseManager budsDatabaseManager = this.b;
        if (budsDatabaseManager != null) {
            return budsDatabaseManager;
        }
        Intrinsics.f("mBudsDatabaseManager");
        throw null;
    }

    public final DeviceClientImpl k() {
        DeviceClientImpl deviceClientImpl = this.e;
        if (deviceClientImpl != null) {
            return deviceClientImpl;
        }
        Intrinsics.f("mDeviceClientImpl");
        throw null;
    }

    public final ArrayList l() {
        Log.d(z, "getScannedDevices: ");
        r();
        return new ArrayList(this.k);
    }

    public final void m(BluetoothDevice bluetoothDevice) {
        BuildersKt.c(this.j, null, null, new MotoBudsConnectivityManager$handleOrphanedDevice$1(this, bluetoothDevice, null), 3);
    }

    public final void n(Context context, String str, int i, int i2) {
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        context.getClass();
        str.getClass();
        StringBuilder sbQ = e3.q("[APP-CONN-FLOW] MotoBudsConnectivityManager.modifyDeviceStateMap: address=", i, str, ", profile=", ", profileState=");
        sbQ.append(i2);
        Log.i(z, sbQ.toString());
        boolean z2 = Logger.a;
        e3.s(i, i2, "modifyDeviceStateMap: profile ", " profile state ", Logger.Companion.a());
        r2 r2Var = new r2(4, new g8(29));
        ConcurrentHashMap concurrentHashMap = this.n;
        ((Map) concurrentHashMap.computeIfAbsent(str, r2Var)).put(Integer.valueOf(i), Integer.valueOf(i2));
        Map map = (Map) concurrentHashMap.get(str);
        int iIntValue = (map == null || (num4 = (Integer) map.get(2)) == null) ? 0 : num4.intValue();
        Map map2 = (Map) concurrentHashMap.get(str);
        int iIntValue2 = (map2 == null || (num3 = (Integer) map2.get(1)) == null) ? 0 : num3.intValue();
        Map map3 = (Map) concurrentHashMap.get(str);
        int iIntValue3 = (map3 == null || (num2 = (Integer) map3.get(22)) == null) ? 0 : num2.intValue();
        Map map4 = (Map) concurrentHashMap.get(str);
        int iIntValue4 = (map4 == null || (num = (Integer) map4.get(999)) == null) ? 0 : num.intValue();
        ContextScope contextScope = this.j;
        if ((iIntValue == 2 && iIntValue2 == 2) || iIntValue3 == 2 || iIntValue4 == 2) {
            BuildersKt.c(contextScope, null, null, new MotoBudsConnectivityManager$updateBudsUsage$1(this, str, true, null), 3);
        }
        if (iIntValue == 0 && iIntValue2 == 0 && iIntValue3 == 0 && iIntValue4 == 0) {
            BuildersKt.c(contextScope, null, null, new MotoBudsConnectivityManager$updateBudsUsage$1(this, str, false, null), 3);
        }
        e(context, str);
    }

    public final void o(String str, boolean z2) {
        str.getClass();
        ConcurrentHashMap concurrentHashMap = this.q;
        Boolean bool = (Boolean) concurrentHashMap.get(str);
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        boolean zContainsKey = concurrentHashMap.containsKey(str);
        String str2 = z;
        if (zContainsKey && zBooleanValue == z2) {
            Log.d(str2, "notifyBTProfileStateListener: ignored redundant notification state=" + z2 + " for " + str);
            return;
        }
        concurrentHashMap.put(str, Boolean.valueOf(z2));
        Log.d(str2, i().b(str) + " isConnected " + z2);
        BudsFeatureManager budsFeatureManager = this.g;
        if (budsFeatureManager == null) {
            Intrinsics.f("mBudsFeatureManager");
            throw null;
        }
        if (budsFeatureManager.f(i().f(i().b(str)).getModelId(), BudsFeature.AUDIO_SHARING, null) && !z2) {
            q(this.a);
        }
        ((Handler) this.i.getValue()).post(new q(this, 16, new y9(1, str, z2)));
        r();
    }

    public final void p(String str, boolean z2) {
        ConcurrentHashMap concurrentHashMap = this.r;
        Boolean bool = (Boolean) concurrentHashMap.get(str);
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        boolean zContainsKey = concurrentHashMap.containsKey(str);
        String str2 = z;
        if (zContainsKey && zBooleanValue == z2) {
            Log.d(str2, "notifyLeAudioStateListener: ignored redundant notification state=" + z2 + " for " + str);
            return;
        }
        concurrentHashMap.put(str, Boolean.valueOf(z2));
        Log.d(str2, "notifyLeAudioStateListener: state=" + z2 + ", device=" + str);
        ((Handler) this.i.getValue()).post(new q(this, 16, new y9(0, str, z2)));
        r();
    }

    public final void r() {
        String str = z;
        Log.d(str, "scanBluetoothDevices: ");
        int iA = ContextCompat.a(this.a, "android.permission.BLUETOOTH_CONNECT");
        ContextScope contextScope = this.j;
        if (iA == 0) {
            BuildersKt.c(contextScope, null, null, new MotoBudsConnectivityManager$checkScanDB$1(this, null), 3);
        } else {
            Log.d(str, "checkScanDB: Connect permission denied");
        }
        DefaultScheduler defaultScheduler = Dispatchers.a;
        BuildersKt.c(contextScope, DefaultIoScheduler.h, null, new MotoBudsConnectivityManager$scanBluetoothDevices$1(this, null), 2);
    }

    public final void s() {
        String str = z;
        Log.d(str, "updateScannedDatabase: ");
        if (ContextCompat.a(this.a, "android.permission.BLUETOOTH_CONNECT") != 0) {
            Log.d(str, "isDeviceBonded: connect permission denied");
        } else {
            BuildersKt.c(this.j, null, null, new MotoBudsConnectivityManager$updateScannedDatabase$2(this, null), 3);
        }
    }
}
