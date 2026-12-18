package com.motorola.budslib.kmp.sdk.constant.configs;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import defpackage.wa;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/configs/AudioSharingConfig;", "Lcom/motorola/budslib/kmp/sdk/constant/configs/BudsConfig;", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class AudioSharingConfig extends BudsConfig {
    public int b = -1;
    public int c = -1;
    public int d = 0;
    public String e = "";
    public byte[] f = new byte[0];

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0004¨\u0006\r"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/configs/AudioSharingConfig$Companion;", "", "", "INDEX_AUDIO_SHARING_SUPPORT", "I", "INDEX_AUDIO_SHARING_STATE", "AUDIO_SHARING_STATE_UNKNOWN", "AUDIO_SHARING_STATE_SCANNING", "AUDIO_SHARING_STATE_CONNECTED", "AUDIO_SHARING_STATE_DISCONNECTED", "AUDIO_SHARING_CMD_DISCONNECT", "AUDIO_SHARING_CMD_CONNECT", "AUDIO_SHARING_CMD_JOIN", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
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
    public final int getE() {
        return 36;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    public final void e(BudsConfig budsConfig) {
        budsConfig.getClass();
        if (budsConfig instanceof AudioSharingConfig) {
            AudioSharingConfig audioSharingConfig = (AudioSharingConfig) budsConfig;
            int i = audioSharingConfig.b;
            if (i != -1) {
                this.b = i;
            }
            int i2 = audioSharingConfig.c;
            if (i2 != -1) {
                this.c = i2;
            }
            int i3 = audioSharingConfig.d;
            if (i3 != 0) {
                this.d = i3;
            }
            if (audioSharingConfig.e.length() > 0) {
                this.e = audioSharingConfig.e;
            }
            byte[] bArr = audioSharingConfig.f;
            if (bArr.length == 0) {
                return;
            }
            this.f = bArr;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioSharingConfig)) {
            return false;
        }
        AudioSharingConfig audioSharingConfig = (AudioSharingConfig) obj;
        return this.b == audioSharingConfig.b && this.c == audioSharingConfig.c && this.d == audioSharingConfig.d && Intrinsics.a(this.e, audioSharingConfig.e) && Arrays.equals(this.f, audioSharingConfig.f);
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
        return Arrays.hashCode(this.f) + l.e(this.e, ((((this.b * 31) + this.c) * 31) + this.d) * 31, 31);
    }

    public final String toString() {
        int i = this.b;
        int i2 = this.c;
        int i3 = this.d;
        String str = this.e;
        String string = Arrays.toString(this.f);
        StringBuilder sbH = wa.h(i, i2, "AudioSharingConfig(support=", ", state=", ", broadcastId=");
        sbH.append(i3);
        sbH.append(", broadcastName=");
        sbH.append(str);
        sbH.append(", broadcastCode=");
        return l.p(sbH, string, ")");
    }
}
