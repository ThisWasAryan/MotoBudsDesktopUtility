package kotlinx.coroutines.debug.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.f1;
import defpackage.y5;
import java.lang.ref.ReferenceQueue;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.collections.AbstractMutableSet;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u0003\n\u000b\fR\u000b\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004R!\u0010\t\u001a\u0018\u0012\u0014\u0012\u00120\bR\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00000\u00078\u0002X\u0082\u0004¨\u0006\r"}, d2 = {"Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap;", "", "K", "V", "Ljava/util/AbstractMap;", "Lkotlinx/atomicfu/AtomicInt;", "_size", "Lkotlinx/atomicfu/AtomicRef;", "Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core;", "core", "Core", "Entry", "KeyValueSet", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ConcurrentWeakMap<K, V> extends AbstractMap<K, V> {
    public static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(ConcurrentWeakMap.class, "_size$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(ConcurrentWeakMap.class, Object.class, "core$volatile");
    private volatile /* synthetic */ int _size$volatile;
    private volatile /* synthetic */ Object core$volatile = new Core(16);
    public final ReferenceQueue f;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001:\u0001\bR\u000b\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004R\u0019\u0010\u0006\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00050\u00048\u0002X\u0082\u0004R\u0013\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00048\u0002X\u0082\u0004¨\u0006\t"}, d2 = {"Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core;", "", "Lkotlinx/atomicfu/AtomicInt;", "load", "Lkotlinx/atomicfu/AtomicArray;", "Lkotlinx/coroutines/debug/internal/HashedWeakRef;", "keys", "values", "KeyValueIterator", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public final class Core {
        public static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(Core.class, "load$volatile");
        public final int a;
        public final int b;
        public final int c;
        public final /* synthetic */ AtomicReferenceArray d;
        public final /* synthetic */ AtomicReferenceArray e;
        private volatile /* synthetic */ int load$volatile;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010)\n\u0000\b\u0082\u0004\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core$KeyValueIterator;", "E", "", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
        @SourceDebugExtension
        public final class KeyValueIterator<E> implements Iterator<E>, KMutableIterator {
            public final Function2 f;
            public int g = -1;
            public Object h;
            public Object i;

            public KeyValueIterator(Function2 function2) {
                this.f = function2;
                a();
            }

            public final void a() {
                T t;
                while (true) {
                    int i = this.g + 1;
                    this.g = i;
                    Core core = Core.this;
                    if (i >= core.a) {
                        return;
                    }
                    HashedWeakRef hashedWeakRef = (HashedWeakRef) core.d.get(i);
                    if (hashedWeakRef != null && (t = hashedWeakRef.get()) != 0) {
                        this.h = t;
                        Object obj = core.e.get(this.g);
                        if (obj instanceof Marked) {
                            obj = ((Marked) obj).a;
                        }
                        if (obj != null) {
                            this.i = obj;
                            return;
                        }
                    }
                }
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.g < Core.this.a;
            }

            @Override // java.util.Iterator
            public final Object next() {
                if (this.g >= Core.this.a) {
                    y5.n();
                    return null;
                }
                Object obj = this.h;
                if (obj == null) {
                    Intrinsics.f("key");
                    throw null;
                }
                Object obj2 = this.i;
                if (obj2 == null) {
                    Intrinsics.f("value");
                    throw null;
                }
                Object objInvoke = this.f.invoke(obj, obj2);
                a();
                return objInvoke;
            }

            @Override // java.util.Iterator
            public final void remove() {
                throw new UnsupportedOperationException("not implemented");
            }
        }

        public Core(int i) {
            this.a = i;
            this.b = Integer.numberOfLeadingZeros(i) + 1;
            this.c = (i * 2) / 3;
            this.d = new AtomicReferenceArray(i);
            this.e = new AtomicReferenceArray(i);
        }

        public final Object a(Object obj, Object obj2, HashedWeakRef hashedWeakRef) {
            int i;
            int iHashCode = (obj.hashCode() * (-1640531527)) >>> this.b;
            boolean z = false;
            loop0: while (true) {
                AtomicReferenceArray atomicReferenceArray = this.d;
                HashedWeakRef hashedWeakRef2 = (HashedWeakRef) atomicReferenceArray.get(iHashCode);
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = g;
                if (hashedWeakRef2 != null) {
                    Object obj3 = hashedWeakRef2.get();
                    if (obj.equals(obj3)) {
                        if (!z) {
                            break;
                        }
                        atomicIntegerFieldUpdater.decrementAndGet(this);
                        break;
                    }
                    if (obj3 == null) {
                        c(iHashCode);
                    }
                    if (iHashCode == 0) {
                        iHashCode = this.a;
                    }
                    iHashCode--;
                } else {
                    if (obj2 == null) {
                        return null;
                    }
                    if (!z) {
                        do {
                            i = atomicIntegerFieldUpdater.get(this);
                            if (i >= this.c) {
                            }
                        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i + 1));
                        z = true;
                    }
                    boolean z2 = z;
                    if (hashedWeakRef == null) {
                        hashedWeakRef = new HashedWeakRef(obj, ConcurrentWeakMap.this.f);
                        obj.hashCode();
                    }
                    HashedWeakRef hashedWeakRef3 = hashedWeakRef;
                    do {
                        if (atomicReferenceArray.compareAndSet(iHashCode, null, hashedWeakRef3)) {
                            break loop0;
                        }
                    } while (atomicReferenceArray.get(iHashCode) == null);
                    z = z2;
                    hashedWeakRef = hashedWeakRef3;
                }
                return ConcurrentWeakMapKt.a;
            }
            while (true) {
                AtomicReferenceArray atomicReferenceArray2 = this.e;
                Object obj4 = atomicReferenceArray2.get(iHashCode);
                if (obj4 instanceof Marked) {
                    return ConcurrentWeakMapKt.a;
                }
                while (!atomicReferenceArray2.compareAndSet(iHashCode, obj4, obj2)) {
                    if (atomicReferenceArray2.get(iHashCode) != obj4) {
                    }
                }
                return obj4;
            }
        }

        public final Core b() {
            Object obj;
            while (true) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = ConcurrentWeakMap.g;
                ConcurrentWeakMap concurrentWeakMap = ConcurrentWeakMap.this;
                int i = atomicIntegerFieldUpdater.get(concurrentWeakMap);
                if (i < 4) {
                    i = 4;
                }
                Core core = new Core(Integer.highestOneBit(i) * 4);
                for (int i2 = 0; i2 < this.a; i2++) {
                    HashedWeakRef hashedWeakRef = (HashedWeakRef) this.d.get(i2);
                    Object obj2 = hashedWeakRef != null ? hashedWeakRef.get() : null;
                    if (hashedWeakRef != null && obj2 == null) {
                        c(i2);
                    }
                    while (true) {
                        AtomicReferenceArray atomicReferenceArray = this.e;
                        obj = atomicReferenceArray.get(i2);
                        if (obj instanceof Marked) {
                            obj = ((Marked) obj).a;
                            break;
                        }
                        Marked marked = obj == null ? ConcurrentWeakMapKt.b : obj.equals(Boolean.TRUE) ? ConcurrentWeakMapKt.c : new Marked(obj);
                        do {
                            if (atomicReferenceArray.compareAndSet(i2, obj, marked)) {
                                break;
                            }
                        } while (atomicReferenceArray.get(i2) == obj);
                    }
                    if (obj2 == null || obj == null || core.a(obj2, obj, hashedWeakRef) != ConcurrentWeakMapKt.a) {
                    }
                }
                return core;
            }
        }

        public final void c(int i) {
            while (true) {
                AtomicReferenceArray atomicReferenceArray = this.e;
                Object obj = atomicReferenceArray.get(i);
                if (obj == null || (obj instanceof Marked)) {
                    return;
                }
                do {
                    if (atomicReferenceArray.compareAndSet(i, obj, null)) {
                        ConcurrentWeakMap.g.decrementAndGet(ConcurrentWeakMap.this);
                        return;
                    }
                } while (atomicReferenceArray.get(i) == obj);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010'\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap$Entry;", "K", "V", "", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Entry<K, V> implements Map.Entry<K, V>, KMutableMap.Entry {
        public final Object f;
        public final Object g;

        public Entry(Object obj, Object obj2) {
            this.f = obj;
            this.g = obj2;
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
        public final Object setValue(Object obj) {
            throw new UnsupportedOperationException("not implemented");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap$KeyValueSet;", "E", "Lkotlin/collections/AbstractMutableSet;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public final class KeyValueSet<E> extends AbstractMutableSet<E> {
        public final Function2 f;

        public KeyValueSet(Function2 function2) {
            this.f = function2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object obj) {
            throw new UnsupportedOperationException("not implemented");
        }

        @Override // kotlin.collections.AbstractMutableSet
        /* JADX INFO: renamed from: b */
        public final int getJ() {
            return ConcurrentWeakMap.g.get(ConcurrentWeakMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            Core core = (Core) ConcurrentWeakMap.h.get(ConcurrentWeakMap.this);
            core.getClass();
            return core.new KeyValueIterator(this.f);
        }
    }

    public ConcurrentWeakMap(boolean z) {
        this.f = z ? new ReferenceQueue() : null;
    }

    public final synchronized Object a(Object obj, Object obj2) {
        Object objA;
        Core coreB = (Core) h.get(this);
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = Core.g;
            objA = coreB.a(obj, obj2, null);
            if (objA == ConcurrentWeakMapKt.a) {
                coreB = coreB.b();
                h.set(this, coreB);
            }
        }
        return objA;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        Iterator it = ((KeyValueSet) keySet()).iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new KeyValueSet(new a());
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        Core core = (Core) h.get(this);
        core.getClass();
        int iHashCode = (obj.hashCode() * (-1640531527)) >>> core.b;
        while (true) {
            HashedWeakRef hashedWeakRef = (HashedWeakRef) core.d.get(iHashCode);
            if (hashedWeakRef == null) {
                return null;
            }
            Object obj2 = hashedWeakRef.get();
            if (obj.equals(obj2)) {
                Object obj3 = core.e.get(iHashCode);
                return obj3 instanceof Marked ? ((Marked) obj3).a : obj3;
            }
            if (obj2 == null) {
                core.c(iHashCode);
            }
            if (iHashCode == 0) {
                iHashCode = core.a;
            }
            iHashCode--;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return new KeyValueSet(new f1(6));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        Core core = (Core) h.get(this);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = Core.g;
        Object objA = core.a(obj, obj2, null);
        if (objA == ConcurrentWeakMapKt.a) {
            objA = a(obj, obj2);
        }
        if (objA == null) {
            g.incrementAndGet(this);
        }
        return objA;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        if (obj == null) {
            return null;
        }
        Core core = (Core) h.get(this);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = Core.g;
        Object objA = core.a(obj, null, null);
        if (objA == ConcurrentWeakMapKt.a) {
            objA = a(obj, null);
        }
        if (objA != null) {
            g.decrementAndGet(this);
        }
        return objA;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return g.get(this);
    }
}
