package androidx.compose.runtime.snapshots;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.j;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\u00060\u0004j\u0002`\u0005:\u0001\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateList;", "T", "Landroidx/compose/runtime/snapshots/StateObject;", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "StateListStateRecord", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@Stable
@SourceDebugExtension
public final class SnapshotStateList<T> implements StateObject, List<T>, RandomAccess, KMutableList {
    public StateListStateRecord f = new StateListStateRecord(SmallPersistentVector.g);

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateList$StateListStateRecord;", "T", "Landroidx/compose/runtime/snapshots/StateRecord;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class StateListStateRecord<T> extends StateRecord {
        public PersistentList c;
        public int d;
        public int e;

        public StateListStateRecord(PersistentList persistentList) {
            this.c = persistentList;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public final void a(StateRecord stateRecord) {
            synchronized (SnapshotStateListKt.a) {
                stateRecord.getClass();
                this.c = ((StateListStateRecord) stateRecord).c;
                this.d = ((StateListStateRecord) stateRecord).d;
                this.e = ((StateListStateRecord) stateRecord).e;
            }
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public final StateRecord b() {
            return new StateListStateRecord(this.c);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i;
        PersistentList persistentList;
        boolean z;
        Snapshot snapshotJ;
        do {
            Object obj2 = SnapshotStateListKt.a;
            synchronized (obj2) {
                StateListStateRecord stateListStateRecord = this.f;
                stateListStateRecord.getClass();
                StateListStateRecord stateListStateRecord2 = (StateListStateRecord) SnapshotKt.i(stateListStateRecord);
                i = stateListStateRecord2.d;
                persistentList = stateListStateRecord2.c;
            }
            persistentList.getClass();
            PersistentList persistentListAdd = persistentList.add(obj);
            z = false;
            if (persistentListAdd.equals(persistentList)) {
                return false;
            }
            StateListStateRecord stateListStateRecord3 = this.f;
            stateListStateRecord3.getClass();
            synchronized (SnapshotKt.c) {
                snapshotJ = SnapshotKt.j();
                StateListStateRecord stateListStateRecord4 = (StateListStateRecord) SnapshotKt.v(stateListStateRecord3, this, snapshotJ);
                synchronized (obj2) {
                    int i2 = stateListStateRecord4.d;
                    if (i2 == i) {
                        stateListStateRecord4.c = persistentListAdd;
                        stateListStateRecord4.e++;
                        stateListStateRecord4.d = i2 + 1;
                        z = true;
                    }
                }
            }
            SnapshotKt.m(snapshotJ, this);
        } while (!z);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i;
        PersistentList persistentList;
        boolean z;
        Snapshot snapshotJ;
        do {
            Object obj = SnapshotStateListKt.a;
            synchronized (obj) {
                StateListStateRecord stateListStateRecord = this.f;
                stateListStateRecord.getClass();
                StateListStateRecord stateListStateRecord2 = (StateListStateRecord) SnapshotKt.i(stateListStateRecord);
                i = stateListStateRecord2.d;
                persistentList = stateListStateRecord2.c;
            }
            persistentList.getClass();
            PersistentList persistentListAddAll = persistentList.addAll(collection);
            z = false;
            if (Intrinsics.a(persistentListAddAll, persistentList)) {
                return false;
            }
            StateListStateRecord stateListStateRecord3 = this.f;
            stateListStateRecord3.getClass();
            synchronized (SnapshotKt.c) {
                snapshotJ = SnapshotKt.j();
                StateListStateRecord stateListStateRecord4 = (StateListStateRecord) SnapshotKt.v(stateListStateRecord3, this, snapshotJ);
                synchronized (obj) {
                    int i2 = stateListStateRecord4.d;
                    if (i2 == i) {
                        stateListStateRecord4.c = persistentListAddAll;
                        stateListStateRecord4.e++;
                        stateListStateRecord4.d = i2 + 1;
                        z = true;
                    }
                }
            }
            SnapshotKt.m(snapshotJ, this);
        } while (!z);
        return true;
    }

    public final StateListStateRecord b() {
        StateListStateRecord stateListStateRecord = this.f;
        stateListStateRecord.getClass();
        return (StateListStateRecord) SnapshotKt.s(stateListStateRecord, this);
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final void c(StateRecord stateRecord) {
        stateRecord.b = this.f;
        this.f = (StateListStateRecord) stateRecord;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        Snapshot snapshotJ;
        StateListStateRecord stateListStateRecord = this.f;
        stateListStateRecord.getClass();
        synchronized (SnapshotKt.c) {
            snapshotJ = SnapshotKt.j();
            StateListStateRecord stateListStateRecord2 = (StateListStateRecord) SnapshotKt.v(stateListStateRecord, this, snapshotJ);
            synchronized (SnapshotStateListKt.a) {
                stateListStateRecord2.c = SmallPersistentVector.g;
                stateListStateRecord2.d++;
                stateListStateRecord2.e++;
            }
        }
        SnapshotKt.m(snapshotJ, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return b().c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return b().c.containsAll(collection);
    }

    public final int e() {
        StateListStateRecord stateListStateRecord = this.f;
        stateListStateRecord.getClass();
        return ((StateListStateRecord) SnapshotKt.i(stateListStateRecord)).e;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final StateRecord g() {
        return this.f;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return b().c.get(i);
    }

    public final boolean h(Function1 function1) {
        int i;
        PersistentList persistentList;
        Object objI;
        Snapshot snapshotJ;
        boolean z;
        do {
            Object obj = SnapshotStateListKt.a;
            synchronized (obj) {
                StateListStateRecord stateListStateRecord = this.f;
                stateListStateRecord.getClass();
                StateListStateRecord stateListStateRecord2 = (StateListStateRecord) SnapshotKt.i(stateListStateRecord);
                i = stateListStateRecord2.d;
                persistentList = stateListStateRecord2.c;
            }
            persistentList.getClass();
            PersistentVectorBuilder persistentVectorBuilderBuilder = persistentList.builder();
            objI = function1.i(persistentVectorBuilderBuilder);
            PersistentList persistentListE = persistentVectorBuilderBuilder.e();
            if (Intrinsics.a(persistentListE, persistentList)) {
                break;
            }
            StateListStateRecord stateListStateRecord3 = this.f;
            stateListStateRecord3.getClass();
            synchronized (SnapshotKt.c) {
                snapshotJ = SnapshotKt.j();
                StateListStateRecord stateListStateRecord4 = (StateListStateRecord) SnapshotKt.v(stateListStateRecord3, this, snapshotJ);
                synchronized (obj) {
                    int i2 = stateListStateRecord4.d;
                    if (i2 == i) {
                        stateListStateRecord4.c = persistentListE;
                        stateListStateRecord4.d = i2 + 1;
                        z = true;
                        stateListStateRecord4.e++;
                    } else {
                        z = false;
                    }
                }
            }
            SnapshotKt.m(snapshotJ, this);
        } while (!z);
        return ((Boolean) objI).booleanValue();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return b().c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return b().c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return b().c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new StateListIterator(this, 0);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        int i2;
        PersistentList persistentList;
        Snapshot snapshotJ;
        boolean z;
        Object obj = get(i);
        do {
            Object obj2 = SnapshotStateListKt.a;
            synchronized (obj2) {
                StateListStateRecord stateListStateRecord = this.f;
                stateListStateRecord.getClass();
                StateListStateRecord stateListStateRecord2 = (StateListStateRecord) SnapshotKt.i(stateListStateRecord);
                i2 = stateListStateRecord2.d;
                persistentList = stateListStateRecord2.c;
            }
            persistentList.getClass();
            PersistentList persistentListR0 = persistentList.r0(i);
            if (persistentListR0.equals(persistentList)) {
                break;
            }
            StateListStateRecord stateListStateRecord3 = this.f;
            stateListStateRecord3.getClass();
            synchronized (SnapshotKt.c) {
                snapshotJ = SnapshotKt.j();
                StateListStateRecord stateListStateRecord4 = (StateListStateRecord) SnapshotKt.v(stateListStateRecord3, this, snapshotJ);
                synchronized (obj2) {
                    int i3 = stateListStateRecord4.d;
                    if (i3 == i2) {
                        stateListStateRecord4.c = persistentListR0;
                        z = true;
                        stateListStateRecord4.e++;
                        stateListStateRecord4.d = i3 + 1;
                    } else {
                        z = false;
                    }
                }
            }
            SnapshotKt.m(snapshotJ, this);
        } while (!z);
        return obj;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i;
        PersistentList persistentList;
        boolean z;
        Snapshot snapshotJ;
        do {
            Object obj = SnapshotStateListKt.a;
            synchronized (obj) {
                StateListStateRecord stateListStateRecord = this.f;
                stateListStateRecord.getClass();
                StateListStateRecord stateListStateRecord2 = (StateListStateRecord) SnapshotKt.i(stateListStateRecord);
                i = stateListStateRecord2.d;
                persistentList = stateListStateRecord2.c;
            }
            persistentList.getClass();
            PersistentList persistentListRemoveAll = persistentList.removeAll(collection);
            z = false;
            if (Intrinsics.a(persistentListRemoveAll, persistentList)) {
                return false;
            }
            StateListStateRecord stateListStateRecord3 = this.f;
            stateListStateRecord3.getClass();
            synchronized (SnapshotKt.c) {
                snapshotJ = SnapshotKt.j();
                StateListStateRecord stateListStateRecord4 = (StateListStateRecord) SnapshotKt.v(stateListStateRecord3, this, snapshotJ);
                synchronized (obj) {
                    int i2 = stateListStateRecord4.d;
                    if (i2 == i) {
                        stateListStateRecord4.c = persistentListRemoveAll;
                        stateListStateRecord4.e++;
                        stateListStateRecord4.d = i2 + 1;
                        z = true;
                    }
                }
            }
            SnapshotKt.m(snapshotJ, this);
        } while (!z);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(final Collection collection) {
        return h(new Function1<List<Object>, Boolean>() { // from class: androidx.compose.runtime.snapshots.SnapshotStateList.retainAll.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                return Boolean.valueOf(((List) obj).retainAll(collection));
            }
        });
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        int i2;
        PersistentList persistentList;
        Snapshot snapshotJ;
        boolean z;
        Object obj2 = get(i);
        do {
            Object obj3 = SnapshotStateListKt.a;
            synchronized (obj3) {
                StateListStateRecord stateListStateRecord = this.f;
                stateListStateRecord.getClass();
                StateListStateRecord stateListStateRecord2 = (StateListStateRecord) SnapshotKt.i(stateListStateRecord);
                i2 = stateListStateRecord2.d;
                persistentList = stateListStateRecord2.c;
            }
            persistentList.getClass();
            PersistentList persistentList2 = persistentList.set(i, obj);
            if (persistentList2.equals(persistentList)) {
                break;
            }
            StateListStateRecord stateListStateRecord3 = this.f;
            stateListStateRecord3.getClass();
            synchronized (SnapshotKt.c) {
                snapshotJ = SnapshotKt.j();
                StateListStateRecord stateListStateRecord4 = (StateListStateRecord) SnapshotKt.v(stateListStateRecord3, this, snapshotJ);
                synchronized (obj3) {
                    int i3 = stateListStateRecord4.d;
                    if (i3 == i2) {
                        stateListStateRecord4.c = persistentList2;
                        stateListStateRecord4.d = i3 + 1;
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            SnapshotKt.m(snapshotJ, this);
        } while (!z);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return b().c.size();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (i >= 0 && i <= i2 && i2 <= size()) {
            return new SubList(this, i, i2);
        }
        j.x("fromIndex or toIndex are out of bounds");
        return null;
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
    public final ListIterator listIterator(int i) {
        return new StateListIterator(this, i);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0050 */
    @Override // java.util.List
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void add(int r8, java.lang.Object r9) {
        /*
            r7 = this;
        L0:
            java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotStateListKt.a
            monitor-enter(r0)
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = r7.f     // Catch: java.lang.Throwable -> L56
            r1.getClass()     // Catch: java.lang.Throwable -> L56
            androidx.compose.runtime.snapshots.StateRecord r1 = androidx.compose.runtime.snapshots.SnapshotKt.i(r1)     // Catch: java.lang.Throwable -> L56
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1     // Catch: java.lang.Throwable -> L56
            int r2 = r1.d     // Catch: java.lang.Throwable -> L56
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r1.c     // Catch: java.lang.Throwable -> L56
            monitor-exit(r0)
            r1.getClass()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r3 = r1.add(r8, r9)
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L21
            goto L4f
        L21:
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = r7.f
            r1.getClass()
            java.lang.Object r4 = androidx.compose.runtime.snapshots.SnapshotKt.c
            monitor-enter(r4)
            androidx.compose.runtime.snapshots.Snapshot r5 = androidx.compose.runtime.snapshots.SnapshotKt.j()     // Catch: java.lang.Throwable -> L50
            androidx.compose.runtime.snapshots.StateRecord r1 = androidx.compose.runtime.snapshots.SnapshotKt.v(r1, r7, r5)     // Catch: java.lang.Throwable -> L50
            androidx.compose.runtime.snapshots.SnapshotStateList$StateListStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord) r1     // Catch: java.lang.Throwable -> L50
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L50
            int r6 = r1.d     // Catch: java.lang.Throwable -> L45
            if (r6 != r2) goto L47
            r1.c = r3     // Catch: java.lang.Throwable -> L45
            int r2 = r1.e     // Catch: java.lang.Throwable -> L45
            r3 = 1
            int r2 = r2 + r3
            r1.e = r2     // Catch: java.lang.Throwable -> L45
            int r6 = r6 + 1
            r1.d = r6     // Catch: java.lang.Throwable -> L45
            goto L48
        L45:
            r7 = move-exception
            goto L52
        L47:
            r3 = 0
        L48:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L50
            monitor-exit(r4)
            androidx.compose.runtime.snapshots.SnapshotKt.m(r5, r7)
            if (r3 == 0) goto L0
        L4f:
            return
        L50:
            r7 = move-exception
            goto L54
        L52:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L50
            throw r7     // Catch: java.lang.Throwable -> L50
        L54:
            monitor-exit(r4)
            throw r7
        L56:
            r7 = move-exception
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotStateList.add(int, java.lang.Object):void");
    }

    @Override // java.util.List
    public final boolean addAll(final int i, final Collection collection) {
        return h(new Function1<List<Object>, Boolean>() { // from class: androidx.compose.runtime.snapshots.SnapshotStateList.addAll.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                return Boolean.valueOf(((List) obj).addAll(i, collection));
            }
        });
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i;
        PersistentList persistentList;
        boolean z;
        Snapshot snapshotJ;
        do {
            Object obj2 = SnapshotStateListKt.a;
            synchronized (obj2) {
                StateListStateRecord stateListStateRecord = this.f;
                stateListStateRecord.getClass();
                StateListStateRecord stateListStateRecord2 = (StateListStateRecord) SnapshotKt.i(stateListStateRecord);
                i = stateListStateRecord2.d;
                persistentList = stateListStateRecord2.c;
            }
            persistentList.getClass();
            PersistentList persistentListRemove = persistentList.remove(obj);
            z = false;
            if (Intrinsics.a(persistentListRemove, persistentList)) {
                return false;
            }
            StateListStateRecord stateListStateRecord3 = this.f;
            stateListStateRecord3.getClass();
            synchronized (SnapshotKt.c) {
                snapshotJ = SnapshotKt.j();
                StateListStateRecord stateListStateRecord4 = (StateListStateRecord) SnapshotKt.v(stateListStateRecord3, this, snapshotJ);
                synchronized (obj2) {
                    int i2 = stateListStateRecord4.d;
                    if (i2 == i) {
                        stateListStateRecord4.c = persistentListRemove;
                        stateListStateRecord4.e++;
                        stateListStateRecord4.d = i2 + 1;
                        z = true;
                    }
                }
            }
            SnapshotKt.m(snapshotJ, this);
        } while (!z);
        return true;
    }
}
