package io.ktor.client.plugins.cache.storage;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.call.SavedHttpCall;
import io.ktor.client.plugins.cache.HttpCacheEntry;
import io.ktor.client.plugins.cache.HttpCacheEntryKt;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HeadersImpl;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.Url;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.io.Source;
import kotlinx.io.SourcesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class HttpCacheStorageKt {
    public static final List a;
    public static final List b;
    public static final ArrayList c;
    public static final List d;

    static {
        List listH = CollectionsKt.H("Connection", "TE", "Transfer-Encoding", "Upgrade", "Content-Range", "Keep-Alive", "Proxy-Connection");
        a = listH;
        List listH2 = CollectionsKt.H("Proxy-Authenticate", "Proxy-Authentication-Info", "Proxy-Authorization");
        b = listH2;
        c = CollectionsKt.P(listH, listH2);
        d = CollectionsKt.H("close", "keep-alive", "upgrade");
    }

    public static final boolean a(String str, ArrayList arrayList) {
        if (arrayList == null || !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (StringsKt.w((String) obj, str, true)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final HttpResponse b(final CachedResponseData cachedResponseData, HttpClient httpClient, HttpRequest httpRequest, final CoroutineContext coroutineContext) {
        cachedResponseData.getClass();
        httpClient.getClass();
        coroutineContext.getClass();
        return new SavedHttpCall(httpClient, httpRequest, new HttpResponse(cachedResponseData, coroutineContext) { // from class: io.ktor.client.plugins.cache.storage.HttpCacheStorageKt$createResponse$response$1
            public final HttpStatusCode f;
            public final HttpProtocolVersion g;
            public final GMTDate h;
            public final GMTDate i;
            public final HeadersImpl j;
            public final CoroutineContext k;

            {
                this.f = cachedResponseData.b;
                this.g = cachedResponseData.e;
                this.h = cachedResponseData.c;
                this.i = cachedResponseData.d;
                this.j = cachedResponseData.g;
                this.k = coroutineContext;
            }

            @Override // io.ktor.client.statement.HttpResponse
            /* JADX INFO: renamed from: K0 */
            public final HttpClientCall getF() {
                throw new IllegalStateException("This is a fake response");
            }

            @Override // io.ktor.http.HttpMessage
            /* JADX INFO: renamed from: a */
            public final Headers getM() {
                return this.j;
            }

            @Override // io.ktor.client.statement.HttpResponse
            /* JADX INFO: renamed from: b */
            public final ByteReadChannel getL() {
                throw new IllegalStateException("This is a fake response");
            }

            @Override // io.ktor.client.statement.HttpResponse
            /* JADX INFO: renamed from: d, reason: from getter */
            public final GMTDate getH() {
                return this.h;
            }

            @Override // io.ktor.client.statement.HttpResponse
            /* JADX INFO: renamed from: e, reason: from getter */
            public final GMTDate getI() {
                return this.i;
            }

            @Override // io.ktor.client.statement.HttpResponse
            /* JADX INFO: renamed from: f, reason: from getter */
            public final HttpStatusCode getF() {
                return this.f;
            }

            @Override // kotlinx.coroutines.CoroutineScope
            /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
            public final CoroutineContext getK() {
                return this.k;
            }

            @Override // io.ktor.client.statement.HttpResponse
            /* JADX INFO: renamed from: h, reason: from getter */
            public final HttpProtocolVersion getG() {
                return this.g;
            }
        }, cachedResponseData.i).e();
    }

    public static final ArrayList c(Headers headers) {
        Set setO0;
        String strC = headers.c("Connection");
        if (strC == null) {
            setO0 = EmptySet.f;
        } else {
            int i = 0;
            List listO = StringsKt.O(strC, new char[]{','});
            ArrayList arrayList = new ArrayList(CollectionsKt.o(listO, 10));
            Iterator it = listO.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt.f0((String) it.next()).toString());
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                String str = (String) obj;
                if (str.length() > 0) {
                    String lowerCase = str.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    if (!d.contains(lowerCase)) {
                        arrayList2.add(obj);
                    }
                }
            }
            setO0 = CollectionsKt.o0(arrayList2);
        }
        boolean zIsEmpty = setO0.isEmpty();
        ArrayList arrayList3 = c;
        return zIsEmpty ? arrayList3 : CollectionsKt.P(arrayList3, setO0);
    }

    public static final HeadersImpl d(Headers headers) {
        headers.getClass();
        ArrayList arrayListC = c(headers);
        Headers.Companion companion = Headers.a;
        HeadersBuilder headersBuilder = new HeadersBuilder();
        for (Map.Entry entry : headers.e()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (!a(str, arrayListC)) {
                headersBuilder.c(str, list);
            }
        }
        return headersBuilder.l();
    }

    public static final HeadersImpl e(Headers headers, Headers headers2) {
        headers.getClass();
        headers2.getClass();
        Headers.Companion companion = Headers.a;
        HeadersBuilder headersBuilder = new HeadersBuilder();
        headersBuilder.f(headers);
        ArrayList arrayListO = CollectionsKt.O("Content-Length", c(headers2));
        for (Map.Entry entry : headers2.e()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (!a(str, arrayListO)) {
                str.getClass();
                headersBuilder.a.remove(str);
                headersBuilder.c(str, list);
            }
        }
        return headersBuilder.l();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object f(CacheStorage cacheStorage, HttpResponse httpResponse, Map map, ContinuationImpl continuationImpl) throws EOFException {
        HttpCacheStorageKt$store$3 httpCacheStorageKt$store$3;
        Url url;
        CacheStorage cacheStorage2;
        HttpResponse httpResponse2;
        Map map2;
        if (continuationImpl instanceof HttpCacheStorageKt$store$3) {
            httpCacheStorageKt$store$3 = (HttpCacheStorageKt$store$3) continuationImpl;
            int i = httpCacheStorageKt$store$3.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                httpCacheStorageKt$store$3.o = i - Integer.MIN_VALUE;
            } else {
                httpCacheStorageKt$store$3 = new HttpCacheStorageKt$store$3(continuationImpl);
            }
        } else {
            httpCacheStorageKt$store$3 = new HttpCacheStorageKt$store$3(continuationImpl);
        }
        Object objY = httpCacheStorageKt$store$3.n;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = httpCacheStorageKt$store$3.o;
        if (i2 == 0) {
            ResultKt.b(objY);
            url = httpResponse.getF().d().getH();
            ByteReadChannel byteReadChannelB = httpResponse.getL();
            cacheStorage2 = cacheStorage;
            httpCacheStorageKt$store$3.i = cacheStorage2;
            httpResponse2 = httpResponse;
            httpCacheStorageKt$store$3.j = httpResponse2;
            httpCacheStorageKt$store$3.k = map;
            httpCacheStorageKt$store$3.l = url;
            httpCacheStorageKt$store$3.o = 1;
            objY = ByteReadChannelOperationsKt.y(byteReadChannelB, httpCacheStorageKt$store$3);
            if (objY != coroutineSingletons) {
                map2 = map;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            CachedResponseData cachedResponseData = httpCacheStorageKt$store$3.m;
            ResultKt.b(objY);
            return cachedResponseData;
        }
        url = httpCacheStorageKt$store$3.l;
        Map map3 = (Map) httpCacheStorageKt$store$3.k;
        HttpResponse httpResponse3 = httpCacheStorageKt$store$3.j;
        CacheStorage cacheStorage3 = httpCacheStorageKt$store$3.i;
        ResultKt.b(objY);
        httpResponse2 = httpResponse3;
        cacheStorage2 = cacheStorage3;
        map2 = map3;
        Source source = (Source) objY;
        source.getClass();
        byte[] bArrD = SourcesKt.d(source, -1);
        CachedResponseData cachedResponseData2 = new CachedResponseData(httpResponse2.getF().d().getH(), httpResponse2.getF(), httpResponse2.getH(), httpResponse2.getI(), httpResponse2.getG(), HttpCacheEntryKt.b(httpResponse2), d(httpResponse2.getM()), map2, bArrD);
        httpCacheStorageKt$store$3.i = null;
        httpCacheStorageKt$store$3.j = null;
        httpCacheStorageKt$store$3.k = null;
        httpCacheStorageKt$store$3.l = null;
        httpCacheStorageKt$store$3.m = cachedResponseData2;
        httpCacheStorageKt$store$3.o = 2;
        return cacheStorage2.d(url, cachedResponseData2, httpCacheStorageKt$store$3) == coroutineSingletons ? coroutineSingletons : cachedResponseData2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object g(HttpCacheStorage httpCacheStorage, Url url, HttpResponse httpResponse, ContinuationImpl continuationImpl) {
        HttpCacheStorageKt$store$1 httpCacheStorageKt$store$1;
        if (continuationImpl instanceof HttpCacheStorageKt$store$1) {
            httpCacheStorageKt$store$1 = (HttpCacheStorageKt$store$1) continuationImpl;
            int i = httpCacheStorageKt$store$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                httpCacheStorageKt$store$1.l = i - Integer.MIN_VALUE;
            } else {
                httpCacheStorageKt$store$1 = new HttpCacheStorageKt$store$1(continuationImpl);
            }
        } else {
            httpCacheStorageKt$store$1 = new HttpCacheStorageKt$store$1(continuationImpl);
        }
        Object objA = httpCacheStorageKt$store$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = httpCacheStorageKt$store$1.l;
        if (i2 == 0) {
            ResultKt.b(objA);
            httpCacheStorageKt$store$1.i = httpCacheStorage;
            httpCacheStorageKt$store$1.j = url;
            httpCacheStorageKt$store$1.l = 1;
            objA = HttpCacheEntryKt.a(httpResponse, httpCacheStorageKt$store$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            url = httpCacheStorageKt$store$1.j;
            httpCacheStorage = httpCacheStorageKt$store$1.i;
            ResultKt.b(objA);
        }
        HttpCacheEntry httpCacheEntry = (HttpCacheEntry) objA;
        httpCacheStorage.a(url, httpCacheEntry);
        return httpCacheEntry;
    }
}
