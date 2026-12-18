package com.motorola.budslib.kmp.sdk.constant.infos;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/infos/ChannelIdInfo;", "Lcom/motorola/budslib/kmp/sdk/constant/infos/BudsInfo;", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class ChannelIdInfo extends BudsInfo {
    public int a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0004¨\u0006\u000b"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/infos/ChannelIdInfo$Companion;", "", "", "INDEX_CHANNEL_ID", "I", "CHANNEL_ID_UNKNOWN", "CHANNEL_ID_GLOBAL", "CHANNEL_ID_INDIA", "CHANNEL_ID_JAPAN", "CHANNEL_ID_CHINA", "CHANNEL_ID_NA", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public ChannelIdInfo(int i) {
        this.a = i;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo
    public final int a() {
        return 8;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo
    public final void b(BudsInfo budsInfo) {
        budsInfo.getClass();
        if (budsInfo instanceof ChannelIdInfo) {
            this.a = ((ChannelIdInfo) budsInfo).a;
        } else {
            super.b(budsInfo);
        }
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo
    public final void c(Object obj) {
        obj.getClass();
        int[] iArr = obj instanceof int[] ? (int[]) obj : null;
        if (iArr != null && iArr.length > 0) {
            this.a = iArr[0];
        }
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo
    public final Object d() {
        return new int[]{this.a};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChannelIdInfo) && this.a == ((ChannelIdInfo) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return e3.j("ChannelIdInfo(channelId=", this.a, ")");
    }
}
