package kotlinx.coroutines;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.intrinsics.UndispatchedKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-coroutines-core"}, k = 2, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TimeoutKt {
    public static final Object a(TimeoutCoroutine timeoutCoroutine, Function2 function2) {
        JobKt.h(timeoutCoroutine, true, new DisposeOnCompletion(DelayKt.c(timeoutCoroutine.i.getH()).T(timeoutCoroutine.j, timeoutCoroutine, timeoutCoroutine.h)));
        return UndispatchedKt.a(timeoutCoroutine, false, timeoutCoroutine, function2);
    }

    public static final Object b(long j, Function2 function2, ContinuationImpl continuationImpl) {
        if (j <= 0) {
            throw new TimeoutCancellationException("Timed out immediately", null);
        }
        Object objA = a(new TimeoutCoroutine(j, continuationImpl), function2);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        return objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(long j, Function2 function2, ContinuationImpl continuationImpl) {
        TimeoutKt$withTimeoutOrNull$1 timeoutKt$withTimeoutOrNull$1;
        Ref.ObjectRef objectRef;
        if (continuationImpl instanceof TimeoutKt$withTimeoutOrNull$1) {
            timeoutKt$withTimeoutOrNull$1 = (TimeoutKt$withTimeoutOrNull$1) continuationImpl;
            int i = timeoutKt$withTimeoutOrNull$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                timeoutKt$withTimeoutOrNull$1.k = i - Integer.MIN_VALUE;
            } else {
                timeoutKt$withTimeoutOrNull$1 = new TimeoutKt$withTimeoutOrNull$1(continuationImpl);
            }
        } else {
            timeoutKt$withTimeoutOrNull$1 = new TimeoutKt$withTimeoutOrNull$1(continuationImpl);
        }
        Object obj = timeoutKt$withTimeoutOrNull$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = timeoutKt$withTimeoutOrNull$1.k;
        if (i2 == 0) {
            ResultKt.b(obj);
            if (j > 0) {
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                try {
                    timeoutKt$withTimeoutOrNull$1.i = objectRef2;
                    timeoutKt$withTimeoutOrNull$1.k = 1;
                    TimeoutCoroutine timeoutCoroutine = new TimeoutCoroutine(j, timeoutKt$withTimeoutOrNull$1);
                    objectRef2.f = timeoutCoroutine;
                    Object objA = a(timeoutCoroutine, function2);
                    return objA == coroutineSingletons ? coroutineSingletons : objA;
                } catch (TimeoutCancellationException e) {
                    e = e;
                    objectRef = objectRef2;
                }
            }
            return null;
        }
        if (i2 != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        objectRef = timeoutKt$withTimeoutOrNull$1.i;
        try {
            ResultKt.b(obj);
            return obj;
        } catch (TimeoutCancellationException e2) {
            e = e2;
        }
        if (e.f != objectRef.f) {
            throw e;
        }
        return null;
    }
}
