package io.ktor.client.plugins.cache;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.client.HttpClient;
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.client.plugins.cache.storage.CacheStorage;
import io.ktor.client.plugins.cache.storage.CachedResponseData;
import io.ktor.client.plugins.cache.storage.HttpCacheStorageKt;
import io.ktor.client.plugins.cache.storage.UnlimitedCacheStorage;
import io.ktor.client.plugins.cache.storage.UnlimitedStorage;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpSendPipeline;
import io.ktor.client.statement.HttpReceivePipeline;
import io.ktor.client.statement.HttpResponse;
import io.ktor.events.EventDefinition;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HeadersImpl;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.AttributeKey;
import io.ktor.util.date.GMTDate;
import io.ktor.util.pipeline.InvalidPhaseException;
import io.ktor.util.pipeline.PipelinePhase;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.KtorDsl;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeReference;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/client/plugins/cache/HttpCache;", "", "Config", "Companion", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class HttpCache {
    public static final AttributeKey e;
    public static final EventDefinition f;
    public final UnlimitedCacheStorage a;
    public final UnlimitedCacheStorage b;
    public final UnlimitedStorage c;
    public final UnlimitedStorage d;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"Lio/ktor/client/plugins/cache/HttpCache$Companion;", "Lio/ktor/client/plugins/HttpClientPlugin;", "Lio/ktor/client/plugins/cache/HttpCache$Config;", "Lio/ktor/client/plugins/cache/HttpCache;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion implements HttpClientPlugin<Config, HttpCache> {
        @Override // io.ktor.client.plugins.HttpClientPlugin
        public final void a(Object obj, HttpClient httpClient) throws InvalidPhaseException {
            HttpCache httpCache = (HttpCache) obj;
            httpCache.getClass();
            httpClient.getClass();
            PipelinePhase pipelinePhase = new PipelinePhase("Cache");
            HttpSendPipeline httpSendPipeline = httpClient.k;
            httpSendPipeline.f(HttpSendPipeline.h, pipelinePhase);
            httpSendPipeline.g(pipelinePhase, new HttpCache$Companion$install$1(httpCache, httpClient, null));
            PipelinePhase pipelinePhase2 = new PipelinePhase("Cache");
            HttpReceivePipeline httpReceivePipeline = httpClient.l;
            httpReceivePipeline.f(HttpReceivePipeline.h, pipelinePhase2);
            httpReceivePipeline.g(pipelinePhase2, new HttpCache$Companion$install$2(httpCache, httpClient, null));
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public final Object b(Function1 function1) {
            Config config = new Config();
            UnlimitedStorage unlimitedStorage = new UnlimitedStorage();
            UnlimitedStorage unlimitedStorage2 = new UnlimitedStorage();
            UnlimitedCacheStorage unlimitedCacheStorage = new UnlimitedCacheStorage();
            UnlimitedCacheStorage unlimitedCacheStorage2 = new UnlimitedCacheStorage();
            function1.i(config);
            return new HttpCache(unlimitedCacheStorage, unlimitedCacheStorage2, unlimitedStorage, unlimitedStorage2);
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        /* JADX INFO: renamed from: getKey */
        public final AttributeKey getC() {
            return HttpCache.e;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @KtorDsl
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/cache/HttpCache$Config;", "", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Config {
    }

    static {
        TypeReference typeReferenceB;
        ClassReference classReferenceA = Reflection.a(HttpCache.class);
        try {
            typeReferenceB = Reflection.b(HttpCache.class);
        } catch (Throwable unused) {
            typeReferenceB = null;
        }
        e = new AttributeKey("HttpCache", new TypeInfo(classReferenceA, typeReferenceB));
        f = new EventDefinition();
    }

    public HttpCache(UnlimitedCacheStorage unlimitedCacheStorage, UnlimitedCacheStorage unlimitedCacheStorage2, UnlimitedStorage unlimitedStorage, UnlimitedStorage unlimitedStorage2) {
        this.a = unlimitedCacheStorage;
        this.b = unlimitedCacheStorage2;
        this.c = unlimitedStorage;
        this.d = unlimitedStorage2;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0129  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    public static final Object a(HttpCache httpCache, HttpRequest httpRequest, HttpResponse httpResponse, Continuation continuation) {
        HttpCache$findAndRefresh$1 httpCache$findAndRefresh$1;
        Url url;
        HttpResponse httpResponse2;
        CacheStorage cacheStorage;
        boolean z;
        HttpRequest httpRequest2;
        boolean z2;
        HttpRequest httpRequest3;
        CachedResponseData cachedResponseData;
        CacheStorage cacheStorage2;
        HttpRequest httpRequest4;
        CachedResponseData cachedResponseData2;
        Url g;
        HttpResponse httpResponse3;
        httpCache.getClass();
        if (continuation instanceof HttpCache$findAndRefresh$1) {
            httpCache$findAndRefresh$1 = (HttpCache$findAndRefresh$1) continuation;
            int i = httpCache$findAndRefresh$1.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                httpCache$findAndRefresh$1.q = i - Integer.MIN_VALUE;
            } else {
                httpCache$findAndRefresh$1 = new HttpCache$findAndRefresh$1(httpCache, continuation);
            }
        } else {
            httpCache$findAndRefresh$1 = new HttpCache$findAndRefresh$1(httpCache, continuation);
        }
        HttpCache$findAndRefresh$1 httpCache$findAndRefresh$2 = httpCache$findAndRefresh$1;
        Object obj = httpCache$findAndRefresh$2.o;
        Object obj2 = CoroutineSingletons.f;
        int i2 = httpCache$findAndRefresh$2.q;
        if (i2 == 0) {
            ResultKt.b(obj);
            Url g2 = httpResponse.getF().d().getG();
            boolean zContains = HttpMessagePropertiesKt.a(httpResponse).contains(CacheControl.c);
            CacheStorage cacheStorage3 = zContains ? httpCache.d : httpCache.c;
            httpCache$findAndRefresh$2.i = httpRequest;
            httpCache$findAndRefresh$2.j = httpResponse;
            httpCache$findAndRefresh$2.k = g2;
            httpCache$findAndRefresh$2.l = cacheStorage3;
            httpCache$findAndRefresh$2.n = zContains;
            httpCache$findAndRefresh$2.q = 1;
            url = g2;
            CacheStorage cacheStorage4 = cacheStorage3;
            Object objC = httpCache.c(cacheStorage4, httpResponse, url, httpRequest, httpCache$findAndRefresh$2);
            if (objC != obj2) {
                httpResponse2 = httpResponse;
                cacheStorage = cacheStorage4;
                obj = objC;
                z = zContains;
                httpRequest2 = httpRequest;
            }
            return obj2;
        }
        if (i2 == 1) {
            z = httpCache$findAndRefresh$2.n;
            cacheStorage = httpCache$findAndRefresh$2.l;
            url = httpCache$findAndRefresh$2.k;
            httpResponse2 = httpCache$findAndRefresh$2.j;
            httpRequest2 = httpCache$findAndRefresh$2.i;
            ResultKt.b(obj);
        } else {
            if (i2 == 2) {
                z = httpCache$findAndRefresh$2.n;
                cachedResponseData2 = httpCache$findAndRefresh$2.m;
                cacheStorage2 = httpCache$findAndRefresh$2.l;
                httpResponse2 = httpCache$findAndRefresh$2.j;
                httpRequest4 = httpCache$findAndRefresh$2.i;
                ResultKt.b(obj);
                z2 = z;
                cachedResponseData = cachedResponseData2;
                cacheStorage = cacheStorage2;
                httpRequest3 = httpRequest4;
                g = httpRequest3.getG();
                httpCache$findAndRefresh$2.i = httpRequest3;
                httpCache$findAndRefresh$2.j = httpResponse2;
                httpCache$findAndRefresh$2.k = null;
                httpCache$findAndRefresh$2.l = null;
                httpCache$findAndRefresh$2.m = cachedResponseData;
                httpCache$findAndRefresh$2.n = z2;
                httpCache$findAndRefresh$2.q = 3;
                if (cacheStorage.d(g, cachedResponseData, httpCache$findAndRefresh$2) != obj2) {
                    httpResponse3 = httpResponse2;
                }
                return obj2;
            }
            if (i2 != 3) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            cachedResponseData = httpCache$findAndRefresh$2.m;
            httpResponse3 = httpCache$findAndRefresh$2.j;
            httpRequest3 = httpCache$findAndRefresh$2.i;
            ResultKt.b(obj);
        }
        return HttpCacheStorageKt.b(cachedResponseData, httpRequest3.getF().f, httpRequest3, httpResponse3.getJ());
        CachedResponseData cachedResponseData3 = (CachedResponseData) obj;
        if (cachedResponseData3 == null) {
            return null;
        }
        Map map = cachedResponseData3.h;
        Map mapC = HttpCacheEntryKt.c(httpResponse2);
        Map map2 = mapC.isEmpty() ? map : mapC;
        HeadersImpl headersImplE = HttpCacheStorageKt.e(cachedResponseData3.g, httpResponse2.getJ());
        GMTDate gMTDateB = HttpCacheEntryKt.b(httpResponse2);
        map2.getClass();
        CachedResponseData cachedResponseData4 = new CachedResponseData(cachedResponseData3.a, cachedResponseData3.b, cachedResponseData3.c, cachedResponseData3.d, cachedResponseData3.e, gMTDateB, headersImplE, map2, cachedResponseData3.i);
        if (Intrinsics.a(map, map2)) {
            z2 = z;
            httpRequest3 = httpRequest2;
            cachedResponseData = cachedResponseData4;
            g = httpRequest3.getG();
            httpCache$findAndRefresh$2.i = httpRequest3;
            httpCache$findAndRefresh$2.j = httpResponse2;
            httpCache$findAndRefresh$2.k = null;
            httpCache$findAndRefresh$2.l = null;
            httpCache$findAndRefresh$2.m = cachedResponseData;
            httpCache$findAndRefresh$2.n = z2;
            httpCache$findAndRefresh$2.q = 3;
            if (cacheStorage.d(g, cachedResponseData, httpCache$findAndRefresh$2) != obj2) {
                httpResponse3 = httpResponse2;
                return HttpCacheStorageKt.b(cachedResponseData, httpRequest3.getF().f, httpRequest3, httpResponse3.getJ());
            }
        } else {
            httpCache$findAndRefresh$2.i = httpRequest2;
            httpCache$findAndRefresh$2.j = httpResponse2;
            httpCache$findAndRefresh$2.k = null;
            httpCache$findAndRefresh$2.l = cacheStorage;
            httpCache$findAndRefresh$2.m = cachedResponseData4;
            httpCache$findAndRefresh$2.n = z;
            httpCache$findAndRefresh$2.q = 2;
            if (cacheStorage.a(url, map, httpCache$findAndRefresh$2) != obj2) {
                cacheStorage2 = cacheStorage;
                httpRequest4 = httpRequest2;
                cachedResponseData2 = cachedResponseData4;
                z2 = z;
                cachedResponseData = cachedResponseData2;
                cacheStorage = cacheStorage2;
                httpRequest3 = httpRequest4;
                g = httpRequest3.getG();
                httpCache$findAndRefresh$2.i = httpRequest3;
                httpCache$findAndRefresh$2.j = httpResponse2;
                httpCache$findAndRefresh$2.k = null;
                httpCache$findAndRefresh$2.l = null;
                httpCache$findAndRefresh$2.m = cachedResponseData;
                httpCache$findAndRefresh$2.n = z2;
                httpCache$findAndRefresh$2.q = 3;
                if (cacheStorage.d(g, cachedResponseData, httpCache$findAndRefresh$2) != obj2) {
                    httpResponse3 = httpResponse2;
                    return HttpCacheStorageKt.b(cachedResponseData, httpRequest3.getF().f, httpRequest3, httpResponse3.getJ());
                }
            }
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public static final Object b(HttpCache httpCache, HttpRequestBuilder httpRequestBuilder, OutgoingContent outgoingContent, ContinuationImpl continuationImpl) {
        HttpCache$findResponse$1 httpCache$findResponse$1;
        Url urlB;
        Function1 function1A;
        Set set;
        Map map;
        httpCache.getClass();
        if (continuationImpl instanceof HttpCache$findResponse$1) {
            httpCache$findResponse$1 = (HttpCache$findResponse$1) continuationImpl;
            int i = httpCache$findResponse$1.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                httpCache$findResponse$1.n = i - Integer.MIN_VALUE;
            } else {
                httpCache$findResponse$1 = new HttpCache$findResponse$1(httpCache, continuationImpl);
            }
        } else {
            httpCache$findResponse$1 = new HttpCache$findResponse$1(httpCache, continuationImpl);
        }
        Object objC = httpCache$findResponse$1.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = httpCache$findResponse$1.n;
        if (i2 == 0) {
            ResultKt.b(objC);
            urlB = URLUtilsKt.b(httpRequestBuilder.a);
            function1A = HttpCacheKt.a(outgoingContent, new HttpCache$findResponse$lookup$1(1, httpRequestBuilder.c, HeadersBuilder.class, "get", "get(Ljava/lang/String;)Ljava/lang/String;", 0), new HttpCache$findResponse$lookup$2(1, httpRequestBuilder.c, HeadersBuilder.class, "getAll", "getAll(Ljava/lang/String;)Ljava/util/List;", 0));
            UnlimitedStorage unlimitedStorage = httpCache.d;
            httpCache$findResponse$1.i = urlB;
            httpCache$findResponse$1.j = function1A;
            httpCache$findResponse$1.n = 1;
            objC = unlimitedStorage.c(urlB, httpCache$findResponse$1);
            if (objC != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            function1A = httpCache$findResponse$1.j;
            urlB = httpCache$findResponse$1.i;
            ResultKt.b(objC);
        } else {
            if (i2 != 2) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            set = httpCache$findResponse$1.k;
            function1A = httpCache$findResponse$1.j;
            ResultKt.b(objC);
        }
        for (CachedResponseData cachedResponseData : SetsKt.c(set, (Iterable) objC)) {
            map = cachedResponseData.h;
            if (map.isEmpty() && !map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (!Intrinsics.a(function1A.i(str), (String) entry.getValue())) {
                    }
                }
            }
            return cachedResponseData;
        }
        return null;
        Set set2 = (Set) objC;
        UnlimitedStorage unlimitedStorage2 = httpCache.c;
        httpCache$findResponse$1.i = null;
        httpCache$findResponse$1.j = function1A;
        httpCache$findResponse$1.k = set2;
        httpCache$findResponse$1.n = 2;
        Object objC2 = unlimitedStorage2.c(urlB, httpCache$findResponse$1);
        if (objC2 != coroutineSingletons) {
            objC = objC2;
            set = set2;
            while (r0.hasNext()) {
                map = cachedResponseData.h;
                if (map.isEmpty()) {
                }
                return cachedResponseData;
            }
            return null;
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:47:0x0119 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x011a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:? A[LOOP:0: B:33:0x00d3->B:53:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[LOOP:1: B:39:0x00f1->B:54:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0075, code lost:
    
        if (r2 == r4) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(io.ktor.client.plugins.cache.storage.CacheStorage r19, io.ktor.client.statement.HttpResponse r20, io.ktor.http.Url r21, io.ktor.client.request.HttpRequest r22, kotlin.coroutines.jvm.internal.ContinuationImpl r23) {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.HttpCache.c(io.ktor.client.plugins.cache.storage.CacheStorage, io.ktor.client.statement.HttpResponse, io.ktor.http.Url, io.ktor.client.request.HttpRequest, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
