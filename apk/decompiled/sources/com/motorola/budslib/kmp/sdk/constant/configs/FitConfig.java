package com.motorola.budslib.kmp.sdk.constant.configs;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import defpackage.wa;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/configs/FitConfig;", "Lcom/motorola/budslib/kmp/sdk/constant/configs/BudsConfig;", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class FitConfig extends BudsConfig {
    public int b;
    public int c;
    public int d;
    public int e;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0004¨\u0006\u000e"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/configs/FitConfig$Companion;", "", "", "INDEX_FIT_STATE", "I", "INDEX_FIT_LEFT", "INDEX_FIT_RIGHT", "FIT_STATE_UNKNOWN", "FIT_STATE_STOP", "FIT_STATE_START", "FIT_RESULT_UNKNOWN", "FIT_RESULT_GOOD", "FIT_RESULT_BAD", "FIT_RESULT_FAIL", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public FitConfig(int i) {
        int i2 = (i & 8) != 0 ? 3 : 4;
        this.b = -1;
        this.c = -1;
        this.d = -1;
        this.e = i2;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    public final void b(int[] iArr) {
        iArr.getClass();
        if (iArr.length >= 3) {
            this.b = iArr[0];
            this.c = iArr[1];
            this.d = iArr[2];
        }
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getB() {
        return this.b;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getE() {
        return this.e;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    public final void e(BudsConfig budsConfig) {
        budsConfig.getClass();
        if (budsConfig instanceof FitConfig) {
            FitConfig fitConfig = (FitConfig) budsConfig;
            int i = fitConfig.b;
            if (i != -1) {
                this.b = i;
            }
            int i2 = fitConfig.c;
            if (i2 != -1) {
                this.c = i2;
            }
            int i3 = fitConfig.d;
            if (i3 != -1) {
                this.d = i3;
            }
            int i4 = fitConfig.e;
            if (i4 != 3) {
                this.e = i4;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FitConfig)) {
            return false;
        }
        FitConfig fitConfig = (FitConfig) obj;
        return this.b == fitConfig.b && this.c == fitConfig.c && this.d == fitConfig.d && this.e == fitConfig.e;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    public final void f(int i) {
        this.b = i;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    public final int[] g() {
        return new int[]{this.b, this.c, this.d};
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + l.a(this.d, l.a(this.c, Integer.hashCode(this.b) * 31, 31), 31);
    }

    public final String toString() {
        int i = this.b;
        int i2 = this.c;
        int i3 = this.d;
        int i4 = this.e;
        StringBuilder sbH = wa.h(i, i2, "FitConfig(state=", ", leftFitResult=", ", rightFitResult=");
        sbH.append(i3);
        sbH.append(", configTypeId=");
        sbH.append(i4);
        sbH.append(")");
        return sbH.toString();
    }
}
