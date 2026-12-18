package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class UnsignedInteger extends Number implements Comparable<UnsignedInteger> {
    public final int f;

    static {
        new UnsignedInteger(0);
        new UnsignedInteger(1);
        new UnsignedInteger(-1);
    }

    public UnsignedInteger(int i) {
        this.f = i;
    }

    @Override // java.lang.Comparable
    public final int compareTo(UnsignedInteger unsignedInteger) {
        UnsignedInteger unsignedInteger2 = unsignedInteger;
        unsignedInteger2.getClass();
        int i = unsignedInteger2.f;
        int i2 = this.f ^ Integer.MIN_VALUE;
        int i3 = i ^ Integer.MIN_VALUE;
        if (i2 < i3) {
            return -1;
        }
        return i2 > i3 ? 1 : 0;
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return longValue();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof UnsignedInteger) && this.f == ((UnsignedInteger) obj).f;
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return longValue();
    }

    public final int hashCode() {
        return this.f;
    }

    @Override // java.lang.Number
    public final int intValue() {
        return this.f;
    }

    @Override // java.lang.Number
    public final long longValue() {
        return ((long) this.f) & 4294967295L;
    }

    public final String toString() {
        return Long.toString(((long) this.f) & 4294967295L, 10);
    }
}
