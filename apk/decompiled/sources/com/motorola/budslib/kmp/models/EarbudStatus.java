package com.motorola.budslib.kmp.models;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/models/EarbudStatus;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class EarbudStatus {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public EarbudStatus(int i, boolean z, boolean z2, boolean z3) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    public static EarbudStatus a(EarbudStatus earbudStatus, int i, boolean z, boolean z2, boolean z3, int i2) {
        if ((i2 & 1) != 0) {
            i = earbudStatus.a;
        }
        if ((i2 & 2) != 0) {
            z = earbudStatus.b;
        }
        if ((i2 & 4) != 0) {
            z2 = earbudStatus.c;
        }
        if ((i2 & 8) != 0) {
            z3 = earbudStatus.d;
        }
        earbudStatus.getClass();
        return new EarbudStatus(i, z, z2, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EarbudStatus)) {
            return false;
        }
        EarbudStatus earbudStatus = (EarbudStatus) obj;
        return this.a == earbudStatus.a && this.b == earbudStatus.b && this.c == earbudStatus.c && this.d == earbudStatus.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + l.c(l.c(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "EarbudStatus(batteryLevel=" + this.a + ", isCharging=" + this.b + ", isInEar=" + this.c + ", isInCase=" + this.d + ")";
    }

    public /* synthetic */ EarbudStatus() {
        this(-1, false, false, false);
    }
}
