package kotlin.time;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0087@\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0002\u0088\u0001\u0003\u0092\u0001\u00020\u0004¨\u0006\u0005"}, d2 = {"Lkotlin/time/Duration;", "", "Companion", "rawValue", "", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@JvmInline
@SourceDebugExtension
public final class Duration implements Comparable<Duration> {
    public static final Companion g = new Companion();
    public static final long h = DurationKt.b(4611686018427387903L);
    public static final long i = DurationKt.b(-4611686018427387903L);
    public static final long j = 9223372036854759646L;
    public final long f;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkotlin/time/Duration$Companion;", "", "", "INVALID_RAW_VALUE", "J", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
    }

    public static final long a(long j2, long j3) {
        long j4 = j3 / 1000000;
        long jA = DurationKt.a(j2, j4);
        if (-4611686018426L > jA || jA >= 4611686018427L) {
            return DurationKt.b(jA);
        }
        return DurationKt.c((jA * 1000000) + (j3 - (j4 * 1000000)));
    }

    public static final void b(StringBuilder sb, int i2, int i3, int i4, String str, boolean z) {
        sb.append(i2);
        if (i3 != 0) {
            sb.append('.');
            String strF = StringsKt.F(i4, String.valueOf(i3));
            int i5 = -1;
            int length = strF.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i6 = length - 1;
                    if (strF.charAt(length) != '0') {
                        i5 = length;
                        break;
                    } else if (i6 < 0) {
                        break;
                    } else {
                        length = i6;
                    }
                }
            }
            int i7 = i5 + 1;
            if (z || i7 >= 3) {
                sb.append((CharSequence) strF, 0, ((i5 + 3) / 3) * 3);
            } else {
                sb.append((CharSequence) strF, 0, i7);
            }
        }
        sb.append(str);
    }

    public static int c(long j2, long j3) {
        long j4 = j2 ^ j3;
        if (j4 < 0 || (((int) j4) & 1) == 0) {
            return Intrinsics.c(j2, j3);
        }
        int i2 = (((int) j2) & 1) - (((int) j3) & 1);
        return j2 < 0 ? -i2 : i2;
    }

    public static final int d(long j2) {
        if (e(j2)) {
            return 0;
        }
        return (int) ((((int) j2) & 1) == 1 ? ((j2 >> 1) % 1000) * 1000000 : (j2 >> 1) % 1000000000);
    }

    public static final boolean e(long j2) {
        return j2 == h || j2 == i;
    }

    public static final long h(long j2, long j3) {
        int i2 = ((int) j2) & 1;
        if (i2 != (((int) j3) & 1)) {
            return i2 == 1 ? a(j2 >> 1, j3 >> 1) : a(j3 >> 1, j2 >> 1);
        }
        if (i2 == 0) {
            long j4 = (j2 >> 1) + (j3 >> 1);
            return (-4611686018426999999L > j4 || j4 >= 4611686018427000000L) ? DurationKt.b(j4 / 1000000) : DurationKt.c(j4);
        }
        long jA = DurationKt.a(j2 >> 1, j3 >> 1);
        if (jA == 9223372036854759646L) {
            j.x("Summing infinite durations of different signs yields an undefined result.");
            return 0L;
        }
        if (jA == 4611686018427387903L || jA == -4611686018427387903L) {
            return DurationKt.b(jA);
        }
        return (-4611686018426L > jA || jA >= 4611686018427L) ? DurationKt.b(RangesKt.e(jA, -4611686018427387903L, 4611686018427387903L)) : DurationKt.c(jA * 1000000);
    }

    public static final long i(long j2, DurationUnit durationUnit) {
        if (j2 == h) {
            return Long.MAX_VALUE;
        }
        if (j2 == i) {
            return Long.MIN_VALUE;
        }
        return durationUnit.f.convert(j2 >> 1, ((((int) j2) & 1) == 0 ? DurationUnit.NANOSECONDS : DurationUnit.MILLISECONDS).f);
    }

    public static String j(long j2) {
        if (j2 == 0) {
            return "0s";
        }
        if (j2 == h) {
            return "Infinity";
        }
        if (j2 == i) {
            return "-Infinity";
        }
        int i2 = 0;
        boolean z = j2 < 0;
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('-');
        }
        if (j2 < 0) {
            j2 = k(j2);
        }
        long jI = i(j2, DurationUnit.DAYS);
        int i3 = e(j2) ? 0 : (int) (i(j2, DurationUnit.HOURS) % 24);
        int i4 = e(j2) ? 0 : (int) (i(j2, DurationUnit.MINUTES) % 60);
        int i5 = e(j2) ? 0 : (int) (i(j2, DurationUnit.SECONDS) % 60);
        int iD = d(j2);
        boolean z2 = jI != 0;
        boolean z3 = i3 != 0;
        boolean z4 = i4 != 0;
        boolean z5 = (i5 == 0 && iD == 0) ? false : true;
        if (z2) {
            sb.append(jI);
            sb.append('d');
            i2 = 1;
        }
        if (z3 || (z2 && (z4 || z5))) {
            int i6 = i2 + 1;
            if (i2 > 0) {
                sb.append(' ');
            }
            sb.append(i3);
            sb.append('h');
            i2 = i6;
        }
        if (z4 || (z5 && (z3 || z2))) {
            int i7 = i2 + 1;
            if (i2 > 0) {
                sb.append(' ');
            }
            sb.append(i4);
            sb.append('m');
            i2 = i7;
        }
        if (z5) {
            int i8 = i2 + 1;
            if (i2 > 0) {
                sb.append(' ');
            }
            if (i5 != 0 || z2 || z3 || z4) {
                b(sb, i5, iD, 9, "s", false);
            } else if (iD >= 1000000) {
                b(sb, iD / 1000000, iD % 1000000, 6, "ms", false);
            } else if (iD >= 1000) {
                b(sb, iD / 1000, iD % 1000, 3, "us", false);
            } else {
                sb.append(iD);
                sb.append("ns");
            }
            i2 = i8;
        }
        if (z && i2 > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }

    public static final long k(long j2) {
        long j3 = ((-(j2 >> 1)) << 1) + ((long) (((int) j2) & 1));
        int i2 = DurationJvmKt.a;
        return j3;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Duration duration) {
        return c(this.f, duration.f);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Duration) {
            return this.f == ((Duration) obj).f;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f);
    }

    public final String toString() {
        return j(this.f);
    }
}
