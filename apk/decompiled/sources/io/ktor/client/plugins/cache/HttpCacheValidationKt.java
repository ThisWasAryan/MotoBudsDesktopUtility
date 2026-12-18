package io.ktor.client.plugins.cache;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.Headers;
import io.ktor.http.Url;
import io.ktor.http.content.EntityTagVersion;
import io.ktor.http.content.VersionCheckResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class HttpCacheValidationKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(HttpRequest httpRequest, HttpResponse httpResponse, Function3 function3, ContinuationImpl continuationImpl) {
        HttpCacheValidationKt$refreshNotModifiedResponse$1 httpCacheValidationKt$refreshNotModifiedResponse$1;
        if (continuationImpl instanceof HttpCacheValidationKt$refreshNotModifiedResponse$1) {
            httpCacheValidationKt$refreshNotModifiedResponse$1 = (HttpCacheValidationKt$refreshNotModifiedResponse$1) continuationImpl;
            int i = httpCacheValidationKt$refreshNotModifiedResponse$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                httpCacheValidationKt$refreshNotModifiedResponse$1.l = i - Integer.MIN_VALUE;
            } else {
                httpCacheValidationKt$refreshNotModifiedResponse$1 = new HttpCacheValidationKt$refreshNotModifiedResponse$1(continuationImpl);
            }
        } else {
            httpCacheValidationKt$refreshNotModifiedResponse$1 = new HttpCacheValidationKt$refreshNotModifiedResponse$1(continuationImpl);
        }
        Object objG = httpCacheValidationKt$refreshNotModifiedResponse$1.k;
        Object obj = CoroutineSingletons.f;
        int i2 = httpCacheValidationKt$refreshNotModifiedResponse$1.l;
        if (i2 == 0) {
            ResultKt.b(objG);
            httpCacheValidationKt$refreshNotModifiedResponse$1.i = httpRequest;
            httpCacheValidationKt$refreshNotModifiedResponse$1.j = httpResponse;
            httpCacheValidationKt$refreshNotModifiedResponse$1.l = 1;
            objG = function3.g(httpRequest, httpResponse, httpCacheValidationKt$refreshNotModifiedResponse$1);
            if (objG == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            httpResponse = httpCacheValidationKt$refreshNotModifiedResponse$1.j;
            httpRequest = httpCacheValidationKt$refreshNotModifiedResponse$1.i;
            ResultKt.b(objG);
        }
        HttpResponse httpResponse2 = (HttpResponse) objG;
        if (httpResponse2 == null) {
            Url h = httpRequest.getH();
            h.getClass();
            throw new InvalidCacheStateException("The entry for url: " + h + " was removed from cache");
        }
        if (HttpCacheEntryKt.c(httpResponse2).size() != HttpCacheEntryKt.c(httpResponse).size()) {
            HttpCacheKt.a.i("Vary header mismatch on cached response for " + httpRequest.getH() + ". Received 304 Not Modified with Vary: " + HttpCacheEntryKt.c(httpResponse) + " but cached response has Vary: " + HttpCacheEntryKt.c(httpResponse2) + ". According to RFC 9110 §15.4.5 and RFC 9111 §4.1, the server must include the full Vary header in 304 responses. Proceeding with cached response despite Vary mismatch. Consider reporting this issue to the server maintainers.");
        }
        return httpResponse2;
    }

    public static final Object b(List list, HttpResponse httpResponse, Function1 function1) {
        httpResponse.getClass();
        Headers m = httpResponse.getM();
        if (!m.contains("ETag") && !m.contains("Last-Modified") && list.size() == 1) {
            Object objW = CollectionsKt.w(list);
            Headers headers = (Headers) function1.i(objW);
            if (headers.contains("ETag") || headers.contains("Last-Modified")) {
                return null;
            }
            return objW;
        }
        String strC = httpResponse.getM().c("ETag");
        if (strC == null) {
            return null;
        }
        for (Object obj : list) {
            String strC2 = ((Headers) function1.i(obj)).c("ETag");
            if (strC2 != null) {
                try {
                    EntityTagVersion entityTagVersion = EntityTagVersion.d;
                    if (EntityTagVersion.Companion.a(strC2).a(CollectionsKt.G(EntityTagVersion.Companion.a(strC))) == VersionCheckResult.g) {
                        return obj;
                    }
                } catch (Throwable th) {
                    new Result.Failure(th);
                }
            }
        }
        return null;
    }
}
