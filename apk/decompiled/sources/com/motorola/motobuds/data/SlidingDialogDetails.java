package com.motorola.motobuds.data;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.motobuds.common.AssetManagerUtil;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/SlidingDialogDetails;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class SlidingDialogDetails {
    public final String a;
    public final String b;
    public final Integer c;
    public final String d;
    public final String e;
    public final AssetManagerUtil.IMAGE f;

    public SlidingDialogDetails(String str, String str2, Integer num, String str3, String str4, int i) {
        AssetManagerUtil.IMAGE image = AssetManagerUtil.IMAGE.BOTH_GESTURE_INDICATION;
        num = (i & 4) != 0 ? null : num;
        str3 = (i & 8) != 0 ? null : str3;
        str4 = (i & 16) != 0 ? null : str4;
        image = (i & 32) != 0 ? null : image;
        this.a = str;
        this.b = str2;
        this.c = num;
        this.d = str3;
        this.e = str4;
        this.f = image;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SlidingDialogDetails)) {
            return false;
        }
        SlidingDialogDetails slidingDialogDetails = (SlidingDialogDetails) obj;
        return this.a.equals(slidingDialogDetails.a) && this.b.equals(slidingDialogDetails.b) && Intrinsics.a(this.c, slidingDialogDetails.c) && Intrinsics.a(this.d, slidingDialogDetails.d) && Intrinsics.a(this.e, slidingDialogDetails.e) && this.f == slidingDialogDetails.f;
    }

    public final int hashCode() {
        int iE = l.e(this.b, this.a.hashCode() * 31, 31);
        Integer num = this.c;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        AssetManagerUtil.IMAGE image = this.f;
        return iHashCode3 + (image != null ? image.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = l.t("SlidingDialogDetails(title=", this.a, ", message=", this.b, ", imageviewResId=");
        sbT.append(this.c);
        sbT.append(", modelId=");
        sbT.append(this.d);
        sbT.append(", colorId=");
        sbT.append(this.e);
        sbT.append(", imageSrc=");
        sbT.append(this.f);
        sbT.append(")");
        return sbT.toString();
    }
}
