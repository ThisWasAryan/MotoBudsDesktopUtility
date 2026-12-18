package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import defpackage.j;
import defpackage.y5;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
class CompactHashMap<K, V> extends AbstractMap<K, V> implements Serializable {
    public static final Object o = new Object();
    public transient Object f;
    public transient int[] g;
    public transient Object[] h;
    public transient Object[] i;
    public transient int j;
    public transient int k;
    public transient Set l;
    public transient Set m;
    public transient Collection n;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class EntrySetView extends AbstractSet<Map.Entry<K, V>> {
        public EntrySetView() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            CompactHashMap compactHashMap = CompactHashMap.this;
            Map mapF = compactHashMap.f();
            if (mapF != null) {
                return mapF.entrySet().contains(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int iJ = compactHashMap.j(entry.getKey());
            return iJ != -1 && Objects.a(compactHashMap.q()[iJ], entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            final CompactHashMap compactHashMap = CompactHashMap.this;
            Map mapF = compactHashMap.f();
            return mapF != null ? mapF.entrySet().iterator() : new CompactHashMap<Object, Object>.Itr<Map.Entry<Object, Object>>() { // from class: com.google.common.collect.CompactHashMap.2
                @Override // com.google.common.collect.CompactHashMap.Itr
                public final Object a(int i) {
                    return new MapEntry(i);
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            CompactHashMap compactHashMap = CompactHashMap.this;
            Map mapF = compactHashMap.f();
            if (mapF != null) {
                return mapF.entrySet().remove(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (compactHashMap.m()) {
                return false;
            }
            int i = compactHashMap.i();
            Object key = entry.getKey();
            Object value = entry.getValue();
            Object obj2 = compactHashMap.f;
            java.util.Objects.requireNonNull(obj2);
            int iD = CompactHashing.d(key, value, i, obj2, compactHashMap.o(), compactHashMap.p(), compactHashMap.q());
            if (iD == -1) {
                return false;
            }
            compactHashMap.l(iD, i);
            compactHashMap.k--;
            compactHashMap.j += 32;
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return CompactHashMap.this.size();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public abstract class Itr<T> implements Iterator<T> {
        public int f;
        public int g;
        public int h = -1;

        public Itr() {
            this.f = CompactHashMap.this.j;
            this.g = CompactHashMap.this.g();
        }

        public abstract Object a(int i);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.g >= 0;
        }

        @Override // java.util.Iterator
        public final Object next() {
            CompactHashMap compactHashMap = CompactHashMap.this;
            if (compactHashMap.j != this.f) {
                j.b();
                return null;
            }
            if (!hasNext()) {
                y5.n();
                return null;
            }
            int i = this.g;
            this.h = i;
            Object objA = a(i);
            this.g = compactHashMap.h(this.g);
            return objA;
        }

        @Override // java.util.Iterator
        public final void remove() {
            CompactHashMap compactHashMap = CompactHashMap.this;
            if (compactHashMap.j != this.f) {
                j.b();
                return;
            }
            CollectPreconditions.d(this.h >= 0);
            this.f += 32;
            compactHashMap.remove(compactHashMap.p()[this.h]);
            this.g = compactHashMap.a(this.g, this.h);
            this.h = -1;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class KeySetView extends AbstractSet<K> {
        public KeySetView() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return CompactHashMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            final CompactHashMap compactHashMap = CompactHashMap.this;
            Map mapF = compactHashMap.f();
            return mapF != null ? mapF.keySet().iterator() : new CompactHashMap<Object, Object>.Itr<Object>() { // from class: com.google.common.collect.CompactHashMap.1
                @Override // com.google.common.collect.CompactHashMap.Itr
                public final Object a(int i) {
                    Object obj = CompactHashMap.o;
                    return CompactHashMap.this.p()[i];
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            CompactHashMap compactHashMap = CompactHashMap.this;
            Map mapF = compactHashMap.f();
            if (mapF != null) {
                return mapF.keySet().remove(obj);
            }
            return compactHashMap.n(obj) != CompactHashMap.o;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return CompactHashMap.this.size();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class MapEntry extends AbstractMapEntry<K, V> {
        public final Object f;
        public int g;

        public MapEntry(int i) {
            Object obj = CompactHashMap.o;
            this.f = CompactHashMap.this.p()[i];
            this.g = i;
        }

        public final void a() {
            int i = this.g;
            Object obj = this.f;
            CompactHashMap compactHashMap = CompactHashMap.this;
            if (i != -1 && i < compactHashMap.size()) {
                if (Objects.a(obj, compactHashMap.p()[this.g])) {
                    return;
                }
            }
            Object obj2 = CompactHashMap.o;
            this.g = compactHashMap.j(obj);
        }

        @Override // java.util.Map.Entry
        public final Object getKey() {
            return this.f;
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            CompactHashMap compactHashMap = CompactHashMap.this;
            Map mapF = compactHashMap.f();
            if (mapF != null) {
                return mapF.get(this.f);
            }
            a();
            int i = this.g;
            if (i == -1) {
                return null;
            }
            return compactHashMap.q()[i];
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public final Object setValue(Object obj) {
            CompactHashMap compactHashMap = CompactHashMap.this;
            Map mapF = compactHashMap.f();
            Object obj2 = this.f;
            if (mapF != 0) {
                return mapF.put(obj2, obj);
            }
            a();
            int i = this.g;
            if (i == -1) {
                compactHashMap.put(obj2, obj);
                return null;
            }
            Object obj3 = compactHashMap.q()[i];
            compactHashMap.q()[this.g] = obj;
            return obj3;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class ValuesView extends AbstractCollection<V> {
        public ValuesView() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator iterator() {
            final CompactHashMap compactHashMap = CompactHashMap.this;
            Map mapF = compactHashMap.f();
            return mapF != null ? mapF.values().iterator() : new CompactHashMap<Object, Object>.Itr<Object>() { // from class: com.google.common.collect.CompactHashMap.3
                @Override // com.google.common.collect.CompactHashMap.Itr
                public final Object a(int i) {
                    Object obj = CompactHashMap.o;
                    return CompactHashMap.this.q()[i];
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return CompactHashMap.this.size();
        }
    }

    public static CompactHashMap d() {
        CompactHashMap compactHashMap = new CompactHashMap();
        compactHashMap.j = Ints.a(3, 1);
        return compactHashMap;
    }

    public int a(int i, int i2) {
        return i - 1;
    }

    public int b() {
        Preconditions.k("Arrays already allocated", m());
        int i = this.j;
        int iMax = Math.max(4, Hashing.a(1.0d, i + 1));
        this.f = CompactHashing.a(iMax);
        this.j = CompactHashing.b(this.j, 32 - Integer.numberOfLeadingZeros(iMax - 1), 31);
        this.g = new int[i];
        this.h = new Object[i];
        this.i = new Object[i];
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Map c() {
        LinkedHashMap linkedHashMapE = e(i() + 1);
        int iG = g();
        while (iG >= 0) {
            linkedHashMapE.put(p()[iG], q()[iG]);
            iG = h(iG);
        }
        this.f = linkedHashMapE;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j += 32;
        return linkedHashMapE;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (m()) {
            return;
        }
        this.j += 32;
        Map mapF = f();
        if (mapF != null) {
            this.j = Ints.a(size(), 3);
            mapF.clear();
            this.f = null;
            this.k = 0;
            return;
        }
        Arrays.fill(p(), 0, this.k, (Object) null);
        Arrays.fill(q(), 0, this.k, (Object) null);
        Object obj = this.f;
        java.util.Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(o(), 0, this.k, 0);
        this.k = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapF = f();
        if (mapF != null) {
            return mapF.containsKey(obj);
        }
        return j(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapF = f();
        if (mapF != null) {
            return mapF.containsValue(obj);
        }
        for (int i = 0; i < this.k; i++) {
            if (Objects.a(obj, q()[i])) {
                return true;
            }
        }
        return false;
    }

    public LinkedHashMap e(int i) {
        return new LinkedHashMap(i, 1.0f);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.m;
        if (set != null) {
            return set;
        }
        EntrySetView entrySetView = new EntrySetView();
        this.m = entrySetView;
        return entrySetView;
    }

    public final Map f() {
        Object obj = this.f;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public int g() {
        return isEmpty() ? -1 : 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapF = f();
        if (mapF != null) {
            return mapF.get(obj);
        }
        int iJ = j(obj);
        if (iJ == -1) {
            return null;
        }
        return q()[iJ];
    }

    public int h(int i) {
        int i2 = i + 1;
        if (i2 < this.k) {
            return i2;
        }
        return -1;
    }

    public final int i() {
        return (1 << (this.j & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final int j(Object obj) {
        if (m()) {
            return -1;
        }
        int iC = Hashing.c(obj);
        int i = i();
        Object obj2 = this.f;
        java.util.Objects.requireNonNull(obj2);
        int iE = CompactHashing.e(iC & i, obj2);
        if (iE == 0) {
            return -1;
        }
        int i2 = ~i;
        int i3 = iC & i2;
        do {
            int i4 = iE - 1;
            int i5 = o()[i4];
            if ((i5 & i2) == i3 && Objects.a(obj, p()[i4])) {
                return i4;
            }
            iE = i5 & i;
        } while (iE != 0);
        return -1;
    }

    public void k(int i, Object obj, Object obj2, int i2, int i3) {
        o()[i] = CompactHashing.b(i2, 0, i3);
        p()[i] = obj;
        q()[i] = obj2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        Set set = this.l;
        if (set != null) {
            return set;
        }
        KeySetView keySetView = new KeySetView();
        this.l = keySetView;
        return keySetView;
    }

    public void l(int i, int i2) {
        Object obj = this.f;
        java.util.Objects.requireNonNull(obj);
        int[] iArrO = o();
        Object[] objArrP = p();
        Object[] objArrQ = q();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArrP[i] = null;
            objArrQ[i] = null;
            iArrO[i] = 0;
            return;
        }
        Object obj2 = objArrP[i3];
        objArrP[i] = obj2;
        objArrQ[i] = objArrQ[i3];
        objArrP[i3] = null;
        objArrQ[i3] = null;
        iArrO[i] = iArrO[i3];
        iArrO[i3] = 0;
        int iC = Hashing.c(obj2) & i2;
        int iE = CompactHashing.e(iC, obj);
        if (iE == size) {
            CompactHashing.f(iC, i + 1, obj);
            return;
        }
        while (true) {
            int i4 = iE - 1;
            int i5 = iArrO[i4];
            int i6 = i5 & i2;
            if (i6 == size) {
                iArrO[i4] = CompactHashing.b(i5, i + 1, i2);
                return;
            }
            iE = i6;
        }
    }

    public final boolean m() {
        return this.f == null;
    }

    public final Object n(Object obj) {
        if (!m()) {
            int i = i();
            Object obj2 = this.f;
            java.util.Objects.requireNonNull(obj2);
            int iD = CompactHashing.d(obj, null, i, obj2, o(), p(), null);
            if (iD != -1) {
                Object obj3 = q()[iD];
                l(iD, i);
                this.k--;
                this.j += 32;
                return obj3;
            }
        }
        return o;
    }

    public final int[] o() {
        int[] iArr = this.g;
        java.util.Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object[] p() {
        Object[] objArr = this.h;
        java.util.Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b5  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int i;
        int iS;
        int length;
        int iMin;
        Object obj3 = obj;
        Object obj4 = obj2;
        if (m()) {
            b();
        }
        Map mapF = f();
        if (mapF != 0) {
            return mapF.put(obj3, obj4);
        }
        int[] iArrO = o();
        Object[] objArrP = p();
        Object[] objArrQ = q();
        int i2 = this.k;
        int i3 = i2 + 1;
        int iC = Hashing.c(obj3);
        int i4 = i();
        int i5 = iC & i4;
        Object obj5 = this.f;
        java.util.Objects.requireNonNull(obj5);
        int iE = CompactHashing.e(i5, obj5);
        int i6 = 1;
        if (iE == 0) {
            if (i3 > i4) {
                iS = s(i4, CompactHashing.c(i4), iC, i2);
                i = 1;
            } else {
                Object obj6 = this.f;
                java.util.Objects.requireNonNull(obj6);
                CompactHashing.f(i5, i3, obj6);
                i = 1;
            }
            length = o().length;
            if (i3 > length) {
                int i7 = i;
                iMin = Math.min(1073741823, (Math.max(i7, length >>> 1) + length) | i7);
                if (iMin != length) {
                    r(iMin);
                }
            }
            k(i2, obj3, obj4, iC, iS);
            this.k = i3;
            this.j += 32;
            return null;
        }
        int i8 = ~i4;
        int i9 = iC & i8;
        int i10 = 0;
        while (true) {
            int i11 = iE - i6;
            int i12 = iArrO[i11];
            i = i6;
            if ((i12 & i8) == i9 && Objects.a(obj3, objArrP[i11])) {
                Object obj7 = objArrQ[i11];
                objArrQ[i11] = obj4;
                return obj7;
            }
            int i13 = i12 & i4;
            i10++;
            if (i13 == 0) {
                if (i10 < 9) {
                    if (i3 <= i4) {
                        iArrO[i11] = CompactHashing.b(i12, i3, i4);
                        break;
                    }
                    i4 = s(i4, CompactHashing.c(i4), iC, i2);
                    break;
                }
                return c().put(obj3, obj4);
            }
            obj3 = obj;
            obj4 = obj2;
            iE = i13;
            i6 = i;
        }
        iS = i4;
        length = o().length;
        if (i3 > length) {
            int i14 = i;
            iMin = Math.min(1073741823, (Math.max(i14, length >>> 1) + length) | i14);
            if (iMin != length) {
                r(iMin);
            }
        }
        k(i2, obj3, obj4, iC, iS);
        this.k = i3;
        this.j += 32;
        return null;
    }

    public final Object[] q() {
        Object[] objArr = this.i;
        java.util.Objects.requireNonNull(objArr);
        return objArr;
    }

    public void r(int i) {
        this.g = Arrays.copyOf(o(), i);
        this.h = Arrays.copyOf(p(), i);
        this.i = Arrays.copyOf(q(), i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapF = f();
        if (mapF != null) {
            return mapF.remove(obj);
        }
        Object objN = n(obj);
        if (objN == o) {
            return null;
        }
        return objN;
    }

    public final int s(int i, int i2, int i3, int i4) {
        Object objA = CompactHashing.a(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            CompactHashing.f(i3 & i5, i4 + 1, objA);
        }
        Object obj = this.f;
        java.util.Objects.requireNonNull(obj);
        int[] iArrO = o();
        for (int i6 = 0; i6 <= i; i6++) {
            int iE = CompactHashing.e(i6, obj);
            while (iE != 0) {
                int i7 = iE - 1;
                int i8 = iArrO[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int iE2 = CompactHashing.e(i10, objA);
                CompactHashing.f(i10, iE, objA);
                iArrO[i7] = CompactHashing.b(i9, iE2, i5);
                iE = i8 & i;
            }
        }
        this.f = objA;
        this.j = CompactHashing.b(this.j, 32 - Integer.numberOfLeadingZeros(i5), 31);
        return i5;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapF = f();
        return mapF != null ? mapF.size() : this.k;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.n;
        if (collection != null) {
            return collection;
        }
        ValuesView valuesView = new ValuesView();
        this.n = valuesView;
        return valuesView;
    }
}
