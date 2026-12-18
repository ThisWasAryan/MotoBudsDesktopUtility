package androidx.compose.runtime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/runtime/PausableMonotonicFrameClock;", "Landroidx/compose/runtime/MonotonicFrameClock;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class PausableMonotonicFrameClock implements MonotonicFrameClock {
    public final MonotonicFrameClock f;
    public final Latch g = new Latch();

    public PausableMonotonicFrameClock(MonotonicFrameClock monotonicFrameClock) {
        this.f = monotonicFrameClock;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element F(CoroutineContext.Key key) {
        return CoroutineContext.Element.DefaultImpls.a(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext G(CoroutineContext coroutineContext) {
        return CoroutineContext.Element.DefaultImpls.c(this, coroutineContext);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.runtime.MonotonicFrameClock
    public final Object H(Function1 function1, ContinuationImpl continuationImpl) {
        PausableMonotonicFrameClock$withFrameNanos$1 pausableMonotonicFrameClock$withFrameNanos$1;
        boolean z;
        Object objQ;
        if (continuationImpl instanceof PausableMonotonicFrameClock$withFrameNanos$1) {
            pausableMonotonicFrameClock$withFrameNanos$1 = (PausableMonotonicFrameClock$withFrameNanos$1) continuationImpl;
            int i = pausableMonotonicFrameClock$withFrameNanos$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                pausableMonotonicFrameClock$withFrameNanos$1.m = i - Integer.MIN_VALUE;
            } else {
                pausableMonotonicFrameClock$withFrameNanos$1 = new PausableMonotonicFrameClock$withFrameNanos$1(this, continuationImpl);
            }
        } else {
            pausableMonotonicFrameClock$withFrameNanos$1 = new PausableMonotonicFrameClock$withFrameNanos$1(this, continuationImpl);
        }
        Object obj = pausableMonotonicFrameClock$withFrameNanos$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = pausableMonotonicFrameClock$withFrameNanos$1.m;
        if (i2 == 0) {
            ResultKt.b(obj);
            final Latch latch = this.g;
            pausableMonotonicFrameClock$withFrameNanos$1.i = this;
            pausableMonotonicFrameClock$withFrameNanos$1.j = function1;
            pausableMonotonicFrameClock$withFrameNanos$1.m = 1;
            synchronized (latch.a) {
                z = latch.d;
            }
            if (z) {
                objQ = Unit.a;
            } else {
                final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt.b(pausableMonotonicFrameClock$withFrameNanos$1));
                cancellableContinuationImpl.r();
                synchronized (latch.a) {
                    latch.b.add(cancellableContinuationImpl);
                }
                cancellableContinuationImpl.t(new Function1<Throwable, Unit>() { // from class: androidx.compose.runtime.Latch$await$2$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj2) {
                        Latch latch2 = latch;
                        Object obj3 = latch2.a;
                        CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
                        synchronized (obj3) {
                            latch2.b.remove(cancellableContinuationImpl2);
                        }
                        return Unit.a;
                    }
                });
                objQ = cancellableContinuationImpl.q();
                if (objQ != coroutineSingletons) {
                    objQ = Unit.a;
                }
            }
            if (objQ != coroutineSingletons) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ResultKt.b(obj);
                return obj;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        function1 = pausableMonotonicFrameClock$withFrameNanos$1.j;
        this = pausableMonotonicFrameClock$withFrameNanos$1.i;
        ResultKt.b(obj);
        MonotonicFrameClock monotonicFrameClock = this.f;
        pausableMonotonicFrameClock$withFrameNanos$1.i = null;
        pausableMonotonicFrameClock$withFrameNanos$1.j = null;
        pausableMonotonicFrameClock$withFrameNanos$1.m = 2;
        Object objH = monotonicFrameClock.H(function1, pausableMonotonicFrameClock$withFrameNanos$1);
        return objH == coroutineSingletons ? coroutineSingletons : objH;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext l0(CoroutineContext.Key key) {
        return CoroutineContext.Element.DefaultImpls.b(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final Object t1(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }
}
