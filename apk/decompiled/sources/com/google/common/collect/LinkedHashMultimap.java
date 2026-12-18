package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import defpackage.j;
import defpackage.y5;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class LinkedHashMultimap<K, V> extends LinkedHashMultimapGwtSerializationDependencies<K, V> {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @VisibleForTesting
    public static final class ValueEntry<K, V> extends ImmutableEntry<K, V> implements ValueSetLink<K, V> {
        public ValueEntry h;
        public ValueEntry i;

        @Override // com.google.common.collect.LinkedHashMultimap.ValueSetLink
        public final ValueSetLink b() {
            Objects.requireNonNull(null);
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @VisibleForTesting
    public final class ValueSet extends Sets.ImprovedAbstractSet<V> implements ValueSetLink<K, V> {
        public int f;
        public int g;
        public ValueSetLink h;
        public ValueSetLink i;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object obj) {
            Hashing.c(obj);
            throw null;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.ValueSetLink
        public final ValueSetLink b() {
            return this.h;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            Arrays.fill((Object[]) null, (Object) null);
            this.f = 0;
            for (ValueSetLink valueSetLinkB = this.h; valueSetLinkB != this; valueSetLinkB = valueSetLinkB.b()) {
                ValueEntry valueEntry = (ValueEntry) valueSetLinkB;
                ValueEntry valueEntry2 = valueEntry.h;
                Objects.requireNonNull(valueEntry2);
                ValueEntry valueEntry3 = valueEntry.i;
                Objects.requireNonNull(valueEntry3);
                valueEntry2.i = valueEntry3;
                valueEntry3.h = valueEntry2;
            }
            this.h = this;
            this.g++;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Hashing.c(obj);
            throw null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            return new Iterator<Object>() { // from class: com.google.common.collect.LinkedHashMultimap.ValueSet.1
                public ValueSetLink f;
                public ValueEntry g;
                public final int h;

                {
                    this.f = ValueSet.this.h;
                    this.h = ValueSet.this.g;
                }

                @Override // java.util.Iterator
                public final boolean hasNext() {
                    ValueSet valueSet = ValueSet.this;
                    if (valueSet.g == this.h) {
                        return this.f != valueSet;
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
                    ValueEntry valueEntry = (ValueEntry) this.f;
                    Object obj = valueEntry.g;
                    this.g = valueEntry;
                    this.f = valueEntry.b();
                    return obj;
                }

                @Override // java.util.Iterator
                public final void remove() {
                    if (ValueSet.this.g != this.h) {
                        throw new ConcurrentModificationException();
                    }
                    Preconditions.k("no calls to next() since the last call to remove()", this.g != null);
                    Hashing.c(this.g.g);
                    throw null;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            Hashing.c(obj);
            throw null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return this.f;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface ValueSetLink<K, V> {
        ValueSetLink b();
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    public final Set c(Object obj) {
        throw null;
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.Multimap
    public final void clear() {
        throw null;
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.Multimap
    public final boolean containsKey(Object obj) {
        throw null;
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public final Collection e() {
        return super.e();
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
    public final Iterator f() {
        new Iterator<Map.Entry<Object, Object>>() { // from class: com.google.common.collect.LinkedHashMultimap.1
            public ValueEntry f;
            public ValueEntry g;

            {
                throw null;
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.f != null;
            }

            @Override // java.util.Iterator
            public final Map.Entry<Object, Object> next() {
                if (!hasNext()) {
                    y5.n();
                    return null;
                }
                ValueEntry valueEntry = this.f;
                this.g = valueEntry;
                ValueEntry valueEntry2 = valueEntry.i;
                Objects.requireNonNull(valueEntry2);
                this.f = valueEntry2;
                return valueEntry;
            }

            @Override // java.util.Iterator
            public final void remove() {
                Preconditions.k("no calls to next() since the last call to remove()", this.g != null);
                ValueEntry valueEntry = this.g;
                LinkedHashMultimap.this.remove(valueEntry.f, valueEntry.g);
                this.g = null;
            }
        };
        throw null;
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
    public final Collection g() {
        return new CompactLinkedHashSet();
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    public final Set get(Object obj) {
        throw null;
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap
    public final Iterator h() {
        f();
        throw null;
    }

    @Override // com.google.common.collect.AbstractSetMultimap
    /* JADX INFO: renamed from: j */
    public final Set g() {
        return new CompactLinkedHashSet();
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.Multimap
    public final int size() {
        return this.j;
    }
}
