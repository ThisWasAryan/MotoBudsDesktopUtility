package kotlinx.coroutines.selects;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.h9;
import defpackage.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancelHandler;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0011\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004:\u0001\bR\u0011\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¨\u0006\t"}, d2 = {"Lkotlinx/coroutines/selects/SelectImplementation;", "R", "Lkotlinx/coroutines/CancelHandler;", "Lkotlinx/coroutines/selects/SelectBuilder;", "Lkotlinx/coroutines/selects/SelectInstanceInternal;", "Lkotlinx/atomicfu/AtomicRef;", "", "state", "ClauseData", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@PublishedApi
@SourceDebugExtension
public class SelectImplementation<R> implements CancelHandler, SelectBuilder<R>, SelectInstanceInternal<R> {
    public static final /* synthetic */ AtomicReferenceFieldUpdater k = AtomicReferenceFieldUpdater.newUpdater(SelectImplementation.class, Object.class, "state$volatile");
    public final CoroutineContext f;
    public Object h;
    private volatile /* synthetic */ Object state$volatile = SelectKt.b;
    public ArrayList g = new ArrayList(2);
    public int i = -1;
    public Object j = SelectKt.e;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/coroutines/selects/SelectImplementation$ClauseData;", "", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class ClauseData {
        public final Object a;
        public final Function3 b;
        public final Function3 c;
        public final Object d;
        public final SuspendLambda e;
        public final Function3 f;
        public Object g;
        public int h = -1;

        public ClauseData(Object obj, Function3 function3, Function3 function4, Symbol symbol, SuspendLambda suspendLambda, Function3 function5) {
            this.a = obj;
            this.b = function3;
            this.c = function4;
            this.d = symbol;
            this.e = suspendLambda;
            this.f = function5;
        }

        public final void a() {
            Object obj = this.g;
            if (obj instanceof Segment) {
                ((Segment) obj).h(this.h, SelectImplementation.this.f);
                return;
            }
            DisposableHandle disposableHandle = obj instanceof DisposableHandle ? (DisposableHandle) obj : null;
            if (disposableHandle != null) {
                disposableHandle.b();
            }
        }
    }

    public SelectImplementation(CoroutineContext coroutineContext) {
        this.f = coroutineContext;
    }

    @Override // kotlinx.coroutines.selects.SelectInstance
    public final void a(DisposableHandle disposableHandle) {
        this.h = disposableHandle;
    }

    @Override // kotlinx.coroutines.selects.SelectInstance
    public final boolean b(Object obj, Object obj2) {
        return l(obj, obj2) == 0;
    }

    @Override // kotlinx.coroutines.Waiter
    public final void c(Segment segment, int i) {
        this.h = segment;
        this.i = i;
    }

    @Override // kotlinx.coroutines.CancelHandler
    public final void d(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == SelectKt.c) {
                return;
            }
            Symbol symbol = SelectKt.d;
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, symbol)) {
                    ArrayList arrayList = this.g;
                    if (arrayList == null) {
                        return;
                    }
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        ((ClauseData) obj2).a();
                    }
                    this.j = SelectKt.e;
                    this.g = null;
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    @Override // kotlinx.coroutines.selects.SelectInstance
    public final void e(Object obj) {
        this.j = obj;
    }

    public final Object f(ContinuationImpl continuationImpl) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k;
        Object obj = atomicReferenceFieldUpdater.get(this);
        obj.getClass();
        ClauseData clauseData = (ClauseData) obj;
        Object obj2 = clauseData.d;
        Object obj3 = this.j;
        ArrayList arrayList = this.g;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj4 = arrayList.get(i);
                i++;
                ClauseData clauseData2 = (ClauseData) obj4;
                if (clauseData2 != clauseData) {
                    clauseData2.a();
                }
            }
            atomicReferenceFieldUpdater.set(this, SelectKt.c);
            this.j = SelectKt.e;
            this.g = null;
        }
        Object objG = clauseData.c.g(clauseData.a, obj2, obj3);
        Continuation continuation = clauseData.e;
        return obj2 == SelectKt.f ? ((Function1) continuation).i(continuationImpl) : ((Function2) continuation).invoke(objG, continuationImpl);
    }

    public Object g(Continuation continuation) {
        return k.get(this) instanceof ClauseData ? f((ContinuationImpl) continuation) : h((ContinuationImpl) continuation);
    }

    @Override // kotlinx.coroutines.selects.SelectInstance
    /* JADX INFO: renamed from: getContext, reason: from getter */
    public final CoroutineContext getF() {
        return this.f;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(ContinuationImpl continuationImpl) {
        SelectImplementation$doSelectSuspend$1 selectImplementation$doSelectSuspend$1;
        Object obj;
        if (continuationImpl instanceof SelectImplementation$doSelectSuspend$1) {
            selectImplementation$doSelectSuspend$1 = (SelectImplementation$doSelectSuspend$1) continuationImpl;
            int i = selectImplementation$doSelectSuspend$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                selectImplementation$doSelectSuspend$1.k = i - Integer.MIN_VALUE;
            } else {
                selectImplementation$doSelectSuspend$1 = new SelectImplementation$doSelectSuspend$1(this, continuationImpl);
            }
        } else {
            selectImplementation$doSelectSuspend$1 = new SelectImplementation$doSelectSuspend$1(this, continuationImpl);
        }
        Object obj2 = selectImplementation$doSelectSuspend$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = selectImplementation$doSelectSuspend$1.k;
        if (i2 == 0) {
            ResultKt.b(obj2);
            selectImplementation$doSelectSuspend$1.k = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt.b(selectImplementation$doSelectSuspend$1));
            cancellableContinuationImpl.r();
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k;
                Object obj3 = atomicReferenceFieldUpdater.get(this);
                Symbol symbol = SelectKt.b;
                obj = Unit.a;
                if (obj3 == symbol) {
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, cancellableContinuationImpl)) {
                            cancellableContinuationImpl.u(this);
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj3);
                } else {
                    if (!(obj3 instanceof List)) {
                        if (!(obj3 instanceof ClauseData)) {
                            j.B(obj3, "unexpected state: ");
                            return null;
                        }
                        ClauseData clauseData = (ClauseData) obj3;
                        Object obj4 = this.j;
                        Function3 function3 = clauseData.f;
                        cancellableContinuationImpl.p(obj, function3 != null ? (Function3) function3.g(this, clauseData.d, obj4) : null);
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, symbol)) {
                            Iterator it = ((Iterable) obj3).iterator();
                            while (it.hasNext()) {
                                ClauseData clauseDataI = i(it.next());
                                clauseDataI.getClass();
                                clauseDataI.g = null;
                                clauseDataI.h = -1;
                                k(clauseDataI, true);
                            }
                            break;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj3);
                }
            }
            Object objQ = cancellableContinuationImpl.q();
            if (objQ == CoroutineSingletons.f) {
                obj = objQ;
            }
            if (obj != coroutineSingletons) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ResultKt.b(obj2);
                return obj2;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj2);
        selectImplementation$doSelectSuspend$1.k = 2;
        Object objF = f(selectImplementation$doSelectSuspend$1);
        return objF == coroutineSingletons ? coroutineSingletons : objF;
    }

    public final ClauseData i(Object obj) {
        Object obj2;
        ArrayList arrayList = this.g;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        do {
            if (i >= size) {
                obj2 = null;
                break;
            }
            obj2 = arrayList.get(i);
            i++;
        } while (((ClauseData) obj2).a != obj);
        ClauseData clauseData = (ClauseData) obj2;
        if (clauseData != null) {
            return clauseData;
        }
        h9.y(obj, " is not found", "Clause with object ");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void j(SelectClause1 selectClause1, Function2 function2) {
        k(new ClauseData(selectClause1.getA(), selectClause1.getB(), selectClause1.getC(), null, (SuspendLambda) function2, selectClause1.c()), false);
    }

    public final void k(ClauseData clauseData, boolean z) {
        Object obj = clauseData.a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k;
        if (atomicReferenceFieldUpdater.get(this) instanceof ClauseData) {
            return;
        }
        if (!z) {
            ArrayList arrayList = this.g;
            arrayList.getClass();
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    if (((ClauseData) obj2).a == obj) {
                        h9.g(e3.h(obj, "Cannot use select clauses on the same object: "));
                        return;
                    }
                }
            }
        }
        clauseData.b.g(obj, this, clauseData.d);
        if (this.j != SelectKt.e) {
            atomicReferenceFieldUpdater.set(this, clauseData);
            return;
        }
        if (!z) {
            ArrayList arrayList2 = this.g;
            arrayList2.getClass();
            arrayList2.add(clauseData);
        }
        clauseData.g = this.h;
        clauseData.h = this.i;
        this.h = null;
        this.i = -1;
    }

    public final int l(Object obj, Object obj2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (!(obj3 instanceof CancellableContinuation)) {
                if (Intrinsics.a(obj3, SelectKt.c) || (obj3 instanceof ClauseData)) {
                    return 3;
                }
                if (Intrinsics.a(obj3, SelectKt.d)) {
                    return 2;
                }
                if (Intrinsics.a(obj3, SelectKt.b)) {
                    List listG = CollectionsKt.G(obj);
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, listG)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj3) {
                        }
                    }
                    return 1;
                }
                if (!(obj3 instanceof List)) {
                    j.B(obj3, "Unexpected state: ");
                    return 0;
                }
                ArrayList arrayListO = CollectionsKt.O(obj, (Collection) obj3);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, arrayListO)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj3) {
                    }
                }
                return 1;
            }
            ClauseData clauseDataI = i(obj);
            if (clauseDataI != null) {
                Function3 function3 = clauseDataI.f;
                Function3 function4 = function3 != null ? (Function3) function3.g(this, clauseDataI.d, obj2) : null;
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, clauseDataI)) {
                        CancellableContinuation cancellableContinuation = (CancellableContinuation) obj3;
                        this.j = obj2;
                        Function3 function5 = SelectKt.a;
                        Symbol symbolM = cancellableContinuation.m(Unit.a, function4);
                        if (symbolM == null) {
                            this.j = SelectKt.e;
                            return 2;
                        }
                        cancellableContinuation.x(symbolM);
                        return 0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj3);
            } else {
                continue;
            }
        }
    }
}
