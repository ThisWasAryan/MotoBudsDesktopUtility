package com.motorola.motobuds.appfunctions;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/appfunctions/BatteryInfo;", "", "appFunction_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class BatteryInfo {
    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof BatteryInfo);
    }

    public final int hashCode() {
        return Integer.hashCode(0) + l.a(0, Integer.hashCode(0) * 31, 31);
    }

    public final String toString() {
        return "BatteryInfo(leftBattery=0, rightBattery=0, caseBattery=0)";
    }
}
