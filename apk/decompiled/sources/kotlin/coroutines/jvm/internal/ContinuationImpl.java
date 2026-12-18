package kotlin.coroutines.jvm.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\t\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lkotlin/coroutines/jvm/internal/ContinuationImpl;", "Lkotlin/coroutines/jvm/internal/BaseContinuationImpl;", "Lkotlin/coroutines/Continuation;", "", "intercepted", "()Lkotlin/coroutines/Continuation;", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "context", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class ContinuationImpl extends BaseContinuationImpl {
    public final CoroutineContext g;
    public transient Continuation h;

    public ContinuationImpl(Continuation continuation) {
        this(continuation, continuation != null ? continuation.getH() : null);
    }

    @Override // kotlin.coroutines.Continuation
    @NotNull
    /* JADX INFO: renamed from: getContext */
    public CoroutineContext getH() {
        CoroutineContext coroutineContext = this.g;
        coroutineContext.getClass();
        return coroutineContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public void h() {
        Continuation continuation = this.h;
        if (continuation != null && continuation != this) {
            CoroutineContext.Element elementF = getH().F(ContinuationInterceptor.Key.f);
            elementF.getClass();
            ((ContinuationInterceptor) elementF).k(continuation);
        }
        this.h = CompletedContinuation.f;
    }

    @NotNull
    public final Continuation<Object> intercepted() {
        Continuation<Object> continuationI1 = this.h;
        if (continuationI1 == null) {
            ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) getH().F(ContinuationInterceptor.Key.f);
            continuationI1 = continuationInterceptor != null ? continuationInterceptor.i1(this) : this;
            this.h = continuationI1;
        }
        return continuationI1;
    }

    public ContinuationImpl(Continuation continuation, CoroutineContext coroutineContext) {
        super(continuation);
        this.g = coroutineContext;
    }
}
