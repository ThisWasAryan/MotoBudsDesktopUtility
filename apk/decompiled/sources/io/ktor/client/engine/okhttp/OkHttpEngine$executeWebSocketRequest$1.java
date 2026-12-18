package io.ktor.client.engine.okhttp;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.request.HttpRequestData;
import io.ktor.util.date.GMTDate;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.engine.okhttp.OkHttpEngine", f = "OkHttpEngine.kt", l = {96}, m = "executeWebSocketRequest", v = 1)
final class OkHttpEngine$executeWebSocketRequest$1 extends ContinuationImpl {
    public CoroutineContext i;
    public HttpRequestData j;
    public GMTDate k;
    public OkHttpWebsocketSession l;
    public /* synthetic */ Object m;
    public final /* synthetic */ OkHttpEngine n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OkHttpEngine$executeWebSocketRequest$1(OkHttpEngine okHttpEngine, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.n = okHttpEngine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Integer.MIN_VALUE;
        Lazy lazy = OkHttpEngine.o;
        return this.n.e(null, null, null, null, this);
    }
}
