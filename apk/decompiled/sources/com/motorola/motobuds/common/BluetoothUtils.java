package com.motorola.motobuds.common;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.ParcelUuid;
import android.util.Log;
import android.util.SparseArray;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.MutableLiveData;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.buds.core.database.entities.ScanBudsEntity;
import com.motorola.motobuds.features.BudsFeatureManager;
import defpackage.e3;
import defpackage.o;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Singleton;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/common/BluetoothUtils;", "", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Singleton
@SourceDebugExtension
public final class BluetoothUtils {
    public static final String h;
    public final Context a;
    public BudsFeatureManager b;
    public final Lazy c = LazyKt.b(new o(7, this));
    public final ContextScope d;
    public final BluetoothManager e;
    public BudsDatabaseManager f;
    public final MutableLiveData g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/motorola/motobuds/common/BluetoothUtils$Companion;", "", "", "MOTO_MANUFACTURER_ID", "I", "MOTO_ID", "MODEL_ID_LENGTH", "COLOR_DATA_LENGTH", "CAPABILITY_DATA_LENGTH", "BR_EDR_ADDRESS_LENGTH", "", "TAG", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
    }

    static {
        boolean z = Logger.a;
        h = Logger.Companion.a();
    }

    public BluetoothUtils(Context context) {
        this.a = context;
        DefaultScheduler defaultScheduler = Dispatchers.a;
        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.h;
        JobImpl jobImplA = JobKt.a();
        defaultIoScheduler.getClass();
        this.d = CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c(defaultIoScheduler, jobImplA));
        Object systemService = context.getSystemService("bluetooth");
        systemService.getClass();
        this.e = (BluetoothManager) systemService;
        this.g = new MutableLiveData();
        new ScanCallback() { // from class: com.motorola.motobuds.common.BluetoothUtils$mScanCallback$1
            @Override // android.bluetooth.le.ScanCallback
            public final void onScanResult(int i, ScanResult scanResult) {
                String address;
                CharSequence charSequence;
                CharSequence charSequence2;
                CharSequence charSequence3;
                scanResult.getClass();
                super.onScanResult(i, scanResult);
                boolean z = Logger.a;
                Log.d(Logger.Companion.a(), "scan result - " + scanResult);
                ScanRecord scanRecord = scanResult.getScanRecord();
                SparseArray<byte[]> manufacturerSpecificData = scanRecord != null ? scanRecord.getManufacturerSpecificData() : null;
                if (manufacturerSpecificData != null) {
                    byte[] bArr = manufacturerSpecificData.get(8);
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                    Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                    if ((bArr == null || bArr.length != 4) && (bArr == null || bArr.length != 11)) {
                        Log.d(Logger.Companion.a(), "buds data doesn't match moto buds data");
                    } else {
                        Log.d(Logger.Companion.a(), "buds data matches moto buds data length");
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 3);
                        bArrCopyOfRange.getClass();
                        objectRef.f = "XT" + ((int) bArrCopyOfRange[0]) + ((int) bArrCopyOfRange[1]) + "-" + ((int) bArrCopyOfRange[2]);
                        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, 3, 4);
                        bArrCopyOfRange2.getClass();
                        objectRef2.f = String.valueOf((int) bArrCopyOfRange2[0]);
                        e3.y("buds data size is : ", bArr.length, Logger.Companion.a());
                        if (bArr.length > 4) {
                            byte[] bArrCopyOfRange3 = Arrays.copyOfRange(bArr, 4, 5);
                            bArrCopyOfRange3.getClass();
                            objectRef3.f = String.valueOf((int) bArrCopyOfRange3[0]);
                            byte[] bArrCopyOfRange4 = Arrays.copyOfRange(bArr, 5, 11);
                            bArrCopyOfRange4.getClass();
                            StringBuilder sb = new StringBuilder(bArrCopyOfRange4.length * 2);
                            int i2 = 0;
                            for (byte b : bArrCopyOfRange4) {
                                sb.append(String.format("%02X", Byte.valueOf(b)));
                                i2++;
                                if (i2 < bArrCopyOfRange4.length) {
                                    sb.append(":");
                                }
                            }
                            if (sb.length() < 6) {
                                sb.append(new String(new char[6 - sb.length()]).replace((char) 0, '0'));
                            }
                            objectRef4.f = sb.toString();
                        }
                    }
                    boolean z2 = Logger.a;
                    Log.d(Logger.Companion.a(), "model id = " + objectRef.f + ", colourId = " + objectRef2.f + ", capability = " + objectRef3.f + ", public address = " + objectRef4.f);
                    CharSequence charSequence4 = (CharSequence) objectRef.f;
                    if (charSequence4 == null || charSequence4.length() == 0 || scanResult.getDevice() == null || (address = scanResult.getDevice().getAddress()) == null || address.length() == 0 || (charSequence = (CharSequence) objectRef4.f) == null || StringsKt.B(charSequence) || (charSequence2 = (CharSequence) objectRef2.f) == null || StringsKt.B(charSequence2) || (charSequence3 = (CharSequence) objectRef3.f) == null || StringsKt.B(charSequence3)) {
                        return;
                    }
                    BluetoothUtils bluetoothUtils = this.a;
                    BuildersKt.c(bluetoothUtils.d, null, null, new BluetoothUtils$mScanCallback$1$onScanResult$1(bluetoothUtils, objectRef4, scanResult, objectRef3, objectRef, objectRef2, null), 3);
                }
            }
        };
    }

    public static String d(Context context) {
        Object systemService = context.getSystemService("audio");
        systemService.getClass();
        AudioDeviceInfo[] devices = ((AudioManager) systemService).getDevices(2);
        devices.getClass();
        String str = null;
        String str2 = null;
        for (AudioDeviceInfo audioDeviceInfo : devices) {
            int type = audioDeviceInfo.getType();
            String address = audioDeviceInfo.getAddress();
            address.getClass();
            if (address.length() != 0) {
                String str3 = h;
                if (type == 8) {
                    Log.d(str3, "getCurrentActiveBluetoothDevice: Found A2DP device: " + ((Object) audioDeviceInfo.getProductName()) + " at " + address);
                    str = address;
                } else if (type == 26) {
                    Log.d(str3, "getCurrentActiveBluetoothDevice: Found LE Audio device: " + ((Object) audioDeviceInfo.getProductName()) + " at " + address);
                    str2 = address;
                }
            }
        }
        if (str != null) {
            return str;
        }
        if (str2 != null) {
            return str2;
        }
        return null;
    }

    public static boolean h(BluetoothDevice bluetoothDevice) {
        String str = h;
        try {
            Method method = bluetoothDevice.getClass().getMethod("isConnected", null);
            method.getClass();
            Object objInvoke = method.invoke(bluetoothDevice, null);
            objInvoke.getClass();
            boolean zBooleanValue = ((Boolean) objInvoke).booleanValue();
            Log.d(str, "isConnected: " + bluetoothDevice + " " + zBooleanValue);
            return zBooleanValue;
        } catch (Exception e) {
            Log.e(str, "isConnected failed for device: " + bluetoothDevice, e);
            return false;
        }
    }

    public static boolean i(BluetoothDevice bluetoothDevice) {
        boolean z = Logger.a;
        String strA = Logger.Companion.a();
        String address = bluetoothDevice.getAddress();
        boolean z2 = bluetoothDevice.getBondState() == 12;
        Log.d(strA, "device bonded address " + address + " isBonded " + z2 + " current bond state" + bluetoothDevice.getBondState());
        return bluetoothDevice.getBondState() == 12;
    }

    public final String a(ParcelUuid[] parcelUuidArr) {
        BudsFeatureManager budsFeatureManager = this.b;
        if (budsFeatureManager == null) {
            Intrinsics.f("mBudsFeatureManager");
            throw null;
        }
        List<String> listE = budsFeatureManager.e();
        ArrayList arrayList = new ArrayList(parcelUuidArr.length);
        for (ParcelUuid parcelUuid : parcelUuidArr) {
            arrayList.add(parcelUuid.toString());
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str = (String) obj;
            if (!listE.isEmpty()) {
                Iterator it = listE.iterator();
                while (it.hasNext()) {
                    if (StringsKt.w((String) it.next(), str, true)) {
                        return str;
                    }
                }
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            String str2 = (String) obj2;
            if (str2.length() >= 6 && !listE.isEmpty()) {
                for (String str3 : listE) {
                    if (str3.length() >= 6 && str3.substring(0, 6).equalsIgnoreCase(str2.substring(0, 6))) {
                        return str2;
                    }
                }
            }
        }
        return null;
    }

    public final BluetoothDevice b(String str) {
        BluetoothDevice remoteDevice = this.e.getAdapter().getRemoteDevice(str);
        remoteDevice.getClass();
        return remoteDevice;
    }

    public final ArrayList c() {
        if (ContextCompat.a(this.a, "android.permission.BLUETOOTH_CONNECT") != 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (BluetoothDevice bluetoothDevice : this.e.getAdapter().getBondedDevices()) {
            bluetoothDevice.getClass();
            if (j(bluetoothDevice) && h(bluetoothDevice)) {
                arrayList.add(bluetoothDevice);
            }
        }
        return arrayList;
    }

    public final ArrayList e() {
        BluetoothManager bluetoothManager = this.e;
        if (bluetoothManager == null || bluetoothManager.getAdapter() == null || ContextCompat.a(this.a, "android.permission.BLUETOOTH_CONNECT") != 0) {
            return null;
        }
        Set<BluetoothDevice> bondedDevices = bluetoothManager.getAdapter().getBondedDevices();
        if (bondedDevices == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (BluetoothDevice bluetoothDevice : bondedDevices) {
            bluetoothDevice.getClass();
            arrayList.add(bluetoothDevice);
        }
        return arrayList;
    }

    public final ScanBudsEntity f(BluetoothDevice bluetoothDevice) {
        Pair pair;
        bluetoothDevice.getClass();
        ScanBudsEntity scanBudsEntity = new ScanBudsEntity("", "", AssetManagerUtil.MODEL.e.b, "", "", "");
        if (ContextCompat.a(this.a, "android.permission.BLUETOOTH_CONNECT") == 0) {
            ParcelUuid[] uuids = bluetoothDevice.getUuids();
            if (uuids == null) {
                uuids = new ParcelUuid[0];
            }
            String strA = a(uuids);
            if (strA != null) {
                String str = (String) CollectionsKt.y(StringsKt.N(strA, new String[]{"-"}, 6));
                if (str == null || str.length() < 8) {
                    pair = null;
                } else {
                    try {
                        String strSubstring = str.substring(0, 2);
                        CharsKt.b(16);
                        long j = Long.parseLong(strSubstring, 16);
                        String strSubstring2 = str.substring(2, 4);
                        CharsKt.b(16);
                        long j2 = Long.parseLong(strSubstring2, 16);
                        String strSubstring3 = str.substring(4, 6);
                        CharsKt.b(16);
                        String str2 = "XT" + j + j2 + "-" + Long.parseLong(strSubstring3, 16);
                        String strSubstring4 = str.substring(6, 8);
                        CharsKt.b(16);
                        pair = new Pair(str2, String.valueOf(Long.parseLong(strSubstring4, 16)));
                    } catch (NumberFormatException e) {
                        Log.e(h, "Error parsing model/color ID from UUID: ".concat(strA), e);
                        pair = null;
                    }
                }
                if (pair != null) {
                    return ScanBudsEntity.copy$default(scanBudsEntity, null, null, (String) pair.f, (String) pair.g, null, null, 51, null);
                }
            }
        }
        return scanBudsEntity;
    }

    public final ScanBudsEntity g(String str) {
        str.getClass();
        if (ContextCompat.a(this.a, "android.permission.BLUETOOTH_CONNECT") == 0) {
            try {
                BluetoothDevice remoteDevice = this.e.getAdapter().getRemoteDevice(str);
                remoteDevice.getClass();
                return f(remoteDevice);
            } catch (IllegalArgumentException unused) {
                Log.e(h, "Invalid Bluetooth address provided: ".concat(str));
            }
        }
        return null;
    }

    public final boolean j(BluetoothDevice bluetoothDevice) {
        if (ContextCompat.a(this.a, "android.permission.BLUETOOTH_CONNECT") != 0) {
            return false;
        }
        try {
            ParcelUuid[] uuids = bluetoothDevice.getUuids();
            return (uuids == null || a(uuids) == null) ? false : true;
        } catch (Exception unused) {
            return false;
        }
    }
}
