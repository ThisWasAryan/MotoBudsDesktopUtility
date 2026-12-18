package androidx.compose.runtime;

import androidx.collection.MutableObjectIntMap;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ObjectIntMap;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.changelist.ChangeList;
import androidx.compose.runtime.collection.IdentityArrayMap;
import androidx.compose.runtime.collection.IdentityArraySet;
import androidx.compose.runtime.collection.ScopeMap;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.StateObject;
import androidx.compose.runtime.snapshots.StateObjectImpl;
import androidx.compose.runtime.tooling.CompositionObserver;
import androidx.compose.ui.node.UiApplier;
import defpackage.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/runtime/CompositionImpl;", "Landroidx/compose/runtime/ControlledComposition;", "Landroidx/compose/runtime/ReusableComposition;", "Landroidx/compose/runtime/RecomposeScopeOwner;", "Landroidx/compose/runtime/CompositionServices;", "RememberEventDispatcher", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CompositionImpl implements ControlledComposition, ReusableComposition, RecomposeScopeOwner, CompositionServices {
    public final CompositionContext f;
    public final UiApplier g;
    public final AtomicReference h = new AtomicReference(null);
    public final Object i = new Object();
    public final HashSet j;
    public final SlotTable k;
    public final ScopeMap l;
    public final HashSet m;
    public final ScopeMap n;
    public final ChangeList o;
    public final ChangeList p;
    public final ScopeMap q;
    public IdentityArrayMap r;
    public boolean s;
    public CompositionImpl t;
    public int u;
    public final CompositionObserverHolder v;
    public final ComposerImpl w;
    public boolean x;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/runtime/CompositionImpl$RememberEventDispatcher;", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class RememberEventDispatcher implements RememberManager {
        public final Set a;
        public final ArrayList b = new ArrayList();
        public final ArrayList c = new ArrayList();
        public final ArrayList d = new ArrayList();
        public MutableScatterSet e;

        public RememberEventDispatcher(Set set) {
            this.a = set;
        }

        @Override // androidx.compose.runtime.RememberManager
        public final void a(Function0 function0) {
            this.d.add(function0);
        }

        @Override // androidx.compose.runtime.RememberManager
        public final void b(RememberObserver rememberObserver) {
            this.b.add(rememberObserver);
        }

        @Override // androidx.compose.runtime.RememberManager
        public final void c(RememberObserver rememberObserver) {
            this.c.add(rememberObserver);
        }

        public final void d() {
            Set set = this.a;
            if (set.isEmpty()) {
                return;
            }
            android.os.Trace.beginSection("Compose:abandons");
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    RememberObserver rememberObserver = (RememberObserver) it.next();
                    it.remove();
                    rememberObserver.b();
                }
                android.os.Trace.endSection();
            } catch (Throwable th) {
                android.os.Trace.endSection();
                throw th;
            }
        }

        public final void e() {
            ArrayList arrayList = this.c;
            boolean zIsEmpty = arrayList.isEmpty();
            Set set = this.a;
            if (!zIsEmpty) {
                android.os.Trace.beginSection("Compose:onForgotten");
                try {
                    MutableScatterSet mutableScatterSet = this.e;
                    int size = arrayList.size();
                    while (true) {
                        size--;
                        if (-1 >= size) {
                            break;
                        }
                        Object obj = arrayList.get(size);
                        TypeIntrinsics.a(set).remove(obj);
                        if (obj instanceof RememberObserver) {
                            ((RememberObserver) obj).c();
                        }
                        if (obj instanceof ComposeNodeLifecycleCallback) {
                            if (mutableScatterSet == null || !mutableScatterSet.a(obj)) {
                                ((ComposeNodeLifecycleCallback) obj).h();
                            } else {
                                ((ComposeNodeLifecycleCallback) obj).e();
                            }
                        }
                    }
                    android.os.Trace.endSection();
                } catch (Throwable th) {
                    android.os.Trace.endSection();
                    throw th;
                }
            }
            ArrayList arrayList2 = this.b;
            if (arrayList2.isEmpty()) {
                return;
            }
            android.os.Trace.beginSection("Compose:onRemembered");
            try {
                int size2 = arrayList2.size();
                for (int i = 0; i < size2; i++) {
                    RememberObserver rememberObserver = (RememberObserver) arrayList2.get(i);
                    set.remove(rememberObserver);
                    rememberObserver.d();
                }
                android.os.Trace.endSection();
            } catch (Throwable th2) {
                android.os.Trace.endSection();
                throw th2;
            }
        }
    }

    public CompositionImpl(CompositionContext compositionContext, UiApplier uiApplier) {
        this.f = compositionContext;
        this.g = uiApplier;
        HashSet hashSet = new HashSet();
        this.j = hashSet;
        SlotTable slotTable = new SlotTable();
        this.k = slotTable;
        this.l = new ScopeMap();
        this.m = new HashSet();
        this.n = new ScopeMap();
        ChangeList changeList = new ChangeList();
        this.o = changeList;
        ChangeList changeList2 = new ChangeList();
        this.p = changeList2;
        this.q = new ScopeMap();
        this.r = new IdentityArrayMap();
        CompositionObserverHolder compositionObserverHolder = new CompositionObserverHolder();
        compositionObserverHolder.a = null;
        this.v = compositionObserverHolder;
        ComposerImpl composerImpl = new ComposerImpl(uiApplier, compositionContext, slotTable, hashSet, changeList, changeList2, this);
        compositionContext.o(composerImpl);
        this.w = composerImpl;
        ComposableLambdaImpl composableLambdaImpl = ComposableSingletons$CompositionKt.a;
    }

    public final void A() {
        AtomicReference atomicReference = this.h;
        Object andSet = atomicReference.getAndSet(null);
        if (Intrinsics.a(andSet, CompositionKt.a)) {
            return;
        }
        if (andSet instanceof Set) {
            v((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                v(set, false);
            }
            return;
        }
        if (andSet == null) {
            ComposerKt.c("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw null;
        }
        ComposerKt.c("corrupt pendingModifications drain: " + atomicReference);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003a  */
    public final InvalidationResult B(RecomposeScopeImpl recomposeScopeImpl, Anchor anchor, Object obj) {
        synchronized (this.i) {
            try {
                CompositionImpl compositionImpl = this.t;
                if (compositionImpl != null) {
                    SlotTable slotTable = this.k;
                    int i = this.u;
                    if (slotTable.k) {
                        ComposerKt.c("Writer is active");
                        throw null;
                    }
                    if (i < 0 || i >= slotTable.g) {
                        ComposerKt.c("Invalid group index");
                        throw null;
                    }
                    if (slotTable.g(anchor)) {
                        int i2 = slotTable.f[(i * 5) + 3] + i;
                        int i3 = anchor.a;
                        if (i > i3 || i3 >= i2) {
                            compositionImpl = null;
                        }
                    } else {
                        compositionImpl = null;
                    }
                } else {
                    compositionImpl = null;
                }
                if (compositionImpl == null) {
                    ComposerImpl composerImpl = this.w;
                    if (composerImpl.E && composerImpl.s0(recomposeScopeImpl, obj)) {
                        return InvalidationResult.i;
                    }
                    IdentityArrayMap identityArrayMap = this.r;
                    if (obj == null) {
                        identityArrayMap.b(recomposeScopeImpl, null);
                    } else {
                        if (identityArrayMap.a(recomposeScopeImpl) >= 0) {
                            int iA = identityArrayMap.a(recomposeScopeImpl);
                            IdentityArraySet identityArraySet = (IdentityArraySet) (iA >= 0 ? identityArrayMap.b[iA] : null);
                            if (identityArraySet != null) {
                                identityArraySet.add(obj);
                            }
                        } else {
                            IdentityArraySet identityArraySet2 = new IdentityArraySet();
                            identityArraySet2.add(obj);
                            identityArrayMap.b(recomposeScopeImpl, identityArraySet2);
                        }
                    }
                }
                if (compositionImpl != null) {
                    return compositionImpl.B(recomposeScopeImpl, anchor, obj);
                }
                this.f.k(this);
                return this.w.E ? InvalidationResult.h : InvalidationResult.g;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void C(Object obj) {
        Object objB = this.l.a.b(obj);
        if (objB == null) {
            return;
        }
        boolean z = objB instanceof MutableScatterSet;
        ScopeMap scopeMap = this.q;
        InvalidationResult invalidationResult = InvalidationResult.i;
        if (!z) {
            RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) objB;
            if (recomposeScopeImpl.b(obj) == invalidationResult) {
                scopeMap.a(obj, recomposeScopeImpl);
                return;
            }
            return;
        }
        MutableScatterSet mutableScatterSet = (MutableScatterSet) objB;
        Object[] objArr = mutableScatterSet.b;
        long[] jArr = mutableScatterSet.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        RecomposeScopeImpl recomposeScopeImpl2 = (RecomposeScopeImpl) objArr[(i << 3) + i3];
                        if (recomposeScopeImpl2.b(obj) == invalidationResult) {
                            scopeMap.a(obj, recomposeScopeImpl2);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final CompositionObserver D() {
        CompositionObserverHolder compositionObserverHolder = this.v;
        compositionObserverHolder.getClass();
        CompositionObserverHolder d = this.f.getD();
        CompositionObserver compositionObserver = d != null ? d.a : null;
        if (!Intrinsics.a(compositionObserver, compositionObserverHolder.a)) {
            compositionObserverHolder.a = compositionObserver;
        }
        return compositionObserver;
    }

    @Override // androidx.compose.runtime.ControlledComposition, androidx.compose.runtime.RecomposeScopeOwner
    public final void a(Object obj) {
        RecomposeScopeImpl recomposeScopeImplY;
        int i;
        ComposerImpl composerImpl = this.w;
        if (composerImpl.z > 0 || (recomposeScopeImplY = composerImpl.Y()) == null) {
            return;
        }
        int i2 = recomposeScopeImplY.a | 1;
        recomposeScopeImplY.a = i2;
        if ((i2 & 32) == 0) {
            MutableObjectIntMap mutableObjectIntMap = recomposeScopeImplY.f;
            if (mutableObjectIntMap == null) {
                mutableObjectIntMap = new MutableObjectIntMap();
                recomposeScopeImplY.f = mutableObjectIntMap;
            }
            int i3 = recomposeScopeImplY.e;
            int iC = mutableObjectIntMap.c(obj);
            if (iC < 0) {
                iC = ~iC;
                i = -1;
            } else {
                i = mutableObjectIntMap.c[iC];
            }
            mutableObjectIntMap.b[iC] = obj;
            mutableObjectIntMap.c[iC] = i3;
            if (i == recomposeScopeImplY.e) {
                return;
            }
            if (obj instanceof DerivedState) {
                MutableScatterMap mutableScatterMap = recomposeScopeImplY.g;
                if (mutableScatterMap == null) {
                    mutableScatterMap = new MutableScatterMap();
                    recomposeScopeImplY.g = mutableScatterMap;
                }
                mutableScatterMap.j(obj, ((DerivedState) obj).u().f);
            }
        }
        if (obj instanceof StateObjectImpl) {
            ((StateObjectImpl) obj).w(1);
        }
        this.l.a(obj, recomposeScopeImplY);
        if (!(obj instanceof DerivedState)) {
            return;
        }
        ScopeMap scopeMap = this.n;
        scopeMap.c(obj);
        ObjectIntMap objectIntMap = ((DerivedState) obj).u().e;
        Object[] objArr = objectIntMap.b;
        long[] jArr = objectIntMap.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i4 = 0;
        while (true) {
            long j = jArr[i4];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8 - ((~(i4 - length)) >>> 31);
                for (int i6 = 0; i6 < i5; i6++) {
                    if ((255 & j) < 128) {
                        StateObject stateObject = (StateObject) objArr[(i4 << 3) + i6];
                        if (stateObject instanceof StateObjectImpl) {
                            ((StateObjectImpl) stateObject).w(1);
                        }
                        scopeMap.a(stateObject, obj);
                    }
                    j >>= 8;
                }
                if (i5 != 8) {
                    return;
                }
            }
            if (i4 == length) {
                return;
            } else {
                i4++;
            }
        }
    }

    @Override // androidx.compose.runtime.Composition
    public final void b() {
        synchronized (this.i) {
            try {
                ComposerImpl composerImpl = this.w;
                if (composerImpl.E) {
                    throw new IllegalStateException("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (!this.x) {
                    boolean z = true;
                    this.x = true;
                    ComposableLambdaImpl composableLambdaImpl = ComposableSingletons$CompositionKt.b;
                    ChangeList changeList = composerImpl.K;
                    if (changeList != null) {
                        w(changeList);
                    }
                    if (this.k.g <= 0) {
                        z = false;
                    }
                    if (z || !this.j.isEmpty()) {
                        RememberEventDispatcher rememberEventDispatcher = new RememberEventDispatcher(this.j);
                        if (z) {
                            SlotWriter slotWriterE = this.k.e();
                            try {
                                ComposerKt.f(slotWriterE, rememberEventDispatcher);
                                slotWriterE.e();
                                this.g.h();
                                this.g.j();
                                rememberEventDispatcher.e();
                            } catch (Throwable th) {
                                slotWriterE.e();
                                throw th;
                            }
                        }
                        rememberEventDispatcher.d();
                    }
                    ComposerImpl composerImpl2 = this.w;
                    composerImpl2.getClass();
                    android.os.Trace.beginSection("Compose:Composer.dispose");
                    try {
                        composerImpl2.b.r(composerImpl2);
                        composerImpl2.D.a.clear();
                        composerImpl2.r.clear();
                        composerImpl2.e.a.c();
                        composerImpl2.u = null;
                        composerImpl2.a.h();
                        android.os.Trace.endSection();
                    } catch (Throwable th2) {
                        android.os.Trace.endSection();
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        this.f.s(this);
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public final boolean c(Set set) {
        boolean z = set instanceof IdentityArraySet;
        ScopeMap scopeMap = this.n;
        ScopeMap scopeMap2 = this.l;
        if (z) {
            IdentityArraySet identityArraySet = (IdentityArraySet) set;
            Object[] objArr = identityArraySet.g;
            int i = identityArraySet.f;
            for (int i2 = 0; i2 < i; i2++) {
                Object obj = objArr[i2];
                obj.getClass();
                if (scopeMap2.a.a(obj) || scopeMap.a.a(obj)) {
                    return true;
                }
            }
        } else {
            for (Object obj2 : set) {
                if (scopeMap2.a.a(obj2) || scopeMap.a.a(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public final void d(ArrayList arrayList) throws Exception {
        HashSet hashSet = this.j;
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                z = true;
                break;
            } else if (((MovableContentStateReference) ((Pair) arrayList.get(i)).f).c != this) {
                break;
            } else {
                i++;
            }
        }
        ComposerKt.g(z);
        try {
            ComposerImpl composerImpl = this.w;
            composerImpl.getClass();
            try {
                composerImpl.a0(arrayList);
                composerImpl.L();
            } catch (Throwable th) {
                composerImpl.K();
                throw th;
            }
        } catch (Throwable th2) {
            try {
                if (!hashSet.isEmpty()) {
                    new RememberEventDispatcher(hashSet).d();
                }
                throw th2;
            } catch (Exception e) {
                i();
                throw e;
            }
        }
    }

    @Override // androidx.compose.runtime.ReusableComposition
    public final void deactivate() {
        UiApplier uiApplier = this.g;
        SlotTable slotTable = this.k;
        boolean z = slotTable.g > 0;
        HashSet hashSet = this.j;
        if (z || !hashSet.isEmpty()) {
            android.os.Trace.beginSection("Compose:deactivate");
            try {
                RememberEventDispatcher rememberEventDispatcher = new RememberEventDispatcher(hashSet);
                if (z) {
                    SlotWriter slotWriterE = slotTable.e();
                    try {
                        ComposerKt.d(slotWriterE, rememberEventDispatcher);
                        slotWriterE.e();
                        uiApplier.j();
                        rememberEventDispatcher.e();
                    } catch (Throwable th) {
                        slotWriterE.e();
                        throw th;
                    }
                }
                rememberEventDispatcher.d();
                android.os.Trace.endSection();
            } catch (Throwable th2) {
                android.os.Trace.endSection();
                throw th2;
            }
        }
        this.l.a.d();
        this.n.a.d();
        IdentityArrayMap identityArrayMap = this.r;
        identityArrayMap.c = 0;
        Object[] objArr = identityArrayMap.a;
        ArraysKt.t(0, objArr.length, null, objArr);
        Object[] objArr2 = identityArrayMap.b;
        ArraysKt.t(0, objArr2.length, null, objArr2);
        this.o.a.c();
        ComposerImpl composerImpl = this.w;
        composerImpl.D.a.clear();
        composerImpl.r.clear();
        composerImpl.e.a.c();
        composerImpl.u = null;
    }

    @Override // androidx.compose.runtime.RecomposeScopeOwner
    public final void e() {
        this.s = true;
    }

    @Override // androidx.compose.runtime.RecomposeScopeOwner
    public final InvalidationResult f(RecomposeScopeImpl recomposeScopeImpl, Object obj) {
        CompositionImpl compositionImpl;
        int i = recomposeScopeImpl.a;
        if ((i & 2) != 0) {
            recomposeScopeImpl.a = i | 4;
        }
        Anchor anchor = recomposeScopeImpl.c;
        if (anchor == null || anchor.a == Integer.MIN_VALUE) {
            return InvalidationResult.f;
        }
        if (this.k.g(anchor)) {
            return recomposeScopeImpl.d != null ? B(recomposeScopeImpl, anchor, obj) : InvalidationResult.f;
        }
        synchronized (this.i) {
            compositionImpl = this.t;
        }
        if (compositionImpl != null) {
            ComposerImpl composerImpl = compositionImpl.w;
            if (composerImpl.E && composerImpl.s0(recomposeScopeImpl, obj)) {
                return InvalidationResult.i;
            }
        }
        return InvalidationResult.f;
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public final void g() {
        synchronized (this.i) {
            try {
                if (this.p.a.g()) {
                    w(this.p);
                }
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.j.isEmpty()) {
                            new RememberEventDispatcher(this.j).d();
                        }
                        throw th;
                    } catch (Exception e) {
                        i();
                        throw e;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // androidx.compose.runtime.Composition
    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getX() {
        return this.x;
    }

    public final void i() {
        this.h.set(null);
        this.o.a.c();
        this.p.a.c();
        this.j.clear();
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public final void j(Function0 function0) {
        ComposerImpl composerImpl = this.w;
        if (composerImpl.E) {
            ComposerKt.c("Preparing a composition while composing is not supported");
            throw null;
        }
        composerImpl.E = true;
        try {
            ((Recomposer$performRecompose$1$1) function0).invoke();
        } finally {
            composerImpl.E = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.runtime.ControlledComposition
    public final void k(Set set) {
        Object obj;
        boolean z;
        Object obj2;
        do {
            obj = this.h.get();
            z = true;
            if (obj == null ? true : obj.equals(CompositionKt.a)) {
                obj2 = set;
            } else if (obj instanceof Set) {
                obj2 = new Set[]{obj, set};
            } else {
                if (!(obj instanceof Object[])) {
                    j.w(this.h, "corrupt pendingModifications: ");
                    return;
                }
                Set[] setArr = (Set[]) obj;
                int length = setArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(setArr, length + 1);
                objArrCopyOf[length] = set;
                obj2 = objArrCopyOf;
            }
            AtomicReference atomicReference = this.h;
            while (!atomicReference.compareAndSet(obj, obj2)) {
                if (atomicReference.get() != obj) {
                    z = false;
                    break;
                }
            }
        } while (!z);
        if (obj == null) {
            synchronized (this.i) {
                A();
            }
        }
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public final void l() {
        synchronized (this.i) {
            try {
                w(this.o);
                A();
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.j.isEmpty()) {
                            new RememberEventDispatcher(this.j).d();
                        }
                        throw th;
                    } catch (Exception e) {
                        i();
                        throw e;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // androidx.compose.runtime.Composition
    public final void m(Function2 function2) {
        ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) function2;
        if (this.x) {
            j.m("The composition is disposed");
        } else {
            this.f.a(this, composableLambdaImpl);
        }
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public final boolean n() {
        return this.w.E;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x005b A[Catch: all -> 0x0051, LOOP:0: B:11:0x0021->B:23:0x005b, LOOP_END, TryCatch #0 {all -> 0x0051, blocks: (B:4:0x0003, B:6:0x0010, B:8:0x0014, B:11:0x0021, B:13:0x0031, B:15:0x003d, B:17:0x0046, B:20:0x0053, B:23:0x005b, B:24:0x005e), top: B:29:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0063 A[EDGE_INSN: B:31:0x0063->B:25:0x0063 BREAK  A[LOOP:0: B:11:0x0021->B:23:0x005b], SYNTHETIC] */
    @Override // androidx.compose.runtime.ControlledComposition
    public final void o(Object obj) {
        synchronized (this.i) {
            try {
                C(obj);
                Object objB = this.n.a.b(obj);
                if (objB != null) {
                    if (objB instanceof MutableScatterSet) {
                        MutableScatterSet mutableScatterSet = (MutableScatterSet) objB;
                        Object[] objArr = mutableScatterSet.b;
                        long[] jArr = mutableScatterSet.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i = 0;
                            while (true) {
                                long j = jArr[i];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                    if (i != length) {
                                        break;
                                        break;
                                    }
                                    i++;
                                } else {
                                    int i2 = 8 - ((~(i - length)) >>> 31);
                                    for (int i3 = 0; i3 < i2; i3++) {
                                        if ((255 & j) < 128) {
                                            C((DerivedState) objArr[(i << 3) + i3]);
                                        }
                                        j >>= 8;
                                    }
                                    if (i2 != 8) {
                                        break;
                                    } else if (i != length) {
                                        break;
                                    } else {
                                        i++;
                                    }
                                }
                            }
                        }
                    } else {
                        C((DerivedState) objB);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.compose.runtime.Composition
    public final boolean p() {
        boolean z;
        synchronized (this.i) {
            z = this.r.c > 0;
        }
        return z;
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public final void q() {
        synchronized (this.i) {
            try {
                this.w.u = null;
                if (!this.j.isEmpty()) {
                    new RememberEventDispatcher(this.j).d();
                }
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.j.isEmpty()) {
                            new RememberEventDispatcher(this.j).d();
                        }
                        throw th;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } catch (Exception e) {
                    i();
                    throw e;
                }
            }
        }
    }

    @Override // androidx.compose.runtime.ReusableComposition
    public final void r(ComposableLambdaImpl composableLambdaImpl) {
        ComposerImpl composerImpl = this.w;
        composerImpl.y = 100;
        composerImpl.x = true;
        if (this.x) {
            j.m("The composition is disposed");
            return;
        }
        this.f.a(this, composableLambdaImpl);
        if (composerImpl.E || composerImpl.y != 100) {
            j.x("Cannot disable reuse from root if it was caused by other groups");
        } else {
            composerImpl.y = -1;
            composerImpl.x = false;
        }
    }

    public final HashSet s(HashSet hashSet, Object obj, boolean z) {
        Object objB = this.l.a.b(obj);
        if (objB != null) {
            boolean z2 = objB instanceof MutableScatterSet;
            HashSet hashSet2 = this.m;
            InvalidationResult invalidationResult = InvalidationResult.f;
            ScopeMap scopeMap = this.q;
            if (z2) {
                MutableScatterSet mutableScatterSet = (MutableScatterSet) objB;
                Object[] objArr = mutableScatterSet.b;
                long[] jArr = mutableScatterSet.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    HashSet hashSet3 = hashSet;
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) objArr[(i << 3) + i3];
                                    if (!scopeMap.b(obj, recomposeScopeImpl) && recomposeScopeImpl.b(obj) != invalidationResult) {
                                        if (recomposeScopeImpl.g == null || z) {
                                            if (hashSet3 == null) {
                                                hashSet3 = new HashSet();
                                            }
                                            hashSet3.add(recomposeScopeImpl);
                                        } else {
                                            hashSet2.add(recomposeScopeImpl);
                                        }
                                    }
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                return hashSet3;
                            }
                        }
                        if (i == length) {
                            return hashSet3;
                        }
                        i++;
                    }
                }
            } else {
                RecomposeScopeImpl recomposeScopeImpl2 = (RecomposeScopeImpl) objB;
                if (!scopeMap.b(obj, recomposeScopeImpl2) && recomposeScopeImpl2.b(obj) != invalidationResult) {
                    if (recomposeScopeImpl2.g != null && !z) {
                        hashSet2.add(recomposeScopeImpl2);
                        return hashSet;
                    }
                    HashSet hashSet4 = hashSet == null ? new HashSet() : hashSet;
                    hashSet4.add(recomposeScopeImpl2);
                    return hashSet4;
                }
            }
        }
        return hashSet;
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public final boolean t() {
        boolean zD0;
        synchronized (this.i) {
            try {
                z();
                try {
                    IdentityArrayMap identityArrayMap = this.r;
                    this.r = new IdentityArrayMap();
                    try {
                        CompositionObserver compositionObserverD = D();
                        if (compositionObserverD != null) {
                            identityArrayMap.getClass();
                            compositionObserverD.b();
                        }
                        zD0 = this.w.d0(identityArrayMap);
                        if (!zD0) {
                            A();
                        }
                        if (compositionObserverD != null) {
                            compositionObserverD.a();
                        }
                    } catch (Exception e) {
                        this.r = identityArrayMap;
                        throw e;
                    }
                } catch (Throwable th) {
                    try {
                        if (!this.j.isEmpty()) {
                            new RememberEventDispatcher(this.j).d();
                        }
                        throw th;
                    } catch (Exception e2) {
                        i();
                        throw e2;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zD0;
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public final void u() {
        synchronized (this.i) {
            try {
                for (Object obj : this.k.h) {
                    RecomposeScopeImpl recomposeScopeImpl = obj instanceof RecomposeScopeImpl ? (RecomposeScopeImpl) obj : null;
                    if (recomposeScopeImpl != null) {
                        recomposeScopeImpl.invalidate();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:182:0x00a1 A[EDGE_INSN: B:182:0x00a1->B:29:0x00a1 BREAK  A[LOOP:1: B:17:0x0058->B:27:0x008c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x00c3 A[EDGE_INSN: B:215:0x00c3->B:210:0x00c3 BREAK  A[LOOP:12: B:44:0x00f5->B:54:0x0124], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x008a A[DONT_INVERT, PHI: r5
  0x008a: PHI (r5v16 java.util.HashSet) = (r5v15 java.util.HashSet), (r5v17 java.util.HashSet) binds: [B:18:0x0064, B:25:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x008c A[LOOP:1: B:17:0x0058->B:27:0x008c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x0122 A[DONT_INVERT, PHI: r5
  0x0122: PHI (r5v5 java.util.HashSet) = (r5v4 java.util.HashSet), (r5v6 java.util.HashSet) binds: [B:45:0x00ff, B:52:0x0120] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x0124 A[LOOP:12: B:44:0x00f5->B:54:0x0124, LOOP_END] */
    public final void v(Set set, boolean z) {
        long j;
        long j2;
        char c;
        long j3;
        HashSet hashSetS;
        long[] jArr;
        long[] jArr2;
        int i;
        long j4;
        int i2;
        boolean zContains;
        long[] jArr3;
        int i3;
        long[] jArr4;
        int i4;
        long[] jArr5;
        int i5;
        int i6;
        long j5;
        int i7;
        boolean z2;
        boolean zB;
        long[] jArr6;
        int i8;
        long j6;
        int i9;
        boolean z3 = set instanceof IdentityArraySet;
        ScopeMap scopeMap = this.n;
        int i10 = 8;
        Object obj = null;
        if (z3) {
            IdentityArraySet identityArraySet = (IdentityArraySet) set;
            Object[] objArr = identityArraySet.g;
            int i11 = identityArraySet.f;
            hashSetS = null;
            int i12 = 0;
            j = 128;
            while (i12 < i11) {
                Object obj2 = objArr[i12];
                obj2.getClass();
                if (obj2 instanceof RecomposeScopeImpl) {
                    ((RecomposeScopeImpl) obj2).b(obj);
                } else {
                    hashSetS = s(hashSetS, obj2, z);
                    Object objB = scopeMap.a.b(obj2);
                    if (objB != null) {
                        if (objB instanceof MutableScatterSet) {
                            MutableScatterSet mutableScatterSet = (MutableScatterSet) objB;
                            Object[] objArr2 = mutableScatterSet.b;
                            long[] jArr7 = mutableScatterSet.a;
                            int length = jArr7.length - 2;
                            if (length >= 0) {
                                int i13 = 0;
                                while (true) {
                                    long j7 = jArr7[i13];
                                    i9 = i12;
                                    if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i14 = 8 - ((~(i13 - length)) >>> 31);
                                        for (int i15 = 0; i15 < i14; i15++) {
                                            if ((j7 & 255) < 128) {
                                                hashSetS = s(hashSetS, (DerivedState) objArr2[(i13 << 3) + i15], z);
                                            }
                                            j7 >>= 8;
                                        }
                                        if (i14 != 8) {
                                            break;
                                        }
                                        if (i13 != length) {
                                            break;
                                        }
                                        i13++;
                                        i12 = i9;
                                    } else if (i13 != length) {
                                        break;
                                        break;
                                    } else {
                                        i13++;
                                        i12 = i9;
                                    }
                                }
                            }
                        } else {
                            i9 = i12;
                            hashSetS = s(hashSetS, (DerivedState) objB, z);
                        }
                    }
                    i12 = i9 + 1;
                    obj = null;
                }
                i9 = i12;
                i12 = i9 + 1;
                obj = null;
            }
            j2 = 255;
            c = 7;
            j3 = -9187201950435737472L;
        } else {
            j = 128;
            j2 = 255;
            c = 7;
            j3 = -9187201950435737472L;
            hashSetS = null;
            for (Object obj3 : set) {
                if (obj3 instanceof RecomposeScopeImpl) {
                    ((RecomposeScopeImpl) obj3).b(null);
                } else {
                    hashSetS = s(hashSetS, obj3, z);
                    Object objB2 = scopeMap.a.b(obj3);
                    if (objB2 != null) {
                        if (objB2 instanceof MutableScatterSet) {
                            MutableScatterSet mutableScatterSet2 = (MutableScatterSet) objB2;
                            Object[] objArr3 = mutableScatterSet2.b;
                            long[] jArr8 = mutableScatterSet2.a;
                            int length2 = jArr8.length - 2;
                            if (length2 >= 0) {
                                int i16 = 0;
                                while (true) {
                                    long j8 = jArr8[i16];
                                    if ((((~j8) << 7) & j8 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i16 != length2) {
                                            break;
                                            break;
                                        }
                                        i16++;
                                    } else {
                                        int i17 = 8 - ((~(i16 - length2)) >>> 31);
                                        for (int i18 = 0; i18 < i17; i18++) {
                                            if ((j8 & 255) < 128) {
                                                hashSetS = s(hashSetS, (DerivedState) objArr3[(i16 << 3) + i18], z);
                                            }
                                            j8 >>= 8;
                                        }
                                        if (i17 != 8) {
                                            break;
                                        } else if (i16 != length2) {
                                            break;
                                        } else {
                                            i16++;
                                        }
                                    }
                                }
                            }
                        } else {
                            hashSetS = s(hashSetS, (DerivedState) objB2, z);
                        }
                    }
                }
            }
        }
        ScopeMap scopeMap2 = this.l;
        if (z) {
            HashSet hashSet = this.m;
            if (!hashSet.isEmpty()) {
                MutableScatterMap mutableScatterMap = scopeMap2.a;
                long[] jArr9 = mutableScatterMap.a;
                int length3 = jArr9.length - 2;
                if (length3 >= 0) {
                    int i19 = 0;
                    while (true) {
                        long j9 = jArr9[i19];
                        if ((((~j9) << c) & j9 & j3) != j3) {
                            int i20 = 8 - ((~(i19 - length3)) >>> 31);
                            int i21 = 0;
                            while (i21 < i20) {
                                if ((j9 & j2) < j) {
                                    int i22 = (i19 << 3) + i21;
                                    Object obj4 = mutableScatterMap.b[i22];
                                    Object obj5 = mutableScatterMap.c[i22];
                                    if (obj5 instanceof MutableScatterSet) {
                                        MutableScatterSet mutableScatterSet3 = (MutableScatterSet) obj5;
                                        Object[] objArr4 = mutableScatterSet3.b;
                                        int i23 = i10;
                                        long[] jArr10 = mutableScatterSet3.a;
                                        int length4 = jArr10.length - 2;
                                        if (length4 >= 0) {
                                            j5 = j9;
                                            int i24 = 0;
                                            while (true) {
                                                long j10 = jArr10[i24];
                                                i5 = length3;
                                                i6 = i19;
                                                if ((((~j10) << c) & j10 & j3) != j3) {
                                                    int i25 = 8 - ((~(i24 - length4)) >>> 31);
                                                    int i26 = 0;
                                                    while (i26 < i25) {
                                                        if ((j10 & j2) < j) {
                                                            jArr6 = jArr9;
                                                            int i27 = (i24 << 3) + i26;
                                                            i8 = i26;
                                                            RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) objArr4[i27];
                                                            if (hashSet.contains(recomposeScopeImpl)) {
                                                                j6 = j10;
                                                            } else {
                                                                if (hashSetS != null) {
                                                                    j6 = j10;
                                                                    if (hashSetS.contains(recomposeScopeImpl)) {
                                                                    }
                                                                }
                                                                j10 = j6 >> i23;
                                                                i26 = i8 + 1;
                                                                jArr9 = jArr6;
                                                            }
                                                            mutableScatterSet3.i(i27);
                                                            j10 = j6 >> i23;
                                                            i26 = i8 + 1;
                                                            jArr9 = jArr6;
                                                        } else {
                                                            jArr6 = jArr9;
                                                            i8 = i26;
                                                        }
                                                        j6 = j10;
                                                        j10 = j6 >> i23;
                                                        i26 = i8 + 1;
                                                        jArr9 = jArr6;
                                                    }
                                                    jArr5 = jArr9;
                                                    if (i25 != i23) {
                                                        break;
                                                    }
                                                } else {
                                                    jArr5 = jArr9;
                                                }
                                                if (i24 == length4) {
                                                    break;
                                                }
                                                i24++;
                                                length3 = i5;
                                                i19 = i6;
                                                jArr9 = jArr5;
                                                i23 = 8;
                                            }
                                        } else {
                                            jArr5 = jArr9;
                                            i5 = length3;
                                            i6 = i19;
                                            j5 = j9;
                                        }
                                        zB = mutableScatterSet3.b();
                                    } else {
                                        jArr5 = jArr9;
                                        i5 = length3;
                                        i6 = i19;
                                        j5 = j9;
                                        obj5.getClass();
                                        RecomposeScopeImpl recomposeScopeImpl2 = (RecomposeScopeImpl) obj5;
                                        if (hashSet.contains(recomposeScopeImpl2)) {
                                            z2 = true;
                                        } else {
                                            if (hashSetS != null) {
                                                z2 = true;
                                                if (hashSetS.contains(recomposeScopeImpl2)) {
                                                }
                                            }
                                            zB = false;
                                        }
                                        zB = z2;
                                    }
                                    if (zB) {
                                        mutableScatterMap.i(i22);
                                    }
                                    i7 = 8;
                                } else {
                                    jArr5 = jArr9;
                                    i5 = length3;
                                    i6 = i19;
                                    j5 = j9;
                                    i7 = i10;
                                }
                                i21++;
                                i10 = i7;
                                j9 = j5 >> i7;
                                i19 = i6;
                                jArr9 = jArr5;
                                length3 = i5;
                            }
                            jArr4 = jArr9;
                            int i28 = length3;
                            int i29 = i19;
                            if (i20 != i10) {
                                break;
                            }
                            length3 = i28;
                            i4 = i29;
                        } else {
                            jArr4 = jArr9;
                            i4 = i19;
                        }
                        if (i4 == length3) {
                            break;
                        }
                        i19 = i4 + 1;
                        i10 = 8;
                        jArr9 = jArr4;
                    }
                }
                hashSet.clear();
                x();
                return;
            }
        }
        boolean z4 = true;
        if (hashSetS != null) {
            MutableScatterMap mutableScatterMap2 = scopeMap2.a;
            long[] jArr11 = mutableScatterMap2.a;
            int length5 = jArr11.length - 2;
            if (length5 >= 0) {
                int i30 = 0;
                while (true) {
                    long j11 = jArr11[i30];
                    if ((((~j11) << c) & j11 & j3) != j3) {
                        int i31 = 8 - ((~(i30 - length5)) >>> 31);
                        int i32 = 0;
                        while (i32 < i31) {
                            if ((j11 & j2) < j ? z4 : false) {
                                int i33 = (i30 << 3) + i32;
                                Object obj6 = mutableScatterMap2.b[i33];
                                Object obj7 = mutableScatterMap2.c[i33];
                                if (obj7 instanceof MutableScatterSet) {
                                    MutableScatterSet mutableScatterSet4 = (MutableScatterSet) obj7;
                                    Object[] objArr5 = mutableScatterSet4.b;
                                    long[] jArr12 = mutableScatterSet4.a;
                                    int length6 = jArr12.length - 2;
                                    if (length6 >= 0) {
                                        i2 = i33;
                                        int i34 = 0;
                                        while (true) {
                                            long j12 = jArr12[i34];
                                            j4 = j11;
                                            if ((((~j12) << c) & j12 & j3) != j3) {
                                                int i35 = 8 - ((~(i34 - length6)) >>> 31);
                                                int i36 = 0;
                                                while (i36 < i35) {
                                                    if ((j12 & j2) < j) {
                                                        jArr3 = jArr11;
                                                        int i37 = (i34 << 3) + i36;
                                                        i3 = i32;
                                                        if (hashSetS.contains((RecomposeScopeImpl) objArr5[i37])) {
                                                            mutableScatterSet4.i(i37);
                                                        }
                                                    } else {
                                                        jArr3 = jArr11;
                                                        i3 = i32;
                                                    }
                                                    j12 >>= 8;
                                                    i36++;
                                                    jArr11 = jArr3;
                                                    i32 = i3;
                                                }
                                                jArr2 = jArr11;
                                                i = i32;
                                                if (i35 != 8) {
                                                    break;
                                                }
                                            } else {
                                                jArr2 = jArr11;
                                                i = i32;
                                            }
                                            if (i34 == length6) {
                                                break;
                                            }
                                            i34++;
                                            j11 = j4;
                                            jArr11 = jArr2;
                                            i32 = i;
                                        }
                                    } else {
                                        jArr2 = jArr11;
                                        i = i32;
                                        j4 = j11;
                                        i2 = i33;
                                    }
                                    zContains = mutableScatterSet4.b();
                                } else {
                                    jArr2 = jArr11;
                                    i = i32;
                                    j4 = j11;
                                    i2 = i33;
                                    obj7.getClass();
                                    zContains = hashSetS.contains((RecomposeScopeImpl) obj7);
                                }
                                if (zContains) {
                                    mutableScatterMap2.i(i2);
                                }
                            } else {
                                jArr2 = jArr11;
                                i = i32;
                                j4 = j11;
                            }
                            j11 = j4 >> 8;
                            i32 = i + 1;
                            jArr11 = jArr2;
                            z4 = true;
                        }
                        jArr = jArr11;
                        if (i31 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr11;
                    }
                    if (i30 == length5) {
                        break;
                    }
                    i30++;
                    jArr11 = jArr;
                    z4 = true;
                }
            }
            x();
        }
    }

    public final void w(ChangeList changeList) {
        long[] jArr;
        long[] jArr2;
        long j;
        char c;
        long j2;
        int i;
        boolean zB;
        long[] jArr3;
        UiApplier uiApplier = this.g;
        ChangeList changeList2 = this.p;
        RememberEventDispatcher rememberEventDispatcher = new RememberEventDispatcher(this.j);
        try {
            if (changeList.a.f()) {
                if (changeList2.a.f()) {
                    rememberEventDispatcher.d();
                    return;
                }
                return;
            }
            android.os.Trace.beginSection("Compose:applyChanges");
            try {
                SlotWriter slotWriterE = this.k.e();
                try {
                    changeList.b(uiApplier, slotWriterE, rememberEventDispatcher);
                    slotWriterE.e();
                    uiApplier.j();
                    android.os.Trace.endSection();
                    rememberEventDispatcher.e();
                    ArrayList arrayList = rememberEventDispatcher.d;
                    int i2 = 0;
                    if (!arrayList.isEmpty()) {
                        android.os.Trace.beginSection("Compose:sideeffects");
                        try {
                            int size = arrayList.size();
                            for (int i3 = 0; i3 < size; i3++) {
                                ((Function0) arrayList.get(i3)).invoke();
                            }
                            arrayList.clear();
                            android.os.Trace.endSection();
                        } catch (Throwable th) {
                            android.os.Trace.endSection();
                            throw th;
                        }
                    }
                    if (this.s) {
                        android.os.Trace.beginSection("Compose:unobserve");
                        try {
                            this.s = false;
                            MutableScatterMap mutableScatterMap = this.l.a;
                            long[] jArr4 = mutableScatterMap.a;
                            int length = jArr4.length - 2;
                            if (length >= 0) {
                                int i4 = 0;
                                while (true) {
                                    long j3 = jArr4[i4];
                                    char c2 = 7;
                                    long j4 = -9187201950435737472L;
                                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i5 = 8;
                                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                                        int i7 = i2;
                                        while (i7 < i6) {
                                            if ((j3 & 255) < 128) {
                                                int i8 = (i4 << 3) + i7;
                                                c = c2;
                                                Object obj = mutableScatterMap.b[i8];
                                                Object obj2 = mutableScatterMap.c[i8];
                                                j2 = j4;
                                                if (obj2 instanceof MutableScatterSet) {
                                                    MutableScatterSet mutableScatterSet = (MutableScatterSet) obj2;
                                                    Object[] objArr = mutableScatterSet.b;
                                                    long[] jArr5 = mutableScatterSet.a;
                                                    int i9 = i5;
                                                    int length2 = jArr5.length - 2;
                                                    if (length2 >= 0) {
                                                        j = j3;
                                                        int i10 = 0;
                                                        while (true) {
                                                            long j5 = jArr5[i10];
                                                            Object[] objArr2 = objArr;
                                                            long[] jArr6 = jArr5;
                                                            if ((((~j5) << c) & j5 & j2) != j2) {
                                                                int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                                                int i12 = 0;
                                                                while (i12 < i11) {
                                                                    if ((j5 & 255) < 128) {
                                                                        jArr3 = jArr4;
                                                                        int i13 = (i10 << 3) + i12;
                                                                        if (!((RecomposeScopeImpl) objArr2[i13]).a()) {
                                                                            mutableScatterSet.i(i13);
                                                                        }
                                                                    } else {
                                                                        jArr3 = jArr4;
                                                                    }
                                                                    j5 >>= i9;
                                                                    i12++;
                                                                    jArr4 = jArr3;
                                                                }
                                                                jArr2 = jArr4;
                                                                if (i11 != i9) {
                                                                    break;
                                                                }
                                                            } else {
                                                                jArr2 = jArr4;
                                                            }
                                                            if (i10 == length2) {
                                                                break;
                                                            }
                                                            i10++;
                                                            objArr = objArr2;
                                                            jArr5 = jArr6;
                                                            jArr4 = jArr2;
                                                            i9 = 8;
                                                        }
                                                    } else {
                                                        jArr2 = jArr4;
                                                        j = j3;
                                                    }
                                                    zB = mutableScatterSet.b();
                                                } else {
                                                    jArr2 = jArr4;
                                                    j = j3;
                                                    obj2.getClass();
                                                    zB = !((RecomposeScopeImpl) obj2).a();
                                                }
                                                if (zB) {
                                                    mutableScatterMap.i(i8);
                                                }
                                                i = 8;
                                            } else {
                                                jArr2 = jArr4;
                                                j = j3;
                                                c = c2;
                                                j2 = j4;
                                                i = i5;
                                            }
                                            j3 = j >> i;
                                            i7++;
                                            i5 = i;
                                            c2 = c;
                                            j4 = j2;
                                            jArr4 = jArr2;
                                        }
                                        jArr = jArr4;
                                        if (i6 != i5) {
                                            break;
                                        }
                                    } else {
                                        jArr = jArr4;
                                    }
                                    if (i4 == length) {
                                        break;
                                    }
                                    i4++;
                                    i2 = 0;
                                    jArr4 = jArr;
                                }
                            }
                            x();
                            android.os.Trace.endSection();
                        } catch (Throwable th2) {
                            android.os.Trace.endSection();
                            throw th2;
                        }
                    }
                    if (changeList2.a.f()) {
                        rememberEventDispatcher.d();
                    }
                } catch (Throwable th3) {
                    slotWriterE.e();
                    throw th3;
                }
            } catch (Throwable th4) {
                android.os.Trace.endSection();
                throw th4;
            }
        } catch (Throwable th5) {
            if (changeList2.a.f()) {
                rememberEventDispatcher.d();
            }
            throw th5;
        }
    }

    public final void x() {
        long[] jArr;
        long[] jArr2;
        long j;
        char c;
        long j2;
        int i;
        int i2;
        boolean zB;
        long[] jArr3;
        long j3;
        MutableScatterMap mutableScatterMap = this.n.a;
        long[] jArr4 = mutableScatterMap.a;
        int length = jArr4.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j4 = jArr4[i3];
                char c2 = 7;
                long j5 = -9187201950435737472L;
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8;
                    int i5 = 8 - ((~(i3 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((j4 & 255) < 128) {
                            int i7 = (i3 << 3) + i6;
                            Object obj = mutableScatterMap.b[i7];
                            Object obj2 = mutableScatterMap.c[i7];
                            c = c2;
                            boolean z = obj2 instanceof MutableScatterSet;
                            j2 = j5;
                            ScopeMap scopeMap = this.l;
                            if (z) {
                                MutableScatterSet mutableScatterSet = (MutableScatterSet) obj2;
                                Object[] objArr = mutableScatterSet.b;
                                long[] jArr5 = mutableScatterSet.a;
                                int length2 = jArr5.length - 2;
                                if (length2 >= 0) {
                                    j = j4;
                                    int i8 = i4;
                                    int i9 = 0;
                                    while (true) {
                                        long j6 = jArr5[i9];
                                        long[] jArr6 = jArr5;
                                        i = i6;
                                        if ((((~j6) << c) & j6 & j2) != j2) {
                                            int i10 = 8 - ((~(i9 - length2)) >>> 31);
                                            int i11 = 0;
                                            while (i11 < i10) {
                                                if ((j6 & 255) < 128) {
                                                    jArr3 = jArr4;
                                                    int i12 = (i9 << 3) + i11;
                                                    j3 = j6;
                                                    if (!scopeMap.a.a((DerivedState) objArr[i12])) {
                                                        mutableScatterSet.i(i12);
                                                    }
                                                } else {
                                                    jArr3 = jArr4;
                                                    j3 = j6;
                                                }
                                                j6 = j3 >> i8;
                                                i11++;
                                                jArr4 = jArr3;
                                            }
                                            jArr2 = jArr4;
                                            if (i10 != i8) {
                                                break;
                                            }
                                        } else {
                                            jArr2 = jArr4;
                                        }
                                        if (i9 == length2) {
                                            break;
                                        }
                                        i9++;
                                        i6 = i;
                                        jArr5 = jArr6;
                                        jArr4 = jArr2;
                                        i8 = 8;
                                    }
                                } else {
                                    jArr2 = jArr4;
                                    j = j4;
                                    i = i6;
                                }
                                zB = mutableScatterSet.b();
                            } else {
                                jArr2 = jArr4;
                                j = j4;
                                i = i6;
                                obj2.getClass();
                                zB = !scopeMap.a.a((DerivedState) obj2);
                            }
                            if (zB) {
                                mutableScatterMap.i(i7);
                            }
                            i2 = 8;
                        } else {
                            jArr2 = jArr4;
                            j = j4;
                            c = c2;
                            j2 = j5;
                            i = i6;
                            i2 = i4;
                        }
                        j4 = j >> i2;
                        i6 = i + 1;
                        i4 = i2;
                        c2 = c;
                        j5 = j2;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    if (i5 != i4) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                }
                if (i3 == length) {
                    break;
                }
                i3++;
                jArr4 = jArr;
            }
        }
        HashSet hashSet = this.m;
        if (hashSet.isEmpty()) {
            return;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (!(((RecomposeScopeImpl) it.next()).g != null)) {
                it.remove();
            }
        }
    }

    public final void y(ComposableLambdaImpl composableLambdaImpl) throws Exception {
        try {
            synchronized (this.i) {
                try {
                    z();
                    IdentityArrayMap identityArrayMap = this.r;
                    this.r = new IdentityArrayMap();
                    try {
                        CompositionObserver compositionObserverD = D();
                        if (compositionObserverD != null) {
                            identityArrayMap.getClass();
                            compositionObserverD.b();
                        }
                        ComposerImpl composerImpl = this.w;
                        if (!composerImpl.e.a.f()) {
                            ComposerKt.c("Expected applyChanges() to have been called");
                            throw null;
                        }
                        composerImpl.Q(identityArrayMap, composableLambdaImpl);
                        if (compositionObserverD != null) {
                            compositionObserverD.a();
                        }
                    } catch (Exception e) {
                        this.r = identityArrayMap;
                        throw e;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            try {
                if (!this.j.isEmpty()) {
                    new RememberEventDispatcher(this.j).d();
                }
                throw th2;
            } catch (Exception e2) {
                i();
                throw e2;
            }
        }
    }

    public final void z() {
        AtomicReference atomicReference = this.h;
        Object obj = CompositionKt.a;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                ComposerKt.c("pending composition has not been applied");
                throw null;
            }
            if (andSet instanceof Set) {
                v((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                ComposerKt.c("corrupt pendingModifications drain: " + atomicReference);
                throw null;
            }
            for (Set set : (Set[]) andSet) {
                v(set, true);
            }
        }
    }
}
