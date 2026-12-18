package com.google.android.appfunctions.schema.internal.dependencies;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzcq implements zzcb {
    public final zzce a;
    public final String b;
    public final Object[] c;
    public final int d;

    public zzcq(zzce zzceVar, String str, Object[] objArr) {
        this.a = zzceVar;
        this.b = str;
        this.c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.d = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 1;
        int i3 = 13;
        while (true) {
            int i4 = i2 + 1;
            char cCharAt2 = str.charAt(i2);
            if (cCharAt2 < 55296) {
                this.d = i | (cCharAt2 << i3);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i3;
                i3 += 13;
                i2 = i4;
            }
        }
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzcb
    public final boolean a() {
        return (this.d & 2) == 2;
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzcb
    public final int f() {
        int i = this.d;
        if ((i & 1) != 0) {
            return 1;
        }
        return (i & 4) == 4 ? 3 : 2;
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzcb
    public final zzce i() {
        return this.a;
    }
}
