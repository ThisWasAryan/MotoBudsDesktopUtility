package com.motorola.budslib.kmp.models;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/models/BatteryState;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class BatteryState {
    public final int a;
    public final boolean b;
    public final boolean c;

    public BatteryState(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    public static BatteryState a(BatteryState batteryState, int i, boolean z, boolean z2, int i2) {
        if ((i2 & 1) != 0) {
            i = batteryState.a;
        }
        if ((i2 & 2) != 0) {
            z = batteryState.b;
        }
        if ((i2 & 4) != 0) {
            z2 = batteryState.c;
        }
        batteryState.getClass();
        return new BatteryState(i, z, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BatteryState)) {
            return false;
        }
        BatteryState batteryState = (BatteryState) obj;
        return this.a == batteryState.a && this.b == batteryState.b && this.c == batteryState.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + l.c(Integer.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "BatteryState(level=" + this.a + ", isCharging=" + this.b + ", isConnected=" + this.c + ")";
    }

    public /* synthetic */ BatteryState() {
        this(-1, false, false);
    }
}
