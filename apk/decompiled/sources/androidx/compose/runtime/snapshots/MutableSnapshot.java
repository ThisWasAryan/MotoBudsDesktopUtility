package androidx.compose.runtime.snapshots;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.IdentityArraySet;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/snapshots/MutableSnapshot;", "Landroidx/compose/runtime/snapshots/Snapshot;", "Companion", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class MutableSnapshot extends Snapshot {
    public static final int[] n = new int[0];
    public final Function1 e;
    public final Function1 f;
    public int g;
    public IdentityArraySet h;
    public ArrayList i;
    public SnapshotIdSet j;
    public int[] k;
    public int l;
    public boolean m;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/runtime/snapshots/MutableSnapshot$Companion;", "", "", "EmptyIntArray", "[I", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public MutableSnapshot(int i, SnapshotIdSet snapshotIdSet, Function1 function1, Function1 function2) {
        super(i, snapshotIdSet);
        this.e = function1;
        this.f = function2;
        this.j = SnapshotIdSet.j;
        this.k = n;
        this.l = 1;
    }

    public MutableSnapshot A(Function1 function1, Function1 function2) {
        NestedMutableSnapshot nestedMutableSnapshot;
        if (this.c) {
            j.x("Cannot use a disposed snapshot");
            return null;
        }
        if (this.m && this.d < 0) {
            j.m("Unsupported operation on a disposed or applied snapshot");
            return null;
        }
        y(getB());
        Object obj = SnapshotKt.c;
        synchronized (obj) {
            int i = SnapshotKt.e;
            SnapshotKt.e = i + 1;
            SnapshotKt.d = SnapshotKt.d.h(i);
            SnapshotIdSet a = getA();
            r(a.h(i));
            nestedMutableSnapshot = new NestedMutableSnapshot(i, SnapshotKt.e(a, getB() + 1, i), SnapshotKt.k(function1, this.e, true), SnapshotKt.b(function2, this.f), this);
        }
        if (this.m || this.c) {
            return nestedMutableSnapshot;
        }
        int b = getB();
        synchronized (obj) {
            int i2 = SnapshotKt.e;
            SnapshotKt.e = i2 + 1;
            q(i2);
            SnapshotKt.d = SnapshotKt.d.h(getB());
        }
        r(SnapshotKt.e(getA(), b + 1, getB()));
        return nestedMutableSnapshot;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final void b() {
        SnapshotKt.d = SnapshotKt.d.c(getB()).b(this.j);
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void c() {
        if (this.c) {
            return;
        }
        super.c();
        l();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: f, reason: from getter */
    public final Function1 getE() {
        return this.e;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public boolean g() {
        return false;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: h, reason: from getter */
    public int getG() {
        return this.g;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: i, reason: from getter */
    public final Function1 getF() {
        return this.f;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void k() {
        this.l++;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void l() {
        int i = this.l;
        if (i <= 0) {
            j.x("no pending nested snapshots");
            return;
        }
        int i2 = i - 1;
        this.l = i2;
        if (i2 != 0 || this.m) {
            return;
        }
        IdentityArraySet h = getH();
        if (h != null) {
            if (this.m) {
                j.m("Unsupported operation on a snapshot that has been applied");
                return;
            }
            z(null);
            int b = getB();
            Object[] objArr = h.g;
            int i3 = h.f;
            for (int i4 = 0; i4 < i3; i4++) {
                Object obj = objArr[i4];
                obj.getClass();
                for (StateRecord stateRecordG = ((StateObject) obj).g(); stateRecordG != null; stateRecordG = stateRecordG.b) {
                    int i5 = stateRecordG.a;
                    if (i5 == b || CollectionsKt.p(this.j, Integer.valueOf(i5))) {
                        stateRecordG.a = 0;
                    }
                }
            }
        }
        a();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void m() {
        if (this.m || this.c) {
            return;
        }
        u();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void n(StateObject stateObject) {
        IdentityArraySet h = getH();
        if (h == null) {
            h = new IdentityArraySet();
            z(h);
        }
        h.add(stateObject);
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final void o() {
        int length = this.k.length;
        for (int i = 0; i < length; i++) {
            SnapshotKt.t(this.k[i]);
        }
        int i2 = this.d;
        if (i2 >= 0) {
            SnapshotKt.t(i2);
            this.d = -1;
        }
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void s(int i) {
        this.g = i;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public Snapshot t(Function1 function1) {
        NestedReadonlySnapshot nestedReadonlySnapshot;
        if (this.c) {
            j.x("Cannot use a disposed snapshot");
            return null;
        }
        if (this.m && this.d < 0) {
            j.m("Unsupported operation on a disposed or applied snapshot");
            return null;
        }
        int b = getB();
        y(getB());
        Object obj = SnapshotKt.c;
        synchronized (obj) {
            int i = SnapshotKt.e;
            SnapshotKt.e = i + 1;
            SnapshotKt.d = SnapshotKt.d.h(i);
            nestedReadonlySnapshot = new NestedReadonlySnapshot(i, SnapshotKt.e(getA(), b + 1, i), function1, this);
        }
        if (this.m || this.c) {
            return nestedReadonlySnapshot;
        }
        int b2 = getB();
        synchronized (obj) {
            int i2 = SnapshotKt.e;
            SnapshotKt.e = i2 + 1;
            q(i2);
            SnapshotKt.d = SnapshotKt.d.h(getB());
        }
        r(SnapshotKt.e(getA(), b2 + 1, getB()));
        return nestedReadonlySnapshot;
    }

    public final void u() {
        y(getB());
        if (this.m || this.c) {
            return;
        }
        int b = getB();
        synchronized (SnapshotKt.c) {
            int i = SnapshotKt.e;
            SnapshotKt.e = i + 1;
            q(i);
            SnapshotKt.d = SnapshotKt.d.h(getB());
        }
        r(SnapshotKt.e(getA(), b + 1, getB()));
    }

    public SnapshotApplyResult v() {
        HashMap mapC;
        IdentityArraySet identityArraySet;
        IdentityArraySet h = getH();
        if (h != null) {
            AtomicReference atomicReference = SnapshotKt.j;
            mapC = SnapshotKt.c((MutableSnapshot) atomicReference.get(), this, SnapshotKt.d.c(((GlobalSnapshot) atomicReference.get()).b));
        } else {
            mapC = null;
        }
        List list = EmptyList.f;
        synchronized (SnapshotKt.c) {
            try {
                SnapshotKt.d(this);
                if (h == null || h.f == 0) {
                    b();
                    GlobalSnapshot globalSnapshot = (GlobalSnapshot) SnapshotKt.j.get();
                    SnapshotKt.u(globalSnapshot, SnapshotKt$emptyLambda$1.g);
                    identityArraySet = globalSnapshot.h;
                    if (identityArraySet == null || identityArraySet.isEmpty()) {
                        identityArraySet = null;
                    } else {
                        list = SnapshotKt.h;
                    }
                } else {
                    GlobalSnapshot globalSnapshot2 = (GlobalSnapshot) SnapshotKt.j.get();
                    SnapshotApplyResult snapshotApplyResultX = x(SnapshotKt.e, mapC, SnapshotKt.d.c(globalSnapshot2.b));
                    if (!snapshotApplyResultX.equals(SnapshotApplyResult.Success.a)) {
                        return snapshotApplyResultX;
                    }
                    b();
                    SnapshotKt.u(globalSnapshot2, SnapshotKt$emptyLambda$1.g);
                    identityArraySet = globalSnapshot2.h;
                    z(null);
                    globalSnapshot2.h = null;
                    list = SnapshotKt.h;
                }
                this.m = true;
                if (identityArraySet != null && !identityArraySet.isEmpty()) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        ((Function2) list.get(i)).invoke(identityArraySet, this);
                    }
                }
                if (h != null && !h.isEmpty()) {
                    int size2 = list.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((Function2) list.get(i2)).invoke(h, this);
                    }
                }
                synchronized (SnapshotKt.c) {
                    try {
                        o();
                        SnapshotKt.g();
                        if (identityArraySet != null) {
                            Object[] objArr = identityArraySet.g;
                            int i3 = identityArraySet.f;
                            for (int i4 = 0; i4 < i3; i4++) {
                                Object obj = objArr[i4];
                                obj.getClass();
                                SnapshotKt.p((StateObject) obj);
                            }
                        }
                        if (h != null) {
                            Object[] objArr2 = h.g;
                            int i5 = h.f;
                            for (int i6 = 0; i6 < i5; i6++) {
                                Object obj2 = objArr2[i6];
                                obj2.getClass();
                                SnapshotKt.p((StateObject) obj2);
                            }
                        }
                        ArrayList arrayList = this.i;
                        if (arrayList != null) {
                            int size3 = arrayList.size();
                            for (int i7 = 0; i7 < size3; i7++) {
                                SnapshotKt.p((StateObject) arrayList.get(i7));
                            }
                        }
                        this.i = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return SnapshotApplyResult.Success.a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public IdentityArraySet getH() {
        return this.h;
    }

    public final SnapshotApplyResult x(int i, HashMap map, SnapshotIdSet snapshotIdSet) {
        StateRecord stateRecordR;
        SnapshotIdSet snapshotIdSet2;
        StateRecord stateRecordJ;
        SnapshotIdSet snapshotIdSetG = getA().h(getB()).g(this.j);
        IdentityArraySet h = getH();
        h.getClass();
        Object[] objArr = h.g;
        int i2 = h.f;
        int i3 = 0;
        ArrayList arrayList = null;
        ArrayList arrayListP = null;
        while (i3 < i2) {
            Object obj = objArr[i3];
            obj.getClass();
            StateObject stateObject = (StateObject) obj;
            StateRecord stateRecordG = stateObject.g();
            StateRecord stateRecordR2 = SnapshotKt.r(stateRecordG, i, snapshotIdSet);
            if (stateRecordR2 == null || (stateRecordR = SnapshotKt.r(stateRecordG, getB(), snapshotIdSetG)) == null || stateRecordR2.equals(stateRecordR)) {
                snapshotIdSet2 = snapshotIdSetG;
            } else {
                snapshotIdSet2 = snapshotIdSetG;
                StateRecord stateRecordR3 = SnapshotKt.r(stateRecordG, getB(), getA());
                if (stateRecordR3 == null) {
                    SnapshotKt.q();
                    throw null;
                }
                if (map == null || (stateRecordJ = (StateRecord) map.get(stateRecordR2)) == null) {
                    stateRecordJ = stateObject.j(stateRecordR, stateRecordR2, stateRecordR3);
                }
                if (stateRecordJ == null) {
                    return new SnapshotApplyResult.Failure();
                }
                if (!stateRecordJ.equals(stateRecordR3)) {
                    if (stateRecordJ.equals(stateRecordR2)) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(new Pair(stateObject, stateRecordR2.b()));
                        if (arrayListP == null) {
                            arrayListP = new ArrayList();
                        }
                        arrayListP.add(stateObject);
                    } else {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(!stateRecordJ.equals(stateRecordR) ? new Pair(stateObject, stateRecordJ) : new Pair(stateObject, stateRecordR.b()));
                    }
                }
            }
            i3++;
            snapshotIdSetG = snapshotIdSet2;
        }
        if (arrayList != null) {
            u();
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                Pair pair = (Pair) arrayList.get(i4);
                StateObject stateObject2 = (StateObject) pair.f;
                StateRecord stateRecord = (StateRecord) pair.g;
                stateRecord.a = getB();
                synchronized (SnapshotKt.c) {
                    stateRecord.b = stateObject2.g();
                    stateObject2.c(stateRecord);
                }
            }
        }
        if (arrayListP != null) {
            int size2 = arrayListP.size();
            for (int i5 = 0; i5 < size2; i5++) {
                h.remove((StateObject) arrayListP.get(i5));
            }
            ArrayList arrayList2 = this.i;
            if (arrayList2 != null) {
                arrayListP = CollectionsKt.P(arrayList2, arrayListP);
            }
            this.i = arrayListP;
        }
        return SnapshotApplyResult.Success.a;
    }

    public final void y(int i) {
        synchronized (SnapshotKt.c) {
            this.j = this.j.h(i);
        }
    }

    public void z(IdentityArraySet identityArraySet) {
        this.h = identityArraySet;
    }
}
