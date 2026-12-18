package com.motorola.dfulib.sdk;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.lenovo.quantum.core.apibridge.dataV1.LargeParcelableBase;
import com.motorola.budslib.kmp.BudsLogger;
import defpackage.e3;
import defpackage.l;
import defpackage.wa;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okio.Buffer;
import okio.FileMetadata;
import okio.FileSystem;
import okio.JvmSystemFileSystem;
import okio.Okio;
import okio.Path;
import okio.RealBufferedSource;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/dfulib/sdk/OtaCMD;", "", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class OtaCMD {
    public int a;
    public boolean b;
    public String c;
    public int d;
    public byte[] e;
    public byte[] f;
    public int g;
    public byte[] h;
    public String i;
    public String j;
    public String k;
    public int l;
    public byte[] m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public boolean u;
    public String v;
    public boolean w;
    public byte[] x;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/dfulib/sdk/OtaCMD$Companion;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public final byte[] a() {
        byte[] bArr = this.e;
        byte[] bArr2 = {-116};
        byte[] bArrD = this.f;
        byte[] bArr3 = new byte[32];
        byte[] bArr4 = {1, 2, 3, 4};
        if (this.a == 1) {
            bArrD = ArrayUtil.d(bArr.length + 40);
        }
        byte[] bArr5 = new byte[40];
        Log.i("OtaCMD", "beforeRandomCode=".concat(ArrayUtil.e(bArr3)));
        byte[] bArr6 = new byte[36];
        ArraysKt.q(bArr3, bArr6, 0, 0, 0, 12);
        ArraysKt.q(bArr4, bArr6, 32, 0, 0, 12);
        long jC = ArrayUtil.c(36, bArr6);
        ArraysKt.q(bArr3, bArr5, 0, 0, 0, 12);
        ArraysKt.q(bArr4, bArr5, 32, 0, 0, 12);
        ArraysKt.q(new byte[]{(byte) jC, (byte) (jC >> 8), (byte) (jC >> 16), (byte) (jC >> 24)}, bArr5, 36, 0, 0, 12);
        return ArrayUtil.a(bArr2, bArrD, bArr, bArr5);
    }

    public final String b() {
        int i = this.g;
        if (i != 2352) {
            if (i == 2353) {
                return "TWS left:".concat(this.i);
            }
            return i == 2354 ? "TWS right:".concat(this.j) : "";
        }
        Log.i("OtaCMD", "getCurrentVersion: -----".concat(this.i));
        String strL = l.l("stereo:", this.i, "\n", this.k);
        this.k = "";
        return strL;
    }

    public final byte[] c() {
        byte[] bArr = this.e;
        byte[] bArr2 = {-114};
        byte[] bArr3 = this.f;
        return ArrayUtil.a(bArr2, this.a == 1 ? ArrayUtil.d(bArr.length) : bArr3, bArr, bArr3);
    }

    public final byte[] d(String str, boolean z) throws Throwable {
        int i;
        byte[] bArrR;
        byte[] bArr;
        Throwable th;
        byte[] bArrG;
        int i2;
        byte[] bArr2 = this.e;
        byte[] bArrD = this.f;
        if (this.m == null && str != null) {
            try {
                String str2 = Path.g;
                Path pathA = Path.Companion.a(str, false);
                JvmSystemFileSystem jvmSystemFileSystem = FileSystem.f;
                FileMetadata fileMetadataG = jvmSystemFileSystem.G(pathA);
                if (fileMetadataG != null) {
                    Long l = fileMetadataG.d;
                    int iLongValue = l != null ? (int) l.longValue() : 0;
                    RealBufferedSource realBufferedSourceC = Okio.c(jvmSystemFileSystem.O(pathA));
                    try {
                        Buffer buffer = realBufferedSourceC.g;
                        buffer.Y0(realBufferedSourceC.f);
                        bArrG = buffer.G(buffer.g);
                        try {
                            realBufferedSourceC.close();
                            th = null;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        try {
                            realBufferedSourceC.close();
                        } catch (Throwable th4) {
                            ExceptionsKt.a(th3, th4);
                        }
                        th = th3;
                        bArrG = null;
                    }
                    if (th != null) {
                        throw th;
                    }
                    this.m = bArrG;
                    if (this.a == -1) {
                        boolean z2 = this.w;
                    }
                    int i3 = this.l;
                    if (iLongValue != 0 && iLongValue < i3 - 1) {
                        i2 = iLongValue;
                    } else if (z) {
                        i2 = i3 > 509 ? 508 : i3 - 1;
                    } else {
                        i2 = i3 - 1;
                        if (i2 > 660) {
                            i2 = 660;
                        }
                    }
                    int i4 = i2 - this.d;
                    this.n = i4;
                    Log.i("OtaCMD", "readlocalImageData packetPayload: -----" + i4);
                    int i5 = this.n;
                    int i6 = ((iLongValue + i5) - 1) / i5;
                    int i7 = iLongValue / 100;
                    if (iLongValue < 256) {
                        i7 = iLongValue;
                    } else {
                        int i8 = i7 < 256 ? 256 - i7 : 256 - (i7 % 256);
                        if (i8 != 0) {
                            i7 += i8;
                        }
                    }
                    if (i7 < 4096) {
                        i7 = 4096;
                    }
                    int i9 = ((iLongValue + i7) - 1) / i7;
                    StringBuilder sbH = wa.h(iLongValue, i7, "imageSize = ", " onepercentBytes = ", " crc total Count ");
                    sbH.append(i9);
                    Log.e("ProfileUtils", sbH.toString(), null);
                    this.s = this.n;
                }
            } catch (Exception e) {
                Log.e("OtaCMD", "readlocalImageData error", e);
            }
        }
        if (this.u) {
            this.u = false;
            byte[] bArr3 = {-126};
            int i10 = this.o * this.t;
            int i11 = this.p;
            byte[] bArr4 = this.m;
            if (bArr4 == null) {
                bArr = bArrD;
            } else {
                byte[] bArrR2 = ArraysKt.r(bArr4, i10, (i11 - i10) + i10);
                long jC = ArrayUtil.c(bArrR2.length, bArrR2);
                bArr = new byte[]{(byte) jC, (byte) (jC >> 8), (byte) (jC >> 16), (byte) (jC >> 24)};
            }
            this.x = bArr;
            int length = bArr2.length + bArr.length;
            if (this.a == 1) {
                bArrD = ArrayUtil.d(length);
            }
            return ArrayUtil.a(bArr3, bArrD, bArr2, bArr);
        }
        byte[] bArr5 = this.m;
        bArr5.getClass();
        int length2 = bArr5.length;
        int i12 = this.r;
        if (i12 == length2 || (i = this.p) == length2) {
            return ArrayUtil.a(new byte[]{-120}, this.a == 1 ? ArrayUtil.d(0) : bArrD, bArrD, bArrD);
        }
        byte[] bArr6 = {-123};
        byte[] bArr7 = this.m;
        int length3 = bArr7 != null ? bArr7.length : 0;
        if (i12 <= 0 || this.t != 0) {
            int i13 = this.n;
            int i14 = i + i13;
            if (i14 >= length3) {
                this.s = length3 - i;
                this.u = true;
            } else {
                int i15 = (this.t + 1) * this.o;
                if (i14 >= i15) {
                    this.s = i15 - i;
                    this.u = true;
                } else {
                    this.s = i13;
                }
            }
        } else {
            this.t = i12 / this.o;
            this.s = this.n;
        }
        int i16 = this.s;
        int i17 = i + i16;
        int i18 = this.t;
        if (i17 == (i18 + 1) * this.o) {
            this.u = true;
        }
        if (bArr7 == null) {
            bArrR = bArrD;
        } else if (i16 <= 0 || i < 0 || i > bArr7.length) {
            int length4 = bArr7.length;
            int i19 = this.n;
            int i20 = this.l;
            StringBuilder sbH2 = wa.h(i, i16, "getDataPacket: invalid range. curSendLength=", ", curSendPacketLength=", ", imageSize=");
            wa.n(sbH2, length4, ", packetPayload=", i19, ", mMtu=");
            sbH2.append(i20);
            sbH2.append(", crcConfirmTimes=");
            sbH2.append(i18);
            Log.e("OtaCMD", sbH2.toString(), null);
            bArrR = bArrD;
        } else {
            int length5 = bArr7.length;
            if (i17 > length5) {
                i17 = length5;
            }
            bArrR = ArraysKt.r(bArr7, i, i17);
        }
        if (bArrR.length != 0) {
            return ArrayUtil.a(bArr6, this.a == 1 ? ArrayUtil.d(bArrR.length) : bArrD, bArrD, bArrR);
        }
        Log.e("OtaCMD", "getDataPacketCMD: empty OTA payload", null);
        return bArrD;
    }

    public final byte[] e(String str) throws Throwable {
        Throwable th;
        byte[] bArrG;
        this.u = false;
        byte[] bArr = {-122};
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        byte[] bArr4 = new byte[32];
        byte[] bArr5 = new byte[32];
        byte[] bArr6 = new byte[6];
        byte[] bArr7 = new byte[6];
        byte[] bArr8 = new byte[4];
        byte[] bArr9 = this.f;
        byte[] bArr10 = new byte[92];
        byte[] bArrD = this.a == 1 ? ArrayUtil.d(92) : bArr9;
        byte[] bArrD2 = ArrayUtil.d(88);
        if (str != null) {
            try {
                String str2 = Path.g;
                Path pathA = Path.Companion.a(str, false);
                JvmSystemFileSystem jvmSystemFileSystem = FileSystem.f;
                FileMetadata fileMetadataG = jvmSystemFileSystem.G(pathA);
                if (fileMetadataG != null) {
                    Long l = fileMetadataG.d;
                    int iLongValue = l != null ? (int) l.longValue() : 0;
                    RealBufferedSource realBufferedSourceC = Okio.c(jvmSystemFileSystem.O(pathA));
                    try {
                        Buffer buffer = realBufferedSourceC.g;
                        buffer.Y0(realBufferedSourceC.f);
                        bArrG = buffer.G(buffer.g);
                        try {
                            realBufferedSourceC.close();
                            th = null;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        try {
                            realBufferedSourceC.close();
                        } catch (Throwable th4) {
                            ExceptionsKt.a(th3, th4);
                        }
                        th = th3;
                        bArrG = null;
                    }
                    if (th != null) {
                        throw th;
                    }
                    bArr2[0] = bArrG[iLongValue - 4];
                    bArr2[r3] = bArrG[iLongValue - 3];
                    bArr2[2] = bArrG[iLongValue - 2];
                    bArr3[0] = 0;
                    byte[] bArrA = ArrayUtil.a(bArrD2, bArr2, bArr3, bArr4);
                    byte[] bArrA2 = ArrayUtil.a(bArr5, bArr6, bArr7, bArr8);
                    ArraysKt.q(bArrA, bArr10, 0, 0, 0, 12);
                    ArraysKt.q(bArrA2, bArr10, bArrA.length, 0, 0, 12);
                    long jC = ArrayUtil.c(88, bArr10);
                    bArr8[0] = (byte) jC;
                    bArr8[1] = (byte) (jC >> 8);
                    bArr8[2] = (byte) (jC >> 16);
                    bArr8[3] = (byte) (jC >> 24);
                    ArraysKt.q(bArr8, bArr10, 88, 0, 0, 12);
                    return ArrayUtil.a(bArr, bArrD, bArr9, bArr10);
                }
            } catch (Exception e) {
                Log.e("OtaCMD", "getOTAConfigureCMD error", e);
                return bArr9;
            }
        }
        return bArr9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    public final byte[] f(String str) {
        ?? r13;
        byte[] bArr = this.e;
        byte[] bArr2 = {-128};
        byte[] bArr3 = new byte[4];
        byte[] bArr4 = this.f;
        byte[] bArrD = this.a == 1 ? ArrayUtil.d(bArr.length + 8) : bArr4;
        byte[] bArr5 = new byte[8];
        if (str != null) {
            try {
                String str2 = Path.g;
                Path pathA = Path.Companion.a(str, false);
                JvmSystemFileSystem jvmSystemFileSystem = FileSystem.f;
                FileMetadata fileMetadataG = jvmSystemFileSystem.G(pathA);
                if (fileMetadataG != null) {
                    Long l = fileMetadataG.d;
                    int iLongValue = l != null ? (int) l.longValue() : 0;
                    Log.i("OtaCMD", "getStartOTAPacketCMD totalSize: --------" + iLongValue);
                    RealBufferedSource realBufferedSourceC = Okio.c(jvmSystemFileSystem.O(pathA));
                    byte[] bArr6 = null;
                    try {
                        Buffer buffer = realBufferedSourceC.g;
                        buffer.Y0(realBufferedSourceC.f);
                        byte[] bArrG = buffer.G(buffer.g);
                        try {
                            realBufferedSourceC.close();
                        } catch (Throwable th) {
                            bArr6 = th;
                        }
                        r13 = bArr6;
                        bArr6 = bArrG;
                    } catch (Throwable th2) {
                        Throwable th3 = th2;
                        try {
                            realBufferedSourceC.close();
                            r13 = th3;
                        } catch (Throwable th4) {
                            ExceptionsKt.a(th3, th4);
                            r13 = th3;
                        }
                    }
                    if (r13 != 0) {
                        throw r13;
                    }
                    long jC = ArrayUtil.c(iLongValue, bArr6);
                    byte[] bArrD2 = ArrayUtil.d(iLongValue);
                    bArr3[0] = (byte) jC;
                    bArr3[1] = (byte) (jC >> 8);
                    bArr3[2] = (byte) (jC >> 16);
                    bArr3[3] = (byte) (jC >> 24);
                    ArraysKt.q(bArrD2, bArr5, 0, 0, 0, 12);
                    ArraysKt.q(bArr3, bArr5, 4, 0, 0, 12);
                    return ArrayUtil.a(bArr2, bArrD, bArr, bArr5);
                }
            } catch (Exception e) {
                Log.e("OtaCMD", "getStartOTAPacketCMD error", e);
                return bArr4;
            }
        }
        return bArr4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.lang.CharSequence] */
    public final String g() {
        Object sb;
        String string;
        byte[] bArr = this.m;
        if (bArr == null) {
            return "";
        }
        int length = bArr.length;
        if (length == 0) {
            return "0.00";
        }
        double d = this.p * 100;
        double d2 = length;
        if (d / 100.0d > d2) {
            d = d2;
        }
        double dPow = Math.pow(10.0d, 2.0d);
        double dCeil = Math.ceil((d / d2) * dPow) / dPow;
        BudsLogger.a("ArrayUtil", "sendPacketData: -----div--" + dCeil);
        List listN = StringsKt.N(String.valueOf(dCeil), new String[]{"."}, 6);
        String str = (String) listN.get(0);
        int i = 1;
        String str2 = (String) CollectionsKt.B(1, listN);
        String str3 = str2 != null ? str2 : "";
        if (str3.length() >= 2) {
            string = str3.substring(0, 2);
        } else {
            if (2 > str3.length()) {
                sb = new StringBuilder(2);
                sb.append(str3);
                int length2 = 2 - str3.length();
                if (1 <= length2) {
                    while (true) {
                        sb.append('0');
                        if (i == length2) {
                            break;
                        }
                        i++;
                    }
                }
            } else {
                sb = str3.subSequence(0, str3.length());
            }
            string = sb.toString();
        }
        return e3.l(str, ".", string);
    }

    public final void h(int i, String str, boolean z, boolean z2) {
        this.a = i;
        this.w = z;
        this.b = z2;
        this.c = str;
        this.q = 0;
        if (z) {
            this.o = LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
        }
        if (i == 1) {
            this.d = 4;
        } else {
            this.d = 0;
        }
    }
}
