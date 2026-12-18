package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
@Immutable
@GwtCompatible
public final class ImmutableDoubleArray implements Serializable {
    public static final ImmutableDoubleArray i = new ImmutableDoubleArray(new double[0], 0, 0);
    public final double[] f;
    public final transient int g;
    public final int h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class AsList extends AbstractList<Double> implements RandomAccess, Serializable {
        public final ImmutableDoubleArray f;

        public AsList(ImmutableDoubleArray immutableDoubleArray) {
            this.f = immutableDoubleArray;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean contains(Object obj) {
            return indexOf(obj) >= 0;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final boolean equals(Object obj) {
            boolean z = obj instanceof AsList;
            ImmutableDoubleArray immutableDoubleArray = this.f;
            if (z) {
                return immutableDoubleArray.equals(((AsList) obj).f);
            }
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            if (immutableDoubleArray.b() != list.size()) {
                return false;
            }
            int i = immutableDoubleArray.g;
            for (Object obj2 : list) {
                if (!(obj2 instanceof Double)) {
                    return false;
                }
                int i2 = i + 1;
                if (!ImmutableDoubleArray.a(immutableDoubleArray.f[i], ((Double) obj2).doubleValue())) {
                    return false;
                }
                i = i2;
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object get(int i) {
            ImmutableDoubleArray immutableDoubleArray = this.f;
            Preconditions.g(i, immutableDoubleArray.b());
            return Double.valueOf(immutableDoubleArray.f[immutableDoubleArray.g + i]);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final int hashCode() {
            return this.f.hashCode();
        }

        @Override // java.util.AbstractList, java.util.List
        public final int indexOf(Object obj) {
            if (!(obj instanceof Double)) {
                return -1;
            }
            double dDoubleValue = ((Double) obj).doubleValue();
            ImmutableDoubleArray immutableDoubleArray = this.f;
            int i = immutableDoubleArray.g;
            for (int i2 = i; i2 < immutableDoubleArray.h; i2++) {
                if (ImmutableDoubleArray.a(immutableDoubleArray.f[i2], dDoubleValue)) {
                    return i2 - i;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public final int lastIndexOf(Object obj) {
            if (!(obj instanceof Double)) {
                return -1;
            }
            double dDoubleValue = ((Double) obj).doubleValue();
            ImmutableDoubleArray immutableDoubleArray = this.f;
            int i = immutableDoubleArray.g;
            for (int i2 = immutableDoubleArray.h - 1; i2 >= i; i2--) {
                if (ImmutableDoubleArray.a(immutableDoubleArray.f[i2], dDoubleValue)) {
                    return i2 - i;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f.b();
        }

        @Override // java.util.AbstractList, java.util.List
        public final List subList(int i, int i2) {
            ImmutableDoubleArray immutableDoubleArray;
            ImmutableDoubleArray immutableDoubleArray2 = this.f;
            Preconditions.j(i, i2, immutableDoubleArray2.b());
            if (i == i2) {
                immutableDoubleArray = ImmutableDoubleArray.i;
            } else {
                double[] dArr = immutableDoubleArray2.f;
                int i3 = immutableDoubleArray2.g;
                immutableDoubleArray = new ImmutableDoubleArray(dArr, i + i3, i3 + i2);
            }
            return new AsList(immutableDoubleArray);
        }

        @Override // java.util.AbstractCollection
        public final String toString() {
            return this.f.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Builder {
    }

    public ImmutableDoubleArray(double[] dArr, int i2, int i3) {
        this.f = dArr;
        this.g = i2;
        this.h = i3;
    }

    public static boolean a(double d, double d2) {
        return Double.doubleToLongBits(d) == Double.doubleToLongBits(d2);
    }

    public final int b() {
        return this.h - this.g;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ImmutableDoubleArray) {
            ImmutableDoubleArray immutableDoubleArray = (ImmutableDoubleArray) obj;
            if (b() == immutableDoubleArray.b()) {
                for (int i2 = 0; i2 < b(); i2++) {
                    Preconditions.g(i2, b());
                    double d = this.f[this.g + i2];
                    Preconditions.g(i2, immutableDoubleArray.b());
                    if (a(d, immutableDoubleArray.f[immutableDoubleArray.g + i2])) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = 1;
        for (int i2 = this.g; i2 < this.h; i2++) {
            double d = this.f[i2];
            int i3 = Doubles.a;
            iHashCode = (iHashCode * 31) + Double.valueOf(d).hashCode();
        }
        return iHashCode;
    }

    public final String toString() {
        int i2 = this.h;
        int i3 = this.g;
        if (i2 == i3) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(b() * 5);
        sb.append('[');
        double[] dArr = this.f;
        sb.append(dArr[i3]);
        while (true) {
            i3++;
            if (i3 >= i2) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            sb.append(dArr[i3]);
        }
    }
}
