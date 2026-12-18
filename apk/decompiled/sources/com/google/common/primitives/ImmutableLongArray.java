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
public final class ImmutableLongArray implements Serializable {
    public static final ImmutableLongArray i = new ImmutableLongArray(new long[0], 0, 0);
    public final long[] f;
    public final transient int g;
    public final int h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class AsList extends AbstractList<Long> implements RandomAccess, Serializable {
        public final ImmutableLongArray f;

        public AsList(ImmutableLongArray immutableLongArray) {
            this.f = immutableLongArray;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean contains(Object obj) {
            return indexOf(obj) >= 0;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final boolean equals(Object obj) {
            boolean z = obj instanceof AsList;
            ImmutableLongArray immutableLongArray = this.f;
            if (z) {
                return immutableLongArray.equals(((AsList) obj).f);
            }
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            if (immutableLongArray.a() != list.size()) {
                return false;
            }
            int i = immutableLongArray.g;
            for (Object obj2 : list) {
                if (!(obj2 instanceof Long)) {
                    return false;
                }
                int i2 = i + 1;
                if (immutableLongArray.f[i] != ((Long) obj2).longValue()) {
                    return false;
                }
                i = i2;
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object get(int i) {
            ImmutableLongArray immutableLongArray = this.f;
            Preconditions.g(i, immutableLongArray.a());
            return Long.valueOf(immutableLongArray.f[immutableLongArray.g + i]);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final int hashCode() {
            return this.f.hashCode();
        }

        @Override // java.util.AbstractList, java.util.List
        public final int indexOf(Object obj) {
            if (!(obj instanceof Long)) {
                return -1;
            }
            long jLongValue = ((Long) obj).longValue();
            ImmutableLongArray immutableLongArray = this.f;
            int i = immutableLongArray.g;
            for (int i2 = i; i2 < immutableLongArray.h; i2++) {
                if (immutableLongArray.f[i2] == jLongValue) {
                    return i2 - i;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public final int lastIndexOf(Object obj) {
            int i;
            if (!(obj instanceof Long)) {
                return -1;
            }
            long jLongValue = ((Long) obj).longValue();
            ImmutableLongArray immutableLongArray = this.f;
            int i2 = immutableLongArray.h;
            do {
                i2--;
                i = immutableLongArray.g;
                if (i2 < i) {
                    return -1;
                }
            } while (immutableLongArray.f[i2] != jLongValue);
            return i2 - i;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f.a();
        }

        @Override // java.util.AbstractList, java.util.List
        public final List subList(int i, int i2) {
            ImmutableLongArray immutableLongArray;
            ImmutableLongArray immutableLongArray2 = this.f;
            Preconditions.j(i, i2, immutableLongArray2.a());
            if (i == i2) {
                immutableLongArray = ImmutableLongArray.i;
            } else {
                long[] jArr = immutableLongArray2.f;
                int i3 = immutableLongArray2.g;
                immutableLongArray = new ImmutableLongArray(jArr, i + i3, i3 + i2);
            }
            return new AsList(immutableLongArray);
        }

        @Override // java.util.AbstractCollection
        public final String toString() {
            return this.f.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Builder {
    }

    public ImmutableLongArray(long[] jArr, int i2, int i3) {
        this.f = jArr;
        this.g = i2;
        this.h = i3;
    }

    public final int a() {
        return this.h - this.g;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ImmutableLongArray) {
            ImmutableLongArray immutableLongArray = (ImmutableLongArray) obj;
            if (a() == immutableLongArray.a()) {
                for (int i2 = 0; i2 < a(); i2++) {
                    Preconditions.g(i2, a());
                    long j = this.f[this.g + i2];
                    Preconditions.g(i2, immutableLongArray.a());
                    if (j == immutableLongArray.f[immutableLongArray.g + i2]) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = 1;
        for (int i3 = this.g; i3 < this.h; i3++) {
            long j = this.f[i3];
            i2 = (i2 * 31) + ((int) (j ^ (j >>> 32)));
        }
        return i2;
    }

    public final String toString() {
        int i2 = this.h;
        int i3 = this.g;
        if (i2 == i3) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(a() * 5);
        sb.append('[');
        long[] jArr = this.f;
        sb.append(jArr[i3]);
        while (true) {
            i3++;
            if (i3 >= i2) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            sb.append(jArr[i3]);
        }
    }
}
