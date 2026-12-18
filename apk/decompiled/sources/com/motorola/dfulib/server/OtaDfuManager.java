package com.motorola.dfulib.server;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.firmware.FirmwareController;
import com.motorola.buds.core.firmware.FirmwareController$createInstallServiceListener$1;
import com.motorola.buds.core.firmware.FirmwareController$createInstallStatusListener$1;
import com.motorola.buds.core.firmware.FirmwareDevice;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.dfulib.sdk.AndroidDfuTransport;
import com.motorola.dfulib.sdk.ArrayUtil;
import com.motorola.dfulib.sdk.DeviceProtocol;
import com.motorola.dfulib.sdk.OTAStatus;
import com.motorola.dfulib.sdk.OTATask;
import com.motorola.dfulib.sdk.OtaCMD;
import defpackage.h6;
import defpackage.wa;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.atomicfu.AtomicBoolean;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.MutexImpl;
import okio.FileSystem;
import okio.JvmSystemFileSystem;
import okio.Path;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/dfulib/server/OtaDfuManager;", "Lcom/motorola/dfulib/server/BaseDfuManager;", "Lcom/motorola/dfulib/sdk/OTATask;", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class OtaDfuManager extends BaseDfuManager implements OTATask {
    public final int A;
    public final int B;
    public final long C;
    public final boolean D;
    public String E;
    public boolean F;
    public String G;
    public OtaCMD H;
    public boolean I;
    public final String h;
    public final boolean i;
    public final String j;
    public OTAStatus k;
    public String l;
    public FirmwareController$createInstallStatusListener$1 m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public final AtomicBoolean t;
    public int u;
    public int v;
    public int w;
    public final Object x;
    public final int y;
    public final boolean z;

    public OtaDfuManager(OTAServiceConfig oTAServiceConfig, FirmwareController$createInstallServiceListener$1 firmwareController$createInstallServiceListener$1) {
        super(oTAServiceConfig, firmwareController$createInstallServiceListener$1);
        this.h = "OtaDfuManager";
        this.i = true;
        new MutexImpl();
        String str = oTAServiceConfig.b;
        this.j = str;
        this.k = OTAStatus.f;
        this.l = "0.00";
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        atomicBoolean._value = 0;
        this.t = atomicBoolean;
        this.w = -1;
        this.x = new Object();
        this.y = 1;
        this.z = true;
        this.A = 1;
        this.B = 1;
        this.C = 50L;
        this.D = true;
        this.E = "";
        this.G = "";
        BudsLogger.a("OtaDfuManager", "Initializing OtaDfuManager for " + str);
        BudsLogger.a("OtaDfuManager", "Config USER_FLAG: " + oTAServiceConfig.c + ", isWithoutResponse: " + oTAServiceConfig.f);
        int i = oTAServiceConfig.c;
        this.y = i;
        this.A = oTAServiceConfig.e;
        this.B = oTAServiceConfig.d;
        boolean z = oTAServiceConfig.f;
        this.D = z;
        BudsLogger.a("OtaDfuManager", "Local USER_FLAG: " + i + ", isWithoutResponse: " + z);
        OtaCMD otaCMD = new OtaCMD();
        otaCMD.e = new byte[]{66, 69, 83, 84};
        otaCMD.f = new byte[0];
        otaCMD.h = new byte[1];
        otaCMD.i = "";
        otaCMD.j = "";
        otaCMD.k = "";
        otaCMD.l = 512;
        otaCMD.o = 16384;
        otaCMD.v = "";
        otaCMD.x = new byte[4];
        this.H = otaCMD;
        otaCMD.h(i, str, oTAServiceConfig.a == DeviceProtocol.g, z);
        OtaCMD otaCMD2 = this.H;
        otaCMD2.getClass();
        otaCMD2.h[0] = 0;
    }

    @Override // com.motorola.dfulib.sdk.OTATask
    public final boolean a(boolean z) {
        OTAStatus oTAStatus = !z ? OTAStatus.j : OTAStatus.o;
        this.k = oTAStatus;
        k(oTAStatus);
        LinkedHashMap linkedHashMap = this.f;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((Job) it.next()).i(null);
        }
        linkedHashMap.clear();
        return true;
    }

    @Override // com.motorola.dfulib.sdk.OTATask
    public final void b() {
        OtaCMD otaCMD = this.H;
        if (otaCMD != null) {
            otaCMD.m = null;
            otaCMD.n = 0;
            otaCMD.p = 0;
            otaCMD.r = 0;
            otaCMD.s = 0;
            otaCMD.t = 0;
            otaCMD.u = false;
            otaCMD.v = "";
            otaCMD.q = 0;
        }
        this.H = null;
        this.E = "";
        this.G = "";
        this.m = null;
        this.n = 0;
        this.t._value = 0;
        LinkedHashMap linkedHashMap = this.f;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((Job) it.next()).i(null);
        }
        linkedHashMap.clear();
        CoroutineScopeKt.b(this.e, null);
        AndroidDfuTransport androidDfuTransport = this.c;
        if (androidDfuTransport != null) {
            androidDfuTransport.b = null;
        }
    }

    @Override // com.motorola.dfulib.server.BaseDfuManager
    public final void f(int i) {
        OtaCMD otaCMD;
        int i2 = this.y;
        super.f(i);
        BudsLogger.a(this.h, "handleTimeout: -----" + i);
        if (i == 2324) {
            boolean zS = s();
            if (zS && this.n > 0 && (otaCMD = this.H) != null) {
                otaCMD.p += otaCMD.s;
                o();
                return;
            } else {
                if (zS || this.n <= 0 || this.H == null) {
                    return;
                }
                o();
                return;
            }
        }
        if (i == 2400) {
            c(3000L, 2400);
            OtaCMD otaCMD2 = this.H;
            if (otaCMD2 != null) {
                p(otaCMD2.f(this.G), true);
                return;
            }
            return;
        }
        switch (i) {
            case 2384:
                int i3 = this.q;
                if (i3 > 2) {
                    d(i);
                } else if (!this.d) {
                    this.q = 0;
                } else {
                    this.q = i3 + 1;
                    m();
                }
                break;
            case 2385:
                e(2385, "");
                t();
                break;
            case 2386:
                if (this.E.length() <= 0) {
                    j(444, this.j);
                    break;
                }
                break;
            case 2387:
                if (this.E.length() <= 0) {
                    if (i2 != 1) {
                        v();
                    } else {
                        int i4 = this.s;
                        if (i4 <= 2 && this.d) {
                            this.s = i4 + 1;
                            q();
                        } else {
                            if (this.d) {
                                this.t.a();
                            }
                            this.s = 0;
                            this.t._value = 0;
                            this.k = OTAStatus.m;
                            d(2387);
                            this.k = OTAStatus.j;
                        }
                    }
                    break;
                }
                break;
            case 2388:
                e(2388, "");
                r();
                break;
            case 2389:
                OtaCMD otaCMD3 = this.H;
                if (otaCMD3 == null) {
                    d(i);
                } else {
                    p(otaCMD3.a(), true);
                }
                break;
            case 2390:
                OtaCMD otaCMD4 = this.H;
                if (otaCMD4 == null) {
                    d(i);
                } else {
                    p(otaCMD4.e(this.G), true);
                }
                break;
            case 2391:
                int i5 = this.r;
                if (i5 <= 1) {
                    this.r = i5 + 1;
                    OtaCMD otaCMD5 = this.H;
                    if (otaCMD5 != null) {
                        otaCMD5.u = true;
                        o();
                    }
                } else {
                    d(2371);
                }
                break;
            case 2392:
                int i6 = this.u;
                if (i6 <= 1) {
                    this.u = i6 + 1;
                    u();
                } else if (i2 != 0) {
                    d(2374);
                } else {
                    m();
                }
                break;
            case 2393:
                v();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:56:0x0132  */
    @Override // com.motorola.dfulib.server.BaseDfuManager
    public final void g(byte[] bArr) {
        char c;
        char c2;
        int i;
        boolean z = this.i;
        String str = this.h;
        bArr.getClass();
        super.g(bArr);
        if (this.H == null) {
            return;
        }
        int i2 = 0;
        if (bArr[0] == -117) {
            return;
        }
        if (z) {
            BudsLogger.a(str, "onDataReceived: ----".concat(ArrayUtil.e(bArr)));
        }
        OtaCMD otaCMD = this.H;
        otaCMD.getClass();
        int i3 = this.n;
        byte[] bArr2 = otaCMD.e;
        if (bArr.length == 0) {
            Log.i("OtaCMD", "receiveData: error");
        } else {
            byte b = bArr[0];
            if (b == -113) {
                int i4 = otaCMD.d + 1;
                int length = bArr2.length + i4;
                byte b2 = bArr[length];
                if (b2 == 0) {
                    otaCMD.g = 2352;
                    if (otaCMD.a == 1 && ArrayUtil.b(ArraysKt.r(bArr, 1, i4)) > 15) {
                        byte[] bArrR = ArraysKt.r(bArr, length + 9, bArr.length);
                        StringBuilder sb = new StringBuilder();
                        for (byte b3 : bArrR) {
                            sb.append((char) (b3 & 65535));
                        }
                        otaCMD.k = StringsKt.M(sb.toString(), "-", " ");
                    }
                } else if (b2 == 1) {
                    otaCMD.g = 2353;
                } else if (b2 == 2) {
                    otaCMD.g = 2354;
                }
                int i5 = length + 5;
                otaCMD.i = StringsKt.M(ArrayUtil.e(ArraysKt.r(bArr, length + 1, i5)), ",", ".");
                otaCMD.j = StringsKt.M(ArrayUtil.e(ArraysKt.r(bArr, i5, length + 9)), ",", ".");
                if (2307 <= i3) {
                    i2 = 2304;
                } else {
                    i2 = 2307;
                }
            } else if (b == -111) {
                otaCMD.m = null;
                otaCMD.n = 0;
                otaCMD.p = 0;
                otaCMD.r = 0;
                otaCMD.s = 0;
                otaCMD.t = 0;
                otaCMD.u = false;
                otaCMD.v = "";
                otaCMD.q = 0;
                int i6 = 1 + otaCMD.d;
                if (i6 >= bArr.length || bArr[i6] != 1) {
                    if (2369 <= i3) {
                        i2 = 2304;
                    } else {
                        i2 = 2369;
                    }
                } else if (2311 <= i3) {
                    i2 = 2304;
                } else {
                    i2 = 2311;
                }
            } else if (b == -115) {
                int i7 = otaCMD.d;
                int i8 = 1 + i7;
                byte[] bArrR2 = ArraysKt.r(bArr, i8, i7 + 5);
                int iB = ArrayUtil.b(bArrR2);
                otaCMD.p = iB;
                if (iB > 0) {
                    otaCMD.r = iB;
                    otaCMD.q = iB;
                    if (2320 > i3) {
                        i2 = 2320;
                    }
                } else {
                    ArraysKt.r(bArr, bArrR2.length + i8, i8 + bArrR2.length + 32);
                    if (2312 > i3) {
                        i2 = 2312;
                    }
                }
                i2 = 2304;
            } else {
                if (b == -127) {
                    int length2 = 1 + otaCMD.d + bArr2.length;
                    byte[] bArrR3 = ArraysKt.r(bArr, length2, length2 + 2);
                    StringsKt.M(ArrayUtil.e(bArrR3), ",", ".");
                    byte[] bArrR4 = ArraysKt.r(bArr, bArrR3.length + length2, bArrR3.length + length2 + 2);
                    StringsKt.M(ArrayUtil.e(bArrR4), ",", ".");
                    byte[] bArr3 = new byte[4];
                    ArraysKt.q(ArraysKt.r(bArr, bArrR3.length + length2 + bArrR4.length, length2 + bArrR3.length + bArrR4.length + 2), bArr3, 0, 0, 0, 14);
                    int iB2 = ArrayUtil.b(bArr3);
                    if (iB2 > 20) {
                        otaCMD.l = iB2;
                    } else {
                        Log.w("OtaCMD", "receiveData: ignoring invalid reported MTU=" + iB2 + ", keeping mMtu=" + otaCMD.l);
                    }
                    if (2320 > i3) {
                        i2 = 2320;
                    }
                } else if (b == -121) {
                    int i9 = 1 + otaCMD.d;
                    if (i9 < bArr.length && bArr[i9] == 1) {
                        i2 = 2321;
                    } else if (2370 > i3) {
                        i2 = 2370;
                    }
                } else if (b == -125) {
                    int i10 = otaCMD.d;
                    int i11 = 1 + i10;
                    if (bArr[1] > 4) {
                        byte[] bArrR5 = ArraysKt.r(bArr, i10 + 2, i10 + 6);
                        byte[] bArr4 = otaCMD.x;
                        if (bArr4 != null && bArr4.length >= bArrR5.length) {
                            int length3 = bArrR5.length;
                            int i12 = 0;
                            while (true) {
                                if (i12 >= length3) {
                                    otaCMD.x = new byte[4];
                                } else if (bArr4[i12] == bArrR5[i12]) {
                                    i12++;
                                }
                            }
                        }
                    }
                    if (i11 >= bArr.length || bArr[i11] != 1) {
                        i2 = 2371;
                    } else {
                        otaCMD.t++;
                        int i13 = otaCMD.p;
                        otaCMD.q = i13;
                        otaCMD.u = false;
                        byte[] bArr5 = otaCMD.m;
                        i2 = (bArr5 == null || i13 != (bArr5 != null ? bArr5.length : 0)) ? 2326 : 2327;
                    }
                } else if (b == -124) {
                    int i14 = 1 + otaCMD.d;
                    i2 = (i14 >= bArr.length || bArr[i14] != 1) ? 2372 : 2328;
                } else if (b == -109) {
                    int i15 = 1 + otaCMD.d;
                    if (i15 >= bArr.length || bArr[i15] != 1) {
                        if (2373 > i3) {
                            i2 = 2373;
                        }
                    } else if (2329 > i3) {
                        i2 = 2329;
                    }
                } else if (b == -107) {
                    i2 = 2323;
                } else if (b == -106) {
                    i2 = 2337;
                } else if (b == -102) {
                    otaCMD.a = 1;
                    otaCMD.h(1, otaCMD.c, otaCMD.w, otaCMD.b);
                    i2 = 2305;
                } else if (b == -104) {
                    int i16 = 1 + otaCMD.d;
                    i2 = (i16 >= bArr.length || bArr[i16] != 1) ? 2374 : 2306;
                } else if (b == -98) {
                    int i17 = 1 + otaCMD.d;
                    i2 = (i17 >= bArr.length || bArr[i17] != 1) ? (i17 >= bArr.length || bArr[i17] != 2) ? 0 : 2309 : 2308;
                } else if (b == -100) {
                    String strM = StringsKt.M(ArrayUtil.e(bArr), ",", "");
                    otaCMD.v = strM.substring(strM.length() - 4);
                    i2 = 2310;
                } else if (b != -117) {
                    Log.i("OtaCMD", "receiveData: error");
                }
                i2 = 2304;
            }
        }
        if (i2 != 0) {
            this.n = i2;
        }
        AndroidDfuTransport androidDfuTransport = this.c;
        if (androidDfuTransport != null) {
            int iE = androidDfuTransport.e();
            OtaCMD otaCMD2 = this.H;
            otaCMD2.getClass();
            int i18 = otaCMD2.l;
            OtaCMD otaCMD3 = this.H;
            if (i18 > iE) {
                otaCMD3.getClass();
                String strD = wa.d(otaCMD3.l, iE, "Device MTU (", ") exceeds transport MTU (", "). Capping it.");
                str.getClass();
                Log.w(str, strD);
                OtaCMD otaCMD4 = this.H;
                otaCMD4.getClass();
                otaCMD4.l = iE;
            } else {
                otaCMD3.getClass();
                BudsLogger.d(str, wa.d(otaCMD3.l, iE, "Using device reported MTU (", "), transport MTU is ", "."));
            }
        }
        if (i2 == 2307) {
            i(2384);
            this.q = 0;
            if (this.E.length() > 0 && this.k != OTAStatus.n) {
                w();
                return;
            }
            if (this.y != 1 || this.G.length() <= 0 || this.k != OTAStatus.g) {
                OtaCMD otaCMD5 = this.H;
                otaCMD5.getClass();
                BudsLogger.a("FirmwareController", "onFWVersionGetMessage: ".concat(otaCMD5.b()));
                return;
            } else {
                OtaCMD otaCMD6 = this.H;
                otaCMD6.getClass();
                e(i2, otaCMD6.b());
                v();
                return;
            }
        }
        if (i2 == 2322) {
            i(2393);
            e(i2, "");
            v();
            return;
        }
        if (i2 == 2305) {
            i(2387);
            this.s = 0;
            this.t._value = 0;
            e(i2, "");
            u();
            return;
        }
        if (i2 == 2306) {
            i(2392);
            this.u = 0;
            e(i2, "");
            m();
            return;
        }
        if (i2 == 2308) {
            i(2388);
            e(i2, "");
            r();
            return;
        }
        if (i2 == 2309) {
            i(2388);
            e(i2, "");
            r();
            return;
        }
        if (i2 == 2310) {
            i(2385);
            OtaCMD otaCMD7 = this.H;
            otaCMD7.getClass();
            String str2 = otaCMD7.v;
            this.E = str2;
            e(i2, str2);
            OtaCMD otaCMD8 = this.H;
            otaCMD8.getClass();
            p(otaCMD8.a(), true);
            return;
        }
        if (i2 == 2311) {
            i(2389);
            e(i2, "");
            OtaCMD otaCMD9 = this.H;
            otaCMD9.getClass();
            p(otaCMD9.a(), true);
            return;
        }
        if (i2 == 2312) {
            OtaCMD otaCMD10 = this.H;
            otaCMD10.getClass();
            p(otaCMD10.f(this.G), true);
            c(3000L, 2400);
            return;
        }
        if (i2 == 2313) {
            OtaCMD otaCMD11 = this.H;
            otaCMD11.getClass();
            p(otaCMD11.f(this.G), true);
            c(3000L, 2400);
            return;
        }
        if (i2 == 2320) {
            i(2400);
            e(i2, "");
            if (this.B == 6) {
                OtaCMD otaCMD12 = this.H;
                otaCMD12.getClass();
                otaCMD12.f(this.G);
            }
            c(3000L, 2390);
            OtaCMD otaCMD13 = this.H;
            otaCMD13.getClass();
            p(otaCMD13.e(this.G), true);
            return;
        }
        if (i2 == 2324) {
            OtaCMD otaCMD14 = this.H;
            otaCMD14.getClass();
            otaCMD14.p += otaCMD14.s;
            o();
            return;
        }
        if (i2 == 2321) {
            i(2390);
            this.F = false;
            this.n = 2324;
            this.k = OTAStatus.h;
            e(i2, "");
            o();
            return;
        }
        if (i2 == 2326) {
            i(2391);
            e(i2, "crc check package ok");
            this.r = 0;
            this.v = 0;
            this.n = 2324;
            o();
            return;
        }
        if (i2 == 2327) {
            i(2391);
            this.k = OTAStatus.k;
            o();
            return;
        }
        if (i2 == 2323) {
            e(i2, "");
            if (this.E.length() > 0) {
                this.F = true;
            }
            if (this.k == OTAStatus.n) {
                c(3000L, 2323);
                return;
            }
            return;
        }
        if (i2 == 2337) {
            e(i2, "");
            return;
        }
        if (i2 == 2328) {
            if (this.y == -1) {
                BudsLogger.a(str, "onDataReceived: -------ota success");
                this.k = OTAStatus.n;
                this.b.a(this.a.b);
                return;
            }
            this.k = OTAStatus.l;
            e(i2, "");
            OtaCMD otaCMD15 = this.H;
            otaCMD15.getClass();
            byte[] bArr6 = otaCMD15.e;
            byte[] bArr7 = {-110};
            byte[] bArr8 = otaCMD15.f;
            p(ArrayUtil.a(bArr7, otaCMD15.a == 1 ? ArrayUtil.d(bArr6.length) : bArr8, bArr6, bArr8), true);
            return;
        }
        if (i2 == 2329) {
            BudsLogger.a(str, "onDataReceived: -------ota success");
            this.k = OTAStatus.n;
            this.b.a(this.a.b);
            return;
        }
        if (i2 == 2371 && this.v < 5) {
            i(2391);
            int i19 = this.v + 1;
            this.v = i19;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i19);
            e(i2, sb2.toString());
            OtaCMD otaCMD16 = this.H;
            otaCMD16.getClass();
            Log.i("OtaCMD", "crcConfirmError---" + otaCMD16.p);
            Log.i("OtaCMD", "crcConfirmError---" + otaCMD16.q);
            int i20 = otaCMD16.q;
            otaCMD16.p = i20;
            Log.i("OtaCMD", "crcConfirmError---" + i20);
            this.n = 2324;
            o();
            return;
        }
        if (i2 == 2304) {
            BudsLogger.a(str, "onDataReceived: OTA_CMD_RETURN------------OTA_CMD_RETURN");
            return;
        }
        byte b4 = bArr[0];
        if (b4 == 0) {
            c2 = 1;
            c = 2;
            if (bArr[1] == 16 && bArr[2] == 16) {
                return;
            }
        } else {
            c = 2;
            c2 = 1;
        }
        if (b4 == 99 && bArr[c2] == 111 && bArr[c] == 110) {
            return;
        }
        if (i2 == 2368 || i2 == 2369) {
            i = 2370;
        } else {
            i = 2370;
            if (i2 != 2370) {
                if (i2 != 2371 && i2 != 2372 && i2 != 2373 && i2 != 2374) {
                    return;
                }
                i = 2370;
            }
        }
        if (i2 == i) {
            i(2390);
        } else if (i2 == 2371) {
            i(2391);
        } else if (i2 == 2374) {
            i(2392);
            this.u = 0;
        }
        if (z) {
            BudsLogger.d(str, "error onDataReceived: ----".concat(ArrayUtil.e(bArr)));
        }
        OTAStatus oTAStatus = OTAStatus.m;
        this.k = oTAStatus;
        k(oTAStatus);
        d(i2);
    }

    @Override // com.motorola.dfulib.server.BaseDfuManager
    public final void h(int i) {
        super.h(i);
        String str = this.h;
        BudsLogger.d(str, "onStatusChanged: --------" + i);
        if (i != 666) {
            OTAStatus oTAStatus = this.k;
            if (oTAStatus == OTAStatus.j || oTAStatus == OTAStatus.m) {
                return;
            }
            if (oTAStatus == OTAStatus.f) {
                int i2 = this.p + 1;
                this.p = i2;
                if (i2 == 3) {
                    e(444, "");
                    return;
                } else {
                    j(i, this.j);
                    return;
                }
            }
            OTAStatus oTAStatus2 = OTAStatus.n;
            if (oTAStatus == oTAStatus2 || this.E.length() <= 0) {
                if (this.k == oTAStatus2) {
                    c(15000L, 2386);
                    return;
                } else {
                    e(444, "");
                    return;
                }
            }
            BudsLogger.a(str, "onStatusChanged: -----------" + this.E);
            return;
        }
        AndroidDfuTransport androidDfuTransport = this.c;
        if (androidDfuTransport != null) {
            int iE = androidDfuTransport.e();
            Log.i(str, "Updating OtaCMD MTU from transport on connect: " + iE);
            OtaCMD otaCMD = this.H;
            if (otaCMD != null) {
                otaCMD.l = iE;
            }
        }
        this.F = false;
        this.p = 0;
        e(666, "");
        StringBuilder sb = new StringBuilder("onStatusChanged: CONNECT_SUCCESS, USER_FLAG = ");
        int i3 = this.y;
        sb.append(i3);
        BudsLogger.a(str, sb.toString());
        if (i3 == 1 && this.k == OTAStatus.g && this.G.length() > 0) {
            BudsLogger.a(str, "onStatusChanged: install handshake already started");
        } else if (i3 == 1) {
            q();
        } else if (i3 == 0) {
            u();
        }
    }

    public final void k(OTAStatus oTAStatus) {
        FirmwareController$createInstallStatusListener$1 firmwareController$createInstallStatusListener$1 = this.m;
        if (firmwareController$createInstallStatusListener$1 != null) {
            FirmwareDevice firmwareDevice = firmwareController$createInstallStatusListener$1.b;
            FirmwareController firmwareController = firmwareController$createInstallStatusListener$1.a;
            StringBuilder sb = new StringBuilder("FirmwareController: onOTAStatusChanged: ");
            sb.append(oTAStatus);
            sb.append(" for ");
            String str = this.j;
            sb.append(str);
            Log.i("FirmwareController", sb.toString());
            if (oTAStatus != OTAStatus.g && oTAStatus != OTAStatus.h) {
                if (oTAStatus == OTAStatus.o) {
                    firmwareController.v(firmwareDevice.a.a, FirmwareController.OTAFirmwareState.p);
                    firmwareController.m(new h6(firmwareDevice, 18));
                    firmwareController.n(firmwareDevice, FirmwareController.InstallError.BAD_STATE);
                    return;
                }
                return;
            }
            firmwareController.r.add(firmwareDevice.a.a);
            if (str == null) {
                str = "";
            }
            firmwareController.v(str, FirmwareController.OTAFirmwareState.m);
            String strK = firmwareController.k(firmwareDevice);
            Log.i("FirmwareController", "FirmwareController: Requesting startOTAActivity for " + strK);
            firmwareController.f.b(firmwareDevice.c, strK);
        }
    }

    public final boolean l() {
        BudsLogger.a(this.h, "checkOtaState, mPath= " + this.G);
        JvmSystemFileSystem jvmSystemFileSystem = FileSystem.f;
        String str = Path.g;
        return jvmSystemFileSystem.i(Path.Companion.a(this.G, false));
    }

    public final void m() {
        if (this.H == null) {
            return;
        }
        String str = this.h;
        BudsLogger.a(str, "getCurrentVersion");
        this.k = OTAStatus.g;
        if (this.I) {
            OtaCMD otaCMD = this.H;
            otaCMD.getClass();
            p(otaCMD.c(), true);
        } else {
            BudsLogger.a(str, "sendSetUserData before getversion");
            u();
            OtaCMD otaCMD2 = this.H;
            otaCMD2.getClass();
            p(otaCMD2.c(), true);
        }
        c(5000L, 2384);
    }

    public final void n(boolean z) {
        int i = this.n;
        boolean z2 = this.D;
        int i2 = this.y;
        if (z) {
            if (i == 2324) {
                if (i2 < 1 || !z2) {
                    BuildersKt.c(this.e, null, null, new OtaDfuManager$onWriteResult$1(this, null), 3);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2324) {
            if (i2 < 1 || !z2) {
                int i3 = this.o + 1;
                this.o = i3;
                if (i3 == 3) {
                    d(445);
                } else {
                    s();
                }
            }
        }
    }

    public final void o() {
        String str = "otaSendData mOTAStatus = " + this.k;
        String str2 = this.h;
        BudsLogger.a(str2, str);
        OTAStatus oTAStatus = this.k;
        if (oTAStatus == OTAStatus.i || oTAStatus == OTAStatus.m || oTAStatus == OTAStatus.j) {
            return;
        }
        StringBuilder sb = new StringBuilder("otaSendData: ---USER_FLAG=");
        int i = this.y;
        sb.append(i);
        sb.append(", isWithoutResponse=");
        boolean z = this.D;
        sb.append(z);
        sb.append(", sppSendDataDelay=");
        long j = this.C;
        sb.append(j);
        BudsLogger.a(str2, sb.toString());
        if (i != 1 || !z) {
            s();
        } else {
            BudsLogger.a(str2, "sendPacketDataDelay----");
            c(j, 2324);
        }
    }

    public final boolean p(byte[] bArr, boolean z) {
        AndroidDfuTransport androidDfuTransport;
        String str = "otaSendData OTA status = " + this.k;
        String str2 = this.h;
        BudsLogger.a(str2, str);
        if (this.k == OTAStatus.i || (androidDfuTransport = this.c) == null) {
            return false;
        }
        bArr.getClass();
        if (androidDfuTransport.a.c(bArr, "77777777-7777-7777-7777-777777777777", Boolean.valueOf(z)) != 0) {
            d(2375);
            OTAStatus oTAStatus = OTAStatus.m;
            this.k = oTAStatus;
            k(oTAStatus);
            BudsLogger.a(str2, "otaSendData: STATUS_Fail");
            return false;
        }
        int i = this.B == 6 ? 1 : 0;
        if (bArr.length <= i || bArr[i] != -123) {
            BudsLogger.a(str2, "otaSendData: data:".concat(ArrayUtil.e(bArr)));
        } else {
            BudsLogger.a(str2, "otaSendData: data:85,size=" + bArr.length);
        }
        return true;
    }

    public final void q() {
        BudsLogger.a(this.h, "sendGetProtocolVersionData");
        OtaCMD otaCMD = this.H;
        if (otaCMD == null) {
            return;
        }
        byte[] bArr = {-103};
        byte[] bArr2 = otaCMD.f;
        byte[] bArr3 = new byte[4];
        byte[] bArrD = otaCMD.a == 1 ? ArrayUtil.d(4) : bArr2;
        bArr3[3] = this.z;
        p(ArrayUtil.a(bArr, bArrD, bArr2, bArr3), true);
        c(5000L, 2387);
    }

    public final void r() {
        if (this.E.length() > 0) {
            t();
            return;
        }
        OtaCMD otaCMD = this.H;
        if (otaCMD == null) {
            return;
        }
        byte[] bArr = {-101};
        byte[] bArr2 = otaCMD.f;
        p(ArrayUtil.a(bArr, otaCMD.a == 1 ? ArrayUtil.d(0) : bArr2, bArr2, bArr2), true);
        c(3000L, 2385);
    }

    public final boolean s() {
        OtaCMD otaCMD;
        int i;
        BudsLogger.a(this.h, "sendPacketData----" + this.F);
        boolean z = false;
        if (this.F) {
            return false;
        }
        synchronized (this.x) {
            try {
                if (l() && (otaCMD = this.H) != null) {
                    byte[] bArrD = otaCMD.d(this.G, this.a.a == DeviceProtocol.f);
                    if (this.i) {
                        BudsLogger.d(this.h, "sendPacketData: ------".concat(ArrayUtil.e(bArrD)));
                    }
                    if (bArrD.length == 0) {
                        BudsLogger.b(this.h, "sendPacketData: empty data packet. Failing OTA instead of continuing.", null);
                        d(2375);
                        OTAStatus oTAStatus = OTAStatus.m;
                        this.k = oTAStatus;
                        k(oTAStatus);
                        return false;
                    }
                    if (bArrD[this.B == 6 ? (char) 1 : (char) 0] != -123) {
                        BudsLogger.d(this.h, "sendPacketData: -------curOtaResult = 0");
                        this.n = 0;
                    }
                    if (bArrD[this.B == 6 ? (char) 1 : (char) 0] == -126) {
                        i = 2391;
                        c(5000L, 2391);
                    } else {
                        i = -1;
                    }
                    OtaCMD otaCMD2 = this.H;
                    if (otaCMD2 == null) {
                        if (i != -1) {
                            i(i);
                        }
                        return false;
                    }
                    String strG = otaCMD2.g();
                    this.l = strG;
                    if (strG.length() > 0) {
                        String str = this.l;
                        if (str == null) {
                            BudsLogger.b(this.h, "isFloat: null string", null);
                        } else {
                            try {
                                Float.parseFloat(str);
                                int i2 = (int) Float.parseFloat(this.l);
                                if (this.w != i2) {
                                    this.w = i2;
                                    if (this.i) {
                                        BudsLogger.d(this.h, "progress: --------" + this.l);
                                    }
                                    FirmwareController$createInstallStatusListener$1 firmwareController$createInstallStatusListener$1 = this.m;
                                    if (firmwareController$createInstallStatusListener$1 != null) {
                                        firmwareController$createInstallStatusListener$1.a(i2, this.j);
                                    }
                                    e(2336, this.l);
                                }
                            } catch (NumberFormatException e) {
                                BudsLogger.b(this.h, "isFloat: ".concat(str), e);
                            }
                        }
                        a(true);
                        return false;
                    }
                    if (this.n == 0 || this.y != 1 || !this.D) {
                        z = true;
                    }
                    boolean zP = p(bArrD, z);
                    if (!zP && i != -1) {
                        i(i);
                    }
                    return zP;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void t() {
        if (this.H == null) {
            return;
        }
        BudsLogger.a(this.h, "sendSelectSideData");
        OtaCMD otaCMD = this.H;
        otaCMD.getClass();
        byte[] bArr = {-112};
        byte[] bArr2 = otaCMD.f;
        p(ArrayUtil.a(bArr, otaCMD.a == 1 ? ArrayUtil.d(1) : bArr2, bArr2, otaCMD.h), true);
        c(3000L, 2389);
    }

    public final void u() {
        BudsLogger.a(this.h, "sendSetUserData");
        OtaCMD otaCMD = this.H;
        if (otaCMD == null) {
            return;
        }
        byte[] bArr = {-105};
        byte[] bArr2 = otaCMD.f;
        p(ArrayUtil.a(bArr, otaCMD.a == 1 ? ArrayUtil.d(1) : bArr2, bArr2, new byte[]{(byte) this.B}), true);
        this.I = true;
        c(5000L, 2392);
    }

    public final void v() {
        byte b;
        BudsLogger.a(this.h, "sendUpgrateTypeData");
        OtaCMD otaCMD = this.H;
        if (otaCMD == null) {
            return;
        }
        byte[] bArr = {-99};
        byte[] bArr2 = otaCMD.f;
        byte[] bArrD = otaCMD.a == 1 ? ArrayUtil.d(1) : bArr2;
        int i = this.A;
        if (i != 1) {
            b = 2;
            if (i != 2) {
                b = 0;
            }
        } else {
            b = 1;
        }
        p(ArrayUtil.a(bArr, bArrD, bArr2, new byte[]{b}), true);
        c(3000L, 2388);
    }

    public final void w() {
        String str = this.h;
        BudsLogger.a(str, "startOta() - Resetting counters and starting upgrade handshake");
        AndroidDfuTransport androidDfuTransport = this.c;
        if (androidDfuTransport != null) {
            int iE = androidDfuTransport.e();
            Log.i(str, "Updating OtaCMD MTU from transport: " + iE);
            OtaCMD otaCMD = this.H;
            if (otaCMD != null) {
                otaCMD.l = iE;
            }
        }
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.u = 0;
        this.v = 0;
        this.w = -1;
        OTAStatus oTAStatus = OTAStatus.g;
        this.k = oTAStatus;
        k(oTAStatus);
        BuildersKt.c(this.e, null, null, new OtaDfuManager$startOta$2(this, null), 3);
    }
}
