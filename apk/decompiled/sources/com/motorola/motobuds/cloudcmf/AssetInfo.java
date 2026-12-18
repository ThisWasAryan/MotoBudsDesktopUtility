package com.motorola.motobuds.cloudcmf;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.e3;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/cloudcmf/AssetInfo;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class AssetInfo {
    public final String a;
    public final int b;
    public final String c;

    public AssetInfo(String str, int i, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AssetInfo)) {
            return false;
        }
        AssetInfo assetInfo = (AssetInfo) obj;
        return Intrinsics.a(this.a, assetInfo.a) && this.b == assetInfo.b && Intrinsics.a(this.c, assetInfo.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + l.a(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return l.p(e3.q("AssetInfo(modelId=", this.b, this.a, ", colorId=", ", internalName="), this.c, ")");
    }
}
