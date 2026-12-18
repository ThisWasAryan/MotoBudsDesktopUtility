package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import defpackage.j;
import defpackage.y5;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
class CompactHashSet<E> extends AbstractSet<E> implements Serializable {
    public transient Object f;
    public transient int[] g;
    public transient Object[] h;
    public transient int i;
    public transient int j;

    public CompactHashSet() {
        k(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int iMin;
        if (n()) {
            c();
        }
        Set setG = g();
        if (setG != null) {
            return setG.add(obj);
        }
        int[] iArrP = p();
        Object[] objArrO = o();
        int i = this.j;
        int i2 = i + 1;
        int iC = Hashing.c(obj);
        int iR = (1 << (this.i & 31)) - 1;
        int i3 = iC & iR;
        Object obj2 = this.f;
        Objects.requireNonNull(obj2);
        int iE = CompactHashing.e(i3, obj2);
        if (iE != 0) {
            int i4 = ~iR;
            int i5 = iC & i4;
            int i6 = 0;
            while (true) {
                int i7 = iE - 1;
                int i8 = iArrP[i7];
                if ((i8 & i4) == i5 && com.google.common.base.Objects.a(obj, objArrO[i7])) {
                    return false;
                }
                int i9 = i8 & iR;
                i6++;
                if (i9 == 0) {
                    if (i6 < 9) {
                        if (i2 <= iR) {
                            iArrP[i7] = CompactHashing.b(i8, i2, iR);
                            break;
                        }
                        iR = r(iR, CompactHashing.c(iR), iC, i);
                        break;
                    }
                    return e().add(obj);
                }
                iE = i9;
            }
        } else if (i2 > iR) {
            iR = r(iR, CompactHashing.c(iR), iC, i);
        } else {
            Object obj3 = this.f;
            Objects.requireNonNull(obj3);
            CompactHashing.f(i3, i2, obj3);
        }
        int length = p().length;
        if (i2 > length && (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            q(iMin);
        }
        l(obj, i, iC, iR);
        this.j = i2;
        this.i += 32;
        return true;
    }

    public int b(int i, int i2) {
        return i - 1;
    }

    public int c() {
        Preconditions.k("Arrays already allocated", n());
        int i = this.i;
        int iMax = Math.max(4, Hashing.a(1.0d, i + 1));
        this.f = CompactHashing.a(iMax);
        this.i = CompactHashing.b(this.i, 32 - Integer.numberOfLeadingZeros(iMax - 1), 31);
        this.g = new int[i];
        this.h = new Object[i];
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (n()) {
            return;
        }
        this.i += 32;
        Set setG = g();
        if (setG != null) {
            this.i = Ints.a(size(), 3);
            setG.clear();
            this.f = null;
            this.j = 0;
            return;
        }
        Arrays.fill(o(), 0, this.j, (Object) null);
        Object obj = this.f;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(p(), 0, this.j, 0);
        this.j = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (n()) {
            return false;
        }
        Set setG = g();
        if (setG != null) {
            return setG.contains(obj);
        }
        int iC = Hashing.c(obj);
        int i = (1 << (this.i & 31)) - 1;
        Object obj2 = this.f;
        Objects.requireNonNull(obj2);
        int iE = CompactHashing.e(iC & i, obj2);
        if (iE == 0) {
            return false;
        }
        int i2 = ~i;
        int i3 = iC & i2;
        do {
            int i4 = iE - 1;
            int i5 = p()[i4];
            if ((i5 & i2) == i3 && com.google.common.base.Objects.a(obj, o()[i4])) {
                return true;
            }
            iE = i5 & i;
        } while (iE != 0);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LinkedHashSet e() {
        LinkedHashSet linkedHashSet = new LinkedHashSet(1 << (this.i & 31), 1.0f);
        int iH = h();
        while (iH >= 0) {
            linkedHashSet.add(o()[iH]);
            iH = j(iH);
        }
        this.f = linkedHashSet;
        this.g = null;
        this.h = null;
        this.i += 32;
        return linkedHashSet;
    }

    public final Set g() {
        Object obj = this.f;
        if (obj instanceof Set) {
            return (Set) obj;
        }
        return null;
    }

    public int h() {
        return isEmpty() ? -1 : 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        Set setG = g();
        return setG != null ? setG.iterator() : new Iterator<Object>() { // from class: com.google.common.collect.CompactHashSet.1
            public int f;
            public int g;
            public int h = -1;

            {
                this.f = CompactHashSet.this.i;
                this.g = CompactHashSet.this.h();
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.g >= 0;
            }

            @Override // java.util.Iterator
            public final Object next() {
                CompactHashSet compactHashSet = CompactHashSet.this;
                if (compactHashSet.i != this.f) {
                    j.b();
                    return null;
                }
                if (!hasNext()) {
                    y5.n();
                    return null;
                }
                int i = this.g;
                this.h = i;
                Object obj = compactHashSet.o()[i];
                this.g = compactHashSet.j(this.g);
                return obj;
            }

            @Override // java.util.Iterator
            public final void remove() {
                CompactHashSet compactHashSet = CompactHashSet.this;
                if (compactHashSet.i != this.f) {
                    j.b();
                    return;
                }
                CollectPreconditions.d(this.h >= 0);
                this.f += 32;
                compactHashSet.remove(compactHashSet.o()[this.h]);
                this.g = compactHashSet.b(this.g, this.h);
                this.h = -1;
            }
        };
    }

    public int j(int i) {
        int i2 = i + 1;
        if (i2 < this.j) {
            return i2;
        }
        return -1;
    }

    public void k(int i) {
        Preconditions.c("Expected size must be >= 0", i >= 0);
        this.i = Ints.a(i, 1);
    }

    public void l(Object obj, int i, int i2, int i3) {
        p()[i] = CompactHashing.b(i2, 0, i3);
        o()[i] = obj;
    }

    public void m(int i, int i2) {
        Object obj = this.f;
        Objects.requireNonNull(obj);
        int[] iArrP = p();
        Object[] objArrO = o();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArrO[i] = null;
            iArrP[i] = 0;
            return;
        }
        Object obj2 = objArrO[i3];
        objArrO[i] = obj2;
        objArrO[i3] = null;
        iArrP[i] = iArrP[i3];
        iArrP[i3] = 0;
        int iC = Hashing.c(obj2) & i2;
        int iE = CompactHashing.e(iC, obj);
        if (iE == size) {
            CompactHashing.f(iC, i + 1, obj);
            return;
        }
        while (true) {
            int i4 = iE - 1;
            int i5 = iArrP[i4];
            int i6 = i5 & i2;
            if (i6 == size) {
                iArrP[i4] = CompactHashing.b(i5, i + 1, i2);
                return;
            }
            iE = i6;
        }
    }

    public final boolean n() {
        return this.f == null;
    }

    public final Object[] o() {
        Object[] objArr = this.h;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final int[] p() {
        int[] iArr = this.g;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public void q(int i) {
        this.g = Arrays.copyOf(p(), i);
        this.h = Arrays.copyOf(o(), i);
    }

    public final int r(int i, int i2, int i3, int i4) {
        Object objA = CompactHashing.a(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            CompactHashing.f(i3 & i5, i4 + 1, objA);
        }
        Object obj = this.f;
        Objects.requireNonNull(obj);
        int[] iArrP = p();
        for (int i6 = 0; i6 <= i; i6++) {
            int iE = CompactHashing.e(i6, obj);
            while (iE != 0) {
                int i7 = iE - 1;
                int i8 = iArrP[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int iE2 = CompactHashing.e(i10, objA);
                CompactHashing.f(i10, iE, objA);
                iArrP[i7] = CompactHashing.b(i9, iE2, i5);
                iE = i8 & i;
            }
        }
        this.f = objA;
        this.i = CompactHashing.b(this.i, 32 - Integer.numberOfLeadingZeros(i5), 31);
        return i5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (n()) {
            return false;
        }
        Set setG = g();
        if (setG != null) {
            return setG.remove(obj);
        }
        int i = (1 << (this.i & 31)) - 1;
        Object obj2 = this.f;
        Objects.requireNonNull(obj2);
        int iD = CompactHashing.d(obj, null, i, obj2, p(), o(), null);
        if (iD == -1) {
            return false;
        }
        m(iD, i);
        this.j--;
        this.i += 32;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        Set setG = g();
        return setG != null ? setG.size() : this.j;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray(Object[] objArr) {
        if (n()) {
            if (objArr.length > 0) {
                objArr[0] = null;
            }
            return objArr;
        }
        Set setG = g();
        if (setG != null) {
            return setG.toArray(objArr);
        }
        Object[] objArrO = o();
        int i = this.j;
        Preconditions.j(0, i, objArrO.length);
        if (objArr.length < i) {
            if (objArr.length != 0) {
                objArr = Arrays.copyOf(objArr, 0);
            }
            objArr = Arrays.copyOf(objArr, i);
        } else if (objArr.length > i) {
            objArr[i] = null;
        }
        System.arraycopy(objArrO, 0, objArr, 0, i);
        return objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        if (n()) {
            return new Object[0];
        }
        Set setG = g();
        return setG != null ? setG.toArray() : Arrays.copyOf(o(), this.j);
    }
}
