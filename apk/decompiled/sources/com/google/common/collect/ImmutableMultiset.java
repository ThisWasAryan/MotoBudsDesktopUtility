package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ImmutableMultiset<E> extends ImmutableMultisetGwtSerializationDependencies<E> implements Multiset<E> {
    public transient ImmutableList g;
    public transient ImmutableSet h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Builder<E> extends ImmutableCollection.Builder<E> {
        public ObjectCountHashMap a;
        public boolean b;

        public Builder b(Object obj) {
            return c(1, obj);
        }

        public Builder c(int i, Object obj) {
            Objects.requireNonNull(this.a);
            if (i == 0) {
                return this;
            }
            if (this.b) {
                ObjectCountHashMap objectCountHashMap = this.a;
                ObjectCountHashMap objectCountHashMap2 = new ObjectCountHashMap();
                objectCountHashMap2.h(objectCountHashMap.c);
                for (int iC = objectCountHashMap.c(); iC != -1; iC = objectCountHashMap.k(iC)) {
                    objectCountHashMap2.m(objectCountHashMap.f(iC), objectCountHashMap.e(iC));
                }
                this.a = objectCountHashMap2;
            }
            this.b = false;
            obj.getClass();
            ObjectCountHashMap objectCountHashMap3 = this.a;
            objectCountHashMap3.m(i + objectCountHashMap3.d(obj), obj);
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class EntrySet extends IndexedImmutableSet<Multiset.Entry<E>> {
        public EntrySet() {
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            if (!(obj instanceof Multiset.Entry)) {
                return false;
            }
            Multiset.Entry entry = (Multiset.Entry) obj;
            return entry.getCount() > 0 && ImmutableMultiset.this.Q0(entry.a()) == entry.getCount();
        }

        @Override // com.google.common.collect.IndexedImmutableSet
        public final Object get(int i) {
            return ImmutableMultiset.this.o(i);
        }

        @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
        public final int hashCode() {
            return ImmutableMultiset.this.hashCode();
        }

        @Override // com.google.common.collect.ImmutableCollection
        public final boolean j() {
            return ImmutableMultiset.this.j();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return ImmutableMultiset.this.d().size();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @GwtIncompatible
    @J2ktIncompatible
    public static class EntrySetSerializedForm<E> implements Serializable {
    }

    public static ImmutableMultiset l(Collection collection) {
        if (collection instanceof ImmutableMultiset) {
            ImmutableMultiset immutableMultiset = (ImmutableMultiset) collection;
            if (!immutableMultiset.j()) {
                return immutableMultiset;
            }
        }
        boolean z = collection instanceof Multiset;
        int size = z ? ((Multiset) collection).d().size() : 11;
        Builder builder = new Builder();
        builder.b = false;
        ObjectCountHashMap objectCountHashMap = new ObjectCountHashMap();
        objectCountHashMap.h(size);
        builder.a = objectCountHashMap;
        if (z) {
            Multiset multiset = (Multiset) collection;
            ObjectCountHashMap objectCountHashMap2 = multiset instanceof RegularImmutableMultiset ? ((RegularImmutableMultiset) multiset).i : null;
            if (objectCountHashMap2 != null) {
                objectCountHashMap.b(Math.max(objectCountHashMap.c, objectCountHashMap2.c));
                for (int iC = objectCountHashMap2.c(); iC >= 0; iC = objectCountHashMap2.k(iC)) {
                    builder.c(objectCountHashMap2.f(iC), objectCountHashMap2.e(iC));
                }
            } else {
                Set setEntrySet = multiset.entrySet();
                ObjectCountHashMap objectCountHashMap3 = builder.a;
                objectCountHashMap3.b(Math.max(objectCountHashMap3.c, setEntrySet.size()));
                for (Multiset.Entry entry : multiset.entrySet()) {
                    builder.c(entry.getCount(), entry.a());
                }
            }
        } else {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                builder.b(it.next());
            }
        }
        Objects.requireNonNull(builder.a);
        if (builder.a.c == 0) {
            return RegularImmutableMultiset.l;
        }
        builder.b = true;
        return new RegularImmutableMultiset(builder.a);
    }

    @Override // com.google.common.collect.Multiset
    public final int N1(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Multiset
    public final int T0(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Multiset
    public final int add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final ImmutableList b() {
        ImmutableList immutableList = this.g;
        if (immutableList != null) {
            return immutableList;
        }
        ImmutableList immutableListB = super.b();
        this.g = immutableListB;
        return immutableListB;
    }

    @Override // com.google.common.collect.Multiset
    public final boolean b0(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final int c(int i, Object[] objArr) {
        UnmodifiableIterator it = entrySet().iterator();
        while (it.hasNext()) {
            Multiset.Entry entry = (Multiset.Entry) it.next();
            Arrays.fill(objArr, i, entry.getCount() + i, entry.a());
            i += entry.getCount();
        }
        return i;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return Q0(obj) > 0;
    }

    @Override // java.util.Collection, com.google.common.collect.Multiset
    public final boolean equals(Object obj) {
        return Multisets.a(this, obj);
    }

    @Override // java.util.Collection, com.google.common.collect.Multiset
    public final int hashCode() {
        return Sets.e(entrySet());
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* JADX INFO: renamed from: k */
    public final UnmodifiableIterator iterator() {
        final UnmodifiableIterator it = entrySet().iterator();
        return new UnmodifiableIterator<Object>() { // from class: com.google.common.collect.ImmutableMultiset.1
            public int f;
            public Object g;

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.f > 0 || it.hasNext();
            }

            @Override // java.util.Iterator
            public final Object next() {
                if (this.f <= 0) {
                    Multiset.Entry entry = (Multiset.Entry) it.next();
                    this.g = entry.a();
                    this.f = entry.getCount();
                }
                this.f--;
                Object obj = this.g;
                Objects.requireNonNull(obj);
                return obj;
            }
        };
    }

    @Override // com.google.common.collect.Multiset
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public abstract ImmutableSet d();

    @Override // com.google.common.collect.Multiset
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final ImmutableSet entrySet() {
        ImmutableSet entrySet = this.h;
        if (entrySet == null) {
            entrySet = isEmpty() ? RegularImmutableSet.o : new EntrySet();
            this.h = entrySet;
        }
        return entrySet;
    }

    public abstract Multiset.Entry o(int i);

    @Override // java.util.AbstractCollection
    public final String toString() {
        return entrySet().toString();
    }
}
