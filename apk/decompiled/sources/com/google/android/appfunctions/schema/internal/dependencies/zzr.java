package com.google.android.appfunctions.schema.internal.dependencies;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzr extends zzq {
    public final byte[] i;

    public zzr(byte[] bArr) {
        this.i = bArr;
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzt
    public final byte b(int i) {
        return this.i[i];
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzt
    public final int c() {
        return this.i.length;
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzt
    public final zzt e(int i, int i2) {
        byte[] bArr = this.i;
        int iL = zzt.l(0, i2, bArr.length);
        return iL == 0 ? zzt.g : new zzn(bArr, 0, iL);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzt
    public final void g(int i, byte[] bArr) {
        System.arraycopy(this.i, 0, bArr, 0, i);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzt
    public final void h(zzac zzacVar) {
        byte[] bArr = this.i;
        zzacVar.a(bArr, 0, bArr.length);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzt
    public final boolean j(zzt zztVar) {
        boolean z = zztVar instanceof zzr;
        byte[] bArr = this.i;
        if (z) {
            return Arrays.equals(bArr, ((zzr) zztVar).i);
        }
        boolean z2 = zztVar instanceof zzn;
        if (!z2) {
            return zztVar.j(this);
        }
        zzn zznVar = (zzn) zztVar;
        int i = zznVar.k;
        int length = bArr.length;
        if (length > i) {
            StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 18 + String.valueOf(length).length());
            sb.append("Length too large: ");
            sb.append(length);
            sb.append(length);
            throw new IllegalArgumentException(sb.toString());
        }
        if (length <= i) {
            if (z) {
                return zzt.m(0, 0, length, bArr, ((zzr) zztVar).i);
            }
            if (!z2) {
                return zztVar.e(0, length).equals(e(0, length));
            }
            return zzt.m(0, zznVar.j, length, bArr, zznVar.i);
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(length).length() + 27 + String.valueOf(i).length());
        sb2.append("Ran off end of other: 0, ");
        sb2.append(length);
        sb2.append(", ");
        sb2.append(i);
        throw new IllegalArgumentException(sb2.toString());
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzt
    public final int k(int i, int i2) {
        return zzbi.a(i, 0, i2, this.i);
    }
}
