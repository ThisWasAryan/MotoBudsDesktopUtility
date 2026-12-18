package kotlin.ranges;

import defpackage.wa;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"kotlin/ranges/RangesKt__RangesKt", "kotlin/ranges/RangesKt___RangesKt"}, k = 4, mv = {2, 3, 0}, xi = 49)
public final class RangesKt extends RangesKt___RangesKt {
    public static double a(double d, double d2, double d3) {
        if (d2 <= d3) {
            if (d < d2) {
                return d2;
            }
            return d > d3 ? d3 : d;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d3 + " is less than minimum " + d2 + '.');
    }

    public static float b(float f, float f2, float f3) {
        if (f2 <= f3) {
            if (f < f2) {
                return f2;
            }
            return f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + '.');
    }

    public static int c(int i, int i2, int i3) {
        if (i2 <= i3) {
            if (i < i2) {
                return i2;
            }
            return i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int d(int i, IntRange intRange) {
        int i2 = intRange.g;
        int i3 = intRange.f;
        if (intRange instanceof ClosedFloatingPointRange) {
            return ((Number) f(Integer.valueOf(i), (ClosedFloatingPointRange) intRange)).intValue();
        }
        if (!intRange.isEmpty()) {
            if (i < Integer.valueOf(i3).intValue()) {
                return Integer.valueOf(i3).intValue();
            }
            return i > Integer.valueOf(i2).intValue() ? Integer.valueOf(i2).intValue() : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + intRange + '.');
    }

    public static long e(long j, long j2, long j3) {
        if (j2 <= j3) {
            if (j < j2) {
                return j2;
            }
            return j > j3 ? j3 : j;
        }
        StringBuilder sbI = wa.i(j3, "Cannot coerce value to an empty range: maximum ", " is less than minimum ");
        sbI.append(j2);
        sbI.append('.');
        throw new IllegalArgumentException(sbI.toString());
    }

    public static Comparable f(Comparable comparable, ClosedFloatingPointRange closedFloatingPointRange) {
        ClosedFloatRange closedFloatRange = (ClosedFloatRange) closedFloatingPointRange;
        float f = closedFloatRange.g;
        float f2 = closedFloatRange.f;
        if (closedFloatRange.a()) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: " + closedFloatingPointRange + '.');
        }
        if (!closedFloatRange.d(comparable, Float.valueOf(f2)) || closedFloatRange.d(Float.valueOf(f2), comparable)) {
            return (!closedFloatRange.d(Float.valueOf(f), comparable) || closedFloatRange.d(comparable, Float.valueOf(f))) ? comparable : Float.valueOf(f);
        }
        return Float.valueOf(f2);
    }

    public static ClosedFloatingPointRange g(float f, float f2) {
        return new ClosedFloatRange(f, f2);
    }

    public static IntProgression h(int i, IntRange intRange) {
        intRange.getClass();
        boolean z = i > 0;
        Integer numValueOf = Integer.valueOf(i);
        if (!z) {
            throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + '.');
        }
        int i2 = intRange.f;
        int i3 = intRange.g;
        if (intRange.h <= 0) {
            i = -i;
        }
        return new IntProgression(i2, i3, i);
    }

    public static IntRange i(int i, int i2) {
        return i2 <= Integer.MIN_VALUE ? IntRange.i : new IntRange(i, i2 - 1, 1);
    }
}
