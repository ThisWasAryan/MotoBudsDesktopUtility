package io.ktor.client.plugins;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.uxcore.sdk.model.JsonConstants;
import defpackage.d8;
import defpackage.j;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.engine.HttpClientEngineCapabilityKt;
import io.ktor.client.plugins.api.Send;
import io.ktor.client.plugins.sse.SSEClientContent;
import io.ktor.client.request.ClientUpgradeContent;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.URLProtocol;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.JobSupport;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lio/ktor/client/call/HttpClientCall;", "Lio/ktor/client/plugins/api/Send$Sender;", JsonConstants.KEY_REQUEST, "Lio/ktor/client/request/HttpRequestBuilder;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.HttpTimeoutKt$HttpTimeout$3$1", f = "HttpTimeout.kt", l = {169}, m = "invokeSuspend", v = 1)
public final class HttpTimeoutKt$HttpTimeout$3$1 extends SuspendLambda implements Function3<Send.Sender, HttpRequestBuilder, Continuation<? super HttpClientCall>, Object> {
    public int j;
    public /* synthetic */ Send.Sender k;
    public /* synthetic */ HttpRequestBuilder l;
    public final /* synthetic */ Long m;
    public final /* synthetic */ Long n;
    public final /* synthetic */ Long o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpTimeoutKt$HttpTimeout$3$1(Long l, Long l2, Long l3, Continuation continuation) {
        super(3, continuation);
        this.m = l;
        this.n = l2;
        this.o = l3;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        Long l = this.n;
        Long l2 = this.o;
        HttpTimeoutKt$HttpTimeout$3$1 httpTimeoutKt$HttpTimeout$3$1 = new HttpTimeoutKt$HttpTimeout$3$1(this.m, l, l2, (Continuation) obj3);
        httpTimeoutKt$HttpTimeout$3$1.k = (Send.Sender) obj;
        httpTimeoutKt$HttpTimeout$3$1.l = (HttpRequestBuilder) obj2;
        return httpTimeoutKt$HttpTimeout$3$1.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0046  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Send.Sender sender = this.k;
        HttpRequestBuilder httpRequestBuilder = this.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i != 0) {
            if (i == 1) {
                ResultKt.b(obj);
                return obj;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj);
        Logger logger = HttpTimeoutKt.a;
        URLProtocol uRLProtocolD = httpRequestBuilder.a.d();
        uRLProtocolD.getClass();
        String str = uRLProtocolD.f;
        int i2 = 0;
        if (str.equals("ws") || str.equals("wss")) {
            z = false;
        } else {
            Object obj2 = httpRequestBuilder.d;
            if ((obj2 instanceof ClientUpgradeContent) || (obj2 instanceof SSEClientContent)) {
                z = false;
            } else {
                z = true;
            }
        }
        Map map = (Map) httpRequestBuilder.f.e(HttpClientEngineCapabilityKt.a);
        HttpTimeoutCapability httpTimeoutCapability = HttpTimeoutCapability.a;
        HttpTimeoutConfig httpTimeoutConfig = (HttpTimeoutConfig) (map != null ? map.get(httpTimeoutCapability) : null);
        Long l = this.o;
        Long l2 = this.n;
        Long l3 = this.m;
        if (httpTimeoutConfig == null && ((z && l3 != null) || l2 != null || l != null)) {
            httpTimeoutConfig = new HttpTimeoutConfig();
            httpRequestBuilder.d(httpTimeoutCapability, httpTimeoutConfig);
        }
        if (httpTimeoutConfig != null) {
            Long l4 = httpTimeoutConfig.b;
            if (l4 != null) {
                l2 = l4;
            }
            HttpTimeoutConfig.a(l2);
            httpTimeoutConfig.b = l2;
            Long l5 = httpTimeoutConfig.c;
            if (l5 != null) {
                l = l5;
            }
            HttpTimeoutConfig.a(l);
            httpTimeoutConfig.c = l;
            if (z) {
                Long l6 = httpTimeoutConfig.a;
                if (l6 != null) {
                    l3 = l6;
                }
                HttpTimeoutConfig.a(l3);
                httpTimeoutConfig.a = l3;
                if (l3 != null && l3.longValue() != Long.MAX_VALUE) {
                    ((JobSupport) httpRequestBuilder.e).L0(new d8(i2, BuildersKt.c(sender, new CoroutineName("request-timeout"), null, new HttpTimeoutKt$applyRequestTimeout$killer$1(l3, httpRequestBuilder, httpRequestBuilder.e, null), 2)));
                }
            }
        }
        this.k = null;
        this.l = null;
        this.j = 1;
        Object objA = sender.f.a(httpRequestBuilder, this);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }
}
