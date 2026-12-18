package com.motorola.otalib.db;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/db/StatusEntity;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final /* data */ class StatusEntity {
    public final long a;
    public final Long b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final long n;

    public StatusEntity(long j, Long l, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, long j2) {
        this.a = j;
        this.b = l;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = str9;
        this.l = str10;
        this.m = str11;
        this.n = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StatusEntity)) {
            return false;
        }
        StatusEntity statusEntity = (StatusEntity) obj;
        return this.a == statusEntity.a && Intrinsics.a(this.b, statusEntity.b) && this.c.equals(statusEntity.c) && Intrinsics.a(this.d, statusEntity.d) && Intrinsics.a(this.e, statusEntity.e) && this.f.equals(statusEntity.f) && Intrinsics.a(this.g, statusEntity.g) && Intrinsics.a(this.h, statusEntity.h) && Intrinsics.a(this.i, statusEntity.i) && Intrinsics.a(this.j, statusEntity.j) && Intrinsics.a(this.k, statusEntity.k) && this.l.equals(statusEntity.l) && this.m.equals(statusEntity.m) && this.n == statusEntity.n;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        Long l = this.b;
        int iE = l.e(this.c, (iHashCode + (l == null ? 0 : l.hashCode())) * 31, 31);
        String str = this.d;
        int iHashCode2 = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iE2 = l.e(this.f, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.g;
        int iHashCode3 = (iE2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.i;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.j;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.k;
        return Long.hashCode(this.n) + l.e(this.m, l.e(this.l, (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StatusEntity(id=");
        sb.append(this.a);
        sb.append(", time=");
        sb.append(this.b);
        wa.o(sb, ", dev=", this.c, ", src=", this.d);
        wa.o(sb, ", dest=", this.e, ", state=", this.f);
        wa.o(sb, ", status=", this.g, ", info=", this.h);
        wa.o(sb, ", repository=", this.i, ", reportingTag=", this.j);
        wa.o(sb, ", trackingId=", this.k, ", srcSha1=", this.l);
        sb.append(", targetSha1=");
        sb.append(this.m);
        sb.append(", updateVia=");
        return l.i(this.n, ")", sb);
    }
}
