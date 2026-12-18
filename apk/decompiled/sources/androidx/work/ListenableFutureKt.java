package androidx.work;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.concurrent.futures.ResolvableFuture;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.r;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class ListenableFutureKt {
    public static ListenableFuture a(final CoroutineContext coroutineContext, final Function2 function2) {
        final CoroutineStart coroutineStart = CoroutineStart.f;
        coroutineContext.getClass();
        return CallbackToFutureAdapter.a(new CallbackToFutureAdapter.Resolver() { // from class: androidx.work.a
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object b(CallbackToFutureAdapter.Completer completer) {
                Job.Key key = Job.Key.f;
                CoroutineContext coroutineContext2 = coroutineContext;
                r rVar = new r(15, (Job) coroutineContext2.F(key));
                ResolvableFuture resolvableFuture = completer.c;
                if (resolvableFuture != null) {
                    resolvableFuture.x0(rVar, DirectExecutor.f);
                }
                return BuildersKt.c(CoroutineScopeKt.a(coroutineContext2), null, coroutineStart, new ListenableFutureKt$launchFuture$1$2(function2, completer, null), 1);
            }
        });
    }
}
