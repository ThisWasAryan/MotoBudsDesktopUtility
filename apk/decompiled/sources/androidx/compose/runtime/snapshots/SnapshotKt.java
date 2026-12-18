package androidx.compose.runtime.snapshots;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.AtomicInt;
import androidx.compose.runtime.SnapshotThreadLocal;
import androidx.compose.runtime.WeakReference;
import androidx.compose.runtime.collection.IdentityArraySet;
import defpackage.j;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"runtime_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SnapshotKt {
    public static final Function1 a = null;
    public static final SnapshotThreadLocal b = new SnapshotThreadLocal();
    public static final Object c = new Object();
    public static SnapshotIdSet d;
    public static int e;
    public static final SnapshotDoubleIndexHeap f;
    public static final SnapshotWeakSet g;
    public static List h;
    public static List i;
    public static final AtomicReference j;
    public static final Snapshot k;
    public static final AtomicInt l;

    static {
        SnapshotIdSet snapshotIdSet = SnapshotIdSet.j;
        d = snapshotIdSet;
        e = 1;
        SnapshotDoubleIndexHeap snapshotDoubleIndexHeap = new SnapshotDoubleIndexHeap();
        snapshotDoubleIndexHeap.b = new int[16];
        snapshotDoubleIndexHeap.c = new int[16];
        int[] iArr = new int[16];
        int i2 = 0;
        while (i2 < 16) {
            int i3 = i2 + 1;
            iArr[i2] = i3;
            i2 = i3;
        }
        snapshotDoubleIndexHeap.d = iArr;
        f = snapshotDoubleIndexHeap;
        SnapshotWeakSet snapshotWeakSet = new SnapshotWeakSet();
        snapshotWeakSet.b = new int[16];
        snapshotWeakSet.c = new WeakReference[16];
        g = snapshotWeakSet;
        EmptyList emptyList = EmptyList.f;
        h = emptyList;
        i = emptyList;
        int i4 = e;
        e = i4 + 1;
        GlobalSnapshot globalSnapshot = new GlobalSnapshot(i4, snapshotIdSet);
        d = d.h(globalSnapshot.b);
        AtomicReference atomicReference = new AtomicReference(globalSnapshot);
        j = atomicReference;
        k = (Snapshot) atomicReference.get();
        l = new AtomicInt(0);
    }

    public static final void a() {
        f(SnapshotKt$advanceGlobalSnapshot$3.g);
    }

    public static final Function1 b(final Function1 function1, final Function1 function2) {
        if (function1 == null || function2 == null || function1.equals(function2)) {
            return function1 == null ? function2 : function1;
        }
        return new Function1<Object, Unit>() { // from class: androidx.compose.runtime.snapshots.SnapshotKt$mergedWriteObserver$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                function1.i(obj);
                function2.i(obj);
                return Unit.a;
            }
        };
    }

    public static final HashMap c(MutableSnapshot mutableSnapshot, MutableSnapshot mutableSnapshot2, SnapshotIdSet snapshotIdSet) {
        StateRecord stateRecordR;
        IdentityArraySet identityArraySetW = mutableSnapshot2.getH();
        int b2 = mutableSnapshot.getB();
        if (identityArraySetW != null) {
            SnapshotIdSet snapshotIdSetG = mutableSnapshot2.getA().h(mutableSnapshot2.getB()).g(mutableSnapshot2.j);
            Object[] objArr = identityArraySetW.g;
            int i2 = identityArraySetW.f;
            HashMap map = null;
            for (int i3 = 0; i3 < i2; i3++) {
                Object obj = objArr[i3];
                obj.getClass();
                StateObject stateObject = (StateObject) obj;
                StateRecord stateRecordG = stateObject.g();
                StateRecord stateRecordR2 = r(stateRecordG, b2, snapshotIdSet);
                if (stateRecordR2 != null && (stateRecordR = r(stateRecordG, b2, snapshotIdSetG)) != null && !stateRecordR2.equals(stateRecordR)) {
                    StateRecord stateRecordR3 = r(stateRecordG, mutableSnapshot2.getB(), mutableSnapshot2.getA());
                    if (stateRecordR3 == null) {
                        q();
                        throw null;
                    }
                    StateRecord stateRecordJ = stateObject.j(stateRecordR, stateRecordR2, stateRecordR3);
                    if (stateRecordJ != null) {
                        if (map == null) {
                            map = new HashMap();
                        }
                        map.put(stateRecordR2, stateRecordJ);
                        map = map;
                    }
                }
            }
            return map;
        }
        return null;
    }

    public static final void d(Snapshot snapshot) {
        int i2;
        if (d.e(snapshot.getB())) {
            return;
        }
        StringBuilder sb = new StringBuilder("Snapshot is not open: id=");
        sb.append(snapshot.getB());
        sb.append(", disposed=");
        sb.append(snapshot.c);
        sb.append(", applied=");
        MutableSnapshot mutableSnapshot = snapshot instanceof MutableSnapshot ? (MutableSnapshot) snapshot : null;
        sb.append(mutableSnapshot != null ? Boolean.valueOf(mutableSnapshot.m) : "read-only");
        sb.append(", lowestPin=");
        synchronized (c) {
            SnapshotDoubleIndexHeap snapshotDoubleIndexHeap = f;
            i2 = snapshotDoubleIndexHeap.a > 0 ? snapshotDoubleIndexHeap.b[0] : -1;
        }
        j.u(i2, sb);
    }

    public static final SnapshotIdSet e(SnapshotIdSet snapshotIdSet, int i2, int i3) {
        while (i2 < i3) {
            snapshotIdSet = snapshotIdSet.h(i2);
            i2++;
        }
        return snapshotIdSet;
    }

    public static final Object f(Function1 function1) {
        Object obj;
        IdentityArraySet identityArraySet;
        Object objU;
        Snapshot snapshot = k;
        snapshot.getClass();
        synchronized (c) {
            try {
                obj = j.get();
                identityArraySet = ((GlobalSnapshot) obj).h;
                if (identityArraySet != null) {
                    l.addAndGet(1);
                }
                objU = u((Snapshot) obj, function1);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (identityArraySet != null) {
            try {
                List list = h;
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((Function2) list.get(i2)).invoke(identityArraySet, obj);
                }
                l.addAndGet(-1);
            } catch (Throwable th2) {
                l.addAndGet(-1);
                throw th2;
            }
        }
        synchronized (c) {
            g();
            if (identityArraySet != null) {
                Object[] objArr = identityArraySet.g;
                int i3 = identityArraySet.f;
                for (int i4 = 0; i4 < i3; i4++) {
                    Object obj2 = objArr[i4];
                    obj2.getClass();
                    p((StateObject) obj2);
                }
            }
        }
        return objU;
    }

    public static final void g() {
        SnapshotWeakSet snapshotWeakSet = g;
        int i2 = snapshotWeakSet.a;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            WeakReference weakReference = snapshotWeakSet.c[i3];
            Object obj = weakReference != null ? weakReference.get() : null;
            if (obj != null && o((StateObject) obj)) {
                if (i4 != i3) {
                    snapshotWeakSet.c[i4] = weakReference;
                    int[] iArr = snapshotWeakSet.b;
                    iArr[i4] = iArr[i3];
                }
                i4++;
            }
            i3++;
        }
        for (int i5 = i4; i5 < i2; i5++) {
            snapshotWeakSet.c[i5] = null;
            snapshotWeakSet.b[i5] = 0;
        }
        if (i4 != i2) {
            snapshotWeakSet.a = i4;
        }
    }

    public static final Snapshot h(Snapshot snapshot, Function1 function1, boolean z) {
        boolean z2 = snapshot instanceof MutableSnapshot;
        if (z2 || snapshot == null) {
            return new TransparentObserverMutableSnapshot(z2 ? (MutableSnapshot) snapshot : null, function1, null, false, z);
        }
        return new TransparentObserverSnapshot(snapshot, function1, z);
    }

    public static final StateRecord i(StateRecord stateRecord) {
        StateRecord stateRecordR;
        Snapshot snapshotJ = j();
        StateRecord stateRecordR2 = r(stateRecord, snapshotJ.getB(), snapshotJ.getA());
        if (stateRecordR2 != null) {
            return stateRecordR2;
        }
        synchronized (c) {
            Snapshot snapshotJ2 = j();
            stateRecordR = r(stateRecord, snapshotJ2.getB(), snapshotJ2.getA());
        }
        if (stateRecordR != null) {
            return stateRecordR;
        }
        q();
        throw null;
    }

    public static final Snapshot j() {
        Snapshot snapshot = (Snapshot) b.a();
        return snapshot == null ? (Snapshot) j.get() : snapshot;
    }

    public static final Function1 k(final Function1 function1, final Function1 function2, boolean z) {
        if (!z) {
            function2 = null;
        }
        if (function1 == null || function2 == null || function1.equals(function2)) {
            return function1 == null ? function2 : function1;
        }
        return new Function1<Object, Unit>() { // from class: androidx.compose.runtime.snapshots.SnapshotKt$mergedReadObserver$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                function1.i(obj);
                function2.i(obj);
                return Unit.a;
            }
        };
    }

    public static final StateRecord l(StateRecord stateRecord, StateObject stateObject) {
        int i2 = e;
        SnapshotDoubleIndexHeap snapshotDoubleIndexHeap = f;
        if (snapshotDoubleIndexHeap.a > 0) {
            i2 = snapshotDoubleIndexHeap.b[0];
        }
        int i3 = i2 - 1;
        StateRecord stateRecord2 = null;
        StateRecord stateRecord3 = null;
        for (StateRecord stateRecordG = stateObject.g(); stateRecordG != null; stateRecordG = stateRecordG.b) {
            int i4 = stateRecordG.a;
            if (i4 != 0) {
                if (i4 != 0 && i4 <= i3 && !SnapshotIdSet.j.e(i4)) {
                    if (stateRecord3 != null) {
                        if (stateRecordG.a >= stateRecord3.a) {
                            stateRecord2 = stateRecord3;
                            break;
                        }
                        break;
                    }
                    stateRecord3 = stateRecordG;
                }
            }
            stateRecord2 = stateRecordG;
            break;
        }
        if (stateRecord2 != null) {
            stateRecord2.a = Integer.MAX_VALUE;
            return stateRecord2;
        }
        StateRecord stateRecordB = stateRecord.b();
        stateRecordB.a = Integer.MAX_VALUE;
        stateRecordB.b = stateObject.g();
        stateObject.c(stateRecordB);
        return stateRecordB;
    }

    public static final void m(Snapshot snapshot, StateObject stateObject) {
        snapshot.s(snapshot.getG() + 1);
        Function1 function1I = snapshot.getF();
        if (function1I != null) {
            function1I.i(stateObject);
        }
    }

    public static final StateRecord n(StateRecord stateRecord, StateObjectImpl stateObjectImpl, Snapshot snapshot, StateRecord stateRecord2) {
        StateRecord stateRecordL;
        if (snapshot.g()) {
            snapshot.n(stateObjectImpl);
        }
        int b2 = snapshot.getB();
        if (stateRecord2.a == b2) {
            return stateRecord2;
        }
        synchronized (c) {
            stateRecordL = l(stateRecord, stateObjectImpl);
        }
        stateRecordL.a = b2;
        snapshot.n(stateObjectImpl);
        return stateRecordL;
    }

    public static final boolean o(StateObject stateObject) {
        StateRecord stateRecord;
        int i2 = e;
        SnapshotDoubleIndexHeap snapshotDoubleIndexHeap = f;
        if (snapshotDoubleIndexHeap.a > 0) {
            i2 = snapshotDoubleIndexHeap.b[0];
        }
        StateRecord stateRecord2 = null;
        StateRecord stateRecordG = null;
        int i3 = 0;
        for (StateRecord stateRecordG2 = stateObject.g(); stateRecordG2 != null; stateRecordG2 = stateRecordG2.b) {
            int i4 = stateRecordG2.a;
            if (i4 != 0) {
                if (i4 >= i2) {
                    i3++;
                } else if (stateRecord2 == null) {
                    i3++;
                    stateRecord2 = stateRecordG2;
                } else {
                    if (i4 < stateRecord2.a) {
                        stateRecord = stateRecord2;
                        stateRecord2 = stateRecordG2;
                    } else {
                        stateRecord = stateRecordG2;
                    }
                    if (stateRecordG == null) {
                        stateRecordG = stateObject.g();
                        StateRecord stateRecord3 = stateRecordG;
                        while (true) {
                            if (stateRecordG == null) {
                                stateRecordG = stateRecord3;
                                break;
                            }
                            int i5 = stateRecordG.a;
                            if (i5 >= i2) {
                                break;
                            }
                            if (stateRecord3.a < i5) {
                                stateRecord3 = stateRecordG;
                            }
                            stateRecordG = stateRecordG.b;
                        }
                    }
                    stateRecord2.a = 0;
                    stateRecord2.a(stateRecordG);
                    stateRecord2 = stateRecord;
                }
            }
        }
        return i3 > 1;
    }

    public static final void p(StateObject stateObject) {
        if (o(stateObject)) {
            SnapshotWeakSet snapshotWeakSet = g;
            int i2 = snapshotWeakSet.a;
            int iIdentityHashCode = System.identityHashCode(stateObject);
            int i3 = -1;
            if (i2 > 0) {
                int i4 = snapshotWeakSet.a - 1;
                int i5 = 0;
                while (true) {
                    if (i5 > i4) {
                        i3 = -(i5 + 1);
                        break;
                    }
                    int i6 = (i5 + i4) >>> 1;
                    int i7 = snapshotWeakSet.b[i6];
                    if (i7 < iIdentityHashCode) {
                        i5 = i6 + 1;
                    } else if (i7 > iIdentityHashCode) {
                        i4 = i6 - 1;
                    } else {
                        WeakReference weakReference = snapshotWeakSet.c[i6];
                        if (stateObject == (weakReference != null ? weakReference.get() : null)) {
                            i3 = i6;
                            break;
                        }
                        int i8 = i6 - 1;
                        while (true) {
                            if (-1 >= i8 || snapshotWeakSet.b[i8] != iIdentityHashCode) {
                                i6++;
                                int i9 = snapshotWeakSet.a;
                                while (true) {
                                    if (i6 >= i9) {
                                        i3 = -(snapshotWeakSet.a + 1);
                                        break;
                                    }
                                    if (snapshotWeakSet.b[i6] != iIdentityHashCode) {
                                        i3 = -(i6 + 1);
                                        break;
                                    }
                                    WeakReference weakReference2 = snapshotWeakSet.c[i6];
                                    if ((weakReference2 != null ? weakReference2.get() : null) == stateObject) {
                                        i3 = i6;
                                        break;
                                    }
                                    i6++;
                                }
                            } else {
                                WeakReference weakReference3 = snapshotWeakSet.c[i8];
                                if ((weakReference3 != null ? weakReference3.get() : null) == stateObject) {
                                    i3 = i8;
                                    break;
                                }
                                i8--;
                            }
                        }
                    }
                }
                if (i3 >= 0) {
                    return;
                }
            }
            int i10 = -(i3 + 1);
            WeakReference[] weakReferenceArr = snapshotWeakSet.c;
            int length = weakReferenceArr.length;
            if (i2 == length) {
                int i11 = length * 2;
                WeakReference[] weakReferenceArr2 = new WeakReference[i11];
                int[] iArr = new int[i11];
                int i12 = i10 + 1;
                ArraysKt.m(i12, i10, i2, weakReferenceArr, weakReferenceArr2);
                ArraysKt.p(0, i10, 6, snapshotWeakSet.c, weakReferenceArr2);
                ArraysKt.l(i12, i10, i2, snapshotWeakSet.b, iArr);
                ArraysKt.o(0, i10, 6, snapshotWeakSet.b, iArr);
                snapshotWeakSet.c = weakReferenceArr2;
                snapshotWeakSet.b = iArr;
            } else {
                int i13 = i10 + 1;
                ArraysKt.m(i13, i10, i2, weakReferenceArr, weakReferenceArr);
                int[] iArr2 = snapshotWeakSet.b;
                ArraysKt.l(i13, i10, i2, iArr2, iArr2);
            }
            snapshotWeakSet.c[i10] = new WeakReference(stateObject);
            snapshotWeakSet.b[i10] = iIdentityHashCode;
            snapshotWeakSet.a++;
        }
    }

    public static final void q() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    public static final StateRecord r(StateRecord stateRecord, int i2, SnapshotIdSet snapshotIdSet) {
        StateRecord stateRecord2 = null;
        while (stateRecord != null) {
            int i3 = stateRecord.a;
            if (i3 != 0 && i3 <= i2 && !snapshotIdSet.e(i3) && (stateRecord2 == null || stateRecord2.a < stateRecord.a)) {
                stateRecord2 = stateRecord;
            }
            stateRecord = stateRecord.b;
        }
        if (stateRecord2 != null) {
            return stateRecord2;
        }
        return null;
    }

    public static final StateRecord s(StateRecord stateRecord, StateObject stateObject) {
        StateRecord stateRecordR;
        Snapshot snapshotJ = j();
        Function1 function1F = snapshotJ.getG();
        if (function1F != null) {
            function1F.i(stateObject);
        }
        StateRecord stateRecordR2 = r(stateRecord, snapshotJ.getB(), snapshotJ.getA());
        if (stateRecordR2 != null) {
            return stateRecordR2;
        }
        synchronized (c) {
            Snapshot snapshotJ2 = j();
            StateRecord stateRecordG = stateObject.g();
            stateRecordG.getClass();
            stateRecordR = r(stateRecordG, snapshotJ2.getB(), snapshotJ2.getA());
            if (stateRecordR == null) {
                q();
                throw null;
            }
        }
        return stateRecordR;
    }

    public static final void t(int i2) {
        int i3;
        SnapshotDoubleIndexHeap snapshotDoubleIndexHeap = f;
        int i4 = snapshotDoubleIndexHeap.d[i2];
        snapshotDoubleIndexHeap.b(i4, snapshotDoubleIndexHeap.a - 1);
        snapshotDoubleIndexHeap.a--;
        int[] iArr = snapshotDoubleIndexHeap.b;
        int i5 = iArr[i4];
        int i6 = i4;
        while (i6 > 0) {
            int i7 = ((i6 + 1) >> 1) - 1;
            if (iArr[i7] <= i5) {
                break;
            }
            snapshotDoubleIndexHeap.b(i7, i6);
            i6 = i7;
        }
        int[] iArr2 = snapshotDoubleIndexHeap.b;
        int i8 = snapshotDoubleIndexHeap.a >> 1;
        while (i4 < i8) {
            int i9 = (i4 + 1) << 1;
            int i10 = i9 - 1;
            if (i9 < snapshotDoubleIndexHeap.a && (i3 = iArr2[i9]) < iArr2[i10]) {
                if (i3 >= iArr2[i4]) {
                    break;
                }
                snapshotDoubleIndexHeap.b(i9, i4);
                i4 = i9;
            } else {
                if (iArr2[i10] >= iArr2[i4]) {
                    break;
                }
                snapshotDoubleIndexHeap.b(i10, i4);
                i4 = i10;
            }
        }
        snapshotDoubleIndexHeap.d[i2] = snapshotDoubleIndexHeap.e;
        snapshotDoubleIndexHeap.e = i2;
    }

    public static final Object u(Snapshot snapshot, Function1 function1) {
        Object objI = function1.i(d.c(snapshot.getB()));
        synchronized (c) {
            int i2 = e;
            e = i2 + 1;
            SnapshotIdSet snapshotIdSetC = d.c(snapshot.getB());
            d = snapshotIdSetC;
            j.set(new GlobalSnapshot(i2, snapshotIdSetC));
            snapshot.c();
            d = d.h(i2);
        }
        return objI;
    }

    public static final StateRecord v(StateRecord stateRecord, StateObject stateObject, Snapshot snapshot) {
        StateRecord stateRecordL;
        if (snapshot.g()) {
            snapshot.n(stateObject);
        }
        StateRecord stateRecordR = r(stateRecord, snapshot.getB(), snapshot.getA());
        if (stateRecordR == null) {
            q();
            throw null;
        }
        if (stateRecordR.a == snapshot.getB()) {
            return stateRecordR;
        }
        synchronized (c) {
            stateRecordL = l(stateRecordR, stateObject);
            stateRecordL.a(stateRecordR);
            stateRecordL.a = snapshot.getB();
        }
        snapshot.n(stateObject);
        return stateRecordL;
    }
}
