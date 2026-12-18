package io.ktor.client.plugins;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.statement.HttpResponse;
import io.ktor.events.EventDefinition;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeReference;
import kotlin.reflect.KTypeProjection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class HttpRequestRetryKt {
    public static final Logger a;
    public static final EventDefinition b;
    public static final ClientPlugin c;
    public static final AttributeKey d;
    public static final AttributeKey e;
    public static final AttributeKey f;
    public static final AttributeKey g;
    public static final AttributeKey h;

    static {
        TypeReference typeReferenceB;
        TypeReference typeReferenceD;
        TypeReference typeReferenceD2;
        TypeReference typeReferenceD3;
        Class cls = Boolean.TYPE;
        Class cls2 = Integer.TYPE;
        a = LoggerFactory.b("io.ktor.client.plugins.HttpRequestRetry");
        b = new EventDefinition();
        c = CreatePluginUtilsKt.a("RetryFeature", HttpRequestRetryKt$HttpRequestRetry$1.n, new a(7));
        ClassReference classReferenceA = Reflection.a(Integer.class);
        TypeReference typeReferenceD4 = null;
        try {
            typeReferenceB = Reflection.b(cls2);
        } catch (Throwable unused) {
            typeReferenceB = null;
        }
        d = new AttributeKey("MaxRetriesPerRequestAttributeKey", new TypeInfo(classReferenceA, typeReferenceB));
        ClassReference classReferenceA2 = Reflection.a(Function3.class);
        try {
            KTypeProjection kTypeProjection = KTypeProjection.c;
            typeReferenceD = Reflection.d(Function3.class, KTypeProjection.Companion.a(Reflection.b(HttpRetryShouldRetryContext.class)), KTypeProjection.Companion.a(Reflection.b(HttpRequest.class)), KTypeProjection.Companion.a(Reflection.b(HttpResponse.class)), KTypeProjection.Companion.a(Reflection.b(cls)));
        } catch (Throwable unused2) {
            typeReferenceD = null;
        }
        e = new AttributeKey("ShouldRetryPerRequestAttributeKey", new TypeInfo(classReferenceA2, typeReferenceD));
        ClassReference classReferenceA3 = Reflection.a(Function3.class);
        try {
            KTypeProjection kTypeProjection2 = KTypeProjection.c;
            typeReferenceD2 = Reflection.d(Function3.class, KTypeProjection.Companion.a(Reflection.b(HttpRetryShouldRetryContext.class)), KTypeProjection.Companion.a(Reflection.b(HttpRequestBuilder.class)), KTypeProjection.Companion.a(Reflection.b(Throwable.class)), KTypeProjection.Companion.a(Reflection.b(cls)));
        } catch (Throwable unused3) {
            typeReferenceD2 = null;
        }
        f = new AttributeKey("ShouldRetryOnExceptionPerRequestAttributeKey", new TypeInfo(classReferenceA3, typeReferenceD2));
        ClassReference classReferenceA4 = Reflection.a(Function2.class);
        try {
            KTypeProjection kTypeProjection3 = KTypeProjection.c;
            typeReferenceD3 = Reflection.d(Function2.class, KTypeProjection.Companion.a(Reflection.b(HttpRetryModifyRequestContext.class)), KTypeProjection.Companion.a(Reflection.b(HttpRequestBuilder.class)), KTypeProjection.Companion.a(Reflection.b(Unit.class)));
        } catch (Throwable unused4) {
            typeReferenceD3 = null;
        }
        g = new AttributeKey("ModifyRequestPerRequestAttributeKey", new TypeInfo(classReferenceA4, typeReferenceD3));
        ClassReference classReferenceA5 = Reflection.a(Function2.class);
        try {
            KTypeProjection kTypeProjection4 = KTypeProjection.c;
            typeReferenceD4 = Reflection.d(Function2.class, KTypeProjection.Companion.a(Reflection.b(HttpRetryDelayContext.class)), KTypeProjection.Companion.a(Reflection.b(cls2)), KTypeProjection.Companion.a(Reflection.b(Long.TYPE)));
        } catch (Throwable unused5) {
        }
        h = new AttributeKey("RetryDelayPerRequestAttributeKey", new TypeInfo(classReferenceA5, typeReferenceD4));
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0082  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [io.ktor.client.statement.HttpResponse] */
    /* JADX WARN: Type inference failed for: r7v1, types: [io.ktor.utils.io.ByteReadChannel] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v6, types: [io.ktor.utils.io.ByteReadChannel] */
    public static final Object a(HttpResponse httpResponse, ContinuationImpl continuationImpl) {
        HttpRequestRetryKt$throwOnInvalidResponseBody$1 httpRequestRetryKt$throwOnInvalidResponseBody$1;
        if (continuationImpl instanceof HttpRequestRetryKt$throwOnInvalidResponseBody$1) {
            httpRequestRetryKt$throwOnInvalidResponseBody$1 = (HttpRequestRetryKt$throwOnInvalidResponseBody$1) continuationImpl;
            int i = httpRequestRetryKt$throwOnInvalidResponseBody$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                httpRequestRetryKt$throwOnInvalidResponseBody$1.k = i - Integer.MIN_VALUE;
            } else {
                httpRequestRetryKt$throwOnInvalidResponseBody$1 = new HttpRequestRetryKt$throwOnInvalidResponseBody$1(continuationImpl);
            }
        } else {
            httpRequestRetryKt$throwOnInvalidResponseBody$1 = new HttpRequestRetryKt$throwOnInvalidResponseBody$1(continuationImpl);
        }
        Object objE = httpRequestRetryKt$throwOnInvalidResponseBody$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = httpRequestRetryKt$throwOnInvalidResponseBody$1.k;
        Logger logger = a;
        Object failure = Unit.a;
        try {
            try {
                if (i2 == 0) {
                    ResultKt.b(objE);
                    if (DoubleReceivePluginKt.b(httpResponse)) {
                        ByteReadChannel l = httpResponse.getL();
                        httpRequestRetryKt$throwOnInvalidResponseBody$1.i = l;
                        httpRequestRetryKt$throwOnInvalidResponseBody$1.k = 1;
                        ByteReadChannel.Companion companion = ByteReadChannel.a;
                        objE = l.e(1, httpRequestRetryKt$throwOnInvalidResponseBody$1);
                        httpResponse = l;
                        if (objE == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    return Boolean.valueOf(z);
                }
                if (i2 != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ByteReadChannel byteReadChannel = httpRequestRetryKt$throwOnInvalidResponseBody$1.i;
                ResultKt.b(objE);
                httpResponse = byteReadChannel;
                ByteReadChannelKt.a(httpResponse);
            } catch (Throwable th) {
                failure = new Result.Failure(th);
            }
            boolean zBooleanValue = ((Boolean) objE).booleanValue();
            Throwable thA = Result.a(failure);
            if (thA != null) {
                logger.g("Failed to close response body channel", thA);
            }
            boolean z = zBooleanValue;
            return Boolean.valueOf(z);
        } catch (Throwable th2) {
            try {
                ByteReadChannelKt.a(httpResponse);
            } catch (Throwable th3) {
                failure = new Result.Failure(th3);
            }
            Throwable thA2 = Result.a(failure);
            if (thA2 == null) {
                throw th2;
            }
            logger.g("Failed to close response body channel", thA2);
            throw th2;
        }
    }
}
