package io.ktor.client.plugins.cache.storage;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.http.HeadersImpl;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.Url;
import io.ktor.util.date.GMTDate;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/cache/storage/CachedResponseData;", "", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class CachedResponseData {
    public final Url a;
    public final HttpStatusCode b;
    public final GMTDate c;
    public final GMTDate d;
    public final HttpProtocolVersion e;
    public final GMTDate f;
    public final HeadersImpl g;
    public final Map h;
    public final byte[] i;

    public CachedResponseData(Url url, HttpStatusCode httpStatusCode, GMTDate gMTDate, GMTDate gMTDate2, HttpProtocolVersion httpProtocolVersion, GMTDate gMTDate3, HeadersImpl headersImpl, Map map, byte[] bArr) {
        url.getClass();
        httpStatusCode.getClass();
        gMTDate.getClass();
        gMTDate2.getClass();
        httpProtocolVersion.getClass();
        gMTDate3.getClass();
        map.getClass();
        bArr.getClass();
        this.a = url;
        this.b = httpStatusCode;
        this.c = gMTDate;
        this.d = gMTDate2;
        this.e = httpProtocolVersion;
        this.f = gMTDate3;
        this.g = headersImpl;
        this.h = map;
        this.i = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CachedResponseData)) {
            return false;
        }
        CachedResponseData cachedResponseData = (CachedResponseData) obj;
        return Intrinsics.a(this.a, cachedResponseData.a) && Intrinsics.a(this.h, cachedResponseData.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + (this.a.l.hashCode() * 31);
    }
}
