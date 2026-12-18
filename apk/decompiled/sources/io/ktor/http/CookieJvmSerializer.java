package io.ktor.http;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.io.JvmSerializer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lio/ktor/http/CookieJvmSerializer;", "Lio/ktor/utils/io/JvmSerializer;", "Lio/ktor/http/Cookie;", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class CookieJvmSerializer implements JvmSerializer<Cookie> {
    @Override // io.ktor.utils.io.JvmSerializer
    public final byte[] E0(Object obj) {
        String string;
        Cookie cookie = (Cookie) obj;
        cookie.getClass();
        Set set = CookieKt.a;
        String str = cookie.f;
        String str2 = cookie.g;
        CookieEncoding cookieEncoding = cookie.h;
        Integer num = cookie.i;
        GMTDate gMTDate = cookie.j;
        String str3 = cookie.k;
        String str4 = cookie.l;
        boolean z = cookie.m;
        boolean z2 = cookie.n;
        Map map = cookie.o;
        str.getClass();
        str2.getClass();
        cookieEncoding.getClass();
        map.getClass();
        CookieKt.a(str);
        String str5 = str + '=' + CookieKt.b(str2.toString(), cookieEncoding);
        String str6 = num != null ? "Max-Age=" + num : "";
        if (gMTDate != null) {
            List list = DateUtilsKt.a;
            StringBuilder sb = new StringBuilder();
            sb.append(gMTDate.i.f.concat(", "));
            sb.append(StringsKt.F(2, String.valueOf(gMTDate.j)) + ' ');
            sb.append(gMTDate.l.f.concat(" "));
            sb.append(StringsKt.F(4, String.valueOf(gMTDate.m)));
            sb.append(" " + StringsKt.F(2, String.valueOf(gMTDate.h)) + ':' + StringsKt.F(2, String.valueOf(gMTDate.g)) + ':' + StringsKt.F(2, String.valueOf(gMTDate.f)) + ' ');
            sb.append("GMT");
            string = sb.toString();
        } else {
            string = null;
        }
        String str7 = string != null ? "Expires=" + ((Object) string) : "";
        CookieEncoding cookieEncoding2 = CookieEncoding.f;
        List listH = CollectionsKt.H(str5, str6, str7, str3 != null ? "Domain=".concat(CookieKt.b(str3.toString(), cookieEncoding2)) : "", str4 != null ? "Path=".concat(CookieKt.b(str4.toString(), cookieEncoding2)) : "", z ? "Secure" : "", z2 ? "HttpOnly" : "");
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str8 = (String) entry.getKey();
            CookieKt.a(str8);
            String str9 = (String) entry.getValue();
            arrayList.add(str9 == null ? str8 : str8 + '=' + CookieKt.b(str9.toString(), CookieEncoding.f));
        }
        ArrayList arrayListP = CollectionsKt.P(listH, arrayList);
        String strName = cookieEncoding.name();
        ArrayList arrayListO = CollectionsKt.O(strName == null ? "$x-enc" : "$x-enc=".concat(CookieKt.b(strName.toString(), CookieEncoding.f)), arrayListP);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayListO.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayListO.get(i);
            i++;
            if (((String) obj2).length() > 0) {
                arrayList2.add(obj2);
            }
        }
        return StringsKt.s(CollectionsKt.D(arrayList2, "; ", null, null, null, 62));
    }

    @Override // io.ktor.utils.io.JvmSerializer
    public final Object f1(byte[] bArr) {
        return CookieKt.d(StringsKt.p(bArr));
    }
}
