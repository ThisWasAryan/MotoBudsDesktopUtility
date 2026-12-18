package io.ktor.client.engine;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.h9;
import defpackage.j;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestData;
import io.ktor.client.request.HttpSendPipeline;
import java.io.Closeable;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lio/ktor/client/engine/HttpClientEngine;", "Lkotlinx/coroutines/CoroutineScope;", "Ljava/io/Closeable;", "Lio/ktor/utils/io/core/Closeable;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public interface HttpClientEngine extends CoroutineScope, Closeable {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class DefaultImpls {
    }

    default void B1(HttpClient httpClient) {
        httpClient.k.g(HttpSendPipeline.j, new HttpClientEngine$install$1(httpClient, this, null));
    }

    default void E(HttpRequestData httpRequestData) {
        for (HttpClientEngineCapability httpClientEngineCapability : httpRequestData.g) {
            if (!getK().contains(httpClientEngineCapability)) {
                h9.w(httpClientEngineCapability, "Engine doesn't support ");
                return;
            }
        }
    }

    default boolean W() {
        Job job = (Job) getG().F(Job.Key.f);
        return !(job != null ? job.a() : false);
    }

    Object X(HttpRequestData httpRequestData, ContinuationImpl continuationImpl);

    /* JADX INFO: renamed from: h0 */
    default Set getK() {
        return EmptySet.f;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    default Object t0(HttpRequestData httpRequestData, ContinuationImpl continuationImpl) {
        HttpClientEngine$executeWithinCallContext$1 httpClientEngine$executeWithinCallContext$1;
        if (continuationImpl instanceof HttpClientEngine$executeWithinCallContext$1) {
            httpClientEngine$executeWithinCallContext$1 = (HttpClientEngine$executeWithinCallContext$1) continuationImpl;
            int i = httpClientEngine$executeWithinCallContext$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                httpClientEngine$executeWithinCallContext$1.l = i - Integer.MIN_VALUE;
            } else {
                httpClientEngine$executeWithinCallContext$1 = new HttpClientEngine$executeWithinCallContext$1(this, continuationImpl);
            }
        } else {
            httpClientEngine$executeWithinCallContext$1 = new HttpClientEngine$executeWithinCallContext$1(this, continuationImpl);
        }
        Object objG = httpClientEngine$executeWithinCallContext$1.j;
        Object obj = CoroutineSingletons.f;
        int i2 = httpClientEngine$executeWithinCallContext$1.l;
        if (i2 == 0) {
            ResultKt.b(objG);
            Job job = httpRequestData.e;
            httpClientEngine$executeWithinCallContext$1.i = httpRequestData;
            httpClientEngine$executeWithinCallContext$1.l = 1;
            CoroutineName coroutineName = HttpClientEngineKt.a;
            final JobImpl jobImpl = new JobImpl(job);
            objG = getG().G(jobImpl).G(HttpClientEngineKt.a);
            Job job2 = (Job) httpClientEngine$executeWithinCallContext$1.getH().F(Job.Key.f);
            if (job2 != null) {
                final DisposableHandle disposableHandleO = job2.O(true, true, new Function1<Throwable, Unit>() { // from class: io.ktor.client.engine.UtilsKt$attachToUserJob$cleanupHandler$1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj2) {
                        Throwable th = (Throwable) obj2;
                        if (th != null) {
                            CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
                            if (cancellationException == null) {
                                cancellationException = new CancellationException(th.getMessage());
                            }
                            jobImpl.B(cancellationException);
                        }
                        return Unit.a;
                    }
                });
                jobImpl.L0(new Function1<Throwable, Unit>() { // from class: io.ktor.client.engine.UtilsKt$attachToUserJob$2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj2) {
                        disposableHandleO.b();
                        return Unit.a;
                    }
                });
            }
            if (objG != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ResultKt.b(objG);
                return objG;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        httpRequestData = httpClientEngine$executeWithinCallContext$1.i;
        ResultKt.b(objG);
        CoroutineContext coroutineContext = (CoroutineContext) objG;
        Deferred deferredA = BuildersKt.a(this, coroutineContext.G(new KtorCallContextElement(coroutineContext)), new HttpClientEngine$executeWithinCallContext$2(this, httpRequestData, null), 2);
        httpClientEngine$executeWithinCallContext$1.i = null;
        httpClientEngine$executeWithinCallContext$1.l = 2;
        Object objB0 = deferredA.b0(httpClientEngine$executeWithinCallContext$1);
        return objB0 == obj ? obj : objB0;
    }
}
