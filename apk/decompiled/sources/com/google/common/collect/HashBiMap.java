package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import defpackage.e3;
import defpackage.j;
import defpackage.y5;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class HashBiMap<K, V> extends AbstractMap<K, V> implements BiMap<K, V>, Serializable {
    public transient Object[] f;
    public transient Object[] g;
    public transient int h;
    public transient int i;
    public transient int[] j;
    public transient int[] k;
    public transient int[] l;
    public transient int[] m;
    public transient int n;
    public transient int o;
    public transient int[] p;
    public transient int[] q;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class EntryForKey extends AbstractMapEntry<K, V> {
        public final Object f;
        public int g;

        public EntryForKey(int i) {
            this.f = HashBiMap.this.f[i];
            this.g = i;
        }

        public final void a() {
            int i = this.g;
            Object obj = this.f;
            HashBiMap hashBiMap = HashBiMap.this;
            if (i == -1 || i > hashBiMap.h || !Objects.a(hashBiMap.f[i], obj)) {
                this.g = hashBiMap.e(Hashing.c(obj), obj);
            }
        }

        @Override // java.util.Map.Entry
        public final Object getKey() {
            return this.f;
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            a();
            int i = this.g;
            if (i == -1) {
                return null;
            }
            return HashBiMap.this.g[i];
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public final Object setValue(Object obj) {
            a();
            int i = this.g;
            HashBiMap hashBiMap = HashBiMap.this;
            if (i == -1) {
                hashBiMap.put(this.f, obj);
                return null;
            }
            Object obj2 = hashBiMap.g[i];
            if (Objects.a(obj2, obj)) {
                return obj;
            }
            hashBiMap.l(this.g, obj);
            return obj2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class EntryForValue<K, V> extends AbstractMapEntry<V, K> {
        public final HashBiMap f;
        public final Object g;
        public int h;

        public EntryForValue(HashBiMap hashBiMap, int i) {
            this.f = hashBiMap;
            this.g = hashBiMap.g[i];
            this.h = i;
        }

        public final void a() {
            int i = this.h;
            Object obj = this.g;
            HashBiMap hashBiMap = this.f;
            if (i == -1 || i > hashBiMap.h || !Objects.a(obj, hashBiMap.g[i])) {
                hashBiMap.getClass();
                this.h = hashBiMap.f(Hashing.c(obj), obj);
            }
        }

        @Override // java.util.Map.Entry
        public final Object getKey() {
            return this.g;
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            a();
            int i = this.h;
            if (i == -1) {
                return null;
            }
            return this.f.f[i];
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public final Object setValue(Object obj) {
            a();
            int i = this.h;
            HashBiMap hashBiMap = this.f;
            if (i != -1) {
                Object obj2 = hashBiMap.f[i];
                if (Objects.a(obj2, obj)) {
                    return obj;
                }
                hashBiMap.k(this.h, obj);
                return obj2;
            }
            hashBiMap.getClass();
            Object obj3 = this.g;
            int iC = Hashing.c(obj3);
            int iF = hashBiMap.f(iC, obj3);
            if (iF != -1) {
                if (Objects.a(hashBiMap.f[iF], obj)) {
                    return null;
                }
                hashBiMap.k(iF, obj);
                return null;
            }
            int i2 = hashBiMap.o;
            int iC2 = Hashing.c(obj);
            Preconditions.e(hashBiMap.e(iC2, obj) == -1, "Key already present: %s", obj);
            hashBiMap.d(hashBiMap.h + 1);
            Object[] objArr = hashBiMap.f;
            int i3 = hashBiMap.h;
            objArr[i3] = obj;
            hashBiMap.g[i3] = obj3;
            hashBiMap.g(i3, iC2);
            hashBiMap.h(hashBiMap.h, iC);
            int i4 = i2 == -2 ? hashBiMap.n : hashBiMap.q[i2];
            hashBiMap.m(i2, hashBiMap.h);
            hashBiMap.m(hashBiMap.h, i4);
            hashBiMap.h++;
            hashBiMap.i++;
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class EntrySet extends View<K, V, Map.Entry<K, V>> {
        @Override // com.google.common.collect.HashBiMap.View
        public final Object b(int i) {
            return new EntryForKey(i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            entry.getValue();
            Hashing.c(key);
            throw null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            entry.getValue();
            Hashing.c(key);
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class InverseEntrySet<K, V> extends View<K, V, Map.Entry<V, K>> {
        @Override // com.google.common.collect.HashBiMap.View
        public final Object b(int i) {
            return new EntryForValue(this.f, i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            HashBiMap hashBiMap = this.f;
            hashBiMap.getClass();
            int iF = hashBiMap.f(Hashing.c(key), key);
            return iF != -1 && Objects.a(hashBiMap.f[iF], value);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iC = Hashing.c(key);
            HashBiMap hashBiMap = this.f;
            int iF = hashBiMap.f(iC, key);
            if (iF == -1 || !Objects.a(hashBiMap.f[iF], value)) {
                return false;
            }
            hashBiMap.i(iF, Hashing.c(hashBiMap.f[iF]), iC);
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class KeySet extends View<K, V, K> {
        @Override // com.google.common.collect.HashBiMap.View
        public final Object b(int i) {
            throw null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            throw null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            Hashing.c(obj);
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class ValueSet extends View<K, V, V> {
        @Override // com.google.common.collect.HashBiMap.View
        public final Object b(int i) {
            throw null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            throw null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            Hashing.c(obj);
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class View<K, V, T> extends AbstractSet<T> {
        public final HashBiMap f;

        public View(HashBiMap hashBiMap) {
            this.f = hashBiMap;
        }

        public abstract Object b(int i);

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            this.f.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            return new Iterator<Object>() { // from class: com.google.common.collect.HashBiMap.View.1
                public int f;
                public int g;
                public int h;
                public int i;

                {
                    HashBiMap hashBiMap = View.this.f;
                    this.f = hashBiMap.n;
                    this.g = -1;
                    this.h = hashBiMap.i;
                    this.i = hashBiMap.h;
                }

                @Override // java.util.Iterator
                public final boolean hasNext() {
                    if (View.this.f.i == this.h) {
                        return this.f != -2 && this.i > 0;
                    }
                    j.b();
                    return false;
                }

                @Override // java.util.Iterator
                public final Object next() {
                    if (!hasNext()) {
                        y5.n();
                        return null;
                    }
                    int i = this.f;
                    View view = View.this;
                    Object objB = view.b(i);
                    int i2 = this.f;
                    this.g = i2;
                    this.f = view.f.q[i2];
                    this.i--;
                    return objB;
                }

                @Override // java.util.Iterator
                public final void remove() {
                    View view = View.this;
                    HashBiMap hashBiMap = view.f;
                    if (view.f.i != this.h) {
                        j.b();
                        return;
                    }
                    CollectPreconditions.d(this.g != -1);
                    int i = this.g;
                    hashBiMap.j(i, Hashing.c(hashBiMap.f[i]));
                    if (this.f == hashBiMap.h) {
                        this.f = this.g;
                    }
                    this.g = -1;
                    this.h = hashBiMap.i;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return this.f.h;
        }
    }

    public final int a(int i) {
        return (this.j.length - 1) & i;
    }

    public final void b(int i, int i2) {
        Preconditions.d(i != -1);
        int iA = a(i2);
        int[] iArr = this.j;
        int i3 = iArr[iA];
        int[] iArr2 = this.l;
        if (i3 == i) {
            iArr[iA] = iArr2[i];
            iArr2[i] = -1;
            return;
        }
        int i4 = iArr2[i3];
        while (true) {
            int i5 = i3;
            i3 = i4;
            if (i3 == -1) {
                throw new AssertionError("Expected to find entry with key " + this.f[i]);
            }
            int[] iArr3 = this.l;
            if (i3 == i) {
                iArr3[i5] = iArr3[i];
                iArr3[i] = -1;
                return;
            }
            i4 = iArr3[i3];
        }
    }

    public final void c(int i, int i2) {
        Preconditions.d(i != -1);
        int iA = a(i2);
        int[] iArr = this.k;
        int i3 = iArr[iA];
        int[] iArr2 = this.m;
        if (i3 == i) {
            iArr[iA] = iArr2[i];
            iArr2[i] = -1;
            return;
        }
        int i4 = iArr2[i3];
        while (true) {
            int i5 = i3;
            i3 = i4;
            if (i3 == -1) {
                throw new AssertionError("Expected to find entry with value " + this.g[i]);
            }
            int[] iArr3 = this.m;
            if (i3 == i) {
                iArr3[i5] = iArr3[i];
                iArr3[i] = -1;
                return;
            }
            i4 = iArr3[i3];
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        Arrays.fill(this.f, 0, this.h, (Object) null);
        Arrays.fill(this.g, 0, this.h, (Object) null);
        Arrays.fill(this.j, -1);
        Arrays.fill(this.k, -1);
        Arrays.fill(this.l, 0, this.h, -1);
        Arrays.fill(this.m, 0, this.h, -1);
        Arrays.fill(this.p, 0, this.h, -1);
        Arrays.fill(this.q, 0, this.h, -1);
        this.h = 0;
        this.n = -2;
        this.o = -2;
        this.i++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return e(Hashing.c(obj), obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        return f(Hashing.c(obj), obj) != -1;
    }

    public final void d(int i) {
        int[] iArr = this.l;
        if (iArr.length < i) {
            int iA = ImmutableCollection.Builder.a(iArr.length, i);
            this.f = Arrays.copyOf(this.f, iA);
            this.g = Arrays.copyOf(this.g, iA);
            int[] iArr2 = this.l;
            int length = iArr2.length;
            int[] iArrCopyOf = Arrays.copyOf(iArr2, iA);
            Arrays.fill(iArrCopyOf, length, iA, -1);
            this.l = iArrCopyOf;
            int[] iArr3 = this.m;
            int length2 = iArr3.length;
            int[] iArrCopyOf2 = Arrays.copyOf(iArr3, iA);
            Arrays.fill(iArrCopyOf2, length2, iA, -1);
            this.m = iArrCopyOf2;
            int[] iArr4 = this.p;
            int length3 = iArr4.length;
            int[] iArrCopyOf3 = Arrays.copyOf(iArr4, iA);
            Arrays.fill(iArrCopyOf3, length3, iA, -1);
            this.p = iArrCopyOf3;
            int[] iArr5 = this.q;
            int length4 = iArr5.length;
            int[] iArrCopyOf4 = Arrays.copyOf(iArr5, iA);
            Arrays.fill(iArrCopyOf4, length4, iA, -1);
            this.q = iArrCopyOf4;
        }
        if (this.j.length < i) {
            int iA2 = Hashing.a(1.0d, i);
            int[] iArr6 = new int[iA2];
            Arrays.fill(iArr6, -1);
            this.j = iArr6;
            int[] iArr7 = new int[iA2];
            Arrays.fill(iArr7, -1);
            this.k = iArr7;
            for (int i2 = 0; i2 < this.h; i2++) {
                int iA3 = a(Hashing.c(this.f[i2]));
                int[] iArr8 = this.l;
                int[] iArr9 = this.j;
                iArr8[i2] = iArr9[iA3];
                iArr9[iA3] = i2;
                int iA4 = a(Hashing.c(this.g[i2]));
                int[] iArr10 = this.m;
                int[] iArr11 = this.k;
                iArr10[i2] = iArr11[iA4];
                iArr11[iA4] = i2;
            }
        }
    }

    public final int e(int i, Object obj) {
        int[] iArr = this.j;
        int[] iArr2 = this.l;
        Object[] objArr = this.f;
        for (int i2 = iArr[a(i)]; i2 != -1; i2 = iArr2[i2]) {
            if (Objects.a(objArr[i2], obj)) {
                return i2;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return null;
    }

    public final int f(int i, Object obj) {
        int[] iArr = this.k;
        int[] iArr2 = this.m;
        Object[] objArr = this.g;
        for (int i2 = iArr[a(i)]; i2 != -1; i2 = iArr2[i2]) {
            if (Objects.a(objArr[i2], obj)) {
                return i2;
            }
        }
        return -1;
    }

    public final void g(int i, int i2) {
        Preconditions.d(i != -1);
        int iA = a(i2);
        int[] iArr = this.l;
        int[] iArr2 = this.j;
        iArr[i] = iArr2[iA];
        iArr2[iA] = i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        int iE = e(Hashing.c(obj), obj);
        if (iE == -1) {
            return null;
        }
        return this.g[iE];
    }

    public final void h(int i, int i2) {
        Preconditions.d(i != -1);
        int iA = a(i2);
        int[] iArr = this.m;
        int[] iArr2 = this.k;
        iArr[i] = iArr2[iA];
        iArr2[iA] = i;
    }

    public final void i(int i, int i2, int i3) {
        int i4;
        int[] iArr;
        int i5;
        int[] iArr2;
        Preconditions.d(i != -1);
        b(i, i2);
        c(i, i3);
        m(this.p[i], this.q[i]);
        int i6 = this.h - 1;
        if (i6 != i) {
            int i7 = this.p[i6];
            int i8 = this.q[i6];
            m(i7, i);
            m(i, i8);
            Object[] objArr = this.f;
            Object obj = objArr[i6];
            Object[] objArr2 = this.g;
            Object obj2 = objArr2[i6];
            objArr[i] = obj;
            objArr2[i] = obj2;
            int iA = a(Hashing.c(obj));
            int[] iArr3 = this.j;
            int i9 = iArr3[iA];
            if (i9 == i6) {
                iArr3[iA] = i;
            } else {
                int i10 = this.l[i9];
                while (true) {
                    i4 = i9;
                    i9 = i10;
                    iArr = this.l;
                    if (i9 == i6) {
                        break;
                    } else {
                        i10 = iArr[i9];
                    }
                }
                iArr[i4] = i;
            }
            int[] iArr4 = this.l;
            iArr4[i] = iArr4[i6];
            iArr4[i6] = -1;
            int iA2 = a(Hashing.c(obj2));
            int[] iArr5 = this.k;
            int i11 = iArr5[iA2];
            if (i11 == i6) {
                iArr5[iA2] = i;
            } else {
                int i12 = this.m[i11];
                while (true) {
                    i5 = i11;
                    i11 = i12;
                    iArr2 = this.m;
                    if (i11 == i6) {
                        break;
                    } else {
                        i12 = iArr2[i11];
                    }
                }
                iArr2[i5] = i;
            }
            int[] iArr6 = this.m;
            iArr6[i] = iArr6[i6];
            iArr6[i6] = -1;
        }
        Object[] objArr3 = this.f;
        int i13 = this.h - 1;
        objArr3[i13] = null;
        this.g[i13] = null;
        this.h = i13;
        this.i++;
    }

    public final void j(int i, int i2) {
        i(i, i2, Hashing.c(this.g[i]));
    }

    public final void k(int i, Object obj) {
        Preconditions.d(i != -1);
        int iE = e(Hashing.c(obj), obj);
        int i2 = this.o;
        if (iE != -1) {
            j.x(e3.h(obj, "Key already present in map: "));
            return;
        }
        if (i2 == i) {
            i2 = this.p[i];
        } else if (i2 == this.h) {
            i2 = iE;
        }
        if (-2 == i) {
            iE = this.q[i];
        } else if (-2 != this.h) {
            iE = -2;
        }
        m(this.p[i], this.q[i]);
        b(i, Hashing.c(this.f[i]));
        this.f[i] = obj;
        g(i, Hashing.c(obj));
        m(i2, i);
        m(i, iE);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return null;
    }

    public final void l(int i, Object obj) {
        Preconditions.d(i != -1);
        int iC = Hashing.c(obj);
        if (f(iC, obj) != -1) {
            j.x(e3.h(obj, "Value already present in map: "));
            return;
        }
        c(i, Hashing.c(this.g[i]));
        this.g[i] = obj;
        h(i, iC);
    }

    public final void m(int i, int i2) {
        if (i == -2) {
            this.n = i2;
        } else {
            this.q[i] = i2;
        }
        if (i2 == -2) {
            this.o = i;
        } else {
            this.p[i2] = i;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int iC = Hashing.c(obj);
        int iE = e(iC, obj);
        if (iE != -1) {
            Object obj3 = this.g[iE];
            if (Objects.a(obj3, obj2)) {
                return obj2;
            }
            l(iE, obj2);
            return obj3;
        }
        int iC2 = Hashing.c(obj2);
        Preconditions.e(f(iC2, obj2) == -1, "Value already present: %s", obj2);
        d(this.h + 1);
        Object[] objArr = this.f;
        int i = this.h;
        objArr[i] = obj;
        this.g[i] = obj2;
        g(i, iC);
        h(this.h, iC2);
        m(this.o, this.h);
        m(this.h, -2);
        this.h++;
        this.i++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        int iC = Hashing.c(obj);
        int iE = e(iC, obj);
        if (iE == -1) {
            return null;
        }
        Object obj2 = this.g[iE];
        j(iE, iC);
        return obj2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.h;
    }

    @Override // java.util.AbstractMap, java.util.Map, com.google.common.collect.BiMap
    public final Set values() {
        return null;
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Inverse<K, V> extends AbstractMap<V, K> implements BiMap<V, K>, Serializable {
        public transient Set f;

        @Override // java.util.AbstractMap, java.util.Map
        public final void clear() {
            throw null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final boolean containsKey(Object obj) {
            throw null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final boolean containsValue(Object obj) {
            throw null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Set entrySet() {
            Set set = this.f;
            if (set != null) {
                return set;
            }
            InverseEntrySet inverseEntrySet = new InverseEntrySet(null);
            this.f = inverseEntrySet;
            return inverseEntrySet;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Object get(Object obj) {
            throw null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Set keySet() {
            throw null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Object put(Object obj, Object obj2) {
            throw null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Object remove(Object obj) {
            throw null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final int size() {
            throw null;
        }

        @Override // java.util.AbstractMap, java.util.Map, com.google.common.collect.BiMap
        public final Collection values() {
            throw null;
        }

        @Override // java.util.AbstractMap, java.util.Map, com.google.common.collect.BiMap
        public final Set values() {
            throw null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map, com.google.common.collect.BiMap
    public final Collection values() {
        return null;
    }
}
