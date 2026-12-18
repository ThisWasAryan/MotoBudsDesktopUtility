package com.google.android.appfunctions.schema.internal.dependencies;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzab extends zzac {
    public int c;

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzj
    public final void a(byte[] bArr, int i, int i2) {
        s(bArr, i, i2);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void d(int i, int i2) {
        o((i << 3) | i2);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void e(int i, int i2) {
        t(20);
        u(i << 3);
        if (i2 >= 0) {
            u(i2);
        } else {
            v(i2);
        }
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void f(int i, int i2) {
        t(20);
        u(i << 3);
        u(i2);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void g(int i, int i2) {
        t(14);
        u((i << 3) | 5);
        throw null;
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void h(long j, int i) {
        t(20);
        u(i << 3);
        v(j);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void i(long j, int i) {
        t(18);
        u((i << 3) | 1);
        throw null;
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void j(int i, boolean z) {
        t(11);
        u(i << 3);
        throw null;
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void k(int i, String str) throws zzaa {
        o((i << 3) | 2);
        int length = str.length() * 3;
        int iB = zzac.b(length);
        int i2 = iB + length;
        if (i2 > 0) {
            byte[] bArr = new byte[length];
            int iA = zzdq.a.a(str, bArr, 0, length);
            o(iA);
            s(bArr, 0, iA);
            return;
        }
        if (i2 > 0 - this.c) {
            throw null;
        }
        int iB2 = zzac.b(str.length());
        int i3 = this.c;
        try {
            if (iB2 == iB) {
                int i4 = i3 + iB2;
                this.c = i4;
                int iA2 = zzdq.a.a(str, null, i4, 0 - i4);
                this.c = i3;
                u((iA2 - i3) - iB2);
                this.c = iA2;
            } else {
                int iA3 = zzdq.a(str);
                u(iA3);
                this.c = zzdq.a.a(str, null, this.c, iA3);
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new zzaa(e);
        }
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void l(int i, zzt zztVar) {
        o((i << 3) | 2);
        o(zztVar.c());
        zztVar.h(this);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void m(byte b) {
        if (this.c != 0) {
            throw null;
        }
        throw null;
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void n(int i) {
        if (i >= 0) {
            o(i);
        } else {
            q(i);
        }
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void o(int i) {
        t(5);
        u(i);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void p(int i) {
        t(4);
        throw null;
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void q(long j) {
        t(10);
        v(j);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzac
    public final void r(long j) {
        t(8);
        throw null;
    }

    public final void s(byte[] bArr, int i, int i2) {
        int i3 = this.c;
        int i4 = 0 - i3;
        if (i4 >= i2) {
            System.arraycopy(bArr, i, null, i3, i2);
            this.c += i2;
        } else {
            System.arraycopy(bArr, i, null, i3, i4);
            this.c = 0;
            throw null;
        }
    }

    public final void t(int i) {
        if (0 - this.c < i) {
            throw null;
        }
    }

    public final void u(int i) {
        int i2 = this.c;
        if (!zzac.b) {
            if ((i & (-128)) == 0) {
                this.c = i2 + 1;
                throw null;
            }
            this.c = i2 + 1;
            throw null;
        }
        while (true) {
            int i3 = i & (-128);
            int i4 = this.c;
            if (i3 == 0) {
                this.c = i4 + 1;
                zzdk.m(null, i4, (byte) i);
                return;
            } else {
                this.c = i4 + 1;
                zzdk.m(null, i4, (byte) (i | 128));
                i >>>= 7;
            }
        }
    }

    public final void v(long j) {
        int i = this.c;
        if (!zzac.b) {
            if ((j & (-128)) == 0) {
                this.c = i + 1;
                throw null;
            }
            this.c = i + 1;
            throw null;
        }
        while (true) {
            long j2 = j & (-128);
            int i2 = (int) j;
            int i3 = this.c;
            if (j2 == 0) {
                this.c = i3 + 1;
                zzdk.m(null, i3, (byte) i2);
                return;
            } else {
                this.c = i3 + 1;
                zzdk.m(null, i3, (byte) (i2 | 128));
                j >>>= 7;
            }
        }
    }
}
