package com.lenovo.quantum.sdk;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.lenovo.quantum.sdk.apibridge.dataV1.InputData;
import com.lenovo.quantum.sdk.apibridge.dataV1.OutputData;
import com.lenovo.quantum.sdk.apibridge.dataV1.Transaction;
import com.lenovo.quantum.sdk.connection.ConnectionStatus;
import com.lenovo.quantum.sdk.logging.Logger;
import defpackage.j;
import defpackage.k;
import defpackage.q1;
import defpackage.u4;
import io.ktor.client.HttpClient;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.engine.cio.CIO;
import io.ktor.client.plugins.sse.BuildersKt;
import io.ktor.client.plugins.sse.ClientSSESession;
import io.ktor.client.plugins.sse.SSEConfig;
import io.ktor.client.plugins.sse.SSEKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLParserKt;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.content.NullBody;
import io.ktor.sse.ServerSentEvent;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeReference;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.YieldKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/lenovo/quantum/sdk/DebugSseQuantumClient;", "Lcom/lenovo/quantum/sdk/QuantumClient;", "<init>", "()V", "Lcom/lenovo/quantum/sdk/QTCallback;", "callback", "", "platformContext", "", "configuration", "", "connectService", "(Lcom/lenovo/quantum/sdk/QTCallback;Ljava/lang/Object;Ljava/lang/String;)V", "disconnectFromService", "(Ljava/lang/Object;)V", "Lcom/lenovo/quantum/sdk/apibridge/dataV1/InputData;", "input", "", "sendCommand", "(Lcom/lenovo/quantum/sdk/apibridge/dataV1/InputData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "jobId", "abort", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DebugSseQuantumClient extends QuantumClient {
    public final HttpClient client;

    /* JADX INFO: renamed from: com.lenovo.quantum.sdk.DebugSseQuantumClient$connectService$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ QTCallback $callback;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(QTCallback qTCallback, Continuation continuation) {
            super(2, continuation);
            this.$callback = qTCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return new AnonymousClass1(this.$callback, (Continuation) obj2).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.label;
            if (i == 0) {
                ResultKt.b(obj);
                this.label = 1;
                if (DelayKt.b(1000L, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
            }
            this.$callback.onConnectionStatus(ConnectionStatus.CONNECTED);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.lenovo.quantum.sdk.DebugSseQuantumClient$sendCommand$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class C01671 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public Object L$5;
        public Object L$6;
        public Object L$7;
        public int label;
        public /* synthetic */ Object result;

        public C01671(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DebugSseQuantumClient.this.sendCommand(null, this);
        }
    }

    /* JADX INFO: renamed from: com.lenovo.quantum.sdk.DebugSseQuantumClient$sendCommand$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class AnonymousClass4 extends SuspendLambda implements Function2 {
        public final /* synthetic */ CompletableDeferred $jobId;
        public final /* synthetic */ String $url;
        public int label;

        /* JADX INFO: renamed from: com.lenovo.quantum.sdk.DebugSseQuantumClient$sendCommand$4$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public final class AnonymousClass1 extends SuspendLambda implements Function2 {
            public final /* synthetic */ CompletableDeferred $jobId;
            public /* synthetic */ Object L$0;
            public int label;
            public final /* synthetic */ DebugSseQuantumClient this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(CompletableDeferred completableDeferred, DebugSseQuantumClient debugSseQuantumClient, Continuation continuation) {
                super(2, continuation);
                this.$jobId = completableDeferred;
                this.this$0 = debugSseQuantumClient;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$jobId, this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((ClientSSESession) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ClientSSESession clientSSESession = (ClientSSESession) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                int i = this.label;
                if (i == 0) {
                    ResultKt.b(obj);
                    Flow flowC = clientSSESession.f.c();
                    final CompletableDeferred completableDeferred = this.$jobId;
                    final DebugSseQuantumClient debugSseQuantumClient = this.this$0;
                    FlowCollector flowCollector = new FlowCollector() { // from class: com.lenovo.quantum.sdk.DebugSseQuantumClient.sendCommand.4.1.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(ServerSentEvent serverSentEvent, Continuation continuation) {
                            String str = serverSentEvent.a;
                            Unit unit = Unit.a;
                            if (str != null) {
                                Json.Default r1 = Json.d;
                                r1.getClass();
                                Transaction transaction = (Transaction) r1.a(Transaction.INSTANCE.serializer(), str);
                                String type = transaction.getType();
                                if (Intrinsics.a(type, "job-id")) {
                                    CompletableDeferred completableDeferred2 = completableDeferred;
                                    Long lE0 = StringsKt.e0(transaction.getContents());
                                    completableDeferred2.b1(new Long(lE0 != null ? lE0.longValue() : -1L));
                                    Object objA = YieldKt.a(continuation);
                                    return objA == CoroutineSingletons.f ? objA : unit;
                                }
                                if (Intrinsics.a(type, "output-data")) {
                                    OutputData outputData = (OutputData) r1.a(OutputData.INSTANCE.serializer(), transaction.getContents());
                                    Logger logger = Logger.INSTANCE;
                                    String tag = logger.getTag();
                                    if (logger.getDEBUG()) {
                                        logger.d(tag, "jobId: " + outputData.getJobId() + " with " + outputData.getStatus());
                                    }
                                    QTCallback callback = debugSseQuantumClient.getCallback();
                                    if (callback != null) {
                                        callback.onResult(outputData);
                                    }
                                }
                            }
                            return unit;
                        }
                    };
                    this.L$0 = null;
                    this.label = 1;
                    if (flowC.b(flowCollector, this) == coroutineSingletons) {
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
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(String str, CompletableDeferred completableDeferred, Continuation continuation) {
            super(2, continuation);
            this.$url = str;
            this.$jobId = completableDeferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DebugSseQuantumClient.this.new AnonymousClass4(this.$url, this.$jobId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.label;
            Unit unit = Unit.a;
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.b(obj);
                        return unit;
                    }
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
                HttpClient httpClient = DebugSseQuantumClient.this.client;
                String str = this.$url;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$jobId, DebugSseQuantumClient.this, null);
                this.label = 1;
                Object objB = BuildersKt.b(httpClient, new q1(str, 8, new k(20)), anonymousClass1, this);
                if (objB != coroutineSingletons) {
                    objB = unit;
                }
                if (objB != coroutineSingletons) {
                    objB = unit;
                }
                return objB == coroutineSingletons ? coroutineSingletons : unit;
            } catch (Exception e) {
                Logger logger = Logger.INSTANCE;
                logger.e(logger.getTag(), "Error connecting to server: " + e);
                this.$jobId.b1(new Long(-1L));
                return unit;
            }
        }
    }

    public DebugSseQuantumClient() {
        CIO cio = CIO.INSTANCE;
        cio.getClass();
        HttpClientConfig httpClientConfig = new HttpClientConfig();
        client$lambda$0(httpClientConfig);
        this.client = new HttpClient(cio.a(httpClientConfig.d), httpClientConfig);
    }

    public static final Unit client$lambda$0(HttpClientConfig httpClientConfig) {
        httpClientConfig.getClass();
        httpClientConfig.a(SSEKt.b, new u4(6));
        return Unit.a;
    }

    public static final Unit client$lambda$0$0(SSEConfig sSEConfig) {
        sSEConfig.getClass();
        Duration.Companion companion = Duration.g;
        sSEConfig.a = DurationKt.e(2, DurationUnit.SECONDS);
        return Unit.a;
    }

    @Override // com.lenovo.quantum.sdk.QuantumClient
    @Nullable
    public Object abort(long j, @NotNull Continuation<? super Unit> continuation) {
        HttpClient httpClient = this.client;
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpMethod httpMethod = HttpMethod.c;
        httpMethod.getClass();
        httpRequestBuilder.b = httpMethod;
        AttributeKey attributeKey = HttpRequestKt.a;
        URLParserKt.b(httpRequestBuilder.a, "http://localhost:35253/abort");
        String strValueOf = String.valueOf(j);
        TypeReference typeReferenceB = null;
        if (strValueOf == null) {
            httpRequestBuilder.d = NullBody.a;
            ClassReference classReferenceA = Reflection.a(String.class);
            try {
                typeReferenceB = Reflection.b(String.class);
            } catch (Throwable unused) {
            }
            httpRequestBuilder.c(new TypeInfo(classReferenceA, typeReferenceB));
        } else {
            httpRequestBuilder.d = strValueOf;
            ClassReference classReferenceA2 = Reflection.a(String.class);
            try {
                typeReferenceB = Reflection.b(String.class);
            } catch (Throwable unused2) {
            }
            httpRequestBuilder.c(new TypeInfo(classReferenceA2, typeReferenceB));
        }
        Object objC = new HttpStatement(httpRequestBuilder, httpClient).c(continuation);
        return objC == CoroutineSingletons.f ? objC : Unit.a;
    }

    @Override // com.lenovo.quantum.sdk.QuantumClient
    public void connectService(@NotNull QTCallback callback, @Nullable Object platformContext, @Nullable String configuration) {
        callback.getClass();
        setCallback(callback);
        DefaultScheduler defaultScheduler = Dispatchers.a;
        kotlinx.coroutines.BuildersKt.c(CoroutineScopeKt.a(DefaultIoScheduler.h), null, null, new AnonymousClass1(callback, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0140  */
    /* JADX WARN: Code duplicated, block: B:44:0x0157  */
    /* JADX WARN: Code duplicated, block: B:48:0x018d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // com.lenovo.quantum.sdk.QuantumClient
    @Nullable
    public Object sendCommand(@NotNull InputData inputData, @NotNull Continuation<? super Long> continuation) {
        C01671 c01671;
        TypeReference typeReferenceB;
        InputData inputData2;
        Ref.ObjectRef objectRef;
        InputData inputData3;
        Ref.ObjectRef objectRef2;
        URLBuilder uRLBuilderA;
        String str;
        String strC;
        Logger logger;
        String tag;
        Object objB0;
        if (continuation instanceof C01671) {
            c01671 = (C01671) continuation;
            int i = c01671.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01671.label = i - Integer.MIN_VALUE;
            } else {
                c01671 = new C01671(continuation);
            }
        } else {
            c01671 = new C01671(continuation);
        }
        Object objA = c01671.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = c01671.label;
        try {
            if (i2 == 0) {
                ResultKt.b(objA);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                HttpClient httpClient = this.client;
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpMethod httpMethod = HttpMethod.c;
                httpMethod.getClass();
                httpRequestBuilder.b = httpMethod;
                AttributeKey attributeKey = HttpRequestKt.a;
                URLParserKt.b(httpRequestBuilder.a, "http://localhost:35253/upload");
                Json.Default r8 = Json.d;
                r8.getClass();
                httpRequestBuilder.d = r8.b(InputData.INSTANCE.serializer(), inputData);
                ClassReference classReferenceA = Reflection.a(String.class);
                try {
                    typeReferenceB = Reflection.b(String.class);
                } catch (Throwable unused) {
                    typeReferenceB = null;
                }
                httpRequestBuilder.c(new TypeInfo(classReferenceA, typeReferenceB));
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
                c01671.L$0 = inputData;
                c01671.L$1 = objectRef3;
                c01671.L$2 = null;
                c01671.L$3 = null;
                c01671.L$4 = null;
                c01671.L$5 = null;
                c01671.L$6 = null;
                c01671.L$7 = null;
                c01671.label = 1;
                Object objC = httpStatement.c(c01671);
                if (objC != coroutineSingletons) {
                    inputData2 = inputData;
                    objectRef = objectRef3;
                    objA = objC;
                }
                return coroutineSingletons;
            }
            if (i2 == 1) {
                objectRef = (Ref.ObjectRef) c01671.L$1;
                inputData2 = (InputData) c01671.L$0;
                ResultKt.b(objA);
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        j.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.b(objA);
                    return objA;
                }
                objectRef = (Ref.ObjectRef) c01671.L$3;
                objectRef2 = (Ref.ObjectRef) c01671.L$1;
                inputData3 = (InputData) c01671.L$0;
                ResultKt.b(objA);
            }
            objectRef.f = objA;
            objectRef = objectRef2;
            inputData2 = inputData3;
            uRLBuilderA = URLUtilsKt.a("http://localhost:35253/" + inputData2.getCommand());
            str = (String) objectRef.f;
            if (str != null) {
                uRLBuilderA.j.d("fileData", str);
            }
            strC = uRLBuilderA.c();
            logger = Logger.INSTANCE;
            tag = logger.getTag();
            if (logger.getDEBUG()) {
                logger.d(tag, "Built url: ".concat(strC));
            }
            CompletableDeferred completableDeferredA = CompletableDeferredKt.a(null);
            DefaultScheduler defaultScheduler = Dispatchers.a;
            kotlinx.coroutines.BuildersKt.c(CoroutineScopeKt.a(DefaultIoScheduler.h), null, null, new AnonymousClass4(strC, completableDeferredA, null), 3);
            c01671.L$0 = null;
            c01671.L$1 = null;
            c01671.L$2 = null;
            c01671.L$3 = null;
            c01671.L$4 = null;
            c01671.L$5 = null;
            c01671.L$6 = null;
            c01671.L$7 = null;
            c01671.label = 3;
            objB0 = completableDeferredA.b0(c01671);
            if (objB0 == coroutineSingletons) {
                return coroutineSingletons;
            }
            return objB0;
            HttpResponse httpResponse = (HttpResponse) objA;
            if (Intrinsics.a(httpResponse.getH(), HttpStatusCode.i)) {
                c01671.L$0 = inputData2;
                c01671.L$1 = objectRef;
                c01671.L$2 = null;
                c01671.L$3 = objectRef;
                c01671.L$4 = null;
                c01671.L$5 = null;
                c01671.L$6 = null;
                c01671.L$7 = null;
                c01671.label = 2;
                objA = HttpResponseKt.a(httpResponse, Charsets.a, c01671);
                if (objA != coroutineSingletons) {
                    inputData3 = inputData2;
                    objectRef2 = objectRef;
                    objectRef.f = objA;
                    objectRef = objectRef2;
                    inputData2 = inputData3;
                    uRLBuilderA = URLUtilsKt.a("http://localhost:35253/" + inputData2.getCommand());
                    str = (String) objectRef.f;
                    if (str != null) {
                        uRLBuilderA.j.d("fileData", str);
                    }
                    strC = uRLBuilderA.c();
                    logger = Logger.INSTANCE;
                    tag = logger.getTag();
                    if (logger.getDEBUG()) {
                        logger.d(tag, "Built url: ".concat(strC));
                    }
                    CompletableDeferred completableDeferredA2 = CompletableDeferredKt.a(null);
                    DefaultScheduler defaultScheduler2 = Dispatchers.a;
                    kotlinx.coroutines.BuildersKt.c(CoroutineScopeKt.a(DefaultIoScheduler.h), null, null, new AnonymousClass4(strC, completableDeferredA2, null), 3);
                    c01671.L$0 = null;
                    c01671.L$1 = null;
                    c01671.L$2 = null;
                    c01671.L$3 = null;
                    c01671.L$4 = null;
                    c01671.L$5 = null;
                    c01671.L$6 = null;
                    c01671.L$7 = null;
                    c01671.label = 3;
                    objB0 = completableDeferredA2.b0(c01671);
                    if (objB0 == coroutineSingletons) {
                        return objB0;
                    }
                }
            } else {
                Logger logger2 = Logger.INSTANCE;
                logger2.e(logger2.getTag(), "Error uploading file data");
                uRLBuilderA = URLUtilsKt.a("http://localhost:35253/" + inputData2.getCommand());
                str = (String) objectRef.f;
                if (str != null) {
                    uRLBuilderA.j.d("fileData", str);
                }
                strC = uRLBuilderA.c();
                logger = Logger.INSTANCE;
                tag = logger.getTag();
                if (logger.getDEBUG()) {
                    logger.d(tag, "Built url: ".concat(strC));
                }
                CompletableDeferred completableDeferredA3 = CompletableDeferredKt.a(null);
                DefaultScheduler defaultScheduler3 = Dispatchers.a;
                kotlinx.coroutines.BuildersKt.c(CoroutineScopeKt.a(DefaultIoScheduler.h), null, null, new AnonymousClass4(strC, completableDeferredA3, null), 3);
                c01671.L$0 = null;
                c01671.L$1 = null;
                c01671.L$2 = null;
                c01671.L$3 = null;
                c01671.L$4 = null;
                c01671.L$5 = null;
                c01671.L$6 = null;
                c01671.L$7 = null;
                c01671.label = 3;
                objB0 = completableDeferredA3.b0(c01671);
                if (objB0 == coroutineSingletons) {
                    return objB0;
                }
            }
            return coroutineSingletons;
        } catch (Exception e) {
            Logger logger3 = Logger.INSTANCE;
            logger3.e(logger3.getTag(), "Connection error uploading file data " + e);
            return new Long(-1L);
        }
    }

    @Override // com.lenovo.quantum.sdk.QuantumClient
    public void disconnectFromService(@Nullable Object platformContext) {
    }
}
