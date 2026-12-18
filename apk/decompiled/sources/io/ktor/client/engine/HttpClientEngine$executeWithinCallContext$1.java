package io.ktor.client.engine;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.request.HttpRequestData;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.engine.HttpClientEngine", f = "HttpClientEngine.kt", l = {175, 184}, m = "executeWithinCallContext", v = 1)
final class HttpClientEngine$executeWithinCallContext$1 extends ContinuationImpl {
    public HttpRequestData i;
    public /* synthetic */ Object j;
    public final /* synthetic */ HttpClientEngine k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpClientEngine$executeWithinCallContext$1(HttpClientEngine httpClientEngine, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.k = httpClientEngine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Integer.MIN_VALUE;
        return this.k.t0(null, this);
    }
}
