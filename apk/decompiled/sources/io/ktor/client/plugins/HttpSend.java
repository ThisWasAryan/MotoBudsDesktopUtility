package io.ktor.client.plugins;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.client.request.HttpSendPipeline;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.KtorDsl;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeReference;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lio/ktor/client/plugins/HttpSend;", "", "Config", "Plugin", "InterceptedSender", "DefaultSender", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class HttpSend {
    public static final Plugin b = new Plugin();
    public static final AttributeKey c;
    public final ArrayList a = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @KtorDsl
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/HttpSend$Config;", "", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Config {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/HttpSend$DefaultSender;", "Lio/ktor/client/plugins/Sender;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class DefaultSender implements Sender {
        public final int a;
        public final HttpClient b;
        public int c;
        public HttpClientCall d;

        public DefaultSender(int i, HttpClient httpClient) {
            httpClient.getClass();
            this.a = i;
            this.b = httpClient;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // io.ktor.client.plugins.Sender
        public final Object a(HttpRequestBuilder httpRequestBuilder, ContinuationImpl continuationImpl) {
            HttpSend$DefaultSender$execute$1 httpSend$DefaultSender$execute$1;
            if (continuationImpl instanceof HttpSend$DefaultSender$execute$1) {
                httpSend$DefaultSender$execute$1 = (HttpSend$DefaultSender$execute$1) continuationImpl;
                int i = httpSend$DefaultSender$execute$1.k;
                if ((i & Integer.MIN_VALUE) != 0) {
                    httpSend$DefaultSender$execute$1.k = i - Integer.MIN_VALUE;
                } else {
                    httpSend$DefaultSender$execute$1 = new HttpSend$DefaultSender$execute$1(this, continuationImpl);
                }
            } else {
                httpSend$DefaultSender$execute$1 = new HttpSend$DefaultSender$execute$1(this, continuationImpl);
            }
            Object objA = httpSend$DefaultSender$execute$1.i;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i2 = httpSend$DefaultSender$execute$1.k;
            if (i2 == 0) {
                ResultKt.b(objA);
                HttpClientCall httpClientCall = this.d;
                if (httpClientCall != null) {
                    CoroutineScopeKt.b(httpClientCall, null);
                }
                int i3 = this.c;
                int i4 = this.a;
                if (i3 >= i4) {
                    throw new SendCountExceedException(e3.j("Max send count ", i4, " exceeded. Consider increasing the property maxSendCount if more is required."));
                }
                this.c = i3 + 1;
                HttpSendPipeline httpSendPipeline = this.b.k;
                Object obj = httpRequestBuilder.d;
                httpSend$DefaultSender$execute$1.k = 1;
                objA = httpSendPipeline.a(httpRequestBuilder, obj, httpSend$DefaultSender$execute$1);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(objA);
            }
            HttpClientCall httpClientCall2 = objA instanceof HttpClientCall ? (HttpClientCall) objA : null;
            if (httpClientCall2 != null) {
                this.d = httpClientCall2;
                return httpClientCall2;
            }
            j.B(objA, "Failed to execute send pipeline. Expected [HttpClientCall], but received ");
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/HttpSend$InterceptedSender;", "Lio/ktor/client/plugins/Sender;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class InterceptedSender implements Sender {
        public final Function3 a;
        public final Sender b;

        public InterceptedSender(Function3 function3, Sender sender) {
            function3.getClass();
            this.a = function3;
            this.b = sender;
        }

        @Override // io.ktor.client.plugins.Sender
        public final Object a(HttpRequestBuilder httpRequestBuilder, ContinuationImpl continuationImpl) {
            return this.a.g(this.b, httpRequestBuilder, continuationImpl);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"Lio/ktor/client/plugins/HttpSend$Plugin;", "Lio/ktor/client/plugins/HttpClientPlugin;", "Lio/ktor/client/plugins/HttpSend$Config;", "Lio/ktor/client/plugins/HttpSend;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Plugin implements HttpClientPlugin<Config, HttpSend> {
        @Override // io.ktor.client.plugins.HttpClientPlugin
        public final void a(Object obj, HttpClient httpClient) {
            HttpSend httpSend = (HttpSend) obj;
            httpSend.getClass();
            httpClient.getClass();
            httpClient.i.g(HttpRequestPipeline.k, new HttpSend$Plugin$install$1(httpSend, httpClient, null));
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public final Object b(Function1 function1) {
            function1.i(new Config());
            return new HttpSend();
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        /* JADX INFO: renamed from: getKey */
        public final AttributeKey getC() {
            return HttpSend.c;
        }
    }

    static {
        TypeReference typeReferenceB;
        ClassReference classReferenceA = Reflection.a(HttpSend.class);
        try {
            typeReferenceB = Reflection.b(HttpSend.class);
        } catch (Throwable unused) {
            typeReferenceB = null;
        }
        c = new AttributeKey("HttpSend", new TypeInfo(classReferenceA, typeReferenceB));
    }
}
