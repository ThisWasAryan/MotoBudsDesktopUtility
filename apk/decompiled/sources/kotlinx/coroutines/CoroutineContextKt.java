package kotlinx.coroutines;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.f1;
import defpackage.w4;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-coroutines-core"}, k = 2, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class CoroutineContextKt {
    public static final CoroutineContext a(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) coroutineContext.t1(bool, new f1(9))).booleanValue();
        boolean zBooleanValue2 = ((Boolean) coroutineContext2.t1(bool, new f1(9))).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return coroutineContext.G(coroutineContext2);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f = coroutineContext2;
        w4 w4Var = new w4(objectRef, z);
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f;
        CoroutineContext coroutineContext3 = (CoroutineContext) coroutineContext.t1(emptyCoroutineContext, w4Var);
        if (zBooleanValue2) {
            objectRef.f = ((CoroutineContext) objectRef.f).t1(emptyCoroutineContext, new f1(10));
        }
        return coroutineContext3.G((CoroutineContext) objectRef.f);
    }

    public static final CoroutineContext b(CoroutineScope coroutineScope, CoroutineContext coroutineContext) {
        CoroutineContext coroutineContextA = a(coroutineScope.getG(), coroutineContext, true);
        DefaultScheduler defaultScheduler = Dispatchers.a;
        return (coroutineContextA == defaultScheduler || coroutineContextA.F(ContinuationInterceptor.Key.f) != null) ? coroutineContextA : coroutineContextA.G(defaultScheduler);
    }

    public static final UndispatchedCoroutine c(Continuation continuation, CoroutineContext coroutineContext, Object obj) {
        UndispatchedCoroutine undispatchedCoroutine = null;
        if ((continuation instanceof CoroutineStackFrame) && coroutineContext.F(UndispatchedMarker.f) != null) {
            CoroutineStackFrame callerFrame = (CoroutineStackFrame) continuation;
            while (!(callerFrame instanceof DispatchedCoroutine) && (callerFrame = callerFrame.getCallerFrame()) != null) {
                if (callerFrame instanceof UndispatchedCoroutine) {
                    undispatchedCoroutine = (UndispatchedCoroutine) callerFrame;
                    break;
                }
            }
            if (undispatchedCoroutine != null) {
                undispatchedCoroutine.F0(coroutineContext, obj);
            }
        }
        return undispatchedCoroutine;
    }
}
