package io.ktor.client.plugins.cache;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.DateUtilsKt;
import io.ktor.http.HeaderValue;
import io.ktor.http.Headers;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyMap;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.io.Source;
import kotlinx.io.SourcesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class HttpCacheEntryKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(HttpResponse httpResponse, ContinuationImpl continuationImpl) {
        HttpCacheEntryKt$HttpCacheEntry$1 httpCacheEntryKt$HttpCacheEntry$1;
        if (continuationImpl instanceof HttpCacheEntryKt$HttpCacheEntry$1) {
            httpCacheEntryKt$HttpCacheEntry$1 = (HttpCacheEntryKt$HttpCacheEntry$1) continuationImpl;
            int i = httpCacheEntryKt$HttpCacheEntry$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                httpCacheEntryKt$HttpCacheEntry$1.k = i - Integer.MIN_VALUE;
            } else {
                httpCacheEntryKt$HttpCacheEntry$1 = new HttpCacheEntryKt$HttpCacheEntry$1(continuationImpl);
            }
        } else {
            httpCacheEntryKt$HttpCacheEntry$1 = new HttpCacheEntryKt$HttpCacheEntry$1(continuationImpl);
        }
        Object objY = httpCacheEntryKt$HttpCacheEntry$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = httpCacheEntryKt$HttpCacheEntry$1.k;
        if (i2 == 0) {
            ResultKt.b(objY);
            ByteReadChannel l = httpResponse.getL();
            httpCacheEntryKt$HttpCacheEntry$1.i = httpResponse;
            httpCacheEntryKt$HttpCacheEntry$1.k = 1;
            objY = ByteReadChannelOperationsKt.y(l, httpCacheEntryKt$HttpCacheEntry$1);
            if (objY == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            httpResponse = httpCacheEntryKt$HttpCacheEntry$1.i;
            ResultKt.b(objY);
        }
        return new HttpCacheEntry(b(httpResponse), c(httpResponse), httpResponse, SourcesKt.b((Source) objY));
    }

    public static GMTDate b(HttpResponse httpResponse) {
        Object next;
        String str;
        String str2;
        httpResponse.getClass();
        Iterator it = HttpMessagePropertiesKt.a(httpResponse).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!StringsKt.S(((HeaderValue) next).a, "max-age", false));
        HeaderValue headerValue = (HeaderValue) next;
        Long lE0 = (headerValue == null || (str = headerValue.a) == null || (str2 = (String) CollectionsKt.B(1, StringsKt.N(str, new String[]{"="}, 6))) == null) ? null : StringsKt.e0(str2);
        if (lE0 != null) {
            GMTDate j = httpResponse.getJ();
            long jLongValue = lE0.longValue() * 1000;
            j.getClass();
            return DateJvmKt.b(Long.valueOf(j.n + jLongValue));
        }
        String strC = httpResponse.getM().c("Expires");
        if (strC == null) {
            return DateJvmKt.b(null);
        }
        if (strC.equals("0") || StringsKt.B(strC)) {
            return DateJvmKt.b(null);
        }
        try {
            return DateUtilsKt.a(strC);
        } catch (Throwable unused) {
            return DateJvmKt.b(null);
        }
    }

    public static final Map c(HttpResponse httpResponse) {
        ArrayList arrayList;
        httpResponse.getClass();
        List listB = httpResponse.getM().b("Vary");
        if (listB != null) {
            arrayList = new ArrayList();
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                List listN = StringsKt.N((String) it.next(), new String[]{","}, 6);
                ArrayList arrayList2 = new ArrayList(CollectionsKt.o(listN, 10));
                Iterator it2 = listN.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(StringsKt.f0((String) it2.next()).toString());
                }
                CollectionsKt.i(arrayList, arrayList2);
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null) {
            return EmptyMap.f;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Headers m = httpResponse.getF().d().getM();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str = (String) obj;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            List listB2 = m.b(str);
            linkedHashMap.put(lowerCase, listB2 != null ? CollectionsKt.D(listB2, ",", null, null, null, 62) : "");
        }
        return linkedHashMap;
    }
}
