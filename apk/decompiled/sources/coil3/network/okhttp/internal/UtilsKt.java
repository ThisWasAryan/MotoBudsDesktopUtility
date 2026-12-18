package coil3.network.okhttp.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.network.NetworkClientKt;
import coil3.network.NetworkHeaders;
import coil3.network.NetworkRequest;
import coil3.network.NetworkRequestBody;
import coil3.network.NetworkResponse;
import defpackage.j;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal._HeadersCommonKt;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"coil-network-okhttp"}, k = 2, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class UtilsKt {
    public static final NetworkResponse a(Response response) {
        BufferedSource bufferedSourceI1;
        int i = response.i;
        long j = response.q;
        long j2 = response.r;
        Headers headers = response.k;
        NetworkHeaders.Builder builder = new NetworkHeaders.Builder();
        for (Pair<? extends String, ? extends String> pair : headers) {
            builder.a((String) pair.f, (String) pair.g);
        }
        NetworkHeaders networkHeadersB = builder.b();
        ResponseBody responseBody = response.l;
        return new NetworkResponse(i, j, j2, networkHeadersB, (responseBody == null || (bufferedSourceI1 = responseBody.I1()) == null) ? null : NetworkClientKt.a(bufferedSourceI1), response);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0091  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ad A[LOOP:1: B:30:0x00a7->B:32:0x00ad, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object b(NetworkRequest networkRequest, ContinuationImpl continuationImpl) {
        UtilsKt$toRequest$1 utilsKt$toRequest$1;
        Request.Builder builder;
        String str;
        Request.Builder builder2;
        Request.Builder builder3;
        NetworkRequest networkRequest2;
        String str2;
        Headers.Builder builder4;
        String str3;
        if (continuationImpl instanceof UtilsKt$toRequest$1) {
            utilsKt$toRequest$1 = (UtilsKt$toRequest$1) continuationImpl;
            int i = utilsKt$toRequest$1.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                utilsKt$toRequest$1.n = i - Integer.MIN_VALUE;
            } else {
                utilsKt$toRequest$1 = new UtilsKt$toRequest$1(continuationImpl);
            }
        } else {
            utilsKt$toRequest$1 = new UtilsKt$toRequest$1(continuationImpl);
        }
        Object obj = utilsKt$toRequest$1.m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = utilsKt$toRequest$1.n;
        RequestBody requestBody = null;
        Object[] objArr = 0;
        if (i2 == 0) {
            ResultKt.b(obj);
            builder = new Request.Builder();
            builder.c(networkRequest.a);
            String str4 = networkRequest.b;
            NetworkRequestBody networkRequestBody = networkRequest.d;
            if (networkRequestBody != null) {
                utilsKt$toRequest$1.i = networkRequest;
                utilsKt$toRequest$1.j = builder;
                utilsKt$toRequest$1.k = builder;
                utilsKt$toRequest$1.l = str4;
                utilsKt$toRequest$1.n = 1;
                Object objC = c(networkRequestBody, utilsKt$toRequest$1);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
                builder3 = builder;
                obj = objC;
                networkRequest2 = networkRequest;
                str2 = str4;
                builder2 = builder3;
            } else {
                str = str4;
                builder2 = builder;
            }
            String str5 = str;
            networkRequest2 = networkRequest;
            str2 = str5;
            builder3 = builder;
            builder3.b(str2, requestBody);
            NetworkHeaders networkHeaders = networkRequest2.c;
            builder4 = new Headers.Builder();
            for (Map.Entry entry : networkHeaders.a.entrySet()) {
                str3 = (String) entry.getKey();
                for (String str6 : (List) entry.getValue()) {
                    str3.getClass();
                    str6.getClass();
                    _HeadersCommonKt.b(str3);
                    _HeadersCommonKt.a(builder4, str3, str6);
                }
            }
            Headers headersA = builder4.a();
            builder2.getClass();
            builder2.c = headersA.e();
            return new Request(builder2);
        }
        if (i2 != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str2 = utilsKt$toRequest$1.l;
        builder3 = utilsKt$toRequest$1.k;
        builder2 = utilsKt$toRequest$1.j;
        networkRequest2 = utilsKt$toRequest$1.i;
        ResultKt.b(obj);
        final ByteString byteString = (ByteString) obj;
        if (byteString != null) {
            int i3 = RequestBody.a;
            final Object[] objArr2 = objArr == true ? 1 : 0;
            requestBody = new RequestBody() { // from class: okhttp3.RequestBody$Companion$toRequestBody$1
                @Override // okhttp3.RequestBody
                public final long a() {
                    return byteString.d();
                }

                @Override // okhttp3.RequestBody
                /* JADX INFO: renamed from: b, reason: from getter */
                public final MediaType getB() {
                    return objArr2;
                }

                @Override // okhttp3.RequestBody
                public final void e(BufferedSink bufferedSink) {
                    bufferedSink.m1(byteString);
                }
            };
        } else {
            NetworkRequest networkRequest3 = networkRequest2;
            str = str2;
            networkRequest = networkRequest3;
            builder = builder3;
            String str7 = str;
            networkRequest2 = networkRequest;
            str2 = str7;
            builder3 = builder;
        }
        builder3.b(str2, requestBody);
        NetworkHeaders networkHeaders2 = networkRequest2.c;
        builder4 = new Headers.Builder();
        while (r6.hasNext()) {
            str3 = (String) entry.getKey();
            while (r0.hasNext()) {
                str3.getClass();
                str6.getClass();
                _HeadersCommonKt.b(str3);
                _HeadersCommonKt.a(builder4, str3, str6);
            }
        }
        Headers headersA2 = builder4.a();
        builder2.getClass();
        builder2.c = headersA2.e();
        return new Request(builder2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(NetworkRequestBody networkRequestBody, ContinuationImpl continuationImpl) {
        UtilsKt$readByteString$1 utilsKt$readByteString$1;
        Buffer buffer;
        if (continuationImpl instanceof UtilsKt$readByteString$1) {
            utilsKt$readByteString$1 = (UtilsKt$readByteString$1) continuationImpl;
            int i = utilsKt$readByteString$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                utilsKt$readByteString$1.k = i - Integer.MIN_VALUE;
            } else {
                utilsKt$readByteString$1 = new UtilsKt$readByteString$1(continuationImpl);
            }
        } else {
            utilsKt$readByteString$1 = new UtilsKt$readByteString$1(continuationImpl);
        }
        Object obj = utilsKt$readByteString$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = utilsKt$readByteString$1.k;
        if (i2 == 0) {
            ResultKt.b(obj);
            Buffer buffer2 = new Buffer();
            utilsKt$readByteString$1.i = buffer2;
            utilsKt$readByteString$1.k = 1;
            networkRequestBody.v(buffer2);
            if (Unit.a == coroutineSingletons) {
                return coroutineSingletons;
            }
            buffer = buffer2;
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            buffer = utilsKt$readByteString$1.i;
            ResultKt.b(obj);
        }
        return buffer.I(buffer.g);
    }
}
