package com.motorola.budslib.kmp.sdk.constant.configs;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.wa;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/configs/SpatialAudioConfig;", "Lcom/motorola/budslib/kmp/sdk/constant/configs/BudsConfig;", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class SpatialAudioConfig extends BudsConfig {
    public int b;
    public int c;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/configs/SpatialAudioConfig$Companion;", "", "", "INDEX_SPATIAL_AUDIO_SUPPORT", "I", "INDEX_SPATIAL_AUDIO_STATE", "SPATIAL_AUDIO_OFF", "SPATIAL_AUDIO_STATIC", "SPATIAL_AUDIO_DYNAMIC", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public SpatialAudioConfig(int i, int i2) {
        i = (i2 & 2) != 0 ? -1 : i;
        this.b = -1;
        this.c = i;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    public final void b(int[] iArr) {
        iArr.getClass();
        if (iArr.length >= 2) {
            this.b = iArr[0];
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
        return 8;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    public final void e(BudsConfig budsConfig) {
        budsConfig.getClass();
        if (budsConfig instanceof SpatialAudioConfig) {
            SpatialAudioConfig spatialAudioConfig = (SpatialAudioConfig) budsConfig;
            int i = spatialAudioConfig.b;
            if (i != -1) {
                this.b = i;
            }
            int i2 = spatialAudioConfig.c;
            if (i2 != -1) {
                this.c = i2;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpatialAudioConfig)) {
            return false;
        }
        SpatialAudioConfig spatialAudioConfig = (SpatialAudioConfig) obj;
        return this.b == spatialAudioConfig.b && this.c == spatialAudioConfig.c;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    public final void f(int i) {
        this.c = i;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    public final int[] g() {
        return new int[]{this.b, this.c};
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + (Integer.hashCode(this.b) * 31);
    }

    public final String toString() {
        return wa.d(this.b, this.c, "SpatialAudioConfig(support=", ", state=", ")");
    }
}
