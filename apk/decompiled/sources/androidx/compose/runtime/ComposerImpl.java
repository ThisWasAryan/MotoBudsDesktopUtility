package androidx.compose.runtime;

import androidx.collection.MutableIntIntMap;
import androidx.collection.MutableObjectIntMap;
import androidx.collection.MutableScatterMap;
import androidx.collection.ScatterMapKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.changelist.ChangeList;
import androidx.compose.runtime.changelist.ComposerChangeListWriter;
import androidx.compose.runtime.changelist.FixupList;
import androidx.compose.runtime.changelist.Operation;
import androidx.compose.runtime.changelist.Operations;
import androidx.compose.runtime.collection.IdentityArrayMap;
import androidx.compose.runtime.collection.IdentityArraySet;
import androidx.compose.runtime.collection.IntMap;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.collection.ScopeMap;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.IntRef;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.tooling.InspectionTablesKt;
import androidx.compose.ui.node.UiApplier;
import defpackage.e3;
import defpackage.h9;
import defpackage.j;
import defpackage.l;
import defpackage.wa;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/runtime/ComposerImpl;", "Landroidx/compose/runtime/Composer;", "CompositionContextHolder", "CompositionContextImpl", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ComposerImpl implements Composer {
    public int A;
    public boolean B;
    public boolean E;
    public SlotReader F;
    public SlotTable G;
    public SlotWriter H;
    public boolean I;
    public PersistentCompositionLocalMap J;
    public ChangeList K;
    public final ComposerChangeListWriter L;
    public Anchor M;
    public FixupList N;
    public boolean O;
    public int P;
    public final UiApplier a;
    public final CompositionContext b;
    public final SlotTable c;
    public final HashSet d;
    public final ChangeList e;
    public final ChangeList f;
    public final CompositionImpl g;
    public Pending i;
    public int j;
    public int l;
    public int[] n;
    public MutableIntIntMap o;
    public boolean p;
    public boolean q;
    public IntMap u;
    public boolean v;
    public boolean x;
    public int z;
    public final Stack h = new Stack();
    public final IntStack k = new IntStack();
    public final IntStack m = new IntStack();
    public final ArrayList r = new ArrayList();
    public final IntStack s = new IntStack();
    public PersistentCompositionLocalMap t = PersistentCompositionLocalHashMap.k;
    public final IntStack w = new IntStack();
    public int y = -1;
    public final ComposerImpl$derivedStateObserver$1 C = new DerivedStateObserver() { // from class: androidx.compose.runtime.ComposerImpl$derivedStateObserver$1
        @Override // androidx.compose.runtime.DerivedStateObserver
        public final void a() {
            this.a.z--;
        }

        @Override // androidx.compose.runtime.DerivedStateObserver
        public final void start() {
            this.a.z++;
        }
    };
    public final Stack D = new Stack();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/runtime/ComposerImpl$CompositionContextImpl;", "Landroidx/compose/runtime/CompositionContext;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class CompositionContextImpl extends CompositionContext {
        public final int a;
        public final boolean b;
        public final boolean c;
        public final CompositionObserverHolder d;
        public HashSet e;
        public final LinkedHashSet f = new LinkedHashSet();
        public final ParcelableSnapshotMutableState g = SnapshotStateKt.e(PersistentCompositionLocalHashMap.k, ReferentialEqualityPolicy.a);

        public CompositionContextImpl(int i, boolean z, boolean z2, CompositionObserverHolder compositionObserverHolder) {
            this.a = i;
            this.b = z;
            this.c = z2;
            this.d = compositionObserverHolder;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void a(CompositionImpl compositionImpl, ComposableLambdaImpl composableLambdaImpl) {
            ComposerImpl.this.b.a(compositionImpl, composableLambdaImpl);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void b(MovableContentStateReference movableContentStateReference) {
            ComposerImpl.this.b.b(movableContentStateReference);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void c() {
            ComposerImpl.this.z--;
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getB() {
            return this.b;
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getC() {
            return this.c;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final PersistentCompositionLocalMap f() {
            return (PersistentCompositionLocalMap) this.g.getF();
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: g, reason: from getter */
        public final int getA() {
            return this.a;
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: h */
        public final CoroutineContext getU() {
            return ComposerImpl.this.b.getU();
        }

        @Override // androidx.compose.runtime.CompositionContext
        /* JADX INFO: renamed from: i, reason: from getter */
        public final CompositionObserverHolder getD() {
            return this.d;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void j(MovableContentStateReference movableContentStateReference) {
            ComposerImpl.this.b.j(movableContentStateReference);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void k(CompositionImpl compositionImpl) {
            ComposerImpl composerImpl = ComposerImpl.this;
            CompositionContext compositionContext = composerImpl.b;
            compositionContext.k(composerImpl.g);
            compositionContext.k(compositionImpl);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void l(MovableContentStateReference movableContentStateReference, MovableContentState movableContentState) {
            ComposerImpl.this.b.l(movableContentStateReference, movableContentState);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final MovableContentState m(MovableContentStateReference movableContentStateReference) {
            return ComposerImpl.this.b.m(movableContentStateReference);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void n(Set set) {
            HashSet hashSet = this.e;
            if (hashSet == null) {
                hashSet = new HashSet();
                this.e = hashSet;
            }
            hashSet.add(set);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void o(ComposerImpl composerImpl) {
            this.f.add(composerImpl);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void p(CompositionImpl compositionImpl) {
            ComposerImpl.this.b.p(compositionImpl);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void q() {
            ComposerImpl.this.z++;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void r(Composer composer) {
            HashSet<Set> hashSet = this.e;
            if (hashSet != null) {
                for (Set set : hashSet) {
                    composer.getClass();
                    set.remove(((ComposerImpl) composer).c);
                }
            }
            TypeIntrinsics.a(this.f).remove(composer);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void s(CompositionImpl compositionImpl) {
            ComposerImpl.this.b.s(compositionImpl);
        }

        public final void t() {
            LinkedHashSet<ComposerImpl> linkedHashSet = this.f;
            if (linkedHashSet.isEmpty()) {
                return;
            }
            HashSet hashSet = this.e;
            if (hashSet != null) {
                for (ComposerImpl composerImpl : linkedHashSet) {
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        ((Set) it.next()).remove(composerImpl.c);
                    }
                }
            }
            linkedHashSet.clear();
        }
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [androidx.compose.runtime.ComposerImpl$derivedStateObserver$1] */
    public ComposerImpl(UiApplier uiApplier, CompositionContext compositionContext, SlotTable slotTable, HashSet hashSet, ChangeList changeList, ChangeList changeList2, CompositionImpl compositionImpl) {
        this.a = uiApplier;
        this.b = compositionContext;
        this.c = slotTable;
        this.d = hashSet;
        this.e = changeList;
        this.f = changeList2;
        this.g = compositionImpl;
        SlotReader slotReaderC = slotTable.c();
        slotReaderC.c();
        this.F = slotReaderC;
        SlotTable slotTable2 = new SlotTable();
        this.G = slotTable2;
        SlotWriter slotWriterE = slotTable2.e();
        slotWriterE.e();
        this.H = slotWriterE;
        this.L = new ComposerChangeListWriter(this, changeList);
        SlotReader slotReaderC2 = this.G.c();
        try {
            Anchor anchorA = slotReaderC2.a(0);
            slotReaderC2.c();
            this.M = anchorA;
            this.N = new FixupList();
        } catch (Throwable th) {
            slotReaderC2.c();
            throw th;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x01f4 */
    /* JADX WARN: Code duplicated, block: B:78:0x01ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int j0(androidx.compose.runtime.ComposerImpl r19, int r20, boolean r21, int r22) {
        /*
            Method dump skipped, instruction units count: 629
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.j0(androidx.compose.runtime.ComposerImpl, int, boolean, int):int");
    }

    @Override // androidx.compose.runtime.Composer
    public final void A() {
        if (!this.q) {
            ComposerKt.c("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        this.q = false;
        if (this.O) {
            ComposerKt.c("useNode() called while inserting");
            throw null;
        }
        SlotReader slotReader = this.F;
        Object objI = slotReader.i(slotReader.i);
        ComposerChangeListWriter composerChangeListWriter = this.L;
        composerChangeListWriter.h.a.add(objI);
        if (this.x && (objI instanceof ComposeNodeLifecycleCallback)) {
            composerChangeListWriter.f();
            composerChangeListWriter.b.a.i(Operation.UseCurrentNode.c);
        }
    }

    @Override // androidx.compose.runtime.Composer
    public final void B(RecomposeScope recomposeScope) {
        RecomposeScopeImpl recomposeScopeImpl = recomposeScope instanceof RecomposeScopeImpl ? (RecomposeScopeImpl) recomposeScope : null;
        if (recomposeScopeImpl == null) {
            return;
        }
        recomposeScopeImpl.a |= 1;
    }

    @Override // androidx.compose.runtime.Composer
    public final void C(Object obj) {
        if (obj instanceof RememberObserver) {
            if (this.O) {
                Operations operations = this.L.b.a;
                Operation.Remember remember = Operation.Remember.c;
                int i = remember.b;
                operations.j(remember);
                Operations.WriteScope.b(operations, 0, (RememberObserver) obj);
                int i2 = operations.g;
                int i3 = remember.a;
                if (i2 != Operations.b(operations, i3) || operations.h != Operations.b(operations, i)) {
                    StringBuilder sb = new StringBuilder();
                    int i4 = 0;
                    for (int i5 = 0; i5 < i3; i5++) {
                        if (((1 << i5) & operations.g) != 0) {
                            if (i4 > 0) {
                                sb.append(", ");
                            }
                            sb.append(remember.b(i5));
                            i4++;
                        }
                    }
                    String string = sb.toString();
                    StringBuilder sb2 = new StringBuilder();
                    int i6 = 0;
                    for (int i7 = 0; i7 < i; i7++) {
                        if (((1 << i7) & operations.h) != 0) {
                            if (i4 > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(remember.c(i7));
                            i6++;
                        }
                    }
                    String string2 = sb2.toString();
                    StringBuilder sb3 = new StringBuilder("Error while pushing ");
                    sb3.append(remember);
                    sb3.append(". Not all arguments were provided. Missing ");
                    sb3.append(i4);
                    sb3.append(" int arguments (");
                    e3.B(sb3, string, ") and ", i6, " object arguments (");
                    h9.g(l.p(sb3, string2, ")."));
                    return;
                }
            }
            this.d.add(obj);
            RememberObserverHolder rememberObserverHolder = new RememberObserverHolder();
            rememberObserverHolder.a = (RememberObserver) obj;
            obj = rememberObserverHolder;
        }
        y0(obj);
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: D, reason: from getter */
    public final int getP() {
        return this.P;
    }

    @Override // androidx.compose.runtime.Composer
    public final CompositionContext E() {
        ComposerImpl composerImpl;
        o0(206, ComposerKt.e);
        if (this.O) {
            SlotWriter.s(this.H);
        }
        Object objC0 = c0();
        CompositionContextHolder compositionContextHolder = objC0 instanceof CompositionContextHolder ? (CompositionContextHolder) objC0 : null;
        if (compositionContextHolder == null) {
            composerImpl = this;
            compositionContextHolder = new CompositionContextHolder(composerImpl.new CompositionContextImpl(this.P, this.p, this.B, this.g.v));
            composerImpl.y0(compositionContextHolder);
        } else {
            composerImpl = this;
        }
        CompositionContextImpl compositionContextImpl = compositionContextHolder.f;
        compositionContextImpl.g.setValue(composerImpl.O());
        composerImpl.T(false);
        return compositionContextImpl;
    }

    @Override // androidx.compose.runtime.Composer
    public final void F() {
        T(false);
    }

    @Override // androidx.compose.runtime.Composer
    public final void G() {
        T(false);
    }

    @Override // androidx.compose.runtime.Composer
    public final void H() {
        T(true);
    }

    @Override // androidx.compose.runtime.Composer
    public final boolean I(Object obj) {
        if (Intrinsics.a(c0(), obj)) {
            return false;
        }
        y0(obj);
        return true;
    }

    @Override // androidx.compose.runtime.Composer
    public final void J(Function0 function0) {
        Operations operations = this.L.b.a;
        Operation.SideEffect sideEffect = Operation.SideEffect.c;
        int i = sideEffect.b;
        operations.j(sideEffect);
        Operations.WriteScope.b(operations, 0, function0);
        int i2 = operations.g;
        int i3 = sideEffect.a;
        if (i2 == Operations.b(operations, i3) && operations.h == Operations.b(operations, i)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            if (((1 << i5) & operations.g) != 0) {
                if (i4 > 0) {
                    sb.append(", ");
                }
                sb.append(sideEffect.b(i5));
                i4++;
            }
        }
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        int i6 = 0;
        for (int i7 = 0; i7 < i; i7++) {
            if (((1 << i7) & operations.h) != 0) {
                if (i4 > 0) {
                    sb2.append(", ");
                }
                sb2.append(sideEffect.c(i7));
                i6++;
            }
        }
        String string2 = sb2.toString();
        StringBuilder sb3 = new StringBuilder("Error while pushing ");
        sb3.append(sideEffect);
        sb3.append(". Not all arguments were provided. Missing ");
        sb3.append(i4);
        sb3.append(" int arguments (");
        e3.B(sb3, string, ") and ", i6, " object arguments (");
        h9.g(l.p(sb3, string2, ")."));
    }

    public final void K() {
        L();
        this.h.a.clear();
        this.k.b = 0;
        this.m.b = 0;
        this.s.b = 0;
        this.w.b = 0;
        this.u = null;
        SlotReader slotReader = this.F;
        if (!slotReader.f) {
            slotReader.c();
        }
        SlotWriter slotWriter = this.H;
        if (!slotWriter.u) {
            slotWriter.e();
        }
        FixupList fixupList = this.N;
        fixupList.b.c();
        fixupList.a.c();
        N();
        this.P = 0;
        this.z = 0;
        this.q = false;
        this.O = false;
        this.x = false;
        this.E = false;
        this.y = -1;
    }

    public final void L() {
        this.i = null;
        this.j = 0;
        this.l = 0;
        this.P = 0;
        this.q = false;
        ComposerChangeListWriter composerChangeListWriter = this.L;
        composerChangeListWriter.c = false;
        composerChangeListWriter.d.b = 0;
        composerChangeListWriter.f = 0;
        this.D.a.clear();
        this.n = null;
        this.o = null;
    }

    public final int M(int i, int i2, int i3) {
        int iHashCode;
        Object objB;
        if (i == i2) {
            return i3;
        }
        SlotReader slotReader = this.F;
        int[] iArr = slotReader.b;
        if (SlotTableKt.c(iArr, i)) {
            Object objJ = slotReader.j(iArr, i);
            if (objJ == null) {
                iHashCode = 0;
            } else if (objJ instanceof Enum) {
                iHashCode = ((Enum) objJ).ordinal();
            } else {
                iHashCode = objJ instanceof MovableContent ? 126665345 : objJ.hashCode();
            }
        } else {
            int i4 = slotReader.b[i * 5];
            iHashCode = (i4 != 207 || (objB = slotReader.b(iArr, i)) == null || objB.equals(Composer.Companion.a)) ? i4 : objB.hashCode();
        }
        return iHashCode == 126665345 ? iHashCode : Integer.rotateLeft(M(this.F.b[(i * 5) + 2], i2, i3), 3) ^ iHashCode;
    }

    public final void N() {
        ComposerKt.g(this.H.u);
        SlotTable slotTable = new SlotTable();
        this.G = slotTable;
        SlotWriter slotWriterE = slotTable.e();
        slotWriterE.e();
        this.H = slotWriterE;
    }

    public final PersistentCompositionLocalMap O() {
        PersistentCompositionLocalMap persistentCompositionLocalMap = this.J;
        return persistentCompositionLocalMap != null ? persistentCompositionLocalMap : P(this.F.i);
    }

    public final PersistentCompositionLocalMap P(int i) {
        PersistentCompositionLocalMap persistentCompositionLocalMap;
        Object obj;
        Object obj2;
        int i2;
        boolean z = this.O;
        OpaqueKey opaqueKey = ComposerKt.c;
        if (z && this.I) {
            int iY = this.H.t;
            while (iY > 0) {
                SlotWriter slotWriter = this.H;
                if (slotWriter.b[slotWriter.n(iY) * 5] == 202) {
                    SlotWriter slotWriter2 = this.H;
                    int iN = slotWriter2.n(iY);
                    int i3 = 0;
                    if (SlotTableKt.c(slotWriter2.b, iN)) {
                        Object[] objArr = slotWriter2.c;
                        int[] iArr = slotWriter2.b;
                        int i4 = iN * 5;
                        int i5 = iArr[i4 + 4];
                        switch (iArr[i4 + 1] >> 30) {
                            case 0:
                                i2 = 0;
                                break;
                            case 1:
                            case 2:
                            case 4:
                                i2 = 1;
                                break;
                            case 3:
                            case 5:
                            case 6:
                                i2 = 2;
                                break;
                            default:
                                i2 = 3;
                                break;
                        }
                        obj = objArr[i2 + i5];
                    } else {
                        obj = null;
                    }
                    if (Intrinsics.a(obj, opaqueKey)) {
                        SlotWriter slotWriter3 = this.H;
                        int iN2 = slotWriter3.n(iY);
                        if (SlotTableKt.b(slotWriter3.b, iN2)) {
                            Object[] objArr2 = slotWriter3.c;
                            int[] iArr2 = slotWriter3.b;
                            int iF = slotWriter3.f(iArr2, iN2);
                            switch (iArr2[(iN2 * 5) + 1] >> 29) {
                                case 0:
                                    break;
                                case 1:
                                case 2:
                                case 4:
                                    i3 = 1;
                                    break;
                                case 3:
                                case 5:
                                case 6:
                                    i3 = 2;
                                    break;
                                default:
                                    i3 = 3;
                                    break;
                            }
                            obj2 = objArr2[i3 + iF];
                        } else {
                            obj2 = Composer.Companion.a;
                        }
                        obj2.getClass();
                        PersistentCompositionLocalMap persistentCompositionLocalMap2 = (PersistentCompositionLocalMap) obj2;
                        this.J = persistentCompositionLocalMap2;
                        return persistentCompositionLocalMap2;
                    }
                }
                SlotWriter slotWriter4 = this.H;
                iY = slotWriter4.y(slotWriter4.b, iY);
            }
        }
        if (this.F.c > 0) {
            while (i > 0) {
                SlotReader slotReader = this.F;
                int[] iArr3 = slotReader.b;
                int i6 = i * 5;
                if (iArr3[i6] == 202 && Intrinsics.a(slotReader.j(iArr3, i), opaqueKey)) {
                    IntMap intMap = this.u;
                    if (intMap == null || (persistentCompositionLocalMap = (PersistentCompositionLocalMap) intMap.a.get(i)) == null) {
                        SlotReader slotReader2 = this.F;
                        Object objB = slotReader2.b(slotReader2.b, i);
                        objB.getClass();
                        persistentCompositionLocalMap = (PersistentCompositionLocalMap) objB;
                    }
                    this.J = persistentCompositionLocalMap;
                    return persistentCompositionLocalMap;
                }
                i = this.F.b[i6 + 2];
            }
        }
        PersistentCompositionLocalMap persistentCompositionLocalMap3 = this.t;
        this.J = persistentCompositionLocalMap3;
        return persistentCompositionLocalMap3;
    }

    public final void Q(IdentityArrayMap identityArrayMap, ComposableLambdaImpl composableLambdaImpl) {
        if (this.E) {
            ComposerKt.c("Reentrant composition is not supported");
            throw null;
        }
        android.os.Trace.beginSection("Compose:recompose");
        try {
            this.A = SnapshotKt.j().getB();
            this.u = null;
            int i = identityArrayMap.c;
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.r;
                if (i2 >= i) {
                    CollectionsKt.Z(arrayList, ComposerKt.f);
                    this.j = 0;
                    this.E = true;
                    try {
                        r0();
                        Object objC0 = c0();
                        if (objC0 != composableLambdaImpl && composableLambdaImpl != null) {
                            y0(composableLambdaImpl);
                        }
                        ComposerImpl$derivedStateObserver$1 composerImpl$derivedStateObserver$1 = this.C;
                        MutableVector mutableVectorB = SnapshotStateKt.b();
                        try {
                            mutableVectorB.c(composerImpl$derivedStateObserver$1);
                            OpaqueKey opaqueKey = ComposerKt.a;
                            if (composableLambdaImpl != null) {
                                o0(200, opaqueKey);
                                ActualJvm_jvmKt.a(this, composableLambdaImpl);
                                T(false);
                            } else if (!this.v || objC0 == null || objC0.equals(Composer.Companion.a)) {
                                k0();
                            } else {
                                o0(200, opaqueKey);
                                TypeIntrinsics.c(2, objC0);
                                ActualJvm_jvmKt.a(this, (Function2) objC0);
                                T(false);
                            }
                            mutableVectorB.p(mutableVectorB.h - 1);
                            W();
                            this.E = false;
                            arrayList.clear();
                            N();
                            android.os.Trace.endSection();
                            return;
                        } catch (Throwable th) {
                            mutableVectorB.p(mutableVectorB.h - 1);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        this.E = false;
                        arrayList.clear();
                        K();
                        N();
                        throw th2;
                    }
                }
                Object obj = identityArrayMap.a[i2];
                obj.getClass();
                IdentityArraySet identityArraySet = (IdentityArraySet) identityArrayMap.b[i2];
                RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) obj;
                Anchor anchor = recomposeScopeImpl.c;
                if (anchor == null) {
                    android.os.Trace.endSection();
                    return;
                } else {
                    arrayList.add(new Invalidation(recomposeScopeImpl, anchor.a, identityArraySet));
                    i2++;
                }
            }
        } catch (Throwable th3) {
            android.os.Trace.endSection();
            throw th3;
        }
    }

    public final void R(int i, int i2) {
        if (i <= 0 || i == i2) {
            return;
        }
        R(this.F.b[(i * 5) + 2], i2);
        if (SlotTableKt.d(this.F.b, i)) {
            this.L.h.a.add(this.F.i(i));
        }
    }

    public final void S() {
        this.x = this.y >= 0;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0256  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void T(boolean z) {
        Throwable th;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        Pending pending;
        ArrayList arrayList;
        int i6;
        int i7;
        Object obj;
        Object obj2;
        int i8;
        int i9;
        if (this.O) {
            SlotWriter slotWriter = this.H;
            int i10 = slotWriter.t;
            int i11 = slotWriter.b[slotWriter.n(i10) * 5];
            SlotWriter slotWriter2 = this.H;
            int iN = slotWriter2.n(i10);
            if (SlotTableKt.c(slotWriter2.b, iN)) {
                Object[] objArr = slotWriter2.c;
                int[] iArr = slotWriter2.b;
                int i12 = iN * 5;
                int i13 = iArr[i12 + 4];
                switch (iArr[i12 + 1] >> 30) {
                    case 0:
                        i9 = 0;
                        break;
                    case 1:
                    case 2:
                    case 4:
                        i9 = 1;
                        break;
                    case 3:
                    case 5:
                    case 6:
                        i9 = 2;
                        break;
                    default:
                        i9 = 3;
                        break;
                }
                obj = objArr[i9 + i13];
            } else {
                obj = null;
            }
            SlotWriter slotWriter3 = this.H;
            int iN2 = slotWriter3.n(i10);
            if (SlotTableKt.b(slotWriter3.b, iN2)) {
                Object[] objArr2 = slotWriter3.c;
                int[] iArr2 = slotWriter3.b;
                int iF = slotWriter3.f(iArr2, iN2);
                switch (iArr2[(iN2 * 5) + 1] >> 29) {
                    case 0:
                        i8 = 0;
                        break;
                    case 1:
                    case 2:
                    case 4:
                        i8 = 1;
                        break;
                    case 3:
                    case 5:
                    case 6:
                        i8 = 2;
                        break;
                    default:
                        i8 = 3;
                        break;
                }
                obj2 = objArr2[i8 + iF];
            } else {
                obj2 = Composer.Companion.a;
            }
            u0(obj, i11, obj2);
        } else {
            SlotReader slotReader = this.F;
            int i14 = slotReader.i;
            int[] iArr3 = slotReader.b;
            int i15 = iArr3[i14 * 5];
            Object objJ = slotReader.j(iArr3, i14);
            SlotReader slotReader2 = this.F;
            u0(objJ, i15, slotReader2.b(slotReader2.b, i14));
        }
        int i16 = this.l;
        Pending pending2 = this.i;
        ArrayList arrayList2 = this.r;
        ComposerChangeListWriter composerChangeListWriter = this.L;
        if (pending2 != null) {
            HashMap map = pending2.e;
            int i17 = pending2.b;
            ArrayList arrayList3 = pending2.a;
            if (arrayList3.size() > 0) {
                ArrayList arrayList4 = pending2.d;
                HashSet hashSet = new HashSet(arrayList4.size());
                int size = arrayList4.size();
                for (int i18 = 0; i18 < size; i18++) {
                    hashSet.add(arrayList4.get(i18));
                }
                th = null;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int size2 = arrayList4.size();
                int size3 = arrayList3.size();
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                while (i19 < size3) {
                    KeyInfo keyInfo = (KeyInfo) arrayList3.get(i19);
                    if (hashSet.contains(keyInfo)) {
                        i2 = i19;
                        i3 = i17;
                        if (!linkedHashSet.contains(keyInfo)) {
                            if (i20 < size2) {
                                KeyInfo keyInfo2 = (KeyInfo) arrayList4.get(i20);
                                if (keyInfo2 != keyInfo) {
                                    int iA = pending2.a(keyInfo2);
                                    linkedHashSet.add(keyInfo2);
                                    i6 = i21;
                                    if (iA != i6) {
                                        GroupInfo groupInfo = (GroupInfo) map.get(Integer.valueOf(keyInfo2.c));
                                        int i22 = groupInfo != null ? groupInfo.c : keyInfo2.d;
                                        i4 = size2;
                                        int i23 = iA + i3;
                                        i5 = i20;
                                        int i24 = i6 + i3;
                                        if (i22 > 0) {
                                            pending = pending2;
                                            int i25 = composerChangeListWriter.l;
                                            if (i25 > 0) {
                                                arrayList = arrayList3;
                                                if (composerChangeListWriter.j == i23 - i25 && composerChangeListWriter.k == i24 - i25) {
                                                    composerChangeListWriter.l = i25 + i22;
                                                }
                                            } else {
                                                arrayList = arrayList3;
                                            }
                                            composerChangeListWriter.g();
                                            composerChangeListWriter.j = i23;
                                            composerChangeListWriter.k = i24;
                                            composerChangeListWriter.l = i22;
                                        } else {
                                            pending = pending2;
                                            arrayList = arrayList3;
                                            composerChangeListWriter.getClass();
                                        }
                                        if (iA > i6) {
                                            for (GroupInfo groupInfo2 : map.values()) {
                                                int i26 = groupInfo2.b;
                                                if (iA <= i26 && i26 < iA + i22) {
                                                    groupInfo2.b = (i26 - iA) + i6;
                                                } else if (i6 <= i26 && i26 < iA) {
                                                    groupInfo2.b = i26 + i22;
                                                }
                                            }
                                        } else if (i6 > iA) {
                                            for (GroupInfo groupInfo3 : map.values()) {
                                                int i27 = groupInfo3.b;
                                                if (iA <= i27 && i27 < iA + i22) {
                                                    groupInfo3.b = (i27 - iA) + i6;
                                                } else if (iA + 1 <= i27 && i27 < i6) {
                                                    groupInfo3.b = i27 - i22;
                                                }
                                            }
                                        }
                                    } else {
                                        i4 = size2;
                                        i5 = i20;
                                        pending = pending2;
                                        arrayList = arrayList3;
                                    }
                                    i7 = i2;
                                } else {
                                    i4 = size2;
                                    i5 = i20;
                                    pending = pending2;
                                    arrayList = arrayList3;
                                    i6 = i21;
                                    i7 = i2 + 1;
                                }
                                i20 = i5 + 1;
                                GroupInfo groupInfo4 = (GroupInfo) map.get(Integer.valueOf(keyInfo2.c));
                                int i28 = (groupInfo4 != null ? groupInfo4.c : keyInfo2.d) + i6;
                                i19 = i7;
                                linkedHashSet = linkedHashSet;
                                i21 = i28;
                                size2 = i4;
                                i17 = i3;
                                pending2 = pending;
                                arrayList3 = arrayList;
                            } else {
                                i19 = i2;
                                i17 = i3;
                            }
                        }
                    } else {
                        int iA2 = pending2.a(keyInfo);
                        i2 = i19;
                        int i29 = keyInfo.c;
                        i3 = i17;
                        composerChangeListWriter.j(iA2 + i3, keyInfo.d);
                        pending2.b(i29, 0);
                        composerChangeListWriter.f = (i29 - composerChangeListWriter.a.F.g) + composerChangeListWriter.f;
                        this.F.k(i29);
                        g0();
                        this.F.l();
                        ComposerKt.a(arrayList2, i29, this.F.b[(i29 * 5) + 3] + i29);
                    }
                    i19 = i2 + 1;
                    i17 = i3;
                }
                composerChangeListWriter.g();
                if (arrayList3.size() > 0) {
                    SlotReader slotReader3 = this.F;
                    composerChangeListWriter.f = (slotReader3.h - composerChangeListWriter.a.F.g) + composerChangeListWriter.f;
                    slotReader3.m();
                }
            } else {
                th = null;
            }
        } else {
            th = null;
        }
        int i30 = this.j;
        while (true) {
            SlotReader slotReader4 = this.F;
            if (slotReader4.j <= 0 && (i = slotReader4.g) != slotReader4.h) {
                g0();
                composerChangeListWriter.j(i30, this.F.l());
                ComposerKt.a(arrayList2, i, this.F.g);
            }
        }
        boolean z2 = this.O;
        if (z2) {
            if (z) {
                FixupList fixupList = this.N;
                Operations operations = fixupList.b;
                if (!operations.g()) {
                    ComposerKt.c("Cannot end node insertion, there are no pending operations that can be realized.");
                    throw th;
                }
                Operations operations2 = fixupList.a;
                if (operations.f()) {
                    j.z("Cannot pop(), because the stack is empty.");
                    return;
                }
                Operation[] operationArr = operations.a;
                int i31 = operations.b - 1;
                operations.b = i31;
                Operation operation = operationArr[i31];
                operation.getClass();
                int i32 = operation.a;
                int i33 = operation.b;
                operations.a[operations.b] = th;
                operations2.j(operation);
                int i34 = operations.f;
                int i35 = operations2.f;
                for (int i36 = 0; i36 < i33; i36++) {
                    i35--;
                    i34--;
                    Object[] objArr3 = operations2.e;
                    Object[] objArr4 = operations.e;
                    objArr3[i35] = objArr4[i34];
                    objArr4[i34] = th;
                }
                int i37 = operations.d;
                int i38 = operations2.d;
                for (int i39 = 0; i39 < i32; i39++) {
                    i38--;
                    i37--;
                    int[] iArr4 = operations2.c;
                    int[] iArr5 = operations.c;
                    iArr4[i38] = iArr5[i37];
                    iArr5[i37] = 0;
                }
                operations.f -= i33;
                operations.d -= i32;
                i16 = 1;
            }
            SlotReader slotReader5 = this.F;
            int i40 = slotReader5.j;
            if (i40 <= 0) {
                j.x("Unbalanced begin/end empty");
                return;
            }
            slotReader5.j = i40 - 1;
            SlotWriter slotWriter4 = this.H;
            int i41 = slotWriter4.t;
            slotWriter4.h();
            if (this.F.j > 0) {
                z2 = z2;
            } else {
                int i42 = (-2) - i41;
                this.H.i();
                this.H.e();
                Anchor anchor = this.M;
                boolean zF = this.N.a.f();
                SlotTable slotTable = this.G;
                if (zF) {
                    composerChangeListWriter.f();
                    composerChangeListWriter.h(false);
                    composerChangeListWriter.i();
                    Operations operations3 = composerChangeListWriter.b.a;
                    Operation.InsertSlots insertSlots = Operation.InsertSlots.c;
                    int i43 = insertSlots.b;
                    operations3.j(insertSlots);
                    Operations.WriteScope.b(operations3, 0, anchor);
                    Operations.WriteScope.b(operations3, 1, slotTable);
                    int i44 = operations3.g;
                    int i45 = insertSlots.a;
                    if (i44 != Operations.b(operations3, i45) || operations3.h != Operations.b(operations3, i43)) {
                        StringBuilder sb = new StringBuilder();
                        int i46 = 0;
                        for (int i47 = 0; i47 < i45; i47++) {
                            if (((1 << i47) & operations3.g) != 0) {
                                if (i46 > 0) {
                                    sb.append(", ");
                                }
                                sb.append(insertSlots.b(i47));
                                i46++;
                            }
                        }
                        String string = sb.toString();
                        StringBuilder sb2 = new StringBuilder();
                        int i48 = 0;
                        int i49 = 0;
                        while (i49 < i43) {
                            int i50 = i43;
                            if ((operations3.h & (1 << i49)) != 0) {
                                if (i46 > 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(insertSlots.c(i49));
                                i48++;
                            }
                            i49++;
                            i43 = i50;
                        }
                        String string2 = sb2.toString();
                        StringBuilder sb3 = new StringBuilder("Error while pushing ");
                        sb3.append(insertSlots);
                        sb3.append(". Not all arguments were provided. Missing ");
                        sb3.append(i46);
                        sb3.append(" int arguments (");
                        e3.B(sb3, string, ") and ", i48, " object arguments (");
                        h9.g(l.p(sb3, string2, ")."));
                        return;
                    }
                } else {
                    FixupList fixupList2 = this.N;
                    composerChangeListWriter.f();
                    composerChangeListWriter.h(false);
                    composerChangeListWriter.i();
                    Operations operations4 = composerChangeListWriter.b.a;
                    Operation.InsertSlotsWithFixups insertSlotsWithFixups = Operation.InsertSlotsWithFixups.c;
                    int i51 = insertSlotsWithFixups.b;
                    operations4.j(insertSlotsWithFixups);
                    Operations.WriteScope.b(operations4, 0, anchor);
                    Operations.WriteScope.b(operations4, 1, slotTable);
                    Operations.WriteScope.b(operations4, 2, fixupList2);
                    int i52 = operations4.g;
                    int i53 = insertSlotsWithFixups.a;
                    if (i52 != Operations.b(operations4, i53) || operations4.h != Operations.b(operations4, i51)) {
                        StringBuilder sb4 = new StringBuilder();
                        int i54 = 0;
                        for (int i55 = 0; i55 < i53; i55++) {
                            if (((1 << i55) & operations4.g) != 0) {
                                if (i54 > 0) {
                                    sb4.append(", ");
                                }
                                sb4.append(insertSlotsWithFixups.b(i55));
                                i54++;
                            }
                        }
                        String string3 = sb4.toString();
                        StringBuilder sb5 = new StringBuilder();
                        int i56 = 0;
                        for (int i57 = 0; i57 < i51; i57++) {
                            if (((1 << i57) & operations4.h) != 0) {
                                if (i54 > 0) {
                                    sb5.append(", ");
                                }
                                sb5.append(insertSlotsWithFixups.c(i57));
                                i56++;
                            }
                        }
                        String string4 = sb5.toString();
                        StringBuilder sb6 = new StringBuilder("Error while pushing ");
                        sb6.append(insertSlotsWithFixups);
                        sb6.append(". Not all arguments were provided. Missing ");
                        sb6.append(i54);
                        sb6.append(" int arguments (");
                        e3.B(sb6, string3, ") and ", i56, " object arguments (");
                        h9.g(l.p(sb6, string4, ")."));
                        return;
                    }
                    this.N = new FixupList();
                }
                this.O = false;
                if (this.c.g != 0) {
                    w0(i42, 0);
                    x0(i42, i16);
                }
            }
        } else {
            z2 = z2;
            if (z) {
                composerChangeListWriter.e();
            }
            int i58 = composerChangeListWriter.a.F.i;
            IntStack intStack = composerChangeListWriter.d;
            int i59 = intStack.b;
            if ((i59 > 0 ? intStack.a[i59 - 1] : -1) > i58) {
                ComposerKt.c("Missed recording an endGroup");
                throw th;
            }
            if ((i59 > 0 ? intStack.a[i59 - 1] : -1) == i58) {
                composerChangeListWriter.h(false);
                intStack.a();
                composerChangeListWriter.b.a.i(Operation.EndCurrentGroup.c);
            }
            int i60 = this.F.i;
            if (i16 != z0(i60)) {
                x0(i60, i16);
            }
            if (z) {
                i16 = 1;
            }
            this.F.d();
            composerChangeListWriter.g();
        }
        ArrayList arrayList5 = this.h.a;
        Pending pending3 = (Pending) arrayList5.remove(arrayList5.size() - 1);
        if (pending3 != null && !z2) {
            pending3.c++;
        }
        this.i = pending3;
        this.j = this.k.a() + i16;
        this.l = this.m.a() + i16;
    }

    public final void U() {
        T(false);
        RecomposeScopeImpl recomposeScopeImplY = Y();
        if (recomposeScopeImplY != null) {
            int i = recomposeScopeImplY.a;
            if ((i & 1) != 0) {
                recomposeScopeImplY.a = i | 2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008f  */
    /* JADX WARN: Code duplicated, block: B:79:0x016e  */
    public final RecomposeScopeImpl V() {
        final RecomposeScopeImpl recomposeScopeImpl;
        RecomposeScopeImpl recomposeScopeImpl2;
        RecomposeScopeImpl recomposeScopeImpl3;
        Anchor anchorA;
        Object obj;
        Stack stack = this.D;
        if (stack.a.isEmpty()) {
            recomposeScopeImpl = null;
        } else {
            ArrayList arrayList = stack.a;
            recomposeScopeImpl = (RecomposeScopeImpl) arrayList.remove(arrayList.size() - 1);
        }
        if (recomposeScopeImpl != null) {
            recomposeScopeImpl.a &= -9;
        }
        if (recomposeScopeImpl != null) {
            final int i = this.A;
            final MutableObjectIntMap mutableObjectIntMap = recomposeScopeImpl.f;
            if (mutableObjectIntMap == null || (recomposeScopeImpl.a & 16) != 0) {
                recomposeScopeImpl2 = null;
                obj = recomposeScopeImpl2;
                break;
            }
            Object[] objArr = mutableObjectIntMap.b;
            int[] iArr = mutableObjectIntMap.c;
            long[] jArr = mutableObjectIntMap.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                loop0: while (true) {
                    long j = jArr[i2];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        recomposeScopeImpl2 = null;
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((j & 255) < 128) {
                                int i5 = (i2 << 3) + i4;
                                Object obj2 = objArr[i5];
                                if (iArr[i5] != i) {
                                    obj = new Function1<Composition, Unit>() { // from class: androidx.compose.runtime.RecomposeScopeImpl$end$1$2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object i(Object obj3) {
                                            Composition composition;
                                            Composition composition2;
                                            int i6;
                                            Composition composition3 = (Composition) obj3;
                                            RecomposeScopeImpl recomposeScopeImpl4 = recomposeScopeImpl;
                                            int i7 = recomposeScopeImpl4.e;
                                            int i8 = i;
                                            if (i7 == i8) {
                                                MutableObjectIntMap mutableObjectIntMap2 = recomposeScopeImpl4.f;
                                                MutableObjectIntMap mutableObjectIntMap3 = mutableObjectIntMap;
                                                if (Intrinsics.a(mutableObjectIntMap3, mutableObjectIntMap2) && (composition3 instanceof CompositionImpl)) {
                                                    long[] jArr2 = mutableObjectIntMap3.a;
                                                    int length2 = jArr2.length - 2;
                                                    if (length2 >= 0) {
                                                        int i9 = 0;
                                                        while (true) {
                                                            long j2 = jArr2[i9];
                                                            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                int i10 = 8;
                                                                int i11 = 8 - ((~(i9 - length2)) >>> 31);
                                                                int i12 = 0;
                                                                while (i12 < i11) {
                                                                    if ((255 & j2) < 128) {
                                                                        int i13 = (i9 << 3) + i12;
                                                                        Object obj4 = mutableObjectIntMap3.b[i13];
                                                                        boolean z = mutableObjectIntMap3.c[i13] != i8;
                                                                        if (z) {
                                                                            i6 = i10;
                                                                            CompositionImpl compositionImpl = (CompositionImpl) composition3;
                                                                            ScopeMap scopeMap = compositionImpl.l;
                                                                            scopeMap.b(obj4, recomposeScopeImpl4);
                                                                            composition2 = composition3;
                                                                            DerivedState derivedState = obj4 instanceof DerivedState ? (DerivedState) obj4 : null;
                                                                            if (derivedState != null) {
                                                                                if (!scopeMap.a.a(derivedState)) {
                                                                                    compositionImpl.n.c(derivedState);
                                                                                }
                                                                                MutableScatterMap mutableScatterMap = recomposeScopeImpl4.g;
                                                                                if (mutableScatterMap != null) {
                                                                                    mutableScatterMap.h(derivedState);
                                                                                    if (mutableScatterMap.e == 0) {
                                                                                        recomposeScopeImpl4.g = null;
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            composition2 = composition3;
                                                                            i6 = i10;
                                                                        }
                                                                        if (z) {
                                                                            mutableObjectIntMap3.e(i13);
                                                                        }
                                                                    } else {
                                                                        composition2 = composition3;
                                                                        i6 = i10;
                                                                    }
                                                                    j2 >>= i6;
                                                                    i12++;
                                                                    i10 = i6;
                                                                    composition3 = composition2;
                                                                }
                                                                composition = composition3;
                                                                if (i11 != i10) {
                                                                    break;
                                                                }
                                                            } else {
                                                                composition = composition3;
                                                            }
                                                            if (i9 == length2) {
                                                                break;
                                                            }
                                                            i9++;
                                                            composition3 = composition;
                                                        }
                                                    }
                                                    if (mutableObjectIntMap3.e == 0) {
                                                        recomposeScopeImpl4.f = null;
                                                    }
                                                }
                                            }
                                            return Unit.a;
                                        }
                                    };
                                    break loop0;
                                }
                            }
                            j >>= 8;
                        }
                        if (i3 == 8) {
                        }
                    } else {
                        recomposeScopeImpl2 = null;
                    }
                    if (i2 != length) {
                        i2++;
                    }
                }
            } else {
                recomposeScopeImpl2 = null;
            }
            obj = recomposeScopeImpl2;
            break;
            if (obj != null) {
                Operations operations = this.L.b.a;
                Operation.EndCompositionScope endCompositionScope = Operation.EndCompositionScope.c;
                int i6 = endCompositionScope.b;
                operations.j(endCompositionScope);
                Operations.WriteScope.b(operations, 0, obj);
                Operations.WriteScope.b(operations, 1, this.g);
                int i7 = operations.g;
                int i8 = endCompositionScope.a;
                if (i7 != Operations.b(operations, i8) || operations.h != Operations.b(operations, i6)) {
                    StringBuilder sb = new StringBuilder();
                    int i9 = 0;
                    for (int i10 = 0; i10 < i8; i10++) {
                        if (((1 << i10) & operations.g) != 0) {
                            if (i9 > 0) {
                                sb.append(", ");
                            }
                            sb.append(endCompositionScope.b(i10));
                            i9++;
                        }
                    }
                    String string = sb.toString();
                    StringBuilder sb2 = new StringBuilder();
                    int i11 = 0;
                    for (int i12 = 0; i12 < i6; i12++) {
                        if (((1 << i12) & operations.h) != 0) {
                            if (i9 > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(endCompositionScope.c(i12));
                            i11++;
                        }
                    }
                    String string2 = sb2.toString();
                    StringBuilder sb3 = new StringBuilder("Error while pushing ");
                    sb3.append(endCompositionScope);
                    sb3.append(". Not all arguments were provided. Missing ");
                    sb3.append(i9);
                    sb3.append(" int arguments (");
                    e3.B(sb3, string, ") and ", i11, " object arguments (");
                    h9.g(l.p(sb3, string2, ")."));
                    return recomposeScopeImpl2;
                }
            }
        } else {
            recomposeScopeImpl2 = null;
        }
        if (recomposeScopeImpl != null) {
            int i13 = recomposeScopeImpl.a;
            if ((i13 & 16) == 0 && ((i13 & 1) != 0 || this.p)) {
                if (recomposeScopeImpl.c == null) {
                    if (this.O) {
                        SlotWriter slotWriter = this.H;
                        anchorA = slotWriter.b(slotWriter.t);
                    } else {
                        SlotReader slotReader = this.F;
                        anchorA = slotReader.a(slotReader.i);
                    }
                    recomposeScopeImpl.c = anchorA;
                }
                recomposeScopeImpl.a &= -5;
                recomposeScopeImpl3 = recomposeScopeImpl;
            } else {
                recomposeScopeImpl3 = recomposeScopeImpl2;
            }
        } else {
            recomposeScopeImpl3 = recomposeScopeImpl2;
        }
        T(false);
        return recomposeScopeImpl3;
    }

    public final void W() {
        T(false);
        this.b.c();
        T(false);
        ComposerChangeListWriter composerChangeListWriter = this.L;
        if (composerChangeListWriter.c) {
            composerChangeListWriter.h(false);
            composerChangeListWriter.h(false);
            composerChangeListWriter.b.a.i(Operation.EndCurrentGroup.c);
            composerChangeListWriter.c = false;
        }
        composerChangeListWriter.f();
        if (composerChangeListWriter.d.b != 0) {
            ComposerKt.c("Missed recording an endGroup()");
            throw null;
        }
        if (!this.h.a.isEmpty()) {
            ComposerKt.c("Start/end imbalance");
            throw null;
        }
        L();
        this.F.c();
    }

    public final void X(boolean z, Pending pending) {
        this.h.a.add(this.i);
        this.i = pending;
        this.k.b(this.j);
        if (z) {
            this.j = 0;
        }
        this.m.b(this.l);
        this.l = 0;
    }

    public final RecomposeScopeImpl Y() {
        if (this.z != 0) {
            return null;
        }
        Stack stack = this.D;
        if (stack.a.isEmpty()) {
            return null;
        }
        return (RecomposeScopeImpl) e3.d(stack.a, 1);
    }

    public final boolean Z() {
        if (!r() || this.v) {
            return true;
        }
        RecomposeScopeImpl recomposeScopeImplY = Y();
        return (recomposeScopeImplY == null || (recomposeScopeImplY.a & 4) == 0) ? false : true;
    }

    @Override // androidx.compose.runtime.Composer
    public final void a() {
        this.p = true;
        this.B = true;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00eb A[Catch: all -> 0x0049, TRY_LEAVE, TryCatch #7 {all -> 0x0049, blocks: (B:3:0x000a, B:5:0x001a, B:7:0x003c, B:12:0x0045, B:15:0x004c, B:17:0x006a, B:66:0x0167, B:19:0x0076, B:20:0x0079, B:21:0x007a, B:23:0x0080, B:26:0x0087, B:28:0x008f, B:30:0x0093, B:32:0x009e, B:40:0x00d0, B:41:0x00d2, B:43:0x00e2, B:45:0x00eb, B:51:0x00f7, B:52:0x0107, B:65:0x0164, B:93:0x01a4, B:94:0x01a7, B:96:0x01a9, B:97:0x01ac, B:33:0x00ac, B:34:0x00b6, B:37:0x00c4, B:38:0x00c9, B:24:0x0083, B:98:0x01ad, B:16:0x0050, B:42:0x00db), top: B:117:0x000a, inners: #2, #6 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f7 A[Catch: all -> 0x0049, TRY_ENTER, TryCatch #7 {all -> 0x0049, blocks: (B:3:0x000a, B:5:0x001a, B:7:0x003c, B:12:0x0045, B:15:0x004c, B:17:0x006a, B:66:0x0167, B:19:0x0076, B:20:0x0079, B:21:0x007a, B:23:0x0080, B:26:0x0087, B:28:0x008f, B:30:0x0093, B:32:0x009e, B:40:0x00d0, B:41:0x00d2, B:43:0x00e2, B:45:0x00eb, B:51:0x00f7, B:52:0x0107, B:65:0x0164, B:93:0x01a4, B:94:0x01a7, B:96:0x01a9, B:97:0x01ac, B:33:0x00ac, B:34:0x00b6, B:37:0x00c4, B:38:0x00c9, B:24:0x0083, B:98:0x01ad, B:16:0x0050, B:42:0x00db), top: B:117:0x000a, inners: #2, #6 }] */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.runtime.collection.IntMap, int[]] */
    public final void a0(ArrayList arrayList) {
        int i;
        Object obj;
        Anchor anchor;
        ArrayList arrayList2;
        SlotReader slotReaderC;
        SlotReader slotReaderC2;
        SlotReader slotReader;
        int[] iArr;
        IntMap intMap;
        IntMap intMap2;
        ChangeList changeList;
        boolean z;
        boolean z2;
        SlotTable slotTable;
        boolean z3;
        CompositionContext compositionContext = this.b;
        ChangeList changeList2 = this.f;
        ComposerChangeListWriter composerChangeListWriter = this.L;
        ChangeList changeList3 = composerChangeListWriter.b;
        try {
            composerChangeListWriter.b = changeList2;
            changeList2.a.i(Operation.ResetSlots.c);
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Pair pair = (Pair) arrayList.get(i2);
                final MovableContentStateReference movableContentStateReference = (MovableContentStateReference) pair.f;
                MovableContentStateReference movableContentStateReference2 = (MovableContentStateReference) pair.g;
                Anchor anchor2 = movableContentStateReference.e;
                SlotTable slotTable2 = movableContentStateReference.d;
                int iB = slotTable2.b(anchor2);
                IntRef intRef = new IntRef();
                composerChangeListWriter.c(intRef, anchor2);
                if (movableContentStateReference2 == null) {
                    if (slotTable2 == this.G) {
                        N();
                    }
                    final SlotReader slotReaderC3 = slotTable2.c();
                    try {
                        slotReaderC3.k(iB);
                        composerChangeListWriter.f = iB;
                        final ChangeList changeList4 = new ChangeList();
                        e0(null, null, null, EmptyList.f, new Function0<Unit>() { // from class: androidx.compose.runtime.ComposerImpl$insertMovableContentGuarded$1$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                ComposerImpl composerImpl = this.g;
                                ComposerChangeListWriter composerChangeListWriter2 = composerImpl.L;
                                ChangeList changeList5 = changeList4;
                                SlotReader slotReader2 = slotReaderC3;
                                MovableContentStateReference movableContentStateReference3 = movableContentStateReference;
                                ChangeList changeList6 = composerChangeListWriter2.b;
                                try {
                                    composerChangeListWriter2.b = changeList5;
                                    SlotReader slotReader3 = composerImpl.F;
                                    int[] iArr2 = composerImpl.n;
                                    IntMap intMap3 = composerImpl.u;
                                    composerImpl.n = null;
                                    composerImpl.u = null;
                                    try {
                                        composerImpl.F = slotReader2;
                                        boolean z4 = composerChangeListWriter2.e;
                                        try {
                                            composerChangeListWriter2.e = false;
                                            composerImpl.b0(movableContentStateReference3.a, movableContentStateReference3.g, movableContentStateReference3.b, true);
                                            composerChangeListWriter2.e = z4;
                                            composerImpl.F = slotReader3;
                                            composerImpl.n = iArr2;
                                            composerImpl.u = intMap3;
                                            composerChangeListWriter2.b = changeList6;
                                            return Unit.a;
                                        } catch (Throwable th) {
                                            composerChangeListWriter2.e = z4;
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        composerImpl.F = slotReader3;
                                        composerImpl.n = iArr2;
                                        composerImpl.u = intMap3;
                                        throw th2;
                                    }
                                } catch (Throwable th3) {
                                    composerChangeListWriter2.b = changeList6;
                                    throw th3;
                                }
                            }
                        });
                        composerChangeListWriter.d(changeList4, intRef);
                        slotReaderC3.c();
                        i = size;
                        i2 = i2;
                    } catch (Throwable th) {
                        slotReaderC3.c();
                        throw th;
                    }
                } else {
                    MovableContentState movableContentStateM = compositionContext.m(movableContentStateReference2);
                    SlotTable slotTable3 = movableContentStateM != null ? movableContentStateM.a : movableContentStateReference2.d;
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (movableContentStateM != null) {
                                                                obj = null;
                                                                SlotTable slotTable4 = movableContentStateM.a;
                                                                if (slotTable4.k) {
                                                                    ComposerKt.c("use active SlotWriter to create an anchor location instead");
                                                                    throw null;
                                                                }
                                                                int i3 = slotTable4.g;
                                                                if (i3 > 0) {
                                                                    ArrayList arrayList3 = slotTable4.m;
                                                                    i = size;
                                                                    int iJ = SlotTableKt.j(arrayList3, 0, i3);
                                                                    if (iJ < 0) {
                                                                        anchor = new Anchor(0);
                                                                        arrayList3.add(-(iJ + 1), anchor);
                                                                    } else {
                                                                        anchor = (Anchor) arrayList3.get(iJ);
                                                                    }
                                                                } else {
                                                                    i = size;
                                                                    j.x("Parameter index is out of range");
                                                                    anchor = null;
                                                                }
                                                                if (anchor != null) {
                                                                    arrayList2 = new ArrayList();
                                                                    slotReaderC = slotTable3.c();
                                                                    ComposerKt.b(slotReaderC, arrayList2, slotTable3.b(anchor));
                                                                    slotReaderC.c();
                                                                    if (!arrayList2.isEmpty()) {
                                                                        composerChangeListWriter.a(arrayList2, intRef);
                                                                        slotTable = this.c;
                                                                        if (slotTable2 != slotTable) {
                                                                            z3 = false;
                                                                        } else {
                                                                            z3 = true;
                                                                        }
                                                                        if (z3) {
                                                                            int iB2 = slotTable.b(anchor2);
                                                                            w0(iB2, z0(iB2) + arrayList2.size());
                                                                        }
                                                                    }
                                                                    composerChangeListWriter.b(movableContentStateM, compositionContext, movableContentStateReference2, movableContentStateReference);
                                                                    slotReaderC2 = slotTable3.c();
                                                                    slotReader = this.F;
                                                                    iArr = this.n;
                                                                    intMap = this.u;
                                                                    ?? r5 = obj;
                                                                    this.n = r5;
                                                                    this.u = r5;
                                                                    this.F = slotReaderC2;
                                                                    int iB3 = slotTable3.b(anchor);
                                                                    slotReaderC2.k(iB3);
                                                                    composerChangeListWriter.f = iB3;
                                                                    ChangeList changeList5 = new ChangeList();
                                                                    changeList = composerChangeListWriter.b;
                                                                    composerChangeListWriter.b = changeList5;
                                                                    z = composerChangeListWriter.e;
                                                                    composerChangeListWriter.e = false;
                                                                    CompositionImpl compositionImpl = movableContentStateReference2.c;
                                                                    CompositionImpl compositionImpl2 = movableContentStateReference.c;
                                                                    Integer numValueOf = Integer.valueOf(slotReaderC2.g);
                                                                    slotReaderC2 = slotReaderC2;
                                                                    z2 = z;
                                                                    intMap2 = intMap;
                                                                    e0(compositionImpl, compositionImpl2, numValueOf, movableContentStateReference2.f, new Function0<Unit>() { // from class: androidx.compose.runtime.ComposerImpl$insertMovableContentGuarded$1$1$2$1$1$1$1
                                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                        {
                                                                            super(0);
                                                                        }

                                                                        @Override // kotlin.jvm.functions.Function0
                                                                        public final Object invoke() {
                                                                            MovableContentStateReference movableContentStateReference3 = movableContentStateReference;
                                                                            this.g.b0(movableContentStateReference3.a, movableContentStateReference3.g, movableContentStateReference3.b, true);
                                                                            return Unit.a;
                                                                        }
                                                                    });
                                                                    composerChangeListWriter.e = z2;
                                                                    composerChangeListWriter.b = changeList;
                                                                    composerChangeListWriter.d(changeList5, intRef);
                                                                    this.F = slotReader;
                                                                    this.n = iArr;
                                                                    this.u = intMap2;
                                                                    slotReaderC2.c();
                                                                }
                                                                composerChangeListWriter.b = changeList3;
                                                                throw th;
                                                            }
                                                            i = size;
                                                            i2 = i2;
                                                            obj = null;
                                                            this.F = slotReader;
                                                            this.n = iArr;
                                                            this.u = intMap2;
                                                            slotReaderC2.c();
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            slotReaderC2.c();
                                                            throw th;
                                                        }
                                                        composerChangeListWriter.b = changeList;
                                                        composerChangeListWriter.d(changeList5, intRef);
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        this.F = slotReader;
                                                        this.n = iArr;
                                                        this.u = intMap2;
                                                        throw th;
                                                    }
                                                    composerChangeListWriter.e = z2;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    composerChangeListWriter.b = changeList;
                                                    throw th;
                                                }
                                                e0(compositionImpl, compositionImpl2, numValueOf, movableContentStateReference2.f, new Function0<Unit>() { // from class: androidx.compose.runtime.ComposerImpl$insertMovableContentGuarded$1$1$2$1$1$1$1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(0);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        MovableContentStateReference movableContentStateReference3 = movableContentStateReference;
                                                        this.g.b0(movableContentStateReference3.a, movableContentStateReference3.g, movableContentStateReference3.b, true);
                                                        return Unit.a;
                                                    }
                                                });
                                            } catch (Throwable th5) {
                                                th = th5;
                                                composerChangeListWriter.e = z2;
                                                throw th;
                                            }
                                            slotReaderC2 = slotReaderC2;
                                            z2 = z;
                                            intMap2 = intMap;
                                        } catch (Throwable th6) {
                                            th = th6;
                                            z2 = z;
                                            intMap2 = intMap;
                                            composerChangeListWriter.e = z2;
                                            throw th;
                                        }
                                        composerChangeListWriter.e = false;
                                        CompositionImpl compositionImpl3 = movableContentStateReference2.c;
                                        CompositionImpl compositionImpl4 = movableContentStateReference.c;
                                        Integer numValueOf2 = Integer.valueOf(slotReaderC2.g);
                                    } catch (Throwable th7) {
                                        th = th7;
                                        z2 = z;
                                    }
                                    composerChangeListWriter.b = changeList5;
                                    z = composerChangeListWriter.e;
                                } catch (Throwable th8) {
                                    th = th8;
                                    slotReaderC2 = slotReaderC2;
                                    intMap2 = intMap;
                                }
                                this.F = slotReaderC2;
                                int iB4 = slotTable3.b(anchor);
                                slotReaderC2.k(iB4);
                                composerChangeListWriter.f = iB4;
                                ChangeList changeList6 = new ChangeList();
                                changeList = composerChangeListWriter.b;
                            } catch (Throwable th9) {
                                th = th9;
                                slotReaderC2 = slotReaderC2;
                                intMap2 = intMap;
                            }
                            slotReader = this.F;
                            iArr = this.n;
                            intMap = this.u;
                            ?? r6 = obj;
                            this.n = r6;
                            this.u = r6;
                        } catch (Throwable th10) {
                            th = th10;
                            slotReaderC2 = slotReaderC2;
                        }
                        ComposerKt.b(slotReaderC, arrayList2, slotTable3.b(anchor));
                        slotReaderC.c();
                        if (!arrayList2.isEmpty()) {
                            composerChangeListWriter.a(arrayList2, intRef);
                            slotTable = this.c;
                            if (slotTable2 != slotTable) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            if (z3) {
                                int iB5 = slotTable.b(anchor2);
                                w0(iB5, z0(iB5) + arrayList2.size());
                            }
                        }
                        composerChangeListWriter.b(movableContentStateM, compositionContext, movableContentStateReference2, movableContentStateReference);
                        slotReaderC2 = slotTable3.c();
                    } catch (Throwable th11) {
                        slotReaderC.c();
                        throw th11;
                    }
                    anchor = movableContentStateReference2.e;
                    arrayList2 = new ArrayList();
                    slotReaderC = slotTable3.c();
                }
                composerChangeListWriter.b.a.i(Operation.SkipToEndOfCurrentGroup.c);
                i2++;
                compositionContext = compositionContext;
                size = i;
            }
            composerChangeListWriter.b.a.i(Operation.EndMovableContentPlacement.c);
            composerChangeListWriter.f = 0;
            composerChangeListWriter.b = changeList3;
        } catch (Throwable th12) {
            composerChangeListWriter.b = changeList3;
            throw th12;
        }
    }

    @Override // androidx.compose.runtime.Composer
    public final RecomposeScopeImpl b() {
        return Y();
    }

    public final void b0(final MovableContent movableContent, PersistentCompositionLocalMap persistentCompositionLocalMap, final Object obj, boolean z) {
        p(126665345, movableContent);
        c0();
        y0(obj);
        int i = this.P;
        try {
            this.P = 126665345;
            if (this.O) {
                SlotWriter.s(this.H);
            }
            boolean z2 = (this.O || Intrinsics.a(this.F.e(), persistentCompositionLocalMap)) ? false : true;
            if (z2) {
                h0(persistentCompositionLocalMap);
            }
            m0(202, 0, ComposerKt.c, persistentCompositionLocalMap);
            this.J = null;
            if (!this.O || z) {
                boolean z3 = this.v;
                this.v = z2;
                ActualJvm_jvmKt.a(this, new ComposableLambdaImpl(316014703, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.ComposerImpl$invokeMovableContentLambda$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        Composer composer = (Composer) obj2;
                        if ((((Number) obj3).intValue() & 11) == 2 && composer.r()) {
                            composer.v();
                            return Unit.a;
                        }
                        movableContent.getClass();
                        throw null;
                    }
                }, true));
                this.v = z3;
            } else {
                this.I = true;
                SlotWriter slotWriter = this.H;
                this.b.j(new MovableContentStateReference(movableContent, obj, this.g, this.G, slotWriter.b(slotWriter.y(slotWriter.b, slotWriter.t)), EmptyList.f, O()));
            }
        } finally {
            T(false);
            this.J = null;
            this.P = i;
            T(false);
        }
    }

    @Override // androidx.compose.runtime.Composer
    public final boolean c(boolean z) {
        Object objC0 = c0();
        if ((objC0 instanceof Boolean) && z == ((Boolean) objC0).booleanValue()) {
            return false;
        }
        y0(Boolean.valueOf(z));
        return true;
    }

    public final Object c0() {
        if (!this.O) {
            Object objH = this.F.h();
            if (!this.x || (objH instanceof ReusableRememberObserver)) {
                return objH;
            }
        } else if (this.q) {
            ComposerKt.c("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        return Composer.Companion.a;
    }

    @Override // androidx.compose.runtime.Composer
    public final void d() {
        if (this.x && this.F.i == this.y) {
            this.y = -1;
            this.x = false;
        }
        T(false);
    }

    public final boolean d0(IdentityArrayMap identityArrayMap) {
        Operations operations = this.e.a;
        if (!operations.f()) {
            ComposerKt.c("Expected applyChanges() to have been called");
            throw null;
        }
        if (identityArrayMap.c <= 0 && this.r.isEmpty()) {
            return false;
        }
        Q(identityArrayMap, null);
        return operations.g();
    }

    @Override // androidx.compose.runtime.Composer
    public final void e(int i) {
        m0(i, 0, null, null);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0065 A[Catch: all -> 0x0034, TRY_LEAVE, TryCatch #0 {all -> 0x0034, blocks: (B:3:0x0005, B:6:0x0012, B:8:0x0022, B:10:0x0029, B:14:0x0039, B:13:0x0036, B:17:0x0040, B:22:0x004c, B:24:0x0054, B:26:0x005a, B:27:0x005e, B:28:0x005f, B:30:0x0065, B:23:0x0050), top: B:35:0x0005, inners: #1 }] */
    public final Object e0(CompositionImpl compositionImpl, CompositionImpl compositionImpl2, Integer num, List list, Function0 function0) {
        Object objInvoke;
        boolean z = this.E;
        int i = this.j;
        try {
            this.E = true;
            this.j = 0;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                Pair pair = (Pair) list.get(i2);
                RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) pair.f;
                IdentityArraySet identityArraySet = (IdentityArraySet) pair.g;
                if (identityArraySet != null) {
                    Object[] objArr = identityArraySet.g;
                    int i3 = identityArraySet.f;
                    for (int i4 = 0; i4 < i3; i4++) {
                        Object obj = objArr[i4];
                        obj.getClass();
                        s0(recomposeScopeImpl, obj);
                    }
                } else {
                    s0(recomposeScopeImpl, null);
                }
            }
            if (compositionImpl == null) {
                objInvoke = function0.invoke();
            } else {
                int iIntValue = num != null ? num.intValue() : -1;
                if (compositionImpl2 == null || compositionImpl2 == compositionImpl || iIntValue < 0) {
                    objInvoke = function0.invoke();
                } else {
                    compositionImpl.t = compositionImpl2;
                    compositionImpl.u = iIntValue;
                    try {
                        objInvoke = function0.invoke();
                        compositionImpl.t = null;
                        compositionImpl.u = 0;
                    } catch (Throwable th) {
                        compositionImpl.t = null;
                        compositionImpl.u = 0;
                        throw th;
                    }
                }
                if (objInvoke == null) {
                    objInvoke = function0.invoke();
                }
            }
            this.E = z;
            this.j = i;
            return objInvoke;
        } catch (Throwable th2) {
            this.E = z;
            this.j = i;
            throw th2;
        }
    }

    @Override // androidx.compose.runtime.Composer
    public final Object f() {
        if (!this.O) {
            Object objH = this.F.h();
            if (!this.x || (objH instanceof ReusableRememberObserver)) {
                return objH instanceof RememberObserverHolder ? ((RememberObserverHolder) objH).a : objH;
            }
        } else if (this.q) {
            ComposerKt.c("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        return Composer.Companion.a;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0213  */
    /* JADX WARN: Code duplicated, block: B:10:0x0038  */
    /* JADX WARN: Code duplicated, block: B:134:0x011b A[EDGE_INSN: B:134:0x011b->B:63:0x011b BREAK  A[LOOP:4: B:48:0x00cf->B:65:0x011f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x011f A[LOOP:4: B:48:0x00cf->B:65:0x011f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x0182  */
    /* JADX WARN: Code duplicated, block: B:80:0x0184  */
    /* JADX WARN: Code duplicated, block: B:83:0x0189  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:84:0x0197
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void f0() {
        /*
            Method dump skipped, instruction units count: 617
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.f0():void");
    }

    @Override // androidx.compose.runtime.Composer
    public final boolean g(float f) {
        Object objC0 = c0();
        if ((objC0 instanceof Float) && f == ((Number) objC0).floatValue()) {
            return false;
        }
        y0(Float.valueOf(f));
        return true;
    }

    public final void g0() {
        j0(this, this.F.g, false, 0);
        ComposerChangeListWriter composerChangeListWriter = this.L;
        composerChangeListWriter.g();
        composerChangeListWriter.h(false);
        composerChangeListWriter.i();
        composerChangeListWriter.b.a.i(Operation.RemoveCurrentGroup.c);
        int i = composerChangeListWriter.f;
        SlotReader slotReader = composerChangeListWriter.a.F;
        composerChangeListWriter.f = slotReader.b[(slotReader.g * 5) + 3] + i;
    }

    @Override // androidx.compose.runtime.Composer
    public final boolean h(int i) {
        Object objC0 = c0();
        if ((objC0 instanceof Integer) && i == ((Number) objC0).intValue()) {
            return false;
        }
        y0(Integer.valueOf(i));
        return true;
    }

    public final void h0(PersistentCompositionLocalMap persistentCompositionLocalMap) {
        IntMap intMap = this.u;
        if (intMap == null) {
            intMap = new IntMap();
            this.u = intMap;
        }
        intMap.a.put(this.F.g, persistentCompositionLocalMap);
    }

    @Override // androidx.compose.runtime.Composer
    public final boolean i(long j) {
        Object objC0 = c0();
        if ((objC0 instanceof Long) && j == ((Number) objC0).longValue()) {
            return false;
        }
        y0(Long.valueOf(j));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0022  */
    public final void i0(int i, int i2, int i3) {
        SlotReader slotReader = this.F;
        if (i == i2) {
            i3 = i;
        } else if (i != i3 && i2 != i3) {
            int[] iArr = slotReader.b;
            int[] iArr2 = slotReader.b;
            int i4 = iArr[(i * 5) + 2];
            if (i4 == i2) {
                i3 = i2;
            } else {
                int i5 = iArr[(i2 * 5) + 2];
                if (i5 == i) {
                    i3 = i;
                } else if (i4 == i5) {
                    i3 = i4;
                } else {
                    int i6 = i;
                    int i7 = 0;
                    while (i6 > 0 && i6 != i3) {
                        i6 = iArr2[(i6 * 5) + 2];
                        i7++;
                    }
                    int i8 = i2;
                    int i9 = 0;
                    while (i8 > 0 && i8 != i3) {
                        i8 = iArr2[(i8 * 5) + 2];
                        i9++;
                    }
                    int i10 = i7 - i9;
                    int i11 = i;
                    for (int i12 = 0; i12 < i10; i12++) {
                        i11 = iArr[(i11 * 5) + 2];
                    }
                    int i13 = i9 - i7;
                    int i14 = i2;
                    for (int i15 = 0; i15 < i13; i15++) {
                        i14 = iArr[(i14 * 5) + 2];
                    }
                    i3 = i11;
                    for (int i16 = i14; i3 != i16; i16 = iArr[(i16 * 5) + 2]) {
                        i3 = iArr[(i3 * 5) + 2];
                    }
                }
            }
        }
        while (i > 0 && i != i3) {
            if (SlotTableKt.d(slotReader.b, i)) {
                this.L.e();
            }
            i = slotReader.b[(i * 5) + 2];
        }
        R(i2, i3);
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: j, reason: from getter */
    public final SlotTable getC() {
        return this.c;
    }

    @Override // androidx.compose.runtime.Composer
    public final boolean k(Object obj) {
        if (c0() == obj) {
            return false;
        }
        y0(obj);
        return true;
    }

    public final void k0() {
        if (this.r.isEmpty()) {
            this.l = this.F.l() + this.l;
            return;
        }
        SlotReader slotReader = this.F;
        int iF = slotReader.f();
        int[] iArr = slotReader.b;
        int i = slotReader.g;
        Object objJ = i < slotReader.h ? slotReader.j(iArr, i) : null;
        Object objE = slotReader.e();
        t0(objJ, iF, objE);
        q0(null, SlotTableKt.d(iArr, slotReader.g));
        f0();
        slotReader.d();
        u0(objJ, iF, objE);
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getO() {
        return this.O;
    }

    public final void l0() {
        SlotReader slotReader = this.F;
        int i = slotReader.i;
        this.l = i >= 0 ? SlotTableKt.f(slotReader.b, i) : 0;
        this.F.m();
    }

    @Override // androidx.compose.runtime.Composer
    public final void m(Object obj) {
        if (!this.O && this.F.f() == 207 && !Intrinsics.a(this.F.e(), obj) && this.y < 0) {
            this.y = this.F.g;
            this.x = true;
        }
        m0(207, 0, null, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m0(int i, int i2, Object obj, Object obj2) {
        boolean z;
        int i3;
        Pending pending;
        Object objX;
        Object obj3 = obj;
        if (this.q) {
            ComposerKt.c("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        t0(obj3, i, obj2);
        int i4 = 1;
        boolean z2 = i2 != 0;
        boolean z3 = this.O;
        Object obj4 = Composer.Companion.a;
        if (z3) {
            this.F.j++;
            SlotWriter slotWriter = this.H;
            int i5 = slotWriter.r;
            if (z2) {
                slotWriter.I(i, obj4, obj4, true);
            } else if (obj2 != null) {
                if (obj3 != null) {
                    obj4 = obj3;
                }
                slotWriter.I(i, obj4, obj2, false);
            } else {
                if (obj3 == null) {
                    obj3 = obj4;
                }
                slotWriter.I(i, obj3, obj4, false);
            }
            Pending pending2 = this.i;
            if (pending2 != null) {
                int i6 = (-2) - i5;
                KeyInfo keyInfo = new KeyInfo(-1, i, i6, -1);
                pending2.e.put(Integer.valueOf(i6), new GroupInfo(-1, this.j - pending2.b, 0));
                pending2.d.add(keyInfo);
            }
            X(z2, null);
            return;
        }
        boolean z4 = i2 == 1 && this.x;
        if (this.i == null) {
            int iF = this.F.f();
            if (!z4 && iF == i) {
                SlotReader slotReader = this.F;
                int i7 = slotReader.g;
                if (Intrinsics.a(obj3, i7 < slotReader.h ? slotReader.j(slotReader.b, i7) : null)) {
                    q0(obj2, z2);
                    z = z4;
                    i3 = 1;
                }
            }
            SlotReader slotReader2 = this.F;
            int[] iArr = slotReader2.b;
            ArrayList arrayList = new ArrayList();
            if (slotReader2.j <= 0) {
                int i8 = slotReader2.g;
                while (i8 < slotReader2.h) {
                    int i9 = i8 * 5;
                    int i10 = i4;
                    arrayList.add(new KeyInfo(slotReader2.j(iArr, i8), iArr[i9], i8, SlotTableKt.d(iArr, i8) ? i10 : SlotTableKt.f(iArr, i8)));
                    i8 += iArr[i9 + 3];
                    z4 = z4;
                    i4 = i10;
                }
            }
            z = z4;
            i3 = i4;
            this.i = new Pending(arrayList, this.j);
        } else {
            z = z4;
            i3 = 1;
        }
        Pending pending3 = this.i;
        if (pending3 != null) {
            ArrayList arrayList2 = pending3.d;
            HashMap map = pending3.e;
            int i11 = pending3.b;
            Object joinedKey = obj3 != null ? new JoinedKey(Integer.valueOf(i), obj3) : Integer.valueOf(i);
            HashMap map2 = (HashMap) pending3.f.getValue();
            LinkedHashSet linkedHashSet = (LinkedHashSet) map2.get(joinedKey);
            if (linkedHashSet == null || (objX = CollectionsKt.x(linkedHashSet)) == null) {
                objX = null;
            } else {
                LinkedHashSet linkedHashSet2 = (LinkedHashSet) map2.get(joinedKey);
                if (linkedHashSet2 != null) {
                    linkedHashSet2.remove(objX);
                    if (linkedHashSet2.isEmpty()) {
                        map2.remove(joinedKey);
                    }
                }
            }
            KeyInfo keyInfo2 = (KeyInfo) objX;
            if (z || keyInfo2 == null) {
                this.F.j++;
                this.O = i3;
                this.J = null;
                if (this.H.u) {
                    SlotWriter slotWriterE = this.G.e();
                    this.H = slotWriterE;
                    slotWriterE.F();
                    this.I = false;
                    this.J = null;
                }
                this.H.d();
                SlotWriter slotWriter2 = this.H;
                int i12 = slotWriter2.r;
                if (z2) {
                    slotWriter2.I(i, obj4, obj4, true);
                } else if (obj2 != null) {
                    if (obj3 != null) {
                        obj4 = obj3;
                    }
                    slotWriter2.I(i, obj4, obj2, false);
                } else {
                    if (obj3 == null) {
                        obj3 = obj4;
                    }
                    slotWriter2.I(i, obj3, obj4, false);
                }
                this.M = this.H.b(i12);
                int i13 = (-2) - i12;
                KeyInfo keyInfo3 = new KeyInfo(-1, i, i13, -1);
                map.put(Integer.valueOf(i13), new GroupInfo(-1, this.j - i11, 0));
                arrayList2.add(keyInfo3);
                pending = new Pending(new ArrayList(), z2 ? 0 : this.j);
            } else {
                int i14 = keyInfo2.c;
                arrayList2.add(keyInfo2);
                this.j = pending3.a(keyInfo2) + i11;
                GroupInfo groupInfo = (GroupInfo) map.get(Integer.valueOf(i14));
                int i15 = groupInfo != null ? groupInfo.a : -1;
                int i16 = pending3.c;
                int i17 = i15 - i16;
                if (i15 > i16) {
                    for (GroupInfo groupInfo2 : map.values()) {
                        int i18 = groupInfo2.a;
                        if (i18 == i15) {
                            groupInfo2.a = i16;
                        } else if (i16 <= i18 && i18 < i15) {
                            groupInfo2.a = i18 + 1;
                        }
                    }
                } else if (i16 > i15) {
                    for (GroupInfo groupInfo3 : map.values()) {
                        int i19 = groupInfo3.a;
                        if (i19 == i15) {
                            groupInfo3.a = i16;
                        } else if (i15 + 1 <= i19 && i19 < i16) {
                            groupInfo3.a = i19 - 1;
                        }
                    }
                }
                ComposerChangeListWriter composerChangeListWriter = this.L;
                composerChangeListWriter.f = (i14 - composerChangeListWriter.a.F.g) + composerChangeListWriter.f;
                this.F.k(i14);
                if (i17 > 0) {
                    composerChangeListWriter.h(false);
                    composerChangeListWriter.i();
                    Operations operations = composerChangeListWriter.b.a;
                    Operation.MoveCurrentGroup moveCurrentGroup = Operation.MoveCurrentGroup.c;
                    int i20 = moveCurrentGroup.b;
                    operations.j(moveCurrentGroup);
                    Operations.WriteScope.a(operations, 0, i17);
                    int i21 = operations.g;
                    int i22 = moveCurrentGroup.a;
                    if (i21 != Operations.b(operations, i22) || operations.h != Operations.b(operations, i20)) {
                        StringBuilder sb = new StringBuilder();
                        int i23 = 0;
                        for (int i24 = 0; i24 < i22; i24++) {
                            if (((i3 << i24) & operations.g) != 0) {
                                if (i23 > 0) {
                                    sb.append(", ");
                                }
                                sb.append(moveCurrentGroup.b(i24));
                                i23++;
                            }
                        }
                        String string = sb.toString();
                        StringBuilder sb2 = new StringBuilder();
                        int i25 = 0;
                        for (int i26 = 0; i26 < i20; i26++) {
                            if (((i3 << i26) & operations.h) != 0) {
                                if (i23 > 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(moveCurrentGroup.c(i26));
                                i25++;
                            }
                        }
                        String string2 = sb2.toString();
                        StringBuilder sb3 = new StringBuilder("Error while pushing ");
                        sb3.append(moveCurrentGroup);
                        sb3.append(". Not all arguments were provided. Missing ");
                        sb3.append(i23);
                        sb3.append(" int arguments (");
                        e3.B(sb3, string, ") and ", i25, " object arguments (");
                        h9.g(l.p(sb3, string2, ")."));
                        return;
                    }
                }
                q0(obj2, z2);
                pending = null;
            }
        } else {
            pending = null;
        }
        X(z2, pending);
    }

    @Override // androidx.compose.runtime.Composer
    public final void n(boolean z) {
        if (this.l != 0) {
            ComposerKt.c("No nodes can be emitted before calling dactivateToEndGroup");
            throw null;
        }
        if (this.O) {
            return;
        }
        if (!z) {
            l0();
            return;
        }
        SlotReader slotReader = this.F;
        int i = slotReader.g;
        int i2 = slotReader.h;
        ComposerChangeListWriter composerChangeListWriter = this.L;
        composerChangeListWriter.getClass();
        composerChangeListWriter.h(false);
        composerChangeListWriter.b.a.i(Operation.DeactivateCurrentGroup.c);
        ComposerKt.a(this.r, i, i2);
        this.F.m();
    }

    public final void n0() {
        m0(-127, 0, null, null);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    @Override // androidx.compose.runtime.Composer
    public final ComposerImpl o(int i) {
        RecomposeScopeImpl recomposeScopeImpl;
        boolean z;
        m0(i, 0, null, null);
        boolean z2 = this.O;
        Stack stack = this.D;
        CompositionImpl compositionImpl = this.g;
        if (z2) {
            RecomposeScopeImpl recomposeScopeImpl2 = new RecomposeScopeImpl(compositionImpl);
            stack.a.add(recomposeScopeImpl2);
            y0(recomposeScopeImpl2);
            recomposeScopeImpl2.e = this.A;
            recomposeScopeImpl2.a &= -17;
            return this;
        }
        int i2 = this.F.i;
        ArrayList arrayList = this.r;
        int iE = ComposerKt.e(i2, arrayList);
        Invalidation invalidation = iE >= 0 ? (Invalidation) arrayList.remove(iE) : null;
        Object objH = this.F.h();
        if (Intrinsics.a(objH, Composer.Companion.a)) {
            recomposeScopeImpl = new RecomposeScopeImpl(compositionImpl);
            y0(recomposeScopeImpl);
        } else {
            objH.getClass();
            recomposeScopeImpl = (RecomposeScopeImpl) objH;
        }
        if (invalidation == null) {
            int i3 = recomposeScopeImpl.a;
            boolean z3 = (i3 & 64) != 0;
            if (z3) {
                recomposeScopeImpl.a = i3 & (-65);
            }
            z = z3;
        }
        int i4 = recomposeScopeImpl.a;
        if (z) {
            recomposeScopeImpl.a = i4 | 8;
        } else {
            recomposeScopeImpl.a = i4 & (-9);
        }
        stack.a.add(recomposeScopeImpl);
        recomposeScopeImpl.e = this.A;
        recomposeScopeImpl.a &= -17;
        return this;
    }

    public final void o0(int i, OpaqueKey opaqueKey) {
        m0(i, 0, opaqueKey, null);
    }

    @Override // androidx.compose.runtime.Composer
    public final void p(int i, Object obj) {
        m0(i, 0, obj, null);
    }

    public final void p0() {
        m0(125, 1, null, null);
        this.q = true;
    }

    @Override // androidx.compose.runtime.Composer
    public final void q() {
        m0(125, 2, null, null);
        this.q = true;
    }

    public final void q0(Object obj, boolean z) {
        if (z) {
            SlotReader slotReader = this.F;
            if (slotReader.j <= 0) {
                if (SlotTableKt.d(slotReader.b, slotReader.g)) {
                    slotReader.n();
                    return;
                } else {
                    j.x("Expected a node group");
                    return;
                }
            }
            return;
        }
        if (obj != null && this.F.e() != obj) {
            ComposerChangeListWriter composerChangeListWriter = this.L;
            composerChangeListWriter.getClass();
            composerChangeListWriter.h(false);
            Operations operations = composerChangeListWriter.b.a;
            Operation.UpdateAuxData updateAuxData = Operation.UpdateAuxData.c;
            int i = updateAuxData.b;
            operations.j(updateAuxData);
            Operations.WriteScope.b(operations, 0, obj);
            int i2 = operations.g;
            int i3 = updateAuxData.a;
            if (i2 != Operations.b(operations, i3) || operations.h != Operations.b(operations, i)) {
                StringBuilder sb = new StringBuilder();
                int i4 = 0;
                for (int i5 = 0; i5 < i3; i5++) {
                    if (((1 << i5) & operations.g) != 0) {
                        if (i4 > 0) {
                            sb.append(", ");
                        }
                        sb.append(updateAuxData.b(i5));
                        i4++;
                    }
                }
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder();
                int i6 = 0;
                for (int i7 = 0; i7 < i; i7++) {
                    if (((1 << i7) & operations.h) != 0) {
                        if (i4 > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(updateAuxData.c(i7));
                        i6++;
                    }
                }
                String string2 = sb2.toString();
                StringBuilder sb3 = new StringBuilder("Error while pushing ");
                sb3.append(updateAuxData);
                sb3.append(". Not all arguments were provided. Missing ");
                sb3.append(i4);
                sb3.append(" int arguments (");
                e3.B(sb3, string, ") and ", i6, " object arguments (");
                h9.g(l.p(sb3, string2, ")."));
                return;
            }
        }
        this.F.n();
    }

    @Override // androidx.compose.runtime.Composer
    public final boolean r() {
        RecomposeScopeImpl recomposeScopeImplY;
        return (this.O || this.x || this.v || (recomposeScopeImplY = Y()) == null || (recomposeScopeImplY.a & 8) != 0) ? false : true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void r0() {
        SlotTable slotTable = this.c;
        this.F = slotTable.c();
        m0(100, 0, null, null);
        CompositionContext compositionContext = this.b;
        compositionContext.q();
        this.t = compositionContext.f();
        this.w.b(this.v ? 1 : 0);
        this.v = I(this.t);
        this.J = null;
        if (!this.p) {
            this.p = compositionContext.getB();
        }
        if (!this.B) {
            this.B = compositionContext.getC();
        }
        Set set = (Set) CompositionLocalMapKt.a(this.t, InspectionTablesKt.a);
        if (set != null) {
            set.add(slotTable);
            compositionContext.n(set);
        }
        m0(compositionContext.getA(), 0, null, null);
    }

    @Override // androidx.compose.runtime.Composer
    public final Applier s() {
        return this.a;
    }

    public final boolean s0(RecomposeScopeImpl recomposeScopeImpl, Object obj) {
        Anchor anchor = recomposeScopeImpl.c;
        if (anchor == null) {
            return false;
        }
        int iB = this.F.a.b(anchor);
        if (!this.E || iB < this.F.g) {
            return false;
        }
        ArrayList arrayList = this.r;
        int iE = ComposerKt.e(iB, arrayList);
        IdentityArraySet identityArraySet = null;
        if (iE < 0) {
            int i = -(iE + 1);
            if (obj != null) {
                identityArraySet = new IdentityArraySet();
                identityArraySet.add(obj);
            }
            arrayList.add(i, new Invalidation(recomposeScopeImpl, iB, identityArraySet));
            return true;
        }
        if (obj == null) {
            ((Invalidation) arrayList.get(iE)).c = null;
            return true;
        }
        IdentityArraySet identityArraySet2 = ((Invalidation) arrayList.get(iE)).c;
        if (identityArraySet2 != null) {
            identityArraySet2.add(obj);
        }
        return true;
    }

    @Override // androidx.compose.runtime.Composer
    public final void t(Function0 function0) {
        int i;
        int i2;
        if (!this.q) {
            ComposerKt.c("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        int i3 = 0;
        this.q = false;
        if (!this.O) {
            ComposerKt.c("createNode() can only be called when inserting");
            throw null;
        }
        IntStack intStack = this.k;
        int i4 = intStack.a[intStack.b - 1];
        SlotWriter slotWriter = this.H;
        Anchor anchorB = slotWriter.b(slotWriter.t);
        this.l++;
        FixupList fixupList = this.N;
        Operations operations = fixupList.a;
        Operation.InsertNodeFixup insertNodeFixup = Operation.InsertNodeFixup.c;
        operations.j(insertNodeFixup);
        Operations.WriteScope.b(operations, 0, function0);
        Operations.WriteScope.a(operations, 0, i4);
        Operations.WriteScope.b(operations, 1, anchorB);
        if (operations.g != Operations.b(operations, 1) || operations.h != Operations.b(operations, 2)) {
            StringBuilder sb = new StringBuilder();
            if ((1 & operations.g) != 0) {
                sb.append(insertNodeFixup.b(0));
                i = 1;
            } else {
                i = 0;
            }
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            int i5 = 0;
            for (int i6 = 2; i3 < i6; i6 = 2) {
                if (((1 << i3) & operations.h) != 0) {
                    if (i > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(insertNodeFixup.c(i3));
                    i5++;
                }
                i3++;
            }
            String string2 = sb2.toString();
            StringBuilder sb3 = new StringBuilder("Error while pushing ");
            sb3.append(insertNodeFixup);
            sb3.append(". Not all arguments were provided. Missing ");
            sb3.append(i);
            sb3.append(" int arguments (");
            e3.B(sb3, string, ") and ", i5, " object arguments (");
            h9.g(l.p(sb3, string2, ")."));
            return;
        }
        Operations operations2 = fixupList.b;
        Operation.PostInsertNodeFixup postInsertNodeFixup = Operation.PostInsertNodeFixup.c;
        operations2.j(postInsertNodeFixup);
        Operations.WriteScope.a(operations2, 0, i4);
        Operations.WriteScope.b(operations2, 0, anchorB);
        if (operations2.g == Operations.b(operations2, 1) && operations2.h == Operations.b(operations2, 1)) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        if ((operations2.g & 1) != 0) {
            sb4.append(postInsertNodeFixup.b(0));
            i2 = 1;
        } else {
            i2 = 0;
        }
        String string3 = sb4.toString();
        StringBuilder sb5 = new StringBuilder();
        if ((operations2.h & 1) != 0) {
            if (i2 > 0) {
                sb5.append(", ");
            }
            sb5.append(postInsertNodeFixup.c(0));
            i3 = 1;
        }
        String string4 = sb5.toString();
        StringBuilder sb6 = new StringBuilder("Error while pushing ");
        sb6.append(postInsertNodeFixup);
        sb6.append(". Not all arguments were provided. Missing ");
        sb6.append(i2);
        sb6.append(" int arguments (");
        e3.B(sb6, string3, ") and ", i3, " object arguments (");
        h9.g(l.p(sb6, string4, ")."));
    }

    public final void t0(Object obj, int i, Object obj2) {
        if (obj != null) {
            if (obj instanceof Enum) {
                this.P = ((Enum) obj).ordinal() ^ Integer.rotateLeft(this.P, 3);
                return;
            } else {
                this.P = obj.hashCode() ^ Integer.rotateLeft(this.P, 3);
                return;
            }
        }
        if (obj2 == null || i != 207 || obj2.equals(Composer.Companion.a)) {
            this.P = Integer.rotateLeft(this.P, 3) ^ i;
        } else {
            this.P = obj2.hashCode() ^ Integer.rotateLeft(this.P, 3);
        }
    }

    @Override // androidx.compose.runtime.Composer
    public final void u(Object obj, Function2 function2) {
        int i = 1;
        if (this.O) {
            Operations operations = this.N.a;
            Operation.UpdateNode updateNode = Operation.UpdateNode.c;
            int i2 = updateNode.b;
            operations.j(updateNode);
            Operations.WriteScope.b(operations, 0, obj);
            function2.getClass();
            TypeIntrinsics.c(2, function2);
            Operations.WriteScope.b(operations, 1, function2);
            int i3 = operations.g;
            int i4 = updateNode.a;
            if (i3 == Operations.b(operations, i4) && operations.h == Operations.b(operations, i2)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i5 = 0;
            int i6 = 0;
            while (i5 < i4) {
                int i7 = i;
                if (((i << i5) & operations.g) != 0) {
                    if (i6 > 0) {
                        sb.append(", ");
                    }
                    sb.append(updateNode.b(i5));
                    i6++;
                }
                i5++;
                i = i7;
            }
            int i8 = i;
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            int i9 = 0;
            for (int i10 = 0; i10 < i2; i10++) {
                if (((i8 << i10) & operations.h) != 0) {
                    if (i6 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(updateNode.c(i10));
                    i9++;
                }
            }
            String string2 = sb2.toString();
            StringBuilder sb3 = new StringBuilder("Error while pushing ");
            sb3.append(updateNode);
            sb3.append(". Not all arguments were provided. Missing ");
            sb3.append(i6);
            sb3.append(" int arguments (");
            e3.B(sb3, string, ") and ", i9, " object arguments (");
            h9.g(l.p(sb3, string2, ")."));
            return;
        }
        ComposerChangeListWriter composerChangeListWriter = this.L;
        composerChangeListWriter.f();
        Operations operations2 = composerChangeListWriter.b.a;
        Operation.UpdateNode updateNode2 = Operation.UpdateNode.c;
        int i11 = updateNode2.b;
        operations2.j(updateNode2);
        Operations.WriteScope.b(operations2, 0, obj);
        function2.getClass();
        TypeIntrinsics.c(2, function2);
        Operations.WriteScope.b(operations2, 1, function2);
        int i12 = operations2.g;
        int i13 = updateNode2.a;
        if (i12 == Operations.b(operations2, i13) && operations2.h == Operations.b(operations2, i11)) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        int i14 = 0;
        for (int i15 = 0; i15 < i13; i15++) {
            if ((operations2.g & (1 << i15)) != 0) {
                if (i14 > 0) {
                    sb4.append(", ");
                }
                sb4.append(updateNode2.b(i15));
                i14++;
            }
        }
        String string3 = sb4.toString();
        StringBuilder sb5 = new StringBuilder();
        int i16 = 0;
        int i17 = 0;
        while (i17 < i11) {
            int i18 = i11;
            if ((operations2.h & (1 << i17)) != 0) {
                if (i14 > 0) {
                    sb5.append(", ");
                }
                sb5.append(updateNode2.c(i17));
                i16++;
            }
            i17++;
            i11 = i18;
        }
        String string4 = sb5.toString();
        StringBuilder sb6 = new StringBuilder("Error while pushing ");
        sb6.append(updateNode2);
        sb6.append(". Not all arguments were provided. Missing ");
        sb6.append(i14);
        sb6.append(" int arguments (");
        e3.B(sb6, string3, ") and ", i16, " object arguments (");
        h9.g(l.p(sb6, string4, ")."));
    }

    public final void u0(Object obj, int i, Object obj2) {
        if (obj != null) {
            if (obj instanceof Enum) {
                v0(((Enum) obj).ordinal());
                return;
            } else {
                v0(obj.hashCode());
                return;
            }
        }
        if (obj2 == null || i != 207 || obj2.equals(Composer.Companion.a)) {
            v0(i);
        } else {
            v0(obj2.hashCode());
        }
    }

    @Override // androidx.compose.runtime.Composer
    public final void v() {
        if (this.l != 0) {
            ComposerKt.c("No nodes can be emitted before calling skipAndEndGroup");
            throw null;
        }
        RecomposeScopeImpl recomposeScopeImplY = Y();
        if (recomposeScopeImplY != null) {
            recomposeScopeImplY.a |= 16;
        }
        if (this.r.isEmpty()) {
            l0();
        } else {
            f0();
        }
    }

    public final void v0(int i) {
        this.P = Integer.rotateRight(Integer.hashCode(i) ^ this.P, 3);
    }

    @Override // androidx.compose.runtime.Composer
    public final Object w(CompositionLocal compositionLocal) {
        return CompositionLocalMapKt.a(O(), compositionLocal);
    }

    public final void w0(int i, int i2) {
        long j;
        long j2;
        int iNumberOfTrailingZeros;
        int i3;
        long[] jArr;
        int i4 = i;
        if (z0(i) != i2) {
            char c = 6;
            if (i4 >= 0) {
                int[] iArr = this.n;
                if (iArr == null) {
                    iArr = new int[this.F.c];
                    ArraysKt.u(iArr, -1, 0, 6);
                    this.n = iArr;
                }
                iArr[i] = i2;
                return;
            }
            MutableIntIntMap mutableIntIntMap = this.o;
            if (mutableIntIntMap == null) {
                mutableIntIntMap = new MutableIntIntMap(6);
                this.o = mutableIntIntMap;
            }
            int i5 = -862048943;
            int iHashCode = Integer.hashCode(i4) * (-862048943);
            int i6 = iHashCode ^ (iHashCode << 16);
            int i7 = i6 >>> 7;
            int i8 = i6 & 127;
            int i9 = mutableIntIntMap.d;
            int i10 = i7 & i9;
            int i11 = 0;
            loop0: while (true) {
                long[] jArr2 = mutableIntIntMap.a;
                int i12 = i10 >> 3;
                int i13 = (i10 & 7) << 3;
                char c2 = c;
                long j3 = (((-i13) >> 63) & (jArr2[i12 + 1] << (64 - i13))) | (jArr2[i12] >>> i13);
                long j4 = i8;
                long j5 = j3 ^ (j4 * 72340172838076673L);
                long j6 = (j5 - 72340172838076673L) & (~j5) & (-9187201950435737472L);
                while (j6 != 0) {
                    iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i10) & i9;
                    int i14 = i5;
                    if (mutableIntIntMap.b[iNumberOfTrailingZeros] == i4) {
                        break loop0;
                    }
                    j6 &= j6 - 1;
                    i5 = i14;
                }
                int i15 = i5;
                char c3 = '\b';
                if ((j3 & ((~j3) << c2) & (-9187201950435737472L)) != 0) {
                    int iB = mutableIntIntMap.b(i7);
                    if (mutableIntIntMap.f != 0 || ((mutableIntIntMap.a[iB >> 3] >> ((iB & 7) << 3)) & 255) == 254) {
                        j = 255;
                        j2 = 128;
                    } else {
                        int i16 = mutableIntIntMap.d;
                        if (i16 > 8) {
                            j2 = 128;
                            j = 255;
                            if (Long.compareUnsigned(((long) mutableIntIntMap.e) * 32, ((long) i16) * 25) <= 0) {
                                long[] jArr3 = mutableIntIntMap.a;
                                int i17 = mutableIntIntMap.d;
                                int[] iArr2 = mutableIntIntMap.b;
                                int[] iArr3 = mutableIntIntMap.c;
                                int i18 = (i17 + 7) >> 3;
                                int i19 = 0;
                                while (i19 < i18) {
                                    long j7 = jArr3[i19] & (-9187201950435737472L);
                                    jArr3[i19] = ((~j7) + (j7 >>> 7)) & (-72340172838076674L);
                                    i19++;
                                    i7 = i7;
                                }
                                i3 = i7;
                                int iZ = ArraysKt.z(jArr3);
                                int i20 = iZ - 1;
                                jArr3[i20] = (jArr3[i20] & 72057594037927935L) | (-72057594037927936L);
                                jArr3[iZ] = jArr3[0];
                                int i21 = 0;
                                while (i21 != i17) {
                                    int i22 = i21 >> 3;
                                    int i23 = (i21 & 7) << 3;
                                    long j8 = (jArr3[i22] >> i23) & 255;
                                    if (j8 != 128 && j8 == 254) {
                                        int iHashCode2 = Integer.hashCode(iArr2[i21]) * i15;
                                        int i24 = iHashCode2 ^ (iHashCode2 << 16);
                                        int i25 = i24 >>> 7;
                                        int iB2 = mutableIntIntMap.b(i25);
                                        int i26 = i25 & i17;
                                        char c4 = c3;
                                        if (((iB2 - i26) & i17) / 8 == ((i21 - i26) & i17) / 8) {
                                            jArr3[i22] = (jArr3[i22] & (~(255 << i23))) | (((long) (i24 & 127)) << i23);
                                            jArr3[jArr3.length - 1] = (jArr3[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        } else {
                                            int i27 = iB2 >> 3;
                                            long j9 = jArr3[i27];
                                            int i28 = (iB2 & 7) << 3;
                                            if (((j9 >> i28) & 255) == 128) {
                                                jArr3[i27] = (j9 & (~(255 << i28))) | (((long) (i24 & 127)) << i28);
                                                jArr3[i22] = (jArr3[i22] & (~(255 << i23))) | (128 << i23);
                                                iArr2[iB2] = iArr2[i21];
                                                iArr2[i21] = 0;
                                                iArr3[iB2] = iArr3[i21];
                                                iArr3[i21] = 0;
                                            } else {
                                                jArr3[i27] = (((long) (i24 & 127)) << i28) | (j9 & (~(255 << i28)));
                                                int i29 = iArr2[iB2];
                                                iArr2[iB2] = iArr2[i21];
                                                iArr2[i21] = i29;
                                                int i30 = iArr3[iB2];
                                                iArr3[iB2] = iArr3[i21];
                                                iArr3[i21] = i30;
                                                i21--;
                                            }
                                            jArr3[jArr3.length - 1] = (jArr3[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        }
                                        i21++;
                                        c3 = c4;
                                    } else {
                                        i21++;
                                    }
                                }
                                mutableIntIntMap.f = ScatterMapKt.a(mutableIntIntMap.d) - mutableIntIntMap.e;
                            }
                            iB = mutableIntIntMap.b(i3);
                        } else {
                            j = 255;
                            j2 = 128;
                        }
                        i3 = i7;
                        int iB3 = ScatterMapKt.b(mutableIntIntMap.d);
                        long[] jArr4 = mutableIntIntMap.a;
                        int[] iArr4 = mutableIntIntMap.b;
                        int[] iArr5 = mutableIntIntMap.c;
                        int i31 = mutableIntIntMap.d;
                        mutableIntIntMap.c(iB3);
                        long[] jArr5 = mutableIntIntMap.a;
                        int[] iArr6 = mutableIntIntMap.b;
                        int[] iArr7 = mutableIntIntMap.c;
                        int i32 = mutableIntIntMap.d;
                        int i33 = 0;
                        while (i33 < i31) {
                            if (((jArr4[i33 >> 3] >> ((i33 & 7) << 3)) & j) < j2) {
                                int i34 = iArr4[i33];
                                int iHashCode3 = Integer.hashCode(i34) * i15;
                                int i35 = iHashCode3 ^ (iHashCode3 << 16);
                                int iB4 = mutableIntIntMap.b(i35 >>> 7);
                                jArr = jArr5;
                                long j10 = i35 & 127;
                                int i36 = iB4 >> 3;
                                int i37 = (iB4 & 7) << 3;
                                long j11 = (jArr[i36] & (~(j << i37))) | (j10 << i37);
                                jArr[i36] = j11;
                                jArr[(((iB4 - 7) & i32) + (i32 & 7)) >> 3] = j11;
                                iArr6[iB4] = i34;
                                iArr7[iB4] = iArr5[i33];
                            } else {
                                jArr = jArr5;
                            }
                            i33++;
                            jArr4 = jArr4;
                            jArr5 = jArr;
                        }
                        iB = mutableIntIntMap.b(i3);
                    }
                    mutableIntIntMap.e++;
                    int i38 = mutableIntIntMap.f;
                    long[] jArr6 = mutableIntIntMap.a;
                    int i39 = iB >> 3;
                    long j12 = jArr6[i39];
                    int i40 = (iB & 7) << 3;
                    mutableIntIntMap.f = i38 - (((j12 >> i40) & j) != j2 ? 0 : 1);
                    int i41 = mutableIntIntMap.d;
                    long j13 = (j12 & (~(j << i40))) | (j4 << i40);
                    jArr6[i39] = j13;
                    jArr6[(((iB - 7) & i41) + (i41 & 7)) >> 3] = j13;
                    iNumberOfTrailingZeros = ~iB;
                    break;
                }
                i11 += 8;
                i10 = (i10 + i11) & i9;
                c = c2;
                i5 = i15;
                i4 = i;
            }
            if (iNumberOfTrailingZeros < 0) {
                iNumberOfTrailingZeros = ~iNumberOfTrailingZeros;
            }
            mutableIntIntMap.b[iNumberOfTrailingZeros] = i;
            mutableIntIntMap.c[iNumberOfTrailingZeros] = i2;
        }
    }

    @Override // androidx.compose.runtime.Composer
    public final void x(Object obj) {
        throw null;
    }

    public final void x0(int i, int i2) {
        int iZ0 = z0(i);
        if (iZ0 != i2) {
            int i3 = i2 - iZ0;
            Stack stack = this.h;
            int size = stack.a.size() - 1;
            while (i != -1) {
                int iZ1 = z0(i) + i3;
                w0(i, iZ1);
                for (int i4 = size; -1 < i4; i4--) {
                    Pending pending = (Pending) stack.a.get(i4);
                    if (pending != null && pending.b(i, iZ1)) {
                        size = i4 - 1;
                        break;
                    }
                }
                SlotReader slotReader = this.F;
                if (i < 0) {
                    i = slotReader.i;
                } else if (SlotTableKt.d(slotReader.b, i)) {
                    return;
                } else {
                    i = this.F.b[(i * 5) + 2];
                }
            }
        }
    }

    @Override // androidx.compose.runtime.Composer
    public final CoroutineContext y() {
        return this.b.getU();
    }

    public final void y0(Object obj) {
        int i;
        if (this.O) {
            this.H.K(obj);
            return;
        }
        SlotReader slotReader = this.F;
        int iG = slotReader.k - SlotTableKt.g(slotReader.b, slotReader.i);
        int i2 = 1;
        ComposerChangeListWriter composerChangeListWriter = this.L;
        composerChangeListWriter.h(true);
        Operations operations = composerChangeListWriter.b.a;
        Operation.UpdateValue updateValue = Operation.UpdateValue.c;
        operations.j(updateValue);
        Operations.WriteScope.b(operations, 0, obj);
        Operations.WriteScope.a(operations, 0, iG - 1);
        if (operations.g == Operations.b(operations, 1) && operations.h == Operations.b(operations, 1)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        if ((operations.g & 1) != 0) {
            sb.append(updateValue.b(0));
            i = 1;
        } else {
            i = 0;
        }
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        if ((operations.h & 1) != 0) {
            if (i > 0) {
                sb2.append(", ");
            }
            sb2.append(updateValue.c(0));
        } else {
            i2 = 0;
        }
        String string2 = sb2.toString();
        StringBuilder sb3 = new StringBuilder("Error while pushing ");
        sb3.append(updateValue);
        sb3.append(". Not all arguments were provided. Missing ");
        sb3.append(i);
        sb3.append(" int arguments (");
        e3.B(sb3, string, ") and ", i2, " object arguments (");
        h9.g(l.p(sb3, string2, ")."));
    }

    @Override // androidx.compose.runtime.Composer
    public final PersistentCompositionLocalMap z() {
        return O();
    }

    public final int z0(int i) {
        int i2;
        if (i >= 0) {
            int[] iArr = this.n;
            return (iArr == null || (i2 = iArr[i]) < 0) ? SlotTableKt.f(this.F.b, i) : i2;
        }
        MutableIntIntMap mutableIntIntMap = this.o;
        if (mutableIntIntMap != null && mutableIntIntMap.a(i) >= 0) {
            int iA = mutableIntIntMap.a(i);
            if (iA >= 0) {
                return mutableIntIntMap.c[iA];
            }
            j.z(wa.e(i, "Cannot find value for key "));
        }
        return 0;
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/runtime/ComposerImpl$CompositionContextHolder;", "Landroidx/compose/runtime/ReusableRememberObserver;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class CompositionContextHolder implements ReusableRememberObserver {
        public final CompositionContextImpl f;

        public CompositionContextHolder(CompositionContextImpl compositionContextImpl) {
            this.f = compositionContextImpl;
        }

        @Override // androidx.compose.runtime.RememberObserver
        public final void b() {
            this.f.t();
        }

        @Override // androidx.compose.runtime.RememberObserver
        public final void c() {
            this.f.t();
        }

        @Override // androidx.compose.runtime.RememberObserver
        public final void d() {
        }
    }
}
