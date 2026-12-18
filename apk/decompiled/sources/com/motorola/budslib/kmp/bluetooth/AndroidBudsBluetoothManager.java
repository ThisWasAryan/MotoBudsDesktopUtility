package com.motorola.budslib.kmp.bluetooth;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.content.Context;
import android.os.ParcelUuid;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.budslib.kmp.bluetooth.gatt.AndroidBudsGattTransport;
import com.motorola.budslib.kmp.bluetooth.spp.AndroidBudsSppTransport;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.budslib.kmp.utils.PlatformUtils;
import defpackage.j;
import defpackage.l;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import okio.Path;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/bluetooth/AndroidBudsBluetoothManager;", "Lcom/motorola/budslib/kmp/bluetooth/BudsBluetoothManager;", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidBudsBluetoothManager implements BudsBluetoothManager {
    public static final Companion n = new Companion();
    public static volatile AndroidBudsBluetoothManager o;
    public final Context a;
    public final String b;
    public final BluetoothAdapter c;
    public final SharedFlowImpl d;
    public final SharedFlow e;
    public final SharedFlow f;
    public final SharedFlow g;
    public final SharedFlow h;
    public final SharedFlow i;
    public final LinkedHashMap j;
    public final LinkedHashMap k;
    public final LinkedHashMap l;
    public final ConcurrentHashMap m;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/budslib/kmp/bluetooth/AndroidBudsBluetoothManager$Companion;", "", "Lcom/motorola/budslib/kmp/bluetooth/AndroidBudsBluetoothManager;", "instance", "Lcom/motorola/budslib/kmp/bluetooth/AndroidBudsBluetoothManager;", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public AndroidBudsBluetoothManager(Context context) {
        this.a = context;
        String str = Path.g;
        String absolutePath = context.getCacheDir().getAbsolutePath();
        absolutePath.getClass();
        PlatformUtils.a = Path.Companion.a(absolutePath, false);
        this.b = "AndroidBudsBluetoothManager";
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        this.c = defaultAdapter;
        if (defaultAdapter != null) {
            defaultAdapter.getBluetoothLeScanner();
        }
        SharedFlowImpl sharedFlowImplB = SharedFlowKt.b(0, 6);
        this.d = sharedFlowImplB;
        this.e = FlowKt.b(sharedFlowImplB);
        this.f = FlowKt.b(SharedFlowKt.b(0, 6));
        this.g = FlowKt.b(SharedFlowKt.b(0, 7));
        this.h = FlowKt.b(SharedFlowKt.b(0, 7));
        this.i = FlowKt.b(SharedFlowKt.b(0, 6));
        this.j = new LinkedHashMap();
        this.k = new LinkedHashMap();
        this.l = new LinkedHashMap();
        new ScanCallback() { // from class: com.motorola.budslib.kmp.bluetooth.AndroidBudsBluetoothManager$scanCallback$1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.collections.EmptyList] */
            /* JADX WARN: Type inference failed for: r1v1 */
            /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
            @Override // android.bluetooth.le.ScanCallback
            public final void onScanResult(int i, ScanResult scanResult) {
                ?? arrayList;
                List<ParcelUuid> serviceUuids;
                AndroidBudsBluetoothManager androidBudsBluetoothManager = this.a;
                LinkedHashMap linkedHashMap = androidBudsBluetoothManager.l;
                scanResult.getClass();
                BluetoothDevice device = scanResult.getDevice();
                String address = device.getAddress();
                address.getClass();
                String name = device.getName();
                int rssi = scanResult.getRssi();
                ScanRecord scanRecord = scanResult.getScanRecord();
                if (scanRecord == null || (serviceUuids = scanRecord.getServiceUuids()) == null) {
                    arrayList = EmptyList.f;
                } else {
                    arrayList = new ArrayList(CollectionsKt.o(serviceUuids, 10));
                    Iterator it = serviceUuids.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((ParcelUuid) it.next()).toString());
                    }
                }
                linkedHashMap.put(device.getAddress(), new CommonBluetoothDevice(address, name, rssi, (List) arrayList, (String) null, 112));
                androidBudsBluetoothManager.d.f(CollectionsKt.k0(linkedHashMap.values()));
            }
        };
        this.m = new ConcurrentHashMap();
    }

    public final BudsBluetoothTransport a(CommonBluetoothDevice commonBluetoothDevice) {
        BluetoothDevice remoteDevice;
        String strOptString;
        Object androidBudsGattTransport;
        Context context = this.a;
        commonBluetoothDevice.getClass();
        String str = commonBluetoothDevice.e;
        String str2 = commonBluetoothDevice.a;
        LinkedHashMap linkedHashMap = this.j;
        Object obj = linkedHashMap.get(str2);
        if (obj == null) {
            BluetoothAdapter bluetoothAdapter = this.c;
            if (bluetoothAdapter == null || (remoteDevice = bluetoothAdapter.getRemoteDevice(str2)) == null) {
                j.x(l.j("Invalid Bluetooth address: ", str2));
                return null;
            }
            try {
                InputStream inputStreamOpen = context.getAssets().open("buds_features.json");
                inputStreamOpen.getClass();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.a), 8192);
                try {
                    String strA = TextStreamsKt.a(bufferedReader);
                    bufferedReader.close();
                    JSONArray jSONArrayOptJSONArray = new JSONObject(strA).optJSONArray("devices");
                    if (jSONArrayOptJSONArray == null) {
                        strOptString = null;
                    } else {
                        int length = jSONArrayOptJSONArray.length();
                        int i = 0;
                        while (true) {
                            if (i < length) {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                                if (jSONObjectOptJSONObject != null) {
                                    String strOptString2 = jSONObjectOptJSONObject.optString("model_id");
                                    String strOptString3 = jSONObjectOptJSONObject.optString("hex_model_id");
                                    if (str == null || (!str.equalsIgnoreCase(strOptString2) && !str.equalsIgnoreCase(strOptString3))) {
                                    }
                                    strOptString = jSONObjectOptJSONObject.optString("transport_type");
                                    if (strOptString == null || strOptString.length() == 0) {
                                    }
                                }
                                i++;
                            }
                            strOptString = null;
                        }
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.a(bufferedReader, th);
                        throw th2;
                    }
                }
            } catch (Exception e) {
                Log.e("AndroidBudsBluetoothManager", "Error parsing buds_features.json", e);
            }
            String str3 = commonBluetoothDevice.b;
            StringBuilder sbT = l.t("getTransport resolved transportType=", strOptString, " for device: ", str2, " (name: ");
            sbT.append(str3);
            sbT.append(", modelId: ");
            sbT.append(str);
            sbT.append(")");
            BudsLogger.d(this.b, sbT.toString());
            Function1 function1 = (Function1) this.m.get(str2);
            Function1 function2 = function1 != null ? function1 : null;
            if (function2 == null || (androidBudsGattTransport = (BudsBluetoothTransport) function2.i(commonBluetoothDevice)) == null) {
                androidBudsGattTransport = Intrinsics.a(strOptString, "kmp_ble") ? new AndroidBudsGattTransport(context, commonBluetoothDevice) : new AndroidBudsSppTransport(remoteDevice, "fc9d9fe0-4899-11ee-be56-0242ac120002");
            }
            obj = androidBudsGattTransport;
            linkedHashMap.put(str2, obj);
        }
        return (BudsBluetoothTransport) obj;
    }
}
