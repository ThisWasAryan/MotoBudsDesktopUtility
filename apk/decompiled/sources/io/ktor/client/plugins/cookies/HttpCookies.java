package io.ktor.client.plugins.cookies;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.l;
import io.ktor.client.HttpClient;
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.client.request.HttpSendPipeline;
import io.ktor.client.statement.HttpReceivePipeline;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.http.Cookie;
import io.ktor.http.CookieEncoding;
import io.ktor.http.CookieKt;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.KtorDsl;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeReference;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/client/plugins/cookies/HttpCookies;", "Ljava/io/Closeable;", "Lio/ktor/utils/io/core/Closeable;", "Config", "Companion", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class HttpCookies implements Closeable {
    public static final Companion i = new Companion();
    public static final AttributeKey j;
    public final CookiesStorage f;
    public final List g;
    public final Job h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"Lio/ktor/client/plugins/cookies/HttpCookies$Companion;", "Lio/ktor/client/plugins/HttpClientPlugin;", "Lio/ktor/client/plugins/cookies/HttpCookies$Config;", "Lio/ktor/client/plugins/cookies/HttpCookies;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion implements HttpClientPlugin<Config, HttpCookies> {
        @Override // io.ktor.client.plugins.HttpClientPlugin
        public final void a(Object obj, HttpClient httpClient) {
            HttpCookies httpCookies = (HttpCookies) obj;
            httpCookies.getClass();
            httpClient.getClass();
            httpClient.i.g(HttpRequestPipeline.h, new HttpCookies$Companion$install$1(httpCookies, null));
            httpClient.k.g(HttpSendPipeline.h, new HttpCookies$Companion$install$2(httpCookies, null));
            httpClient.l.g(HttpReceivePipeline.h, new HttpCookies$Companion$install$3(httpCookies, null));
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public final Object b(Function1 function1) {
            Config config = new Config();
            function1.i(config);
            return new HttpCookies(config.b, config.a);
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        /* JADX INFO: renamed from: getKey */
        public final AttributeKey getC() {
            return HttpCookies.j;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @KtorDsl
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/cookies/HttpCookies$Config;", "", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Config {
        public final ArrayList a = new ArrayList();
        public final AcceptAllCookiesStorage b = new AcceptAllCookiesStorage();
    }

    static {
        TypeReference typeReferenceB;
        ClassReference classReferenceA = Reflection.a(HttpCookies.class);
        try {
            typeReferenceB = Reflection.b(HttpCookies.class);
        } catch (Throwable unused) {
            typeReferenceB = null;
        }
        j = new AttributeKey("HttpCookies", new TypeInfo(classReferenceA, typeReferenceB));
    }

    public HttpCookies(CookiesStorage cookiesStorage, List list) {
        cookiesStorage.getClass();
        list.getClass();
        this.f = cookiesStorage;
        this.g = list;
        this.h = BuildersKt.c(GlobalScope.f, Dispatchers.b, null, new HttpCookies$initializer$1(this, null), 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object a(HttpRequestBuilder httpRequestBuilder, ContinuationImpl continuationImpl) {
        HttpCookies$captureHeaderCookies$1 httpCookies$captureHeaderCookies$1;
        int i2;
        Iterator it;
        Url url;
        int i3;
        if (continuationImpl instanceof HttpCookies$captureHeaderCookies$1) {
            httpCookies$captureHeaderCookies$1 = (HttpCookies$captureHeaderCookies$1) continuationImpl;
            int i4 = httpCookies$captureHeaderCookies$1.o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                httpCookies$captureHeaderCookies$1.o = i4 - Integer.MIN_VALUE;
            } else {
                httpCookies$captureHeaderCookies$1 = new HttpCookies$captureHeaderCookies$1(this, continuationImpl);
            }
        } else {
            httpCookies$captureHeaderCookies$1 = new HttpCookies$captureHeaderCookies$1(this, continuationImpl);
        }
        Object obj = httpCookies$captureHeaderCookies$1.m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i5 = httpCookies$captureHeaderCookies$1.o;
        ArrayList arrayList = null;
        if (i5 == 0) {
            ResultKt.b(obj);
            URLBuilder uRLBuilder = httpRequestBuilder.a;
            uRLBuilder.getClass();
            URLBuilder uRLBuilder2 = new URLBuilder();
            URLUtilsKt.c(uRLBuilder2, uRLBuilder);
            Url urlB = uRLBuilder2.b();
            String strH = httpRequestBuilder.c.h("Cookie");
            if (strH != null) {
                Logger logger = HttpCookiesKt.a;
                StringBuilder sbS = l.s("Saving cookie ", strH, " for ");
                sbS.append(httpRequestBuilder.a);
                logger.j(sbS.toString());
                Map mapC = CookieKt.c(strH, true);
                arrayList = new ArrayList(mapC.size());
                for (Map.Entry entry : mapC.entrySet()) {
                    arrayList.add(new Cookie((String) entry.getKey(), (String) entry.getValue(), CookieEncoding.f, null, null, null, null, false, false, EmptyMap.f));
                }
            }
            if (arrayList != null) {
                i2 = 0;
                it = arrayList.iterator();
                url = urlB;
                i3 = 0;
            }
            return Unit.a;
        }
        if (i5 != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i3 = httpCookies$captureHeaderCookies$1.l;
        i2 = httpCookies$captureHeaderCookies$1.k;
        it = httpCookies$captureHeaderCookies$1.j;
        url = httpCookies$captureHeaderCookies$1.i;
        ResultKt.b(obj);
        while (it.hasNext()) {
            Cookie cookie = (Cookie) it.next();
            httpCookies$captureHeaderCookies$1.i = url;
            httpCookies$captureHeaderCookies$1.j = it;
            httpCookies$captureHeaderCookies$1.k = i2;
            httpCookies$captureHeaderCookies$1.l = i3;
            httpCookies$captureHeaderCookies$1.o = 1;
            if (this.f.Z(url, cookie, httpCookies$captureHeaderCookies$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Url url, ContinuationImpl continuationImpl) {
        HttpCookies$get$1 httpCookies$get$1;
        if (continuationImpl instanceof HttpCookies$get$1) {
            httpCookies$get$1 = (HttpCookies$get$1) continuationImpl;
            int i2 = httpCookies$get$1.l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpCookies$get$1.l = i2 - Integer.MIN_VALUE;
            } else {
                httpCookies$get$1 = new HttpCookies$get$1(this, continuationImpl);
            }
        } else {
            httpCookies$get$1 = new HttpCookies$get$1(this, continuationImpl);
        }
        Object obj = httpCookies$get$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = httpCookies$get$1.l;
        if (i3 == 0) {
            ResultKt.b(obj);
            httpCookies$get$1.i = url;
            httpCookies$get$1.l = 1;
            if (((JobSupport) this.h).M(httpCookies$get$1) != coroutineSingletons) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                ResultKt.b(obj);
                return obj;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        url = httpCookies$get$1.i;
        ResultKt.b(obj);
        httpCookies$get$1.i = null;
        httpCookies$get$1.l = 2;
        Object objC = this.f.C(url, httpCookies$get$1);
        return objC == coroutineSingletons ? coroutineSingletons : objC;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f.close();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v5, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Iterable] */
    public final Object d(HttpResponse httpResponse, ContinuationImpl continuationImpl) {
        HttpCookies$saveCookiesFrom$1 httpCookies$saveCookiesFrom$1;
        ?? arrayList;
        Url url;
        Iterator it;
        int i2;
        List listG;
        int i3;
        if (continuationImpl instanceof HttpCookies$saveCookiesFrom$1) {
            httpCookies$saveCookiesFrom$1 = (HttpCookies$saveCookiesFrom$1) continuationImpl;
            int i4 = httpCookies$saveCookiesFrom$1.n;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                httpCookies$saveCookiesFrom$1.n = i4 - Integer.MIN_VALUE;
            } else {
                httpCookies$saveCookiesFrom$1 = new HttpCookies$saveCookiesFrom$1(this, continuationImpl);
            }
        } else {
            httpCookies$saveCookiesFrom$1 = new HttpCookies$saveCookiesFrom$1(this, continuationImpl);
        }
        Object obj = httpCookies$saveCookiesFrom$1.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i5 = httpCookies$saveCookiesFrom$1.n;
        if (i5 == 0) {
            ResultKt.b(obj);
            Url g = HttpResponseKt.b(httpResponse).getG();
            List<String> listB = httpResponse.getJ().b("Set-Cookie");
            if (listB != null) {
                for (String str : listB) {
                    Logger logger = HttpCookiesKt.a;
                    StringBuilder sbS = l.s("Received cookie ", str, " in response for ");
                    sbS.append(httpResponse.getF().d().getG());
                    logger.j(sbS.toString());
                }
            }
            List<String> listB2 = httpResponse.getJ().b("Set-Cookie");
            int i6 = 0;
            if (listB2 != null) {
                ArrayList arrayList2 = new ArrayList();
                for (String str2 : listB2) {
                    str2.getClass();
                    char c = ',';
                    int iY = StringsKt.y(str2, ',', i6, 6);
                    if (iY == -1) {
                        listG = CollectionsKt.G(str2);
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        int iY2 = StringsKt.y(str2, '=', iY, 4);
                        int iY3 = StringsKt.y(str2, ';', iY, 4);
                        int i7 = 0;
                        while (true) {
                            if (i7 >= str2.length() || iY <= 0) {
                                if (i7 >= str2.length()) {
                                    break;
                                }
                                arrayList3.add(str2.substring(i7));
                                break;
                            }
                            if (iY2 < iY) {
                                iY2 = StringsKt.y(str2, '=', iY, 4);
                            }
                            int iY4 = StringsKt.y(str2, c, iY + 1, 4);
                            while (true) {
                                i3 = iY;
                                iY = iY4;
                                if (iY < 0 || iY >= iY2) {
                                    break;
                                }
                                iY4 = StringsKt.y(str2, c, iY + 1, 4);
                            }
                            if (iY3 < i3) {
                                iY3 = StringsKt.y(str2, ';', i3, 4);
                            }
                            if (iY2 < 0) {
                                arrayList3.add(str2.substring(i7));
                                break;
                            }
                            if (iY3 == -1 || iY3 > iY2) {
                                arrayList3.add(str2.substring(i7, i3));
                                i7 = i3 + 1;
                            }
                            c = ',';
                        }
                        listG = arrayList3;
                    }
                    CollectionsKt.i(arrayList2, listG);
                    i6 = 0;
                }
                arrayList = new ArrayList(CollectionsKt.o(arrayList2, 10));
                int size = arrayList2.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj2 = arrayList2.get(i8);
                    i8++;
                    arrayList.add(CookieKt.d((String) obj2));
                }
            } else {
                arrayList = EmptyList.f;
            }
            url = g;
            it = arrayList.iterator();
            i2 = 0;
        } else {
            if (i5 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = httpCookies$saveCookiesFrom$1.k;
            it = httpCookies$saveCookiesFrom$1.j;
            url = httpCookies$saveCookiesFrom$1.i;
            ResultKt.b(obj);
        }
        while (it.hasNext()) {
            Cookie cookie = (Cookie) it.next();
            httpCookies$saveCookiesFrom$1.i = url;
            httpCookies$saveCookiesFrom$1.j = it;
            httpCookies$saveCookiesFrom$1.k = i2;
            httpCookies$saveCookiesFrom$1.n = 1;
            if (this.f.Z(url, cookie, httpCookies$saveCookiesFrom$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(HttpRequestBuilder httpRequestBuilder, ContinuationImpl continuationImpl) {
        HttpCookies$sendCookiesWith$1 httpCookies$sendCookiesWith$1;
        if (continuationImpl instanceof HttpCookies$sendCookiesWith$1) {
            httpCookies$sendCookiesWith$1 = (HttpCookies$sendCookiesWith$1) continuationImpl;
            int i2 = httpCookies$sendCookiesWith$1.l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpCookies$sendCookiesWith$1.l = i2 - Integer.MIN_VALUE;
            } else {
                httpCookies$sendCookiesWith$1 = new HttpCookies$sendCookiesWith$1(this, continuationImpl);
            }
        } else {
            httpCookies$sendCookiesWith$1 = new HttpCookies$sendCookiesWith$1(this, continuationImpl);
        }
        Object objC = httpCookies$sendCookiesWith$1.j;
        Object obj = CoroutineSingletons.f;
        int i3 = httpCookies$sendCookiesWith$1.l;
        if (i3 == 0) {
            ResultKt.b(objC);
            URLBuilder uRLBuilder = httpRequestBuilder.a;
            uRLBuilder.getClass();
            URLBuilder uRLBuilder2 = new URLBuilder();
            URLUtilsKt.c(uRLBuilder2, uRLBuilder);
            Url urlB = uRLBuilder2.b();
            httpCookies$sendCookiesWith$1.i = httpRequestBuilder;
            httpCookies$sendCookiesWith$1.l = 1;
            objC = c(urlB, httpCookies$sendCookiesWith$1);
            if (objC == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            httpRequestBuilder = httpCookies$sendCookiesWith$1.i;
            ResultKt.b(objC);
        }
        List list = (List) objC;
        if (list.isEmpty()) {
            HeadersBuilder headersBuilder = httpRequestBuilder.c;
            headersBuilder.getClass();
            headersBuilder.a.remove("Cookie");
        } else {
            Logger logger = HttpCookiesKt.a;
            String strD = CollectionsKt.D(list, "; ", null, null, HttpCookiesKt$renderClientCookies$1.n, 30);
            httpRequestBuilder.c.i("Cookie", strD);
            Logger logger2 = HttpCookiesKt.a;
            StringBuilder sbS = l.s("Sending cookie ", strD, " for ");
            sbS.append(httpRequestBuilder.a);
            logger2.j(sbS.toString());
        }
        return Unit.a;
    }
}
