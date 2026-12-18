package io.ktor.client.plugins;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.HttpClient;
import io.ktor.client.plugins.api.ClientHook;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestPipeline;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002@\u0012<\u0012:\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u001a\u0012\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00020\u0001¨\u0006\b"}, d2 = {"Lio/ktor/client/plugins/SetupRequestContext;", "Lio/ktor/client/plugins/api/ClientHook;", "Lkotlin/Function3;", "Lio/ktor/client/request/HttpRequestBuilder;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class SetupRequestContext implements ClientHook<Function3<? super HttpRequestBuilder, ? super Function1<? super Continuation<? super Unit>, ? extends Object>, ? super Continuation<? super Unit>, ? extends Object>> {
    public static final SetupRequestContext a = new SetupRequestContext();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.ktor.client.plugins.api.ClientHook
    public final void a(HttpClient httpClient, SuspendLambda suspendLambda) {
        httpClient.getClass();
        httpClient.i.g(HttpRequestPipeline.g, new SetupRequestContext$install$1((Function3) suspendLambda, null));
    }
}
