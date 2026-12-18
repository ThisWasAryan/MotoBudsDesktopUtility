package io.ktor.client.plugins.cache;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.client.plugins.cache.storage.HttpCacheStorageKt;
import io.ktor.client.plugins.cache.storage.UnlimitedCacheStorage;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.HeaderValue;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.Url;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class HttpCacheLegacyKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(HttpCache httpCache, HttpResponse httpResponse, ContinuationImpl continuationImpl) {
        HttpCacheLegacyKt$cacheResponse$1 httpCacheLegacyKt$cacheResponse$1;
        if (continuationImpl instanceof HttpCacheLegacyKt$cacheResponse$1) {
            httpCacheLegacyKt$cacheResponse$1 = (HttpCacheLegacyKt$cacheResponse$1) continuationImpl;
            int i = httpCacheLegacyKt$cacheResponse$1.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                httpCacheLegacyKt$cacheResponse$1.j = i - Integer.MIN_VALUE;
            } else {
                httpCacheLegacyKt$cacheResponse$1 = new HttpCacheLegacyKt$cacheResponse$1(continuationImpl);
            }
        } else {
            httpCacheLegacyKt$cacheResponse$1 = new HttpCacheLegacyKt$cacheResponse$1(continuationImpl);
        }
        Object objG = httpCacheLegacyKt$cacheResponse$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = httpCacheLegacyKt$cacheResponse$1.j;
        if (i2 == 0) {
            ResultKt.b(objG);
            HttpRequest httpRequestD = httpResponse.getF().d();
            List listA = HttpMessagePropertiesKt.a(httpResponse);
            List listA2 = HttpMessagePropertiesKt.a(httpRequestD);
            UnlimitedCacheStorage unlimitedCacheStorage = listA.contains(CacheControl.c) ? httpCache.b : httpCache.a;
            HeaderValue headerValue = CacheControl.a;
            if (listA.contains(headerValue) || listA2.contains(headerValue)) {
                return httpResponse;
            }
            Url g = httpRequestD.getG();
            httpCache.getClass();
            httpCacheLegacyKt$cacheResponse$1.j = 1;
            objG = HttpCacheStorageKt.g(unlimitedCacheStorage, g, httpResponse, httpCacheLegacyKt$cacheResponse$1);
            if (objG == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(objG);
        }
        return ((HttpCacheEntry) objG).a();
    }
}
