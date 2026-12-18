package kotlinx.coroutines.sync;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.h9;
import defpackage.i1;
import defpackage.j;
import defpackage.wa;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.internal.ConcurrentLinkedListKt;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.SegmentOrClosed;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.selects.SelectInstance;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u0001R\u0011\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004R\u000b\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004R\u0011\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004R\u000b\u0010\b\u001a\u00020\u00058\u0002X\u0082\u0004R\u000b\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¨\u0006\u000b"}, d2 = {"Lkotlinx/coroutines/sync/SemaphoreAndMutexImpl;", "", "Lkotlinx/atomicfu/AtomicRef;", "Lkotlinx/coroutines/sync/SemaphoreSegment;", "head", "Lkotlinx/atomicfu/AtomicLong;", "deqIdx", "tail", "enqIdx", "Lkotlinx/atomicfu/AtomicInt;", "_availablePermits", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class SemaphoreAndMutexImpl {
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(SemaphoreAndMutexImpl.class, Object.class, "head$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater i = AtomicLongFieldUpdater.newUpdater(SemaphoreAndMutexImpl.class, "deqIdx$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater j = AtomicReferenceFieldUpdater.newUpdater(SemaphoreAndMutexImpl.class, Object.class, "tail$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater k = AtomicLongFieldUpdater.newUpdater(SemaphoreAndMutexImpl.class, "enqIdx$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater l = AtomicIntegerFieldUpdater.newUpdater(SemaphoreAndMutexImpl.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    public final int f;
    public final i1 g;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public SemaphoreAndMutexImpl(int i2) {
        this.f = i2;
        if (i2 <= 0) {
            j.v(wa.e(i2, "Semaphore should have at least 1 permit, but had "));
            throw null;
        }
        if (i2 < 0) {
            j.v(wa.e(i2, "The number of acquired permits should be in 0.."));
            throw null;
        }
        SemaphoreSegment semaphoreSegment = new SemaphoreSegment(0L, null, 2);
        this.head$volatile = semaphoreSegment;
        this.tail$volatile = semaphoreSegment;
        this._availablePermits$volatile = i2;
        this.g = new i1(3, this);
    }

    public final Object b(ContinuationImpl continuationImpl) throws DispatchException {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int andDecrement;
        int i2;
        do {
            atomicIntegerFieldUpdater = l;
            andDecrement = atomicIntegerFieldUpdater.getAndDecrement(this);
            i2 = this.f;
        } while (andDecrement > i2);
        Unit unit = Unit.a;
        if (andDecrement <= 0) {
            CancellableContinuationImpl cancellableContinuationImplB = CancellableContinuationKt.b(IntrinsicsKt.b(continuationImpl));
            try {
                if (!e(cancellableContinuationImplB)) {
                    while (true) {
                        int andDecrement2 = atomicIntegerFieldUpdater.getAndDecrement(this);
                        if (andDecrement2 <= i2) {
                            if (andDecrement2 > 0) {
                                cancellableContinuationImplB.p(unit, this.g);
                                break;
                            }
                            if (e(cancellableContinuationImplB)) {
                                break;
                            }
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

    public final void c() {
        int i2;
        Object objA;
        boolean zB;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = l;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i3 = this.f;
            if (andIncrement >= i3) {
                do {
                    i2 = atomicIntegerFieldUpdater.get(this);
                    if (i2 <= i3) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, i3));
                h9.d(i3, "The number of released permits cannot be greater than ");
                return;
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
            SemaphoreSegment semaphoreSegment = (SemaphoreSegment) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = i.getAndIncrement(this);
            long j2 = andIncrement2 / ((long) SemaphoreKt.f);
            SemaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1 semaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1 = SemaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1.n;
            while (true) {
                objA = ConcurrentLinkedListKt.a(semaphoreSegment, j2, semaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1);
                if (!SegmentOrClosed.b(objA)) {
                    Segment segmentA = SegmentOrClosed.a(objA);
                    while (true) {
                        Segment segment = (Segment) atomicReferenceFieldUpdater.get(this);
                        if (segment.h >= segmentA.h) {
                            break;
                        }
                        if (!segmentA.j()) {
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, segment, segmentA)) {
                                if (!segment.f()) {
                                    break;
                                }
                                segment.e();
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == segment);
                        if (segmentA.f()) {
                            segmentA.e();
                        }
                    }
                } else {
                    break;
                }
            }
            SemaphoreSegment semaphoreSegment2 = (SemaphoreSegment) SegmentOrClosed.a(objA);
            AtomicReferenceArray atomicReferenceArray = semaphoreSegment2.j;
            semaphoreSegment2.a();
            zB = false;
            if (semaphoreSegment2.h <= j2) {
                int i4 = (int) (andIncrement2 % ((long) SemaphoreKt.f));
                Object andSet = atomicReferenceArray.getAndSet(i4, SemaphoreKt.b);
                if (andSet == null) {
                    int i5 = SemaphoreKt.a;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= i5) {
                            Symbol symbol = SemaphoreKt.b;
                            Symbol symbol2 = SemaphoreKt.d;
                            do {
                                if (atomicReferenceArray.compareAndSet(i4, symbol, symbol2)) {
                                    zB = true;
                                    break;
                                }
                            } while (atomicReferenceArray.get(i4) == symbol);
                            zB = !zB;
                            break;
                        }
                        if (atomicReferenceArray.get(i4) == SemaphoreKt.c) {
                            zB = true;
                            break;
                        }
                        i6++;
                    }
                } else if (andSet != SemaphoreKt.e) {
                    boolean z = andSet instanceof CancellableContinuation;
                    Unit unit = Unit.a;
                    if (z) {
                        CancellableContinuation cancellableContinuation = (CancellableContinuation) andSet;
                        Symbol symbolM = cancellableContinuation.m(unit, this.g);
                        if (symbolM != null) {
                            cancellableContinuation.x(symbolM);
                            zB = true;
                            break;
                            break;
                        }
                    } else {
                        if (!(andSet instanceof SelectInstance)) {
                            j.B(andSet, "unexpected: ");
                            return;
                        }
                        zB = ((SelectInstance) andSet).b(this, unit);
                    }
                }
            }
        } while (!zB);
    }

    public final boolean e(Waiter waiter) {
        Object objA;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
        SemaphoreSegment semaphoreSegment = (SemaphoreSegment) atomicReferenceFieldUpdater.get(this);
        long andIncrement = k.getAndIncrement(this);
        SemaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1 semaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1 = SemaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1.n;
        long j2 = andIncrement / ((long) SemaphoreKt.f);
        loop0: while (true) {
            objA = ConcurrentLinkedListKt.a(semaphoreSegment, j2, semaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1);
            if (!SegmentOrClosed.b(objA)) {
                Segment segmentA = SegmentOrClosed.a(objA);
                while (true) {
                    Segment segment = (Segment) atomicReferenceFieldUpdater.get(this);
                    if (segment.h >= segmentA.h) {
                        break loop0;
                    }
                    if (!segmentA.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, segment, segmentA)) {
                            if (!segment.f()) {
                                break loop0;
                            }
                            segment.e();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == segment);
                    if (segmentA.f()) {
                        segmentA.e();
                    }
                }
            } else {
                break;
            }
        }
        SemaphoreSegment semaphoreSegment2 = (SemaphoreSegment) SegmentOrClosed.a(objA);
        AtomicReferenceArray atomicReferenceArray = semaphoreSegment2.j;
        int i2 = (int) (andIncrement % ((long) SemaphoreKt.f));
        while (!atomicReferenceArray.compareAndSet(i2, null, waiter)) {
            if (atomicReferenceArray.get(i2) != null) {
                Symbol symbol = SemaphoreKt.b;
                Symbol symbol2 = SemaphoreKt.c;
                while (!atomicReferenceArray.compareAndSet(i2, symbol, symbol2)) {
                    if (atomicReferenceArray.get(i2) != symbol) {
                        return false;
                    }
                }
                boolean z = waiter instanceof CancellableContinuation;
                Unit unit = Unit.a;
                if (z) {
                    ((CancellableContinuation) waiter).p(unit, this.g);
                    return true;
                }
                if (waiter instanceof SelectInstance) {
                    ((SelectInstance) waiter).e(unit);
                    return true;
                }
                h9.t(waiter, "unexpected: ");
                return false;
            }
        }
        waiter.c(semaphoreSegment2, i2);
        return true;
    }
}
