package okhttp3.internal.cache;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import okhttp3.CacheControl;
import okhttp3.EventListener;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.UnreadableResponseBodyKt;
import okhttp3.internal._HeadersCommonKt;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.http.RealInterceptorChain;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lokhttp3/internal/cache/CacheInterceptor;", "Lokhttp3/Interceptor;", "Companion", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class CacheInterceptor implements Interceptor {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/cache/CacheInterceptor$Companion;", "", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static boolean a(String str) {
            return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:179:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    /* JADX WARN: Code duplicated, block: B:181:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x008a A[EDGE_INSN: B:182:0x008a->B:24:0x008a BREAK  A[LOOP:2: B:18:0x0068->B:22:0x007b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x006a  */
    /* JADX WARN: Code duplicated, block: B:22:0x007b A[LOOP:2: B:18:0x0068->B:22:0x007b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x0119  */
    /* JADX WARN: Code duplicated, block: B:56:0x0125  */
    /* JADX WARN: Code duplicated, block: B:58:0x012d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0135  */
    /* JADX WARN: Code duplicated, block: B:61:0x0138  */
    /* JADX WARN: Code duplicated, block: B:63:0x0140  */
    /* JADX WARN: Code duplicated, block: B:64:0x0146  */
    /* JADX WARN: Code duplicated, block: B:66:0x014f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0154  */
    /* JADX WARN: Code duplicated, block: B:69:0x015c  */
    /* JADX WARN: Code duplicated, block: B:70:0x015f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0167  */
    /* JADX WARN: Code duplicated, block: B:73:0x016a  */
    /* JADX WARN: Code duplicated, block: B:75:0x0172  */
    /* JADX WARN: Code duplicated, block: B:76:0x0175  */
    /* JADX WARN: Code duplicated, block: B:78:0x017d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0185  */
    /* JADX WARN: Code duplicated, block: B:81:0x018d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0193  */
    /* JADX WARN: Code duplicated, block: B:84:0x019c  */
    /* JADX WARN: Code duplicated, block: B:85:0x019f  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:90:0x01b3  */
    @Override // okhttp3.Interceptor
    public final Response a(RealInterceptorChain realInterceptorChain) {
        CacheStrategy cacheStrategy;
        Response response;
        Headers headers;
        int i;
        int length;
        int length2;
        CacheStrategy cacheStrategy2;
        Headers headers2;
        String string;
        String string2;
        RealCall realCall = realInterceptorChain.a;
        System.currentTimeMillis();
        Request request = realInterceptorChain.e;
        request.getClass();
        CacheStrategy cacheStrategy3 = new CacheStrategy(request, null);
        CacheControl cacheControl = request.f;
        if (cacheControl == null) {
            int i2 = CacheControl.n;
            Headers headers3 = request.c;
            headers3.getClass();
            int size = headers3.size();
            String str = null;
            int i3 = 0;
            boolean z = true;
            boolean z2 = false;
            boolean z3 = false;
            int iO = -1;
            int iO2 = -1;
            boolean z4 = false;
            boolean z5 = false;
            boolean z6 = false;
            int iO3 = -1;
            int iO4 = -1;
            boolean z7 = false;
            boolean z8 = false;
            boolean z9 = false;
            while (i3 < size) {
                String strC = headers3.c(i3);
                String strG = headers3.g(i3);
                if (strC.equalsIgnoreCase("Cache-Control")) {
                    if (str == null) {
                        str = strG;
                    }
                    i = 0;
                    while (i < strG.length()) {
                        length = strG.length();
                        length2 = i;
                        while (true) {
                            if (length2 < length) {
                                cacheStrategy2 = cacheStrategy3;
                                headers2 = headers3;
                                length2 = strG.length();
                                break;
                            }
                            cacheStrategy2 = cacheStrategy3;
                            headers2 = headers3;
                            if (StringsKt.n("=,;", strG.charAt(length2))) {
                                break;
                            }
                            length2++;
                            cacheStrategy3 = cacheStrategy2;
                            headers3 = headers2;
                        }
                        string = StringsKt.f0(strG.substring(i, length2)).toString();
                        if (length2 != strG.length() || strG.charAt(length2) == ',' || strG.charAt(length2) == ';') {
                            i = length2 + 1;
                            string2 = null;
                        } else {
                            int length3 = length2 + 1;
                            byte[] bArr = _UtilCommonKt.a;
                            int length4 = strG.length();
                            while (true) {
                                if (length3 >= length4) {
                                    length3 = strG.length();
                                    break;
                                }
                                char cCharAt = strG.charAt(length3);
                                if (cCharAt != ' ' && cCharAt != '\t') {
                                    break;
                                }
                                length3++;
                            }
                            if (length3 >= strG.length() || strG.charAt(length3) != '\"') {
                                int length5 = strG.length();
                                int length6 = length3;
                                while (true) {
                                    if (length6 >= length5) {
                                        length6 = strG.length();
                                        break;
                                    }
                                    int i4 = length5;
                                    if (StringsKt.n(",;", strG.charAt(length6))) {
                                        break;
                                    }
                                    length6++;
                                    length5 = i4;
                                }
                                int i5 = length6;
                                string2 = StringsKt.f0(strG.substring(length3, length6)).toString();
                                i = i5;
                            } else {
                                int i6 = length3 + 1;
                                int iY = StringsKt.y(strG, '\"', i6, 4);
                                string2 = strG.substring(i6, iY);
                                i = iY + 1;
                            }
                        }
                        if ("no-cache".equalsIgnoreCase(string)) {
                            z2 = true;
                        } else if ("no-store".equalsIgnoreCase(string)) {
                            z3 = true;
                        } else if ("max-age".equalsIgnoreCase(string)) {
                            iO = _UtilCommonKt.o(-1, string2);
                        } else if ("s-maxage".equalsIgnoreCase(string)) {
                            iO2 = _UtilCommonKt.o(-1, string2);
                        } else if ("private".equalsIgnoreCase(string)) {
                            z4 = true;
                        } else if ("public".equalsIgnoreCase(string)) {
                            z5 = true;
                        } else if ("must-revalidate".equalsIgnoreCase(string)) {
                            z6 = true;
                        } else if ("max-stale".equalsIgnoreCase(string)) {
                            iO3 = _UtilCommonKt.o(Integer.MAX_VALUE, string2);
                        } else if ("min-fresh".equalsIgnoreCase(string)) {
                            iO4 = _UtilCommonKt.o(-1, string2);
                        } else if ("only-if-cached".equalsIgnoreCase(string)) {
                            z7 = true;
                        } else if ("no-transform".equalsIgnoreCase(string)) {
                            z8 = true;
                        } else if ("immutable".equalsIgnoreCase(string)) {
                            z9 = true;
                        }
                        cacheStrategy3 = cacheStrategy2;
                        headers3 = headers2;
                    }
                    i3++;
                    cacheStrategy3 = cacheStrategy3;
                    headers3 = headers3;
                } else {
                    if (strC.equalsIgnoreCase("Pragma")) {
                    }
                    i3++;
                    cacheStrategy3 = cacheStrategy3;
                    headers3 = headers3;
                }
                z = false;
                i = 0;
                while (i < strG.length()) {
                    length = strG.length();
                    length2 = i;
                    while (true) {
                        if (length2 < length) {
                            cacheStrategy2 = cacheStrategy3;
                            headers2 = headers3;
                            length2 = strG.length();
                            break;
                        }
                        cacheStrategy2 = cacheStrategy3;
                        headers2 = headers3;
                        if (StringsKt.n("=,;", strG.charAt(length2))) {
                            break;
                            break;
                        }
                        length2++;
                        cacheStrategy3 = cacheStrategy2;
                        headers3 = headers2;
                    }
                    string = StringsKt.f0(strG.substring(i, length2)).toString();
                    if (length2 != strG.length()) {
                        i = length2 + 1;
                        string2 = null;
                    } else {
                        i = length2 + 1;
                        string2 = null;
                    }
                    if ("no-cache".equalsIgnoreCase(string)) {
                        z2 = true;
                    } else if ("no-store".equalsIgnoreCase(string)) {
                        z3 = true;
                    } else if ("max-age".equalsIgnoreCase(string)) {
                        iO = _UtilCommonKt.o(-1, string2);
                    } else if ("s-maxage".equalsIgnoreCase(string)) {
                        iO2 = _UtilCommonKt.o(-1, string2);
                    } else if ("private".equalsIgnoreCase(string)) {
                        z4 = true;
                    } else if ("public".equalsIgnoreCase(string)) {
                        z5 = true;
                    } else if ("must-revalidate".equalsIgnoreCase(string)) {
                        z6 = true;
                    } else if ("max-stale".equalsIgnoreCase(string)) {
                        iO3 = _UtilCommonKt.o(Integer.MAX_VALUE, string2);
                    } else if ("min-fresh".equalsIgnoreCase(string)) {
                        iO4 = _UtilCommonKt.o(-1, string2);
                    } else if ("only-if-cached".equalsIgnoreCase(string)) {
                        z7 = true;
                    } else if ("no-transform".equalsIgnoreCase(string)) {
                        z8 = true;
                    } else if ("immutable".equalsIgnoreCase(string)) {
                        z9 = true;
                    }
                    cacheStrategy3 = cacheStrategy2;
                    headers3 = headers2;
                }
                i3++;
                cacheStrategy3 = cacheStrategy3;
                headers3 = headers3;
            }
            cacheStrategy = cacheStrategy3;
            CacheControl cacheControl2 = new CacheControl(z2, z3, iO, iO2, z4, z5, z6, iO3, iO4, z7, z8, z9, !z ? null : str);
            request.f = cacheControl2;
            cacheControl = cacheControl2;
        } else {
            cacheStrategy = cacheStrategy3;
        }
        CacheStrategy cacheStrategy4 = cacheControl.j ? new CacheStrategy(null, null) : cacheStrategy;
        EventListener eventListener = realCall.j;
        if (eventListener == null) {
            eventListener = EventListener.a;
        }
        Request request2 = cacheStrategy4.a;
        Response response2 = cacheStrategy4.b;
        if (request2 == null && response2 == null) {
            Response.Builder builder = new Response.Builder();
            Request request3 = realInterceptorChain.e;
            request3.getClass();
            builder.a = request3;
            builder.b = Protocol.HTTP_1_1;
            builder.c = 504;
            builder.d = "Unsatisfiable Request (only-if-cached)";
            builder.l = -1L;
            builder.m = System.currentTimeMillis();
            Response responseA = builder.a();
            eventListener.D(realCall, responseA);
            return responseA;
        }
        if (request2 == null) {
            response2.getClass();
            Response.Builder builderA = response2.a();
            Response responseA2 = UnreadableResponseBodyKt.a(response2);
            Response.Builder.b("cacheResponse", responseA2);
            builderA.j = responseA2;
            Response responseA3 = builderA.a();
            eventListener.b(realCall, responseA3);
            return responseA3;
        }
        if (response2 != null) {
            eventListener.a(realCall, response2);
        }
        Response responseB = realInterceptorChain.b(request2);
        if (response2 == null) {
            response = null;
        } else {
            if (responseB.i == 304) {
                Response.Builder builderA2 = response2.a();
                Headers headers4 = response2.k;
                Headers headers5 = responseB.k;
                Headers.Builder builder2 = new Headers.Builder();
                int size2 = headers4.size();
                int i7 = 0;
                while (i7 < size2) {
                    String strC2 = headers4.c(i7);
                    String strG2 = headers4.g(i7);
                    if ("Warning".equalsIgnoreCase(strC2)) {
                        headers = headers4;
                        if (StringsKt.S(strG2, "1", false)) {
                        }
                        i7++;
                        headers4 = headers;
                    } else {
                        headers = headers4;
                    }
                    if ("Content-Length".equalsIgnoreCase(strC2) || "Content-Encoding".equalsIgnoreCase(strC2) || "Content-Type".equalsIgnoreCase(strC2) || !Companion.a(strC2) || headers5.b(strC2) == null) {
                        _HeadersCommonKt.a(builder2, strC2, strG2);
                    }
                    i7++;
                    headers4 = headers;
                }
                int size3 = headers5.size();
                for (int i8 = 0; i8 < size3; i8++) {
                    String strC3 = headers5.c(i8);
                    if (!"Content-Length".equalsIgnoreCase(strC3) && !"Content-Encoding".equalsIgnoreCase(strC3) && !"Content-Type".equalsIgnoreCase(strC3) && Companion.a(strC3)) {
                        _HeadersCommonKt.a(builder2, strC3, headers5.g(i8));
                    }
                }
                builderA2.f = builder2.a().e();
                builderA2.l = responseB.q;
                builderA2.m = responseB.r;
                Response responseA4 = UnreadableResponseBodyKt.a(response2);
                Response.Builder.b("cacheResponse", responseA4);
                builderA2.j = responseA4;
                Response responseA5 = UnreadableResponseBodyKt.a(responseB);
                Response.Builder.b("networkResponse", responseA5);
                builderA2.i = responseA5;
                builderA2.a();
                responseB.l.close();
                throw null;
            }
            response = null;
            _UtilCommonKt.b(response2.l);
        }
        Response.Builder builderA3 = responseB.a();
        Response responseA6 = response2 != null ? UnreadableResponseBodyKt.a(response2) : response;
        Response.Builder.b("cacheResponse", responseA6);
        builderA3.j = responseA6;
        Response responseA7 = UnreadableResponseBodyKt.a(responseB);
        Response.Builder.b("networkResponse", responseA7);
        builderA3.i = responseA7;
        return builderA3.a();
    }
}
