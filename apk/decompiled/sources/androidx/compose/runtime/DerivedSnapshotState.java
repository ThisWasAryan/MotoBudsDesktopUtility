package androidx.compose.runtime;

import androidx.collection.MutableObjectIntMap;
import androidx.collection.ObjectIntMap;
import androidx.collection.ObjectIntMapKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.IntRef;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.StateObject;
import androidx.compose.runtime.snapshots.StateObjectImpl;
import androidx.compose.runtime.snapshots.StateRecord;
import defpackage.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/runtime/DerivedSnapshotState;", "T", "Landroidx/compose/runtime/snapshots/StateObjectImpl;", "Landroidx/compose/runtime/DerivedState;", "ResultRecord", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DerivedSnapshotState<T> extends StateObjectImpl implements DerivedState<T> {
    public final Function0 g;
    public final SnapshotMutationPolicy h;
    public ResultRecord i = new ResultRecord();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003:\u0001\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/runtime/DerivedSnapshotState$ResultRecord;", "T", "Landroidx/compose/runtime/snapshots/StateRecord;", "Landroidx/compose/runtime/DerivedState$Record;", "Companion", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class ResultRecord<T> extends StateRecord implements DerivedState.Record<T> {
        public static final Object h = new Object();
        public int c;
        public int d;
        public ObjectIntMap e;
        public Object f;
        public int g;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/runtime/DerivedSnapshotState$ResultRecord$Companion;", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
        }

        public ResultRecord() {
            MutableObjectIntMap mutableObjectIntMap = ObjectIntMapKt.a;
            mutableObjectIntMap.getClass();
            this.e = mutableObjectIntMap;
            this.f = h;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public final void a(StateRecord stateRecord) {
            stateRecord.getClass();
            ResultRecord resultRecord = (ResultRecord) stateRecord;
            this.e = resultRecord.e;
            this.f = resultRecord.f;
            this.g = resultRecord.g;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public final StateRecord b() {
            return new ResultRecord();
        }

        public final boolean c(DerivedState derivedState, Snapshot snapshot) {
            boolean z;
            boolean z2;
            Object obj = SnapshotKt.c;
            synchronized (obj) {
                z = true;
                z2 = (this.c == snapshot.getB() && this.d == snapshot.h()) ? false : true;
            }
            if (this.f == h || (z2 && this.g != d(derivedState, snapshot))) {
                z = false;
            }
            if (!z || !z2) {
                return z;
            }
            synchronized (obj) {
                this.c = snapshot.getB();
                this.d = snapshot.h();
            }
            return z;
        }

        /* JADX WARN: Code duplicated, block: B:58:0x00fb  */
        public final int d(DerivedState derivedState, Snapshot snapshot) throws Throwable {
            ObjectIntMap objectIntMap;
            int iIdentityHashCode;
            int i;
            Object[] objArr;
            int i2;
            int i3;
            int i4;
            StateRecord stateRecordR;
            synchronized (SnapshotKt.c) {
                objectIntMap = this.e;
            }
            int i5 = 7;
            if (objectIntMap.e == 0) {
                return 7;
            }
            MutableVector mutableVectorB = SnapshotStateKt.b();
            int i6 = mutableVectorB.h;
            int i7 = 1;
            int i8 = 0;
            if (i6 > 0) {
                Object[] objArr2 = mutableVectorB.f;
                int i9 = 0;
                do {
                    ((DerivedStateObserver) objArr2[i9]).start();
                    i9++;
                } while (i9 < i6);
            }
            try {
                Object[] objArr3 = objectIntMap.b;
                int[] iArr = objectIntMap.c;
                long[] jArr = objectIntMap.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    iIdentityHashCode = 7;
                    int i10 = 0;
                    while (true) {
                        long j = jArr[i10];
                        if ((((~j) << i5) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8;
                            int i12 = 8 - ((~(i10 - length)) >>> 31);
                            int i13 = 0;
                            while (i13 < i12) {
                                if ((255 & j) < 128) {
                                    int i14 = (i10 << 3) + i13;
                                    i4 = i5;
                                    StateObject stateObject = (StateObject) objArr3[i14];
                                    if (iArr[i14] == i7) {
                                        if (stateObject instanceof DerivedSnapshotState) {
                                            DerivedSnapshotState derivedSnapshotState = (DerivedSnapshotState) stateObject;
                                            try {
                                                StateRecord stateRecordR2 = SnapshotKt.r(derivedSnapshotState.i, snapshot.getB(), snapshot.getA());
                                                if (stateRecordR2 == null) {
                                                    SnapshotKt.q();
                                                    throw null;
                                                }
                                                stateRecordR = derivedSnapshotState.x((ResultRecord) stateRecordR2, snapshot, false, derivedSnapshotState.g);
                                            } catch (Throwable th) {
                                                th = th;
                                                int i15 = mutableVectorB.h;
                                                if (i15 > 0) {
                                                    Object[] objArr4 = mutableVectorB.f;
                                                    do {
                                                        ((DerivedStateObserver) objArr4[i8]).a();
                                                        i8++;
                                                    } while (i8 < i15);
                                                }
                                                throw th;
                                            }
                                        } else {
                                            stateRecordR = SnapshotKt.r(stateObject.g(), snapshot.getB(), snapshot.getA());
                                            if (stateRecordR == null) {
                                                SnapshotKt.q();
                                                throw null;
                                            }
                                        }
                                        iIdentityHashCode = (((iIdentityHashCode * 31) + System.identityHashCode(stateRecordR)) * 31) + stateRecordR.a;
                                    }
                                    j >>= i11;
                                    i13++;
                                    i5 = i4;
                                    i7 = i7;
                                    i11 = i11;
                                } else {
                                    i4 = i5;
                                }
                                i7 = i7;
                                i11 = i11;
                                j >>= i11;
                                i13++;
                                i5 = i4;
                                i7 = i7;
                                i11 = i11;
                            }
                            i2 = i5;
                            i3 = i7;
                            if (i12 != i11) {
                                break;
                            }
                        } else {
                            i2 = i5;
                            i3 = i7;
                        }
                        if (i10 != length) {
                            i10++;
                            i5 = i2;
                            i7 = i3;
                        } else {
                            i5 = iIdentityHashCode;
                        }
                    }
                    i = mutableVectorB.h;
                    if (i > 0) {
                        objArr = mutableVectorB.f;
                        do {
                            ((DerivedStateObserver) objArr[i8]).a();
                            i8++;
                        } while (i8 < i);
                    }
                    return iIdentityHashCode;
                }
                iIdentityHashCode = i5;
                i = mutableVectorB.h;
                if (i > 0) {
                    objArr = mutableVectorB.f;
                    do {
                        ((DerivedStateObserver) objArr[i8]).a();
                        i8++;
                    } while (i8 < i);
                }
                return iIdentityHashCode;
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public DerivedSnapshotState(SnapshotMutationPolicy snapshotMutationPolicy, Function0 function0) {
        this.g = function0;
        this.h = snapshotMutationPolicy;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final void c(StateRecord stateRecord) {
        stateRecord.getClass();
        this.i = (ResultRecord) stateRecord;
    }

    @Override // androidx.compose.runtime.DerivedState
    /* JADX INFO: renamed from: e, reason: from getter */
    public final SnapshotMutationPolicy getH() {
        return this.h;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final StateRecord g() {
        return this.i;
    }

    @Override // androidx.compose.runtime.State
    /* JADX INFO: renamed from: getValue */
    public final Object getF() {
        Function1 function1F = SnapshotKt.j().f();
        if (function1F != null) {
            function1F.i(this);
        }
        return x((ResultRecord) SnapshotKt.i(this.i), SnapshotKt.j(), true, this.g).f;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        ResultRecord resultRecord = (ResultRecord) SnapshotKt.i(this.i);
        sb.append(resultRecord.c(this, SnapshotKt.j()) ? String.valueOf(resultRecord.f) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }

    @Override // androidx.compose.runtime.DerivedState
    public final ResultRecord u() {
        return x((ResultRecord) SnapshotKt.i(this.i), SnapshotKt.j(), false, this.g);
    }

    public final ResultRecord x(ResultRecord resultRecord, Snapshot snapshot, boolean z, Function0 function0) throws Throwable {
        SnapshotMutationPolicy snapshotMutationPolicy;
        boolean z2;
        boolean z3;
        int i;
        ResultRecord resultRecord2 = resultRecord;
        boolean z4 = true;
        if (!resultRecord2.c(this, snapshot)) {
            final MutableObjectIntMap mutableObjectIntMap = new MutableObjectIntMap();
            SnapshotThreadLocal snapshotThreadLocal = SnapshotStateKt__DerivedStateKt.a;
            final IntRef intRef = (IntRef) snapshotThreadLocal.a();
            if (intRef == null) {
                intRef = new IntRef();
                snapshotThreadLocal.b(intRef);
            }
            final int i2 = intRef.a;
            MutableVector mutableVectorB = SnapshotStateKt.b();
            int i3 = mutableVectorB.h;
            if (i3 > 0) {
                Object[] objArr = mutableVectorB.f;
                int i4 = 0;
                do {
                    ((DerivedStateObserver) objArr[i4]).start();
                    i4++;
                } while (i4 < i3);
            }
            try {
                intRef.a = i2 + 1;
                Object objB = Snapshot.Companion.b(function0, new Function1<Object, Unit>() { // from class: androidx.compose.runtime.DerivedSnapshotState$currentRecord$result$1$1$result$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        if (obj == this.g) {
                            j.m("A derived state calculation cannot read itself");
                            return null;
                        }
                        if (obj instanceof StateObject) {
                            int i5 = intRef.a - i2;
                            MutableObjectIntMap mutableObjectIntMap2 = mutableObjectIntMap;
                            int iA = mutableObjectIntMap2.a(obj);
                            int iMin = Math.min(i5, iA >= 0 ? mutableObjectIntMap2.c[iA] : Integer.MAX_VALUE);
                            int iC = mutableObjectIntMap2.c(obj);
                            if (iC < 0) {
                                iC = ~iC;
                            }
                            mutableObjectIntMap2.b[iC] = obj;
                            mutableObjectIntMap2.c[iC] = iMin;
                        }
                        return Unit.a;
                    }
                });
                intRef.a = i2;
                int i5 = mutableVectorB.h;
                if (i5 > 0) {
                    Object[] objArr2 = mutableVectorB.f;
                    int i6 = 0;
                    while (true) {
                        ((DerivedStateObserver) objArr2[i6]).a();
                        int i7 = i6 + 1;
                        if (i7 >= i5) {
                            break;
                        }
                        i6 = i7;
                    }
                }
                Object obj = SnapshotKt.c;
                synchronized (obj) {
                    try {
                        Snapshot snapshotJ = SnapshotKt.j();
                        Object obj2 = resultRecord2.f;
                        if (obj2 == ResultRecord.h || (snapshotMutationPolicy = this.h) == null || !snapshotMutationPolicy.a(objB, obj2)) {
                            ResultRecord resultRecord3 = this.i;
                            synchronized (obj) {
                                StateRecord stateRecordL = SnapshotKt.l(resultRecord3, this);
                                stateRecordL.a(resultRecord3);
                                stateRecordL.a = snapshotJ.getB();
                                resultRecord2 = (ResultRecord) stateRecordL;
                                resultRecord2.e = mutableObjectIntMap;
                                resultRecord2.g = resultRecord2.d(this, snapshotJ);
                                resultRecord2.c = snapshot.getB();
                                resultRecord2.d = snapshot.h();
                                resultRecord2.f = objB;
                            }
                        } else {
                            resultRecord2.e = mutableObjectIntMap;
                            resultRecord2.g = resultRecord2.d(this, snapshotJ);
                            resultRecord2.c = snapshot.getB();
                            resultRecord2.d = snapshot.h();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                IntRef intRef2 = (IntRef) SnapshotStateKt__DerivedStateKt.a.a();
                if (intRef2 != null && intRef2.a == 0) {
                    SnapshotKt.j().m();
                }
                return resultRecord2;
            } catch (Throwable th2) {
                int i8 = mutableVectorB.h;
                if (i8 > 0) {
                    Object[] objArr3 = mutableVectorB.f;
                    int i9 = 0;
                    do {
                        ((DerivedStateObserver) objArr3[i9]).a();
                        i9++;
                    } while (i9 < i8);
                }
                throw th2;
            }
        }
        if (z) {
            MutableVector mutableVectorB2 = SnapshotStateKt.b();
            int i10 = mutableVectorB2.h;
            if (i10 > 0) {
                Object[] objArr4 = mutableVectorB2.f;
                int i11 = 0;
                do {
                    ((DerivedStateObserver) objArr4[i11]).start();
                    i11++;
                } while (i11 < i10);
            }
            try {
                ObjectIntMap objectIntMap = resultRecord2.e;
                SnapshotThreadLocal snapshotThreadLocal2 = SnapshotStateKt__DerivedStateKt.a;
                IntRef intRef3 = (IntRef) snapshotThreadLocal2.a();
                if (intRef3 == null) {
                    intRef3 = new IntRef();
                    snapshotThreadLocal2.b(intRef3);
                }
                int i12 = intRef3.a;
                Object[] objArr5 = objectIntMap.b;
                int[] iArr = objectIntMap.c;
                long[] jArr = objectIntMap.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i13 = 0;
                    while (true) {
                        long j = jArr[i13];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i14 = 8;
                            int i15 = 8 - ((~(i13 - length)) >>> 31);
                            int i16 = 0;
                            while (i16 < i15) {
                                if ((j & 255) < 128) {
                                    int i17 = (i13 << 3) + i16;
                                    z3 = z4;
                                    try {
                                        StateObject stateObject = (StateObject) objArr5[i17];
                                        i = i14;
                                        intRef3.a = i12 + iArr[i17];
                                        Function1 function1F = snapshot.f();
                                        if (function1F != null) {
                                            function1F.i(stateObject);
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        int i18 = mutableVectorB2.h;
                                        if (i18 > 0) {
                                            Object[] objArr6 = mutableVectorB2.f;
                                            int i19 = 0;
                                            do {
                                                ((DerivedStateObserver) objArr6[i19]).a();
                                                i19++;
                                            } while (i19 < i18);
                                        }
                                        throw th;
                                    }
                                } else {
                                    z3 = z4;
                                    i = i14;
                                }
                                j >>= i;
                                i16++;
                                i14 = i;
                                z4 = z3;
                            }
                            z2 = z4;
                            if (i15 != i14) {
                                break;
                            }
                        } else {
                            z2 = z4;
                        }
                        if (i13 == length) {
                            break;
                        }
                        i13++;
                        z4 = z2;
                    }
                }
                intRef3.a = i12;
                int i20 = mutableVectorB2.h;
                if (i20 > 0) {
                    Object[] objArr7 = mutableVectorB2.f;
                    int i21 = 0;
                    do {
                        ((DerivedStateObserver) objArr7[i21]).a();
                        i21++;
                    } while (i21 < i20);
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        return resultRecord2;
    }
}
