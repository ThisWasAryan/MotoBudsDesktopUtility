package com.motorola.budslib.kmp.sdk.constant.infos;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/infos/PrimaryEarbud;", "Lcom/motorola/budslib/kmp/sdk/constant/infos/BudsInfo;", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class PrimaryEarbud extends BudsInfo {
    public int a;
    public String b;
    public String c;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/infos/PrimaryEarbud$Companion;", "", "", "INDEX_PRIMARY_EARBUD", "I", "INDEX_PRIMARY_EARBUD_ADDRESS", "INDEX_SECOND_EARBUD_ADDRESS", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public /* synthetic */ PrimaryEarbud(int i, int i2) {
        this("", (i2 & 1) != 0 ? -1 : i, "");
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo
    public final int a() {
        return 3;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo
    public final void b(BudsInfo budsInfo) {
        budsInfo.getClass();
        if (!(budsInfo instanceof PrimaryEarbud)) {
            super.b(budsInfo);
            return;
        }
        PrimaryEarbud primaryEarbud = (PrimaryEarbud) budsInfo;
        this.a = primaryEarbud.a;
        this.b = primaryEarbud.b;
        this.c = primaryEarbud.c;
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo
    public final void c(Object obj) {
        obj.getClass();
        if (obj instanceof Integer) {
            this.a = ((Number) obj).intValue();
            return;
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            if (iArr.length == 0) {
                return;
            }
            this.a = iArr[0];
            return;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length >= 1) {
                Object obj2 = objArr[0];
                Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
                this.a = num != null ? num.intValue() : -1;
            }
            if (objArr.length >= 2) {
                Object obj3 = objArr[1];
                String str = obj3 instanceof String ? (String) obj3 : null;
                if (str == null) {
                    str = "";
                }
                this.b = str;
            }
            if (objArr.length >= 3) {
                Object obj4 = objArr[2];
                String str2 = obj4 instanceof String ? (String) obj4 : null;
                this.c = str2 != null ? str2 : "";
            }
        }
    }

    @Override // com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo
    public final Object d() {
        return new Object[]{Integer.valueOf(this.a), this.b, this.c};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrimaryEarbud)) {
            return false;
        }
        PrimaryEarbud primaryEarbud = (PrimaryEarbud) obj;
        return this.a == primaryEarbud.a && Intrinsics.a(this.b, primaryEarbud.b) && Intrinsics.a(this.c, primaryEarbud.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + l.e(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        int i = this.a;
        String str = this.b;
        String str2 = this.c;
        StringBuilder sb = new StringBuilder("PrimaryEarbud(budsUnit=");
        sb.append(i);
        sb.append(", priAddress=");
        sb.append(str);
        sb.append(", secAddress=");
        return l.p(sb, str2, ")");
    }

    public PrimaryEarbud(String str, int i, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }
}
