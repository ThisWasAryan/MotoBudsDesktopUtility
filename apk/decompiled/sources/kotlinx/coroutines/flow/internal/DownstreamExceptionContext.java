package kotlinx.coroutines.flow.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/coroutines/flow/internal/DownstreamExceptionContext;", "Lkotlin/coroutines/CoroutineContext;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class DownstreamExceptionContext implements CoroutineContext {
    public final /* synthetic */ CoroutineContext f;
    public final Throwable g;

    public DownstreamExceptionContext(Throwable th, CoroutineContext coroutineContext) {
        this.f = coroutineContext;
        this.g = th;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element F(CoroutineContext.Key key) {
        return this.f.F(key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext G(CoroutineContext coroutineContext) {
        return this.f.G(coroutineContext);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext l0(CoroutineContext.Key key) {
        return this.f.l0(key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final Object t1(Object obj, Function2 function2) {
        return this.f.t1(obj, function2);
    }
}
