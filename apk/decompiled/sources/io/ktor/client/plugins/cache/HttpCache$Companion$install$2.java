package io.ktor.client.plugins.cache;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.uxcore.sdk.model.JsonConstants;
import defpackage.j;
import io.ktor.client.HttpClient;
import io.ktor.client.plugins.cache.storage.CachedResponseData;
import io.ktor.client.plugins.cache.storage.HttpCacheStorageKt;
import io.ktor.client.plugins.cache.storage.UnlimitedStorage;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.http.HeaderValue;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.HttpStatusCodeKt;
import io.ktor.util.logging.LoggerJvmKt;
import io.ktor.util.pipeline.PipelineContext;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/client/statement/HttpResponse;", JsonConstants.KEY_RESPONSE}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.cache.HttpCache$Companion$install$2", f = "HttpCache.kt", l = {213, 219, 226, 233, 240}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
final class HttpCache$Companion$install$2 extends SuspendLambda implements Function3<PipelineContext<HttpResponse, Unit>, HttpResponse, Continuation<? super Unit>, Object> {
    public int j;
    public /* synthetic */ PipelineContext k;
    public /* synthetic */ HttpResponse l;
    public final /* synthetic */ HttpCache m;
    public final /* synthetic */ HttpClient n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpCache$Companion$install$2(HttpCache httpCache, HttpClient httpClient, Continuation continuation) {
        super(3, continuation);
        this.m = httpCache;
        this.n = httpClient;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        HttpCache$Companion$install$2 httpCache$Companion$install$2 = new HttpCache$Companion$install$2(this.m, this.n, (Continuation) obj3);
        httpCache$Companion$install$2.k = (PipelineContext) obj;
        httpCache$Companion$install$2.l = (HttpResponse) obj2;
        return httpCache$Companion$install$2.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:54:0x0145 A[PHI: r2
  0x0145: PHI (r2v4 java.lang.Object) = (r2v1 java.lang.Object), (r2v6 java.lang.Object) binds: [B:52:0x0142, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x015a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x015b A[RETURN] */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x00fe, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF;
        Logger logger;
        Object objA;
        HttpResponse httpResponse;
        PipelineContext pipelineContext = this.k;
        HttpResponse httpResponse2 = this.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        HttpClient httpClient = this.n;
        Unit unit = Unit.a;
        if (i != 0) {
            if (i == 1) {
                ResultKt.b(obj);
                return unit;
            }
            if (i == 2) {
                ResultKt.b(obj);
                objF = obj;
            } else {
                if (i == 3) {
                    ResultKt.b(obj);
                    return unit;
                }
                if (i != 4) {
                    if (i == 5) {
                        ResultKt.b(obj);
                        return unit;
                    }
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
                objA = obj;
            }
            httpResponse = (HttpResponse) objA;
            httpClient.n.a(HttpCache.f, httpResponse);
            this.k = null;
            this.l = null;
            this.j = 5;
            if (pipelineContext.f(httpResponse, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            return unit;
        }
        ResultKt.b(obj);
        if (Intrinsics.a(httpResponse2.getF().d().getF(), HttpMethod.b)) {
            HttpCache httpCache = this.m;
            httpCache.getClass();
            if (HttpStatusCodeKt.a(httpResponse2.getH())) {
                Logger logger2 = HttpCacheKt.a;
                if (LoggerJvmKt.a(logger2)) {
                    logger2.j("Caching response for " + httpResponse2.getF().d().getG());
                }
                this.k = pipelineContext;
                this.l = httpResponse2;
                this.j = 2;
                HttpRequest httpRequestD = httpResponse2.getF().d();
                List listA = HttpMessagePropertiesKt.a(httpResponse2);
                List listA2 = HttpMessagePropertiesKt.a(httpRequestD);
                UnlimitedStorage unlimitedStorage = listA.contains(CacheControl.c) ? httpCache.d : httpCache.c;
                HeaderValue headerValue = CacheControl.a;
                objF = (listA.contains(headerValue) || listA2.contains(headerValue)) ? null : HttpCacheStorageKt.f(unlimitedStorage, httpResponse2, HttpCacheEntryKt.c(httpResponse2), this);
                if (objF != coroutineSingletons) {
                }
            } else if (Intrinsics.a(httpResponse2.getH(), HttpStatusCode.n)) {
                logger = HttpCacheKt.a;
                if (LoggerJvmKt.a(logger)) {
                    logger.j("Not modified response for " + httpResponse2.getF().d().getG() + ", replying from cache");
                }
                HttpRequest httpRequestD2 = httpResponse2.getF().d();
                HttpCache$Companion$install$2$responseFromCache$1 httpCache$Companion$install$2$responseFromCache$1 = new HttpCache$Companion$install$2$responseFromCache$1(3, this.m, HttpCache.class, "findAndRefresh", "findAndRefresh(Lio/ktor/client/request/HttpRequest;Lio/ktor/client/statement/HttpResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                this.k = pipelineContext;
                this.l = null;
                this.j = 4;
                objA = HttpCacheValidationKt.a(httpRequestD2, httpResponse2, httpCache$Companion$install$2$responseFromCache$1, this);
                if (objA != coroutineSingletons) {
                    httpResponse = (HttpResponse) objA;
                    httpClient.n.a(HttpCache.f, httpResponse);
                    this.k = null;
                    this.l = null;
                    this.j = 5;
                    if (pipelineContext.f(httpResponse, this) == coroutineSingletons) {
                    }
                }
            }
            return coroutineSingletons;
        }
        return unit;
        CachedResponseData cachedResponseData = (CachedResponseData) objF;
        if (cachedResponseData != null) {
            HttpResponse httpResponseB = HttpCacheStorageKt.b(cachedResponseData, httpClient, HttpResponseKt.b(httpResponse2), httpResponse2.getM());
            this.k = null;
            this.l = null;
            this.j = 3;
            if (pipelineContext.f(httpResponseB, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            return unit;
        }
        if (Intrinsics.a(httpResponse2.getH(), HttpStatusCode.n)) {
            logger = HttpCacheKt.a;
            if (LoggerJvmKt.a(logger)) {
                logger.j("Not modified response for " + httpResponse2.getF().d().getG() + ", replying from cache");
            }
            HttpRequest httpRequestD3 = httpResponse2.getF().d();
            HttpCache$Companion$install$2$responseFromCache$1 httpCache$Companion$install$2$responseFromCache$2 = new HttpCache$Companion$install$2$responseFromCache$1(3, this.m, HttpCache.class, "findAndRefresh", "findAndRefresh(Lio/ktor/client/request/HttpRequest;Lio/ktor/client/statement/HttpResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            this.k = pipelineContext;
            this.l = null;
            this.j = 4;
            objA = HttpCacheValidationKt.a(httpRequestD3, httpResponse2, httpCache$Companion$install$2$responseFromCache$2, this);
            if (objA != coroutineSingletons) {
                httpResponse = (HttpResponse) objA;
                httpClient.n.a(HttpCache.f, httpResponse);
                this.k = null;
                this.l = null;
                this.j = 5;
                if (pipelineContext.f(httpResponse, this) == coroutineSingletons) {
                }
            }
            return coroutineSingletons;
        }
        return unit;
    }
}
