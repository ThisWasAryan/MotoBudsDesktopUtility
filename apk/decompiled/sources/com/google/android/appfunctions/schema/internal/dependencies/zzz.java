package com.google.android.appfunctions.schema.internal.dependencies;

import defpackage.e3;
import defpackage.j;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzz extends zzac {
    public final byte[] c;
    public final int d;
    public int e;

    public zzz(int i, byte[] bArr) {
        int length = bArr.length;
        if (((length - i) | i) < 0) {
            Locale locale = Locale.US;
            j.x(e3.e(length, i, "Array range is invalid. Buffer.length=", ", offset=0, length="));
            throw null;
        }
        this.c = bArr;
        this.e = 0;
        this.d = i;
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzj
    public final void a(byte[] bArr, int i, int i2) throws zzaa {
        try {
            System.arraycopy(bArr, i, this.c, this.e, i2);
            this.e += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new zzaa(this.e, this.d, i2, e);
        }
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void d(int i, int i2) throws zzaa {
        o((i << 3) | i2);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void e(int i, int i2) throws zzaa {
        o(i << 3);
        n(i2);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void f(int i, int i2) throws zzaa {
        o(i << 3);
        o(i2);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void g(int i, int i2) throws zzaa {
        o((i << 3) | 5);
        p(i2);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void h(long j, int i) throws zzaa {
        o(i << 3);
        q(j);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void i(long j, int i) throws zzaa {
        o((i << 3) | 1);
        r(j);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void j(int i, boolean z) throws zzaa {
        o(i << 3);
        m(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void k(int i, String str) throws zzaa {
        o((i << 3) | 2);
        int i2 = this.e;
        try {
            int iB = zzac.b(str.length() * 3);
            int iB2 = zzac.b(str.length());
            byte[] bArr = this.c;
            if (iB2 != iB) {
                o(zzdq.a(str));
                int i3 = this.e;
                this.e = zzdq.a.a(str, bArr, i3, bArr.length - i3);
                return;
            }
            int i4 = i2 + iB2;
            this.e = i4;
            int iA = zzdq.a.a(str, bArr, i4, bArr.length - i4);
            this.e = i2;
            o((iA - i2) - iB2);
            this.e = iA;
        } catch (IndexOutOfBoundsException e) {
            throw new zzaa(e);
        }
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void l(int i, zzt zztVar) throws zzaa {
        o((i << 3) | 2);
        o(zztVar.c());
        zztVar.h(this);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void m(byte b) throws zzaa {
        int i = this.e;
        try {
            int i2 = i + 1;
            try {
                this.c[i] = b;
                this.e = i2;
            } catch (IndexOutOfBoundsException e) {
                e = e;
                i = i2;
                throw new zzaa(i, this.d, 1, e);
            }
        } catch (IndexOutOfBoundsException e2) {
            e = e2;
        }
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void n(int i) throws zzaa {
        if (i >= 0) {
            o(i);
        } else {
            q(i);
        }
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void o(int i) throws zzaa {
        int i2;
        int i3 = this.e;
        while (true) {
            int i4 = i & (-128);
            byte[] bArr = this.c;
            if (i4 == 0) {
                i2 = i3 + 1;
                bArr[i3] = (byte) i;
                this.e = i2;
                return;
            } else {
                i2 = i3 + 1;
                try {
                    bArr[i3] = (byte) (i | 128);
                    i >>>= 7;
                    i3 = i2;
                } catch (IndexOutOfBoundsException e) {
                    throw new zzaa(i2, this.d, 1, e);
                }
            }
            throw new zzaa(i2, this.d, 1, e);
        }
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void p(int i) throws zzaa {
        int i2 = this.e;
        try {
            byte[] bArr = this.c;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.e = i2 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new zzaa(i2, this.d, 4, e);
        }
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void q(long j) throws zzaa {
        int i;
        int i2 = this.e;
        byte[] bArr = this.c;
        int i3 = this.d;
        if (!zzac.b || i3 - i2 < 10) {
            while ((j & (-128)) != 0) {
                int i4 = i2 + 1;
                try {
                    bArr[i2] = (byte) (((int) j) | 128);
                    j >>>= 7;
                    i2 = i4;
                } catch (IndexOutOfBoundsException e) {
                    e = e;
                    i = i4;
                    throw new zzaa(i, i3, 1, e);
                }
            }
            i = i2 + 1;
            try {
                bArr[i2] = (byte) j;
            } catch (IndexOutOfBoundsException e2) {
                e = e2;
                throw new zzaa(i, i3, 1, e);
            }
        } else {
            while ((j & (-128)) != 0) {
                zzdk.m(bArr, i2, (byte) (((int) j) | 128));
                j >>>= 7;
                i2++;
            }
            i = i2 + 1;
            zzdk.m(bArr, i2, (byte) j);
        }
        this.e = i;
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void r(long j) throws zzaa {
        int i = this.e;
        try {
            byte[] bArr = this.c;
            bArr[i] = (byte) j;
            bArr[i + 1] = (byte) (j >> 8);
            bArr[i + 2] = (byte) (j >> 16);
            bArr[i + 3] = (byte) (j >> 24);
            bArr[i + 4] = (byte) (j >> 32);
            bArr[i + 5] = (byte) (j >> 40);
            bArr[i + 6] = (byte) (j >> 48);
            bArr[i + 7] = (byte) (j >> 56);
            this.e = i + 8;
        } catch (IndexOutOfBoundsException e) {
            throw new zzaa(i, this.d, 8, e);
        }
    }
}
