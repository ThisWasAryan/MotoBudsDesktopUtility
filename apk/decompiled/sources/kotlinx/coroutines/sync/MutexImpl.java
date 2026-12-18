package kotlinx.coroutines.sync;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.d8;
import defpackage.h9;
import defpackage.i1;
import defpackage.j;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.selects.SelectInstanceInternal;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0006\u0007R\u0013\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0002X\u0082\u0004¨\u0006\b"}, d2 = {"Lkotlinx/coroutines/sync/MutexImpl;", "Lkotlinx/coroutines/sync/SemaphoreAndMutexImpl;", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/atomicfu/AtomicRef;", "", "owner", "CancellableContinuationWithOwner", "SelectInstanceWithOwner", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class MutexImpl extends SemaphoreAndMutexImpl implements Mutex {
    public static final /* synthetic */ AtomicReferenceFieldUpdater m = AtomicReferenceFieldUpdater.newUpdater(MutexImpl.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/coroutines/sync/MutexImpl$CancellableContinuationWithOwner;", "Lkotlinx/coroutines/CancellableContinuation;", "", "Lkotlinx/coroutines/Waiter;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class CancellableContinuationWithOwner implements CancellableContinuation<Unit>, Waiter {
        public final CancellableContinuationImpl f;

        public CancellableContinuationWithOwner(CancellableContinuationImpl cancellableContinuationImpl) {
            this.f = cancellableContinuationImpl;
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public final boolean b(Throwable th) {
            return this.f.b(th);
        }

        @Override // kotlinx.coroutines.Waiter
        public final void c(Segment segment, int i) {
            this.f.c(segment, i);
        }

        @Override // kotlin.coroutines.Continuation
        /* JADX INFO: renamed from: getContext */
        public final CoroutineContext getH() {
            return this.f.j;
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public final Symbol m(Object obj, Function3 function3) {
            MutexImpl mutexImpl = MutexImpl.this;
            i1 i1Var = new i1(mutexImpl, this);
            Symbol symbolF = this.f.F((Unit) obj, i1Var);
            if (symbolF != null) {
                MutexImpl.m.set(mutexImpl, null);
            }
            return symbolF;
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public final void p(Object obj, Function3 function3) throws DispatchException {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = MutexImpl.m;
            MutexImpl mutexImpl = MutexImpl.this;
            atomicReferenceFieldUpdater.set(mutexImpl, null);
            d8 d8Var = new d8(mutexImpl, this);
            this.f.B((Unit) obj, d8Var);
        }

        @Override // kotlin.coroutines.Continuation
        public final void resumeWith(Object obj) {
            this.f.resumeWith(obj);
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public final void x(Object obj) throws DispatchException {
            this.f.x(obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/coroutines/sync/MutexImpl$SelectInstanceWithOwner;", "Q", "Lkotlinx/coroutines/selects/SelectInstanceInternal;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class SelectInstanceWithOwner<Q> implements SelectInstanceInternal<Q> {
        public final SelectInstanceInternal f;
        public final Object g;

        public SelectInstanceWithOwner(SelectInstanceInternal selectInstanceInternal, Object obj) {
            this.f = selectInstanceInternal;
            this.g = obj;
        }

        @Override // kotlinx.coroutines.selects.SelectInstance
        public final void a(DisposableHandle disposableHandle) {
            this.f.a(disposableHandle);
        }

        @Override // kotlinx.coroutines.selects.SelectInstance
        public final boolean b(Object obj, Object obj2) {
            boolean zB = this.f.b(obj, obj2);
            if (zB) {
                MutexImpl.m.set(MutexImpl.this, this.g);
            }
            return zB;
        }

        @Override // kotlinx.coroutines.Waiter
        public final void c(Segment segment, int i) {
            this.f.c(segment, i);
        }

        @Override // kotlinx.coroutines.selects.SelectInstance
        public final void e(Object obj) {
            MutexImpl.m.set(MutexImpl.this, this.g);
            this.f.e(obj);
        }

        @Override // kotlinx.coroutines.selects.SelectInstance
        /* JADX INFO: renamed from: getContext */
        public final CoroutineContext getF() {
            return this.f.getF();
        }
    }

    public MutexImpl() {
        super(1);
        this.owner$volatile = MutexKt.a;
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public final Object a(Continuation continuation) {
        boolean zG = g();
        Unit unit = Unit.a;
        if (!zG) {
            CancellableContinuationImpl cancellableContinuationImplB = CancellableContinuationKt.b(IntrinsicsKt.b(continuation));
            try {
                CancellableContinuationWithOwner cancellableContinuationWithOwner = new CancellableContinuationWithOwner(cancellableContinuationImplB);
                while (true) {
                    int andDecrement = SemaphoreAndMutexImpl.l.getAndDecrement(this);
                    if (andDecrement <= this.f) {
                        if (andDecrement > 0) {
                            cancellableContinuationWithOwner.p(unit, this.g);
                            break;
                        }
                        if (e(cancellableContinuationWithOwner)) {
                            break;
                        }
                    }
                }
                Object objQ = cancellableContinuationImplB.q();
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                if (objQ != coroutineSingletons) {
                    objQ = unit;
                }
                if (objQ == coroutineSingletons) {
                    return objQ;
                }
            } catch (Throwable th) {
                cancellableContinuationImplB.A();
                throw th;
            }
        }
        return unit;
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public final void d(Object obj) {
        while (f()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            Symbol symbol = MutexKt.a;
            if (obj2 != symbol) {
                if (obj2 != obj && obj != null) {
                    h9.n("This mutex is locked by ", obj2, ", but ", obj, " is expected");
                    return;
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, symbol)) {
                        c();
                        return;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj2);
            }
        }
        j.m("This mutex is not locked");
    }

    public final boolean f() {
        return Math.max(SemaphoreAndMutexImpl.l.get(this), 0) == 0;
    }

    public final boolean g() {
        int i;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = SemaphoreAndMutexImpl.l;
            int i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = this.f;
            if (i2 > i3) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i <= i3) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i3));
            } else {
                if (i2 <= 0) {
                    return false;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i2, i2 - 1)) {
                    m.set(this, null);
                    return true;
                }
            }
        }
    }

    public final String toString() {
        return "Mutex@" + DebugStringsKt.a(this) + "[isLocked=" + f() + ",owner=" + m.get(this) + ']';
    }
}
