package kotlin.random;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import defpackage.l;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.internal.jdk8.JDK8PlatformImplementations;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.jdk8.PlatformThreadLocalRandom;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lkotlin/random/Random;", "", "Default", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class Random {
    public static final AbstractPlatformRandom f;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003:\u0001\u0006R\u0014\u0010\u0004\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lkotlin/random/Random$Default;", "Lkotlin/random/Random;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "defaultRandom", "Lkotlin/random/Random;", "Serialized", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Default extends Random implements Serializable {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÂ\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lkotlin/random/Random$Default$Serialized;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final class Serialized implements Serializable {
        }

        @Override // kotlin.random.Random
        public final int a(int i) {
            return Random.f.a(i);
        }

        @Override // kotlin.random.Random
        public final byte[] b(int i, byte[] bArr) {
            bArr.getClass();
            Random.f.b(i, bArr);
            return bArr;
        }

        @Override // kotlin.random.Random
        public final byte[] c(byte[] bArr) {
            bArr.getClass();
            AbstractPlatformRandom abstractPlatformRandom = Random.f;
            abstractPlatformRandom.getClass();
            abstractPlatformRandom.j().nextBytes(bArr);
            return bArr;
        }

        @Override // kotlin.random.Random
        public final int d() {
            return Random.f.d();
        }

        @Override // kotlin.random.Random
        public final int e(int i) {
            return Random.f.e(i);
        }

        @Override // kotlin.random.Random
        public final int f(int i, int i2) {
            return Random.f.f(i, i2);
        }

        @Override // kotlin.random.Random
        public final long g() {
            return Random.f.g();
        }

        @Override // kotlin.random.Random
        public final long h(long j, long j2) {
            return Random.f.h(0L, 1000L);
        }

        @Override // kotlin.random.Random
        public final long i() {
            throw null;
        }
    }

    static {
        f = JDK8PlatformImplementations.b(34) ? new PlatformThreadLocalRandom() : new FallbackThreadLocalRandom();
    }

    public abstract int a(int i);

    public byte[] b(int i, byte[] bArr) {
        bArr.getClass();
        if (bArr.length < 0 || i < 0 || i > bArr.length) {
            j.v(l.n(e3.p("fromIndex (0) or toIndex (", i, ") are out of range: 0.."), bArr.length, '.'));
            return null;
        }
        if (i < 0) {
            j.v(e3.j("fromIndex (0) must be not greater than toIndex (", i, ")."));
            return null;
        }
        int i2 = i / 4;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            int iD = d();
            bArr[i3] = (byte) iD;
            bArr[i3 + 1] = (byte) (iD >>> 8);
            bArr[i3 + 2] = (byte) (iD >>> 16);
            bArr[i3 + 3] = (byte) (iD >>> 24);
            i3 += 4;
        }
        int i5 = i - i3;
        int iA = a(i5 * 8);
        for (int i6 = 0; i6 < i5; i6++) {
            bArr[i3 + i6] = (byte) (iA >>> (i6 * 8));
        }
        return bArr;
    }

    public byte[] c(byte[] bArr) {
        bArr.getClass();
        return b(bArr.length, bArr);
    }

    public int d() {
        return a(32);
    }

    public int e(int i) {
        return f(0, i);
    }

    public int f(int i, int i2) {
        int iD;
        int i3;
        int iA;
        if (i2 <= i) {
            j.v(RandomKt.a(Integer.valueOf(i), Integer.valueOf(i2)));
            return 0;
        }
        int i4 = i2 - i;
        if (i4 > 0 || i4 == Integer.MIN_VALUE) {
            if (((-i4) & i4) == i4) {
                iA = a(31 - Integer.numberOfLeadingZeros(i4));
            } else {
                do {
                    iD = d() >>> 1;
                    i3 = iD % i4;
                } while ((i4 - 1) + (iD - i3) < 0);
                iA = i3;
            }
            return i + iA;
        }
        while (true) {
            int iD2 = d();
            if (i <= iD2 && iD2 < i2) {
                return iD2;
            }
        }
    }

    public long g() {
        return (((long) d()) << 32) + ((long) d());
    }

    public long h(long j, long j2) {
        long jG;
        long j3;
        long jA;
        int iD;
        if (j2 <= j) {
            j.v(RandomKt.a(Long.valueOf(j), Long.valueOf(j2)));
            return 0L;
        }
        long j4 = j2 - j;
        if (j4 > 0) {
            if (((-j4) & j4) == j4) {
                int i = (int) j4;
                int i2 = (int) (j4 >>> 32);
                if (i != 0) {
                    iD = a(31 - Integer.numberOfLeadingZeros(i));
                } else if (i2 == 1) {
                    iD = d();
                } else {
                    jA = (((long) a(31 - Integer.numberOfLeadingZeros(i2))) << 32) + (((long) d()) & 4294967295L);
                }
                jA = ((long) iD) & 4294967295L;
            } else {
                do {
                    jG = g() >>> 1;
                    j3 = jG % j4;
                } while ((j4 - 1) + (jG - j3) < 0);
                jA = j3;
            }
            return j + jA;
        }
        while (true) {
            long jG2 = g();
            if (j <= jG2 && jG2 < j2) {
                return jG2;
            }
        }
    }

    public long i() {
        return h(0L, 1000L);
    }
}
