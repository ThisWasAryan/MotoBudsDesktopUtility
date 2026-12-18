package com.motorola.motobuds.features;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.ParcelUuid;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import com.google.gson.Gson;
import com.motorola.motobuds.common.BudsAccentColorManager;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/features/FeaturesConfigManager;", "", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Singleton
@SourceDebugExtension
public final class FeaturesConfigManager {
    public final Context a;
    public volatile BudsFeaturesConfig b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/features/FeaturesConfigManager$Companion;", "", "", "TAG", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public FeaturesConfigManager(Context context) {
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    public final DeviceVariation a(BluetoothDevice bluetoothDevice) {
        ?? arrayList;
        ArrayList arrayListD = d(bluetoothDevice);
        if (arrayListD == null) {
            return null;
        }
        ParcelUuid[] uuids = bluetoothDevice.getUuids();
        int i = 0;
        if (uuids != null) {
            arrayList = new ArrayList(uuids.length);
            for (ParcelUuid parcelUuid : uuids) {
                arrayList.add(parcelUuid.toString());
            }
        } else {
            arrayList = EmptyList.f;
        }
        int size = arrayListD.size();
        while (i < size) {
            Object obj = arrayListD.get(i);
            i++;
            DeviceVariation deviceVariation = (DeviceVariation) obj;
            List<String> uuids2 = deviceVariation.getUuids();
            if (uuids2 == null || !uuids2.isEmpty()) {
                for (String str : uuids2) {
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            if (StringsKt.w((String) it.next(), str, true)) {
                                return g(deviceVariation);
                            }
                        }
                    }
                }
            }
        }
        DeviceVariation deviceVariation2 = (DeviceVariation) CollectionsKt.y(arrayListD);
        if (deviceVariation2 != null) {
            return g(deviceVariation2);
        }
        return null;
    }

    public final List b(String str) {
        List<DeviceVariation> devices;
        str.getClass();
        if (this.b == null) {
            f();
        }
        BudsFeaturesConfig budsFeaturesConfig = this.b;
        if (budsFeaturesConfig == null || (devices = budsFeaturesConfig.getDevices()) == null) {
            return EmptyList.f;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : devices) {
            if (StringsKt.w(((DeviceVariation) obj).getModelId(), str, true)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.o(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(g((DeviceVariation) obj2));
        }
        return arrayList2;
    }

    public final GestureConfig c(String str) {
        str.getClass();
        DeviceVariation deviceVariation = (DeviceVariation) CollectionsKt.y(b(str));
        if (deviceVariation != null) {
            return deviceVariation.getGestures();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.ArrayList] */
    public final ArrayList d(BluetoothDevice bluetoothDevice) {
        ?? arrayList;
        ArrayList arrayList2;
        List<DeviceVariation> devices;
        if (this.b == null) {
            f();
            if (this.b == null) {
                Log.e("FeaturesConfigManager", "getModelFamilyForDevice called but config is null. Initialization failed.");
                return null;
            }
        }
        if (ContextCompat.a(this.a, "android.permission.BLUETOOTH_CONNECT") != 0) {
            Log.e("FeaturesConfigManager", "BLUETOOTH_CONNECT permission not granted");
            return null;
        }
        ParcelUuid[] uuids = bluetoothDevice.getUuids();
        if (uuids != null) {
            arrayList = new ArrayList(uuids.length);
            for (ParcelUuid parcelUuid : uuids) {
                arrayList.add(parcelUuid.toString());
            }
        } else {
            arrayList = EmptyList.f;
        }
        for (Object obj : arrayList) {
            obj.getClass();
            String str = (String) obj;
            if (str.length() >= 8) {
                String strSubstring = str.substring(0, 8);
                try {
                    String strSubstring2 = strSubstring.substring(0, 2);
                    CharsKt.b(16);
                    long j = Long.parseLong(strSubstring2, 16);
                    String strSubstring3 = strSubstring.substring(2, 4);
                    CharsKt.b(16);
                    long j2 = Long.parseLong(strSubstring3, 16);
                    String strSubstring4 = strSubstring.substring(4, 6);
                    CharsKt.b(16);
                    String str2 = "XT" + j + j2 + "-" + Long.parseLong(strSubstring4, 16);
                    BudsFeaturesConfig budsFeaturesConfig = this.b;
                    if (budsFeaturesConfig == null || (devices = budsFeaturesConfig.getDevices()) == null) {
                        arrayList2 = null;
                    } else {
                        arrayList2 = new ArrayList();
                        for (Object obj2 : devices) {
                            if (Intrinsics.a(((DeviceVariation) obj2).getModelId(), str2)) {
                                arrayList2.add(obj2);
                            }
                        }
                    }
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        return arrayList2;
                    }
                } catch (NumberFormatException e) {
                    Log.w("FeaturesConfigManager", "Failed to parse model ID from UUID: ".concat(str), e);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.ArrayList] */
    public final boolean e(BluetoothDevice bluetoothDevice, int i) {
        ?? arrayList;
        DeviceVariation deviceVariation;
        bluetoothDevice.getClass();
        ArrayList arrayListD = d(bluetoothDevice);
        if (arrayListD != null) {
            ParcelUuid[] uuids = bluetoothDevice.getUuids();
            if (uuids != null) {
                arrayList = new ArrayList(uuids.length);
                for (ParcelUuid parcelUuid : uuids) {
                    arrayList.add(parcelUuid.toString());
                }
            } else {
                arrayList = EmptyList.f;
            }
            int size = arrayListD.size();
            int i2 = 0;
            loop1: while (true) {
                if (i2 >= size) {
                    deviceVariation = null;
                    break;
                }
                Object obj = arrayListD.get(i2);
                i2++;
                deviceVariation = (DeviceVariation) obj;
                List<String> uuids2 = deviceVariation.getUuids();
                if (uuids2 == null || !uuids2.isEmpty()) {
                    for (String str : uuids2) {
                        if (!arrayList.isEmpty()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                if (StringsKt.w((String) it.next(), str, true)) {
                                    break loop1;
                                }
                            }
                        }
                    }
                }
            }
            if (deviceVariation != null) {
                List<Integer> featureList = g(deviceVariation).getFeatureList();
                if (featureList != null && featureList.contains(Integer.valueOf(i))) {
                    return true;
                }
            } else {
                int size2 = arrayListD.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayListD.get(i3);
                    i3++;
                    List<Integer> featureList2 = g((DeviceVariation) obj2).getFeatureList();
                    if (featureList2 != null && featureList2.contains(Integer.valueOf(i))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void f() {
        BudsFeaturesConfig budsFeaturesConfig;
        if (this.b != null) {
            Log.i("FeaturesConfigManager", "Config already loaded.");
            return;
        }
        try {
            InputStream inputStreamOpen = this.a.getAssets().open("buds_features.json");
            inputStreamOpen.getClass();
            Charset charset = Charsets.a;
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, charset), 8192);
            try {
                String strA = TextStreamsKt.a(bufferedReader);
                bufferedReader.close();
                BudsFeaturesConfig budsFeaturesConfig2 = (BudsFeaturesConfig) new Gson().b(BudsFeaturesConfig.class, strA);
                File file = new File(this.a.getCacheDir(), "buds_features.json");
                if (file.exists()) {
                    charset.getClass();
                    InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
                    try {
                        String strA2 = TextStreamsKt.a(inputStreamReader);
                        inputStreamReader.close();
                        try {
                            budsFeaturesConfig = (BudsFeaturesConfig) new Gson().b(BudsFeaturesConfig.class, strA2);
                        } catch (Exception unused) {
                            budsFeaturesConfig = null;
                        }
                        if (budsFeaturesConfig != null && budsFeaturesConfig.getVersion().compareTo(budsFeaturesConfig2.getVersion()) >= 0) {
                            this.b = budsFeaturesConfig;
                            BudsFeaturesConfig budsFeaturesConfig3 = this.b;
                            Log.i("FeaturesConfigManager", "Loaded config from cache. Version: " + (budsFeaturesConfig3 != null ? budsFeaturesConfig3.getVersion() : null));
                            ConcurrentHashMap concurrentHashMap = BudsAccentColorManager.a;
                            BudsAccentColorManager.b(budsFeaturesConfig.getDevices());
                            return;
                        }
                        Log.i("FeaturesConfigManager", "Bundled asset (" + budsFeaturesConfig2.getVersion() + ") is newer than cache. Deleting stale cache.");
                        file.delete();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.a(inputStreamReader, th);
                            throw th2;
                        }
                    }
                }
                this.b = budsFeaturesConfig2;
                BudsFeaturesConfig budsFeaturesConfig4 = this.b;
                Log.i("FeaturesConfigManager", "Loaded config from bundled assets. Version: " + (budsFeaturesConfig4 != null ? budsFeaturesConfig4.getVersion() : null));
                ConcurrentHashMap concurrentHashMap2 = BudsAccentColorManager.a;
                BudsAccentColorManager.b(budsFeaturesConfig2.getDevices());
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.a(bufferedReader, th3);
                    throw th4;
                }
            }
        } catch (Exception e) {
            Log.e("FeaturesConfigManager", "FATAL: Could not load or parse buds_features.json", e);
        }
    }

    public final DeviceVariation g(DeviceVariation deviceVariation) {
        List<DeviceVariation> devices;
        String featureListParent = deviceVariation.getFeatureListParent();
        if (featureListParent != null) {
            Log.i("FeaturesConfigManager", "Device variation uses parent for feature list: ".concat(featureListParent));
            Log.d("FeaturesConfigManager", "Attempting to inherit features from parent: ".concat(featureListParent));
            List listN = StringsKt.N(featureListParent, new String[]{"/"}, 6);
            DeviceVariation deviceVariation2 = null;
            Object obj = null;
            deviceVariation2 = null;
            deviceVariation2 = null;
            if (listN.size() == 2) {
                String str = (String) listN.get(0);
                String str2 = (String) listN.get(1);
                BudsFeaturesConfig budsFeaturesConfig = this.b;
                if (budsFeaturesConfig != null && (devices = budsFeaturesConfig.getDevices()) != null) {
                    for (Object obj2 : devices) {
                        DeviceVariation deviceVariation3 = (DeviceVariation) obj2;
                        if (Intrinsics.a(deviceVariation3.getModelId(), str) && Intrinsics.a(deviceVariation3.getInternalName(), str2)) {
                            obj = obj2;
                            break;
                        }
                    }
                    deviceVariation2 = (DeviceVariation) obj;
                }
            }
            if (deviceVariation2 != null) {
                Log.i("FeaturesConfigManager", "Successfully inherited features from parent: ".concat(featureListParent));
                return DeviceVariation.copy$default(deviceVariation, null, null, null, null, null, null, null, null, null, null, deviceVariation2.getFeatureList(), deviceVariation2.getGestures(), null, null, false, false, false, false, deviceVariation2.getCustomAtCommands(), null, null, null, 3929087, null);
            }
            Log.e("FeaturesConfigManager", "Configuration error: Could not find parent variation at path: ".concat(featureListParent));
        }
        return deviceVariation;
    }
}
