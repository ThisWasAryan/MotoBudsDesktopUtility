package androidx.compose.runtime;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.IdentityArraySet;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.MutableSnapshot;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotApplyResult;
import androidx.compose.runtime.snapshots.SnapshotKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/runtime/Recomposer;", "Landroidx/compose/runtime/CompositionContext;", "Companion", "HotReloadable", "RecomposerErrorState", "RecomposerInfoImpl", "State", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class Recomposer extends CompositionContext {
    public static final MutableStateFlow w = StateFlowKt.a(PersistentOrderedSet.i);
    public static final AtomicReference x = new AtomicReference(Boolean.FALSE);
    public final BroadcastFrameClock a;
    public final Object b;
    public Job c;
    public Throwable d;
    public final ArrayList e;
    public List f;
    public IdentityArraySet g;
    public final ArrayList h;
    public final ArrayList i;
    public final ArrayList j;
    public final LinkedHashMap k;
    public final LinkedHashMap l;
    public ArrayList m;
    public LinkedHashSet n;
    public CancellableContinuationImpl o;
    public boolean p;
    public RecomposerErrorState q;
    public boolean r;
    public final MutableStateFlow s;
    public final JobImpl t;
    public final CoroutineContext u;
    public final RecomposerInfoImpl v;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001R4\u0010\u0006\u001a\"\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u00030\u0002j\u0010\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R$\u0010\f\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u00060\nR\u00020\u000b0\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/runtime/Recomposer$Companion;", "", "Ljava/util/concurrent/atomic/AtomicReference;", "", "kotlin.jvm.PlatformType", "Landroidx/compose/runtime/AtomicReference;", "_hotReloadEnabled", "Ljava/util/concurrent/atomic/AtomicReference;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentSet;", "Landroidx/compose/runtime/Recomposer$RecomposerInfoImpl;", "Landroidx/compose/runtime/Recomposer;", "_runningRecomposers", "Lkotlinx/coroutines/flow/MutableStateFlow;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/runtime/Recomposer$HotReloadable;", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class HotReloadable {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/runtime/Recomposer$RecomposerErrorState;", "Landroidx/compose/runtime/RecomposerErrorInfo;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class RecomposerErrorState implements RecomposerErrorInfo {
        public final Exception a;

        public RecomposerErrorState(Exception exc) {
            this.a = exc;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/runtime/Recomposer$RecomposerInfoImpl;", "Landroidx/compose/runtime/RecomposerInfo;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class RecomposerInfoImpl implements RecomposerInfo {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/runtime/Recomposer$State;", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class State {
        public static final State f;
        public static final State g;
        public static final State h;
        public static final State i;
        public static final State j;
        public static final State k;
        public static final /* synthetic */ State[] l;

        static {
            State state = new State("ShutDown", 0);
            f = state;
            State state2 = new State("ShuttingDown", 1);
            g = state2;
            State state3 = new State("Inactive", 2);
            h = state3;
            State state4 = new State("InactivePendingWork", 3);
            i = state4;
            State state5 = new State("Idle", 4);
            j = state5;
            State state6 = new State("PendingWork", 5);
            k = state6;
            l = new State[]{state, state2, state3, state4, state5, state6};
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) l.clone();
        }
    }

    public Recomposer(CoroutineContext coroutineContext) {
        BroadcastFrameClock broadcastFrameClock = new BroadcastFrameClock(new Recomposer$broadcastFrameClock$1(this));
        this.a = broadcastFrameClock;
        this.b = new Object();
        this.e = new ArrayList();
        this.g = new IdentityArraySet();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new LinkedHashMap();
        this.l = new LinkedHashMap();
        this.s = StateFlowKt.a(State.h);
        JobImpl jobImpl = new JobImpl((Job) coroutineContext.F(Job.Key.f));
        jobImpl.L0(new Function1<Throwable, Unit>() { // from class: androidx.compose.runtime.Recomposer$effectJob$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                CancellableContinuationImpl cancellableContinuationImpl;
                CancellableContinuationImpl cancellableContinuationImpl2;
                final Throwable th = (Throwable) obj;
                CancellationException cancellationExceptionA = ExceptionsKt.a("Recomposer effect job completed", th);
                final Recomposer recomposer = this.g;
                synchronized (recomposer.b) {
                    try {
                        Job job = recomposer.c;
                        cancellableContinuationImpl = null;
                        if (job != null) {
                            recomposer.s.setValue(Recomposer.State.g);
                            if (recomposer.p) {
                                cancellableContinuationImpl2 = recomposer.o;
                                if (cancellableContinuationImpl2 != null) {
                                }
                                recomposer.o = null;
                                job.L0(new Function1<Throwable, Unit>() { // from class: androidx.compose.runtime.Recomposer$effectJob$1$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object i(Object obj2) {
                                        Throwable th2 = (Throwable) obj2;
                                        Recomposer recomposer2 = recomposer;
                                        Object obj3 = recomposer2.b;
                                        Throwable th3 = th;
                                        synchronized (obj3) {
                                            if (th3 == null) {
                                                th3 = null;
                                            } else if (th2 != null) {
                                                try {
                                                    if (th2 instanceof CancellationException) {
                                                        th2 = null;
                                                    }
                                                    if (th2 != null) {
                                                        kotlin.ExceptionsKt.a(th3, th2);
                                                    }
                                                } catch (Throwable th4) {
                                                    throw th4;
                                                }
                                            }
                                            recomposer2.d = th3;
                                            recomposer2.s.setValue(Recomposer.State.f);
                                        }
                                        return Unit.a;
                                    }
                                });
                                cancellableContinuationImpl = cancellableContinuationImpl2;
                            } else {
                                job.i(cancellationExceptionA);
                            }
                            cancellableContinuationImpl2 = null;
                            recomposer.o = null;
                            job.L0(new Function1<Throwable, Unit>() { // from class: androidx.compose.runtime.Recomposer$effectJob$1$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj2) {
                                    Throwable th2 = (Throwable) obj2;
                                    Recomposer recomposer2 = recomposer;
                                    Object obj3 = recomposer2.b;
                                    Throwable th3 = th;
                                    synchronized (obj3) {
                                        if (th3 == null) {
                                            th3 = null;
                                        } else if (th2 != null) {
                                            try {
                                                if (th2 instanceof CancellationException) {
                                                    th2 = null;
                                                }
                                                if (th2 != null) {
                                                    kotlin.ExceptionsKt.a(th3, th2);
                                                }
                                            } catch (Throwable th4) {
                                                throw th4;
                                            }
                                        }
                                        recomposer2.d = th3;
                                        recomposer2.s.setValue(Recomposer.State.f);
                                    }
                                    return Unit.a;
                                }
                            });
                            cancellableContinuationImpl = cancellableContinuationImpl2;
                        } else {
                            recomposer.d = cancellationExceptionA;
                            recomposer.s.setValue(Recomposer.State.f);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (cancellableContinuationImpl != null) {
                    cancellableContinuationImpl.resumeWith(Unit.a);
                }
                return Unit.a;
            }
        });
        this.t = jobImpl;
        this.u = coroutineContext.G(broadcastFrameClock).G(jobImpl);
        this.v = new RecomposerInfoImpl();
    }

    public static final void D(ArrayList arrayList, Recomposer recomposer, CompositionImpl compositionImpl) {
        arrayList.clear();
        synchronized (recomposer.b) {
            Iterator it = recomposer.j.iterator();
            while (it.hasNext()) {
                MovableContentStateReference movableContentStateReference = (MovableContentStateReference) it.next();
                if (movableContentStateReference.c.equals(compositionImpl)) {
                    arrayList.add(movableContentStateReference);
                    it.remove();
                }
            }
        }
    }

    public static final ControlledComposition t(Recomposer recomposer, ControlledComposition controlledComposition, IdentityArraySet identityArraySet) {
        recomposer.getClass();
        if (controlledComposition.n() || controlledComposition.getX()) {
            return null;
        }
        LinkedHashSet linkedHashSet = recomposer.n;
        if (linkedHashSet != null && linkedHashSet.contains(controlledComposition)) {
            return null;
        }
        MutableSnapshot mutableSnapshotE = Snapshot.Companion.e(new Recomposer$readObserverOf$1(controlledComposition), new Recomposer$writeObserverOf$1(controlledComposition, identityArraySet));
        try {
            Snapshot snapshotJ = mutableSnapshotE.j();
            if (identityArraySet != null) {
                try {
                    if (identityArraySet.e()) {
                        controlledComposition.j(new Recomposer$performRecompose$1$1(controlledComposition, identityArraySet));
                    }
                } catch (Throwable th) {
                    Snapshot.p(snapshotJ);
                    throw th;
                }
            }
            boolean zT = controlledComposition.t();
            Snapshot.p(snapshotJ);
            v(mutableSnapshotE);
            if (zT) {
                return controlledComposition;
            }
            return null;
        } catch (Throwable th2) {
            v(mutableSnapshotE);
            throw th2;
        }
    }

    public static final boolean u(Recomposer recomposer) {
        List listA;
        synchronized (recomposer.b) {
            boolean z = true;
            if (recomposer.g.isEmpty()) {
                if (recomposer.h.isEmpty() && !recomposer.y()) {
                    z = false;
                }
                return z;
            }
            IdentityArraySet identityArraySet = recomposer.g;
            recomposer.g = new IdentityArraySet();
            synchronized (recomposer.b) {
                listA = recomposer.A();
            }
            try {
                int size = listA.size();
                for (int i = 0; i < size; i++) {
                    ((ControlledComposition) listA.get(i)).k(identityArraySet);
                    if (((State) recomposer.s.getValue()).compareTo(State.g) <= 0) {
                        break;
                    }
                }
                recomposer.g = new IdentityArraySet();
                synchronized (recomposer.b) {
                    if (recomposer.x() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    if (recomposer.h.isEmpty() && !recomposer.y()) {
                        z = false;
                    }
                }
                return z;
            } catch (Throwable th) {
                synchronized (recomposer.b) {
                    recomposer.g.b(identityArraySet);
                    throw th;
                }
            }
        }
    }

    public static void v(MutableSnapshot mutableSnapshot) {
        try {
            if (mutableSnapshot.v() instanceof SnapshotApplyResult.Failure) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
            mutableSnapshot.c();
        } catch (Throwable th) {
            mutableSnapshot.c();
            throw th;
        }
    }

    public final List A() {
        List arrayList = this.f;
        if (arrayList == null) {
            ArrayList arrayList2 = this.e;
            arrayList = arrayList2.isEmpty() ? EmptyList.f : new ArrayList(arrayList2);
            this.f = arrayList;
        }
        return arrayList;
    }

    public final Object B(SuspendLambda suspendLambda) {
        Object objP = FlowKt.p(this.s, new Recomposer$join$2(2, null), suspendLambda);
        return objP == CoroutineSingletons.f ? objP : Unit.a;
    }

    public final void C(CompositionImpl compositionImpl) {
        synchronized (this.b) {
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((MovableContentStateReference) arrayList.get(i)).c.equals(compositionImpl)) {
                    ArrayList arrayList2 = new ArrayList();
                    D(arrayList2, this, compositionImpl);
                    while (!arrayList2.isEmpty()) {
                        E(arrayList2, null);
                        D(arrayList2, this, compositionImpl);
                    }
                    return;
                }
            }
        }
    }

    public final List E(List list, IdentityArraySet identityArraySet) {
        ArrayList arrayList;
        Object objT;
        HashMap map = new HashMap(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object obj = list.get(i);
            CompositionImpl compositionImpl = ((MovableContentStateReference) obj).c;
            Object arrayList2 = map.get(compositionImpl);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(compositionImpl, arrayList2);
            }
            ((ArrayList) arrayList2).add(obj);
        }
        for (Map.Entry entry : map.entrySet()) {
            ControlledComposition controlledComposition = (ControlledComposition) entry.getKey();
            List list2 = (List) entry.getValue();
            ComposerKt.g(!controlledComposition.n());
            MutableSnapshot mutableSnapshotE = Snapshot.Companion.e(new Recomposer$readObserverOf$1(controlledComposition), new Recomposer$writeObserverOf$1(controlledComposition, identityArraySet));
            try {
                Snapshot snapshotJ = mutableSnapshotE.j();
                try {
                    synchronized (this.b) {
                        arrayList = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            MovableContentStateReference movableContentStateReference = (MovableContentStateReference) list2.get(i2);
                            LinkedHashMap linkedHashMap = this.k;
                            MovableContent movableContent = movableContentStateReference.a;
                            List list3 = (List) linkedHashMap.get(movableContent);
                            if (list3 != null) {
                                objT = CollectionsKt.T(list3);
                                if (list3.isEmpty()) {
                                    linkedHashMap.remove(movableContent);
                                }
                            } else {
                                objT = null;
                            }
                            arrayList.add(new Pair(movableContentStateReference, objT));
                        }
                    }
                    controlledComposition.d(arrayList);
                    Snapshot.p(snapshotJ);
                    v(mutableSnapshotE);
                } catch (Throwable th) {
                    Snapshot.p(snapshotJ);
                    throw th;
                }
            } catch (Throwable th2) {
                v(mutableSnapshotE);
                throw th2;
            }
        }
        return CollectionsKt.k0(map.keySet());
    }

    public final void F(Exception exc, CompositionImpl compositionImpl) throws Exception {
        if (!((Boolean) x.get()).booleanValue() || (exc instanceof ComposeRuntimeError)) {
            synchronized (this.b) {
                RecomposerErrorState recomposerErrorState = this.q;
                if (recomposerErrorState != null) {
                    throw recomposerErrorState.a;
                }
                this.q = new RecomposerErrorState(exc);
            }
            throw exc;
        }
        synchronized (this.b) {
            try {
                Lazy lazy = ActualAndroid_androidKt.a;
                Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", exc);
                this.i.clear();
                this.h.clear();
                this.g = new IdentityArraySet();
                this.j.clear();
                this.k.clear();
                this.l.clear();
                this.q = new RecomposerErrorState(exc);
                if (compositionImpl != null) {
                    ArrayList arrayList = this.m;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        this.m = arrayList;
                    }
                    if (!arrayList.contains(compositionImpl)) {
                        arrayList.add(compositionImpl);
                    }
                    this.e.remove(compositionImpl);
                    this.f = null;
                }
                x();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object G(SuspendLambda suspendLambda) throws Throwable {
        Object objF = BuildersKt.f(this.a, new Recomposer$recompositionRunner$2(this, new Recomposer$runRecomposeAndApplyChanges$2(this, null), MonotonicFrameClockKt.a(suspendLambda.getJ()), null), suspendLambda);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        Unit unit = Unit.a;
        if (objF != coroutineSingletons) {
            objF = unit;
        }
        return objF == coroutineSingletons ? objF : unit;
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final void a(CompositionImpl compositionImpl, ComposableLambdaImpl composableLambdaImpl) throws Exception {
        boolean z = compositionImpl.w.E;
        try {
            MutableSnapshot mutableSnapshotE = Snapshot.Companion.e(new Recomposer$readObserverOf$1(compositionImpl), new Recomposer$writeObserverOf$1(compositionImpl, null));
            try {
                Snapshot snapshotJ = mutableSnapshotE.j();
                try {
                    compositionImpl.y(composableLambdaImpl);
                    Snapshot.p(snapshotJ);
                    v(mutableSnapshotE);
                    if (!z) {
                        SnapshotKt.j().m();
                    }
                    synchronized (this.b) {
                        if (((State) this.s.getValue()).compareTo(State.g) > 0 && !A().contains(compositionImpl)) {
                            this.e.add(compositionImpl);
                            this.f = null;
                        }
                    }
                    try {
                        C(compositionImpl);
                        try {
                            compositionImpl.l();
                            compositionImpl.g();
                            if (z) {
                                return;
                            }
                            SnapshotKt.j().m();
                        } catch (Exception e) {
                            F(e, null);
                        }
                    } catch (Exception e2) {
                        F(e2, compositionImpl);
                    }
                } catch (Throwable th) {
                    Snapshot.p(snapshotJ);
                    throw th;
                }
            } catch (Throwable th2) {
                v(mutableSnapshotE);
                throw th2;
            }
        } catch (Exception e3) {
            F(e3, compositionImpl);
        }
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final void b(MovableContentStateReference movableContentStateReference) {
        synchronized (this.b) {
            LinkedHashMap linkedHashMap = this.k;
            MovableContent movableContent = movableContentStateReference.a;
            Object arrayList = linkedHashMap.get(movableContent);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(movableContent, arrayList);
            }
            ((List) arrayList).add(movableContentStateReference);
        }
    }

    @Override // androidx.compose.runtime.CompositionContext
    /* JADX INFO: renamed from: d */
    public final boolean getB() {
        return false;
    }

    @Override // androidx.compose.runtime.CompositionContext
    /* JADX INFO: renamed from: e */
    public final boolean getC() {
        return false;
    }

    @Override // androidx.compose.runtime.CompositionContext
    /* JADX INFO: renamed from: g */
    public final int getA() {
        return 1000;
    }

    @Override // androidx.compose.runtime.CompositionContext
    /* JADX INFO: renamed from: h, reason: from getter */
    public final CoroutineContext getU() {
        return this.u;
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final void j(MovableContentStateReference movableContentStateReference) {
        CancellableContinuation cancellableContinuationX;
        synchronized (this.b) {
            this.j.add(movableContentStateReference);
            cancellableContinuationX = x();
        }
        if (cancellableContinuationX != null) {
            ((CancellableContinuationImpl) cancellableContinuationX).resumeWith(Unit.a);
        }
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final void k(CompositionImpl compositionImpl) {
        CancellableContinuation cancellableContinuationX;
        synchronized (this.b) {
            if (this.h.contains(compositionImpl)) {
                cancellableContinuationX = null;
            } else {
                this.h.add(compositionImpl);
                cancellableContinuationX = x();
            }
        }
        if (cancellableContinuationX != null) {
            ((CancellableContinuationImpl) cancellableContinuationX).resumeWith(Unit.a);
        }
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final void l(MovableContentStateReference movableContentStateReference, MovableContentState movableContentState) {
        synchronized (this.b) {
            this.l.put(movableContentStateReference, movableContentState);
        }
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final MovableContentState m(MovableContentStateReference movableContentStateReference) {
        MovableContentState movableContentState;
        synchronized (this.b) {
            movableContentState = (MovableContentState) this.l.remove(movableContentStateReference);
        }
        return movableContentState;
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final void p(CompositionImpl compositionImpl) {
        synchronized (this.b) {
            try {
                LinkedHashSet linkedHashSet = this.n;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.n = linkedHashSet;
                }
                linkedHashSet.add(compositionImpl);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final void s(CompositionImpl compositionImpl) {
        synchronized (this.b) {
            this.e.remove(compositionImpl);
            this.f = null;
            this.h.remove(compositionImpl);
            this.i.remove(compositionImpl);
        }
    }

    public final void w() {
        synchronized (this.b) {
            if (((State) this.s.getValue()).compareTo(State.j) >= 0) {
                this.s.setValue(State.g);
            }
        }
        this.t.i(null);
    }

    public final CancellableContinuation x() throws DispatchException {
        MutableStateFlow mutableStateFlow = this.s;
        int iCompareTo = ((State) mutableStateFlow.getValue()).compareTo(State.g);
        ArrayList arrayList = this.j;
        ArrayList arrayList2 = this.i;
        ArrayList arrayList3 = this.h;
        if (iCompareTo <= 0) {
            this.e.clear();
            this.f = EmptyList.f;
            this.g = new IdentityArraySet();
            arrayList3.clear();
            arrayList2.clear();
            arrayList.clear();
            this.m = null;
            CancellableContinuationImpl cancellableContinuationImpl = this.o;
            if (cancellableContinuationImpl != null) {
                cancellableContinuationImpl.b(null);
            }
            this.o = null;
            this.q = null;
            return null;
        }
        RecomposerErrorState recomposerErrorState = this.q;
        State state = State.k;
        State state2 = State.h;
        if (recomposerErrorState == null) {
            if (this.c == null) {
                this.g = new IdentityArraySet();
                arrayList3.clear();
                if (y()) {
                    state2 = State.i;
                }
            } else {
                state2 = (arrayList3.isEmpty() && !this.g.e() && arrayList2.isEmpty() && arrayList.isEmpty() && !y()) ? State.j : state;
            }
        }
        mutableStateFlow.setValue(state2);
        if (state2 != state) {
            return null;
        }
        CancellableContinuationImpl cancellableContinuationImpl2 = this.o;
        this.o = null;
        return cancellableContinuationImpl2;
    }

    public final boolean y() {
        boolean zIsEmpty;
        if (this.r) {
            return false;
        }
        BroadcastFrameClock broadcastFrameClock = this.a;
        synchronized (broadcastFrameClock.g) {
            zIsEmpty = broadcastFrameClock.i.isEmpty();
        }
        return !zIsEmpty;
    }

    public final boolean z() {
        boolean z;
        synchronized (this.b) {
            z = this.g.e() || !this.h.isEmpty() || y();
        }
        return z;
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final void n(Set set) {
    }
}
