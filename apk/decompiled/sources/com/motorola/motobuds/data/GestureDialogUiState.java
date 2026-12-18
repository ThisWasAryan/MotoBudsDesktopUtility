package com.motorola.motobuds.data;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.lenovo.quantum.core.apibridge.dataV1.LargeParcelableBase;
import defpackage.e3;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/GestureDialogUiState;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class GestureDialogUiState {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final Integer l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final boolean s;

    public /* synthetic */ GestureDialogUiState(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i) {
        this((i & 1) == 0, (i & 2) == 0, (i & 4) == 0, (i & 8) == 0, (i & 16) == 0, (i & 32) != 0 ? false : z, (i & 64) != 0 ? false : z2, (i & 128) != 0 ? false : z3, (i & 256) != 0 ? false : z4, (i & 512) != 0 ? false : z5, (i & 1024) != 0 ? false : z6, null, false, false, false, false, true, true, true);
    }

    public static GestureDialogUiState a(GestureDialogUiState gestureDialogUiState, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, Integer num, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, int i) {
        boolean z19 = (i & 1) != 0 ? gestureDialogUiState.a : z;
        boolean z20 = (i & 2) != 0 ? gestureDialogUiState.b : z2;
        boolean z21 = (i & 4) != 0 ? gestureDialogUiState.c : z3;
        boolean z22 = (i & 8) != 0 ? gestureDialogUiState.d : z4;
        boolean z23 = (i & 16) != 0 ? gestureDialogUiState.e : z5;
        boolean z24 = (i & 32) != 0 ? gestureDialogUiState.f : z6;
        boolean z25 = (i & 64) != 0 ? gestureDialogUiState.g : z7;
        boolean z26 = (i & 128) != 0 ? gestureDialogUiState.h : z8;
        boolean z27 = (i & 256) != 0 ? gestureDialogUiState.i : z9;
        boolean z28 = (i & 512) != 0 ? gestureDialogUiState.j : z10;
        boolean z29 = (i & 1024) != 0 ? gestureDialogUiState.k : z11;
        Integer num2 = (i & 2048) != 0 ? gestureDialogUiState.l : num;
        boolean z30 = (i & 4096) != 0 ? gestureDialogUiState.m : z12;
        boolean z31 = (i & 8192) != 0 ? gestureDialogUiState.n : z13;
        boolean z32 = z19;
        boolean z33 = (i & 16384) != 0 ? gestureDialogUiState.o : z14;
        boolean z34 = (i & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) != 0 ? gestureDialogUiState.p : z15;
        boolean z35 = (i & 65536) != 0 ? gestureDialogUiState.q : z16;
        boolean z36 = (i & 131072) != 0 ? gestureDialogUiState.r : z17;
        boolean z37 = (i & 262144) != 0 ? gestureDialogUiState.s : z18;
        gestureDialogUiState.getClass();
        return new GestureDialogUiState(z32, z20, z21, z22, z23, z24, z25, z26, z27, z28, z29, num2, z30, z31, z33, z34, z35, z36, z37);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GestureDialogUiState)) {
            return false;
        }
        GestureDialogUiState gestureDialogUiState = (GestureDialogUiState) obj;
        return this.a == gestureDialogUiState.a && this.b == gestureDialogUiState.b && this.c == gestureDialogUiState.c && this.d == gestureDialogUiState.d && this.e == gestureDialogUiState.e && this.f == gestureDialogUiState.f && this.g == gestureDialogUiState.g && this.h == gestureDialogUiState.h && this.i == gestureDialogUiState.i && this.j == gestureDialogUiState.j && this.k == gestureDialogUiState.k && Intrinsics.a(this.l, gestureDialogUiState.l) && this.m == gestureDialogUiState.m && this.n == gestureDialogUiState.n && this.o == gestureDialogUiState.o && this.p == gestureDialogUiState.p && this.q == gestureDialogUiState.q && this.r == gestureDialogUiState.r && this.s == gestureDialogUiState.s;
    }

    public final int hashCode() {
        int iC = l.c(l.c(l.c(l.c(l.c(l.c(l.c(l.c(l.c(l.c(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k);
        Integer num = this.l;
        return Boolean.hashCode(this.s) + l.c(l.c(l.c(l.c(l.c(l.c((iC + (num == null ? 0 : num.hashCode())) * 31, 31, this.m), 31, this.n), 31, this.o), 31, this.p), 31, this.q), 31, this.r);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GestureDialogUiState(isPlayPauseVisible=");
        sb.append(this.a);
        sb.append(", isNextVisible=");
        sb.append(this.b);
        sb.append(", isPreviousVisible=");
        e3.C(sb, this.c, ", isVolumeUpVisible=", this.d, ", isVolumeDownVisible=");
        e3.C(sb, this.e, ", isNoiseControlVisible=", this.f, ", isAiVisible=");
        e3.C(sb, this.g, ", isVoiceAssistanceVisible=", this.h, ", isNoneVisible=");
        e3.C(sb, this.i, ", isAudioShareVisible=", this.j, ", isLiveTranslationVisible=");
        sb.append(this.k);
        sb.append(", selectedGestureValue=");
        sb.append(this.l);
        sb.append(", isNoiseControlSelected=");
        e3.C(sb, this.m, ", isNoiseCancellationChecked=", this.n, ", isTransparencyChecked=");
        e3.C(sb, this.o, ", isOffChecked=", this.p, ", noiseCancellationEnabled=");
        e3.C(sb, this.q, ", transparencyEnabled=", this.r, ", offEnabled=");
        sb.append(this.s);
        sb.append(")");
        return sb.toString();
    }

    public GestureDialogUiState(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, Integer num, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
        this.g = z7;
        this.h = z8;
        this.i = z9;
        this.j = z10;
        this.k = z11;
        this.l = num;
        this.m = z12;
        this.n = z13;
        this.o = z14;
        this.p = z15;
        this.q = z16;
        this.r = z17;
        this.s = z18;
    }
}
