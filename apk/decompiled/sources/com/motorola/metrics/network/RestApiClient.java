package com.motorola.metrics.network;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.metrics.common.Logger;
import com.motorola.metrics.models.AuthResponseV2;
import com.motorola.metrics.models.RegisterResponse;
import com.motorola.metrics.models.ServerResponse;
import defpackage.j;
import defpackage.p9;
import defpackage.xb;
import io.ktor.client.HttpClient;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.engine.okhttp.OkHttp;
import io.ktor.client.plugins.HttpRequestRetryKt;
import io.ktor.client.plugins.HttpTimeoutKt;
import io.ktor.client.plugins.contentnegotiation.ContentNegotiationKt;
import io.ktor.client.plugins.logging.LoggingKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.request.UtilsKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.ContentType;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.URLParserKt;
import io.ktor.http.content.NullBody;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeReference;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/metrics/network/RestApiClient;", "", "Companion", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class RestApiClient {
    public static final Lazy b = LazyKt.b(new p9(15));
    public final HttpClient a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/metrics/network/RestApiClient$Companion;", "", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static RestApiClient a() {
            return (RestApiClient) RestApiClient.b.getValue();
        }
    }

    public RestApiClient() {
        HttpClientConfig httpClientConfig = new HttpClientConfig();
        httpClientConfig.a(ContentNegotiationKt.d, new xb(1));
        httpClientConfig.a(HttpRequestRetryKt.c, new xb(2));
        httpClientConfig.a(HttpTimeoutKt.b, new xb(3));
        httpClientConfig.a(LoggingKt.c, new xb(4));
        this.a = new HttpClient(OkHttp.a.a(httpClientConfig.d), httpClientConfig);
    }

    public static Pair a(String str) {
        byte[] bArrS = StringsKt.s(str);
        try {
            byte[] bArrA = PlatformNetworkKt.a(str);
            Log.d(Logger.a(), "GZIP — raw: " + bArrS.length + " B → compressed: " + bArrA.length + " B");
            return new Pair(bArrA, ContentType.Application.b);
        } catch (Exception e) {
            Log.e(Logger.a(), "GZIP compression failed, sending uncompressed. Cause: " + e.getMessage());
            return new Pair(bArrS, ContentType.Application.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(HttpMethod httpMethod, String str, String str2, Pair pair, ContinuationImpl continuationImpl) {
        RestApiClient$execute$1 restApiClient$execute$1;
        TypeReference typeReferenceB;
        TypeReference typeReferenceB2;
        if (continuationImpl instanceof RestApiClient$execute$1) {
            restApiClient$execute$1 = (RestApiClient$execute$1) continuationImpl;
            int i = restApiClient$execute$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                restApiClient$execute$1.k = i - Integer.MIN_VALUE;
            } else {
                restApiClient$execute$1 = new RestApiClient$execute$1(this, continuationImpl);
            }
        } else {
            restApiClient$execute$1 = new RestApiClient$execute$1(this, continuationImpl);
        }
        Object objB = restApiClient$execute$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = restApiClient$execute$1.k;
        try {
            if (i2 == 0) {
                ResultKt.b(objB);
                byte[] bArr = (byte[]) pair.f;
                ContentType contentType = (ContentType) pair.g;
                HttpClient httpClient = this.a;
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                AttributeKey attributeKey = HttpRequestKt.a;
                str.getClass();
                URLParserKt.b(httpRequestBuilder.a, str);
                httpMethod.getClass();
                httpRequestBuilder.b = httpMethod;
                UtilsKt.a(httpRequestBuilder, "Authorization", str2);
                HttpMessagePropertiesKt.e(httpRequestBuilder, contentType);
                if (bArr == null) {
                    httpRequestBuilder.d = NullBody.a;
                    ClassReference classReferenceA = Reflection.a(byte[].class);
                    try {
                        typeReferenceB2 = Reflection.b(byte[].class);
                    } catch (Throwable unused) {
                        typeReferenceB2 = null;
                    }
                    httpRequestBuilder.c(new TypeInfo(classReferenceA, typeReferenceB2));
                } else if (bArr instanceof OutgoingContent) {
                    httpRequestBuilder.d = bArr;
                    httpRequestBuilder.c(null);
                } else {
                    httpRequestBuilder.d = bArr;
                    ClassReference classReferenceA2 = Reflection.a(byte[].class);
                    try {
                        typeReferenceB = Reflection.b(byte[].class);
                    } catch (Throwable unused2) {
                        typeReferenceB = null;
                    }
                    httpRequestBuilder.c(new TypeInfo(classReferenceA2, typeReferenceB));
                }
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
                RestApiClient$execute$3 restApiClient$execute$3 = new RestApiClient$execute$3(str, null);
                restApiClient$execute$1.k = 1;
                objB = httpStatement.b(restApiClient$execute$3, restApiClient$execute$1);
                if (objB == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(objB);
            }
            return (ServerResponse) objB;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            Log.e(Logger.a(), "execute: " + e2);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, String str2, String str3, ContinuationImpl continuationImpl) {
        RestApiClient$metricsAuthV2$1 restApiClient$metricsAuthV2$1;
        TypeReference typeReferenceB;
        TypeReference typeReferenceB2;
        if (continuationImpl instanceof RestApiClient$metricsAuthV2$1) {
            restApiClient$metricsAuthV2$1 = (RestApiClient$metricsAuthV2$1) continuationImpl;
            int i = restApiClient$metricsAuthV2$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                restApiClient$metricsAuthV2$1.k = i - Integer.MIN_VALUE;
            } else {
                restApiClient$metricsAuthV2$1 = new RestApiClient$metricsAuthV2$1(this, continuationImpl);
            }
        } else {
            restApiClient$metricsAuthV2$1 = new RestApiClient$metricsAuthV2$1(this, continuationImpl);
        }
        Object objB = restApiClient$metricsAuthV2$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = restApiClient$metricsAuthV2$1.k;
        try {
            if (i2 == 0) {
                ResultKt.b(objB);
                Pair pairA = a(str3);
                byte[] bArr = (byte[]) pairA.f;
                ContentType contentType = (ContentType) pairA.g;
                HttpClient httpClient = this.a;
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                AttributeKey attributeKey = HttpRequestKt.a;
                URLParserKt.b(httpRequestBuilder.a, str + "/metrics-server/metrics/auth");
                HttpMethod httpMethod = HttpMethod.c;
                httpMethod.getClass();
                httpRequestBuilder.b = httpMethod;
                UtilsKt.a(httpRequestBuilder, "Authorization", str2);
                HttpMessagePropertiesKt.e(httpRequestBuilder, contentType);
                if (bArr == null) {
                    httpRequestBuilder.d = NullBody.a;
                    ClassReference classReferenceA = Reflection.a(byte[].class);
                    try {
                        typeReferenceB2 = Reflection.b(byte[].class);
                    } catch (Throwable unused) {
                        typeReferenceB2 = null;
                    }
                    httpRequestBuilder.c(new TypeInfo(classReferenceA, typeReferenceB2));
                } else if (bArr instanceof OutgoingContent) {
                    httpRequestBuilder.d = bArr;
                    httpRequestBuilder.c(null);
                } else {
                    httpRequestBuilder.d = bArr;
                    ClassReference classReferenceA2 = Reflection.a(byte[].class);
                    try {
                        typeReferenceB = Reflection.b(byte[].class);
                    } catch (Throwable unused2) {
                        typeReferenceB = null;
                    }
                    httpRequestBuilder.c(new TypeInfo(classReferenceA2, typeReferenceB));
                }
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
                RestApiClient$metricsAuthV2$3 restApiClient$metricsAuthV2$3 = new RestApiClient$metricsAuthV2$3(2, null);
                restApiClient$metricsAuthV2$1.k = 1;
                objB = httpStatement.b(restApiClient$metricsAuthV2$3, restApiClient$metricsAuthV2$1);
                if (objB == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(objB);
            }
            return (AuthResponseV2) objB;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            Log.e(Logger.a(), "metricsAuthV2: " + e2);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, String str2, String str3, ContinuationImpl continuationImpl) {
        RestApiClient$registration$1 restApiClient$registration$1;
        TypeReference typeReferenceB;
        TypeReference typeReferenceB2;
        if (continuationImpl instanceof RestApiClient$registration$1) {
            restApiClient$registration$1 = (RestApiClient$registration$1) continuationImpl;
            int i = restApiClient$registration$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                restApiClient$registration$1.k = i - Integer.MIN_VALUE;
            } else {
                restApiClient$registration$1 = new RestApiClient$registration$1(this, continuationImpl);
            }
        } else {
            restApiClient$registration$1 = new RestApiClient$registration$1(this, continuationImpl);
        }
        Object objB = restApiClient$registration$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = restApiClient$registration$1.k;
        try {
            if (i2 == 0) {
                ResultKt.b(objB);
                Pair pairA = a(str3);
                byte[] bArr = (byte[]) pairA.f;
                ContentType contentType = (ContentType) pairA.g;
                HttpClient httpClient = this.a;
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                AttributeKey attributeKey = HttpRequestKt.a;
                URLParserKt.b(httpRequestBuilder.a, str + "/metrics-server/metrics/registration");
                HttpMethod httpMethod = HttpMethod.c;
                httpMethod.getClass();
                httpRequestBuilder.b = httpMethod;
                UtilsKt.a(httpRequestBuilder, "Authorization", str2);
                HttpMessagePropertiesKt.e(httpRequestBuilder, contentType);
                if (bArr == null) {
                    httpRequestBuilder.d = NullBody.a;
                    ClassReference classReferenceA = Reflection.a(byte[].class);
                    try {
                        typeReferenceB2 = Reflection.b(byte[].class);
                    } catch (Throwable unused) {
                        typeReferenceB2 = null;
                    }
                    httpRequestBuilder.c(new TypeInfo(classReferenceA, typeReferenceB2));
                } else if (bArr instanceof OutgoingContent) {
                    httpRequestBuilder.d = bArr;
                    httpRequestBuilder.c(null);
                } else {
                    httpRequestBuilder.d = bArr;
                    ClassReference classReferenceA2 = Reflection.a(byte[].class);
                    try {
                        typeReferenceB = Reflection.b(byte[].class);
                    } catch (Throwable unused2) {
                        typeReferenceB = null;
                    }
                    httpRequestBuilder.c(new TypeInfo(classReferenceA2, typeReferenceB));
                }
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
                RestApiClient$registration$3 restApiClient$registration$3 = new RestApiClient$registration$3(2, null);
                restApiClient$registration$1.k = 1;
                objB = httpStatement.b(restApiClient$registration$3, restApiClient$registration$1);
                if (objB == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(objB);
            }
            return (RegisterResponse) objB;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            Log.e(Logger.a(), "registration: " + e2);
            return null;
        }
    }
}
