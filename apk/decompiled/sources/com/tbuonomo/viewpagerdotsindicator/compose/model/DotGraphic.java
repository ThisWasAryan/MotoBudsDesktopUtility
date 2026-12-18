package com.tbuonomo.viewpagerdotsindicator.compose.model;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/tbuonomo/viewpagerdotsindicator/compose/model/DotGraphic;", "", "viewpagerdotsindicator_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final /* data */ class DotGraphic {
    public final float a;
    public final long b;
    public final Shape c;
    public final long d;

    public DotGraphic() {
        long j = Color.c;
        RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.a;
        this.a = 12.0f;
        this.b = j;
        this.c = roundedCornerShape;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DotGraphic)) {
            return false;
        }
        DotGraphic dotGraphic = (DotGraphic) obj;
        return Dp.a(this.a, dotGraphic.a) && Color.c(this.b, dotGraphic.b) && Intrinsics.a(this.c, dotGraphic.c) && Color.c(this.d, dotGraphic.d);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.a) * 31;
        int i = Color.h;
        return Long.hashCode(this.d) + ((this.c.hashCode() + l.b(iHashCode, 31, this.b)) * 961);
    }

    public final String toString() {
        String strB = Dp.b(this.a);
        String strI = Color.i(this.b);
        String strI2 = Color.i(this.d);
        StringBuilder sbT = l.t("DotGraphic(size=", strB, ", color=", strI, ", shape=");
        sbT.append(this.c);
        sbT.append(", borderWidth=null, borderColor=");
        sbT.append(strI2);
        sbT.append(")");
        return sbT.toString();
    }
}
