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
public final class ImmutableIntArray implements Serializable {
    public static final ImmutableIntArray i = new ImmutableIntArray(0, 0, new int[0]);
    public final int[] f;
    public final transient int g;
    public final int h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class AsList extends AbstractList<Integer> implements RandomAccess, Serializable {
        public final ImmutableIntArray f;

        public AsList(ImmutableIntArray immutableIntArray) {
            this.f = immutableIntArray;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean contains(Object obj) {
            return indexOf(obj) >= 0;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final boolean equals(Object obj) {
            boolean z = obj instanceof AsList;
            ImmutableIntArray immutableIntArray = this.f;
            if (z) {
                return immutableIntArray.equals(((AsList) obj).f);
            }
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            if (immutableIntArray.a() != list.size()) {
                return false;
            }
            int i = immutableIntArray.g;
            for (Object obj2 : list) {
                if (!(obj2 instanceof Integer)) {
                    return false;
                }
                int i2 = i + 1;
                if (immutableIntArray.f[i] != ((Integer) obj2).intValue()) {
                    return false;
                }
                i = i2;
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object get(int i) {
            ImmutableIntArray immutableIntArray = this.f;
            Preconditions.g(i, immutableIntArray.a());
            return Integer.valueOf(immutableIntArray.f[immutableIntArray.g + i]);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final int hashCode() {
            return this.f.hashCode();
        }

        @Override // java.util.AbstractList, java.util.List
        public final int indexOf(Object obj) {
            if (!(obj instanceof Integer)) {
                return -1;
            }
            int iIntValue = ((Integer) obj).intValue();
            ImmutableIntArray immutableIntArray = this.f;
            int i = immutableIntArray.g;
            for (int i2 = i; i2 < immutableIntArray.h; i2++) {
                if (immutableIntArray.f[i2] == iIntValue) {
                    return i2 - i;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public final int lastIndexOf(Object obj) {
            int i;
            if (!(obj instanceof Integer)) {
                return -1;
            }
            int iIntValue = ((Integer) obj).intValue();
            ImmutableIntArray immutableIntArray = this.f;
            int i2 = immutableIntArray.h;
            do {
                i2--;
                i = immutableIntArray.g;
                if (i2 < i) {
                    return -1;
                }
            } while (immutableIntArray.f[i2] != iIntValue);
            return i2 - i;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f.a();
        }

        @Override // java.util.AbstractList, java.util.List
        public final List subList(int i, int i2) {
            ImmutableIntArray immutableIntArray;
            ImmutableIntArray immutableIntArray2 = this.f;
            Preconditions.j(i, i2, immutableIntArray2.a());
            if (i == i2) {
                immutableIntArray = ImmutableIntArray.i;
            } else {
                int[] iArr = immutableIntArray2.f;
                int i3 = immutableIntArray2.g;
                immutableIntArray = new ImmutableIntArray(i + i3, i3 + i2, iArr);
            }
            return new AsList(immutableIntArray);
        }

        @Override // java.util.AbstractCollection
        public final String toString() {
            return this.f.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Builder {
    }

    public ImmutableIntArray(int i2, int i3, int[] iArr) {
        this.f = iArr;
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
        if (obj instanceof ImmutableIntArray) {
            ImmutableIntArray immutableIntArray = (ImmutableIntArray) obj;
            if (a() == immutableIntArray.a()) {
                for (int i2 = 0; i2 < a(); i2++) {
                    Preconditions.g(i2, a());
                    int i3 = this.f[this.g + i2];
                    Preconditions.g(i2, immutableIntArray.a());
                    if (i3 == immutableIntArray.f[immutableIntArray.g + i2]) {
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
            i2 = (i2 * 31) + this.f[i3];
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
        int[] iArr = this.f;
        sb.append(iArr[i3]);
        while (true) {
            i3++;
            if (i3 >= i2) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            sb.append(iArr[i3]);
        }
    }
}
