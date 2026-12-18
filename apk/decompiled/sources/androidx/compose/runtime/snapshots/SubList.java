package androidx.compose.runtime.snapshots;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder;
import defpackage.j;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.jvm.internal.markers.KMutableListIterator;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/snapshots/SubList;", "T", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class SubList<T> implements List<T>, KMutableList {
    public final SnapshotStateList f;
    public final int g;
    public int h;
    public int i;

    /* JADX INFO: renamed from: androidx.compose.runtime.snapshots.SubList$listIterator$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010+\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"androidx/compose/runtime/snapshots/SubList$listIterator$1", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public final class AnonymousClass1 implements ListIterator<Object>, KMutableListIterator {
        public final /* synthetic */ Ref.IntRef f;
        public final /* synthetic */ SubList g;

        public AnonymousClass1(Ref.IntRef intRef, SubList subList) {
            this.f = intRef;
            this.g = subList;
        }

        @Override // java.util.ListIterator
        public final void add(Object obj) {
            throw new IllegalStateException("Cannot modify a state list through an iterator");
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.f.f < this.g.i - 1;
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f.f >= 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final Object next() {
            Ref.IntRef intRef = this.f;
            int i = intRef.f + 1;
            SubList subList = this.g;
            SnapshotStateListKt.a(i, subList.i);
            intRef.f = i;
            return subList.get(i);
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f.f + 1;
        }

        @Override // java.util.ListIterator
        public final Object previous() {
            Ref.IntRef intRef = this.f;
            int i = intRef.f;
            SubList subList = this.g;
            SnapshotStateListKt.a(i, subList.i);
            intRef.f = i - 1;
            return subList.get(i);
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f.f;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            throw new IllegalStateException("Cannot modify a state list through an iterator");
        }

        @Override // java.util.ListIterator
        public final void set(Object obj) {
            throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    public SubList(SnapshotStateList snapshotStateList, int i, int i2) {
        this.f = snapshotStateList;
        this.g = i;
        this.h = snapshotStateList.e();
        this.i = i2 - i;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        b();
        int i = this.g + this.i;
        SnapshotStateList snapshotStateList = this.f;
        snapshotStateList.add(i, obj);
        this.i++;
        this.h = snapshotStateList.e();
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        b();
        int i2 = i + this.g;
        SnapshotStateList snapshotStateList = this.f;
        boolean zAddAll = snapshotStateList.addAll(i2, collection);
        if (zAddAll) {
            this.i = collection.size() + this.i;
            this.h = snapshotStateList.e();
        }
        return zAddAll;
    }

    public final void b() {
        if (this.f.e() == this.h) {
            return;
        }
        j.b();
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i;
        PersistentList persistentList;
        Snapshot snapshotJ;
        boolean z;
        if (this.i > 0) {
            b();
            SnapshotStateList snapshotStateList = this.f;
            int i2 = this.g;
            int i3 = this.i + i2;
            do {
                Object obj = SnapshotStateListKt.a;
                synchronized (obj) {
                    SnapshotStateList.StateListStateRecord stateListStateRecord = snapshotStateList.f;
                    stateListStateRecord.getClass();
                    SnapshotStateList.StateListStateRecord stateListStateRecord2 = (SnapshotStateList.StateListStateRecord) SnapshotKt.i(stateListStateRecord);
                    i = stateListStateRecord2.d;
                    persistentList = stateListStateRecord2.c;
                }
                persistentList.getClass();
                PersistentVectorBuilder persistentVectorBuilderBuilder = persistentList.builder();
                persistentVectorBuilderBuilder.subList(i2, i3).clear();
                PersistentList persistentListE = persistentVectorBuilderBuilder.e();
                if (Intrinsics.a(persistentListE, persistentList)) {
                    break;
                }
                SnapshotStateList.StateListStateRecord stateListStateRecord3 = snapshotStateList.f;
                stateListStateRecord3.getClass();
                synchronized (SnapshotKt.c) {
                    snapshotJ = SnapshotKt.j();
                    SnapshotStateList.StateListStateRecord stateListStateRecord4 = (SnapshotStateList.StateListStateRecord) SnapshotKt.v(stateListStateRecord3, snapshotStateList, snapshotJ);
                    synchronized (obj) {
                        int i4 = stateListStateRecord4.d;
                        if (i4 == i) {
                            stateListStateRecord4.c = persistentListE;
                            stateListStateRecord4.d = i4 + 1;
                            z = true;
                            stateListStateRecord4.e++;
                        } else {
                            z = false;
                        }
                    }
                }
                SnapshotKt.m(snapshotJ, snapshotStateList);
            } while (!z);
            this.i = 0;
            this.h = this.f.e();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        b();
        SnapshotStateListKt.a(i, this.i);
        return this.f.get(this.g + i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        b();
        int i = this.i;
        int i2 = this.g;
        IntProgressionIterator it = RangesKt.i(i2, i + i2).iterator();
        while (it.h) {
            int iNextInt = it.nextInt();
            if (Intrinsics.a(obj, this.f.get(iNextInt))) {
                return iNextInt - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.i == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        b();
        int i = this.i;
        int i2 = this.g;
        for (int i3 = (i + i2) - 1; i3 >= i2; i3--) {
            if (Intrinsics.a(obj, this.f.get(i3))) {
                return i3 - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        b();
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.f = i - 1;
        return new AnonymousClass1(intRef, this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        b();
        int i2 = this.g + i;
        SnapshotStateList snapshotStateList = this.f;
        Object objRemove = snapshotStateList.remove(i2);
        this.i--;
        this.h = snapshotStateList.e();
        return objRemove;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i;
        PersistentList persistentList;
        Snapshot snapshotJ;
        boolean z;
        b();
        SnapshotStateList snapshotStateList = this.f;
        int i2 = this.g;
        int i3 = this.i + i2;
        int size = snapshotStateList.size();
        do {
            Object obj = SnapshotStateListKt.a;
            synchronized (obj) {
                SnapshotStateList.StateListStateRecord stateListStateRecord = snapshotStateList.f;
                stateListStateRecord.getClass();
                SnapshotStateList.StateListStateRecord stateListStateRecord2 = (SnapshotStateList.StateListStateRecord) SnapshotKt.i(stateListStateRecord);
                i = stateListStateRecord2.d;
                persistentList = stateListStateRecord2.c;
            }
            persistentList.getClass();
            PersistentVectorBuilder persistentVectorBuilderBuilder = persistentList.builder();
            persistentVectorBuilderBuilder.subList(i2, i3).retainAll(collection);
            PersistentList persistentListE = persistentVectorBuilderBuilder.e();
            if (Intrinsics.a(persistentListE, persistentList)) {
                break;
            }
            SnapshotStateList.StateListStateRecord stateListStateRecord3 = snapshotStateList.f;
            stateListStateRecord3.getClass();
            synchronized (SnapshotKt.c) {
                snapshotJ = SnapshotKt.j();
                SnapshotStateList.StateListStateRecord stateListStateRecord4 = (SnapshotStateList.StateListStateRecord) SnapshotKt.v(stateListStateRecord3, snapshotStateList, snapshotJ);
                synchronized (obj) {
                    int i4 = stateListStateRecord4.d;
                    if (i4 == i) {
                        stateListStateRecord4.c = persistentListE;
                        stateListStateRecord4.d = i4 + 1;
                        stateListStateRecord4.e++;
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            SnapshotKt.m(snapshotJ, snapshotStateList);
        } while (!z);
        int size2 = size - snapshotStateList.size();
        if (size2 > 0) {
            this.h = this.f.e();
            this.i -= size2;
        }
        return size2 > 0;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        SnapshotStateListKt.a(i, this.i);
        b();
        int i2 = i + this.g;
        SnapshotStateList snapshotStateList = this.f;
        Object obj2 = snapshotStateList.set(i2, obj);
        this.h = snapshotStateList.e();
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.i;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (i < 0 || i > i2 || i2 > this.i) {
            j.x("fromIndex or toIndex are out of bounds");
            return null;
        }
        b();
        int i3 = this.g;
        return new SubList(this.f, i + i3, i2 + i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return CollectionToArray.a(this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return CollectionToArray.b(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        b();
        int i2 = this.g + i;
        SnapshotStateList snapshotStateList = this.f;
        snapshotStateList.add(i2, obj);
        this.i++;
        this.h = snapshotStateList.e();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.i, collection);
    }
}
