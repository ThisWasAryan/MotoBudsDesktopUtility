package io.ktor.client.plugins.cache;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.gd;
import defpackage.n3;
import defpackage.p9;
import defpackage.u4;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.cache.storage.HttpCacheStorageKt;
import io.ktor.client.plugins.cache.storage.UnlimitedCacheStorage;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.Headers;
import io.ktor.http.HeadersImpl;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.Url;
import io.ktor.util.collections.ConcurrentMap;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.io.ByteReadChannel;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
final /* synthetic */ class HttpCacheLegacyKt$interceptReceiveLegacy$responseFromCache$1 extends AdaptedFunctionReference implements Function3<HttpRequest, HttpResponse, Continuation<? super HttpResponse>, Object>, SuspendFunction {
    /* JADX WARN: Code duplicated, block: B:27:0x009e  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:39:0x010d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0130  */
    /* JADX WARN: Code duplicated, block: B:64:0x012a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x012b A[EDGE_INSN: B:65:0x012b->B:43:0x012b BREAK  A[LOOP:2: B:31:0x00e9->B:67:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x012b A[EDGE_INSN: B:66:0x012b->B:43:0x012b BREAK  A[LOOP:2: B:31:0x00e9->B:67:?, LOOP_LABEL: LOOP:2: B:31:0x00e9->B:67:?], SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        n3 n3VarA;
        Iterable iterable;
        List listB0;
        Iterator it;
        Object next;
        final HttpCacheEntry httpCacheEntry;
        Map map;
        Iterator it2;
        Map.Entry entry;
        Object next2;
        Map.Entry entry2;
        HttpRequest httpRequest = (HttpRequest) obj;
        HttpResponse httpResponse = (HttpResponse) obj2;
        HttpCache httpCache = (HttpCache) this.f;
        Url g = httpResponse.getF().d().getG();
        UnlimitedCacheStorage unlimitedCacheStorage = HttpMessagePropertiesKt.a(httpResponse).contains(CacheControl.c) ? httpCache.b : httpCache.a;
        ConcurrentMap concurrentMap = unlimitedCacheStorage.a;
        Map mapC = HttpCacheEntryKt.c(httpResponse);
        if (mapC.isEmpty()) {
            mapC = null;
        }
        if (mapC != null) {
            g.getClass();
            Iterator it3 = ((Set) concurrentMap.a(g, new p9(25))).iterator();
            loop0: while (true) {
                if (!it3.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it3.next();
                HttpCacheEntry httpCacheEntry2 = (HttpCacheEntry) next2;
                if (!mapC.isEmpty()) {
                    Iterator it4 = mapC.entrySet().iterator();
                    do {
                        if (!it4.hasNext()) {
                            break loop0;
                        }
                        entry2 = (Map.Entry) it4.next();
                    } while (Intrinsics.a(httpCacheEntry2.a.get((String) entry2.getKey()), (String) entry2.getValue()));
                } else {
                    break;
                }
            }
            httpCacheEntry = (HttpCacheEntry) next2;
            if (httpCacheEntry == null) {
                n3VarA = HttpCacheKt.a(httpRequest.getI(), new HttpCacheLegacyKt$selectResponseToUpdate$requestHeaders$1(1, httpRequest.getL(), Headers.class, "get", "get(Ljava/lang/String;)Ljava/lang/String;", 0), new HttpCacheLegacyKt$selectResponseToUpdate$requestHeaders$2(1, httpRequest.getL(), Headers.class, "getAll", "getAll(Ljava/lang/String;)Ljava/util/List;", 0));
                g.getClass();
                iterable = (Set) unlimitedCacheStorage.a.f.get(g);
                if (iterable == null) {
                    iterable = EmptySet.f;
                }
                listB0 = CollectionsKt.b0(iterable, new HttpCacheLegacyKt$selectResponseToUpdate$$inlined$sortedByDescending$1());
                it = listB0.iterator();
                loop2: while (true) {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    map = ((HttpCacheEntry) next).a;
                    if (map.isEmpty()) {
                        it2 = map.entrySet().iterator();
                        do {
                            if (it2.hasNext()) {
                                break loop2;
                            }
                            entry = (Map.Entry) it2.next();
                        } while (n3VarA.i((String) entry.getKey()).equals((String) entry.getValue()));
                    } else {
                        break;
                    }
                }
                httpCacheEntry = (HttpCacheEntry) next;
                if (httpCacheEntry == null) {
                    httpCacheEntry = (HttpCacheEntry) HttpCacheValidationKt.b(listB0, httpResponse, new u4(22));
                }
            }
        } else {
            n3VarA = HttpCacheKt.a(httpRequest.getI(), new HttpCacheLegacyKt$selectResponseToUpdate$requestHeaders$1(1, httpRequest.getL(), Headers.class, "get", "get(Ljava/lang/String;)Ljava/lang/String;", 0), new HttpCacheLegacyKt$selectResponseToUpdate$requestHeaders$2(1, httpRequest.getL(), Headers.class, "getAll", "getAll(Ljava/lang/String;)Ljava/util/List;", 0));
            g.getClass();
            iterable = (Set) unlimitedCacheStorage.a.f.get(g);
            if (iterable == null) {
                iterable = EmptySet.f;
            }
            listB0 = CollectionsKt.b0(iterable, new HttpCacheLegacyKt$selectResponseToUpdate$$inlined$sortedByDescending$1());
            it = listB0.iterator();
            loop2: while (true) {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                map = ((HttpCacheEntry) next).a;
                if (map.isEmpty()) {
                    it2 = map.entrySet().iterator();
                    do {
                        if (it2.hasNext()) {
                            break loop2;
                            break loop2;
                        }
                        entry = (Map.Entry) it2.next();
                    } while (n3VarA.i((String) entry.getKey()).equals((String) entry.getValue()));
                } else {
                    break;
                    break;
                }
            }
            httpCacheEntry = (HttpCacheEntry) next;
            if (httpCacheEntry == null) {
                httpCacheEntry = (HttpCacheEntry) HttpCacheValidationKt.b(listB0, httpResponse, new u4(22));
            }
        }
        if (httpCacheEntry == null) {
            return null;
        }
        Map map2 = httpCacheEntry.a;
        Map mapC2 = HttpCacheEntryKt.c(httpResponse);
        boolean zIsEmpty = mapC2.isEmpty();
        Map map3 = mapC2;
        if (zIsEmpty) {
            map3 = map2;
        }
        final HeadersImpl headersImplE = HttpCacheStorageKt.e(httpCacheEntry.d, httpResponse.getL());
        httpCache.getClass();
        HttpCacheEntry httpCacheEntry3 = new HttpCacheEntry(HttpCacheEntryKt.b(httpResponse), map3, new HttpResponse(headersImplE, httpCacheEntry) { // from class: io.ktor.client.plugins.cache.HttpCacheEntryKt$withFreshenedMetadata$freshenedResponse$1
            public final HeadersImpl f;
            public final /* synthetic */ HttpCacheEntry g;

            {
                this.g = httpCacheEntry;
                this.f = headersImplE;
            }

            @Override // io.ktor.client.statement.HttpResponse
            /* JADX INFO: renamed from: K0 */
            public final HttpClientCall getF() {
                return this.g.b.getF();
            }

            @Override // io.ktor.http.HttpMessage
            /* JADX INFO: renamed from: a */
            public final Headers getL() {
                return this.f;
            }

            @Override // io.ktor.client.statement.HttpResponse
            /* JADX INFO: renamed from: b */
            public final ByteReadChannel getL() {
                return this.g.b.getL();
            }

            @Override // io.ktor.client.statement.HttpResponse
            /* JADX INFO: renamed from: d */
            public final GMTDate getJ() {
                return this.g.b.getJ();
            }

            @Override // io.ktor.client.statement.HttpResponse
            /* JADX INFO: renamed from: e */
            public final GMTDate getK() {
                return this.g.b.getK();
            }

            @Override // io.ktor.client.statement.HttpResponse
            /* JADX INFO: renamed from: f */
            public final HttpStatusCode getH() {
                return this.g.b.getH();
            }

            @Override // kotlinx.coroutines.CoroutineScope
            /* JADX INFO: renamed from: getCoroutineContext */
            public final CoroutineContext getM() {
                return this.g.b.getM();
            }

            @Override // io.ktor.client.statement.HttpResponse
            /* JADX INFO: renamed from: h */
            public final HttpProtocolVersion getI() {
                return this.g.b.getI();
            }
        }, httpCacheEntry.c);
        if (!map2.equals(map3)) {
            g.getClass();
            Set set = (Set) concurrentMap.f.get(g);
            if (set != null) {
                CollectionsKt.S(set, new gd(map2, 0));
            }
        }
        unlimitedCacheStorage.a(g, httpCacheEntry3);
        return httpCacheEntry3.a();
    }
}
