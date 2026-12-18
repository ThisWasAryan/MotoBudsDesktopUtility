package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.lang.Enum;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@J2ktIncompatible
@ElementTypesAreNonnullByDefault
public final class EnumMultiset<E extends Enum<E>> extends AbstractMultiset<E> implements Serializable {
    public static final /* synthetic */ int j = 0;
    public transient int h;
    public transient long i;

    /* JADX INFO: renamed from: com.google.common.collect.EnumMultiset$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 extends EnumMultiset<Enum<Object>>.Itr<Enum<Object>> {
    }

    /* JADX INFO: renamed from: com.google.common.collect.EnumMultiset$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass2 extends EnumMultiset<Enum<Object>>.Itr<Multiset.Entry<Enum<Object>>> {

        /* JADX INFO: renamed from: com.google.common.collect.EnumMultiset$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        class AnonymousClass1 extends Multisets.AbstractEntry<Enum<Object>> {
            @Override // com.google.common.collect.Multiset.Entry
            public final Object a() {
                throw null;
            }

            @Override // com.google.common.collect.Multiset.Entry
            public final int getCount() {
                throw null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public abstract class Itr<T> implements Iterator<T> {
        public Itr(EnumMultiset enumMultiset) {
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i = EnumMultiset.j;
            throw null;
        }

        @Override // java.util.Iterator
        public final Object next() {
            int i = EnumMultiset.j;
            throw null;
        }

        @Override // java.util.Iterator
        public final void remove() {
            CollectPreconditions.d(false);
            int i = EnumMultiset.j;
            throw null;
        }
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public final int N1(Object obj) {
        Enum r1 = (Enum) obj;
        r1.getClass();
        r1.ordinal();
        throw null;
    }

    @Override // com.google.common.collect.Multiset
    public final int Q0(Object obj) {
        if (obj == null || !(obj instanceof Enum)) {
            return 0;
        }
        ((Enum) obj).ordinal();
        throw null;
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public final int T0(int i, Object obj) {
        if (obj == null || !(obj instanceof Enum)) {
            return 0;
        }
        ((Enum) obj).ordinal();
        throw null;
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public final int add(int i, Object obj) {
        Enum r2 = (Enum) obj;
        r2.getClass();
        r2.ordinal();
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        Arrays.fill((int[]) null, 0);
        this.i = 0L;
        this.h = 0;
    }

    @Override // com.google.common.collect.AbstractMultiset
    public final int e() {
        return this.h;
    }

    @Override // com.google.common.collect.AbstractMultiset
    public final Iterator g() {
        return new AnonymousClass1(this);
    }

    @Override // com.google.common.collect.AbstractMultiset
    public final Iterator h() {
        return new AnonymousClass2(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return Multisets.b(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return Ints.c(this.i);
    }
}
