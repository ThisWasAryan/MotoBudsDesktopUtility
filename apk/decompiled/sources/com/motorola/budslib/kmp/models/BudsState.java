package com.motorola.budslib.kmp.models;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.lenovo.quantum.core.apibridge.dataV1.LargeParcelableBase;
import com.motorola.budslib.kmp.sdk.constant.configs.EqualiserConfig;
import com.motorola.budslib.kmp.sdk.constant.infos.HardwareInfo;
import defpackage.e3;
import defpackage.l;
import defpackage.wa;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.EmptyMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/models/BudsState;", "", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class BudsState {
    public final int A;
    public final int B;
    public final boolean C;
    public final boolean D;
    public final boolean E;
    public final boolean F;
    public final FitResult G;
    public final FitResult H;
    public final boolean I;
    public final boolean J;
    public final int K;
    public final Map L;
    public final Map M;
    public final String N;
    public final String O;
    public final HardwareInfo P;
    public final int Q;
    public final String R;
    public final int S;
    public final boolean T;
    public final EqualiserConfig U;
    public final String a;
    public final String b;
    public final String c;
    public final BudsConnectionState d;
    public final String e;
    public final boolean f;
    public final EarbudStatus g;
    public final EarbudStatus h;
    public final CaseStatus i;
    public final BatteryState j;
    public final BatteryState k;
    public final BatteryState l;
    public final int m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final boolean t;
    public final boolean u;
    public final boolean v;
    public final boolean w;
    public final boolean x;
    public final boolean y;
    public final boolean z;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/models/BudsState$Companion;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public BudsState(String str, String str2, String str3, BudsConnectionState budsConnectionState, String str4, boolean z, EarbudStatus earbudStatus, EarbudStatus earbudStatus2, CaseStatus caseStatus, BatteryState batteryState, BatteryState batteryState2, BatteryState batteryState3, int i, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i2, int i3, boolean z15, boolean z16, boolean z17, boolean z18, FitResult fitResult, FitResult fitResult2, boolean z19, boolean z20, int i4, Map map, Map map2, String str5, String str6, HardwareInfo hardwareInfo, int i5, String str7, int i6, boolean z21, EqualiserConfig equaliserConfig) {
        str.getClass();
        budsConnectionState.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = budsConnectionState;
        this.e = str4;
        this.f = z;
        this.g = earbudStatus;
        this.h = earbudStatus2;
        this.i = caseStatus;
        this.j = batteryState;
        this.k = batteryState2;
        this.l = batteryState3;
        this.m = i;
        this.n = z2;
        this.o = z3;
        this.p = z4;
        this.q = z5;
        this.r = z6;
        this.s = z7;
        this.t = z8;
        this.u = z9;
        this.v = z10;
        this.w = z11;
        this.x = z12;
        this.y = z13;
        this.z = z14;
        this.A = i2;
        this.B = i3;
        this.C = z15;
        this.D = z16;
        this.E = z17;
        this.F = z18;
        this.G = fitResult;
        this.H = fitResult2;
        this.I = z19;
        this.J = z20;
        this.K = i4;
        this.L = map;
        this.M = map2;
        this.N = str5;
        this.O = str6;
        this.P = hardwareInfo;
        this.Q = i5;
        this.R = str7;
        this.S = i6;
        this.T = z21;
        this.U = equaliserConfig;
    }

    public static BudsState a(BudsState budsState, String str, String str2, BudsConnectionState budsConnectionState, String str3, boolean z, EarbudStatus earbudStatus, EarbudStatus earbudStatus2, CaseStatus caseStatus, BatteryState batteryState, BatteryState batteryState2, BatteryState batteryState3, int i, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i2, int i3, boolean z15, boolean z16, boolean z17, boolean z18, FitResult fitResult, FitResult fitResult2, boolean z19, boolean z20, int i4, Map map, Map map2, String str4, String str5, HardwareInfo hardwareInfo, int i5, String str6, int i6, boolean z21, EqualiserConfig equaliserConfig, int i7, int i8) {
        String str7 = budsState.a;
        String str8 = (i7 & 2) != 0 ? budsState.b : str;
        String str9 = (i7 & 4) != 0 ? budsState.c : str2;
        BudsConnectionState budsConnectionState2 = (i7 & 8) != 0 ? budsState.d : budsConnectionState;
        String str10 = (i7 & 16) != 0 ? budsState.e : str3;
        boolean z22 = (i7 & 32) != 0 ? budsState.f : z;
        EarbudStatus earbudStatus3 = (i7 & 64) != 0 ? budsState.g : earbudStatus;
        EarbudStatus earbudStatus4 = (i7 & 128) != 0 ? budsState.h : earbudStatus2;
        CaseStatus caseStatus2 = (i7 & 256) != 0 ? budsState.i : caseStatus;
        BatteryState batteryState4 = (i7 & 512) != 0 ? budsState.j : batteryState;
        BatteryState batteryState5 = (i7 & 1024) != 0 ? budsState.k : batteryState2;
        BatteryState batteryState6 = (i7 & 2048) != 0 ? budsState.l : batteryState3;
        int i9 = (i7 & 4096) != 0 ? budsState.m : i;
        boolean z23 = (i7 & 8192) != 0 ? budsState.n : z2;
        boolean z24 = (i7 & 16384) != 0 ? budsState.o : z3;
        boolean z25 = (i7 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) != 0 ? budsState.p : z4;
        boolean z26 = (i7 & 65536) != 0 ? budsState.q : z5;
        boolean z27 = (i7 & 131072) != 0 ? budsState.r : z6;
        boolean z28 = (i7 & 262144) != 0 ? budsState.s : z7;
        boolean z29 = (i7 & 524288) != 0 ? budsState.t : z8;
        boolean z30 = (i7 & 1048576) != 0 ? budsState.u : z9;
        boolean z31 = (i7 & 2097152) != 0 ? budsState.v : z10;
        boolean z32 = (i7 & 4194304) != 0 ? budsState.w : z11;
        boolean z33 = (i7 & 8388608) != 0 ? budsState.x : z12;
        boolean z34 = (i7 & 16777216) != 0 ? budsState.y : z13;
        boolean z35 = (i7 & 33554432) != 0 ? budsState.z : z14;
        int i10 = (i7 & 67108864) != 0 ? budsState.A : i2;
        int i11 = (i7 & 134217728) != 0 ? budsState.B : i3;
        boolean z36 = (i7 & 268435456) != 0 ? budsState.C : z15;
        boolean z37 = (i7 & 536870912) != 0 ? budsState.D : z16;
        boolean z38 = (i7 & 1073741824) != 0 ? budsState.E : z17;
        boolean z39 = (i7 & Integer.MIN_VALUE) != 0 ? budsState.F : z18;
        FitResult fitResult3 = (i8 & 1) != 0 ? budsState.G : fitResult;
        FitResult fitResult4 = (i8 & 2) != 0 ? budsState.H : fitResult2;
        boolean z40 = (i8 & 4) != 0 ? budsState.I : z19;
        boolean z41 = (i8 & 8) != 0 ? budsState.J : z20;
        int i12 = (i8 & 16) != 0 ? budsState.K : i4;
        Map map3 = (i8 & 32) != 0 ? budsState.L : map;
        Map map4 = (i8 & 64) != 0 ? budsState.M : map2;
        String str11 = (i8 & 128) != 0 ? budsState.N : str4;
        String str12 = (i8 & 256) != 0 ? budsState.O : str5;
        HardwareInfo hardwareInfo2 = (i8 & 512) != 0 ? budsState.P : hardwareInfo;
        int i13 = (i8 & 1024) != 0 ? budsState.Q : i5;
        String str13 = (i8 & 2048) != 0 ? budsState.R : str6;
        budsState.getClass();
        budsState.getClass();
        String str14 = str13;
        int i14 = (i8 & 16384) != 0 ? budsState.S : i6;
        boolean z42 = (i8 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) != 0 ? budsState.T : z21;
        EqualiserConfig equaliserConfig2 = (i8 & 65536) != 0 ? budsState.U : equaliserConfig;
        budsState.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        budsConnectionState2.getClass();
        str10.getClass();
        earbudStatus3.getClass();
        earbudStatus4.getClass();
        caseStatus2.getClass();
        batteryState4.getClass();
        batteryState5.getClass();
        batteryState6.getClass();
        fitResult3.getClass();
        fitResult4.getClass();
        map3.getClass();
        map4.getClass();
        equaliserConfig2.getClass();
        return new BudsState(str7, str8, str9, budsConnectionState2, str10, z22, earbudStatus3, earbudStatus4, caseStatus2, batteryState4, batteryState5, batteryState6, i9, z23, z24, z25, z26, z27, z28, z29, z30, z31, z32, z33, z34, z35, i10, i11, z36, z37, z38, z39, fitResult3, fitResult4, z40, z41, i12, map3, map4, str11, str12, hardwareInfo2, i13, str14, i14, z42, equaliserConfig2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BudsState)) {
            return false;
        }
        BudsState budsState = (BudsState) obj;
        return Intrinsics.a(this.a, budsState.a) && Intrinsics.a(this.b, budsState.b) && Intrinsics.a(this.c, budsState.c) && Intrinsics.a(this.d, budsState.d) && Intrinsics.a(this.e, budsState.e) && this.f == budsState.f && Intrinsics.a(this.g, budsState.g) && Intrinsics.a(this.h, budsState.h) && Intrinsics.a(this.i, budsState.i) && Intrinsics.a(this.j, budsState.j) && Intrinsics.a(this.k, budsState.k) && Intrinsics.a(this.l, budsState.l) && this.m == budsState.m && this.n == budsState.n && this.o == budsState.o && this.p == budsState.p && this.q == budsState.q && this.r == budsState.r && this.s == budsState.s && this.t == budsState.t && this.u == budsState.u && this.v == budsState.v && this.w == budsState.w && this.x == budsState.x && this.y == budsState.y && this.z == budsState.z && this.A == budsState.A && this.B == budsState.B && this.C == budsState.C && this.D == budsState.D && this.E == budsState.E && this.F == budsState.F && this.G == budsState.G && this.H == budsState.H && this.I == budsState.I && this.J == budsState.J && this.K == budsState.K && Intrinsics.a(this.L, budsState.L) && Intrinsics.a(this.M, budsState.M) && Intrinsics.a(this.N, budsState.N) && Intrinsics.a(this.O, budsState.O) && Intrinsics.a(this.P, budsState.P) && this.Q == budsState.Q && Intrinsics.a(this.R, budsState.R) && this.S == budsState.S && this.T == budsState.T && Intrinsics.a(this.U, budsState.U);
    }

    public final int hashCode() {
        int iHashCode = (this.M.hashCode() + ((this.L.hashCode() + l.a(this.K, l.c(l.c((this.H.hashCode() + ((this.G.hashCode() + l.c(l.c(l.c(l.c(l.a(this.B, l.a(this.A, l.c(l.c(l.c(l.c(l.c(l.c(l.c(l.c(l.c(l.c(l.c(l.c(l.c(l.a(this.m, (this.l.hashCode() + ((this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + l.c(l.e(this.e, (this.d.hashCode() + l.e(this.c, l.e(this.b, this.a.hashCode() * 31, 31), 31)) * 31, 31), 31, this.f)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31), 31, this.n), 31, this.o), 31, this.p), 31, this.q), 31, this.r), 31, this.s), 31, this.t), 31, this.u), 31, this.v), 31, this.w), 31, this.x), 31, this.y), 31, this.z), 31), 31), 31, this.C), 31, this.D), 31, this.E), 31, this.F)) * 31)) * 31, 31, this.I), 31, this.J), 31)) * 31)) * 31;
        String str = this.N;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.O;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        HardwareInfo hardwareInfo = this.P;
        int iA = l.a(this.Q, (iHashCode3 + (hardwareInfo == null ? 0 : hardwareInfo.hashCode())) * 31, 31);
        String str3 = this.R;
        return this.U.hashCode() + l.c(l.a(this.S, l.c((iA + (str3 == null ? 0 : str3.hashCode())) * 31, 961, false), 31), 31, this.T);
    }

    public final String toString() {
        StringBuilder sbT = l.t("BudsState(identifier=", this.a, ", name=", this.b, ", deviceName=");
        sbT.append(this.c);
        sbT.append(", connectionState=");
        sbT.append(this.d);
        sbT.append(", internalName=");
        sbT.append(this.e);
        sbT.append(", isConnected=");
        sbT.append(this.f);
        sbT.append(", leftEarbud=");
        sbT.append(this.g);
        sbT.append(", rightEarbud=");
        sbT.append(this.h);
        sbT.append(", caseStatus=");
        sbT.append(this.i);
        sbT.append(", leftBattery=");
        sbT.append(this.j);
        sbT.append(", rightBattery=");
        sbT.append(this.k);
        sbT.append(", caseBattery=");
        sbT.append(this.l);
        sbT.append(", ancMode=");
        sbT.append(this.m);
        sbT.append(", isLowLatencyEnabled=");
        sbT.append(this.n);
        sbT.append(", isHiResEnabled=");
        e3.C(sbT, this.o, ", isInEarDetectionEnabled=", this.p, ", isDualConnectionEnabled=");
        e3.C(sbT, this.q, ", isCrystalTalkEnabled=", this.r, ", isCaseRecordingEnabled=");
        e3.C(sbT, this.s, ", isDangerDetectionEnabled=", this.t, ", isAutoVolumeEnabled=");
        e3.C(sbT, this.u, ", isBassEnhancementEnabled=", this.v, ", isVolumeBoostEnabled=");
        e3.C(sbT, this.w, ", isMaxVolumeProtectionEnabled=", this.x, ", isBoostVoiceStronglyEnabled=");
        e3.C(sbT, this.y, ", isConversationAwarenessEnabled=", this.z, ", conversationAwarenessOwnVoiceDuration=");
        wa.n(sbT, this.A, ", conversationAwarenessOtherVoiceDuration=", this.B, ", isLeakageCompensationEnabled=");
        e3.C(sbT, this.C, ", isRingingLeft=", this.D, ", isRingingRight=");
        e3.C(sbT, this.E, ", isFitTesting=", this.F, ", leftFitResult=");
        sbT.append(this.G);
        sbT.append(", rightFitResult=");
        sbT.append(this.H);
        sbT.append(", isReady=");
        e3.C(sbT, this.I, ", isDemoModeEnabled=", this.J, ", primaryEarbud=");
        sbT.append(this.K);
        sbT.append(", leftGestures=");
        sbT.append(this.L);
        sbT.append(", rightGestures=");
        sbT.append(this.M);
        sbT.append(", modelId=");
        sbT.append(this.N);
        sbT.append(", serialNumber=");
        sbT.append(this.O);
        sbT.append(", hardwareInfo=");
        sbT.append(this.P);
        sbT.append(", colorId=");
        sbT.append(this.Q);
        sbT.append(", firmwareVersion=");
        sbT.append(this.R);
        sbT.append(", isFirmwareUpdateAvailable=false, latestFirmwareVersion=null, channelId=");
        sbT.append(this.S);
        sbT.append(", isSoundByBose=");
        sbT.append(this.T);
        sbT.append(", equalizerState=");
        sbT.append(this.U);
        sbT.append(")");
        return sbT.toString();
    }

    public /* synthetic */ BudsState(String str, String str2, String str3, BudsConnectionState.Disconnected disconnected, String str4, String str5, int i, boolean z, int i2) {
        BudsConnectionState.Disconnected disconnected2 = (i2 & 8) != 0 ? new BudsConnectionState.Disconnected(DisconnectReason.f) : disconnected;
        EarbudStatus earbudStatus = new EarbudStatus();
        EarbudStatus earbudStatus2 = new EarbudStatus();
        CaseStatus caseStatus = new CaseStatus(-1, false);
        BatteryState batteryState = new BatteryState();
        BatteryState batteryState2 = new BatteryState();
        BatteryState batteryState3 = new BatteryState();
        FitResult fitResult = FitResult.UNKNOWN;
        this(str, str2, str3, disconnected2, str4, false, earbudStatus, earbudStatus2, caseStatus, batteryState, batteryState2, batteryState3, 0, false, false, false, false, false, false, false, false, false, false, true, false, false, 10, 15, false, false, false, false, fitResult, fitResult, false, false, -1, EmptyMap.f, EmptyMap.f, str5, null, null, i, null, -1, z, new EqualiserConfig(0, 0, 0, false));
    }
}
