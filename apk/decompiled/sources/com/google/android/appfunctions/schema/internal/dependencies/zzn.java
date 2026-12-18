package com.google.android.appfunctions.schema.internal.dependencies;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzn extends zzq {
    public final byte[] i;
    public final int j;
    public final int k;

    public zzn(byte[] bArr, int i, int i2) {
        zzt.l(i, i + i2, bArr.length);
        this.i = bArr;
        this.j = i;
        this.k = i2;
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzt
    public final byte b(int i) {
        return this.i[this.j + i];
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzt
    public final int c() {
        return this.k;
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzt
    public final zzt e(int i, int i2) {
        int iL = zzt.l(i, i2, this.k);
        if (iL == 0) {
            return zzt.g;
        }
        return new zzn(this.i, this.j + i, iL);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzt
    public final void g(int i, byte[] bArr) {
        System.arraycopy(this.i, this.j, bArr, 0, i);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzt
    public final void h(zzac zzacVar) {
        zzacVar.a(this.i, this.j, this.k);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzt
    public final boolean j(zzt zztVar) {
        boolean z = zztVar instanceof zzr;
        if (!z && !(zztVar instanceof zzn)) {
            return zztVar.j(this);
        }
        int iC = zztVar.c();
        int i = this.k;
        if (i > iC) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 18 + String.valueOf(i).length());
            sb.append("Length too large: ");
            sb.append(i);
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i > zztVar.c()) {
            int iC2 = zztVar.c();
            StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 27 + String.valueOf(iC2).length());
            sb2.append("Ran off end of other: 0, ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(iC2);
            throw new IllegalArgumentException(sb2.toString());
        }
        byte[] bArr = this.i;
        int i2 = this.j;
        if (z) {
            return zzt.m(i2, 0, i, bArr, ((zzr) zztVar).i);
        }
        if (!(zztVar instanceof zzn)) {
            return zztVar.e(0, i).equals(e(i2, i + i2));
        }
        zzn zznVar = (zzn) zztVar;
        return zzt.m(i2, zznVar.j, i, bArr, zznVar.i);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzt
    public final int k(int i, int i2) {
        return zzbi.a(i, this.j, i2, this.i);
    }
}
