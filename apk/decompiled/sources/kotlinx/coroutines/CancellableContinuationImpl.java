package kotlinx.coroutines;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.i1;
import defpackage.j;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.DispatchedContinuationKt;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0011\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\u00060\u0004j\u0002`\u00052\u00020\u0006R\u000b\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004R\u0013\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0002X\u0082\u0004R\u0013\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\t8\u0002X\u0082\u0004¨\u0006\u000e"}, d2 = {"Lkotlinx/coroutines/CancellableContinuationImpl;", "T", "Lkotlinx/coroutines/DispatchedTask;", "Lkotlinx/coroutines/CancellableContinuation;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/Waiter;", "Lkotlinx/atomicfu/AtomicInt;", "_decisionAndIndex", "Lkotlinx/atomicfu/AtomicRef;", "", "_state", "Lkotlinx/coroutines/DisposableHandle;", "_parentHandle", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@PublishedApi
@SourceDebugExtension
public class CancellableContinuationImpl<T> extends DispatchedTask<T> implements CancellableContinuation<T>, CoroutineStackFrame, Waiter {
    public static final /* synthetic */ AtomicIntegerFieldUpdater k = AtomicIntegerFieldUpdater.newUpdater(CancellableContinuationImpl.class, "_decisionAndIndex$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater l = AtomicReferenceFieldUpdater.newUpdater(CancellableContinuationImpl.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater m = AtomicReferenceFieldUpdater.newUpdater(CancellableContinuationImpl.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final Continuation i;
    public final CoroutineContext j;

    public CancellableContinuationImpl(int i, Continuation continuation) {
        super(i);
        this.i = continuation;
        this.j = continuation.getG();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = Active.f;
    }

    public static Object E(NotCompleted notCompleted, Object obj, int i, Function3 function3) {
        if (obj instanceof CompletedExceptionally) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (function3 != null || (notCompleted instanceof CancelHandler)) {
            return new CompletedContinuation(obj, notCompleted instanceof CancelHandler ? (CancelHandler) notCompleted : null, function3, (Throwable) null, 16);
        }
        return obj;
    }

    public static void y(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    public final void A() throws DispatchException {
        Continuation continuation = this.i;
        Throwable th = null;
        DispatchedContinuation dispatchedContinuation = continuation instanceof DispatchedContinuation ? (DispatchedContinuation) continuation : null;
        if (dispatchedContinuation != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = DispatchedContinuation.m;
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(dispatchedContinuation);
                Symbol symbol = DispatchedContinuationKt.b;
                if (obj != symbol) {
                    if (!(obj instanceof Throwable)) {
                        j.B(obj, "Inconsistent state ");
                        return;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(dispatchedContinuation, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(dispatchedContinuation) != obj) {
                            j.x("Failed requirement.");
                            return;
                        }
                    }
                    th = (Throwable) obj;
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(dispatchedContinuation, symbol, this)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(dispatchedContinuation) == symbol);
            }
            if (th == null) {
                return;
            }
            l();
            b(th);
        }
    }

    public final void B(Object obj, Function1 function1) throws DispatchException {
        C(obj, this.h, new i1(2, function1));
    }

    public final void C(Object obj, int i, Function3 function3) throws DispatchException {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof NotCompleted)) {
                if (obj2 instanceof CancelledContinuation) {
                    CancelledContinuation cancelledContinuation = (CancelledContinuation) obj2;
                    if (CancelledContinuation.c.compareAndSet(cancelledContinuation, 0, 1)) {
                        if (function3 != null) {
                            j(function3, cancelledContinuation.a, obj);
                            return;
                        }
                        return;
                    }
                }
                j.B(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object objE = E((NotCompleted) obj2, obj, i, function3);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objE)) {
                    if (!w()) {
                        l();
                    }
                    n(i);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    public final void D(CoroutineDispatcher coroutineDispatcher, Object obj) throws DispatchException {
        Continuation continuation = this.i;
        DispatchedContinuation dispatchedContinuation = continuation instanceof DispatchedContinuation ? (DispatchedContinuation) continuation : null;
        C(obj, (dispatchedContinuation != null ? dispatchedContinuation.i : null) == coroutineDispatcher ? 4 : this.h, null);
    }

    public final Symbol F(Object obj, Function3 function3) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof NotCompleted)) {
                return null;
            }
            Object objE = E((NotCompleted) obj2, obj, this.h, function3);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objE)) {
                    boolean zW = w();
                    Symbol symbol = CancellableContinuationImplKt.a;
                    if (!zW) {
                        l();
                    }
                    return symbol;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // kotlinx.coroutines.DispatchedTask
    public final void a(CancellationException cancellationException) {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof NotCompleted) {
                j.m("Not completed");
                return;
            }
            if (obj instanceof CompletedExceptionally) {
                return;
            }
            if (!(obj instanceof CompletedContinuation)) {
                cancellationException2 = cancellationException;
                CompletedContinuation completedContinuation = new CompletedContinuation(obj, (CancelHandler) null, (Function3) null, cancellationException2, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, completedContinuation)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            CompletedContinuation completedContinuation2 = (CompletedContinuation) obj;
            if (completedContinuation2.e != null) {
                j.m("Must be called at most once");
                return;
            }
            CompletedContinuation completedContinuationA = CompletedContinuation.a(completedContinuation2, null, cancellationException, 15);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, completedContinuationA)) {
                    CancelHandler cancelHandler = completedContinuation2.b;
                    if (cancelHandler != null) {
                        i(cancelHandler, cancellationException);
                    }
                    Function3 function3 = completedContinuation2.c;
                    if (function3 != null) {
                        j(function3, cancellationException, completedContinuation2.a);
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
            cancellationException2 = cancellationException;
            cancellationException = cancellationException2;
        }
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public final boolean b(Throwable th) throws DispatchException {
        Throwable cancellationException;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof NotCompleted)) {
                return false;
            }
            boolean z = (obj instanceof CancelHandler) || (obj instanceof Segment);
            if (th == null) {
                cancellationException = new CancellationException("Continuation " + this + " was cancelled normally");
            } else {
                cancellationException = th;
            }
            CancelledContinuation cancelledContinuation = new CancelledContinuation(cancellationException, z);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, cancelledContinuation)) {
                    NotCompleted notCompleted = (NotCompleted) obj;
                    if (notCompleted instanceof CancelHandler) {
                        i((CancelHandler) obj, th);
                    } else if (notCompleted instanceof Segment) {
                        k((Segment) obj, th);
                    }
                    if (!w()) {
                        l();
                    }
                    n(this.h);
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    @Override // kotlinx.coroutines.Waiter
    public final void c(Segment segment, int i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = k;
            i2 = atomicIntegerFieldUpdater.get(this);
            if ((i2 & 536870911) != 536870911) {
                j.m("invokeOnCancellation should be called at most once");
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, ((i2 >> 29) << 29) + i));
        u(segment);
    }

    @Override // kotlinx.coroutines.DispatchedTask
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Continuation getI() {
        return this.i;
    }

    @Override // kotlinx.coroutines.DispatchedTask
    public final Throwable e(Object obj) {
        Throwable thE = super.e(obj);
        if (thE != null) {
            return thE;
        }
        return null;
    }

    @Override // kotlinx.coroutines.DispatchedTask
    public final Object f(Object obj) {
        return obj instanceof CompletedContinuation ? ((CompletedContinuation) obj).a : obj;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.i;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    /* JADX INFO: renamed from: getContext, reason: from getter */
    public final CoroutineContext getG() {
        return this.j;
    }

    @Override // kotlinx.coroutines.DispatchedTask
    public final Object h() {
        return l.get(this);
    }

    public final void i(CancelHandler cancelHandler, Throwable th) {
        try {
            cancelHandler.d(th);
        } catch (Throwable th2) {
            CoroutineExceptionHandlerKt.a(new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2), this.j);
        }
    }

    public final void j(Function3 function3, Throwable th, Object obj) {
        CoroutineContext coroutineContext = this.j;
        try {
            function3.g(th, obj, coroutineContext);
        } catch (Throwable th2) {
            CoroutineExceptionHandlerKt.a(new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th2), coroutineContext);
        }
    }

    public final void k(Segment segment, Throwable th) {
        CoroutineContext coroutineContext = this.j;
        int i = k.get(this) & 536870911;
        if (i == 536870911) {
            j.m("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            segment.h(i, coroutineContext);
        } catch (Throwable th2) {
            CoroutineExceptionHandlerKt.a(new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2), coroutineContext);
        }
    }

    public final void l() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m;
        DisposableHandle disposableHandle = (DisposableHandle) atomicReferenceFieldUpdater.get(this);
        if (disposableHandle == null) {
            return;
        }
        disposableHandle.b();
        atomicReferenceFieldUpdater.set(this, NonDisposableHandle.f);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public final Symbol m(Object obj, Function3 function3) {
        return F(obj, function3);
    }

    public final void n(int i) throws DispatchException {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = k;
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 != 1) {
                    j.m("Already resumed");
                    return;
                }
                boolean z = i == 4;
                Continuation continuation = this.i;
                if (!z && (continuation instanceof DispatchedContinuation)) {
                    boolean z2 = i == 1 || i == 2;
                    int i4 = this.h;
                    if (z2 == (i4 == 1 || i4 == 2)) {
                        DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuation;
                        CoroutineDispatcher coroutineDispatcher = dispatchedContinuation.i;
                        CoroutineContext j = dispatchedContinuation.j.getG();
                        if (DispatchedContinuationKt.c(coroutineDispatcher, j)) {
                            DispatchedContinuationKt.b(coroutineDispatcher, j, this);
                            return;
                        }
                        EventLoop eventLoopA = ThreadLocalEventLoop.a();
                        if (eventLoopA.h >= 4294967296L) {
                            eventLoopA.f1(this);
                            return;
                        }
                        eventLoopA.A1(true);
                        try {
                            DispatchedTaskKt.a(this, continuation, true);
                            do {
                            } while (eventLoopA.K1());
                        } catch (Throwable th) {
                            try {
                                g(th);
                            } finally {
                                eventLoopA.T0(true);
                            }
                        }
                        return;
                    }
                }
                DispatchedTaskKt.a(this, continuation, z);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 1073741824 + (536870911 & i2)));
    }

    public Throwable o(JobSupport jobSupport) {
        return jobSupport.R();
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public final void p(Object obj, Function3 function3) {
        C(obj, this.h, function3);
    }

    public final Object q() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        Job job;
        boolean zW = w();
        do {
            atomicIntegerFieldUpdater = k;
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 != 2) {
                    j.m("Already suspended");
                    return null;
                }
                if (zW) {
                    A();
                }
                Object obj = l.get(this);
                if (obj instanceof CompletedExceptionally) {
                    throw ((CompletedExceptionally) obj).a;
                }
                int i3 = this.h;
                if ((i3 != 1 && i3 != 2) || (job = (Job) this.j.F(Job.Key.f)) == null || job.a()) {
                    return f(obj);
                }
                CancellationException cancellationExceptionR = job.R();
                a(cancellationExceptionR);
                throw cancellationExceptionR;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 536870912 + (536870911 & i)));
        if (((DisposableHandle) m.get(this)) == null) {
            s();
        }
        if (zW) {
            A();
        }
        return CoroutineSingletons.f;
    }

    public final void r() {
        DisposableHandle disposableHandleS = s();
        if (disposableHandleS == null || (l.get(this) instanceof NotCompleted)) {
            return;
        }
        disposableHandleS.b();
        m.set(this, NonDisposableHandle.f);
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Throwable thA = Result.a(obj);
        if (thA != null) {
            obj = new CompletedExceptionally(thA, false);
        }
        C(obj, this.h, null);
    }

    public final DisposableHandle s() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Job job = (Job) this.j.F(Job.Key.f);
        if (job == null) {
            return null;
        }
        DisposableHandle disposableHandleH = JobKt.h(job, true, new ChildContinuation(this));
        do {
            atomicReferenceFieldUpdater = m;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, disposableHandleH)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return disposableHandleH;
    }

    public final void t(Function1 function1) {
        u(new CancelHandler.UserSupplied(function1));
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(z());
        sb.append('(');
        sb.append(DebugStringsKt.b(this.i));
        sb.append("){");
        Object obj = l.get(this);
        if (obj instanceof NotCompleted) {
            str = "Active";
        } else {
            str = obj instanceof CancelledContinuation ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(DebugStringsKt.a(this));
        return sb.toString();
    }

    public final void u(NotCompleted notCompleted) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof Active) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, notCompleted)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            if ((obj instanceof CancelHandler) || (obj instanceof Segment)) {
                y(notCompleted, obj);
                throw null;
            }
            if (obj instanceof CompletedExceptionally) {
                CompletedExceptionally completedExceptionally = (CompletedExceptionally) obj;
                if (!CompletedExceptionally.b.compareAndSet(completedExceptionally, 0, 1)) {
                    y(notCompleted, obj);
                    throw null;
                }
                if (obj instanceof CancelledContinuation) {
                    Throwable th = completedExceptionally.a;
                    if (notCompleted instanceof CancelHandler) {
                        i((CancelHandler) notCompleted, th);
                        return;
                    } else {
                        notCompleted.getClass();
                        k((Segment) notCompleted, th);
                        return;
                    }
                }
                return;
            }
            if (!(obj instanceof CompletedContinuation)) {
                if (notCompleted instanceof Segment) {
                    return;
                }
                notCompleted.getClass();
                CompletedContinuation completedContinuation = new CompletedContinuation(obj, (CancelHandler) notCompleted, (Function3) null, (Throwable) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, completedContinuation)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            CompletedContinuation completedContinuation2 = (CompletedContinuation) obj;
            if (completedContinuation2.b != null) {
                y(notCompleted, obj);
                throw null;
            }
            if (notCompleted instanceof Segment) {
                return;
            }
            notCompleted.getClass();
            CancelHandler cancelHandler = (CancelHandler) notCompleted;
            Throwable th2 = completedContinuation2.e;
            if (th2 != null) {
                i(cancelHandler, th2);
                return;
            }
            CompletedContinuation completedContinuationA = CompletedContinuation.a(completedContinuation2, cancelHandler, null, 29);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, completedContinuationA)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                }
            }
            return;
        }
    }

    public final boolean v() {
        return l.get(this) instanceof NotCompleted;
    }

    public final boolean w() {
        if (this.h == 2) {
            return DispatchedContinuation.m.get((DispatchedContinuation) this.i) != null;
        }
        return false;
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public final void x(Object obj) throws DispatchException {
        n(this.h);
    }

    public String z() {
        return "CancellableContinuation";
    }
}
