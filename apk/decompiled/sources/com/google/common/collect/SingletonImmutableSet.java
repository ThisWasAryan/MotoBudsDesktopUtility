package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import defpackage.y5;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class SingletonImmutableSet<E> extends ImmutableSet<E> {
    public final transient Object i;

    public SingletonImmutableSet(Object obj) {
        obj.getClass();
        this.i = obj;
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    public final ImmutableList b() {
        return ImmutableList.q(this.i);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final int c(int i, Object[] objArr) {
        objArr[i] = this.i;
        return i + 1;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.i.equals(obj);
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.i.hashCode();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final boolean j() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* JADX INFO: renamed from: k */
    public final UnmodifiableIterator iterator() {
        final Object obj = this.i;
        return new UnmodifiableIterator<Object>() { // from class: com.google.common.collect.Iterators.9
            public boolean f;
            public final /* synthetic */ Object g;

            public AnonymousClass9() {
                obj = obj;
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return !this.f;
            }

            @Override // java.util.Iterator
            public final Object next() {
                if (this.f) {
                    y5.n();
                    return null;
                }
                this.f = true;
                return obj;
            }
        };
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.i.toString() + ']';
    }
}
