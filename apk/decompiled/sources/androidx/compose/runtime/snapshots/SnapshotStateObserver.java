package androidx.compose.runtime.snapshots;

import androidx.collection.MutableObjectIntMap;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ObjectIntMap;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.DerivedState;
import androidx.compose.runtime.DerivedStateObserver;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.collection.IdentityArraySet;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.collection.ScopeMap;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.f;
import defpackage.h9;
import defpackage.wa;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateObserver;", "", "ObservedScopeMap", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SnapshotStateObserver {
    public final Function1 a;
    public boolean c;
    public f g;
    public ObservedScopeMap h;
    public final AtomicReference b = new AtomicReference(null);
    public final Function2 d = new Function2<Set<? extends Object>, Snapshot, Unit>() { // from class: androidx.compose.runtime.snapshots.SnapshotStateObserver$applyObserver$1
        {
            super(2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Collection collectionP;
            Collection collection = (Set) obj;
            final SnapshotStateObserver snapshotStateObserver = this.g;
            AtomicReference atomicReference = snapshotStateObserver.b;
            while (true) {
                Object obj3 = atomicReference.get();
                if (obj3 == null) {
                    collectionP = collection;
                } else if (obj3 instanceof Set) {
                    collectionP = CollectionsKt.H(obj3, collection);
                } else {
                    if (!(obj3 instanceof List)) {
                        ComposerKt.c("Unexpected notification");
                        throw null;
                    }
                    collectionP = CollectionsKt.P((Collection) obj3, CollectionsKt.G(collection));
                }
                do {
                    if (atomicReference.compareAndSet(obj3, collectionP)) {
                        if (SnapshotStateObserver.a(snapshotStateObserver)) {
                            snapshotStateObserver.a.i(new Function0<Unit>() { // from class: androidx.compose.runtime.snapshots.SnapshotStateObserver$sendNotifications$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Code duplicated, block: B:24:0x006b A[DONT_INVERT] */
                                /* JADX WARN: Code duplicated, block: B:25:0x006d A[Catch: all -> 0x0082, LOOP:2: B:14:0x0029->B:25:0x006d, LOOP_END, TryCatch #0 {all -> 0x0082, blocks: (B:8:0x000e, B:10:0x0014, B:11:0x0017, B:14:0x0029, B:16:0x003e, B:18:0x004a, B:20:0x0054, B:22:0x0062, B:27:0x0074, B:25:0x006d), top: B:47:0x000e, outer: #1 }] */
                                /* JADX WARN: Code duplicated, block: B:55:0x0074 A[EDGE_INSN: B:55:0x0074->B:27:0x0074 BREAK  A[LOOP:2: B:14:0x0029->B:25:0x006d], SYNTHETIC] */
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Object[] objArr;
                                    do {
                                        SnapshotStateObserver snapshotStateObserver2 = snapshotStateObserver;
                                        synchronized (snapshotStateObserver2.f) {
                                            try {
                                                if (!snapshotStateObserver2.c) {
                                                    snapshotStateObserver2.c = true;
                                                    try {
                                                        MutableVector mutableVector = snapshotStateObserver2.f;
                                                        int i = mutableVector.h;
                                                        if (i > 0) {
                                                            Object[] objArr2 = mutableVector.f;
                                                            int i2 = 0;
                                                            while (true) {
                                                                SnapshotStateObserver.ObservedScopeMap observedScopeMap = (SnapshotStateObserver.ObservedScopeMap) objArr2[i2];
                                                                MutableScatterSet mutableScatterSet = observedScopeMap.g;
                                                                Function1 function1 = observedScopeMap.a;
                                                                Object[] objArr3 = mutableScatterSet.b;
                                                                long[] jArr = mutableScatterSet.a;
                                                                int length = jArr.length - 2;
                                                                if (length >= 0) {
                                                                    int i3 = 0;
                                                                    while (true) {
                                                                        long j = jArr[i3];
                                                                        objArr = objArr2;
                                                                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                                                            if (i3 != length) {
                                                                                break;
                                                                                break;
                                                                            }
                                                                            i3++;
                                                                            objArr2 = objArr;
                                                                        } else {
                                                                            int i4 = 8;
                                                                            int i5 = 8 - ((~(i3 - length)) >>> 31);
                                                                            int i6 = 0;
                                                                            while (i6 < i5) {
                                                                                if ((j & 255) < 128) {
                                                                                    function1.i(objArr3[(i3 << 3) + i6]);
                                                                                }
                                                                                j >>= i4;
                                                                                i6++;
                                                                                i4 = i4;
                                                                            }
                                                                            if (i5 != i4) {
                                                                                break;
                                                                            }
                                                                            if (i3 != length) {
                                                                                break;
                                                                            }
                                                                            i3++;
                                                                            objArr2 = objArr;
                                                                        }
                                                                    }
                                                                } else {
                                                                    objArr = objArr2;
                                                                }
                                                                mutableScatterSet.d();
                                                                i2++;
                                                                if (i2 >= i) {
                                                                    break;
                                                                }
                                                                objArr2 = objArr;
                                                            }
                                                        }
                                                        snapshotStateObserver2.c = false;
                                                    } catch (Throwable th) {
                                                        snapshotStateObserver2.c = false;
                                                        throw th;
                                                    }
                                                }
                                            } catch (Throwable th2) {
                                                throw th2;
                                            }
                                        }
                                    } while (SnapshotStateObserver.a(snapshotStateObserver));
                                    return Unit.a;
                                }
                            });
                        }
                        return Unit.a;
                    }
                } while (atomicReference.get() == obj3);
            }
        }
    };
    public final Function1 e = new Function1<Object, Unit>() { // from class: androidx.compose.runtime.snapshots.SnapshotStateObserver$readObserver$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object i(Object obj) {
            SnapshotStateObserver snapshotStateObserver = this.g;
            synchronized (snapshotStateObserver.f) {
                SnapshotStateObserver.ObservedScopeMap observedScopeMap = snapshotStateObserver.h;
                observedScopeMap.getClass();
                Object obj2 = observedScopeMap.b;
                obj2.getClass();
                int i = observedScopeMap.d;
                MutableObjectIntMap mutableObjectIntMap = observedScopeMap.c;
                if (mutableObjectIntMap == null) {
                    mutableObjectIntMap = new MutableObjectIntMap();
                    observedScopeMap.c = mutableObjectIntMap;
                    observedScopeMap.f.j(obj2, mutableObjectIntMap);
                }
                observedScopeMap.c(obj, i, obj2, mutableObjectIntMap);
            }
            return Unit.a;
        }
    };
    public final MutableVector f = new MutableVector(new ObservedScopeMap[16]);
    public long i = -1;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateObserver$ObservedScopeMap;", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class ObservedScopeMap {
        public final Function1 a;
        public Object b;
        public MutableObjectIntMap c;
        public int j;
        public int d = -1;
        public final ScopeMap e = new ScopeMap();
        public final MutableScatterMap f = new MutableScatterMap();
        public final MutableScatterSet g = new MutableScatterSet();
        public final MutableVector h = new MutableVector(new DerivedState[16]);
        public final SnapshotStateObserver$ObservedScopeMap$derivedStateObserver$1 i = new DerivedStateObserver() { // from class: androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap$derivedStateObserver$1
            @Override // androidx.compose.runtime.DerivedStateObserver
            public final void a() {
                this.a.j--;
            }

            @Override // androidx.compose.runtime.DerivedStateObserver
            public final void start() {
                this.a.j++;
            }
        };
        public final ScopeMap k = new ScopeMap();
        public final HashMap l = new HashMap();

        /* JADX WARN: Type inference failed for: r2v6, types: [androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap$derivedStateObserver$1] */
        public ObservedScopeMap(Function1 function1) {
            this.a = function1;
        }

        public final void a(Object obj, Function1 function1, Function0 function0) {
            boolean z;
            int i;
            int i2;
            Object obj2 = this.b;
            MutableObjectIntMap mutableObjectIntMap = this.c;
            int i3 = this.d;
            this.b = obj;
            this.c = (MutableObjectIntMap) this.f.b(obj);
            if (this.d == -1) {
                this.d = SnapshotKt.j().getB();
            }
            SnapshotStateObserver$ObservedScopeMap$derivedStateObserver$1 snapshotStateObserver$ObservedScopeMap$derivedStateObserver$1 = this.i;
            MutableVector mutableVectorB = SnapshotStateKt.b();
            boolean z2 = true;
            try {
                mutableVectorB.c(snapshotStateObserver$ObservedScopeMap$derivedStateObserver$1);
                Snapshot.Companion.b(function0, function1);
                mutableVectorB.p(mutableVectorB.h - 1);
                Object obj3 = this.b;
                obj3.getClass();
                int i4 = this.d;
                MutableObjectIntMap mutableObjectIntMap2 = this.c;
                if (mutableObjectIntMap2 != null) {
                    long[] jArr = mutableObjectIntMap2.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i5 = 0;
                        while (true) {
                            long j = jArr[i5];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i6 = 8;
                                int i7 = 8 - ((~(i5 - length)) >>> 31);
                                z = z2;
                                int i8 = 0;
                                while (i8 < i7) {
                                    if ((j & 255) < 128) {
                                        int i9 = (i5 << 3) + i8;
                                        i2 = i6;
                                        Object obj4 = mutableObjectIntMap2.b[i9];
                                        i = i8;
                                        boolean z3 = mutableObjectIntMap2.c[i9] != i4 ? z : false;
                                        if (z3) {
                                            d(obj3, obj4);
                                        }
                                        if (z3) {
                                            mutableObjectIntMap2.e(i9);
                                        }
                                    } else {
                                        i = i8;
                                        i2 = i6;
                                    }
                                    j >>= i2;
                                    i8 = i + 1;
                                    i6 = i2;
                                }
                                if (i7 != i6) {
                                    break;
                                }
                            } else {
                                z = z2;
                            }
                            if (i5 == length) {
                                break;
                            }
                            i5++;
                            z2 = z;
                        }
                    }
                }
                this.b = obj2;
                this.c = mutableObjectIntMap;
                this.d = i3;
            } catch (Throwable th) {
                mutableVectorB.p(mutableVectorB.h - 1);
                throw th;
            }
        }

        /* JADX WARN: Code duplicated, block: B:107:0x0238 A[DONT_INVERT, PHI: r20
  0x0238: PHI (r20v34 boolean) = (r20v33 boolean), (r20v35 boolean) binds: [B:98:0x0210, B:106:0x0236] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:108:0x023a A[LOOP:5: B:97:0x0206->B:108:0x023a, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:159:0x034f A[DONT_INVERT, PHI: r20
  0x034f: PHI (r20v21 boolean) = (r20v20 boolean), (r20v22 boolean) binds: [B:148:0x031e, B:158:0x034d] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:160:0x0351 A[LOOP:15: B:147:0x0312->B:160:0x0351, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:195:0x0413 A[DONT_INVERT, PHI: r20
  0x0413: PHI (r20v11 boolean) = (r20v10 boolean), (r20v12 boolean) binds: [B:186:0x03eb, B:194:0x0411] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:196:0x0415 A[LOOP:19: B:185:0x03e1->B:196:0x0415, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:199:0x0422  */
        /* JADX WARN: Code duplicated, block: B:217:0x0471 A[DONT_INVERT, PHI: r20
  0x0471: PHI (r20v5 boolean) = (r20v4 boolean), (r20v6 boolean) binds: [B:208:0x0449, B:216:0x046f] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:218:0x0473 A[LOOP:17: B:207:0x043f->B:218:0x0473, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:272:0x0242 A[EDGE_INSN: B:272:0x0242->B:110:0x0242 BREAK  A[LOOP:5: B:97:0x0206->B:108:0x023a], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:277:0x0125 A[EDGE_INSN: B:277:0x0125->B:53:0x0125 BREAK  A[LOOP:3: B:38:0x00d4->B:50:0x010f], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:285:0x01ee A[EDGE_INSN: B:285:0x01ee->B:90:0x01ee BREAK  A[LOOP:7: B:75:0x01a5->B:86:0x01d9], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:299:0x047b A[EDGE_INSN: B:299:0x047b->B:220:0x047b BREAK  A[LOOP:17: B:207:0x043f->B:218:0x0473], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:304:0x0367 A[EDGE_INSN: B:304:0x0367->B:163:0x0367 BREAK  A[LOOP:15: B:147:0x0312->B:160:0x0351], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:310:0x0425 A[EDGE_INSN: B:310:0x0425->B:200:0x0425 BREAK  A[LOOP:19: B:185:0x03e1->B:196:0x0415], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:49:0x010d A[DONT_INVERT, PHI: r20
  0x010d: PHI (r20v50 boolean) = (r20v49 boolean), (r20v51 boolean) binds: [B:39:0x00e2, B:48:0x010b] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:50:0x010f A[LOOP:3: B:38:0x00d4->B:50:0x010f, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:85:0x01d7 A[DONT_INVERT, PHI: r20
  0x01d7: PHI (r20v40 boolean) = (r20v39 boolean), (r20v41 boolean) binds: [B:76:0x01af, B:84:0x01d5] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:86:0x01d9 A[LOOP:7: B:75:0x01a5->B:86:0x01d9, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:89:0x01e6  */
        public final boolean b(Set set) {
            char c;
            long j;
            boolean z;
            Iterator it;
            ScopeMap scopeMap;
            Object objB;
            long[] jArr;
            Object[] objArr;
            Iterator it2;
            long[] jArr2;
            Object[] objArr2;
            long j2;
            int i;
            ScopeMap scopeMap2;
            MutableVector mutableVector;
            Object[] objArr3;
            int i2;
            MutableObjectIntMap mutableObjectIntMap;
            int i3;
            Object[] objArr4;
            int i4;
            int i5;
            Object objB2;
            Object[] objArr5;
            int i6;
            Object[] objArr6;
            int i7;
            long j3;
            Object[] objArr7;
            boolean z2 = set instanceof IdentityArraySet;
            MutableVector mutableVector2 = this.h;
            int i8 = 2;
            ScopeMap scopeMap3 = this.k;
            HashMap map = this.l;
            ScopeMap scopeMap4 = this.e;
            MutableScatterSet mutableScatterSet = this.g;
            if (z2) {
                IdentityArraySet identityArraySet = (IdentityArraySet) set;
                Object[] objArr8 = identityArraySet.g;
                int i9 = identityArraySet.f;
                int i10 = 0;
                z = false;
                while (i10 < i9) {
                    Object obj = objArr8[i10];
                    obj.getClass();
                    if (!(obj instanceof StateObjectImpl) || ((StateObjectImpl) obj).v(i8)) {
                        if (!scopeMap3.a.a(obj) || (objB2 = scopeMap3.a.b(obj)) == null) {
                            i3 = i9;
                            objArr4 = objArr8;
                            i4 = i10;
                            i5 = i8;
                        } else if (objB2 instanceof MutableScatterSet) {
                            MutableScatterSet mutableScatterSet2 = (MutableScatterSet) objB2;
                            Object[] objArr9 = mutableScatterSet2.b;
                            long[] jArr3 = mutableScatterSet2.a;
                            int length = jArr3.length - i8;
                            if (length >= 0) {
                                i5 = i8;
                                int i11 = 0;
                                while (true) {
                                    long j4 = jArr3[i11];
                                    int i12 = length;
                                    int i13 = 8;
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i14 = 8 - ((~(i11 - i12)) >>> 31);
                                        int i15 = 0;
                                        while (i15 < i14) {
                                            if ((j4 & 255) < 128) {
                                                i6 = i9;
                                                DerivedState derivedState = (DerivedState) objArr9[(i11 << 3) + i15];
                                                derivedState.getClass();
                                                objArr6 = objArr8;
                                                Object obj2 = map.get(derivedState);
                                                SnapshotMutationPolicy h = derivedState.getH();
                                                if (h == null) {
                                                    h = SnapshotStateKt.l();
                                                }
                                                i7 = i10;
                                                j3 = j4;
                                                if (h.a(derivedState.u().f, obj2)) {
                                                    objArr7 = objArr9;
                                                    mutableVector2.c(derivedState);
                                                } else {
                                                    Object objB3 = scopeMap4.a.b(derivedState);
                                                    if (objB3 != null) {
                                                        if (objB3 instanceof MutableScatterSet) {
                                                            MutableScatterSet mutableScatterSet3 = (MutableScatterSet) objB3;
                                                            Object[] objArr10 = mutableScatterSet3.b;
                                                            long[] jArr4 = mutableScatterSet3.a;
                                                            int length2 = jArr4.length - 2;
                                                            if (length2 >= 0) {
                                                                Object[] objArr11 = objArr10;
                                                                int i16 = 0;
                                                                while (true) {
                                                                    long j5 = jArr4[i16];
                                                                    Object[] objArr12 = objArr11;
                                                                    objArr7 = objArr9;
                                                                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                                        if (i16 != length2) {
                                                                            break;
                                                                            break;
                                                                        }
                                                                        i16++;
                                                                        objArr9 = objArr7;
                                                                        objArr11 = objArr12;
                                                                        i13 = 8;
                                                                    } else {
                                                                        int i17 = 8 - ((~(i16 - length2)) >>> 31);
                                                                        for (int i18 = 0; i18 < i17; i18++) {
                                                                            if ((j5 & 255) < 128) {
                                                                                mutableScatterSet.c(objArr12[(i16 << 3) + i18]);
                                                                                z = true;
                                                                            }
                                                                            j5 >>= i13;
                                                                        }
                                                                        if (i17 != i13) {
                                                                            break;
                                                                        }
                                                                        if (i16 != length2) {
                                                                            break;
                                                                        }
                                                                        i16++;
                                                                        objArr9 = objArr7;
                                                                        objArr11 = objArr12;
                                                                        i13 = 8;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            objArr7 = objArr9;
                                                            mutableScatterSet.c(objB3);
                                                            z = true;
                                                        }
                                                    }
                                                }
                                                j4 = j3 >> 8;
                                                i15++;
                                                i13 = 8;
                                                objArr8 = objArr6;
                                                i9 = i6;
                                                i10 = i7;
                                                objArr9 = objArr7;
                                            } else {
                                                i6 = i9;
                                                objArr6 = objArr8;
                                                i7 = i10;
                                                j3 = j4;
                                            }
                                            objArr7 = objArr9;
                                            j4 = j3 >> 8;
                                            i15++;
                                            i13 = 8;
                                            objArr8 = objArr6;
                                            i9 = i6;
                                            i10 = i7;
                                            objArr9 = objArr7;
                                        }
                                        i3 = i9;
                                        objArr4 = objArr8;
                                        i4 = i10;
                                        objArr5 = objArr9;
                                        if (i14 != i13) {
                                            break;
                                        }
                                    } else {
                                        i3 = i9;
                                        objArr4 = objArr8;
                                        i4 = i10;
                                        objArr5 = objArr9;
                                    }
                                    length = i12;
                                    if (i11 == length) {
                                        break;
                                    }
                                    i11++;
                                    objArr8 = objArr4;
                                    i9 = i3;
                                    i10 = i4;
                                    objArr9 = objArr5;
                                }
                            } else {
                                i3 = i9;
                                objArr4 = objArr8;
                                i4 = i10;
                                i5 = i8;
                            }
                        } else {
                            i3 = i9;
                            objArr4 = objArr8;
                            i4 = i10;
                            i5 = i8;
                            DerivedState derivedState2 = (DerivedState) objB2;
                            Object obj3 = map.get(derivedState2);
                            SnapshotMutationPolicy h2 = derivedState2.getH();
                            if (h2 == null) {
                                h2 = SnapshotStateKt.l();
                            }
                            if (h2.a(derivedState2.u().f, obj3)) {
                                mutableVector2.c(derivedState2);
                            } else {
                                Object objB4 = scopeMap4.a.b(derivedState2);
                                if (objB4 != null) {
                                    if (objB4 instanceof MutableScatterSet) {
                                        MutableScatterSet mutableScatterSet4 = (MutableScatterSet) objB4;
                                        Object[] objArr13 = mutableScatterSet4.b;
                                        long[] jArr5 = mutableScatterSet4.a;
                                        int length3 = jArr5.length - 2;
                                        if (length3 >= 0) {
                                            int i19 = 0;
                                            while (true) {
                                                long j6 = jArr5[i19];
                                                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                    if (i19 != length3) {
                                                        break;
                                                        break;
                                                    }
                                                    i19++;
                                                } else {
                                                    int i20 = 8 - ((~(i19 - length3)) >>> 31);
                                                    for (int i21 = 0; i21 < i20; i21++) {
                                                        if ((j6 & 255) < 128) {
                                                            mutableScatterSet.c(objArr13[(i19 << 3) + i21]);
                                                            z = true;
                                                        }
                                                        j6 >>= 8;
                                                    }
                                                    if (i20 != 8) {
                                                        break;
                                                    }
                                                    if (i19 != length3) {
                                                        break;
                                                    }
                                                    i19++;
                                                }
                                            }
                                        }
                                    } else {
                                        mutableScatterSet.c(objB4);
                                        z = true;
                                    }
                                }
                            }
                        }
                        Object objB5 = scopeMap4.a.b(obj);
                        if (objB5 != null) {
                            if (objB5 instanceof MutableScatterSet) {
                                MutableScatterSet mutableScatterSet5 = (MutableScatterSet) objB5;
                                Object[] objArr14 = mutableScatterSet5.b;
                                long[] jArr6 = mutableScatterSet5.a;
                                int length4 = jArr6.length - 2;
                                if (length4 >= 0) {
                                    int i22 = 0;
                                    while (true) {
                                        long j7 = jArr6[i22];
                                        if ((((~j7) << 7) & j7 & (-9187201950435737472L)) == -9187201950435737472L) {
                                            if (i22 != length4) {
                                                break;
                                                break;
                                            }
                                            i22++;
                                        } else {
                                            int i23 = 8 - ((~(i22 - length4)) >>> 31);
                                            for (int i24 = 0; i24 < i23; i24++) {
                                                if ((j7 & 255) < 128) {
                                                    mutableScatterSet.c(objArr14[(i22 << 3) + i24]);
                                                    z = true;
                                                }
                                                j7 >>= 8;
                                            }
                                            if (i23 != 8) {
                                                break;
                                            }
                                            if (i22 != length4) {
                                                break;
                                            }
                                            i22++;
                                        }
                                    }
                                }
                            } else {
                                mutableScatterSet.c(objB5);
                                z = true;
                            }
                        }
                    } else {
                        i3 = i9;
                        objArr4 = objArr8;
                        i4 = i10;
                        i5 = i8;
                    }
                    i10 = i4 + 1;
                    i8 = i5;
                    objArr8 = objArr4;
                    i9 = i3;
                }
                c = 7;
                j = -9187201950435737472L;
            } else {
                int i25 = 2;
                c = 7;
                j = -9187201950435737472L;
                Iterator it3 = set.iterator();
                z = false;
                while (it3.hasNext()) {
                    Object next = it3.next();
                    if (!(next instanceof StateObjectImpl) || ((StateObjectImpl) next).v(i25)) {
                        if (!scopeMap3.a.a(next) || (objB = scopeMap3.a.b(next)) == null) {
                            it = it3;
                            scopeMap = scopeMap3;
                        } else if (objB instanceof MutableScatterSet) {
                            MutableScatterSet mutableScatterSet6 = (MutableScatterSet) objB;
                            Object[] objArr15 = mutableScatterSet6.b;
                            long[] jArr7 = mutableScatterSet6.a;
                            int length5 = jArr7.length - 2;
                            if (length5 >= 0) {
                                int i26 = 0;
                                while (true) {
                                    long j8 = jArr7[i26];
                                    if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i27 = 8 - ((~(i26 - length5)) >>> 31);
                                        int i28 = 0;
                                        while (i28 < i27) {
                                            if ((j8 & 255) < 128) {
                                                it2 = it3;
                                                DerivedState derivedState3 = (DerivedState) objArr15[(i26 << 3) + i28];
                                                derivedState3.getClass();
                                                jArr2 = jArr7;
                                                Object obj4 = map.get(derivedState3);
                                                SnapshotMutationPolicy h3 = derivedState3.getH();
                                                if (h3 == null) {
                                                    h3 = SnapshotStateKt.l();
                                                }
                                                objArr2 = objArr15;
                                                j2 = j8;
                                                if (h3.a(derivedState3.u().f, obj4)) {
                                                    i = i28;
                                                    scopeMap2 = scopeMap3;
                                                    mutableVector2.c(derivedState3);
                                                } else {
                                                    Object objB6 = scopeMap4.a.b(derivedState3);
                                                    if (objB6 != null) {
                                                        if (objB6 instanceof MutableScatterSet) {
                                                            MutableScatterSet mutableScatterSet7 = (MutableScatterSet) objB6;
                                                            Object[] objArr16 = mutableScatterSet7.b;
                                                            long[] jArr8 = mutableScatterSet7.a;
                                                            int length6 = jArr8.length - 2;
                                                            if (length6 >= 0) {
                                                                i = i28;
                                                                scopeMap2 = scopeMap3;
                                                                int i29 = 0;
                                                                while (true) {
                                                                    long j9 = jArr8[i29];
                                                                    long[] jArr9 = jArr8;
                                                                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                                        if (i29 != length6) {
                                                                            break;
                                                                            break;
                                                                        }
                                                                        i29++;
                                                                        jArr8 = jArr9;
                                                                    } else {
                                                                        int i30 = 8 - ((~(i29 - length6)) >>> 31);
                                                                        for (int i31 = 0; i31 < i30; i31++) {
                                                                            if ((j9 & 255) < 128) {
                                                                                mutableScatterSet.c(objArr16[(i29 << 3) + i31]);
                                                                                z = true;
                                                                            }
                                                                            j9 >>= 8;
                                                                        }
                                                                        if (i30 != 8) {
                                                                            break;
                                                                        }
                                                                        if (i29 != length6) {
                                                                            break;
                                                                        }
                                                                        i29++;
                                                                        jArr8 = jArr9;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            i = i28;
                                                            scopeMap2 = scopeMap3;
                                                            mutableScatterSet.c(objB6);
                                                            z = true;
                                                        }
                                                    }
                                                }
                                                i28 = i + 1;
                                                it3 = it2;
                                                scopeMap3 = scopeMap2;
                                                j8 = j2 >> 8;
                                                jArr7 = jArr2;
                                                objArr15 = objArr2;
                                            } else {
                                                it2 = it3;
                                                jArr2 = jArr7;
                                                objArr2 = objArr15;
                                                j2 = j8;
                                            }
                                            i = i28;
                                            scopeMap2 = scopeMap3;
                                            i28 = i + 1;
                                            it3 = it2;
                                            scopeMap3 = scopeMap2;
                                            j8 = j2 >> 8;
                                            jArr7 = jArr2;
                                            objArr15 = objArr2;
                                        }
                                        it = it3;
                                        jArr = jArr7;
                                        objArr = objArr15;
                                        scopeMap = scopeMap3;
                                        if (i27 != 8) {
                                            break;
                                        }
                                    } else {
                                        it = it3;
                                        jArr = jArr7;
                                        objArr = objArr15;
                                        scopeMap = scopeMap3;
                                    }
                                    if (i26 == length5) {
                                        break;
                                    }
                                    i26++;
                                    it3 = it;
                                    scopeMap3 = scopeMap;
                                    jArr7 = jArr;
                                    objArr15 = objArr;
                                }
                            } else {
                                it = it3;
                                scopeMap = scopeMap3;
                            }
                        } else {
                            it = it3;
                            scopeMap = scopeMap3;
                            DerivedState derivedState4 = (DerivedState) objB;
                            Object obj5 = map.get(derivedState4);
                            SnapshotMutationPolicy h4 = derivedState4.getH();
                            if (h4 == null) {
                                h4 = SnapshotStateKt.l();
                            }
                            if (h4.a(derivedState4.u().f, obj5)) {
                                mutableVector2.c(derivedState4);
                            } else {
                                Object objB7 = scopeMap4.a.b(derivedState4);
                                if (objB7 != null) {
                                    if (objB7 instanceof MutableScatterSet) {
                                        MutableScatterSet mutableScatterSet8 = (MutableScatterSet) objB7;
                                        Object[] objArr17 = mutableScatterSet8.b;
                                        long[] jArr10 = mutableScatterSet8.a;
                                        int length7 = jArr10.length - 2;
                                        if (length7 >= 0) {
                                            int i32 = 0;
                                            while (true) {
                                                long j10 = jArr10[i32];
                                                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                    if (i32 != length7) {
                                                        break;
                                                        break;
                                                    }
                                                    i32++;
                                                } else {
                                                    int i33 = 8 - ((~(i32 - length7)) >>> 31);
                                                    for (int i34 = 0; i34 < i33; i34++) {
                                                        if ((j10 & 255) < 128) {
                                                            mutableScatterSet.c(objArr17[(i32 << 3) + i34]);
                                                            z = true;
                                                        }
                                                        j10 >>= 8;
                                                    }
                                                    if (i33 != 8) {
                                                        break;
                                                    }
                                                    if (i32 != length7) {
                                                        break;
                                                    }
                                                    i32++;
                                                }
                                            }
                                        }
                                    } else {
                                        mutableScatterSet.c(objB7);
                                        z = true;
                                    }
                                }
                            }
                        }
                        Object objB8 = scopeMap4.a.b(next);
                        if (objB8 != null) {
                            if (objB8 instanceof MutableScatterSet) {
                                MutableScatterSet mutableScatterSet9 = (MutableScatterSet) objB8;
                                Object[] objArr18 = mutableScatterSet9.b;
                                long[] jArr11 = mutableScatterSet9.a;
                                int length8 = jArr11.length - 2;
                                if (length8 >= 0) {
                                    int i35 = 0;
                                    while (true) {
                                        long j11 = jArr11[i35];
                                        if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                                            if (i35 != length8) {
                                                break;
                                                break;
                                            }
                                            i35++;
                                        } else {
                                            int i36 = 8 - ((~(i35 - length8)) >>> 31);
                                            for (int i37 = 0; i37 < i36; i37++) {
                                                if ((j11 & 255) < 128) {
                                                    mutableScatterSet.c(objArr18[(i35 << 3) + i37]);
                                                    z = true;
                                                }
                                                j11 >>= 8;
                                            }
                                            if (i36 != 8) {
                                                break;
                                            }
                                            if (i35 != length8) {
                                                break;
                                            }
                                            i35++;
                                        }
                                    }
                                }
                            } else {
                                mutableScatterSet.c(objB8);
                                z = true;
                            }
                        }
                    } else {
                        it = it3;
                        scopeMap = scopeMap3;
                    }
                    i25 = 2;
                    it3 = it;
                    scopeMap3 = scopeMap;
                }
            }
            if (mutableVector2.n()) {
                int i38 = mutableVector2.h;
                if (i38 > 0) {
                    Object[] objArr19 = mutableVector2.f;
                    int i39 = 0;
                    while (true) {
                        DerivedState derivedState5 = (DerivedState) objArr19[i39];
                        int b = SnapshotKt.j().getB();
                        Object objB9 = scopeMap4.a.b(derivedState5);
                        if (objB9 != null) {
                            boolean z3 = objB9 instanceof MutableScatterSet;
                            MutableScatterMap mutableScatterMap = this.f;
                            if (z3) {
                                MutableScatterSet mutableScatterSet10 = (MutableScatterSet) objB9;
                                Object[] objArr20 = mutableScatterSet10.b;
                                long[] jArr12 = mutableScatterSet10.a;
                                int length9 = jArr12.length - 2;
                                if (length9 >= 0) {
                                    int i40 = 0;
                                    while (true) {
                                        long j12 = jArr12[i40];
                                        objArr3 = objArr19;
                                        i2 = i39;
                                        if ((((~j12) << c) & j12 & j) != j) {
                                            int i41 = 8 - ((~(i40 - length9)) >>> 31);
                                            int i42 = 0;
                                            while (i42 < i41) {
                                                if ((j12 & 255) < 128) {
                                                    Object obj6 = objArr20[(i40 << 3) + i42];
                                                    MutableObjectIntMap mutableObjectIntMap2 = (MutableObjectIntMap) mutableScatterMap.b(obj6);
                                                    if (mutableObjectIntMap2 == null) {
                                                        mutableObjectIntMap = new MutableObjectIntMap();
                                                        mutableScatterMap.j(obj6, mutableObjectIntMap);
                                                    } else {
                                                        mutableObjectIntMap = mutableObjectIntMap2;
                                                    }
                                                    c(derivedState5, b, obj6, mutableObjectIntMap);
                                                }
                                                j12 >>= 8;
                                                i42++;
                                                mutableVector2 = mutableVector2;
                                            }
                                            mutableVector = mutableVector2;
                                            if (i41 != 8) {
                                                break;
                                            }
                                        } else {
                                            mutableVector = mutableVector2;
                                        }
                                        if (i40 == length9) {
                                            break;
                                        }
                                        i40++;
                                        i39 = i2;
                                        objArr19 = objArr3;
                                        mutableVector2 = mutableVector;
                                    }
                                } else {
                                    objArr3 = objArr19;
                                    i2 = i39;
                                    mutableVector = mutableVector2;
                                }
                            } else {
                                objArr3 = objArr19;
                                i2 = i39;
                                mutableVector = mutableVector2;
                                MutableObjectIntMap mutableObjectIntMap3 = (MutableObjectIntMap) mutableScatterMap.b(objB9);
                                if (mutableObjectIntMap3 == null) {
                                    mutableObjectIntMap3 = new MutableObjectIntMap();
                                    mutableScatterMap.j(objB9, mutableObjectIntMap3);
                                }
                                c(derivedState5, b, objB9, mutableObjectIntMap3);
                            }
                        } else {
                            objArr3 = objArr19;
                            i2 = i39;
                            mutableVector = mutableVector2;
                        }
                        int i43 = i2 + 1;
                        if (i43 >= i38) {
                            break;
                        }
                        i39 = i43;
                        objArr19 = objArr3;
                        mutableVector2 = mutableVector;
                    }
                } else {
                    mutableVector = mutableVector2;
                }
                mutableVector.h();
            }
            return z;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x008b A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:28:0x008d A[LOOP:0: B:15:0x0048->B:28:0x008d, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:37:0x0090 A[EDGE_INSN: B:37:0x0090->B:29:0x0090 BREAK  A[LOOP:0: B:15:0x0048->B:28:0x008d], SYNTHETIC] */
        public final void c(Object obj, int i, Object obj2, MutableObjectIntMap mutableObjectIntMap) {
            int i2;
            if (this.j > 0) {
                return;
            }
            int iC = mutableObjectIntMap.c(obj);
            if (iC < 0) {
                iC = ~iC;
                i2 = -1;
            } else {
                i2 = mutableObjectIntMap.c[iC];
            }
            mutableObjectIntMap.b[iC] = obj;
            mutableObjectIntMap.c[iC] = i;
            if ((obj instanceof DerivedState) && i2 != i) {
                DerivedSnapshotState.ResultRecord resultRecordU = ((DerivedState) obj).u();
                this.l.put(obj, resultRecordU.f);
                ObjectIntMap objectIntMap = resultRecordU.e;
                ScopeMap scopeMap = this.k;
                scopeMap.c(obj);
                Object[] objArr = objectIntMap.b;
                long[] jArr = objectIntMap.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j = jArr[i3];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        } else {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((j & 255) < 128) {
                                    StateObject stateObject = (StateObject) objArr[(i3 << 3) + i5];
                                    if (stateObject instanceof StateObjectImpl) {
                                        ((StateObjectImpl) stateObject).w(2);
                                    }
                                    scopeMap.a(stateObject, obj);
                                }
                                j >>= 8;
                            }
                            if (i4 != 8) {
                                break;
                            } else if (i3 != length) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                    }
                }
            }
            if (i2 == -1) {
                if (obj instanceof StateObjectImpl) {
                    ((StateObjectImpl) obj).w(2);
                }
                this.e.a(obj, obj2);
            }
        }

        public final void d(Object obj, Object obj2) {
            ScopeMap scopeMap = this.e;
            scopeMap.b(obj2, obj);
            if (!(obj2 instanceof DerivedState) || scopeMap.a.a(obj2)) {
                return;
            }
            this.k.c(obj2);
            this.l.remove(obj2);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x009d A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:28:0x009f A[LOOP:2: B:16:0x0066->B:28:0x009f, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:29:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:49:0x00ac A[EDGE_INSN: B:49:0x00ac->B:30:0x00ac BREAK  A[LOOP:2: B:16:0x0066->B:28:0x009f], SYNTHETIC] */
        public final void e(Function1 function1) {
            long[] jArr;
            long[] jArr2;
            long j;
            char c;
            long j2;
            int i;
            MutableScatterMap mutableScatterMap = this.f;
            long[] jArr3 = mutableScatterMap.a;
            int length = jArr3.length - 2;
            if (length < 0) {
                return;
            }
            int i2 = 0;
            while (true) {
                long j3 = jArr3[i2];
                char c2 = 7;
                long j4 = -9187201950435737472L;
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8;
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((j3 & 255) < 128) {
                            int i6 = (i2 << 3) + i5;
                            c = c2;
                            Object obj = mutableScatterMap.b[i6];
                            j2 = j4;
                            MutableObjectIntMap mutableObjectIntMap = (MutableObjectIntMap) mutableScatterMap.c[i6];
                            Boolean bool = (Boolean) function1.i(obj);
                            if (bool.booleanValue()) {
                                Object[] objArr = mutableObjectIntMap.b;
                                int[] iArr = mutableObjectIntMap.c;
                                long[] jArr4 = mutableObjectIntMap.a;
                                int i7 = i3;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    jArr2 = jArr3;
                                    j = j3;
                                    int i8 = 0;
                                    while (true) {
                                        long j5 = jArr4[i8];
                                        long[] jArr5 = jArr4;
                                        if ((((~j5) << c) & j5 & j2) != j2) {
                                            int i9 = 8 - ((~(i8 - length2)) >>> 31);
                                            for (int i10 = 0; i10 < i9; i10++) {
                                                if ((j5 & 255) < 128) {
                                                    int i11 = (i8 << 3) + i10;
                                                    Object obj2 = objArr[i11];
                                                    int i12 = iArr[i11];
                                                    d(obj, obj2);
                                                }
                                                j5 >>= i7;
                                            }
                                            if (i9 != i7) {
                                                break;
                                            }
                                            if (i8 != length2) {
                                                break;
                                            }
                                            i8++;
                                            jArr4 = jArr5;
                                            i7 = 8;
                                        } else if (i8 != length2) {
                                            break;
                                            break;
                                        } else {
                                            i8++;
                                            jArr4 = jArr5;
                                            i7 = 8;
                                        }
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    j = j3;
                                }
                            } else {
                                jArr2 = jArr3;
                                j = j3;
                            }
                            if (bool.booleanValue()) {
                                mutableScatterMap.i(i6);
                            }
                            i = 8;
                        } else {
                            jArr2 = jArr3;
                            j = j3;
                            c = c2;
                            j2 = j4;
                            i = i3;
                        }
                        i5++;
                        i3 = i;
                        j3 = j >> i;
                        c2 = c;
                        j4 = j2;
                        jArr3 = jArr2;
                    }
                    jArr = jArr3;
                    if (i4 != i3) {
                        return;
                    }
                } else {
                    jArr = jArr3;
                }
                if (i2 == length) {
                    return;
                }
                i2++;
                jArr3 = jArr;
            }
        }
    }

    public SnapshotStateObserver(Function1 function1) {
        this.a = function1;
    }

    public static final boolean a(SnapshotStateObserver snapshotStateObserver) {
        boolean z;
        Set set;
        Set set2;
        synchronized (snapshotStateObserver.f) {
            z = snapshotStateObserver.c;
        }
        if (z) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            AtomicReference atomicReference = snapshotStateObserver.b;
            while (true) {
                Object obj = atomicReference.get();
                set = null;
                objSubList = null;
                Object objSubList = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof Set) {
                    set2 = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        ComposerKt.c("Unexpected notification");
                        throw null;
                    }
                    List list = (List) obj;
                    set2 = (Set) list.get(0);
                    if (list.size() == 2) {
                        objSubList = list.get(1);
                    } else if (list.size() > 2) {
                        objSubList = list.subList(1, list.size());
                    }
                }
                Object obj2 = objSubList;
                do {
                    if (atomicReference.compareAndSet(obj, obj2)) {
                        set = set2;
                        break;
                    }
                } while (atomicReference.get() == obj);
            }
            if (set == null) {
                return z2;
            }
            synchronized (snapshotStateObserver.f) {
                MutableVector mutableVector = snapshotStateObserver.f;
                int i = mutableVector.h;
                if (i > 0) {
                    Object[] objArr = mutableVector.f;
                    int i2 = 0;
                    do {
                        z2 = ((ObservedScopeMap) objArr[i2]).b(set) || z2;
                        i2++;
                    } while (i2 < i);
                }
            }
        }
    }

    public final void b() {
        synchronized (this.f) {
            MutableVector mutableVector = this.f;
            int i = mutableVector.h;
            if (i > 0) {
                Object[] objArr = mutableVector.f;
                int i2 = 0;
                do {
                    ObservedScopeMap observedScopeMap = (ObservedScopeMap) objArr[i2];
                    observedScopeMap.e.a.d();
                    observedScopeMap.f.d();
                    observedScopeMap.k.a.d();
                    observedScopeMap.l.clear();
                    i2++;
                } while (i2 < i);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0074 A[Catch: all -> 0x0091, LOOP:1: B:14:0x002d->B:26:0x0074, LOOP_END, TryCatch #0 {all -> 0x0091, blocks: (B:4:0x0007, B:8:0x0011, B:27:0x0078, B:32:0x0083, B:37:0x0093, B:34:0x0088, B:11:0x0021, B:14:0x002d, B:16:0x0041, B:18:0x004f, B:20:0x0059, B:22:0x0069, B:26:0x0074, B:38:0x0097), top: B:43:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0078 A[EDGE_INSN: B:50:0x0078->B:27:0x0078 BREAK  A[LOOP:1: B:14:0x002d->B:26:0x0074], SYNTHETIC] */
    public final void c(Object obj) {
        int i;
        synchronized (this.f) {
            try {
                MutableVector mutableVector = this.f;
                int i2 = mutableVector.h;
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    Object[] objArr = mutableVector.f;
                    if (i3 < i2) {
                        ObservedScopeMap observedScopeMap = (ObservedScopeMap) objArr[i3];
                        MutableObjectIntMap mutableObjectIntMap = (MutableObjectIntMap) observedScopeMap.f.h(obj);
                        if (mutableObjectIntMap == null) {
                            i = i3;
                        } else {
                            Object[] objArr2 = mutableObjectIntMap.b;
                            int[] iArr = mutableObjectIntMap.c;
                            long[] jArr = mutableObjectIntMap.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i5 = 0;
                                while (true) {
                                    long j = jArr[i5];
                                    i = i3;
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i6 = 8 - ((~(i5 - length)) >>> 31);
                                        for (int i7 = 0; i7 < i6; i7++) {
                                            if ((j & 255) < 128) {
                                                int i8 = (i5 << 3) + i7;
                                                Object obj2 = objArr2[i8];
                                                int i9 = iArr[i8];
                                                observedScopeMap.d(obj, obj2);
                                            }
                                            j >>= 8;
                                        }
                                        if (i6 != 8) {
                                            break;
                                        }
                                        if (i5 != length) {
                                            break;
                                        }
                                        i5++;
                                        i3 = i;
                                    } else if (i5 != length) {
                                        break;
                                        break;
                                    } else {
                                        i5++;
                                        i3 = i;
                                    }
                                }
                            } else {
                                i = i3;
                            }
                        }
                        if (!(observedScopeMap.f.e != 0)) {
                            i4++;
                        } else if (i4 > 0) {
                            Object[] objArr3 = mutableVector.f;
                            objArr3[i - i4] = objArr3[i];
                        }
                        i3 = i + 1;
                    } else {
                        int i10 = i2 - i4;
                        Arrays.fill(objArr, i10, i2, (Object) null);
                        mutableVector.h = i10;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(Function1 function1) {
        synchronized (this.f) {
            try {
                MutableVector mutableVector = this.f;
                int i = mutableVector.h;
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    Object[] objArr = mutableVector.f;
                    if (i2 < i) {
                        ObservedScopeMap observedScopeMap = (ObservedScopeMap) objArr[i2];
                        observedScopeMap.e(function1);
                        if (!(observedScopeMap.f.e != 0)) {
                            i3++;
                        } else if (i3 > 0) {
                            Object[] objArr2 = mutableVector.f;
                            objArr2[i2 - i3] = objArr2[i2];
                        }
                        i2++;
                    } else {
                        int i4 = i - i3;
                        Arrays.fill(objArr, i4, i, (Object) null);
                        mutableVector.h = i4;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(Object obj, Function1 function1, Function0 function0) {
        Object obj2;
        ObservedScopeMap observedScopeMap;
        synchronized (this.f) {
            MutableVector mutableVector = this.f;
            int i = mutableVector.h;
            if (i <= 0) {
                obj2 = null;
                break;
            }
            Object[] objArr = mutableVector.f;
            int i2 = 0;
            while (true) {
                obj2 = objArr[i2];
                if (((ObservedScopeMap) obj2).a == function1) {
                    break;
                }
                i2++;
                if (i2 >= i) {
                    obj2 = null;
                    break;
                }
            }
            observedScopeMap = (ObservedScopeMap) obj2;
            if (observedScopeMap == null) {
                function1.getClass();
                TypeIntrinsics.c(1, function1);
                observedScopeMap = new ObservedScopeMap(function1);
                mutableVector.c(observedScopeMap);
            }
        }
        ObservedScopeMap observedScopeMap2 = this.h;
        long j = this.i;
        if (j != -1 && j != Thread.currentThread().getId()) {
            StringBuilder sbI = wa.i(j, "Detected multithreaded access to SnapshotStateObserver: previousThreadId=", "), currentThread={id=");
            sbI.append(Thread.currentThread().getId());
            sbI.append(", name=");
            h9.p(sbI, Thread.currentThread().getName(), "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
            return;
        }
        try {
            this.h = observedScopeMap;
            this.i = Thread.currentThread().getId();
            observedScopeMap.a(obj, this.e, function0);
        } finally {
            this.h = observedScopeMap2;
            this.i = j;
        }
    }
}
