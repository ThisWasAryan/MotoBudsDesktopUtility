package com.motorola.budslib.kmp.sdk.constant.infos;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import defpackage.wa;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/infos/BatteryInfo;", "Lcom/motorola/budslib/kmp/sdk/constant/infos/BudsInfo;", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class BatteryInfo extends BudsInfo {
    public int a;
    public int b;
    public int c;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/infos/BatteryInfo$Companion;", "", "", "INDEX_BATTERY_CASE", "I", "INDEX_BATTERY_LEFT", "INDEX_BATTERY_RIGHT", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public BatteryInfo(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo
    public final int a() {
        return 2;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo
    public final void b(BudsInfo budsInfo) {
        budsInfo.getClass();
        if (!(budsInfo instanceof BatteryInfo)) {
            super.b(budsInfo);
            return;
        }
        BatteryInfo batteryInfo = (BatteryInfo) budsInfo;
        this.a = batteryInfo.a;
        this.b = batteryInfo.b;
        this.c = batteryInfo.c;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo
    public final void c(Object obj) {
        obj.getClass();
        int[] iArr = obj instanceof int[] ? (int[]) obj : null;
        if (iArr != null && iArr.length >= 3) {
            this.c = iArr[0];
            this.a = iArr[1];
            this.b = iArr[2];
        }
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo
    public final Object d() {
        return new int[]{this.c, this.a, this.b};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BatteryInfo)) {
            return false;
        }
        BatteryInfo batteryInfo = (BatteryInfo) obj;
        return this.a == batteryInfo.a && this.b == batteryInfo.b && this.c == batteryInfo.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + l.a(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        int i = this.a;
        int i2 = this.b;
        return wa.g(wa.h(i, i2, "BatteryInfo(leftLevel=", ", rightLevel=", ", caseLevel="), this.c, ")");
    }
}
