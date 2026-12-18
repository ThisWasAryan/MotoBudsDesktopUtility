package com.google.android.appfunctions.schema.internal.dependencies;

import defpackage.e3;
import defpackage.l;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzt implements Iterable<Byte>, Serializable {
    public static final zzt g = new zzr(zzbi.a);
    public static final zzo h;
    public int f;

    static {
        h = zzf.a() ? new zzs() : new zzm();
    }

    public static int l(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 21);
            sb.append("Beginning index: ");
            sb.append(i);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i2 < i) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 44 + String.valueOf(i2).length());
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(i2);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(i2).length() + 15 + String.valueOf(i3).length());
        sb3.append("End index: ");
        sb3.append(i2);
        sb3.append(" >= ");
        sb3.append(i3);
        throw new IndexOutOfBoundsException(sb3.toString());
    }

    public static /* synthetic */ boolean m(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
        int i4 = i + i3;
        l(i, i4, bArr.length);
        l(i2, i3 + i2, bArr2.length);
        while (i < i4) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public abstract byte b(int i);

    public abstract int c();

    public abstract zzt e(int i, int i2);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzt)) {
            return false;
        }
        zzt zztVar = (zzt) obj;
        int iC = c();
        if (iC != zztVar.c()) {
            return false;
        }
        if (iC == 0) {
            return true;
        }
        int i = this.f;
        int i2 = zztVar.f;
        if (i == 0 || i2 == 0 || i == i2) {
            return j(zztVar);
        }
        return false;
    }

    public abstract void g(int i, byte[] bArr);

    public abstract void h(zzac zzacVar);

    public final int hashCode() {
        int iK = this.f;
        if (iK == 0) {
            int iC = c();
            iK = k(iC, iC);
            if (iK == 0) {
                iK = 1;
            }
            this.f = iK;
        }
        return iK;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator<Byte> iterator() {
        return new zzk(this);
    }

    public abstract boolean j(zzt zztVar);

    public abstract int k(int i, int i2);

    public final String toString() {
        byte[] bArr;
        String strConcat;
        byte[] bArr2;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iC = c();
        if (c() <= 50) {
            int iC2 = c();
            if (iC2 == 0) {
                bArr2 = zzbi.a;
            } else {
                byte[] bArr3 = new byte[iC2];
                g(iC2, bArr3);
                bArr2 = bArr3;
            }
            strConcat = zzda.a(bArr2);
        } else {
            zzt zztVarE = e(0, 47);
            int iC3 = zztVarE.c();
            if (iC3 == 0) {
                bArr = zzbi.a;
            } else {
                byte[] bArr4 = new byte[iC3];
                zztVarE.g(iC3, bArr4);
                bArr = bArr4;
            }
            strConcat = zzda.a(bArr).concat("...");
        }
        return l.p(e3.q("<ByteString@", iC, hexString, " size=", " contents=\""), strConcat, "\">");
    }
}
