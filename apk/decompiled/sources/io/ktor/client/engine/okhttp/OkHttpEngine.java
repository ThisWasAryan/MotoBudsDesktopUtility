package io.ktor.client.engine.okhttp;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.aa;
import defpackage.d8;
import defpackage.j;
import defpackage.p9;
import defpackage.y5;
import defpackage.z;
import io.ktor.client.engine.HttpClientEngineBase;
import io.ktor.client.engine.HttpClientEngineCapability;
import io.ktor.client.engine.KtorCallContextElement;
import io.ktor.client.engine.UtilsKt;
import io.ktor.client.plugins.HttpTimeoutCapability;
import io.ktor.client.plugins.sse.DefaultClientSSESession;
import io.ktor.client.plugins.sse.SSECapability;
import io.ktor.client.plugins.websocket.WebSocketCapability;
import io.ktor.client.plugins.websocket.WebSockets;
import io.ktor.client.plugins.websocket.WebSocketsKt;
import io.ktor.client.request.ClientUpgradeContent;
import io.ktor.client.request.HttpRequestData;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.request.HttpResponseData;
import io.ktor.client.request.ResponseAdapter;
import io.ktor.http.ContentType;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HeadersImpl;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpMethodKt;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.http.content.OutgoingContentKt;
import io.ktor.util.AttributeKey;
import io.ktor.util.CoroutinesUtilsKt$SilentSupervisor$$inlined$CoroutineExceptionHandler$1;
import io.ktor.util.LRUCache;
import io.ktor.util.PlatformUtils;
import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/client/engine/okhttp/OkHttpEngine;", "Lio/ktor/client/engine/HttpClientEngineBase;", "Companion", "ktor-client-okhttp"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class OkHttpEngine extends HttpClientEngineBase {
    public static final Lazy o = LazyKt.b(new p9(7));
    public final OkHttpConfig j;
    public final Set k = ArraysKt.Z(new HttpClientEngineCapability[]{HttpTimeoutCapability.a, WebSocketCapability.a, SSECapability.a});
    public final CoroutineContext l;
    public final CoroutineContext m;
    public final Map n;

    /* JADX INFO: renamed from: io.ktor.client.engine.okhttp.OkHttpEngine$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "io.ktor.client.engine.okhttp.OkHttpEngine$1", f = "OkHttpEngine.kt", l = {52}, m = "invokeSuspend", v = 1)
    @SourceDebugExtension
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OkHttpEngine.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            OkHttpEngine okHttpEngine = OkHttpEngine.this;
            Map map = okHttpEngine.n;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            try {
                if (i == 0) {
                    ResultKt.b(obj);
                    Job jobG = JobKt.g(okHttpEngine.l);
                    this.j = 1;
                    if (jobG.M(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        j.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.b(obj);
                }
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    OkHttpClient okHttpClient = (OkHttpClient) ((Map.Entry) it.next()).getValue();
                    okHttpClient.C.a();
                    ((ThreadPoolExecutor) okHttpClient.a.a()).shutdown();
                }
                return Unit.a;
            } catch (Throwable th) {
                Iterator it2 = map.entrySet().iterator();
                while (it2.hasNext()) {
                    OkHttpClient okHttpClient2 = (OkHttpClient) ((Map.Entry) it2.next()).getValue();
                    okHttpClient2.C.a();
                    ((ThreadPoolExecutor) okHttpClient2.a.a()).shutdown();
                }
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/engine/okhttp/OkHttpEngine$Companion;", "", "ktor-client-okhttp"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public OkHttpEngine(OkHttpConfig okHttpConfig) {
        this.j = okHttpConfig;
        Map mapSynchronizedMap = Collections.synchronizedMap(new LRUCache(new OkHttpEngine$clientCache$1(1, this, OkHttpEngine.class, "createOkHttpClient", "createOkHttpClient(Lio/ktor/client/plugins/HttpTimeoutConfig;)Lokhttp3/OkHttpClient;", 0), new aa(22)));
        mapSynchronizedMap.getClass();
        this.n = mapSynchronizedMap;
        if (System.getProperty("kotlinx.io.pool.size.bytes") == null && Intrinsics.a(System.getProperty("java.vm.name"), "Dalvik") && Runtime.getRuntime().maxMemory() > 10000000) {
            System.setProperty("kotlinx.io.pool.size.bytes", "2097152");
        }
        CoroutineContext coroutineContextC = CoroutineContext.Element.DefaultImpls.c((JobSupport) SupervisorKt.a(JobKt.g(super.getG())), new CoroutinesUtilsKt$SilentSupervisor$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key.f));
        this.l = coroutineContextC;
        this.m = super.getG().G(coroutineContextC);
        BuildersKt.b(GlobalScope.f, super.getG(), CoroutineStart.h, new AnonymousClass1(null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [io.ktor.client.engine.okhttp.OkUtilsKt$fromOkHttp$1, io.ktor.http.Headers] */
    public static HttpResponseData a(Response response, GMTDate gMTDate, Object obj, CoroutineContext coroutineContext, HttpRequestData httpRequestData) {
        HttpProtocolVersion httpProtocolVersion;
        CoroutineContext coroutineContext2;
        Object obj2;
        ResponseAdapter responseAdapter;
        HttpStatusCode httpStatusCode = new HttpStatusCode(response.i, response.h);
        Protocol protocol = response.g;
        protocol.getClass();
        switch (protocol.ordinal()) {
            case 0:
                httpProtocolVersion = HttpProtocolVersion.h;
                break;
            case 1:
                httpProtocolVersion = HttpProtocolVersion.g;
                break;
            case 2:
                httpProtocolVersion = HttpProtocolVersion.i;
                break;
            case 3:
                httpProtocolVersion = HttpProtocolVersion.f;
                break;
            case 4:
                httpProtocolVersion = HttpProtocolVersion.f;
                break;
            case 5:
                httpProtocolVersion = HttpProtocolVersion.j;
                break;
            case 6:
                httpProtocolVersion = HttpProtocolVersion.e;
                break;
            default:
                y5.d();
                return null;
        }
        HttpProtocolVersion httpProtocolVersion2 = httpProtocolVersion;
        final Headers headers = response.k;
        ?? r3 = new io.ktor.http.Headers() { // from class: io.ktor.client.engine.okhttp.OkUtilsKt$fromOkHttp$1
            @Override // io.ktor.util.StringValues
            /* JADX INFO: renamed from: a */
            public final boolean getC() {
                return true;
            }

            @Override // io.ktor.util.StringValues
            public final List b(String str) {
                str.getClass();
                List listH = headers.h(str);
                if (listH.isEmpty()) {
                    return null;
                }
                return listH;
            }

            @Override // io.ktor.util.StringValues
            public final Set e() {
                Comparator comparator = String.CASE_INSENSITIVE_ORDER;
                comparator.getClass();
                TreeMap treeMap = new TreeMap(comparator);
                Headers headers2 = headers;
                int size = headers2.size();
                for (int i = 0; i < size; i++) {
                    String strC = headers2.c(i);
                    Locale locale = Locale.US;
                    locale.getClass();
                    String lowerCase = strC.toLowerCase(locale);
                    lowerCase.getClass();
                    List arrayList = (List) treeMap.get(lowerCase);
                    if (arrayList == null) {
                        arrayList = new ArrayList(2);
                        treeMap.put(lowerCase, arrayList);
                    }
                    arrayList.add(headers2.g(i));
                }
                return treeMap.entrySet();
            }

            @Override // io.ktor.util.StringValues
            public final Set names() {
                Comparator comparator = String.CASE_INSENSITIVE_ORDER;
                comparator.getClass();
                TreeSet treeSet = new TreeSet(comparator);
                Headers headers2 = headers;
                int size = headers2.size();
                for (int i = 0; i < size; i++) {
                    treeSet.add(headers2.c(i));
                }
                Set setUnmodifiableSet = Collections.unmodifiableSet(treeSet);
                setUnmodifiableSet.getClass();
                return setUnmodifiableSet;
            }
        };
        if ((obj instanceof ByteReadChannel) && (responseAdapter = (ResponseAdapter) httpRequestData.f.e(HttpRequestKt.a)) != 0) {
            coroutineContext2 = coroutineContext;
            DefaultClientSSESession defaultClientSSESessionA = responseAdapter.a(httpRequestData, httpStatusCode, r3, (ByteReadChannel) obj, httpRequestData.d, coroutineContext2);
            httpStatusCode = httpStatusCode;
            if (defaultClientSSESessionA != null) {
                obj2 = defaultClientSSESessionA;
            }
            return new HttpResponseData(httpStatusCode, gMTDate, r3, httpProtocolVersion2, obj2, coroutineContext2);
        }
        coroutineContext2 = coroutineContext;
        obj2 = obj;
        return new HttpResponseData(httpStatusCode, gMTDate, r3, httpProtocolVersion2, obj2, coroutineContext2);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // io.ktor.client.engine.HttpClientEngine
    public final Object X(HttpRequestData httpRequestData, ContinuationImpl continuationImpl) {
        OkHttpEngine$execute$1 okHttpEngine$execute$1;
        HttpRequestData httpRequestData2;
        Object obj;
        String strC;
        String strC2;
        if (continuationImpl instanceof OkHttpEngine$execute$1) {
            okHttpEngine$execute$1 = (OkHttpEngine$execute$1) continuationImpl;
            int i = okHttpEngine$execute$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                okHttpEngine$execute$1.l = i - Integer.MIN_VALUE;
            } else {
                okHttpEngine$execute$1 = new OkHttpEngine$execute$1(this, continuationImpl);
            }
        } else {
            okHttpEngine$execute$1 = new OkHttpEngine$execute$1(this, continuationImpl);
        }
        OkHttpEngine$execute$1 okHttpEngine$execute$2 = okHttpEngine$execute$1;
        Object obj2 = okHttpEngine$execute$2.j;
        Object obj3 = CoroutineSingletons.f;
        int i2 = okHttpEngine$execute$2.l;
        if (i2 == 0) {
            ResultKt.b(obj2);
            httpRequestData2 = httpRequestData;
            okHttpEngine$execute$2.i = httpRequestData2;
            okHttpEngine$execute$2.l = 1;
            Set set = UtilsKt.a;
            CoroutineContext.Element elementF = okHttpEngine$execute$2.getJ().F(KtorCallContextElement.g);
            elementF.getClass();
            obj = ((KtorCallContextElement) elementF).f;
            if (obj != obj3) {
            }
            return obj3;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ResultKt.b(obj2);
                return obj2;
            }
            if (i2 == 3) {
                ResultKt.b(obj2);
                return obj2;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        HttpRequestData httpRequestData3 = okHttpEngine$execute$2.i;
        ResultKt.b(obj2);
        obj = obj2;
        httpRequestData2 = httpRequestData3;
        CoroutineContext coroutineContext = (CoroutineContext) obj;
        Request.Builder builder = new Request.Builder();
        Url url = httpRequestData2.a;
        OutgoingContent outgoingContent = httpRequestData2.d;
        builder.c(url.l);
        HttpMethod httpMethod = httpRequestData2.b;
        Set set2 = HttpMethodKt.a;
        httpMethod.getClass();
        String str = httpMethod.a;
        boolean z = HttpMethodKt.a.contains(httpMethod) && OutgoingContentKt.a(outgoingContent);
        HeadersImpl headersImpl = httpRequestData2.c;
        OkHttpEngineKt$convertToOkHttpRequest$lambda$0$$inlined$forEachHeader$1 okHttpEngineKt$convertToOkHttpRequest$lambda$0$$inlined$forEachHeader$1 = new OkHttpEngineKt$convertToOkHttpRequest$lambda$0$$inlined$forEachHeader$1(z, builder);
        Set set3 = UtilsKt.a;
        HeadersBuilder headersBuilder = new HeadersBuilder();
        headersBuilder.f(headersImpl);
        headersBuilder.f(outgoingContent.getE());
        headersBuilder.l().d(new z(8, okHttpEngineKt$convertToOkHttpRequest$lambda$0$$inlined$forEachHeader$1));
        if (headersImpl.c("User-Agent") == null && outgoingContent.getE().c("User-Agent") == null) {
            int i3 = PlatformUtils.a;
            okHttpEngineKt$convertToOkHttpRequest$lambda$0$$inlined$forEachHeader$1.invoke("User-Agent", "ktor-client");
        }
        ContentType contentTypeB = outgoingContent.getB();
        if ((contentTypeB == null || (strC = contentTypeB.toString()) == null) && (strC = outgoingContent.getE().c("Content-Type")) == null) {
            strC = headersImpl.c("Content-Type");
        }
        Long lA = outgoingContent.getC();
        if ((lA == null || (strC2 = String.valueOf(lA.longValue())) == null) && (strC2 = outgoingContent.getE().c("Content-Length")) == null) {
            strC2 = headersImpl.c("Content-Length");
        }
        if (strC != null) {
            okHttpEngineKt$convertToOkHttpRequest$lambda$0$$inlined$forEachHeader$1.invoke("Content-Type", strC);
        }
        if (strC2 != null) {
            okHttpEngineKt$convertToOkHttpRequest$lambda$0$$inlined$forEachHeader$1.invoke("Content-Length", strC2);
        }
        builder.b(str, okhttp3.internal.http.HttpMethod.a(str) ? OkHttpEngineKt.a(outgoingContent, coroutineContext, this.j) : null);
        Request request = new Request(builder);
        OkHttpClient okHttpClient = (OkHttpClient) this.n.get(httpRequestData2.a());
        if (okHttpClient == null) {
            j.m("OkHttpClient can't be constructed because HttpTimeout plugin is not installed");
            return null;
        }
        AttributeKey attributeKey = HttpRequestKt.a;
        if (outgoingContent instanceof ClientUpgradeContent) {
            okHttpEngine$execute$2.i = null;
            okHttpEngine$execute$2.l = 2;
            Object objE = e(okHttpClient, request, coroutineContext, httpRequestData2, okHttpEngine$execute$2);
            if (objE != obj3) {
                return objE;
            }
        } else {
            okHttpEngine$execute$2.i = null;
            okHttpEngine$execute$2.l = 3;
            Object objD = d(okHttpClient, request, coroutineContext, httpRequestData2, okHttpEngine$execute$2);
            if (objD != obj3) {
                return objD;
            }
        }
        return obj3;
    }

    @Override // io.ktor.client.engine.HttpClientEngineBase, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        super.close();
        CoroutineContext.Element elementF = this.l.F(Job.Key.f);
        elementF.getClass();
        ((CompletableJob) elementF).e();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(OkHttpClient okHttpClient, Request request, CoroutineContext coroutineContext, HttpRequestData httpRequestData, ContinuationImpl continuationImpl) {
        OkHttpEngine$executeHttpRequest$1 okHttpEngine$executeHttpRequest$1;
        GMTDate gMTDate;
        if (continuationImpl instanceof OkHttpEngine$executeHttpRequest$1) {
            okHttpEngine$executeHttpRequest$1 = (OkHttpEngine$executeHttpRequest$1) continuationImpl;
            int i = okHttpEngine$executeHttpRequest$1.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                okHttpEngine$executeHttpRequest$1.n = i - Integer.MIN_VALUE;
            } else {
                okHttpEngine$executeHttpRequest$1 = new OkHttpEngine$executeHttpRequest$1(this, continuationImpl);
            }
        } else {
            okHttpEngine$executeHttpRequest$1 = new OkHttpEngine$executeHttpRequest$1(this, continuationImpl);
        }
        Object obj = okHttpEngine$executeHttpRequest$1.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = okHttpEngine$executeHttpRequest$1.n;
        if (i2 == 0) {
            ResultKt.b(obj);
            GMTDate gMTDateB = DateJvmKt.b(null);
            okHttpEngine$executeHttpRequest$1.i = coroutineContext;
            okHttpEngine$executeHttpRequest$1.j = httpRequestData;
            okHttpEngine$executeHttpRequest$1.k = gMTDateB;
            okHttpEngine$executeHttpRequest$1.n = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt.b(okHttpEngine$executeHttpRequest$1));
            cancellableContinuationImpl.r();
            final RealCall realCallA = okHttpClient.a(request);
            CoroutineContext.Element elementF = coroutineContext.F(Job.Key.f);
            elementF.getClass();
            ((Job) elementF).O(true, true, new Function1<Throwable, Unit>() { // from class: io.ktor.client.engine.okhttp.OkUtilsKt$execute$2$1
                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj2) {
                    realCallA.cancel();
                    return Unit.a;
                }
            });
            realCallA.d(new OkHttpCallback(httpRequestData, cancellableContinuationImpl));
            Object objQ = cancellableContinuationImpl.q();
            if (objQ == coroutineSingletons) {
                return coroutineSingletons;
            }
            gMTDate = gMTDateB;
            obj = objQ;
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            gMTDate = okHttpEngine$executeHttpRequest$1.k;
            httpRequestData = okHttpEngine$executeHttpRequest$1.j;
            coroutineContext = okHttpEngine$executeHttpRequest$1.i;
            ResultKt.b(obj);
        }
        Response response = (Response) obj;
        ResponseBody responseBody = response.l;
        JobKt.g(coroutineContext).L0(new d8(14, responseBody));
        return a(response, gMTDate, ByteWriteChannelOperationsKt.k(GlobalScope.f, coroutineContext, new OkHttpEngineKt$toChannel$1(responseBody.I1(), coroutineContext, httpRequestData, null), 2).a, coroutineContext, httpRequestData);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object e(OkHttpClient okHttpClient, Request request, CoroutineContext coroutineContext, HttpRequestData httpRequestData, ContinuationImpl continuationImpl) {
        OkHttpEngine$executeWebSocketRequest$1 okHttpEngine$executeWebSocketRequest$1;
        CoroutineContext coroutineContext2;
        GMTDate gMTDate;
        OkHttpWebsocketSession okHttpWebsocketSession;
        HttpRequestData httpRequestData2 = httpRequestData;
        if (continuationImpl instanceof OkHttpEngine$executeWebSocketRequest$1) {
            okHttpEngine$executeWebSocketRequest$1 = (OkHttpEngine$executeWebSocketRequest$1) continuationImpl;
            int i = okHttpEngine$executeWebSocketRequest$1.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                okHttpEngine$executeWebSocketRequest$1.o = i - Integer.MIN_VALUE;
            } else {
                okHttpEngine$executeWebSocketRequest$1 = new OkHttpEngine$executeWebSocketRequest$1(this, continuationImpl);
            }
        } else {
            okHttpEngine$executeWebSocketRequest$1 = new OkHttpEngine$executeWebSocketRequest$1(this, continuationImpl);
        }
        Object obj = okHttpEngine$executeWebSocketRequest$1.m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = okHttpEngine$executeWebSocketRequest$1.o;
        if (i2 == 0) {
            ResultKt.b(obj);
            GMTDate gMTDateB = DateJvmKt.b(null);
            WebSockets webSockets = (WebSockets) httpRequestData2.f.d(WebSocketsKt.b);
            this.j.getClass();
            coroutineContext2 = coroutineContext;
            OkHttpWebsocketSession okHttpWebsocketSession2 = new OkHttpWebsocketSession(okHttpClient, okHttpClient, request, coroutineContext2, webSockets);
            okHttpWebsocketSession2.h.b1(okHttpWebsocketSession2);
            okHttpEngine$executeWebSocketRequest$1.i = coroutineContext2;
            okHttpEngine$executeWebSocketRequest$1.j = httpRequestData2;
            okHttpEngine$executeWebSocketRequest$1.k = gMTDateB;
            okHttpEngine$executeWebSocketRequest$1.l = okHttpWebsocketSession2;
            okHttpEngine$executeWebSocketRequest$1.o = 1;
            Object objB0 = okHttpWebsocketSession2.i.b0(okHttpEngine$executeWebSocketRequest$1);
            if (objB0 == coroutineSingletons) {
                return coroutineSingletons;
            }
            gMTDate = gMTDateB;
            obj = objB0;
            okHttpWebsocketSession = okHttpWebsocketSession2;
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            okHttpWebsocketSession = okHttpEngine$executeWebSocketRequest$1.l;
            gMTDate = okHttpEngine$executeWebSocketRequest$1.k;
            httpRequestData2 = okHttpEngine$executeWebSocketRequest$1.j;
            CoroutineContext coroutineContext3 = okHttpEngine$executeWebSocketRequest$1.i;
            ResultKt.b(obj);
            coroutineContext2 = coroutineContext3;
        }
        return a((Response) obj, gMTDate, okHttpWebsocketSession, coroutineContext2, httpRequestData2);
    }

    @Override // io.ktor.client.engine.HttpClientEngineBase, kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
    public final CoroutineContext getG() {
        return this.m;
    }

    @Override // io.ktor.client.engine.HttpClientEngine
    /* JADX INFO: renamed from: h0, reason: from getter */
    public final Set getK() {
        return this.k;
    }
}
