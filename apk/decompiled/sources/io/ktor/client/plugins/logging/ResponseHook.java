package io.ktor.client.plugins.logging;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.uxcore.sdk.model.JsonConstants;
import io.ktor.client.HttpClient;
import io.ktor.client.plugins.api.ClientHook;
import io.ktor.client.statement.HttpReceivePipeline;
import io.ktor.client.statement.HttpResponse;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002>\u0012:\u00128\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0002¢\u0006\u0002\b\u000b0\u0001:\u0001\f¨\u0006\r"}, d2 = {"Lio/ktor/client/plugins/logging/ResponseHook;", "Lio/ktor/client/plugins/api/ClientHook;", "Lkotlin/Function3;", "Lio/ktor/client/plugins/logging/ResponseHook$Context;", "Lio/ktor/client/statement/HttpResponse;", "Lkotlin/ParameterName;", "name", JsonConstants.KEY_RESPONSE, "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "Context", "ktor-client-logging"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
final class ResponseHook implements ClientHook<Function3<? super Context, ? super HttpResponse, ? super Continuation<? super Unit>, ? extends Object>> {
    public static final ResponseHook a = new ResponseHook();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/logging/ResponseHook$Context;", "", "ktor-client-logging"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Context {
        public final PipelineContext a;

        public Context(PipelineContext pipelineContext) {
            pipelineContext.getClass();
            this.a = pipelineContext;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.ktor.client.plugins.api.ClientHook
    public final void a(HttpClient httpClient, SuspendLambda suspendLambda) {
        httpClient.getClass();
        httpClient.l.g(HttpReceivePipeline.h, new ResponseHook$install$1((Function3) suspendLambda, null));
    }
}
