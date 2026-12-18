package com.motorola.budslib.kmp.sdk.constant.configs;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/configs/ToggleConfigs;", "Lcom/motorola/budslib/kmp/sdk/constant/configs/BudsConfig;", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class ToggleConfigs extends BudsConfig {
    public int[] b;
    public int[] c;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/configs/ToggleConfigs$Companion;", "", "", "TOGGLE_CONFIG_MAX_SIZE", "I", "MAX_SIZE", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public ToggleConfigs(int[] iArr, int[] iArr2) {
        this.b = iArr;
        this.c = iArr2;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    public final void b(int[] iArr) {
        iArr.getClass();
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    /* JADX INFO: renamed from: d */
    public final int getE() {
        return 12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ToggleConfigs)) {
            return false;
        }
        ToggleConfigs toggleConfigs = (ToggleConfigs) obj;
        return Arrays.equals(this.b, toggleConfigs.b) && Arrays.equals(this.c, toggleConfigs.c);
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    public final int[] g() {
        return ArraysKt.M(this.b, this.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + (Arrays.hashCode(this.b) * 31);
    }

    public final String toString() {
        return e3.m("ToggleConfigs(leftConfigs=", Arrays.toString(this.b), ", rightConfigs=", Arrays.toString(this.c), ")");
    }
}
