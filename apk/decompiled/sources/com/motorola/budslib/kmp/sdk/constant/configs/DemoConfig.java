package com.motorola.budslib.kmp.sdk.constant.configs;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import defpackage.wa;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/configs/DemoConfig;", "Lcom/motorola/budslib/kmp/sdk/constant/configs/BudsConfig;", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class DemoConfig extends BudsConfig {
    public int b = -1;
    public int c = 0;
    public boolean d = false;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/configs/DemoConfig$Companion;", "", "", "INDEX_DEMO_SUPPORT", "I", "INDEX_DEMO_STATE", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    public final void b(int[] iArr) {
        iArr.getClass();
        if (iArr.length >= 2) {
            int i = iArr[0];
            this.b = i;
            this.d = i == 1;
            this.c = iArr[1];
        }
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getC() {
        return this.c;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    /* JADX INFO: renamed from: d */
    public final int getB() {
        return 0;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    public final void e(BudsConfig budsConfig) {
        budsConfig.getClass();
        if (budsConfig instanceof DemoConfig) {
            DemoConfig demoConfig = (DemoConfig) budsConfig;
            int i = demoConfig.b;
            if (i != -1) {
                this.b = i;
                this.d = demoConfig.b == 1;
            } else if (demoConfig.d) {
                this.d = true;
                this.b = 1;
            }
            int i2 = demoConfig.c;
            if (i2 != -1) {
                this.c = i2;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DemoConfig)) {
            return false;
        }
        DemoConfig demoConfig = (DemoConfig) obj;
        return this.b == demoConfig.b && this.c == demoConfig.c && this.d == demoConfig.d;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    public final void f(int i) {
        this.c = i;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    public final int[] g() {
        int i = this.b;
        if (i == -1) {
            i = this.d ? 1 : 0;
        }
        return new int[]{i, this.c};
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + l.a(this.c, Integer.hashCode(this.b) * 31, 31);
    }

    public final String toString() {
        int i = this.b;
        int i2 = this.c;
        boolean z = this.d;
        StringBuilder sbH = wa.h(i, i2, "DemoConfig(support=", ", state=", ", isSupported=");
        sbH.append(z);
        sbH.append(")");
        return sbH.toString();
    }
}
