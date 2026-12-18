package io.ktor.client.plugins.sse;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.lenovo.quantum.sdk.DebugSseQuantumClient;
import defpackage.j;
import defpackage.q1;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.call.SavedHttpCall;
import io.ktor.client.call.SavedHttpResponse;
import io.ktor.client.plugins.HttpClientPluginKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.statement.HttpStatement;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.ReflectionFactory;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeReference;
import kotlin.reflect.KTypeProjection;
import kotlin.time.Duration;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BuildersKt {
    public static final AttributeKey a;
    public static final AttributeKey b;
    public static final AttributeKey c;
    public static final AttributeKey d;
    public static final AttributeKey e;
    public static final AttributeKey f;

    static {
        TypeReference typeReferenceB;
        TypeReference typeReferenceB2;
        TypeReference typeReferenceB3;
        TypeReference typeReferenceB4;
        TypeReference typeReferenceD;
        Class cls = Boolean.TYPE;
        ClassReference classReferenceA = Reflection.a(Boolean.class);
        TypeReference typeReferenceB5 = null;
        try {
            typeReferenceB = Reflection.b(cls);
        } catch (Throwable unused) {
            typeReferenceB = null;
        }
        a = new AttributeKey("SSERequestFlag", new TypeInfo(classReferenceA, typeReferenceB));
        ClassReference classReferenceA2 = Reflection.a(Duration.class);
        try {
            typeReferenceB2 = Reflection.b(Duration.class);
        } catch (Throwable unused2) {
            typeReferenceB2 = null;
        }
        b = new AttributeKey("SSEReconnectionTime", new TypeInfo(classReferenceA2, typeReferenceB2));
        ClassReference classReferenceA3 = Reflection.a(Boolean.class);
        try {
            typeReferenceB3 = Reflection.b(cls);
        } catch (Throwable unused3) {
            typeReferenceB3 = null;
        }
        c = new AttributeKey("SSEShowCommentEvents", new TypeInfo(classReferenceA3, typeReferenceB3));
        ClassReference classReferenceA4 = Reflection.a(Boolean.class);
        try {
            typeReferenceB4 = Reflection.b(cls);
        } catch (Throwable unused4) {
            typeReferenceB4 = null;
        }
        d = new AttributeKey("SSEShowRetryEvents", new TypeInfo(classReferenceA4, typeReferenceB4));
        ClassReference classReferenceA5 = Reflection.a(Function2.class);
        try {
            KTypeProjection kTypeProjection = KTypeProjection.c;
            KTypeProjection kTypeProjectionA = KTypeProjection.Companion.a(Reflection.b(TypeInfo.class));
            KTypeProjection kTypeProjectionA2 = KTypeProjection.Companion.a(Reflection.b(String.class));
            ReflectionFactory reflectionFactory = Reflection.a;
            ClassReference classReferenceA6 = Reflection.a(Object.class);
            List list = Collections.EMPTY_LIST;
            reflectionFactory.getClass();
            list.getClass();
            typeReferenceD = Reflection.d(Function2.class, kTypeProjectionA, kTypeProjectionA2, KTypeProjection.Companion.a(new TypeReference(classReferenceA6, list, 1)));
        } catch (Throwable unused5) {
            typeReferenceD = null;
        }
        e = new AttributeKey("SSEDeserializer", new TypeInfo(classReferenceA5, typeReferenceD));
        ClassReference classReferenceA7 = Reflection.a(SSEBufferPolicy.class);
        try {
            typeReferenceB5 = Reflection.b(SSEBufferPolicy.class);
        } catch (Throwable unused6) {
        }
        f = new AttributeKey("bufferPolicy", new TypeInfo(classReferenceA7, typeReferenceB5));
    }

    public static final SSEClientException a(HttpClient httpClient, HttpClientCall httpClientCall, byte[] bArr, Throwable th) {
        SavedHttpResponse savedHttpResponse;
        if (httpClientCall == null) {
            savedHttpResponse = null;
        } else {
            if (bArr == null) {
                bArr = new byte[0];
            }
            SavedHttpCall savedHttpCall = new SavedHttpCall(httpClient, httpClientCall.d(), httpClientCall.e(), bArr);
            savedHttpCall.getAttributes().b(HttpClientCall.j);
            savedHttpCall.getAttributes().b(a);
            savedHttpResponse = new SavedHttpResponse(savedHttpCall, bArr, httpClientCall.e());
            savedHttpCall.h = savedHttpResponse;
        }
        if (th instanceof SSEClientException) {
            SSEClientException sSEClientException = (SSEClientException) th;
            if (sSEClientException.f != null) {
                return sSEClientException;
            }
        }
        return new SSEClientException(savedHttpResponse, th, th.getMessage());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(HttpClient httpClient, q1 q1Var, DebugSseQuantumClient.AnonymousClass4.AnonymousClass1 anonymousClass1, ContinuationImpl continuationImpl) {
        BuildersKt$serverSentEvents$1 buildersKt$serverSentEvents$1;
        ClientSSESession clientSSESession;
        HttpClient httpClient2;
        ClientSSESession clientSSESession2;
        if (continuationImpl instanceof BuildersKt$serverSentEvents$1) {
            buildersKt$serverSentEvents$1 = (BuildersKt$serverSentEvents$1) continuationImpl;
            int i = buildersKt$serverSentEvents$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                buildersKt$serverSentEvents$1.m = i - Integer.MIN_VALUE;
            } else {
                buildersKt$serverSentEvents$1 = new BuildersKt$serverSentEvents$1(continuationImpl);
            }
        } else {
            buildersKt$serverSentEvents$1 = new BuildersKt$serverSentEvents$1(continuationImpl);
        }
        Object objB0 = buildersKt$serverSentEvents$1.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = buildersKt$serverSentEvents$1.m;
        try {
            try {
                if (i2 == 0) {
                    ResultKt.b(objB0);
                    buildersKt$serverSentEvents$1.i = httpClient;
                    buildersKt$serverSentEvents$1.j = anonymousClass1;
                    buildersKt$serverSentEvents$1.m = 1;
                    HttpClientPluginKt.a(httpClient, SSEKt.b);
                    CompletableDeferred completableDeferredA = CompletableDeferredKt.a(null);
                    HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                    q1Var.i(httpRequestBuilder);
                    httpRequestBuilder.f.g(a, Boolean.TRUE);
                    kotlinx.coroutines.BuildersKt.c(httpClient, null, null, new BuildersKt$serverSentEventsSessioni8z2VEo$$inlined$processSessionrp2poPw$1(new HttpStatement(httpRequestBuilder, httpClient), completableDeferredA, httpClient, null), 3);
                    objB0 = completableDeferredA.b0(buildersKt$serverSentEvents$1);
                    if (objB0 != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        j.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    clientSSESession2 = buildersKt$serverSentEvents$1.k;
                    httpClient2 = buildersKt$serverSentEvents$1.i;
                    try {
                        ResultKt.b(objB0);
                        CoroutineScopeKt.b(clientSSESession2, null);
                        return Unit.a;
                    } catch (CancellationException e2) {
                        throw e2;
                    } catch (Throwable th) {
                        th = th;
                        throw a(httpClient2, clientSSESession2.g, clientSSESession2.f.f1(), th);
                    }
                }
                anonymousClass1 = buildersKt$serverSentEvents$1.j;
                httpClient = buildersKt$serverSentEvents$1.i;
                ResultKt.b(objB0);
                buildersKt$serverSentEvents$1.i = httpClient;
                buildersKt$serverSentEvents$1.j = null;
                buildersKt$serverSentEvents$1.k = clientSSESession;
                buildersKt$serverSentEvents$1.m = 2;
                if (anonymousClass1.invoke(clientSSESession, buildersKt$serverSentEvents$1) != coroutineSingletons) {
                    clientSSESession2 = clientSSESession;
                    CoroutineScopeKt.b(clientSSESession2, null);
                    return Unit.a;
                }
                return coroutineSingletons;
            } catch (CancellationException e3) {
                throw e3;
            } catch (Throwable th2) {
                th = th2;
                httpClient2 = httpClient;
                clientSSESession2 = clientSSESession;
                throw a(httpClient2, clientSSESession2.g, clientSSESession2.f.f1(), th);
            }
            clientSSESession = (ClientSSESession) objB0;
        } catch (Throwable th3) {
            CoroutineScopeKt.b(httpClient, null);
            throw th3;
        }
    }
}
