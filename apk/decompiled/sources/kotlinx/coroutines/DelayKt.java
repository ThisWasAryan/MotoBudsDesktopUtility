package kotlinx.coroutines;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-coroutines-core"}, k = 2, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DelayKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void a(ContinuationImpl continuationImpl) {
        DelayKt$awaitCancellation$1 delayKt$awaitCancellation$1;
        if (continuationImpl instanceof DelayKt$awaitCancellation$1) {
            delayKt$awaitCancellation$1 = (DelayKt$awaitCancellation$1) continuationImpl;
            int i = delayKt$awaitCancellation$1.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                delayKt$awaitCancellation$1.j = i - Integer.MIN_VALUE;
            } else {
                delayKt$awaitCancellation$1 = new DelayKt$awaitCancellation$1(continuationImpl);
            }
        } else {
            delayKt$awaitCancellation$1 = new DelayKt$awaitCancellation$1(continuationImpl);
        }
        Object obj = delayKt$awaitCancellation$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = delayKt$awaitCancellation$1.j;
        if (i2 == 0) {
            ResultKt.b(obj);
            delayKt$awaitCancellation$1.j = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt.b(delayKt$awaitCancellation$1));
            cancellableContinuationImpl.r();
            if (cancellableContinuationImpl.q() == coroutineSingletons) {
                return;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            ResultKt.b(obj);
        }
        j.t();
    }

    public static final Object b(long j, Continuation continuation) {
        if (j > 0) {
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt.b(continuation));
            cancellableContinuationImpl.r();
            if (j < Long.MAX_VALUE) {
                c(cancellableContinuationImpl.j).c(j, cancellableContinuationImpl);
            }
            Object objQ = cancellableContinuationImpl.q();
            if (objQ == CoroutineSingletons.f) {
                return objQ;
            }
        }
        return Unit.a;
    }

    public static final Delay c(CoroutineContext coroutineContext) {
        CoroutineContext.Element elementF = coroutineContext.F(ContinuationInterceptor.Key.f);
        Delay delay = elementF instanceof Delay ? (Delay) elementF : null;
        return delay == null ? DefaultExecutorKt.a : delay;
    }

    public static final long d(long j) {
        Duration.Companion companion = Duration.g;
        boolean z = j > 0;
        if (z) {
            long jH = Duration.h(j, DurationKt.f(999999L, DurationUnit.NANOSECONDS));
            return ((((int) jH) & 1) != 1 || Duration.e(jH)) ? Duration.i(jH, DurationUnit.MILLISECONDS) : jH >> 1;
        }
        if (!z) {
            return 0L;
        }
        y5.d();
        return 0L;
    }
}
