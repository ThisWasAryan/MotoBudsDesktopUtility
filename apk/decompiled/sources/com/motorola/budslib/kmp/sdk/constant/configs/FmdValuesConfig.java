package com.motorola.budslib.kmp.sdk.constant.configs;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import defpackage.wa;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/configs/FmdValuesConfig;", "Lcom/motorola/budslib/kmp/sdk/constant/configs/BudsConfig;", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class FmdValuesConfig extends BudsConfig {
    public int b = -1;
    public int c = -1;
    public int d = -1;
    public int e = -1;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/configs/FmdValuesConfig$Companion;", "", "", "INDEX_FMD_VALUES_CONFIG_SUPPORT", "I", "INDEX_FMD_STATE", "INDEX_FMD_WAKEUP_INTERVAL", "INDEX_FMD_ADV_DURATION", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    public final void b(int[] iArr) {
        iArr.getClass();
        if (iArr.length >= 4) {
            this.b = iArr[0];
            this.c = iArr[1];
            this.d = iArr[2];
            this.e = iArr[3];
        }
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getC() {
        return this.c;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    /* JADX INFO: renamed from: d */
    public final int getE() {
        return 24;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    public final void e(BudsConfig budsConfig) {
        budsConfig.getClass();
        if (budsConfig instanceof FmdValuesConfig) {
            FmdValuesConfig fmdValuesConfig = (FmdValuesConfig) budsConfig;
            int i = fmdValuesConfig.b;
            if (i != -1) {
                this.b = i;
            }
            int i2 = fmdValuesConfig.c;
            if (i2 != -1) {
                this.c = i2;
            }
            int i3 = fmdValuesConfig.d;
            if (i3 != -1) {
                this.d = i3;
            }
            int i4 = fmdValuesConfig.e;
            if (i4 != -1) {
                this.e = i4;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FmdValuesConfig)) {
            return false;
        }
        FmdValuesConfig fmdValuesConfig = (FmdValuesConfig) obj;
        return this.b == fmdValuesConfig.b && this.c == fmdValuesConfig.c && this.d == fmdValuesConfig.d && this.e == fmdValuesConfig.e;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    public final void f(int i) {
        this.c = i;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    public final int[] g() {
        return new int[]{this.b, this.c, this.d, this.e};
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + l.a(this.d, l.a(this.c, Integer.hashCode(this.b) * 31, 31), 31);
    }

    public final String toString() {
        int i = this.b;
        int i2 = this.c;
        int i3 = this.d;
        int i4 = this.e;
        StringBuilder sbH = wa.h(i, i2, "FmdValuesConfig(support=", ", state=", ", wakeupInterval=");
        sbH.append(i3);
        sbH.append(", advDuration=");
        sbH.append(i4);
        sbH.append(")");
        return sbH.toString();
    }
}
