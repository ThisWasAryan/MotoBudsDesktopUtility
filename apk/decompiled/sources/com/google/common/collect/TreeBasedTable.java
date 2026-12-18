package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import defpackage.y5;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public class TreeBasedTable<R, C, V> extends StandardRowSortedTable<R, C, V> {

    /* JADX INFO: renamed from: com.google.common.collect.TreeBasedTable$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 extends AbstractIterator<Object> {
        public Object h;

        @Override // com.google.common.collect.AbstractIterator
        public final Object a() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Factory<C, V> implements Supplier<TreeMap<C, V>>, Serializable {
        @Override // com.google.common.base.Supplier
        public final Object get() {
            return new TreeMap((Comparator) null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class TreeRow extends StandardTable<R, C, V>.Row implements SortedMap<C, V> {
        public final Object i;
        public final Object j;

        public TreeRow(Object obj, Object obj2, Object obj3) {
            super(obj);
            this.i = obj2;
            this.j = obj3;
            if (obj2 != null && obj3 != null) {
                throw null;
            }
        }

        @Override // com.google.common.collect.StandardTable.Row
        public final Map b() {
            f();
            return null;
        }

        @Override // com.google.common.collect.StandardTable.Row
        public final void c() {
            f();
        }

        @Override // java.util.SortedMap
        public final Comparator comparator() {
            return null;
        }

        @Override // com.google.common.collect.StandardTable.Row, java.util.AbstractMap, java.util.Map
        public final boolean containsKey(Object obj) {
            return e(obj) && super.containsKey(obj);
        }

        public final boolean e(Object obj) {
            if (obj == null) {
                return false;
            }
            if (this.i == null && this.j == null) {
                return true;
            }
            throw null;
        }

        public final void f() {
            throw null;
        }

        @Override // java.util.SortedMap
        public final Object firstKey() {
            d();
            Map map = this.g;
            if (map != null) {
                return ((SortedMap) map).firstKey();
            }
            y5.n();
            return null;
        }

        @Override // java.util.SortedMap
        public final SortedMap headMap(Object obj) {
            obj.getClass();
            Preconditions.d(e(obj));
            return new TreeRow(this.f, this.i, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public final Set keySet() {
            return new Maps.SortedKeySet(this);
        }

        @Override // java.util.SortedMap
        public final Object lastKey() {
            d();
            Map map = this.g;
            if (map != null) {
                return ((SortedMap) map).lastKey();
            }
            y5.n();
            return null;
        }

        @Override // com.google.common.collect.StandardTable.Row, java.util.AbstractMap, java.util.Map
        public final Object put(Object obj, Object obj2) {
            obj.getClass();
            Preconditions.d(e(obj));
            return super.put(obj, obj2);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // java.util.SortedMap
        public final SortedMap subMap(Object obj, Object obj2) {
            boolean z;
            obj.getClass();
            if (e(obj)) {
                obj2.getClass();
                if (e(obj2)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            Preconditions.d(z);
            return new TreeRow(this.f, obj, obj2);
        }

        @Override // java.util.SortedMap
        public final SortedMap tailMap(Object obj) {
            obj.getClass();
            Preconditions.d(e(obj));
            return new TreeRow(this.f, obj, this.j);
        }
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable
    public final void b() {
        throw null;
    }

    @Override // com.google.common.collect.StandardTable
    public final Map g(Object obj) {
        return new StandardTable.Column(obj);
    }

    @Override // com.google.common.collect.StandardTable
    public final boolean j(Object obj) {
        if (obj == null) {
            return false;
        }
        throw null;
    }

    @Override // com.google.common.collect.StandardRowSortedTable, com.google.common.collect.StandardTable, com.google.common.collect.Table
    public final Map k() {
        return super.k();
    }

    @Override // com.google.common.collect.StandardTable
    public final boolean l(Object obj) {
        if (obj == null) {
            return false;
        }
        throw null;
    }

    @Override // com.google.common.collect.StandardTable
    public final Iterator m() {
        throw null;
    }

    @Override // com.google.common.collect.StandardTable
    public final Map r(Object obj) {
        return new TreeRow(obj, null, null);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.Table
    public final int size() {
        throw null;
    }
}
