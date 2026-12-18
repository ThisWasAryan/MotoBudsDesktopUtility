package com.motorola.budslib.kmp.sdk.constant.configs;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.wa;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/configs/LogCollectDataConfig;", "Lcom/motorola/budslib/kmp/sdk/constant/configs/BudsConfig;", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class LogCollectDataConfig extends BudsConfig {
    public final int b;
    public int c;
    public int d;
    public byte[] e;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/configs/LogCollectDataConfig$Companion;", "", "", "INDEX_LOGCOLLECT_DATA_SUPPORT", "I", "INDEX_LOGCOLLECT_DATA_STATE", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public LogCollectDataConfig(int i, int i2) {
        this.b = (i2 & 1) != 0 ? 32 : i;
        this.c = -1;
        this.d = -1;
        this.e = new byte[0];
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    public final void b(int[] iArr) {
        iArr.getClass();
        if (iArr.length >= 1) {
            this.c = iArr[0];
            if (iArr.length >= 2) {
                this.d = iArr[1];
            }
        }
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getD() {
        return this.d;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getB() {
        return this.b;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    public final void e(BudsConfig budsConfig) {
        budsConfig.getClass();
        if (budsConfig instanceof LogCollectDataConfig) {
            LogCollectDataConfig logCollectDataConfig = (LogCollectDataConfig) budsConfig;
            int i = logCollectDataConfig.c;
            if (i != -1) {
                this.c = i;
            }
            int i2 = logCollectDataConfig.d;
            if (i2 != -1) {
                this.d = i2;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || LogCollectDataConfig.class != obj.getClass()) {
            return false;
        }
        LogCollectDataConfig logCollectDataConfig = (LogCollectDataConfig) obj;
        return this.b == logCollectDataConfig.b && this.c == logCollectDataConfig.c && this.d == logCollectDataConfig.d && Arrays.equals(this.e, logCollectDataConfig.e);
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    public final void f(int i) {
        this.d = i;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    public final int[] g() {
        return new int[]{this.c, this.d};
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + (((((this.b * 31) + this.c) * 31) + this.d) * 31);
    }

    public final String toString() {
        int i = this.c;
        int i2 = this.d;
        String string = Arrays.toString(this.e);
        StringBuilder sbH = wa.h(this.b, i, "LogCollectDataConfig(typeId=", ", support=", ", state=");
        sbH.append(i2);
        sbH.append(", data=");
        sbH.append(string);
        sbH.append(")");
        return sbH.toString();
    }
}
