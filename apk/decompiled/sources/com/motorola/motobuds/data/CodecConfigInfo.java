package com.motorola.motobuds.data;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.l;
import defpackage.wa;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/CodecConfigInfo;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class CodecConfigInfo {
    public final int a;
    public final String b;
    public final List c;
    public final List d;
    public final List e;
    public final int f;

    public CodecConfigInfo(int i, String str, ListBuilder listBuilder, ListBuilder listBuilder2, ListBuilder listBuilder3, int i2) {
        listBuilder.getClass();
        listBuilder2.getClass();
        listBuilder3.getClass();
        this.a = i;
        this.b = str;
        this.c = listBuilder;
        this.d = listBuilder2;
        this.e = listBuilder3;
        this.f = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CodecConfigInfo)) {
            return false;
        }
        CodecConfigInfo codecConfigInfo = (CodecConfigInfo) obj;
        return this.a == codecConfigInfo.a && this.b.equals(codecConfigInfo.b) && Intrinsics.a(this.c, codecConfigInfo.c) && Intrinsics.a(this.d, codecConfigInfo.d) && Intrinsics.a(this.e, codecConfigInfo.e) && this.f == codecConfigInfo.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + l.f(this.e, l.f(this.d, l.f(this.c, l.e(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        String str;
        String strD = this.c.isEmpty() ? "Unknown" : CollectionsKt.D(this.c, "|", null, null, null, 62);
        String strD2 = this.d.isEmpty() ? "Unknown" : CollectionsKt.D(this.d, "|", null, null, null, 62);
        String strD3 = this.e.isEmpty() ? "Unknown" : CollectionsKt.D(this.e, "|", null, null, null, 62);
        int i = this.f;
        if (i > 0) {
            str = i + " bps";
        } else {
            str = "auto";
        }
        StringBuilder sb = new StringBuilder("Codectype ");
        sb.append(this.a);
        sb.append(" | ");
        sb.append(this.b);
        sb.append(" | SR=");
        wa.o(sb, strD, " Hz | BPS=", strD2, "-bit | Ch=");
        sb.append(strD3);
        sb.append(" | BR=");
        sb.append(str);
        return sb.toString();
    }
}
