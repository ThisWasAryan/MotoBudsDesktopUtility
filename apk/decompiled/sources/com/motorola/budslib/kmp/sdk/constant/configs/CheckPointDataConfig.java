package com.motorola.budslib.kmp.sdk.constant.configs;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import defpackage.wa;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/configs/CheckPointDataConfig;", "Lcom/motorola/budslib/kmp/sdk/constant/configs/BudsConfig;", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class CheckPointDataConfig extends BudsConfig {
    public final int b;
    public int c;
    public int d;
    public final byte[] e;
    public final List f;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/configs/CheckPointDataConfig$Companion;", "", "", "INDEX_CHECKPOINT_DATA_SUPPORT", "I", "INDEX_CHECKPOINT_DATA_STATE", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public CheckPointDataConfig(int i, int i2, byte[] bArr, ArrayList arrayList, int i3) {
        i2 = (i3 & 4) != 0 ? -1 : i2;
        bArr = (i3 & 8) != 0 ? new byte[0] : bArr;
        List list = (i3 & 16) != 0 ? EmptyList.f : arrayList;
        bArr.getClass();
        this.b = i;
        this.c = -1;
        this.d = i2;
        this.e = bArr;
        this.f = list;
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

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CheckPointDataConfig)) {
            return false;
        }
        CheckPointDataConfig checkPointDataConfig = (CheckPointDataConfig) obj;
        return this.b == checkPointDataConfig.b && this.c == checkPointDataConfig.c && this.d == checkPointDataConfig.d && this.e.equals(checkPointDataConfig.e) && this.f.equals(checkPointDataConfig.f);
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
        return this.f.hashCode() + ((Arrays.hashCode(this.e) + l.a(this.d, l.a(this.c, Integer.hashCode(this.b) * 31, 31), 31)) * 31);
    }

    public final String toString() {
        int i = this.c;
        int i2 = this.d;
        String string = Arrays.toString(this.e);
        StringBuilder sbH = wa.h(this.b, i, "CheckPointDataConfig(typeId=", ", support=", ", state=");
        sbH.append(i2);
        sbH.append(", data=");
        sbH.append(string);
        sbH.append(", checkpointData=");
        sbH.append(this.f);
        sbH.append(")");
        return sbH.toString();
    }
}
