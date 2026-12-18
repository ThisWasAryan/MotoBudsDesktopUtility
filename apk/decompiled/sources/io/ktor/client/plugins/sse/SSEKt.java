package io.ktor.client.plugins.sse;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.call.SavedCallKt;
import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.ContentType;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.AttributeKey;
import io.ktor.util.logging.LoggerJvmKt;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SSEKt {
    public static final Logger a = LoggerFactory.b("io.ktor.client.plugins.sse.SSE");
    public static final ClientPlugin b = CreatePluginUtilsKt.a("SSE", SSEKt$SSE$1.n, new a());
    public static final AttributeKey c;
    public static final AttributeKey d;

    static {
        TypeReference typeReferenceB;
        ClassReference classReferenceA = Reflection.a(HttpClient.class);
        TypeReference typeReferenceB2 = null;
        try {
            typeReferenceB = Reflection.b(HttpClient.class);
        } catch (Throwable unused) {
            typeReferenceB = null;
        }
        c = new AttributeKey("SSEClientForReconnection", new TypeInfo(classReferenceA, typeReferenceB));
        ClassReference classReferenceA2 = Reflection.a(Boolean.class);
        try {
            typeReferenceB2 = Reflection.b(Boolean.TYPE);
        } catch (Throwable unused2) {
        }
        d = new AttributeKey("SSEReconnectionRequestAttr", new TypeInfo(classReferenceA2, typeReferenceB2));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(HttpResponse httpResponse, ContinuationImpl continuationImpl) {
        SSEKt$checkResponse$1 sSEKt$checkResponse$1;
        ContentType contentType;
        HttpStatusCode httpStatusCode;
        if (continuationImpl instanceof SSEKt$checkResponse$1) {
            sSEKt$checkResponse$1 = (SSEKt$checkResponse$1) continuationImpl;
            int i = sSEKt$checkResponse$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                sSEKt$checkResponse$1.l = i - Integer.MIN_VALUE;
            } else {
                sSEKt$checkResponse$1 = new SSEKt$checkResponse$1(continuationImpl);
            }
        } else {
            sSEKt$checkResponse$1 = new SSEKt$checkResponse$1(continuationImpl);
        }
        Object objB = sSEKt$checkResponse$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = sSEKt$checkResponse$1.l;
        if (i2 != 0) {
            if (i2 == 1) {
                httpStatusCode = sSEKt$checkResponse$1.i;
                ResultKt.b(objB);
                throw new SSEClientException((HttpResponse) objB, null, "Expected status code " + HttpStatusCode.i.f + " but was " + httpStatusCode.f, 2);
            }
            if (i2 != 2) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            contentType = sSEKt$checkResponse$1.j;
            ResultKt.b(objB);
            throw new SSEClientException((HttpResponse) objB, null, "Expected Content-Type " + ContentType.Text.b + " but was " + contentType, 2);
        }
        ResultKt.b(objB);
        HttpStatusCode h = httpResponse.getH();
        ContentType contentTypeC = HttpMessagePropertiesKt.c(httpResponse);
        boolean zA = Intrinsics.a(h, HttpStatusCode.j);
        Unit unit = Unit.a;
        if (!zA) {
            if (Intrinsics.a(h, HttpStatusCode.i)) {
                if (!Intrinsics.a(contentTypeC != null ? contentTypeC.d() : null, ContentType.Text.b)) {
                    sSEKt$checkResponse$1.i = null;
                    sSEKt$checkResponse$1.j = contentTypeC;
                    sSEKt$checkResponse$1.l = 2;
                    objB = b(httpResponse, sSEKt$checkResponse$1);
                    if (objB != coroutineSingletons) {
                        contentType = contentTypeC;
                        throw new SSEClientException((HttpResponse) objB, null, "Expected Content-Type " + ContentType.Text.b + " but was " + contentType, 2);
                    }
                }
            } else {
                sSEKt$checkResponse$1.i = h;
                sSEKt$checkResponse$1.j = null;
                sSEKt$checkResponse$1.l = 1;
                Object objB2 = b(httpResponse, sSEKt$checkResponse$1);
                if (objB2 != coroutineSingletons) {
                    objB = objB2;
                    httpStatusCode = h;
                    throw new SSEClientException((HttpResponse) objB, null, "Expected status code " + HttpStatusCode.i.f + " but was " + httpStatusCode.f, 2);
                }
            }
            return coroutineSingletons;
        }
        Logger logger = a;
        if (LoggerJvmKt.a(logger)) {
            logger.j("Receive status code NoContent for SSE request to " + httpResponse.getF().d().getH());
            return unit;
        }
        return unit;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(HttpResponse httpResponse, ContinuationImpl continuationImpl) {
        SSEKt$saved$1 sSEKt$saved$1;
        if (continuationImpl instanceof SSEKt$saved$1) {
            sSEKt$saved$1 = (SSEKt$saved$1) continuationImpl;
            int i = sSEKt$saved$1.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                sSEKt$saved$1.j = i - Integer.MIN_VALUE;
            } else {
                sSEKt$saved$1 = new SSEKt$saved$1(continuationImpl);
            }
        } else {
            sSEKt$saved$1 = new SSEKt$saved$1(continuationImpl);
        }
        Object objA = sSEKt$saved$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = sSEKt$saved$1.j;
        if (i2 == 0) {
            ResultKt.b(objA);
            HttpClientCall f = httpResponse.getF();
            sSEKt$saved$1.j = 1;
            objA = SavedCallKt.a(f, sSEKt$saved$1);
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
        HttpClientCall httpClientCall = (HttpClientCall) objA;
        httpClientCall.d().getK().b(BuildersKt.a);
        return httpClientCall.e();
    }
}
