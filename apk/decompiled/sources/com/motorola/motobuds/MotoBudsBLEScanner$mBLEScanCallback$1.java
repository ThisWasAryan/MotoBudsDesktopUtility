package com.motorola.motobuds;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.os.ParcelUuid;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.core.content.ContextCompat;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.data.BTDeviceDetails;
import com.motorola.motobuds.features.BudsFeatureManager;
import defpackage.g8;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/motorola/motobuds/MotoBudsBLEScanner$mBLEScanCallback$1", "Landroid/bluetooth/le/ScanCallback;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MotoBudsBLEScanner$mBLEScanCallback$1 extends ScanCallback {
    public static final /* synthetic */ int b = 0;
    public final /* synthetic */ MotoBudsBLEScanner a;

    public MotoBudsBLEScanner$mBLEScanCallback$1(MotoBudsBLEScanner motoBudsBLEScanner) {
        this.a = motoBudsBLEScanner;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:59:0x0180  */
    /* JADX WARN: Code duplicated, block: B:64:0x0192 A[PHI: r1
  0x0192: PHI (r1v5 java.lang.String) = (r1v4 java.lang.String), (r1v6 java.lang.String) binds: [B:60:0x0188, B:62:0x018e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x0195  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:71:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:76:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x008b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:? A[LOOP:1: B:32:0x006e->B:78:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    @Override // android.bluetooth.le.ScanCallback
    public final void onScanResult(int i, ScanResult scanResult) {
        ScanRecord scanRecord;
        byte[] manufacturerSpecificData;
        ScanRecord scanRecord2;
        String str;
        String strJ;
        String strSubstring;
        int length;
        ArrayList arrayList;
        int i2;
        MotoBudsBLEScanner motoBudsBLEScanner;
        BudsFeatureManager budsFeatureManager;
        BluetoothDevice remoteDevice;
        String str2;
        String strValueOf;
        BTDeviceDetails bTDeviceDetails;
        String alias;
        int i3;
        int i4;
        Map<ParcelUuid, byte[]> serviceData;
        Set<ParcelUuid> setKeySet;
        Set<ParcelUuid> set;
        Iterator<T> it;
        String string;
        List<ParcelUuid> serviceUuids;
        if (scanResult == null || (scanRecord = scanResult.getScanRecord()) == null || (manufacturerSpecificData = scanRecord.getManufacturerSpecificData(8)) == null) {
            return;
        }
        ScanRecord scanRecord3 = scanResult.getScanRecord();
        if (scanRecord3 == null || (serviceUuids = scanRecord3.getServiceUuids()) == null || serviceUuids.isEmpty()) {
            scanRecord2 = scanResult.getScanRecord();
            if (scanRecord2 != null && (serviceData = scanRecord2.getServiceData()) != null && (setKeySet = serviceData.keySet()) != null) {
                set = setKeySet;
                if ((set instanceof Collection) || !set.isEmpty()) {
                    it = set.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            string = ((ParcelUuid) it.next()).getUuid().toString();
                            string.getClass();
                            if (StringsKt.m(string, "9fe0", true)) {
                            }
                        }
                    }
                }
            }
            str = "";
            strJ = ArraysKt.J(manufacturerSpecificData, "", new g8(27), 30);
            if (strJ.length() >= 22) {
                Log.e(MotoBudsBLEScanner.l, "Unknown device");
                return;
            }
            strSubstring = strJ.substring(10, 22);
            length = strSubstring.length();
            arrayList = new ArrayList((length / 2) + (length % 2 == 0 ? 0 : 1));
            i2 = 0;
            while (i2 >= 0 && i2 < length) {
                i3 = i2 + 2;
                if (i3 >= 0 || i3 > length) {
                    i4 = length;
                } else {
                    i4 = i3;
                }
                CharSequence charSequenceSubSequence = strSubstring.subSequence(i2, i4);
                charSequenceSubSequence.getClass();
                arrayList.add(charSequenceSubSequence.toString());
                i2 = i3;
            }
            String strD = CollectionsKt.D(arrayList, ":", null, null, null, 62);
            motoBudsBLEScanner = this.a;
            LinkedHashMap linkedHashMap = motoBudsBLEScanner.h;
            budsFeatureManager = motoBudsBLEScanner.b;
            linkedHashMap.put(strD, Long.valueOf(System.currentTimeMillis()));
            remoteDevice = ((BluetoothManager) motoBudsBLEScanner.c.getValue()).getAdapter().getRemoteDevice(strD);
            remoteDevice.getClass();
            String strSubstring2 = strJ.substring(0, 2);
            CharsKt.b(16);
            long j = Long.parseLong(strSubstring2, 16);
            String strSubstring3 = strJ.substring(2, 4);
            CharsKt.b(16);
            long j2 = Long.parseLong(strSubstring3, 16);
            String strSubstring4 = strJ.substring(4, 6);
            CharsKt.b(16);
            str2 = "XT" + j + j2 + "-" + Long.parseLong(strSubstring4, 16);
            String strSubstring5 = strJ.substring(6, 8);
            CharsKt.b(16);
            strValueOf = String.valueOf(Long.parseLong(strSubstring5, 16));
            if (ContextCompat.a(motoBudsBLEScanner.a, "android.permission.BLUETOOTH_CONNECT") == 0) {
                String strA = budsFeatureManager.a(str2, strValueOf);
                alias = remoteDevice.getAlias();
                if (alias == null || (alias = remoteDevice.getName()) != null) {
                    str = alias;
                } else {
                    str = strA;
                }
            } else {
                Log.e(MotoBudsBLEScanner.l, "Requires Bluetooth Connect permission");
            }
            String str3 = str;
            String address = remoteDevice.getAddress();
            address.getClass();
            bTDeviceDetails = new BTDeviceDetails(remoteDevice, str3, address, str2, strValueOf, null, 32, null);
            if (budsFeatureManager.l(bTDeviceDetails.i)) {
                motoBudsBLEScanner.e.add(bTDeviceDetails);
                MotoBudsBLEScanner.a(motoBudsBLEScanner);
                return;
            }
            return;
        }
        Iterator<T> it2 = serviceUuids.iterator();
        while (true) {
            if (!it2.hasNext()) {
                scanRecord2 = scanResult.getScanRecord();
                if (scanRecord2 != null) {
                    set = setKeySet;
                    if (set instanceof Collection) {
                        it = set.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                string = ((ParcelUuid) it.next()).getUuid().toString();
                                string.getClass();
                                if (StringsKt.m(string, "9fe0", true)) {
                                }
                            }
                        }
                    } else {
                        it = set.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                string = ((ParcelUuid) it.next()).getUuid().toString();
                                string.getClass();
                                if (StringsKt.m(string, "9fe0", true)) {
                                }
                            }
                        }
                    }
                }
                str = "";
                strJ = ArraysKt.J(manufacturerSpecificData, "", new g8(27), 30);
                if (strJ.length() >= 22) {
                    Log.e(MotoBudsBLEScanner.l, "Unknown device");
                    return;
                }
                strSubstring = strJ.substring(10, 22);
                length = strSubstring.length();
                arrayList = new ArrayList((length / 2) + (length % 2 == 0 ? 0 : 1));
                i2 = 0;
                while (i2 >= 0) {
                    i3 = i2 + 2;
                    if (i3 >= 0) {
                        i4 = length;
                    } else {
                        i4 = length;
                    }
                    CharSequence charSequenceSubSequence2 = strSubstring.subSequence(i2, i4);
                    charSequenceSubSequence2.getClass();
                    arrayList.add(charSequenceSubSequence2.toString());
                    i2 = i3;
                }
                String strD2 = CollectionsKt.D(arrayList, ":", null, null, null, 62);
                motoBudsBLEScanner = this.a;
                LinkedHashMap linkedHashMap2 = motoBudsBLEScanner.h;
                budsFeatureManager = motoBudsBLEScanner.b;
                linkedHashMap2.put(strD2, Long.valueOf(System.currentTimeMillis()));
                remoteDevice = ((BluetoothManager) motoBudsBLEScanner.c.getValue()).getAdapter().getRemoteDevice(strD2);
                remoteDevice.getClass();
                String strSubstring6 = strJ.substring(0, 2);
                CharsKt.b(16);
                long j3 = Long.parseLong(strSubstring6, 16);
                String strSubstring7 = strJ.substring(2, 4);
                CharsKt.b(16);
                long j4 = Long.parseLong(strSubstring7, 16);
                String strSubstring8 = strJ.substring(4, 6);
                CharsKt.b(16);
                str2 = "XT" + j3 + j4 + "-" + Long.parseLong(strSubstring8, 16);
                String strSubstring9 = strJ.substring(6, 8);
                CharsKt.b(16);
                strValueOf = String.valueOf(Long.parseLong(strSubstring9, 16));
                if (ContextCompat.a(motoBudsBLEScanner.a, "android.permission.BLUETOOTH_CONNECT") == 0) {
                    String strA2 = budsFeatureManager.a(str2, strValueOf);
                    alias = remoteDevice.getAlias();
                    if (alias == null) {
                        str = alias;
                    } else {
                        str = alias;
                    }
                } else {
                    Log.e(MotoBudsBLEScanner.l, "Requires Bluetooth Connect permission");
                }
                String str4 = str;
                String address2 = remoteDevice.getAddress();
                address2.getClass();
                bTDeviceDetails = new BTDeviceDetails(remoteDevice, str4, address2, str2, strValueOf, null, 32, null);
                if (budsFeatureManager.l(bTDeviceDetails.i)) {
                    motoBudsBLEScanner.e.add(bTDeviceDetails);
                    MotoBudsBLEScanner.a(motoBudsBLEScanner);
                    return;
                }
                return;
            }
            String string2 = ((ParcelUuid) it2.next()).getUuid().toString();
            string2.getClass();
            if (StringsKt.m(string2, "9fe0", true)) {
            }
        }
        String str5 = MotoBudsBLEScanner.l;
        Set set2 = Utils.a;
        BluetoothDevice device = scanResult.getDevice();
        Log.d(str5, "Ignoring scan result with 9fe0 service UUID: ".concat(Utils.B(device != null ? device.getAddress() : null)));
    }
}
