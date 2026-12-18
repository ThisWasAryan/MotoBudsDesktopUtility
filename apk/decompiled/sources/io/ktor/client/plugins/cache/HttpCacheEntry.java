package io.ktor.client.plugins.cache;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.call.SavedHttpCall;
import io.ktor.client.plugins.cache.storage.HttpCacheStorageKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.Headers;
import io.ktor.http.HeadersImpl;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.io.ByteReadChannel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/cache/HttpCacheEntry;", "", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class HttpCacheEntry {
    public final Map a;
    public final HttpResponse b;
    public final byte[] c;
    public final HeadersImpl d;

    public HttpCacheEntry(GMTDate gMTDate, Map map, HttpResponse httpResponse, byte[] bArr) {
        gMTDate.getClass();
        this.a = map;
        this.b = httpResponse;
        this.c = bArr;
        this.d = HttpCacheStorageKt.d(httpResponse.a());
    }

    public final HttpResponse a() {
        HttpResponse httpResponse = new HttpResponse() { // from class: io.ktor.client.plugins.cache.HttpCacheEntry$produceResponse$filteredResponse$1
            @Override // io.ktor.client.statement.HttpResponse
            public final HttpClientCall K0() {
                return this.f.b.K0();
            }

            @Override // io.ktor.http.HttpMessage
            public final Headers a() {
                return this.f.d;
            }

            @Override // io.ktor.client.statement.HttpResponse
            public final ByteReadChannel b() {
                return this.f.b.b();
            }

            @Override // io.ktor.client.statement.HttpResponse
            public final GMTDate d() {
                return this.f.b.d();
            }

            @Override // io.ktor.client.statement.HttpResponse
            public final GMTDate e() {
                return this.f.b.e();
            }

            @Override // io.ktor.client.statement.HttpResponse
            public final HttpStatusCode f() {
                return this.f.b.f();
            }

            @Override // kotlinx.coroutines.CoroutineScope
            /* JADX INFO: renamed from: getCoroutineContext */
            public final CoroutineContext getF() {
                return this.f.b.getF();
            }

            @Override // io.ktor.client.statement.HttpResponse
            public final HttpProtocolVersion h() {
                return this.f.b.h();
            }
        };
        HttpResponse httpResponse2 = this.b;
        return new SavedHttpCall(httpResponse2.K0().f, httpResponse2.K0().d(), httpResponse, this.c).e();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof HttpCacheEntry)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        return this.a.equals(((HttpCacheEntry) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
