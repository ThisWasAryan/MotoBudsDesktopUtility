package io.ktor.client.plugins.cache;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.n3;
import io.ktor.client.plugins.cache.storage.CacheStorage;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.Url;
import io.ktor.util.AttributeKey;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.cache.HttpCache", f = "HttpCache.kt", l = {346, 349}, m = "selectResponseToUpdate", v = 1)
final class HttpCache$selectResponseToUpdate$1 extends ContinuationImpl {
    public CacheStorage i;
    public HttpResponse j;
    public Url k;
    public HttpRequest l;
    public n3 m;
    public /* synthetic */ Object n;
    public final /* synthetic */ HttpCache o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpCache$selectResponseToUpdate$1(HttpCache httpCache, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.o = httpCache;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Integer.MIN_VALUE;
        AttributeKey attributeKey = HttpCache.e;
        return this.o.c(null, null, null, null, this);
    }
}
