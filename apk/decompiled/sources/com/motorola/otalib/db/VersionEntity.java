package com.motorola.otalib.db;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import defpackage.wa;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/db/VersionEntity;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final /* data */ class VersionEntity {
    public final Long a;
    public final String b;
    public final String c;
    public final String d;
    public final byte[] e;
    public final String f;
    public final String g;
    public final Boolean h;
    public final long i;

    public VersionEntity(Long l, String str, String str2, String str3, byte[] bArr, String str4, String str5, Boolean bool, long j) {
        this.a = l;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = bArr;
        this.f = str4;
        this.g = str5;
        this.h = bool;
        this.i = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VersionEntity)) {
            return false;
        }
        VersionEntity versionEntity = (VersionEntity) obj;
        return Intrinsics.a(this.a, versionEntity.a) && this.b.equals(versionEntity.b) && this.c.equals(versionEntity.c) && Intrinsics.a(this.d, versionEntity.d) && Intrinsics.a(this.e, versionEntity.e) && Intrinsics.a(this.f, versionEntity.f) && Intrinsics.a(this.g, versionEntity.g) && Intrinsics.a(this.h, versionEntity.h) && this.i == versionEntity.i;
    }

    public final int hashCode() {
        Long l = this.a;
        int iE = l.e(this.c, l.e(this.b, (l == null ? 0 : l.hashCode()) * 31, 31), 31);
        String str = this.d;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        byte[] bArr = this.e;
        int iHashCode2 = (iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        String str2 = this.f;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.h;
        return Long.hashCode(this.i) + ((iHashCode4 + (bool != null ? bool.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String string = Arrays.toString(this.e);
        StringBuilder sb = new StringBuilder("VersionEntity(time=");
        sb.append(this.a);
        sb.append(", version=");
        sb.append(this.b);
        sb.append(", state=");
        wa.o(sb, this.c, ", repository=", this.d, ", metadata=");
        wa.o(sb, string, ", status=", this.f, ", info=");
        sb.append(this.g);
        sb.append(", dirty=");
        sb.append(this.h);
        sb.append(", updateVia=");
        return l.i(this.i, ")", sb);
    }
}
