package com.motorola.budslib.kmp.sdk.constant.infos;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/infos/NameInfo;", "Lcom/motorola/budslib/kmp/sdk/constant/infos/BudsInfo;", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class NameInfo extends BudsInfo {
    public String a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/infos/NameInfo$Companion;", "", "", "INDEX_DEVICE_NAME", "I", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo
    public final int a() {
        return 6;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo
    public final void b(BudsInfo budsInfo) {
        budsInfo.getClass();
        if (budsInfo instanceof NameInfo) {
            this.a = ((NameInfo) budsInfo).a;
        } else {
            super.b(budsInfo);
        }
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo
    public final void c(Object obj) {
        obj.getClass();
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            return;
        }
        this.a = str;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo
    public final Object d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NameInfo) && Intrinsics.a(this.a, ((NameInfo) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return l.k("NameInfo(name=", this.a, ")");
    }
}
