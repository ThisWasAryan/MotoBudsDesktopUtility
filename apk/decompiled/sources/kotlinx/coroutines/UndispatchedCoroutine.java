package kotlinx.coroutines;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.ScopeCoroutine;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlinx/coroutines/UndispatchedCoroutine;", "T", "Lkotlinx/coroutines/internal/ScopeCoroutine;", "", "threadLocalIsSet", "Z", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class UndispatchedCoroutine<T> extends ScopeCoroutine<T> {
    public final ThreadLocal j;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public UndispatchedCoroutine(Continuation continuation, CoroutineContext coroutineContext) {
        UndispatchedMarker undispatchedMarker = UndispatchedMarker.f;
        super(continuation, coroutineContext.F(undispatchedMarker) == null ? coroutineContext.G(undispatchedMarker) : coroutineContext);
        this.j = new ThreadLocal();
        if (continuation.getJ().F(ContinuationInterceptor.Key.f) instanceof CoroutineDispatcher) {
            return;
        }
        Object objC = ThreadContextKt.c(coroutineContext, null);
        ThreadContextKt.a(coroutineContext, objC);
        F0(coroutineContext, objC);
    }

    @Override // kotlinx.coroutines.internal.ScopeCoroutine
    public final void C0() {
        E0();
    }

    public final boolean D0() {
        boolean z = this.threadLocalIsSet && this.j.get() == null;
        this.j.remove();
        return !z;
    }

    public final void E0() {
        if (this.threadLocalIsSet) {
            Pair pair = (Pair) this.j.get();
            if (pair != null) {
                ThreadContextKt.a((CoroutineContext) pair.f, pair.g);
            }
            this.j.remove();
        }
    }

    public final void F0(CoroutineContext coroutineContext, Object obj) {
        this.threadLocalIsSet = true;
        this.j.set(new Pair(coroutineContext, obj));
    }

    @Override // kotlinx.coroutines.internal.ScopeCoroutine, kotlinx.coroutines.JobSupport
    public final void y(Object obj) {
        E0();
        Object objA = CompletionStateKt.a(obj);
        Continuation continuation = this.i;
        CoroutineContext j = continuation.getJ();
        Object objC = ThreadContextKt.c(j, null);
        UndispatchedCoroutine undispatchedCoroutineC = objC != ThreadContextKt.a ? CoroutineContextKt.c(continuation, j, objC) : null;
        try {
            continuation.resumeWith(objA);
        } finally {
            if (undispatchedCoroutineC == null || undispatchedCoroutineC.D0()) {
                ThreadContextKt.a(j, objC);
            }
        }
    }
}
