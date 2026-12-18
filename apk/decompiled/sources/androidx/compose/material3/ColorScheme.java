package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Immutable;
import androidx.compose.ui.graphics.Color;
import defpackage.wa;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/ColorScheme;", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class ColorScheme {
    public final long A;
    public final long B;
    public final long C;
    public final long D;
    public final long E;
    public final long F;
    public final long G;
    public final long H;
    public final long I;
    public final long J;
    public ButtonColors K;
    public ButtonColors L;
    public ButtonColors M;
    public CardColors N;
    public IconButtonColors O;
    public SliderColors P;
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final long l;
    public final long m;
    public final long n;
    public final long o;
    public final long p;
    public final long q;
    public final long r;
    public final long s;
    public final long t;
    public final long u;
    public final long v;
    public final long w;
    public final long x;
    public final long y;
    public final long z;

    public ColorScheme(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = j8;
        this.i = j9;
        this.j = j10;
        this.k = j11;
        this.l = j12;
        this.m = j13;
        this.n = j14;
        this.o = j15;
        this.p = j16;
        this.q = j17;
        this.r = j18;
        this.s = j19;
        this.t = j20;
        this.u = j21;
        this.v = j22;
        this.w = j23;
        this.x = j24;
        this.y = j25;
        this.z = j26;
        this.A = j27;
        this.B = j28;
        this.C = j29;
        this.D = j30;
        this.E = j31;
        this.F = j32;
        this.G = j33;
        this.H = j34;
        this.I = j35;
        this.J = j36;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ColorScheme(primary=");
        wa.k(this.a, "onPrimary=", sb);
        wa.k(this.b, "primaryContainer=", sb);
        wa.k(this.c, "onPrimaryContainer=", sb);
        wa.k(this.d, "inversePrimary=", sb);
        wa.k(this.e, "secondary=", sb);
        wa.k(this.f, "onSecondary=", sb);
        wa.k(this.g, "secondaryContainer=", sb);
        wa.k(this.h, "onSecondaryContainer=", sb);
        wa.k(this.i, "tertiary=", sb);
        wa.k(this.j, "onTertiary=", sb);
        wa.k(this.k, "tertiaryContainer=", sb);
        wa.k(this.l, "onTertiaryContainer=", sb);
        wa.k(this.m, "background=", sb);
        wa.k(this.n, "onBackground=", sb);
        wa.k(this.o, "surface=", sb);
        wa.k(this.p, "onSurface=", sb);
        wa.k(this.q, "surfaceVariant=", sb);
        wa.k(this.r, "onSurfaceVariant=", sb);
        wa.k(this.s, "surfaceTint=", sb);
        wa.k(this.t, "inverseSurface=", sb);
        wa.k(this.u, "inverseOnSurface=", sb);
        wa.k(this.v, "error=", sb);
        wa.k(this.w, "onError=", sb);
        wa.k(this.x, "errorContainer=", sb);
        wa.k(this.y, "onErrorContainer=", sb);
        wa.k(this.z, "outline=", sb);
        wa.k(this.A, "outlineVariant=", sb);
        wa.k(this.B, "scrim=", sb);
        wa.k(this.C, "surfaceBright=", sb);
        wa.k(this.D, "surfaceDim=", sb);
        wa.k(this.E, "surfaceContainer=", sb);
        wa.k(this.F, "surfaceContainerHigh=", sb);
        wa.k(this.G, "surfaceContainerHighest=", sb);
        wa.k(this.H, "surfaceContainerLow=", sb);
        wa.k(this.I, "surfaceContainerLowest=", sb);
        sb.append((Object) Color.i(this.J));
        sb.append(')');
        return sb.toString();
    }
}
