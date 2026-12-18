package io.ktor.client.statement;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.h9;
import defpackage.j;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequest;
import io.ktor.http.ContentType;
import io.ktor.http.ContentTypesKt;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.charsets.EncodingKt;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeReference;
import kotlinx.io.Source;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class HttpResponseKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(HttpResponse httpResponse, Charset charset, ContinuationImpl continuationImpl) {
        HttpResponseKt$bodyAsText$1 httpResponseKt$bodyAsText$1;
        TypeReference typeReferenceB;
        CharsetDecoder charsetDecoder;
        if (continuationImpl instanceof HttpResponseKt$bodyAsText$1) {
            httpResponseKt$bodyAsText$1 = (HttpResponseKt$bodyAsText$1) continuationImpl;
            int i = httpResponseKt$bodyAsText$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                httpResponseKt$bodyAsText$1.k = i - Integer.MIN_VALUE;
            } else {
                httpResponseKt$bodyAsText$1 = new HttpResponseKt$bodyAsText$1(continuationImpl);
            }
        } else {
            httpResponseKt$bodyAsText$1 = new HttpResponseKt$bodyAsText$1(continuationImpl);
        }
        Object objA = httpResponseKt$bodyAsText$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = httpResponseKt$bodyAsText$1.k;
        if (i2 == 0) {
            ResultKt.b(objA);
            httpResponse.getClass();
            ContentType contentTypeC = HttpMessagePropertiesKt.c(httpResponse);
            Charset charsetA = contentTypeC != null ? ContentTypesKt.a(contentTypeC) : null;
            if (charsetA != null) {
                charset = charsetA;
            }
            CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
            HttpClientCall f = httpResponse.getF();
            ClassReference classReferenceA = Reflection.a(Source.class);
            try {
                typeReferenceB = Reflection.b(Source.class);
            } catch (Throwable unused) {
                typeReferenceB = null;
            }
            TypeInfo typeInfo = new TypeInfo(classReferenceA, typeReferenceB);
            httpResponseKt$bodyAsText$1.i = charsetDecoderNewDecoder;
            httpResponseKt$bodyAsText$1.k = 1;
            objA = f.a(typeInfo, httpResponseKt$bodyAsText$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
            charsetDecoder = charsetDecoderNewDecoder;
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            charsetDecoder = httpResponseKt$bodyAsText$1.i;
            ResultKt.b(objA);
        }
        if (objA != null) {
            charsetDecoder.getClass();
            return EncodingKt.a(charsetDecoder, (Source) objA);
        }
        h9.l("null cannot be cast to non-null type kotlinx.io.Source");
        return null;
    }

    public static final HttpRequest b(HttpResponse httpResponse) {
        httpResponse.getClass();
        return httpResponse.getF().d();
    }
}
