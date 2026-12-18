package com.motorola.motobuds.audioshare;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.os.Handler;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import com.motorola.motobuds.common.BluetoothUtils;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.data.BTDeviceDetails;
import com.motorola.motobuds.features.BudsFeatureManager;
import defpackage.g8;
import defpackage.o;
import defpackage.p9;
import defpackage.q;
import defpackage.u9;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import javax.inject.Singleton;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/motobuds/audioshare/MotoBudsAudioShareBLEScanner;", "", "Companion", "MotoBudsAudioShareBLEScannerInterface", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Singleton
@SourceDebugExtension
public final class MotoBudsAudioShareBLEScanner {
    public static final String n;
    public final Context a;
    public final BudsFeatureManager b;
    public BluetoothUtils c;
    public int d;
    public final Lazy e;
    public final Lazy f;
    public final HashSet g;
    public final HashSet h;
    public boolean i;
    public final LinkedHashMap j;
    public final int k;
    public final MotoBudsAudioShareBLEScanner$mBLEScanCallback$1 l;
    public final MotoBudsAudioShareBLEScanner$checkAdvertisingTimeout$1 m;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/motorola/motobuds/audioshare/MotoBudsAudioShareBLEScanner$Companion;", "", "", "AUDIO_SHARE_JOIN_FRAME", "B", "AUDIO_SHARE_FINISH_FRAME", "", "TAG", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        boolean z = Logger.a;
        n = Logger.Companion.a();
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [com.motorola.motobuds.audioshare.MotoBudsAudioShareBLEScanner$mBLEScanCallback$1] */
    /* JADX WARN: Type inference failed for: r1v11, types: [com.motorola.motobuds.audioshare.MotoBudsAudioShareBLEScanner$checkAdvertisingTimeout$1] */
    public MotoBudsAudioShareBLEScanner(Context context, BudsFeatureManager budsFeatureManager) {
        budsFeatureManager.getClass();
        this.a = context;
        this.b = budsFeatureManager;
        this.d = -1;
        this.e = LazyKt.b(new o(23, this));
        this.f = LazyKt.b(new p9(1));
        this.g = new HashSet();
        this.h = new HashSet();
        this.j = new LinkedHashMap();
        this.k = 5000;
        this.l = new ScanCallback() { // from class: com.motorola.motobuds.audioshare.MotoBudsAudioShareBLEScanner$mBLEScanCallback$1
            /* JADX WARN: Code duplicated, block: B:42:0x00e7  */
            @Override // android.bluetooth.le.ScanCallback
            public final void onScanResult(int i, ScanResult scanResult) {
                ScanRecord scanRecord;
                byte[] manufacturerSpecificData;
                Object next;
                boolean z;
                byte[] bArr;
                byte b;
                AudioShareBudBeacon audioShareBudBeacon;
                byte b2;
                Byte b3;
                Pair pair;
                byte[] bArr2;
                Byte b4;
                Byte b5;
                MotoBudsAudioShareBLEScanner motoBudsAudioShareBLEScanner = this.a;
                Context context2 = motoBudsAudioShareBLEScanner.a;
                HashSet hashSet = motoBudsAudioShareBLEScanner.g;
                if (scanResult == null || (scanRecord = scanResult.getScanRecord()) == null || (manufacturerSpecificData = scanRecord.getManufacturerSpecificData(8)) == null) {
                    return;
                }
                String str = MotoBudsAudioShareBLEScanner.n;
                Set set = Utils.a;
                Log.d(str, "manufacturer data is ".concat(Utils.F(manufacturerSpecificData)));
                try {
                    if (manufacturerSpecificData.length < 11) {
                        return;
                    }
                    IntRange intRangeI = RangesKt.i(5, 11);
                    intRangeI.getClass();
                    String strJ = ArraysKt.J(intRangeI.isEmpty() ? new byte[0] : ArraysKt.r(manufacturerSpecificData, intRangeI.f, intRangeI.g + 1), ":", new g8(26), 30);
                    motoBudsAudioShareBLEScanner.j.put(strJ, Long.valueOf(System.currentTimeMillis()));
                    BluetoothUtils bluetoothUtils = motoBudsAudioShareBLEScanner.c;
                    if (bluetoothUtils == null) {
                        Intrinsics.f("mBluetoothUtils");
                        throw null;
                    }
                    BTDeviceDetails bTDeviceDetailsA = MotoBudsAudioShareBLEScanner.a(motoBudsAudioShareBLEScanner, bluetoothUtils.b(strJ), Utils.F(manufacturerSpecificData));
                    byte b6 = manufacturerSpecificData[4];
                    if (!motoBudsAudioShareBLEScanner.b.l(bTDeviceDetailsA.i)) {
                        Log.e(str, "Unknown Moto Buds model");
                        return;
                    }
                    Iterator it = hashSet.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!StringsKt.w(((AudioShareBudBeacon) next).f.h, strJ, true));
                    AudioShareBudBeacon audioShareBudBeacon2 = (AudioShareBudBeacon) next;
                    AudioShareClient.Companion companion = AudioShareClient.n;
                    if (b6 == -15) {
                        byte[] bArrR = manufacturerSpecificData.length < 21 ? null : ArraysKt.r(manufacturerSpecificData, 11, 21);
                        if (bArrR != null) {
                            b2 = -14;
                            b = -15;
                            audioShareBudBeacon = new AudioShareBudBeacon(bTDeviceDetailsA, Byte.valueOf(b6), bArrR, false, new Pair(Byte.valueOf(b6), bArrR));
                            z = true;
                        } else {
                            z = true;
                            b = -15;
                            b2 = -14;
                            audioShareBudBeacon = null;
                        }
                    } else {
                        if (b6 == -14) {
                            if (manufacturerSpecificData.length >= 14 && manufacturerSpecificData[4] == -14) {
                                z = true;
                                bArr = new byte[]{manufacturerSpecificData[11], manufacturerSpecificData[12], manufacturerSpecificData[13]};
                            } else {
                                z = true;
                                bArr = null;
                            }
                            if (bArr != null) {
                                companion.a(context2).f(null);
                                Integer numB = MotoBudsAudioShareBLEScanner.b(bArr);
                                int i2 = motoBudsAudioShareBLEScanner.d;
                                if (numB != null && numB.intValue() == i2) {
                                    b = -15;
                                    b2 = -14;
                                    audioShareBudBeacon = new AudioShareBudBeacon(bTDeviceDetailsA, (byte) -14, bArr, false, new Pair(Byte.valueOf(b6), bArr));
                                }
                                AudioShareBudBeacon audioShareBudBeaconA = audioShareBudBeacon2 != null ? AudioShareBudBeacon.a(audioShareBudBeacon2, bTDeviceDetailsA, null, new Pair(Byte.valueOf(b6), bArr), 14) : null;
                                Log.w(MotoBudsAudioShareBLEScanner.n, "Ignoring F2 for foreign broadcastId=" + MotoBudsAudioShareBLEScanner.b(bArr));
                                TypeIntrinsics.a(hashSet).remove(audioShareBudBeacon2);
                                if (audioShareBudBeaconA != null) {
                                    hashSet.add(audioShareBudBeaconA);
                                }
                                motoBudsAudioShareBLEScanner.d();
                                return;
                            }
                        } else {
                            z = true;
                        }
                        b = -15;
                        b2 = -14;
                        audioShareBudBeacon = null;
                    }
                    String str2 = MotoBudsAudioShareBLEScanner.n;
                    Log.d(str2, "found beacon device -15 join -14 finish " + audioShareBudBeacon + " existing isConnecting" + (audioShareBudBeacon2 != null ? Boolean.valueOf(audioShareBudBeacon2.i) : null));
                    if (audioShareBudBeacon2 == null) {
                        if (audioShareBudBeacon != null) {
                            hashSet.add(audioShareBudBeacon);
                        }
                        Log.d(str2, "Added device " + bTDeviceDetailsA);
                    } else {
                        boolean z2 = audioShareBudBeacon2.i;
                        byte[] bArr3 = audioShareBudBeacon2.h;
                        boolean z3 = (audioShareBudBeacon == null || (b5 = audioShareBudBeacon.g) == null || b5.byteValue() != b || Arrays.equals(bArr3, audioShareBudBeacon.h)) ? false : z;
                        boolean z4 = (audioShareBudBeacon == null || (b4 = audioShareBudBeacon.g) == null || b4.byteValue() != b2) ? false : z;
                        Log.d(str2, "should stop iSConnecting due to saltChanged " + z3 + " isFinishFrame " + z4);
                        boolean z5 = (z3 || z4) ? z : false;
                        if (z5 && z2) {
                            companion.a(context2).f(null);
                        }
                        if (audioShareBudBeacon == null || (b3 = audioShareBudBeacon.g) == null) {
                            b3 = audioShareBudBeacon2.g;
                        }
                        byte[] bArr4 = (audioShareBudBeacon == null || (bArr2 = audioShareBudBeacon.h) == null) ? bArr3 : bArr2;
                        if (audioShareBudBeacon == null || (pair = audioShareBudBeacon.j) == null) {
                            pair = audioShareBudBeacon2.j;
                        }
                        Pair pair2 = pair;
                        boolean z6 = z5 ? false : z2;
                        bArr4.getClass();
                        pair2.getClass();
                        AudioShareBudBeacon audioShareBudBeacon3 = new AudioShareBudBeacon(bTDeviceDetailsA, b3, bArr4, z6, pair2);
                        hashSet.remove(audioShareBudBeacon2);
                        hashSet.add(audioShareBudBeacon3);
                    }
                    motoBudsAudioShareBLEScanner.d();
                } catch (IndexOutOfBoundsException e) {
                    String str3 = MotoBudsAudioShareBLEScanner.n;
                    Set set2 = Utils.a;
                    Log.e(str3, "length was less than need " + Utils.F(manufacturerSpecificData) + " ", e);
                }
            }
        };
        this.m = new Runnable() { // from class: com.motorola.motobuds.audioshare.MotoBudsAudioShareBLEScanner$checkAdvertisingTimeout$1
            @Override // java.lang.Runnable
            public final void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                MotoBudsAudioShareBLEScanner motoBudsAudioShareBLEScanner = this.f;
                int i = motoBudsAudioShareBLEScanner.k;
                Iterator it = motoBudsAudioShareBLEScanner.j.entrySet().iterator();
                boolean z = false;
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    String str = (String) entry.getKey();
                    if (jCurrentTimeMillis - ((Number) entry.getValue()).longValue() > i) {
                        it.remove();
                        if (CollectionsKt.S(motoBudsAudioShareBLEScanner.g, new v2(str, 13))) {
                            z = true;
                        }
                    }
                }
                if (z) {
                    motoBudsAudioShareBLEScanner.d();
                }
                motoBudsAudioShareBLEScanner.c().postDelayed(this, i);
            }
        };
    }

    public static final BTDeviceDetails a(MotoBudsAudioShareBLEScanner motoBudsAudioShareBLEScanner, BluetoothDevice bluetoothDevice, String str) {
        String strA;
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
        String strValueOf = String.valueOf(Long.parseLong(strSubstring4, 16));
        if (ContextCompat.a(motoBudsAudioShareBLEScanner.a, "android.permission.BLUETOOTH_CONNECT") == 0) {
            strA = motoBudsAudioShareBLEScanner.b.a(str2, strValueOf);
            String alias = bluetoothDevice.getAlias();
            if (alias != null || (alias = bluetoothDevice.getName()) != null) {
                strA = alias;
            }
        } else {
            Log.e(n, "Requires Bluetooth Connect permission");
            strA = "";
        }
        String str3 = strA;
        String address = bluetoothDevice.getAddress();
        address.getClass();
        return new BTDeviceDetails(bluetoothDevice, str3, address, str2, strValueOf, null, 32, null);
    }

    public static Integer b(byte[] bArr) {
        if (bArr.length < 3) {
            return null;
        }
        int i = bArr[0] & 255;
        int i2 = bArr[1] & 255;
        return Integer.valueOf(((bArr[2] & 255) << 16) | i | (i2 << 8));
    }

    public final Handler c() {
        return (Handler) this.f.getValue();
    }

    public final void d() {
        StringBuilder sb = new StringBuilder("notifyDevices: ");
        HashSet<AudioShareBudBeacon> hashSet = this.g;
        sb.append(hashSet);
        Log.d(n, sb.toString());
        ArrayList arrayList = new ArrayList(CollectionsKt.o(hashSet, 10));
        for (AudioShareBudBeacon audioShareBudBeacon : hashSet) {
            arrayList.add(AudioShareBudBeacon.a(audioShareBudBeacon, null, (byte[]) audioShareBudBeacon.h.clone(), null, 27));
        }
        c().post(new q(this, 12, arrayList));
    }

    public final void e(int i) {
        BluetoothUtils bluetoothUtils = this.c;
        if (bluetoothUtils == null) {
            Intrinsics.f("mBluetoothUtils");
            throw null;
        }
        boolean zIsEnabled = bluetoothUtils.e.getAdapter().isEnabled();
        String str = n;
        if (!zIsEnabled) {
            Log.d(str, "scanBluetoothDevices: adapter is off");
            return;
        }
        if (ContextCompat.a(this.a, "android.permission.BLUETOOTH_SCAN") != 0) {
            Log.d(str, "scanBluetoothDevices: scan permission denied");
            return;
        }
        if (this.i) {
            Log.d(str, "scanBluetoothDevices: scan already running");
            return;
        }
        Log.d(str, "scanBluetoothDevices: ");
        this.d = i;
        new ScanSettings.Builder().setCallbackType(1).setScanMode(1).build();
        new ArrayList().add(new ScanFilter.Builder().setManufacturerData(8, new byte[0]).build());
        c().post(new u9(this, 1));
        c().post(this.m);
    }

    public final void f() {
        String str = n;
        Log.d(str, "stopScanBluetoothDevices: ");
        BluetoothUtils bluetoothUtils = this.c;
        if (bluetoothUtils == null) {
            Intrinsics.f("mBluetoothUtils");
            throw null;
        }
        if (!bluetoothUtils.e.getAdapter().isEnabled()) {
            Log.d(str, "scanBluetoothDevices: adapter is off");
        } else if (ContextCompat.a(this.a, "android.permission.BLUETOOTH_SCAN") != 0) {
            Log.d(str, "stopScanBluetoothDevices: scan permission denied");
        } else {
            c().post(new u9(this, 0));
            c().removeCallbacks(this.m);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/audioshare/MotoBudsAudioShareBLEScanner$MotoBudsAudioShareBLEScannerInterface;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public interface MotoBudsAudioShareBLEScannerInterface {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final class DefaultImpls {
        }

        default void g(ArrayList arrayList) {
        }
    }
}
