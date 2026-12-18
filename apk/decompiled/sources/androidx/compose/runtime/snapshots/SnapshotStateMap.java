package androidx.compose.runtime.snapshots;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap;
import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\b\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u0001\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "K", "V", "Landroidx/compose/runtime/snapshots/StateObject;", "", "StateMapStateRecord", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@Stable
@SourceDebugExtension
public final class SnapshotStateMap<K, V> implements StateObject, Map<K, V>, KMutableMap {
    public StateMapStateRecord f = new StateMapStateRecord(PersistentHashMap.j);
    public final Set g = new SnapshotMapEntrySet(this);
    public final Set h = new SnapshotMapKeySet(this);
    public final Collection i = new SnapshotMapValueSet(this);

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateMap$StateMapStateRecord;", "K", "V", "Landroidx/compose/runtime/snapshots/StateRecord;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class StateMapStateRecord<K, V> extends StateRecord {
        public PersistentMap c;
        public int d;

        public StateMapStateRecord(PersistentMap persistentMap) {
            this.c = persistentMap;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public final void a(StateRecord stateRecord) {
            stateRecord.getClass();
            StateMapStateRecord stateMapStateRecord = (StateMapStateRecord) stateRecord;
            synchronized (SnapshotStateMapKt.a) {
                this.c = stateMapStateRecord.c;
                this.d = stateMapStateRecord.d;
            }
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public final StateRecord b() {
            return new StateMapStateRecord(this.c);
        }
    }

    public final StateMapStateRecord a() {
        StateMapStateRecord stateMapStateRecord = this.f;
        stateMapStateRecord.getClass();
        return (StateMapStateRecord) SnapshotKt.s(stateMapStateRecord, this);
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final void c(StateRecord stateRecord) {
        stateRecord.getClass();
        this.f = (StateMapStateRecord) stateRecord;
    }

    @Override // java.util.Map
    public final void clear() {
        Snapshot snapshotJ;
        StateMapStateRecord stateMapStateRecord = this.f;
        stateMapStateRecord.getClass();
        StateMapStateRecord stateMapStateRecord2 = (StateMapStateRecord) SnapshotKt.i(stateMapStateRecord);
        PersistentHashMap persistentHashMap = PersistentHashMap.j;
        if (persistentHashMap != stateMapStateRecord2.c) {
            StateMapStateRecord stateMapStateRecord3 = this.f;
            stateMapStateRecord3.getClass();
            synchronized (SnapshotKt.c) {
                snapshotJ = SnapshotKt.j();
                StateMapStateRecord stateMapStateRecord4 = (StateMapStateRecord) SnapshotKt.v(stateMapStateRecord3, this, snapshotJ);
                synchronized (SnapshotStateMapKt.a) {
                    stateMapStateRecord4.c = persistentHashMap;
                    stateMapStateRecord4.d++;
                }
            }
            SnapshotKt.m(snapshotJ, this);
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return a().c.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return a().c.containsValue(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.g;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final StateRecord g() {
        return this.f;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return a().c.get(obj);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return a().c.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.h;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        PersistentMap persistentMap;
        int i;
        V vPut;
        Snapshot snapshotJ;
        boolean z;
        do {
            Object obj3 = SnapshotStateMapKt.a;
            synchronized (obj3) {
                StateMapStateRecord stateMapStateRecord = this.f;
                stateMapStateRecord.getClass();
                StateMapStateRecord stateMapStateRecord2 = (StateMapStateRecord) SnapshotKt.i(stateMapStateRecord);
                persistentMap = stateMapStateRecord2.c;
                i = stateMapStateRecord2.d;
            }
            persistentMap.getClass();
            PersistentMap.Builder builder = persistentMap.builder();
            vPut = builder.put(obj, obj2);
            PersistentMap persistentMapBuild = builder.build();
            if (Intrinsics.a(persistentMapBuild, persistentMap)) {
                break;
            }
            StateMapStateRecord stateMapStateRecord3 = this.f;
            stateMapStateRecord3.getClass();
            synchronized (SnapshotKt.c) {
                snapshotJ = SnapshotKt.j();
                StateMapStateRecord stateMapStateRecord4 = (StateMapStateRecord) SnapshotKt.v(stateMapStateRecord3, this, snapshotJ);
                synchronized (obj3) {
                    int i2 = stateMapStateRecord4.d;
                    if (i2 == i) {
                        stateMapStateRecord4.c = persistentMapBuild;
                        stateMapStateRecord4.d = i2 + 1;
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            SnapshotKt.m(snapshotJ, this);
        } while (!z);
        return vPut;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0051 */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void putAll(java.util.Map r8) {
        /*
            r7 = this;
        L0:
            java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotStateMapKt.a
            monitor-enter(r0)
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r1 = r7.f     // Catch: java.lang.Throwable -> L58
            r1.getClass()     // Catch: java.lang.Throwable -> L58
            androidx.compose.runtime.snapshots.StateRecord r1 = androidx.compose.runtime.snapshots.SnapshotKt.i(r1)     // Catch: java.lang.Throwable -> L58
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r1 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r1     // Catch: java.lang.Throwable -> L58
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r2 = r1.c     // Catch: java.lang.Throwable -> L58
            int r1 = r1.d     // Catch: java.lang.Throwable -> L58
            monitor-exit(r0)
            r2.getClass()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap$Builder r3 = r2.builder()
            r3.putAll(r8)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r3 = r3.build()
            boolean r2 = kotlin.jvm.internal.Intrinsics.a(r3, r2)
            if (r2 != 0) goto L57
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r2 = r7.f
            r2.getClass()
            java.lang.Object r4 = androidx.compose.runtime.snapshots.SnapshotKt.c
            monitor-enter(r4)
            androidx.compose.runtime.snapshots.Snapshot r5 = androidx.compose.runtime.snapshots.SnapshotKt.j()     // Catch: java.lang.Throwable -> L51
            androidx.compose.runtime.snapshots.StateRecord r2 = androidx.compose.runtime.snapshots.SnapshotKt.v(r2, r7, r5)     // Catch: java.lang.Throwable -> L51
            androidx.compose.runtime.snapshots.SnapshotStateMap$StateMapStateRecord r2 = (androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord) r2     // Catch: java.lang.Throwable -> L51
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L51
            int r6 = r2.d     // Catch: java.lang.Throwable -> L46
            if (r6 != r1) goto L48
            r2.c = r3     // Catch: java.lang.Throwable -> L46
            int r6 = r6 + 1
            r2.d = r6     // Catch: java.lang.Throwable -> L46
            r1 = 1
            goto L49
        L46:
            r7 = move-exception
            goto L53
        L48:
            r1 = 0
        L49:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L51
            monitor-exit(r4)
            androidx.compose.runtime.snapshots.SnapshotKt.m(r5, r7)
            if (r1 == 0) goto L0
            goto L57
        L51:
            r7 = move-exception
            goto L55
        L53:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L51
            throw r7     // Catch: java.lang.Throwable -> L51
        L55:
            monitor-exit(r4)
            throw r7
        L57:
            return
        L58:
            r7 = move-exception
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotStateMap.putAll(java.util.Map):void");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        PersistentMap persistentMap;
        int i;
        V vRemove;
        Snapshot snapshotJ;
        boolean z;
        do {
            Object obj2 = SnapshotStateMapKt.a;
            synchronized (obj2) {
                StateMapStateRecord stateMapStateRecord = this.f;
                stateMapStateRecord.getClass();
                StateMapStateRecord stateMapStateRecord2 = (StateMapStateRecord) SnapshotKt.i(stateMapStateRecord);
                persistentMap = stateMapStateRecord2.c;
                i = stateMapStateRecord2.d;
            }
            persistentMap.getClass();
            PersistentMap.Builder builder = persistentMap.builder();
            vRemove = builder.remove(obj);
            PersistentMap persistentMapBuild = builder.build();
            if (Intrinsics.a(persistentMapBuild, persistentMap)) {
                break;
            }
            StateMapStateRecord stateMapStateRecord3 = this.f;
            stateMapStateRecord3.getClass();
            synchronized (SnapshotKt.c) {
                snapshotJ = SnapshotKt.j();
                StateMapStateRecord stateMapStateRecord4 = (StateMapStateRecord) SnapshotKt.v(stateMapStateRecord3, this, snapshotJ);
                synchronized (obj2) {
                    int i2 = stateMapStateRecord4.d;
                    if (i2 == i) {
                        stateMapStateRecord4.c = persistentMapBuild;
                        stateMapStateRecord4.d = i2 + 1;
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            SnapshotKt.m(snapshotJ, this);
        } while (!z);
        return vRemove;
    }

    @Override // java.util.Map
    public final int size() {
        return a().c.size();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.i;
    }
}
