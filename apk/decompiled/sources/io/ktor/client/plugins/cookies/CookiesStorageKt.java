package io.ktor.client.plugins.cookies;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.http.Cookie;
import io.ktor.http.IpParserKt;
import io.ktor.http.URLProtocolKt;
import io.ktor.http.Url;
import io.ktor.http.parsing.regex.RegexParser;
import io.ktor.util.TextKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class CookiesStorageKt {
    /* JADX WARN: Code duplicated, block: B:29:0x0084  */
    public static final boolean a(Cookie cookie, Url url) {
        CharSequence charSequenceSubSequence;
        String strConcat = cookie.l;
        url.getClass();
        String str = cookie.k;
        if (str != null) {
            String strA = TextKt.a(str);
            char[] cArr = {'.'};
            int length = strA.length();
            int i = 0;
            while (true) {
                if (i >= length) {
                    charSequenceSubSequence = "";
                    break;
                }
                if (!ArraysKt.e(cArr, strA.charAt(i))) {
                    charSequenceSubSequence = strA.subSequence(i, strA.length());
                    break;
                }
                i++;
            }
            String string = charSequenceSubSequence.toString();
            if (string != null) {
                if (strConcat == null) {
                    j.m("Path field should have the default value");
                    return false;
                }
                if (!StringsKt.u(strConcat, '/')) {
                    strConcat = strConcat.concat("/");
                }
                String strA2 = TextKt.a(url.f);
                String strConcat2 = (String) url.p.getValue();
                if (!StringsKt.u(strConcat2, '/')) {
                    strConcat2 = strConcat2.concat("/");
                }
                if (strA2.equals(string)) {
                    return !strConcat.equals("/") ? true : true;
                }
                RegexParser regexParser = IpParserKt.a;
                regexParser.getClass();
                if (!regexParser.a.f(strA2) && StringsKt.t(strA2, ".".concat(string), false)) {
                    if ((!strConcat.equals("/") || strConcat2.equals(strConcat) || StringsKt.S(strConcat2, strConcat, false)) && (!cookie.m || URLProtocolKt.a(url.o))) {
                    }
                }
                return false;
            }
        }
        j.m("Domain field should have the default value");
        return false;
    }
}
