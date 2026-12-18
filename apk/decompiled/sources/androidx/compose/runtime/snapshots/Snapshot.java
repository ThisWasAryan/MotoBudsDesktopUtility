package androidx.compose.runtime.snapshots;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.SnapshotThreadLocal;
import androidx.compose.runtime.collection.IdentityArraySet;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.f;
import defpackage.j;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0004\u0003\u0004\u0005\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/runtime/snapshots/Snapshot;", "", "Companion", "Landroidx/compose/runtime/snapshots/MutableSnapshot;", "Landroidx/compose/runtime/snapshots/NestedReadonlySnapshot;", "Landroidx/compose/runtime/snapshots/ReadonlySnapshot;", "Landroidx/compose/runtime/snapshots/TransparentObserverSnapshot;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class Snapshot {
    public SnapshotIdSet a;
    public int b;
    public boolean c;
    public int d;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/runtime/snapshots/Snapshot$Companion;", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
        public static Snapshot a() {
            return SnapshotKt.h((Snapshot) SnapshotKt.b.a(), null, false);
        }

        public static Object b(Function0 function0, Function1 function1) {
            Snapshot transparentObserverMutableSnapshot;
            if (function1 == null) {
                return function0.invoke();
            }
            Snapshot snapshot = (Snapshot) SnapshotKt.b.a();
            if (snapshot == null || (snapshot instanceof MutableSnapshot)) {
                transparentObserverMutableSnapshot = new TransparentObserverMutableSnapshot(snapshot instanceof MutableSnapshot ? (MutableSnapshot) snapshot : null, function1, null, true, false);
            } else {
                if (function1 == null) {
                    return function0.invoke();
                }
                transparentObserverMutableSnapshot = snapshot.t(function1);
            }
            try {
                Snapshot snapshotJ = transparentObserverMutableSnapshot.j();
                try {
                    Object objInvoke = function0.invoke();
                    Snapshot.p(snapshotJ);
                    transparentObserverMutableSnapshot.c();
                    return objInvoke;
                } catch (Throwable th) {
                    Snapshot.p(snapshotJ);
                    throw th;
                }
            } catch (Throwable th2) {
                transparentObserverMutableSnapshot.c();
                throw th2;
            }
        }

        public static f c(Function2 function2) {
            Function1 function1 = SnapshotKt.a;
            SnapshotKt.f(SnapshotKt$emptyLambda$1.g);
            synchronized (SnapshotKt.c) {
                SnapshotKt.h = CollectionsKt.O(function2, SnapshotKt.h);
            }
            return new f(13, function2);
        }

        public static void d() {
            boolean z;
            synchronized (SnapshotKt.c) {
                IdentityArraySet identityArraySet = ((GlobalSnapshot) SnapshotKt.j.get()).h;
                z = false;
                if (identityArraySet != null && identityArraySet.e()) {
                    z = true;
                }
            }
            if (z) {
                SnapshotKt.a();
            }
        }

        public static MutableSnapshot e(Function1 function1, Function1 function2) {
            MutableSnapshot mutableSnapshotA;
            Snapshot snapshotJ = SnapshotKt.j();
            MutableSnapshot mutableSnapshot = snapshotJ instanceof MutableSnapshot ? (MutableSnapshot) snapshotJ : null;
            if (mutableSnapshot != null && (mutableSnapshotA = mutableSnapshot.A(function1, function2)) != null) {
                return mutableSnapshotA;
            }
            j.m("Cannot create a mutable snapshot of an read-only snapshot");
            return null;
        }
    }

    public Snapshot(int i, SnapshotIdSet snapshotIdSet) {
        int iA;
        int iA2;
        this.a = snapshotIdSet;
        this.b = i;
        if (i != 0) {
            SnapshotIdSet a = getA();
            Function1 function1 = SnapshotKt.a;
            int i2 = a.h;
            int[] iArr = a.i;
            if (iArr != null) {
                i = iArr[0];
            } else {
                long j = a.g;
                if (j != 0) {
                    iA2 = SnapshotIdSetKt.a(j);
                } else {
                    long j2 = a.f;
                    if (j2 != 0) {
                        i2 += 64;
                        iA2 = SnapshotIdSetKt.a(j2);
                    }
                }
                i = iA2 + i2;
            }
            synchronized (SnapshotKt.c) {
                iA = SnapshotKt.f.a(i);
            }
        } else {
            iA = -1;
        }
        this.d = iA;
    }

    public static void p(Snapshot snapshot) {
        SnapshotKt.b.b(snapshot);
    }

    public final void a() {
        synchronized (SnapshotKt.c) {
            b();
            o();
        }
    }

    public void b() {
        SnapshotKt.d = SnapshotKt.d.c(getB());
    }

    public void c() {
        this.c = true;
        synchronized (SnapshotKt.c) {
            int i = this.d;
            if (i >= 0) {
                SnapshotKt.t(i);
                this.d = -1;
            }
        }
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public int getB() {
        return this.b;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public SnapshotIdSet getA() {
        return this.a;
    }

    /* JADX INFO: renamed from: f */
    public abstract Function1 getE();

    public abstract boolean g();

    /* JADX INFO: renamed from: h */
    public int getG() {
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public abstract Function1 getF();

    public final Snapshot j() {
        SnapshotThreadLocal snapshotThreadLocal = SnapshotKt.b;
        Snapshot snapshot = (Snapshot) snapshotThreadLocal.a();
        snapshotThreadLocal.b(this);
        return snapshot;
    }

    public abstract void k();

    public abstract void l();

    public abstract void m();

    public abstract void n(StateObject stateObject);

    public void o() {
        int i = this.d;
        if (i >= 0) {
            SnapshotKt.t(i);
            this.d = -1;
        }
    }

    public void q(int i) {
        this.b = i;
    }

    public void r(SnapshotIdSet snapshotIdSet) {
        this.a = snapshotIdSet;
    }

    public void s(int i) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public abstract Snapshot t(Function1 function1);
}
