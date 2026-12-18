package io.ktor.client.statement;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.call.SavedCallKt;
import io.ktor.client.plugins.DoubleReceivePluginKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.utils.ExceptionUtilsJvmKt;
import io.ktor.util.AttributeKey;
import io.ktor.utils.io.ByteReadChannelKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/statement/HttpStatement;", "", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class HttpStatement {
    public final HttpRequestBuilder a;
    public final HttpClient b;

    public HttpStatement(HttpRequestBuilder httpRequestBuilder, HttpClient httpClient) {
        httpClient.getClass();
        this.a = httpRequestBuilder;
        this.b = httpClient;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(HttpResponse httpResponse, Throwable th, ContinuationImpl continuationImpl) {
        HttpStatement$cleanup$2 httpStatement$cleanup$2;
        if (continuationImpl instanceof HttpStatement$cleanup$2) {
            httpStatement$cleanup$2 = (HttpStatement$cleanup$2) continuationImpl;
            int i = httpStatement$cleanup$2.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                httpStatement$cleanup$2.l = i - Integer.MIN_VALUE;
            } else {
                httpStatement$cleanup$2 = new HttpStatement$cleanup$2(this, continuationImpl);
            }
        } else {
            httpStatement$cleanup$2 = new HttpStatement$cleanup$2(this, continuationImpl);
        }
        Object obj = httpStatement$cleanup$2.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = httpStatement$cleanup$2.l;
        if (i2 == 0) {
            ResultKt.b(obj);
            CompletableJob completableJob = (CompletableJob) JobKt.g(httpResponse.getG());
            if (th == null) {
                completableJob.e();
            } else if (th instanceof CancellationException) {
                completableJob.i((CancellationException) th);
            } else {
                completableJob.i(ExceptionsKt.a("Exception occurred during request execution", th));
            }
            if (!DoubleReceivePluginKt.b(httpResponse)) {
                try {
                    ByteReadChannelKt.a(httpResponse.getL());
                } catch (Throwable unused) {
                }
            }
            httpStatement$cleanup$2.i = completableJob;
            httpStatement$cleanup$2.l = 1;
            if (completableJob.M(httpStatement$cleanup$2) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00d7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00bc, code lost:
    
        if (r12 == r1) goto L65;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [io.ktor.client.statement.HttpStatement] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v3, types: [io.ktor.client.statement.HttpStatement] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r12v0, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r12v1, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [int] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v3, types: [io.ktor.client.statement.HttpResponse, java.lang.Object, kotlinx.coroutines.CoroutineScope] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v5, types: [io.ktor.client.statement.HttpResponse] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [io.ktor.client.statement.HttpResponse] */
    /* JADX WARN: Type inference failed for: r5v9, types: [io.ktor.client.statement.HttpResponse] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(kotlin.jvm.functions.Function2 r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.statement.HttpStatement.b(kotlin.jvm.functions.Function2, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Continuation continuation) {
        HttpStatement$fetchResponse$1 httpStatement$fetchResponse$1;
        int i;
        int i2;
        HttpClientCall httpClientCall;
        int i3;
        HttpResponse httpResponseE;
        HttpResponse httpResponseE2;
        if (continuation instanceof HttpStatement$fetchResponse$1) {
            httpStatement$fetchResponse$1 = (HttpStatement$fetchResponse$1) continuation;
            int i4 = httpStatement$fetchResponse$1.o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                httpStatement$fetchResponse$1.o = i4 - Integer.MIN_VALUE;
            } else {
                httpStatement$fetchResponse$1 = new HttpStatement$fetchResponse$1(this, continuation);
            }
        } else {
            httpStatement$fetchResponse$1 = new HttpStatement$fetchResponse$1(this, continuation);
        }
        Object objA = httpStatement$fetchResponse$1.m;
        Object obj = CoroutineSingletons.f;
        int i5 = httpStatement$fetchResponse$1.o;
        try {
            if (i5 == 0) {
                ResultKt.b(objA);
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpRequestBuilder httpRequestBuilder2 = this.a;
                httpRequestBuilder.e = httpRequestBuilder2.e;
                httpRequestBuilder.e(httpRequestBuilder2);
                HttpClient httpClient = this.b;
                httpStatement$fetchResponse$1.i = 0;
                httpStatement$fetchResponse$1.j = 0;
                httpStatement$fetchResponse$1.o = 1;
                objA = httpClient.a(httpRequestBuilder, httpStatement$fetchResponse$1);
                if (objA != obj) {
                    i = 0;
                    i2 = 0;
                }
                return obj;
            }
            if (i5 == 1) {
                i = httpStatement$fetchResponse$1.j;
                i2 = httpStatement$fetchResponse$1.i;
                ResultKt.b(objA);
            } else {
                if (i5 != 2) {
                    if (i5 != 3) {
                        j.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    HttpResponse httpResponse = httpStatement$fetchResponse$1.l;
                    ResultKt.b(objA);
                    return httpResponse;
                }
                i = httpStatement$fetchResponse$1.j;
                i3 = httpStatement$fetchResponse$1.i;
                httpClientCall = httpStatement$fetchResponse$1.k;
                ResultKt.b(objA);
            }
            httpResponseE = ((HttpClientCall) objA).e();
            httpResponseE2 = httpClientCall.e();
            httpStatement$fetchResponse$1.k = null;
            httpStatement$fetchResponse$1.l = httpResponseE;
            httpStatement$fetchResponse$1.i = i3;
            httpStatement$fetchResponse$1.j = i;
            httpStatement$fetchResponse$1.o = 3;
            if (a(httpResponseE2, null, httpStatement$fetchResponse$1) != obj) {
                return obj;
            }
            return httpResponseE;
            HttpClientCall httpClientCall2 = (HttpClientCall) objA;
            httpStatement$fetchResponse$1.k = httpClientCall2;
            httpStatement$fetchResponse$1.i = i2;
            httpStatement$fetchResponse$1.j = i;
            httpStatement$fetchResponse$1.o = 2;
            Object objA2 = SavedCallKt.a(httpClientCall2, httpStatement$fetchResponse$1);
            if (objA2 != obj) {
                int i6 = i2;
                httpClientCall = httpClientCall2;
                objA = objA2;
                i3 = i6;
                httpResponseE = ((HttpClientCall) objA).e();
                httpResponseE2 = httpClientCall.e();
                httpStatement$fetchResponse$1.k = null;
                httpStatement$fetchResponse$1.l = httpResponseE;
                httpStatement$fetchResponse$1.i = i3;
                httpStatement$fetchResponse$1.j = i;
                httpStatement$fetchResponse$1.o = 3;
                if (a(httpResponseE2, null, httpStatement$fetchResponse$1) != obj) {
                    return httpResponseE;
                }
            }
            return obj;
        } catch (CancellationException e) {
            throw ExceptionUtilsJvmKt.a(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(ContinuationImpl continuationImpl) throws Throwable {
        HttpStatement$fetchStreamingResponse$1 httpStatement$fetchStreamingResponse$1;
        if (continuationImpl instanceof HttpStatement$fetchStreamingResponse$1) {
            httpStatement$fetchStreamingResponse$1 = (HttpStatement$fetchStreamingResponse$1) continuationImpl;
            int i = httpStatement$fetchStreamingResponse$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                httpStatement$fetchStreamingResponse$1.k = i - Integer.MIN_VALUE;
            } else {
                httpStatement$fetchStreamingResponse$1 = new HttpStatement$fetchStreamingResponse$1(this, continuationImpl);
            }
        } else {
            httpStatement$fetchStreamingResponse$1 = new HttpStatement$fetchStreamingResponse$1(this, continuationImpl);
        }
        Object objA = httpStatement$fetchStreamingResponse$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = httpStatement$fetchStreamingResponse$1.k;
        try {
            if (i2 == 0) {
                ResultKt.b(objA);
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpRequestBuilder httpRequestBuilder2 = this.a;
                httpRequestBuilder.e = httpRequestBuilder2.e;
                httpRequestBuilder.e(httpRequestBuilder2);
                AttributeKey attributeKey = DoubleReceivePluginKt.a;
                httpRequestBuilder.f.g(DoubleReceivePluginKt.a, Unit.a);
                HttpClient httpClient = this.b;
                httpStatement$fetchStreamingResponse$1.k = 1;
                objA = httpClient.a(httpRequestBuilder, httpStatement$fetchStreamingResponse$1);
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
            return ((HttpClientCall) objA).e();
        } catch (CancellationException e) {
            throw ExceptionUtilsJvmKt.a(e);
        }
    }

    public final String toString() {
        return "HttpStatement[" + this.a.a + ']';
    }
}
