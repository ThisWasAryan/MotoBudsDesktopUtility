package io.ktor.client.plugins.sse;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.logging.LoggerJvmKt;
import io.ktor.utils.io.ByteReadChannelKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.sse.DefaultClientSSESession$doReconnection$2", f = "DefaultClientSSESession.kt", l = {105, 112, 114}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
final class DefaultClientSSESession$doReconnection$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Ref.IntRef j;
    public HttpRequestBuilder k;
    public HttpResponse l;
    public int m;
    public final /* synthetic */ DefaultClientSSESession n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultClientSSESession$doReconnection$2(DefaultClientSSESession defaultClientSSESession, Continuation continuation) {
        super(2, continuation);
        this.n = defaultClientSSESession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DefaultClientSSESession$doReconnection$2(this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DefaultClientSSESession$doReconnection$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0065 A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:8:0x0016, B:39:0x00d6, B:41:0x00e2, B:42:0x00e5, B:23:0x0042, B:26:0x0059, B:28:0x0065, B:29:0x0093, B:32:0x00a2, B:34:0x00b0, B:35:0x00c6, B:15:0x0028, B:18:0x002f), top: B:56:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a2 A[Catch: all -> 0x001b, PHI: r1 r7 r12
  0x00a2: PHI (r1v6 io.ktor.client.request.HttpRequestBuilder) = (r1v5 io.ktor.client.request.HttpRequestBuilder), (r1v12 io.ktor.client.request.HttpRequestBuilder) binds: [B:30:0x009f, B:15:0x0028] A[DONT_GENERATE, DONT_INLINE]
  0x00a2: PHI (r7v3 kotlin.jvm.internal.Ref$IntRef) = (r7v2 kotlin.jvm.internal.Ref$IntRef), (r7v7 kotlin.jvm.internal.Ref$IntRef) binds: [B:30:0x009f, B:15:0x0028] A[DONT_GENERATE, DONT_INLINE]
  0x00a2: PHI (r12v11 java.lang.Object) = (r12v10 java.lang.Object), (r12v0 java.lang.Object) binds: [B:30:0x009f, B:15:0x0028] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x001b, blocks: (B:8:0x0016, B:39:0x00d6, B:41:0x00e2, B:42:0x00e5, B:23:0x0042, B:26:0x0059, B:28:0x0065, B:29:0x0093, B:32:0x00a2, B:34:0x00b0, B:35:0x00c6, B:15:0x0028, B:18:0x002f), top: B:56:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b0 A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:8:0x0016, B:39:0x00d6, B:41:0x00e2, B:42:0x00e5, B:23:0x0042, B:26:0x0059, B:28:0x0065, B:29:0x0093, B:32:0x00a2, B:34:0x00b0, B:35:0x00c6, B:15:0x0028, B:18:0x002f), top: B:56:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00d5  */
    /* JADX WARN: Instruction removed from duplicated block: B:28:0x0065, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x00b0, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00d5 -> B:39:0x00d6). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.IntRef intRef;
        HttpRequestBuilder httpRequestBuilderA;
        Logger logger;
        HttpResponse httpResponseE;
        Logger logger2;
        HttpResponse httpResponse;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.m;
        DefaultClientSSESession defaultClientSSESession = this.n;
        try {
            if (i == 0) {
                ResultKt.b(obj);
                Ref.IntRef intRef2 = new Ref.IntRef();
                intRef2.f = 1;
                intRef = intRef2;
                if (intRef.f <= 0) {
                    ByteReadChannelKt.a(defaultClientSSESession.f);
                    long j = defaultClientSSESession.i;
                    this.j = intRef;
                    this.k = null;
                    this.l = null;
                    this.m = 1;
                    if (DelayKt.b(j, this) != coroutineSingletons) {
                        httpRequestBuilderA = DefaultClientSSESession.a(defaultClientSSESession);
                        logger = SSEKt.a;
                        if (LoggerJvmKt.a(logger)) {
                            logger.j("Sending SSE request " + httpRequestBuilderA.a + " (attempt " + (intRef.f + 1) + "/1)");
                        }
                        HttpClient httpClient = defaultClientSSESession.o;
                        this.j = intRef;
                        this.k = httpRequestBuilderA;
                        this.m = 2;
                        obj = httpClient.a(httpRequestBuilderA, this);
                        if (obj == coroutineSingletons) {
                            httpResponseE = ((HttpClientCall) obj).e();
                            logger2 = SSEKt.a;
                            if (LoggerJvmKt.a(logger2)) {
                                logger2.j("Receive response for reconnection SSE request to " + httpRequestBuilderA.a);
                            }
                            this.j = intRef;
                            this.k = null;
                            this.l = httpResponseE;
                            this.m = 3;
                            if (SSEKt.a(httpResponseE, this) != coroutineSingletons) {
                                httpResponse = httpResponseE;
                            }
                        }
                    }
                    return coroutineSingletons;
                }
                return Unit.a;
            }
            if (i == 1) {
                intRef = this.j;
                ResultKt.b(obj);
                httpRequestBuilderA = DefaultClientSSESession.a(defaultClientSSESession);
                logger = SSEKt.a;
                if (LoggerJvmKt.a(logger)) {
                    logger.j("Sending SSE request " + httpRequestBuilderA.a + " (attempt " + (intRef.f + 1) + "/1)");
                }
                HttpClient httpClient2 = defaultClientSSESession.o;
                this.j = intRef;
                this.k = httpRequestBuilderA;
                this.m = 2;
                obj = httpClient2.a(httpRequestBuilderA, this);
                if (obj == coroutineSingletons) {
                    httpResponseE = ((HttpClientCall) obj).e();
                    logger2 = SSEKt.a;
                    if (LoggerJvmKt.a(logger2)) {
                        logger2.j("Receive response for reconnection SSE request to " + httpRequestBuilderA.a);
                    }
                    this.j = intRef;
                    this.k = null;
                    this.l = httpResponseE;
                    this.m = 3;
                    if (SSEKt.a(httpResponseE, this) != coroutineSingletons) {
                        httpResponse = httpResponseE;
                    }
                }
                return coroutineSingletons;
            }
            if (i == 2) {
                httpRequestBuilderA = this.k;
                intRef = this.j;
                ResultKt.b(obj);
                httpResponseE = ((HttpClientCall) obj).e();
                logger2 = SSEKt.a;
                if (LoggerJvmKt.a(logger2)) {
                    logger2.j("Receive response for reconnection SSE request to " + httpRequestBuilderA.a);
                }
                this.j = intRef;
                this.k = null;
                this.l = httpResponseE;
                this.m = 3;
                if (SSEKt.a(httpResponseE, this) != coroutineSingletons) {
                    httpResponse = httpResponseE;
                }
                return coroutineSingletons;
            }
            if (i != 3) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            httpResponse = this.l;
            intRef = this.j;
            ResultKt.b(obj);
        } catch (Throwable th) {
            if (intRef.f == 0) {
                Logger logger3 = SSEKt.a;
                if (LoggerJvmKt.a(logger3)) {
                    logger3.j("Max retries (0) reached for SSE reconnection, closing session");
                }
                throw th;
            }
            Logger logger4 = SSEKt.a;
            if (LoggerJvmKt.a(logger4)) {
                logger4.j("SSE reconnection attempt " + (intRef.f + 1) + " failed");
            }
            intRef.f++;
        }
        if (Intrinsics.a(httpResponse.getH(), HttpStatusCode.j)) {
            defaultClientSSESession.l = false;
        }
        defaultClientSSESession.f = httpResponse.getL();
        return Unit.a;
    }
}
