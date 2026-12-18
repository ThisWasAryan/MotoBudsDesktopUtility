package io.ktor.client;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.c;
import defpackage.j;
import defpackage.u4;
import defpackage.yb;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.engine.HttpClientEngine;
import io.ktor.client.engine.HttpClientEngineBase;
import io.ktor.client.plugins.BodyProgressKt;
import io.ktor.client.plugins.DefaultResponseValidationKt;
import io.ktor.client.plugins.DoubleReceivePluginKt;
import io.ktor.client.plugins.HttpCallValidatorKt;
import io.ktor.client.plugins.HttpClientPluginKt;
import io.ktor.client.plugins.HttpPlainTextKt;
import io.ktor.client.plugins.HttpRedirectKt;
import io.ktor.client.plugins.HttpRequestLifecycleKt;
import io.ktor.client.plugins.HttpSend;
import io.ktor.client.plugins.a;
import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.client.request.HttpSendPipeline;
import io.ktor.client.statement.HttpReceivePipeline;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.client.statement.HttpResponsePipeline;
import io.ktor.client.utils.ClientEventsKt;
import io.ktor.client.utils.HttpResponseReceiveFail;
import io.ktor.events.Events;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.AttributesJvmKt;
import io.ktor.util.pipeline.PipelineContext;
import java.io.Closeable;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/client/HttpClient;", "Lkotlinx/coroutines/CoroutineScope;", "Ljava/io/Closeable;", "Lio/ktor/utils/io/core/Closeable;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class HttpClient implements CoroutineScope, Closeable {
    public static final /* synthetic */ AtomicIntegerFieldUpdater p = AtomicIntegerFieldUpdater.newUpdater(HttpClient.class, "closed");

    @NotNull
    private volatile /* synthetic */ int closed;
    public final HttpClientEngine f;
    public final JobImpl g;
    public final CoroutineContext h;
    public final HttpRequestPipeline i;
    public final HttpResponsePipeline j;
    public final HttpSendPipeline k;
    public final HttpReceivePipeline l;
    public final Attributes m;
    public final Events n;
    public final HttpClientConfig o;

    /* JADX INFO: renamed from: io.ktor.client.HttpClient$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "call"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "io.ktor.client.HttpClient$2", f = "HttpClient.kt", l = {1372, 1374}, m = "invokeSuspend", v = 1)
    @SourceDebugExtension
    final class AnonymousClass2 extends SuspendLambda implements Function3<PipelineContext<Object, HttpRequestBuilder>, Object, Continuation<? super Unit>, Object> {
        public int j;
        public /* synthetic */ PipelineContext k;
        public /* synthetic */ Object l;

        public AnonymousClass2(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object g(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = HttpClient.this.new AnonymousClass2((Continuation) obj3);
            anonymousClass2.k = (PipelineContext) obj;
            anonymousClass2.l = obj2;
            return anonymousClass2.invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PipelineContext pipelineContext = this.k;
            Object obj2 = this.l;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            Unit unit = Unit.a;
            if (i == 0) {
                ResultKt.b(obj);
                if (obj2 instanceof HttpClientCall) {
                    HttpReceivePipeline httpReceivePipeline = HttpClient.this.l;
                    HttpResponse httpResponseE = ((HttpClientCall) obj2).e();
                    this.k = pipelineContext;
                    this.l = obj2;
                    this.j = 1;
                    obj = httpReceivePipeline.a(unit, httpResponseE, this);
                    if (obj != coroutineSingletons) {
                    }
                }
                StringBuilder sb = new StringBuilder("Error: HttpClientCall expected, but found ");
                sb.append(obj2);
                ClassReference classReferenceA = Reflection.a(obj2.getClass());
                sb.append('(');
                sb.append(classReferenceA);
                sb.append(").");
                throw new IllegalStateException(sb.toString().toString());
            }
            if (i != 1) {
                if (i == 2) {
                    ResultKt.b(obj);
                    return unit;
                }
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
            HttpResponse httpResponse = (HttpResponse) obj;
            HttpClientCall httpClientCall = (HttpClientCall) obj2;
            httpClientCall.getClass();
            httpResponse.getClass();
            httpClientCall.h = httpResponse;
            this.k = null;
            this.l = null;
            this.j = 2;
            return pipelineContext.f(obj2, this) == coroutineSingletons ? coroutineSingletons : unit;
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.HttpClient$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/client/statement/HttpResponseContainer;", "Lio/ktor/client/call/HttpClientCall;", "it"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "io.ktor.client.HttpClient$4", f = "HttpClient.kt", l = {1406}, m = "invokeSuspend", v = 1)
    final class AnonymousClass4 extends SuspendLambda implements Function3<PipelineContext<HttpResponseContainer, HttpClientCall>, HttpResponseContainer, Continuation<? super Unit>, Object> {
        public int j;
        public /* synthetic */ PipelineContext k;

        public AnonymousClass4(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object g(Object obj, Object obj2, Object obj3) {
            AnonymousClass4 anonymousClass4 = HttpClient.this.new AnonymousClass4((Continuation) obj3);
            anonymousClass4.k = (PipelineContext) obj;
            return anonymousClass4.invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PipelineContext pipelineContext = this.k;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            try {
                if (i == 0) {
                    ResultKt.b(obj);
                    this.k = pipelineContext;
                    this.j = 1;
                    obj = pipelineContext.e(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        j.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.b(obj);
                }
                return Unit.a;
            } catch (Throwable th) {
                Events events = HttpClient.this.n;
                ((HttpClientCall) pipelineContext.f).e();
                events.a(ClientEventsKt.d, new HttpResponseReceiveFail());
                throw th;
            }
        }
    }

    public HttpClient(HttpClientEngine httpClientEngine, HttpClientConfig httpClientConfig) {
        httpClientEngine.getClass();
        this.f = httpClientEngine;
        this.closed = 0;
        CoroutineContext h = httpClientEngine.getF();
        Job.Key key = Job.Key.f;
        JobImpl jobImpl = new JobImpl((Job) h.F(key));
        this.g = jobImpl;
        this.h = httpClientEngine.getF().G(jobImpl);
        this.i = new HttpRequestPipeline();
        this.j = new HttpResponsePipeline();
        HttpSendPipeline httpSendPipeline = new HttpSendPipeline();
        this.k = httpSendPipeline;
        this.l = new HttpReceivePipeline();
        this.m = AttributesJvmKt.a();
        this.n = new Events();
        HttpClientConfig httpClientConfig2 = new HttpClientConfig();
        this.o = httpClientConfig2;
        httpClientEngine.B1(this);
        httpSendPipeline.g(HttpSendPipeline.k, new AnonymousClass2(null));
        int i = 25;
        httpClientConfig2.a(HttpRequestLifecycleKt.b, new u4(i));
        httpClientConfig2.a(BodyProgressKt.c, new u4(i));
        httpClientConfig2.a(DoubleReceivePluginKt.d, new u4(i));
        if (httpClientConfig.f) {
            httpClientConfig2.c.put("DefaultTransformers", new u4(23));
        }
        httpClientConfig2.a(HttpSend.b, new u4(i));
        ClientPlugin clientPlugin = HttpCallValidatorKt.b;
        httpClientConfig2.a(clientPlugin, new u4(i));
        if (httpClientConfig.e) {
            httpClientConfig2.a(HttpRedirectKt.d, new u4(i));
        }
        httpClientConfig2.e = httpClientConfig.e;
        httpClientConfig2.f = httpClientConfig.f;
        httpClientConfig2.a.putAll(httpClientConfig.a);
        httpClientConfig2.b.putAll(httpClientConfig.b);
        httpClientConfig2.c.putAll(httpClientConfig.c);
        if (httpClientConfig.f) {
            httpClientConfig2.a(HttpPlainTextKt.b, new u4(i));
        }
        AttributeKey attributeKey = DefaultResponseValidationKt.a;
        httpClientConfig2.a(clientPlugin, new a(httpClientConfig2));
        Iterator it = httpClientConfig2.a.values().iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).i(this);
        }
        Iterator it2 = httpClientConfig2.c.values().iterator();
        while (it2.hasNext()) {
            ((Function1) it2.next()).i(this);
        }
        this.j.g(HttpResponsePipeline.g, new AnonymousClass4(null));
        if (httpClientEngine instanceof HttpClientEngineBase) {
            HttpClientEngineBase.i.incrementAndGet((HttpClientEngineBase) httpClientEngine);
        }
        CoroutineContext.Element elementF = this.h.F(key);
        elementF.getClass();
        ((Job) elementF).L0(new c(i, httpClientEngine));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(HttpRequestBuilder httpRequestBuilder, ContinuationImpl continuationImpl) {
        HttpClient$execute$1 httpClient$execute$1;
        if (continuationImpl instanceof HttpClient$execute$1) {
            httpClient$execute$1 = (HttpClient$execute$1) continuationImpl;
            int i = httpClient$execute$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                httpClient$execute$1.k = i - Integer.MIN_VALUE;
            } else {
                httpClient$execute$1 = new HttpClient$execute$1(this, continuationImpl);
            }
        } else {
            httpClient$execute$1 = new HttpClient$execute$1(this, continuationImpl);
        }
        Object objA = httpClient$execute$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = httpClient$execute$1.k;
        if (i2 == 0) {
            ResultKt.b(objA);
            this.n.a(ClientEventsKt.a, httpRequestBuilder);
            Object obj = httpRequestBuilder.d;
            httpClient$execute$1.k = 1;
            objA = this.i.a(httpRequestBuilder, obj, httpClient$execute$1);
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
        objA.getClass();
        return (HttpClientCall) objA;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Exception {
        boolean zIsTerminated;
        if (p.compareAndSet(this, 0, 1)) {
            Attributes attributes = (Attributes) this.m.d(HttpClientPluginKt.a);
            for (AttributeKey attributeKey : attributes.a()) {
                attributeKey.getClass();
                Object objD = attributes.d(attributeKey);
                if (objD instanceof AutoCloseable) {
                    AutoCloseable autoCloseable = (AutoCloseable) objD;
                    if (autoCloseable instanceof AutoCloseable) {
                        autoCloseable.close();
                    } else {
                        if (!(autoCloseable instanceof ExecutorService)) {
                            yb.g();
                            return;
                        }
                        ExecutorService executorService = (ExecutorService) autoCloseable;
                        if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                            executorService.shutdown();
                            boolean z = false;
                            while (!zIsTerminated) {
                                try {
                                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                                } catch (InterruptedException unused) {
                                    if (!z) {
                                        executorService.shutdownNow();
                                        z = true;
                                    }
                                }
                            }
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    }
                }
            }
            this.g.e();
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
    public final CoroutineContext getF() {
        return this.h;
    }

    public final String toString() {
        return "HttpClient[" + this.f + ']';
    }
}
