package io.ktor.util.pipeline;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004¨\u0006\u0005"}, d2 = {"io/ktor/util/pipeline/SuspendFunctionGun$continuation$1", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lio/ktor/util/CoroutineStackFrame;", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class SuspendFunctionGun$continuation$1 implements Continuation<Unit>, CoroutineStackFrame {
    public int f = Integer.MIN_VALUE;
    public final /* synthetic */ SuspendFunctionGun g;

    public SuspendFunctionGun$continuation$1(SuspendFunctionGun suspendFunctionGun) {
        this.g = suspendFunctionGun;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final CoroutineStackFrame getCallerFrame() {
        Continuation continuation = StackWalkingFailedFrame.f;
        int i = this.f;
        SuspendFunctionGun suspendFunctionGun = this.g;
        if (i == Integer.MIN_VALUE) {
            this.f = suspendFunctionGun.k;
        }
        int i2 = this.f;
        if (i2 < 0) {
            this.f = Integer.MIN_VALUE;
            continuation = null;
        } else {
            try {
                Continuation continuation2 = suspendFunctionGun.j[i2];
                if (continuation2 != null) {
                    this.f = i2 - 1;
                    continuation = continuation2;
                }
            } catch (Throwable unused) {
            }
        }
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    /* JADX INFO: renamed from: getContext */
    public final CoroutineContext getJ() {
        SuspendFunctionGun suspendFunctionGun = this.g;
        for (int i = suspendFunctionGun.k; -1 < i; i--) {
            Continuation continuation = suspendFunctionGun.j[i];
            if (continuation != this && continuation != null) {
                return continuation.getJ();
            }
        }
        j.m("Not started");
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Throwable thA = Result.a(obj);
        SuspendFunctionGun suspendFunctionGun = this.g;
        if (thA != null) {
            suspendFunctionGun.i(new Result.Failure(thA));
        } else {
            suspendFunctionGun.h(false);
        }
    }
}
