package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Equivalence;
import com.google.common.base.Function;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.base.Stopwatch;
import com.google.common.base.Supplier;
import com.google.common.base.Ticker;
import com.google.common.collect.AbstractSequentialIterator;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import com.google.common.primitives.Ints;
import com.google.common.util.concurrent.ExecutionError;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.google.common.util.concurrent.UncheckedExecutionException;
import com.google.common.util.concurrent.Uninterruptibles;
import defpackage.h9;
import defpackage.y5;
import java.io.Serializable;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractQueue;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
class LocalCache<K, V> extends AbstractMap<K, V> implements ConcurrentMap<K, V> {
    public static final AnonymousClass1 y;
    public static final Queue z;
    public final int f;
    public final int g;
    public final Segment[] h;
    public final int i;
    public final Equivalence j;
    public final Equivalence k;
    public final Strength l;
    public final Strength.AnonymousClass1 m;
    public final long n;
    public final Weigher o;
    public final Queue p;
    public final RemovalListener q;
    public final Ticker r;
    public final EntryFactory s;
    public final AbstractCache.StatsCounter t;
    public final CacheLoader u;
    public Set v;
    public Collection w;
    public Set x;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class AbstractReferenceEntry<K, V> implements ReferenceEntry<K, V> {
        @Override // com.google.common.cache.ReferenceEntry
        public ReferenceEntry a() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ValueReference b() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public int c() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ReferenceEntry d() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void e(ValueReference valueReference) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public Object getKey() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public long h() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void i(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ReferenceEntry j() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public long k() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void l(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ReferenceEntry m() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void n(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void o(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void p(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void q(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ReferenceEntry r() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.google.common.cache.LocalCache$EntryFactory, still in use, count: 1, list:
  (r0v0 com.google.common.cache.LocalCache$EntryFactory) from 0x0048: FILLED_NEW_ARRAY 
  (r0v0 com.google.common.cache.LocalCache$EntryFactory)
  (r1v0 com.google.common.cache.LocalCache$EntryFactory)
  (r2v0 com.google.common.cache.LocalCache$EntryFactory)
  (r3v0 com.google.common.cache.LocalCache$EntryFactory)
  (r4v0 com.google.common.cache.LocalCache$EntryFactory)
  (r5v0 com.google.common.cache.LocalCache$EntryFactory)
  (r6v0 com.google.common.cache.LocalCache$EntryFactory)
  (r7v0 com.google.common.cache.LocalCache$EntryFactory)
 A[WRAPPED] (LINE:73) elemType: com.google.common.cache.LocalCache$EntryFactory
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class EntryFactory {
        /* JADX INFO: Fake field, exist only in values array */
        EF0 { // from class: com.google.common.cache.LocalCache.EntryFactory.1
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public final ReferenceEntry d(Segment segment, Object obj, int i, ReferenceEntry referenceEntry) {
                return new StrongEntry(obj, i, referenceEntry);
            }
        },
        /* JADX INFO: Fake field, exist only in values array */
        EF1 { // from class: com.google.common.cache.LocalCache.EntryFactory.2
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public final ReferenceEntry b(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj) {
                ReferenceEntry referenceEntryB = super.b(segment, referenceEntry, referenceEntry2, obj);
                EntryFactory.a(referenceEntry, referenceEntryB);
                return referenceEntryB;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public final ReferenceEntry d(Segment segment, Object obj, int i, ReferenceEntry referenceEntry) {
                StrongAccessEntry strongAccessEntry = new StrongAccessEntry(obj, i, referenceEntry);
                strongAccessEntry.j = Long.MAX_VALUE;
                AnonymousClass1 anonymousClass1 = LocalCache.y;
                NullEntry nullEntry = NullEntry.f;
                strongAccessEntry.k = nullEntry;
                strongAccessEntry.l = nullEntry;
                return strongAccessEntry;
            }
        },
        /* JADX INFO: Fake field, exist only in values array */
        EF2 { // from class: com.google.common.cache.LocalCache.EntryFactory.3
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public final ReferenceEntry b(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj) {
                ReferenceEntry referenceEntryB = super.b(segment, referenceEntry, referenceEntry2, obj);
                EntryFactory.c(referenceEntry, referenceEntryB);
                return referenceEntryB;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public final ReferenceEntry d(Segment segment, Object obj, int i, ReferenceEntry referenceEntry) {
                StrongWriteEntry strongWriteEntry = new StrongWriteEntry(obj, i, referenceEntry);
                strongWriteEntry.j = Long.MAX_VALUE;
                AnonymousClass1 anonymousClass1 = LocalCache.y;
                NullEntry nullEntry = NullEntry.f;
                strongWriteEntry.k = nullEntry;
                strongWriteEntry.l = nullEntry;
                return strongWriteEntry;
            }
        },
        /* JADX INFO: Fake field, exist only in values array */
        EF3 { // from class: com.google.common.cache.LocalCache.EntryFactory.4
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public final ReferenceEntry b(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj) {
                ReferenceEntry referenceEntryB = super.b(segment, referenceEntry, referenceEntry2, obj);
                EntryFactory.a(referenceEntry, referenceEntryB);
                EntryFactory.c(referenceEntry, referenceEntryB);
                return referenceEntryB;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public final ReferenceEntry d(Segment segment, Object obj, int i, ReferenceEntry referenceEntry) {
                StrongAccessWriteEntry strongAccessWriteEntry = new StrongAccessWriteEntry(obj, i, referenceEntry);
                strongAccessWriteEntry.j = Long.MAX_VALUE;
                AnonymousClass1 anonymousClass1 = LocalCache.y;
                NullEntry nullEntry = NullEntry.f;
                strongAccessWriteEntry.k = nullEntry;
                strongAccessWriteEntry.l = nullEntry;
                strongAccessWriteEntry.m = Long.MAX_VALUE;
                strongAccessWriteEntry.n = nullEntry;
                strongAccessWriteEntry.o = nullEntry;
                return strongAccessWriteEntry;
            }
        },
        /* JADX INFO: Fake field, exist only in values array */
        EF4 { // from class: com.google.common.cache.LocalCache.EntryFactory.5
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public final ReferenceEntry d(Segment segment, Object obj, int i, ReferenceEntry referenceEntry) {
                return new WeakEntry(segment.m, obj, i, referenceEntry);
            }
        },
        /* JADX INFO: Fake field, exist only in values array */
        EF5 { // from class: com.google.common.cache.LocalCache.EntryFactory.6
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public final ReferenceEntry b(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj) {
                ReferenceEntry referenceEntryB = super.b(segment, referenceEntry, referenceEntry2, obj);
                EntryFactory.a(referenceEntry, referenceEntryB);
                return referenceEntryB;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public final ReferenceEntry d(Segment segment, Object obj, int i, ReferenceEntry referenceEntry) {
                WeakAccessEntry weakAccessEntry = new WeakAccessEntry(segment.m, obj, i, referenceEntry);
                weakAccessEntry.i = Long.MAX_VALUE;
                AnonymousClass1 anonymousClass1 = LocalCache.y;
                NullEntry nullEntry = NullEntry.f;
                weakAccessEntry.j = nullEntry;
                weakAccessEntry.k = nullEntry;
                return weakAccessEntry;
            }
        },
        /* JADX INFO: Fake field, exist only in values array */
        EF6 { // from class: com.google.common.cache.LocalCache.EntryFactory.7
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public final ReferenceEntry b(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj) {
                ReferenceEntry referenceEntryB = super.b(segment, referenceEntry, referenceEntry2, obj);
                EntryFactory.c(referenceEntry, referenceEntryB);
                return referenceEntryB;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public final ReferenceEntry d(Segment segment, Object obj, int i, ReferenceEntry referenceEntry) {
                WeakWriteEntry weakWriteEntry = new WeakWriteEntry(segment.m, obj, i, referenceEntry);
                weakWriteEntry.i = Long.MAX_VALUE;
                AnonymousClass1 anonymousClass1 = LocalCache.y;
                NullEntry nullEntry = NullEntry.f;
                weakWriteEntry.j = nullEntry;
                weakWriteEntry.k = nullEntry;
                return weakWriteEntry;
            }
        },
        /* JADX INFO: Fake field, exist only in values array */
        EF7 { // from class: com.google.common.cache.LocalCache.EntryFactory.8
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public final ReferenceEntry b(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj) {
                ReferenceEntry referenceEntryB = super.b(segment, referenceEntry, referenceEntry2, obj);
                EntryFactory.a(referenceEntry, referenceEntryB);
                EntryFactory.c(referenceEntry, referenceEntryB);
                return referenceEntryB;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public final ReferenceEntry d(Segment segment, Object obj, int i, ReferenceEntry referenceEntry) {
                WeakAccessWriteEntry weakAccessWriteEntry = new WeakAccessWriteEntry(segment.m, obj, i, referenceEntry);
                weakAccessWriteEntry.i = Long.MAX_VALUE;
                AnonymousClass1 anonymousClass1 = LocalCache.y;
                NullEntry nullEntry = NullEntry.f;
                weakAccessWriteEntry.j = nullEntry;
                weakAccessWriteEntry.k = nullEntry;
                weakAccessWriteEntry.l = Long.MAX_VALUE;
                weakAccessWriteEntry.m = nullEntry;
                weakAccessWriteEntry.n = nullEntry;
                return weakAccessWriteEntry;
            }
        };

        public static final EntryFactory[] f;

        static {
            f = new EntryFactory[]{entryFactory, entryFactory, entryFactory, entryFactory, entryFactory, entryFactory, entryFactory, entryFactory};
        }

        public static void a(ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
            referenceEntry2.i(referenceEntry.k());
            ReferenceEntry referenceEntryD = referenceEntry.d();
            AnonymousClass1 anonymousClass1 = LocalCache.y;
            referenceEntryD.n(referenceEntry2);
            referenceEntry2.q(referenceEntryD);
            ReferenceEntry referenceEntryM = referenceEntry.m();
            referenceEntry2.n(referenceEntryM);
            referenceEntryM.q(referenceEntry2);
            NullEntry nullEntry = NullEntry.f;
            referenceEntry.n(nullEntry);
            referenceEntry.q(nullEntry);
        }

        public static void c(ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
            referenceEntry2.l(referenceEntry.h());
            ReferenceEntry referenceEntryR = referenceEntry.r();
            AnonymousClass1 anonymousClass1 = LocalCache.y;
            referenceEntryR.o(referenceEntry2);
            referenceEntry2.p(referenceEntryR);
            ReferenceEntry referenceEntryJ = referenceEntry.j();
            referenceEntry2.o(referenceEntryJ);
            referenceEntryJ.p(referenceEntry2);
            NullEntry nullEntry = NullEntry.f;
            referenceEntry.o(nullEntry);
            referenceEntry.p(nullEntry);
        }

        public static EntryFactory valueOf(String str) {
            return (EntryFactory) Enum.valueOf(EntryFactory.class, str);
        }

        public static EntryFactory[] values() {
            return (EntryFactory[]) g.clone();
        }

        public ReferenceEntry b(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj) {
            return d(segment, obj, referenceEntry.c(), referenceEntry2);
        }

        public abstract ReferenceEntry d(Segment segment, Object obj, int i, ReferenceEntry referenceEntry);
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class EntryIterator extends LocalCache<K, V>.HashIterator<Map.Entry<K, V>> {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class EntrySet extends LocalCache<K, V>.AbstractCacheSet<Map.Entry<K, V>> {
        public EntrySet() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            LocalCache localCache;
            Object obj2;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = (localCache = LocalCache.this).get(key)) != null && localCache.k.d(entry.getValue(), obj2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            return new EntryIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && LocalCache.this.remove(key, entry.getValue());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public abstract class HashIterator<T> implements Iterator<T> {
        public int f;
        public int g = -1;
        public Segment h;
        public AtomicReferenceArray i;
        public ReferenceEntry j;
        public WriteThroughEntry k;
        public WriteThroughEntry l;

        public HashIterator() {
            this.f = LocalCache.this.h.length - 1;
            a();
        }

        public final void a() {
            this.k = null;
            if (d() || e()) {
                return;
            }
            while (true) {
                int i = this.f;
                if (i < 0) {
                    return;
                }
                Segment[] segmentArr = LocalCache.this.h;
                this.f = i - 1;
                Segment segment = segmentArr[i];
                this.h = segment;
                if (segment.g != 0) {
                    AtomicReferenceArray atomicReferenceArray = this.h.k;
                    this.i = atomicReferenceArray;
                    this.g = atomicReferenceArray.length() - 1;
                    if (e()) {
                        return;
                    }
                }
            }
        }

        public final boolean b(ReferenceEntry referenceEntry) {
            Object obj;
            Segment segment;
            LocalCache localCache = LocalCache.this;
            try {
                localCache.r.a();
                Object key = referenceEntry.getKey();
                Object obj2 = null;
                if (referenceEntry.getKey() != null && (obj = referenceEntry.b().get()) != null) {
                    obj2 = obj;
                }
                if (obj2 == null) {
                    return false;
                }
                this.k = new WriteThroughEntry(key, obj2);
                return true;
            } finally {
                this.h.k();
            }
        }

        public final WriteThroughEntry c() {
            WriteThroughEntry writeThroughEntry = this.k;
            if (writeThroughEntry == null) {
                y5.n();
                return null;
            }
            this.l = writeThroughEntry;
            a();
            return this.l;
        }

        public final boolean d() {
            ReferenceEntry referenceEntry = this.j;
            if (referenceEntry == null) {
                return false;
            }
            while (true) {
                this.j = referenceEntry.a();
                ReferenceEntry referenceEntry2 = this.j;
                if (referenceEntry2 == null) {
                    return false;
                }
                if (b(referenceEntry2)) {
                    return true;
                }
                referenceEntry = this.j;
            }
        }

        public final boolean e() {
            while (true) {
                int i = this.g;
                if (i < 0) {
                    return false;
                }
                AtomicReferenceArray atomicReferenceArray = this.i;
                this.g = i - 1;
                ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(i);
                this.j = referenceEntry;
                if (referenceEntry != null && (b(referenceEntry) || d())) {
                    return true;
                }
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.k != null;
        }

        @Override // java.util.Iterator
        public Object next() {
            return c();
        }

        @Override // java.util.Iterator
        public final void remove() {
            Preconditions.l(this.l != null);
            LocalCache.this.remove(this.l.f);
            this.l = null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class KeyIterator extends LocalCache<K, V>.HashIterator<K> {
        @Override // com.google.common.cache.LocalCache.HashIterator, java.util.Iterator
        public final Object next() {
            return c().f;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class KeySet extends LocalCache<K, V>.AbstractCacheSet<K> {
        public KeySet() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return LocalCache.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            return new KeyIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            return LocalCache.this.remove(obj) != null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class LoadingSerializationProxy<K, V> extends ManualSerializationProxy<K, V> implements LoadingCache<K, V>, Serializable {
        @Override // com.google.common.base.Function
        public final Object apply(Object obj) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class LocalLoadingCache<K, V> extends LocalManualCache<K, V> implements LoadingCache<K, V> {
        @Override // com.google.common.base.Function
        public final Object apply(Object obj) {
            try {
                return get(obj);
            } catch (ExecutionException e) {
                throw new UncheckedExecutionException(e.getCause());
            }
        }

        @Override // com.google.common.cache.LoadingCache
        public final Object get(Object obj) {
            ReferenceEntry referenceEntryH;
            LocalCache localCache = this.f;
            CacheLoader cacheLoader = localCache.u;
            obj.getClass();
            int iC = localCache.c(obj);
            Segment segmentD = localCache.d(iC);
            segmentD.getClass();
            cacheLoader.getClass();
            try {
                try {
                    if (segmentD.g != 0 && (referenceEntryH = segmentD.h(iC, obj)) != null) {
                        long jA = segmentD.f.r.a();
                        Object objI = segmentD.i(referenceEntryH, jA);
                        if (objI != null) {
                            segmentD.n(referenceEntryH, jA);
                            segmentD.s.e();
                            segmentD.f.getClass();
                            segmentD.k();
                            return objI;
                        }
                        ValueReference valueReferenceB = referenceEntryH.b();
                        if (valueReferenceB.e()) {
                            Object objX = segmentD.x(referenceEntryH, obj, valueReferenceB);
                            segmentD.k();
                            return objX;
                        }
                    }
                    Object objJ = segmentD.j(obj, iC, cacheLoader);
                    segmentD.k();
                    return objJ;
                } catch (ExecutionException e) {
                    Throwable cause = e.getCause();
                    if (cause instanceof Error) {
                        throw new ExecutionError((Error) cause);
                    }
                    if (cause instanceof RuntimeException) {
                        throw new UncheckedExecutionException(cause);
                    }
                    throw e;
                }
            } catch (Throwable th) {
                segmentD.k();
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class LocalManualCache<K, V> implements Cache<K, V>, Serializable {
        public final LocalCache f;

        /* JADX INFO: renamed from: com.google.common.cache.LocalCache$LocalManualCache$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        class AnonymousClass1 extends CacheLoader<Object, Object> {
            @Override // com.google.common.cache.CacheLoader
            public final Object a(Object obj) {
                throw null;
            }
        }

        public LocalManualCache(LocalCache localCache) {
            this.f = localCache;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class ManualSerializationProxy<K, V> extends ForwardingCache<K, V> implements Serializable {
        @Override // com.google.common.cache.ForwardingCache, com.google.common.collect.ForwardingObject
        public final /* bridge */ /* synthetic */ Object V1() {
            return null;
        }

        @Override // com.google.common.cache.ForwardingCache
        /* JADX INFO: renamed from: W1 */
        public final Cache V1() {
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Segment<K, V> extends ReentrantLock {
        public final LocalCache f;
        public volatile int g;
        public long h;
        public int i;
        public int j;
        public volatile AtomicReferenceArray k;
        public final long l;
        public final ReferenceQueue m;
        public final ReferenceQueue n;
        public final AbstractQueue o;
        public final AtomicInteger p = new AtomicInteger();
        public final AbstractQueue q;
        public final AbstractQueue r;
        public final AbstractCache.StatsCounter s;

        public Segment(LocalCache localCache, int i, long j, AbstractCache.StatsCounter statsCounter) {
            this.f = localCache;
            this.l = j;
            statsCounter.getClass();
            this.s = statsCounter;
            AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(i);
            int length = (atomicReferenceArray.length() * 3) / 4;
            this.j = length;
            if (localCache.o == CacheBuilder.OneWeigher.f && length == j) {
                this.j = length + 1;
            }
            this.k = atomicReferenceArray;
            Strength strength = localCache.l;
            Strength.AnonymousClass1 anonymousClass1 = Strength.f;
            this.m = strength != anonymousClass1 ? new ReferenceQueue() : null;
            this.n = localCache.m != anonymousClass1 ? new ReferenceQueue() : null;
            this.o = (AbstractQueue) (localCache.b() ? new ConcurrentLinkedQueue() : LocalCache.z);
            Collection collection = LocalCache.z;
            this.q = (AbstractQueue) collection;
            this.r = (AbstractQueue) (localCache.b() ? new AccessQueue() : collection);
        }

        public final ReferenceEntry a(ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
            Object key = referenceEntry.getKey();
            if (key == null) {
                return null;
            }
            ValueReference valueReferenceB = referenceEntry.b();
            Object obj = valueReferenceB.get();
            if (obj == null && valueReferenceB.a()) {
                return null;
            }
            ReferenceEntry referenceEntryB = this.f.s.b(this, referenceEntry, referenceEntry2, key);
            referenceEntryB.e(valueReferenceB.g(this.n, obj, referenceEntryB));
            return referenceEntryB;
        }

        public final void b() {
            while (true) {
                ReferenceEntry referenceEntry = (ReferenceEntry) this.o.poll();
                if (referenceEntry == null) {
                    return;
                }
                AbstractQueue abstractQueue = this.r;
                if (abstractQueue.contains(referenceEntry)) {
                    abstractQueue.add(referenceEntry);
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:44:0x00fc A[EDGE_INSN: B:44:0x00fc->B:55:0x011d BREAK  A[LOOP:3: B:32:0x00bd->B:51:0x0111]] */
        public final void c() throws Throwable {
            Segment segment;
            Segment segment2;
            RemovalCause removalCause = RemovalCause.h;
            Strength strength = this.f.l;
            Strength.AnonymousClass1 anonymousClass1 = Strength.f;
            int i = 0;
            if (strength != anonymousClass1) {
                int i2 = 0;
                do {
                    Object objPoll = this.m.poll();
                    if (objPoll == null) {
                        break;
                    }
                    ReferenceEntry referenceEntry = (ReferenceEntry) objPoll;
                    LocalCache localCache = this.f;
                    localCache.getClass();
                    int iC = referenceEntry.c();
                    Segment segmentD = localCache.d(iC);
                    segmentD.lock();
                    try {
                        AtomicReferenceArray atomicReferenceArray = segmentD.k;
                        int length = iC & (atomicReferenceArray.length() - 1);
                        ReferenceEntry referenceEntryA = (ReferenceEntry) atomicReferenceArray.get(length);
                        segment2 = segmentD;
                        while (referenceEntryA != null) {
                            if (referenceEntryA == referenceEntry) {
                                try {
                                    segment2.i++;
                                    ReferenceEntry referenceEntryR = segment2.r(referenceEntryA, referenceEntryA, referenceEntryA.getKey(), referenceEntryA.b().get(), referenceEntryA.b(), removalCause);
                                    int i3 = segment2.g - 1;
                                    atomicReferenceArray.set(length, referenceEntryR);
                                    segment2.g = i3;
                                    break;
                                } catch (Throwable th) {
                                    th = th;
                                    Throwable th2 = th;
                                    segment2.unlock();
                                    segment2.t();
                                    throw th2;
                                }
                            }
                            referenceEntryA = referenceEntryA.a();
                        }
                        segment2.unlock();
                        segment2.t();
                        i2++;
                    } catch (Throwable th3) {
                        th = th3;
                        segment2 = segmentD;
                    }
                } while (i2 != 16);
            }
            if (this.f.m != anonymousClass1) {
                do {
                    Object objPoll2 = this.n.poll();
                    if (objPoll2 == null) {
                        return;
                    }
                    ValueReference valueReference = (ValueReference) objPoll2;
                    LocalCache localCache2 = this.f;
                    localCache2.getClass();
                    ReferenceEntry referenceEntryC = valueReference.c();
                    int iC2 = referenceEntryC.c();
                    Segment segmentD2 = localCache2.d(iC2);
                    Object key = referenceEntryC.getKey();
                    segmentD2.lock();
                    try {
                        AtomicReferenceArray atomicReferenceArray2 = segmentD2.k;
                        int length2 = iC2 & (atomicReferenceArray2.length() - 1);
                        ReferenceEntry referenceEntry2 = (ReferenceEntry) atomicReferenceArray2.get(length2);
                        int i4 = iC2;
                        segment = segmentD2;
                        ReferenceEntry referenceEntryA2 = referenceEntry2;
                        while (true) {
                            if (referenceEntryA2 == null) {
                                segment.unlock();
                                if (!segment.isHeldByCurrentThread()) {
                                    segment.t();
                                    break;
                                }
                                break;
                            }
                            int i5 = i4;
                            try {
                                Object key2 = referenceEntryA2.getKey();
                                if (referenceEntryA2.c() == i5 && key2 != null && segment.f.j.d(key, key2)) {
                                    if (referenceEntryA2.b() != valueReference) {
                                        segment.unlock();
                                        if (!segment.isHeldByCurrentThread()) {
                                            segment.t();
                                            break;
                                        }
                                        break;
                                    }
                                    segment.i++;
                                    ReferenceEntry referenceEntryR2 = segment.r(referenceEntry2, referenceEntryA2, key2, valueReference.get(), valueReference, removalCause);
                                    int i6 = segment.g - 1;
                                    atomicReferenceArray2.set(length2, referenceEntryR2);
                                    segment.g = i6;
                                    segment.unlock();
                                    if (!segment.isHeldByCurrentThread()) {
                                        segment.t();
                                        break;
                                    }
                                    break;
                                }
                                referenceEntryA2 = referenceEntryA2.a();
                                i4 = i5;
                            } catch (Throwable th4) {
                                th = th4;
                                Throwable th5 = th;
                                segment.unlock();
                                if (segment.isHeldByCurrentThread()) {
                                    throw th5;
                                }
                                segment.t();
                                throw th5;
                            }
                        }
                        i++;
                    } catch (Throwable th6) {
                        th = th6;
                        segment = segmentD2;
                    }
                } while (i != 16);
            }
        }

        public final void d(Object obj, Object obj2, int i, RemovalCause removalCause) {
            this.h -= (long) i;
            if (removalCause.a()) {
                this.s.a();
            }
            LocalCache localCache = this.f;
            if (localCache.p != LocalCache.z) {
                new RemovalNotification(obj, obj2);
                localCache.p.getClass();
            }
        }

        public final void e(ReferenceEntry referenceEntry) {
            ReferenceEntry referenceEntry2;
            if (this.f.b()) {
                b();
                long jB = referenceEntry.b().b();
                long j = this.l;
                RemovalCause removalCause = RemovalCause.i;
                if (jB > j && !p(referenceEntry, referenceEntry.c(), removalCause)) {
                    h9.q();
                    return;
                }
                while (this.h > j) {
                    Iterator it = this.r.iterator();
                    do {
                        if (!it.hasNext()) {
                            h9.q();
                            return;
                        }
                        referenceEntry2 = (ReferenceEntry) it.next();
                    } while (referenceEntry2.b().b() <= 0);
                    if (!p(referenceEntry2, referenceEntry2.c(), removalCause)) {
                        h9.q();
                        return;
                    }
                }
            }
        }

        public final void f() {
            AtomicReferenceArray atomicReferenceArray = this.k;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i = this.g;
            AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(length << 1);
            this.j = (atomicReferenceArray2.length() * 3) / 4;
            int length2 = atomicReferenceArray2.length() - 1;
            for (int i2 = 0; i2 < length; i2++) {
                ReferenceEntry referenceEntryA = (ReferenceEntry) atomicReferenceArray.get(i2);
                if (referenceEntryA != null) {
                    ReferenceEntry referenceEntryA2 = referenceEntryA.a();
                    int iC = referenceEntryA.c() & length2;
                    if (referenceEntryA2 == null) {
                        atomicReferenceArray2.set(iC, referenceEntryA);
                    } else {
                        ReferenceEntry referenceEntry = referenceEntryA;
                        while (referenceEntryA2 != null) {
                            int iC2 = referenceEntryA2.c() & length2;
                            if (iC2 != iC) {
                                referenceEntry = referenceEntryA2;
                                iC = iC2;
                            }
                            referenceEntryA2 = referenceEntryA2.a();
                        }
                        atomicReferenceArray2.set(iC, referenceEntry);
                        while (referenceEntryA != referenceEntry) {
                            int iC3 = referenceEntryA.c() & length2;
                            ReferenceEntry referenceEntryA3 = a(referenceEntryA, (ReferenceEntry) atomicReferenceArray2.get(iC3));
                            if (referenceEntryA3 != null) {
                                atomicReferenceArray2.set(iC3, referenceEntryA3);
                            } else {
                                o(referenceEntryA);
                                i--;
                            }
                            referenceEntryA = referenceEntryA.a();
                        }
                    }
                }
            }
            this.k = atomicReferenceArray2;
            this.g = i;
        }

        public final Object g(Object obj, int i, LoadingValueReference loadingValueReference, ListenableFuture listenableFuture) throws Throwable {
            Object objA;
            AbstractCache.StatsCounter statsCounter = this.s;
            try {
                objA = Uninterruptibles.a(listenableFuture);
                try {
                    if (objA != null) {
                        statsCounter.d(loadingValueReference.h.a());
                        v(obj, i, loadingValueReference, objA);
                        return objA;
                    }
                    throw new CacheLoader.InvalidCacheLoadException("CacheLoader returned null for key " + obj + ".");
                } catch (Throwable th) {
                    th = th;
                    if (objA == null) {
                        statsCounter.c(loadingValueReference.h.a());
                        lock();
                        try {
                            AtomicReferenceArray atomicReferenceArray = this.k;
                            int length = (atomicReferenceArray.length() - 1) & i;
                            ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(length);
                            for (ReferenceEntry referenceEntryA = referenceEntry; referenceEntryA != null; referenceEntryA = referenceEntryA.a()) {
                                Object key = referenceEntryA.getKey();
                                if (referenceEntryA.c() == i && key != null && this.f.j.d(obj, key)) {
                                    if (referenceEntryA.b() != loadingValueReference) {
                                        break;
                                    }
                                    if (!loadingValueReference.f.a()) {
                                        atomicReferenceArray.set(length, q(referenceEntry, referenceEntryA));
                                        break;
                                    }
                                    referenceEntryA.e(loadingValueReference.f);
                                    break;
                                }
                            }
                        } finally {
                            unlock();
                            t();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                objA = null;
            }
        }

        public final ReferenceEntry h(int i, Object obj) {
            AtomicReferenceArray atomicReferenceArray = this.k;
            for (ReferenceEntry referenceEntryA = (ReferenceEntry) atomicReferenceArray.get((atomicReferenceArray.length() - 1) & i); referenceEntryA != null; referenceEntryA = referenceEntryA.a()) {
                if (referenceEntryA.c() == i) {
                    Object key = referenceEntryA.getKey();
                    if (key == null) {
                        w();
                    } else if (this.f.j.d(obj, key)) {
                        return referenceEntryA;
                    }
                }
            }
            return null;
        }

        public final Object i(ReferenceEntry referenceEntry, long j) {
            if (referenceEntry.getKey() == null) {
                w();
                return null;
            }
            Object obj = referenceEntry.b().get();
            if (obj == null) {
                w();
                return null;
            }
            this.f.getClass();
            return obj;
        }

        public final Object j(Object obj, int i, CacheLoader cacheLoader) {
            LoadingValueReference loadingValueReference;
            ValueReference valueReferenceB;
            Object objG;
            lock();
            try {
                long jA = this.f.r.a();
                s(jA);
                boolean z = true;
                int i2 = this.g - 1;
                AtomicReferenceArray atomicReferenceArray = this.k;
                int length = (atomicReferenceArray.length() - 1) & i;
                ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(length);
                ReferenceEntry referenceEntryD = referenceEntry;
                while (true) {
                    loadingValueReference = null;
                    if (referenceEntryD == null) {
                        valueReferenceB = null;
                        break;
                    }
                    Object key = referenceEntryD.getKey();
                    if (referenceEntryD.c() == i && key != null && this.f.j.d(obj, key)) {
                        valueReferenceB = referenceEntryD.b();
                        if (valueReferenceB.e()) {
                            z = false;
                            break;
                        }
                        Object obj2 = valueReferenceB.get();
                        if (obj2 == null) {
                            d(key, obj2, valueReferenceB.b(), RemovalCause.h);
                            this.q.remove(referenceEntryD);
                            this.r.remove(referenceEntryD);
                            this.g = i2;
                            break;
                        }
                        this.f.getClass();
                        m(referenceEntryD, jA);
                        this.s.e();
                        unlock();
                        t();
                        return obj2;
                    }
                    referenceEntryD = referenceEntryD.a();
                }
                if (z) {
                    loadingValueReference = new LoadingValueReference();
                    if (referenceEntryD == null) {
                        EntryFactory entryFactory = this.f.s;
                        obj.getClass();
                        referenceEntryD = entryFactory.d(this, obj, i, referenceEntry);
                        referenceEntryD.e(loadingValueReference);
                        atomicReferenceArray.set(length, referenceEntryD);
                    } else {
                        referenceEntryD.e(loadingValueReference);
                    }
                }
                unlock();
                t();
                if (!z) {
                    return x(referenceEntryD, obj, valueReferenceB);
                }
                try {
                    synchronized (referenceEntryD) {
                        objG = g(obj, i, loadingValueReference, loadingValueReference.h(obj, cacheLoader));
                    }
                    this.s.b();
                    return objG;
                } catch (Throwable th) {
                    this.s.b();
                    throw th;
                }
            } catch (Throwable th2) {
                unlock();
                t();
                throw th2;
            }
        }

        public final void k() {
            if ((this.p.incrementAndGet() & 63) == 0) {
                s(this.f.r.a());
                t();
            }
        }

        public final Object l(int i, Object obj, Object obj2, boolean z) {
            int i2;
            lock();
            try {
                long jA = this.f.r.a();
                s(jA);
                if (this.g + 1 > this.j) {
                    f();
                }
                AtomicReferenceArray atomicReferenceArray = this.k;
                int length = (atomicReferenceArray.length() - 1) & i;
                ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(length);
                for (ReferenceEntry referenceEntryA = referenceEntry; referenceEntryA != null; referenceEntryA = referenceEntryA.a()) {
                    Object key = referenceEntryA.getKey();
                    if (referenceEntryA.c() == i && key != null && this.f.j.d(obj, key)) {
                        ValueReference valueReferenceB = referenceEntryA.b();
                        Object obj3 = valueReferenceB.get();
                        if (obj3 != null) {
                            if (z) {
                                m(referenceEntryA, jA);
                            } else {
                                this.i++;
                                d(obj, obj3, valueReferenceB.b(), RemovalCause.g);
                                u(referenceEntryA, obj2, jA);
                                e(referenceEntryA);
                            }
                            return obj3;
                        }
                        this.i++;
                        if (valueReferenceB.a()) {
                            d(obj, obj3, valueReferenceB.b(), RemovalCause.h);
                            u(referenceEntryA, obj2, jA);
                            i2 = this.g;
                        } else {
                            u(referenceEntryA, obj2, jA);
                            i2 = this.g + 1;
                        }
                        this.g = i2;
                        e(referenceEntryA);
                        return null;
                    }
                }
                this.i++;
                ReferenceEntry referenceEntryD = this.f.s.d(this, obj, i, referenceEntry);
                u(referenceEntryD, obj2, jA);
                atomicReferenceArray.set(length, referenceEntryD);
                this.g++;
                e(referenceEntryD);
                return null;
            } finally {
                unlock();
                t();
            }
        }

        public final void m(ReferenceEntry referenceEntry, long j) {
            this.f.getClass();
            this.r.add(referenceEntry);
        }

        public final void n(ReferenceEntry referenceEntry, long j) {
            this.f.getClass();
            this.o.add(referenceEntry);
        }

        public final void o(ReferenceEntry referenceEntry) {
            Object key = referenceEntry.getKey();
            referenceEntry.c();
            d(key, referenceEntry.b().get(), referenceEntry.b().b(), RemovalCause.h);
            this.q.remove(referenceEntry);
            this.r.remove(referenceEntry);
        }

        public final boolean p(ReferenceEntry referenceEntry, int i, RemovalCause removalCause) {
            AtomicReferenceArray atomicReferenceArray = this.k;
            int length = i & (atomicReferenceArray.length() - 1);
            ReferenceEntry referenceEntry2 = (ReferenceEntry) atomicReferenceArray.get(length);
            for (ReferenceEntry referenceEntryA = referenceEntry2; referenceEntryA != null; referenceEntryA = referenceEntryA.a()) {
                if (referenceEntryA == referenceEntry) {
                    this.i++;
                    ReferenceEntry referenceEntryR = r(referenceEntry2, referenceEntryA, referenceEntryA.getKey(), referenceEntryA.b().get(), referenceEntryA.b(), removalCause);
                    int i2 = this.g - 1;
                    atomicReferenceArray.set(length, referenceEntryR);
                    this.g = i2;
                    return true;
                }
            }
            return false;
        }

        public final ReferenceEntry q(ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
            int i = this.g;
            ReferenceEntry referenceEntryA = referenceEntry2.a();
            while (referenceEntry != referenceEntry2) {
                ReferenceEntry referenceEntryA2 = a(referenceEntry, referenceEntryA);
                if (referenceEntryA2 != null) {
                    referenceEntryA = referenceEntryA2;
                } else {
                    o(referenceEntry);
                    i--;
                }
                referenceEntry = referenceEntry.a();
            }
            this.g = i;
            return referenceEntryA;
        }

        public final ReferenceEntry r(ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj, Object obj2, ValueReference valueReference, RemovalCause removalCause) {
            d(obj, obj2, valueReference.b(), removalCause);
            this.q.remove(referenceEntry2);
            this.r.remove(referenceEntry2);
            if (!valueReference.e()) {
                return q(referenceEntry, referenceEntry2);
            }
            valueReference.d(null);
            return referenceEntry;
        }

        public final void s(long j) {
            if (tryLock()) {
                try {
                    c();
                    LocalCache localCache = this.f;
                    b();
                    if (((ReferenceEntry) this.q.peek()) != null) {
                        localCache.getClass();
                    }
                    if (((ReferenceEntry) this.r.peek()) != null) {
                        localCache.getClass();
                    }
                    this.p.set(0);
                } finally {
                    unlock();
                }
            }
        }

        public final void t() {
            if (isHeldByCurrentThread()) {
                return;
            }
            ((AnonymousClass2) this.f.p).getClass();
        }

        public final void u(ReferenceEntry referenceEntry, Object obj, long j) {
            ValueReference valueReferenceB = referenceEntry.b();
            LocalCache localCache = this.f;
            ((CacheBuilder.OneWeigher) localCache.o).getClass();
            localCache.m.getClass();
            referenceEntry.e(new StrongValueReference(obj));
            b();
            this.h++;
            this.r.add(referenceEntry);
            this.q.add(referenceEntry);
            valueReferenceB.d(obj);
        }

        public final void v(Object obj, int i, LoadingValueReference loadingValueReference, Object obj2) {
            RemovalCause removalCause = RemovalCause.g;
            lock();
            try {
                long jA = this.f.r.a();
                s(jA);
                int i2 = this.g + 1;
                if (i2 > this.j) {
                    f();
                    i2 = this.g + 1;
                }
                AtomicReferenceArray atomicReferenceArray = this.k;
                int length = (atomicReferenceArray.length() - 1) & i;
                ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(length);
                for (ReferenceEntry referenceEntryA = referenceEntry; referenceEntryA != null; referenceEntryA = referenceEntryA.a()) {
                    Object key = referenceEntryA.getKey();
                    if (referenceEntryA.c() == i && key != null && this.f.j.d(obj, key)) {
                        ValueReference valueReferenceB = referenceEntryA.b();
                        Object obj3 = valueReferenceB.get();
                        if (loadingValueReference == valueReferenceB || (obj3 == null && valueReferenceB != LocalCache.y)) {
                            this.i++;
                            if (loadingValueReference.f.a()) {
                                if (obj3 == null) {
                                    removalCause = RemovalCause.h;
                                }
                                d(obj, obj3, loadingValueReference.f.b(), removalCause);
                                i2--;
                            }
                            u(referenceEntryA, obj2, jA);
                            this.g = i2;
                            e(referenceEntryA);
                        } else {
                            d(obj, obj2, 0, removalCause);
                        }
                    }
                }
                this.i++;
                EntryFactory entryFactory = this.f.s;
                obj.getClass();
                ReferenceEntry referenceEntryD = entryFactory.d(this, obj, i, referenceEntry);
                u(referenceEntryD, obj2, jA);
                atomicReferenceArray.set(length, referenceEntryD);
                this.g = i2;
                e(referenceEntryD);
            } finally {
                unlock();
                t();
            }
        }

        public final void w() {
            if (tryLock()) {
                try {
                    c();
                } finally {
                    unlock();
                }
            }
        }

        public final Object x(ReferenceEntry referenceEntry, Object obj, ValueReference valueReference) {
            AbstractCache.StatsCounter statsCounter = this.s;
            if (!valueReference.e()) {
                h9.q();
                return null;
            }
            Preconditions.m(!Thread.holdsLock(referenceEntry), "Recursive load of: %s", obj);
            try {
                Object objF = valueReference.f();
                if (objF != null) {
                    n(referenceEntry, this.f.r.a());
                    statsCounter.b();
                    return objF;
                }
                throw new CacheLoader.InvalidCacheLoadException("CacheLoader returned null for key " + obj + ".");
            } catch (Throwable th) {
                statsCounter.b();
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public enum Strength {
        f { // from class: com.google.common.cache.LocalCache.Strength.1
            @Override // com.google.common.cache.LocalCache.Strength
            public final Equivalence a() {
                return Equivalence.c();
            }
        },
        /* JADX INFO: Fake field, exist only in values array */
        EF1 { // from class: com.google.common.cache.LocalCache.Strength.2
            @Override // com.google.common.cache.LocalCache.Strength
            public final Equivalence a() {
                return Equivalence.e();
            }
        },
        g { // from class: com.google.common.cache.LocalCache.Strength.3
            @Override // com.google.common.cache.LocalCache.Strength
            public final Equivalence a() {
                return Equivalence.e();
            }
        };

        public abstract Equivalence a();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class StrongAccessEntry<K, V> extends StrongEntry<K, V> {
        public volatile long j;
        public ReferenceEntry k;
        public ReferenceEntry l;

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public final ReferenceEntry d() {
            return this.l;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public final void i(long j) {
            this.j = j;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public final long k() {
            return this.j;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public final ReferenceEntry m() {
            return this.k;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public final void n(ReferenceEntry referenceEntry) {
            this.k = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public final void q(ReferenceEntry referenceEntry) {
            this.l = referenceEntry;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class StrongAccessWriteEntry<K, V> extends StrongEntry<K, V> {
        public volatile long j;
        public ReferenceEntry k;
        public ReferenceEntry l;
        public volatile long m;
        public ReferenceEntry n;
        public ReferenceEntry o;

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public final ReferenceEntry d() {
            return this.l;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public final long h() {
            return this.m;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public final void i(long j) {
            this.j = j;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public final ReferenceEntry j() {
            return this.n;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public final long k() {
            return this.j;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public final void l(long j) {
            this.m = j;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public final ReferenceEntry m() {
            return this.k;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public final void n(ReferenceEntry referenceEntry) {
            this.k = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public final void o(ReferenceEntry referenceEntry) {
            this.n = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public final void p(ReferenceEntry referenceEntry) {
            this.o = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public final void q(ReferenceEntry referenceEntry) {
            this.l = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public final ReferenceEntry r() {
            return this.o;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class StrongEntry<K, V> extends AbstractReferenceEntry<K, V> {
        public final Object f;
        public final int g;
        public final ReferenceEntry h;
        public volatile ValueReference i = LocalCache.y;

        public StrongEntry(Object obj, int i, ReferenceEntry referenceEntry) {
            this.f = obj;
            this.g = i;
            this.h = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public final ReferenceEntry a() {
            return this.h;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public final ValueReference b() {
            return this.i;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public final int c() {
            return this.g;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public final void e(ValueReference valueReference) {
            this.i = valueReference;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public final Object getKey() {
            return this.f;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class StrongWriteEntry<K, V> extends StrongEntry<K, V> {
        public volatile long j;
        public ReferenceEntry k;
        public ReferenceEntry l;

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public final long h() {
            return this.j;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public final ReferenceEntry j() {
            return this.k;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public final void l(long j) {
            this.j = j;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public final void o(ReferenceEntry referenceEntry) {
            this.k = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public final void p(ReferenceEntry referenceEntry) {
            this.l = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public final ReferenceEntry r() {
            return this.l;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class ValueIterator extends LocalCache<K, V>.HashIterator<V> {
        @Override // com.google.common.cache.LocalCache.HashIterator, java.util.Iterator
        public final Object next() {
            return c().g;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface ValueReference<K, V> {
        boolean a();

        int b();

        ReferenceEntry c();

        void d(Object obj);

        boolean e();

        Object f();

        ValueReference g(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry);

        Object get();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class WeakAccessEntry<K, V> extends WeakEntry<K, V> {
        public volatile long i;
        public ReferenceEntry j;
        public ReferenceEntry k;

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public final ReferenceEntry d() {
            return this.k;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public final void i(long j) {
            this.i = j;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public final long k() {
            return this.i;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public final ReferenceEntry m() {
            return this.j;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public final void n(ReferenceEntry referenceEntry) {
            this.j = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public final void q(ReferenceEntry referenceEntry) {
            this.k = referenceEntry;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class WeakAccessWriteEntry<K, V> extends WeakEntry<K, V> {
        public volatile long i;
        public ReferenceEntry j;
        public ReferenceEntry k;
        public volatile long l;
        public ReferenceEntry m;
        public ReferenceEntry n;

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public final ReferenceEntry d() {
            return this.k;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public final long h() {
            return this.l;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public final void i(long j) {
            this.i = j;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public final ReferenceEntry j() {
            return this.m;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public final long k() {
            return this.i;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public final void l(long j) {
            this.l = j;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public final ReferenceEntry m() {
            return this.j;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public final void n(ReferenceEntry referenceEntry) {
            this.j = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public final void o(ReferenceEntry referenceEntry) {
            this.m = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public final void p(ReferenceEntry referenceEntry) {
            this.n = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public final void q(ReferenceEntry referenceEntry) {
            this.k = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public final ReferenceEntry r() {
            return this.n;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class WeakEntry<K, V> extends WeakReference<K> implements ReferenceEntry<K, V> {
        public final int f;
        public final ReferenceEntry g;
        public volatile ValueReference h;

        public WeakEntry(ReferenceQueue referenceQueue, Object obj, int i, ReferenceEntry referenceEntry) {
            super(obj, referenceQueue);
            this.h = LocalCache.y;
            this.f = i;
            this.g = referenceEntry;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public final ReferenceEntry a() {
            return this.g;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public final ValueReference b() {
            return this.h;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public final int c() {
            return this.f;
        }

        public ReferenceEntry d() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public final void e(ValueReference valueReference) {
            this.h = valueReference;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public final Object getKey() {
            return get();
        }

        public long h() {
            throw new UnsupportedOperationException();
        }

        public void i(long j) {
            throw new UnsupportedOperationException();
        }

        public ReferenceEntry j() {
            throw new UnsupportedOperationException();
        }

        public long k() {
            throw new UnsupportedOperationException();
        }

        public void l(long j) {
            throw new UnsupportedOperationException();
        }

        public ReferenceEntry m() {
            throw new UnsupportedOperationException();
        }

        public void n(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        public void o(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        public void p(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        public void q(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        public ReferenceEntry r() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class WeakWriteEntry<K, V> extends WeakEntry<K, V> {
        public volatile long i;
        public ReferenceEntry j;
        public ReferenceEntry k;

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public final long h() {
            return this.i;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public final ReferenceEntry j() {
            return this.j;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public final void l(long j) {
            this.i = j;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public final void o(ReferenceEntry referenceEntry) {
            this.j = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public final void p(ReferenceEntry referenceEntry) {
            this.k = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public final ReferenceEntry r() {
            return this.k;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class WeightedSoftValueReference<K, V> extends SoftValueReference<K, V> {
        @Override // com.google.common.cache.LocalCache.SoftValueReference, com.google.common.cache.LocalCache.ValueReference
        public final int b() {
            return 0;
        }

        @Override // com.google.common.cache.LocalCache.SoftValueReference, com.google.common.cache.LocalCache.ValueReference
        public final ValueReference g(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            return new WeightedSoftValueReference(referenceQueue, obj, referenceEntry);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class WeightedStrongValueReference<K, V> extends StrongValueReference<K, V> {
        @Override // com.google.common.cache.LocalCache.StrongValueReference, com.google.common.cache.LocalCache.ValueReference
        public final int b() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class WeightedWeakValueReference<K, V> extends WeakValueReference<K, V> {
        @Override // com.google.common.cache.LocalCache.WeakValueReference, com.google.common.cache.LocalCache.ValueReference
        public final int b() {
            return 0;
        }

        @Override // com.google.common.cache.LocalCache.WeakValueReference, com.google.common.cache.LocalCache.ValueReference
        public final ValueReference g(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            return new WeightedWeakValueReference(referenceQueue, obj, referenceEntry);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class WriteThroughEntry implements Map.Entry<K, V> {
        public final Object f;
        public Object g;

        public WriteThroughEntry(Object obj, Object obj2) {
            this.f = obj;
            this.g = obj2;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f.equals(entry.getKey()) && this.g.equals(entry.getValue());
        }

        @Override // java.util.Map.Entry
        public final Object getKey() {
            return this.f;
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            return this.g;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            return this.g.hashCode() ^ this.f.hashCode();
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            Object objPut = LocalCache.this.put(this.f, obj);
            this.g = obj;
            return objPut;
        }

        public final String toString() {
            return this.f + "=" + this.g;
        }
    }

    static {
        Logger.getLogger(LocalCache.class.getName());
        y = new AnonymousClass1();
        z = new AbstractQueue<Object>() { // from class: com.google.common.cache.LocalCache.2
            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
            public final Iterator iterator() {
                return ImmutableSet.r().iterator();
            }

            @Override // java.util.Queue
            public final boolean offer(Object obj) {
                return true;
            }

            @Override // java.util.Queue
            public final Object peek() {
                return null;
            }

            @Override // java.util.Queue
            public final Object poll() {
                return null;
            }

            @Override // java.util.AbstractCollection, java.util.Collection
            public final int size() {
                return 0;
            }
        };
    }

    public LocalCache(CacheBuilder cacheBuilder, CacheLoader cacheLoader) {
        Supplier supplier = cacheBuilder.b;
        this.i = Math.min(4, 65536);
        Strength.AnonymousClass3 anonymousClass3 = cacheBuilder.a;
        Strength.AnonymousClass1 anonymousClass1 = Strength.f;
        Strength strength = (Strength) MoreObjects.a(anonymousClass3, anonymousClass1);
        this.l = strength;
        this.m = anonymousClass1;
        this.j = ((Strength) MoreObjects.a(cacheBuilder.a, anonymousClass1)).a();
        this.k = Equivalence.c();
        this.n = -1L;
        this.o = CacheBuilder.OneWeigher.f;
        this.q = CacheBuilder.NullListener.f;
        this.p = z;
        this.r = CacheBuilder.d;
        int i = 0;
        this.s = EntryFactory.f[(b() ? 1 : 0) | (strength != Strength.g ? 0 : 4)];
        this.t = (AbstractCache.StatsCounter) supplier.get();
        this.u = cacheLoader;
        int iMin = Math.min(16, 1073741824);
        iMin = b() ? (int) Math.min(iMin, -1L) : iMin;
        int i2 = 1;
        int i3 = 1;
        int i4 = 0;
        while (i3 < this.i && (!b() || i3 * 20 <= this.n)) {
            i4++;
            i3 <<= 1;
        }
        this.g = 32 - i4;
        this.f = i3 - 1;
        this.h = new Segment[i3];
        int i5 = iMin / i3;
        while (i2 < (i5 * i3 < iMin ? i5 + 1 : i5)) {
            i2 <<= 1;
        }
        if (b()) {
            long j = this.n;
            long j2 = i3;
            long j3 = (j / j2) + 1;
            long j4 = j % j2;
            while (true) {
                Segment[] segmentArr = this.h;
                if (i >= segmentArr.length) {
                    return;
                }
                if (i == j4) {
                    j3--;
                }
                long j5 = j3;
                segmentArr[i] = new Segment(this, i2, j5, (AbstractCache.StatsCounter) supplier.get());
                i++;
                j3 = j5;
            }
        } else {
            while (true) {
                Segment[] segmentArr2 = this.h;
                if (i >= segmentArr2.length) {
                    return;
                }
                segmentArr2[i] = new Segment(this, i2, -1L, (AbstractCache.StatsCounter) supplier.get());
                i++;
            }
        }
    }

    public static ArrayList a(AbstractCollection abstractCollection) {
        ArrayList arrayList = new ArrayList(abstractCollection.size());
        Iterators.a(arrayList, abstractCollection.iterator());
        return arrayList;
    }

    public final boolean b() {
        return this.n >= 0;
    }

    public final int c(Object obj) {
        int iB;
        Equivalence equivalence = this.j;
        if (obj == null) {
            equivalence.getClass();
            iB = 0;
        } else {
            iB = equivalence.b(obj);
        }
        int i = iB + ((iB << 15) ^ (-12931));
        int i2 = i ^ (i >>> 10);
        int i3 = i2 + (i2 << 3);
        int i4 = i3 ^ (i3 >>> 6);
        int i5 = (i4 << 2) + (i4 << 14) + i4;
        return (i5 >>> 16) ^ i5;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        Strength.AnonymousClass1 anonymousClass1 = Strength.f;
        for (Segment segment : this.h) {
            if (segment.g != 0) {
                segment.lock();
                try {
                    segment.s(segment.f.r.a());
                    AtomicReferenceArray atomicReferenceArray = segment.k;
                    for (int i = 0; i < atomicReferenceArray.length(); i++) {
                        for (ReferenceEntry referenceEntryA = (ReferenceEntry) atomicReferenceArray.get(i); referenceEntryA != null; referenceEntryA = referenceEntryA.a()) {
                            if (referenceEntryA.b().a()) {
                                Object key = referenceEntryA.getKey();
                                Object obj = referenceEntryA.b().get();
                                RemovalCause removalCause = (key == null || obj == null) ? RemovalCause.h : RemovalCause.f;
                                referenceEntryA.c();
                                segment.d(key, obj, referenceEntryA.b().b(), removalCause);
                            }
                        }
                    }
                    for (int i2 = 0; i2 < atomicReferenceArray.length(); i2++) {
                        atomicReferenceArray.set(i2, null);
                    }
                    LocalCache localCache = segment.f;
                    if (localCache.l != anonymousClass1) {
                        while (segment.m.poll() != null) {
                        }
                    }
                    if (localCache.m != anonymousClass1) {
                        while (segment.n.poll() != null) {
                        }
                    }
                    segment.q.clear();
                    segment.r.clear();
                    segment.p.set(0);
                    segment.i++;
                    segment.g = 0;
                    segment.unlock();
                    segment.t();
                } catch (Throwable th) {
                    segment.unlock();
                    segment.t();
                    throw th;
                }
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int iC = c(obj);
        Segment segmentD = d(iC);
        segmentD.getClass();
        try {
            if (segmentD.g == 0) {
                return false;
            }
            segmentD.f.r.a();
            ReferenceEntry referenceEntryH = segmentD.h(iC, obj);
            if (referenceEntryH == null) {
                referenceEntryH = null;
            } else {
                segmentD.f.getClass();
            }
            if (referenceEntryH == null) {
                return false;
            }
            return referenceEntryH.b().get() != null;
        } finally {
            segmentD.k();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        int i = 0;
        if (obj == null) {
            return false;
        }
        long jA = this.r.a();
        Segment[] segmentArr = this.h;
        long j = -1;
        int i2 = 0;
        while (i2 < 3) {
            int length = segmentArr.length;
            long j2 = 0;
            int i3 = i == true ? 1 : 0;
            while (i3 < length) {
                Segment segment = segmentArr[i3];
                int i4 = segment.g;
                AtomicReferenceArray atomicReferenceArray = segment.k;
                int i5 = i;
                while (i5 < atomicReferenceArray.length()) {
                    ReferenceEntry referenceEntryA = (ReferenceEntry) atomicReferenceArray.get(i5);
                    while (referenceEntryA != null) {
                        Segment[] segmentArr2 = segmentArr;
                        Object objI = segment.i(referenceEntryA, jA);
                        ReferenceEntry referenceEntry = referenceEntryA;
                        if (objI != null && this.k.d(obj, objI)) {
                            return true;
                        }
                        referenceEntryA = referenceEntry.a();
                        segmentArr = segmentArr2;
                    }
                    i5++;
                }
                j2 += (long) segment.i;
                i3++;
                i = i5;
            }
            boolean z2 = i;
            Segment[] segmentArr3 = segmentArr;
            if (j2 == j) {
                return z2;
            }
            i2++;
            j = j2;
            i = z2 ? 1 : 0;
            segmentArr = segmentArr3;
        }
        return i == true ? 1 : 0;
    }

    public final Segment d(int i) {
        return this.h[(i >>> this.g) & this.f];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.x;
        if (set != null) {
            return set;
        }
        EntrySet entrySet = new EntrySet();
        this.x = entrySet;
        return entrySet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        int iC = c(obj);
        Segment segmentD = d(iC);
        segmentD.getClass();
        try {
            if (segmentD.g != 0) {
                long jA = segmentD.f.r.a();
                ReferenceEntry referenceEntryH = segmentD.h(iC, obj);
                if (referenceEntryH == null) {
                    referenceEntryH = null;
                } else {
                    segmentD.f.getClass();
                }
                if (referenceEntryH == null) {
                    return null;
                }
                Object obj2 = referenceEntryH.b().get();
                if (obj2 != null) {
                    segmentD.n(referenceEntryH, jA);
                    referenceEntryH.getKey();
                    LocalCache localCache = segmentD.f;
                    CacheLoader cacheLoader = localCache.u;
                    localCache.getClass();
                    return obj2;
                }
                segmentD.w();
            }
            return null;
        } finally {
            segmentD.k();
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        Segment[] segmentArr = this.h;
        long j = 0;
        for (Segment segment : segmentArr) {
            if (segment.g != 0) {
                return false;
            }
            j += (long) segment.i;
        }
        if (j == 0) {
            return true;
        }
        for (Segment segment2 : segmentArr) {
            if (segment2.g != 0) {
                return false;
            }
            j -= (long) segment2.i;
        }
        return j == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        Set set = this.v;
        if (set != null) {
            return set;
        }
        KeySet keySet = new KeySet();
        this.v = keySet;
        return keySet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int iC = c(obj);
        return d(iC).l(iC, obj, obj2, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final Object putIfAbsent(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int iC = c(obj);
        return d(iC).l(iC, obj, obj2, true);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean remove(Object obj, Object obj2) {
        RemovalCause removalCause;
        boolean z2 = false;
        if (obj == null || obj2 == null) {
            return false;
        }
        int iC = c(obj);
        Segment segmentD = d(iC);
        RemovalCause removalCause2 = RemovalCause.f;
        segmentD.lock();
        try {
            segmentD.s(segmentD.f.r.a());
            AtomicReferenceArray atomicReferenceArray = segmentD.k;
            int length = iC & (atomicReferenceArray.length() - 1);
            ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(length);
            for (ReferenceEntry referenceEntryA = referenceEntry; referenceEntryA != null; referenceEntryA = referenceEntryA.a()) {
                Object key = referenceEntryA.getKey();
                if (referenceEntryA.c() == iC && key != null && segmentD.f.j.d(obj, key)) {
                    ValueReference valueReferenceB = referenceEntryA.b();
                    Object obj3 = valueReferenceB.get();
                    if (!segmentD.f.k.d(obj2, obj3)) {
                        if (obj3 != null || !valueReferenceB.a()) {
                            break;
                            break;
                        }
                        removalCause = RemovalCause.h;
                    } else {
                        removalCause = removalCause2;
                    }
                    segmentD.i++;
                    ReferenceEntry referenceEntryR = segmentD.r(referenceEntry, referenceEntryA, key, obj3, valueReferenceB, removalCause);
                    int i = segmentD.g - 1;
                    atomicReferenceArray.set(length, referenceEntryR);
                    segmentD.g = i;
                    if (removalCause != removalCause2) {
                        break;
                    }
                    z2 = true;
                    break;
                }
            }
            return z2;
        } finally {
            segmentD.unlock();
            segmentD.t();
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        obj.getClass();
        obj3.getClass();
        if (obj2 == null) {
            return false;
        }
        int iC = c(obj);
        Segment segmentD = d(iC);
        segmentD.lock();
        try {
            long jA = segmentD.f.r.a();
            segmentD.s(jA);
            AtomicReferenceArray atomicReferenceArray = segmentD.k;
            int length = iC & (atomicReferenceArray.length() - 1);
            ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(length);
            long j = jA;
            ReferenceEntry referenceEntryA = referenceEntry;
            while (referenceEntryA != null) {
                ReferenceEntry referenceEntry2 = referenceEntry;
                Object key = referenceEntryA.getKey();
                if (referenceEntryA.c() == iC && key != null && segmentD.f.j.d(obj, key)) {
                    long j2 = j;
                    ValueReference valueReferenceB = referenceEntryA.b();
                    Object obj4 = valueReferenceB.get();
                    if (obj4 != null) {
                        if (!segmentD.f.k.d(obj2, obj4)) {
                            segmentD.m(referenceEntryA, j2);
                            break;
                        }
                        segmentD.i++;
                        segmentD.d(obj, obj4, valueReferenceB.b(), RemovalCause.g);
                        segmentD.u(referenceEntryA, obj3, j2);
                        segmentD.e(referenceEntryA);
                        segmentD.unlock();
                        segmentD.t();
                        return true;
                    }
                    if (!valueReferenceB.a()) {
                        break;
                    }
                    segmentD.i++;
                    ReferenceEntry referenceEntryR = segmentD.r(referenceEntry2, referenceEntryA, key, obj4, valueReferenceB, RemovalCause.h);
                    int i = segmentD.g - 1;
                    atomicReferenceArray.set(length, referenceEntryR);
                    segmentD.g = i;
                    break;
                }
                referenceEntry = referenceEntry2;
                long j3 = j;
                referenceEntryA = referenceEntryA.a();
                j = j3;
            }
            segmentD.unlock();
            segmentD.t();
            return false;
        } catch (Throwable th) {
            segmentD.unlock();
            segmentD.t();
            throw th;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        long jMax = 0;
        for (Segment segment : this.h) {
            jMax += (long) Math.max(0, segment.g);
        }
        return Ints.c(jMax);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.w;
        if (collection != null) {
            return collection;
        }
        Values values = new Values();
        this.w = values;
        return values;
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public abstract class AbstractCacheSet<T> extends AbstractSet<T> {
        public AbstractCacheSet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            LocalCache.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean isEmpty() {
            return LocalCache.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return LocalCache.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final Object[] toArray() {
            return LocalCache.a(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final Object[] toArray(Object[] objArr) {
            return LocalCache.a(this).toArray(objArr);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class Values extends AbstractCollection<V> {
        public Values() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            LocalCache.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            return LocalCache.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean isEmpty() {
            return LocalCache.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator iterator() {
            return new ValueIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return LocalCache.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final Object[] toArray() {
            return LocalCache.a(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final Object[] toArray(Object[] objArr) {
            return LocalCache.a(this).toArray(objArr);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class NullEntry implements ReferenceEntry<Object, Object> {
        public static final NullEntry f;
        public static final /* synthetic */ NullEntry[] g;

        static {
            NullEntry nullEntry = new NullEntry("INSTANCE", 0);
            f = nullEntry;
            g = new NullEntry[]{nullEntry};
        }

        public static NullEntry valueOf(String str) {
            return (NullEntry) Enum.valueOf(NullEntry.class, str);
        }

        public static NullEntry[] values() {
            return (NullEntry[]) g.clone();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public final ReferenceEntry a() {
            return null;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public final ValueReference b() {
            return null;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public final int c() {
            return 0;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public final Object getKey() {
            return null;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public final long h() {
            return 0L;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public final long k() {
            return 0L;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public final ReferenceEntry d() {
            return this;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public final ReferenceEntry j() {
            return this;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public final ReferenceEntry m() {
            return this;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public final ReferenceEntry r() {
            return this;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public final void e(ValueReference valueReference) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        public final void i(long j) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        public final void l(long j) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        public final void n(ReferenceEntry referenceEntry) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        public final void o(ReferenceEntry referenceEntry) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        public final void p(ReferenceEntry referenceEntry) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        public final void q(ReferenceEntry referenceEntry) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class AccessQueue<K, V> extends AbstractQueue<ReferenceEntry<K, V>> {
        public final AnonymousClass1 f;

        public AccessQueue() {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.f = anonymousClass1;
            anonymousClass1.g = anonymousClass1;
            this.f = anonymousClass1;
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            AnonymousClass1 anonymousClass1 = this.f;
            ReferenceEntry referenceEntry = anonymousClass1.f;
            while (referenceEntry != anonymousClass1) {
                ReferenceEntry referenceEntryM = referenceEntry.m();
                AnonymousClass1 anonymousClass2 = LocalCache.y;
                NullEntry nullEntry = NullEntry.f;
                referenceEntry.n(nullEntry);
                referenceEntry.q(nullEntry);
                referenceEntry = referenceEntryM;
            }
            anonymousClass1.f = anonymousClass1;
            anonymousClass1.g = anonymousClass1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            return ((ReferenceEntry) obj).m() != NullEntry.f;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean isEmpty() {
            AnonymousClass1 anonymousClass1 = this.f;
            return anonymousClass1.f == anonymousClass1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator iterator() {
            AnonymousClass1 anonymousClass1 = this.f;
            ReferenceEntry referenceEntry = anonymousClass1.f;
            if (referenceEntry == anonymousClass1) {
                referenceEntry = null;
            }
            return new AbstractSequentialIterator<ReferenceEntry<Object, Object>>(referenceEntry) { // from class: com.google.common.cache.LocalCache.AccessQueue.2
                @Override // com.google.common.collect.AbstractSequentialIterator
                public final Object a(Object obj) {
                    ReferenceEntry referenceEntryM = ((ReferenceEntry) obj).m();
                    if (referenceEntryM == AccessQueue.this.f) {
                        return null;
                    }
                    return referenceEntryM;
                }
            };
        }

        @Override // java.util.Queue
        public final boolean offer(Object obj) {
            ReferenceEntry referenceEntry = (ReferenceEntry) obj;
            ReferenceEntry referenceEntryD = referenceEntry.d();
            ReferenceEntry referenceEntryM = referenceEntry.m();
            AnonymousClass1 anonymousClass1 = LocalCache.y;
            referenceEntryD.n(referenceEntryM);
            referenceEntryM.q(referenceEntryD);
            AnonymousClass1 anonymousClass2 = this.f;
            ReferenceEntry referenceEntry2 = anonymousClass2.g;
            referenceEntry2.n(referenceEntry);
            referenceEntry.q(referenceEntry2);
            referenceEntry.n(anonymousClass2);
            anonymousClass2.g = referenceEntry;
            return true;
        }

        @Override // java.util.Queue
        public final Object peek() {
            AnonymousClass1 anonymousClass1 = this.f;
            ReferenceEntry referenceEntry = anonymousClass1.f;
            if (referenceEntry == anonymousClass1) {
                return null;
            }
            return referenceEntry;
        }

        @Override // java.util.Queue
        public final Object poll() {
            AnonymousClass1 anonymousClass1 = this.f;
            ReferenceEntry referenceEntry = anonymousClass1.f;
            if (referenceEntry == anonymousClass1) {
                return null;
            }
            remove(referenceEntry);
            return referenceEntry;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean remove(Object obj) {
            ReferenceEntry referenceEntry = (ReferenceEntry) obj;
            ReferenceEntry referenceEntryD = referenceEntry.d();
            ReferenceEntry referenceEntryM = referenceEntry.m();
            AnonymousClass1 anonymousClass1 = LocalCache.y;
            referenceEntryD.n(referenceEntryM);
            referenceEntryM.q(referenceEntryD);
            NullEntry nullEntry = NullEntry.f;
            referenceEntry.n(nullEntry);
            referenceEntry.q(nullEntry);
            return referenceEntryM != nullEntry;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            AnonymousClass1 anonymousClass1 = this.f;
            int i = 0;
            for (ReferenceEntry referenceEntryM = anonymousClass1.f; referenceEntryM != anonymousClass1; referenceEntryM = referenceEntryM.m()) {
                i++;
            }
            return i;
        }

        /* JADX INFO: renamed from: com.google.common.cache.LocalCache$AccessQueue$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public class AnonymousClass1 extends AbstractReferenceEntry<K, V> {
            public ReferenceEntry f;
            public ReferenceEntry g;

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public final ReferenceEntry d() {
                return this.g;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public final long k() {
                return Long.MAX_VALUE;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public final ReferenceEntry m() {
                return this.f;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public final void n(ReferenceEntry referenceEntry) {
                this.f = referenceEntry;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public final void q(ReferenceEntry referenceEntry) {
                this.g = referenceEntry;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public final void i(long j) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class WriteQueue<K, V> extends AbstractQueue<ReferenceEntry<K, V>> {

        /* JADX INFO: renamed from: com.google.common.cache.LocalCache$WriteQueue$2, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        class AnonymousClass2 extends AbstractSequentialIterator<ReferenceEntry<Object, Object>> {
            public AnonymousClass2(ReferenceEntry referenceEntry) {
                super(referenceEntry);
            }

            @Override // com.google.common.collect.AbstractSequentialIterator
            public final Object a(Object obj) {
                ReferenceEntry referenceEntryJ = ((ReferenceEntry) obj).j();
                if (referenceEntryJ == null) {
                    return null;
                }
                return referenceEntryJ;
            }
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            throw null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            return ((ReferenceEntry) obj).j() != NullEntry.f;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean isEmpty() {
            throw null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator iterator() {
            throw null;
        }

        @Override // java.util.Queue
        public final boolean offer(Object obj) {
            ReferenceEntry referenceEntry = (ReferenceEntry) obj;
            ReferenceEntry referenceEntryR = referenceEntry.r();
            ReferenceEntry referenceEntryJ = referenceEntry.j();
            AnonymousClass1 anonymousClass1 = LocalCache.y;
            referenceEntryR.o(referenceEntryJ);
            referenceEntryJ.p(referenceEntryR);
            throw null;
        }

        @Override // java.util.Queue
        public final Object peek() {
            throw null;
        }

        @Override // java.util.Queue
        public final Object poll() {
            throw null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean remove(Object obj) {
            ReferenceEntry referenceEntry = (ReferenceEntry) obj;
            ReferenceEntry referenceEntryR = referenceEntry.r();
            ReferenceEntry referenceEntryJ = referenceEntry.j();
            AnonymousClass1 anonymousClass1 = LocalCache.y;
            referenceEntryR.o(referenceEntryJ);
            referenceEntryJ.p(referenceEntryR);
            NullEntry nullEntry = NullEntry.f;
            referenceEntry.o(nullEntry);
            referenceEntry.p(nullEntry);
            return referenceEntryJ != nullEntry;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            throw null;
        }

        /* JADX INFO: renamed from: com.google.common.cache.LocalCache$WriteQueue$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public class AnonymousClass1 extends AbstractReferenceEntry<K, V> {
            public ReferenceEntry f;
            public ReferenceEntry g;

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public final long h() {
                return Long.MAX_VALUE;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public final ReferenceEntry j() {
                return this.f;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public final void o(ReferenceEntry referenceEntry) {
                this.f = referenceEntry;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public final void p(ReferenceEntry referenceEntry) {
                this.g = referenceEntry;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public final ReferenceEntry r() {
                return this.g;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public final void l(long j) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.LocalCache$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass1 implements ValueReference<Object, Object> {
        @Override // com.google.common.cache.LocalCache.ValueReference
        public final boolean a() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final int b() {
            return 0;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final ReferenceEntry c() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final boolean e() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final Object f() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final Object get() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final void d(Object obj) {
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final ValueReference g(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class SoftValueReference<K, V> extends SoftReference<V> implements ValueReference<K, V> {
        public final ReferenceEntry f;

        public SoftValueReference(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            super(obj, referenceQueue);
            this.f = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final boolean a() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public int b() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final ReferenceEntry c() {
            return this.f;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final boolean e() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final Object f() {
            return get();
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public ValueReference g(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            return new SoftValueReference(referenceQueue, obj, referenceEntry);
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final void d(Object obj) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class StrongValueReference<K, V> implements ValueReference<K, V> {
        public final Object f;

        public StrongValueReference(Object obj) {
            this.f = obj;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final boolean a() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public int b() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final ReferenceEntry c() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final boolean e() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final Object f() {
            return this.f;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final Object get() {
            return this.f;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final void d(Object obj) {
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final ValueReference g(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class WeakValueReference<K, V> extends WeakReference<V> implements ValueReference<K, V> {
        public final ReferenceEntry f;

        public WeakValueReference(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            super(obj, referenceQueue);
            this.f = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final boolean a() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public int b() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final ReferenceEntry c() {
            return this.f;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final boolean e() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final Object f() {
            return get();
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public ValueReference g(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            return new WeakValueReference(referenceQueue, obj, referenceEntry);
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final void d(Object obj) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class LoadingValueReference<K, V> implements ValueReference<K, V> {
        public volatile ValueReference f;
        public final SettableFuture g;
        public final Stopwatch h;

        public LoadingValueReference() {
            AnonymousClass1 anonymousClass1 = LocalCache.y;
            this.g = new SettableFuture();
            this.h = new Stopwatch();
            this.f = anonymousClass1;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final boolean a() {
            return this.f.a();
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final int b() {
            return this.f.b();
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final ReferenceEntry c() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final void d(Object obj) {
            if (obj != null) {
                this.g.m(obj);
            } else {
                this.f = LocalCache.y;
            }
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final boolean e() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final Object f() {
            return Uninterruptibles.a(this.g);
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final Object get() {
            return this.f.get();
        }

        /* JADX WARN: Type inference failed for: r6v3, types: [com.google.common.cache.a] */
        public final ListenableFuture h(Object obj, CacheLoader cacheLoader) {
            try {
                Stopwatch stopwatch = this.h;
                Preconditions.k("This stopwatch is already running.", !stopwatch.a);
                stopwatch.a = true;
                stopwatch.b = System.nanoTime();
                Object obj2 = this.f.get();
                if (obj2 == null) {
                    Object objA = cacheLoader.a(obj);
                    return this.g.m(objA) ? this.g : Futures.b(objA);
                }
                ListenableFuture listenableFutureB = cacheLoader.b(obj, obj2);
                return listenableFutureB == null ? Futures.b(null) : Futures.c(listenableFutureB, new Function() { // from class: com.google.common.cache.a
                    @Override // com.google.common.base.Function
                    public final Object apply(Object obj3) {
                        this.f.g.m(obj3);
                        return obj3;
                    }
                });
            } catch (Throwable th) {
                ListenableFuture listenableFutureA = this.g.n(th) ? this.g : Futures.a(th);
                if (th instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                return listenableFutureA;
            }
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final ValueReference g(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            return this;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        RemovalCause removalCause;
        if (obj == null) {
            return null;
        }
        int iC = c(obj);
        Segment segmentD = d(iC);
        segmentD.lock();
        try {
            segmentD.s(segmentD.f.r.a());
            AtomicReferenceArray atomicReferenceArray = segmentD.k;
            int length = iC & (atomicReferenceArray.length() - 1);
            ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(length);
            for (ReferenceEntry referenceEntryA = referenceEntry; referenceEntryA != null; referenceEntryA = referenceEntryA.a()) {
                Object key = referenceEntryA.getKey();
                if (referenceEntryA.c() == iC && key != null && segmentD.f.j.d(obj, key)) {
                    ValueReference valueReferenceB = referenceEntryA.b();
                    Object obj2 = valueReferenceB.get();
                    if (obj2 != null) {
                        removalCause = RemovalCause.f;
                    } else {
                        if (!valueReferenceB.a()) {
                            break;
                        }
                        removalCause = RemovalCause.h;
                    }
                    RemovalCause removalCause2 = removalCause;
                    segmentD.i++;
                    ReferenceEntry referenceEntryR = segmentD.r(referenceEntry, referenceEntryA, key, obj2, valueReferenceB, removalCause2);
                    int i = segmentD.g - 1;
                    atomicReferenceArray.set(length, referenceEntryR);
                    segmentD.g = i;
                    return obj2;
                }
            }
            return null;
        } finally {
            segmentD.unlock();
            segmentD.t();
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final Object replace(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int iC = c(obj);
        Segment segmentD = d(iC);
        segmentD.lock();
        try {
            long jA = segmentD.f.r.a();
            segmentD.s(jA);
            AtomicReferenceArray atomicReferenceArray = segmentD.k;
            int length = iC & (atomicReferenceArray.length() - 1);
            ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(length);
            long j = jA;
            ReferenceEntry referenceEntryA = referenceEntry;
            while (referenceEntryA != null) {
                ReferenceEntry referenceEntry2 = referenceEntry;
                Object key = referenceEntryA.getKey();
                if (referenceEntryA.c() == iC && key != null && segmentD.f.j.d(obj, key)) {
                    long j2 = j;
                    ValueReference valueReferenceB = referenceEntryA.b();
                    Object obj3 = valueReferenceB.get();
                    if (obj3 == null) {
                        if (!valueReferenceB.a()) {
                            break;
                        }
                        segmentD.i++;
                        ReferenceEntry referenceEntryR = segmentD.r(referenceEntry2, referenceEntryA, key, obj3, valueReferenceB, RemovalCause.h);
                        int i = segmentD.g - 1;
                        atomicReferenceArray.set(length, referenceEntryR);
                        segmentD.g = i;
                        break;
                    }
                    segmentD.i++;
                    segmentD.d(obj, obj3, valueReferenceB.b(), RemovalCause.g);
                    segmentD.u(referenceEntryA, obj2, j2);
                    segmentD.e(referenceEntryA);
                    segmentD.unlock();
                    segmentD.t();
                    return obj3;
                }
                long j3 = j;
                referenceEntryA = referenceEntryA.a();
                referenceEntry = referenceEntry2;
                j = j3;
            }
            segmentD.unlock();
            segmentD.t();
            return null;
        } catch (Throwable th) {
            segmentD.unlock();
            segmentD.t();
            throw th;
        }
    }
}
