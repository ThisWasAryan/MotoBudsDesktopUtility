package io.ktor.client.plugins.cache;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.HttpStatusCodeKt;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.cache.HttpCacheLegacyKt", f = "HttpCacheLegacy.kt", l = {61, 62, 67, 74}, m = "interceptReceiveLegacy", v = 1)
final class HttpCacheLegacyKt$interceptReceiveLegacy$1 extends ContinuationImpl {
    public PipelineContext i;
    public HttpClient j;
    public /* synthetic */ Object k;
    public int l;

    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HttpClient httpClient;
        PipelineContext pipelineContext;
        PipelineContext pipelineContext2;
        HttpResponse httpResponse;
        HttpCacheLegacyKt$interceptReceiveLegacy$1 httpCacheLegacyKt$interceptReceiveLegacy$1 = this;
        httpCacheLegacyKt$interceptReceiveLegacy$1.k = obj;
        httpCacheLegacyKt$interceptReceiveLegacy$1.l |= Integer.MIN_VALUE;
        if (httpCacheLegacyKt$interceptReceiveLegacy$1 instanceof HttpCacheLegacyKt$interceptReceiveLegacy$1) {
            int i = httpCacheLegacyKt$interceptReceiveLegacy$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                httpCacheLegacyKt$interceptReceiveLegacy$1.l = i - Integer.MIN_VALUE;
            } else {
                httpCacheLegacyKt$interceptReceiveLegacy$1 = new HttpCacheLegacyKt$interceptReceiveLegacy$1(httpCacheLegacyKt$interceptReceiveLegacy$1);
            }
        } else {
            httpCacheLegacyKt$interceptReceiveLegacy$1 = new HttpCacheLegacyKt$interceptReceiveLegacy$1(httpCacheLegacyKt$interceptReceiveLegacy$1);
        }
        Object objA = httpCacheLegacyKt$interceptReceiveLegacy$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = httpCacheLegacyKt$interceptReceiveLegacy$1.l;
        Unit unit = Unit.a;
        if (i2 == 0) {
            ResultKt.b(objA);
            HttpResponse httpResponse2 = null;
            if (HttpStatusCodeKt.a(httpResponse2.getH())) {
                httpCacheLegacyKt$interceptReceiveLegacy$1.i = null;
                httpCacheLegacyKt$interceptReceiveLegacy$1.j = null;
                httpCacheLegacyKt$interceptReceiveLegacy$1.l = 1;
                objA = HttpCacheLegacyKt.a(null, null, httpCacheLegacyKt$interceptReceiveLegacy$1);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
                pipelineContext2 = null;
                httpCacheLegacyKt$interceptReceiveLegacy$1.i = null;
                httpCacheLegacyKt$interceptReceiveLegacy$1.j = null;
                httpCacheLegacyKt$interceptReceiveLegacy$1.l = 2;
                if (pipelineContext2.f((HttpResponse) objA, httpCacheLegacyKt$interceptReceiveLegacy$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (Intrinsics.a(httpResponse2.getH(), HttpStatusCode.n)) {
                HttpRequest httpRequestD = httpResponse2.getF().d();
                HttpCacheLegacyKt$interceptReceiveLegacy$responseFromCache$1 httpCacheLegacyKt$interceptReceiveLegacy$responseFromCache$1 = new HttpCacheLegacyKt$interceptReceiveLegacy$responseFromCache$1(3, null, HttpCacheLegacyKt.class, "findAndRefresh", "findAndRefresh(Lio/ktor/client/plugins/cache/HttpCache;Lio/ktor/client/request/HttpRequest;Lio/ktor/client/statement/HttpResponse;)Lio/ktor/client/statement/HttpResponse;", 5);
                httpCacheLegacyKt$interceptReceiveLegacy$1.i = null;
                httpCacheLegacyKt$interceptReceiveLegacy$1.j = null;
                httpCacheLegacyKt$interceptReceiveLegacy$1.l = 3;
                objA = HttpCacheValidationKt.a(httpRequestD, null, httpCacheLegacyKt$interceptReceiveLegacy$responseFromCache$1, httpCacheLegacyKt$interceptReceiveLegacy$1);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
                httpClient = null;
                pipelineContext = null;
                httpResponse = (HttpResponse) objA;
                httpClient.n.a(HttpCache.f, httpResponse);
                httpCacheLegacyKt$interceptReceiveLegacy$1.i = null;
                httpCacheLegacyKt$interceptReceiveLegacy$1.j = null;
                httpCacheLegacyKt$interceptReceiveLegacy$1.l = 4;
                if (pipelineContext.f(httpResponse, httpCacheLegacyKt$interceptReceiveLegacy$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    httpClient = httpCacheLegacyKt$interceptReceiveLegacy$1.j;
                    pipelineContext = httpCacheLegacyKt$interceptReceiveLegacy$1.i;
                    ResultKt.b(objA);
                    httpResponse = (HttpResponse) objA;
                    httpClient.n.a(HttpCache.f, httpResponse);
                    httpCacheLegacyKt$interceptReceiveLegacy$1.i = null;
                    httpCacheLegacyKt$interceptReceiveLegacy$1.j = null;
                    httpCacheLegacyKt$interceptReceiveLegacy$1.l = 4;
                    if (pipelineContext.f(httpResponse, httpCacheLegacyKt$interceptReceiveLegacy$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else if (i2 != 4) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }
            ResultKt.b(objA);
        } else {
            pipelineContext2 = httpCacheLegacyKt$interceptReceiveLegacy$1.i;
            ResultKt.b(objA);
            httpCacheLegacyKt$interceptReceiveLegacy$1.i = null;
            httpCacheLegacyKt$interceptReceiveLegacy$1.j = null;
            httpCacheLegacyKt$interceptReceiveLegacy$1.l = 2;
            if (pipelineContext2.f((HttpResponse) objA, httpCacheLegacyKt$interceptReceiveLegacy$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return unit;
    }
}
