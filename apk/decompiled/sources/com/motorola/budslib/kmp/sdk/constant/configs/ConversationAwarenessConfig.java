package com.motorola.budslib.kmp.sdk.constant.configs;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.wa;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/configs/ConversationAwarenessConfig;", "Lcom/motorola/budslib/kmp/sdk/constant/configs/BudsConfig;", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class ConversationAwarenessConfig extends BudsConfig {
    public int b = -1;
    public int c = -1;
    public int d = -1;
    public int e = -1;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/configs/ConversationAwarenessConfig$Companion;", "", "", "INDEX_CONVERSATION_AWARENESS_CONFIG_SUPPORT", "I", "INDEX_CONVERSATION_AWARENESS_CONFIG_STATE", "INDEX_CONVERSATION_AWARENESS_OWN_VOICE_DURATION", "INDEX_CONVERSATION_AWARENESS_OTHER_VOICE_DURATION", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    public final void b(int[] iArr) {
        iArr.getClass();
        if (iArr.length >= 2) {
            this.b = iArr[0];
            this.c = iArr[1];
        }
        if (iArr.length >= 3) {
            this.d = iArr[2];
        }
        if (iArr.length >= 4) {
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
    public final int getB() {
        return 41;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig
    public final void e(BudsConfig budsConfig) {
        budsConfig.getClass();
        if (budsConfig instanceof ConversationAwarenessConfig) {
            ConversationAwarenessConfig conversationAwarenessConfig = (ConversationAwarenessConfig) budsConfig;
            int i = conversationAwarenessConfig.b;
            if (i != -1) {
                this.b = i;
            }
            int i2 = conversationAwarenessConfig.c;
            if (i2 != -1) {
                this.c = i2;
            }
            int i3 = conversationAwarenessConfig.d;
            if (i3 != -1) {
                this.d = i3;
            }
            int i4 = conversationAwarenessConfig.e;
            if (i4 != -1) {
                this.e = i4;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConversationAwarenessConfig)) {
            return false;
        }
        ConversationAwarenessConfig conversationAwarenessConfig = (ConversationAwarenessConfig) obj;
        return this.b == conversationAwarenessConfig.b && this.c == conversationAwarenessConfig.c && this.d == conversationAwarenessConfig.d && this.e == conversationAwarenessConfig.e;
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
        return (((((this.b * 31) + this.c) * 31) + this.d) * 31) + this.e;
    }

    public final String toString() {
        int i = this.b;
        int i2 = this.c;
        int i3 = this.d;
        int i4 = this.e;
        StringBuilder sbH = wa.h(i, i2, "ConversationAwarenessConfig(support=", ", state=", ", ownVoiceDuration=");
        sbH.append(i3);
        sbH.append(", otherVoiceDuration=");
        sbH.append(i4);
        sbH.append(")");
        return sbH.toString();
    }
}
