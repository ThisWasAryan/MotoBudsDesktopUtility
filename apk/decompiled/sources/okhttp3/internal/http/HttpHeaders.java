package okhttp3.internal.http;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.Challenge;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Response;
import okhttp3.internal._HostnamesCommonKt;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import okio.Buffer;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"okhttp"}, k = 2, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@JvmName
public final class HttpHeaders {
    public static final ByteString a;
    public static final ByteString b;

    static {
        ByteString byteString = ByteString.i;
        a = ByteString.Companion.b("\"\\");
        b = ByteString.Companion.b("\t ,=");
    }

    public static final boolean a(Response response) {
        if (Intrinsics.a(response.f.b, "HEAD")) {
            return false;
        }
        int i = response.i;
        if (((i < 100 || i >= 200) && i != 204 && i != 304) || _UtilJvmKt.e(response) != -1) {
            return true;
        }
        String strB = response.k.b("Transfer-Encoding");
        if (strB == null) {
            strB = null;
        }
        return "chunked".equalsIgnoreCase(strB);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:76:0x0104 A[EDGE_INSN: B:76:0x0104->B:64:0x0104 BREAK  A[LOOP:2: B:22:0x006f->B:63:0x0101], SYNTHETIC] */
    public static final void b(Buffer buffer, ArrayList arrayList) throws EOFException {
        String strC;
        while (true) {
            String strC2 = null;
            while (true) {
                if (strC2 == null) {
                    e(buffer);
                    strC2 = c(buffer);
                    if (strC2 == null) {
                        return;
                    }
                }
                boolean zE = e(buffer);
                String strC3 = c(buffer);
                if (strC3 == null) {
                    if (buffer.o()) {
                        arrayList.add(new Challenge(strC2, EmptyMap.f));
                        return;
                    }
                    return;
                }
                int iN = _UtilCommonKt.n(buffer);
                boolean zE2 = e(buffer);
                if (zE || !(zE2 || buffer.o())) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int iN2 = _UtilCommonKt.n(buffer) + iN;
                    while (true) {
                        if (strC3 != null) {
                            if (iN2 != 0) {
                                break;
                                break;
                            }
                            if (iN2 <= 1) {
                                return;
                            }
                            if (buffer.o()) {
                                strC = c(buffer);
                            } else {
                                strC = c(buffer);
                            }
                            if (strC != null) {
                                return;
                            }
                            if (e(buffer)) {
                            }
                            strC3 = null;
                        } else {
                            strC3 = c(buffer);
                            if (!e(buffer)) {
                                iN2 = _UtilCommonKt.n(buffer);
                                if (iN2 != 0) {
                                    break;
                                }
                                if (iN2 <= 1 || e(buffer)) {
                                    return;
                                }
                                if (buffer.o() || buffer.f(0L) != 34) {
                                    strC = c(buffer);
                                } else {
                                    if (buffer.readByte() != 34) {
                                        j.x("Failed requirement.");
                                        return;
                                    }
                                    Buffer buffer2 = new Buffer();
                                    while (true) {
                                        long jK = buffer.k(a);
                                        if (jK != -1) {
                                            if (buffer.f(jK) == 34) {
                                                buffer2.X0(buffer, jK);
                                                buffer.readByte();
                                                strC = buffer2.R();
                                                break;
                                            } else if (buffer.g != jK + 1) {
                                                buffer2.X0(buffer, jK);
                                                buffer.readByte();
                                                buffer2.X0(buffer, 1L);
                                            }
                                        }
                                        strC = null;
                                        break;
                                    }
                                }
                                if (strC != null || ((String) linkedHashMap.put(strC3, strC)) != null) {
                                    return;
                                }
                                if (e(buffer) && !buffer.o()) {
                                    return;
                                } else {
                                    strC3 = null;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                    arrayList.add(new Challenge(strC2, linkedHashMap));
                    strC2 = strC3;
                } else {
                    StringBuilder sbO = e3.o(strC3);
                    sbO.append(StringsKt.L(iN, "="));
                    Map mapSingletonMap = Collections.singletonMap(null, sbO.toString());
                    mapSingletonMap.getClass();
                    arrayList.add(new Challenge(strC2, mapSingletonMap));
                }
            }
        }
    }

    public static final String c(Buffer buffer) {
        long jK = buffer.k(b);
        if (jK == -1) {
            jK = buffer.g;
        }
        if (jK != 0) {
            return buffer.O(jK, Charsets.a);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01db  */
    /* JADX WARN: Code duplicated, block: B:18:0x0074  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void d(CookieJar cookieJar, HttpUrl httpUrl, Headers headers) {
        List listUnmodifiableList;
        int i;
        Cookie cookie;
        long j;
        Cookie cookie2;
        String strSubstring;
        cookieJar.getClass();
        httpUrl.getClass();
        headers.getClass();
        if (cookieJar == CookieJar.a) {
            return;
        }
        Pattern pattern = Cookie.k;
        List listH = headers.h("Set-Cookie");
        int size = listH.size();
        int i2 = 0;
        int i3 = 0;
        ArrayList arrayList = null;
        while (i3 < size) {
            String str = (String) listH.get(i3);
            str.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            char c = ';';
            int iE = _UtilCommonKt.e(str, ';', i2, i2, 6);
            char c2 = '=';
            int iE2 = _UtilCommonKt.e(str, '=', i2, iE, 2);
            if (iE2 == iE) {
                i = i2;
                cookie = null;
            } else {
                int iH = _UtilCommonKt.h(str, i2, iE2);
                String strSubstring2 = str.substring(iH, _UtilCommonKt.i(str, iH, iE2));
                if (strSubstring2.length() != 0 && _UtilCommonKt.g(strSubstring2) == -1) {
                    int iH2 = _UtilCommonKt.h(str, iE2 + 1, iE);
                    String strSubstring3 = str.substring(iH2, _UtilCommonKt.i(str, iH2, iE));
                    if (_UtilCommonKt.g(strSubstring3) == -1) {
                        int i4 = iE + 1;
                        int length = str.length();
                        int i5 = i2;
                        int i6 = i5;
                        int i7 = i6;
                        long j2 = -1;
                        long jB = 253402300799999L;
                        String strSubstring4 = null;
                        String str2 = null;
                        boolean z = true;
                        String str3 = null;
                        while (true) {
                            if (i4 >= length) {
                                if (j2 == Long.MIN_VALUE) {
                                    j = Long.MIN_VALUE;
                                } else if (j2 != -1) {
                                    long j3 = jCurrentTimeMillis + (j2 <= 9223372036854775L ? j2 * 1000 : Long.MAX_VALUE);
                                    j = (j3 < jCurrentTimeMillis || j3 > 253402300799999L) ? 253402300799999L : j3;
                                } else {
                                    j = jB;
                                }
                                String str4 = httpUrl.d;
                                if (str2 != null) {
                                    if (!Intrinsics.a(str4, str2) && (!StringsKt.t(str4, str2, false) || str4.charAt((str4.length() - str2.length()) - 1) != '.' || _HostnamesCommonKt.a.f(str4))) {
                                        i = 0;
                                        cookie2 = null;
                                    }
                                    cookie = cookie2;
                                    break;
                                }
                                str2 = str4;
                                if (str4.length() == str2.length() || PublicSuffixDatabase.d.a(str2) != null) {
                                    i = 0;
                                    if (strSubstring4 == null || !StringsKt.S(strSubstring4, "/", false)) {
                                        String strB = httpUrl.b();
                                        int iD = StringsKt.D(strB, '/', 0, 6);
                                        strSubstring4 = iD != 0 ? strB.substring(0, iD) : "/";
                                    }
                                    cookie2 = new Cookie(strSubstring2, strSubstring3, j, str2, strSubstring4, i7, i5, i6, z, str3);
                                } else {
                                    i = 0;
                                    cookie2 = null;
                                }
                                cookie = cookie2;
                                break;
                            }
                            int iD2 = _UtilCommonKt.d(str, c, i4, length);
                            int iD3 = _UtilCommonKt.d(str, c2, i4, iD2);
                            int iH3 = _UtilCommonKt.h(str, i4, iD3);
                            String strSubstring5 = str.substring(iH3, _UtilCommonKt.i(str, iH3, iD3));
                            if (iD3 < iD2) {
                                int iH4 = _UtilCommonKt.h(str, iD3 + 1, iD2);
                                strSubstring = str.substring(iH4, _UtilCommonKt.i(str, iH4, iD2));
                            } else {
                                strSubstring = "";
                            }
                            if (strSubstring5.equalsIgnoreCase("expires")) {
                                try {
                                    jB = Cookie.Companion.b(strSubstring.length(), strSubstring);
                                    i6 = 1;
                                } catch (NumberFormatException | IllegalArgumentException unused) {
                                }
                            } else if (strSubstring5.equalsIgnoreCase("max-age")) {
                                try {
                                    j2 = Long.parseLong(strSubstring);
                                    if (j2 <= 0) {
                                        j2 = Long.MIN_VALUE;
                                    }
                                } catch (NumberFormatException e) {
                                    if (!new Regex("-?\\d+").f(strSubstring)) {
                                        throw e;
                                    }
                                    j2 = StringsKt.S(strSubstring, "-", false) ? Long.MIN_VALUE : Long.MAX_VALUE;
                                }
                                i6 = 1;
                            } else if (strSubstring5.equalsIgnoreCase("domain")) {
                                if (StringsKt.t(strSubstring, ".", false)) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                String strB2 = _HostnamesCommonKt.b(StringsKt.I(strSubstring, "."));
                                if (strB2 == null) {
                                    throw new IllegalArgumentException();
                                }
                                str2 = strB2;
                                z = false;
                            } else if (strSubstring5.equalsIgnoreCase("path")) {
                                strSubstring4 = strSubstring;
                            } else if (strSubstring5.equalsIgnoreCase("secure")) {
                                i7 = 1;
                            } else if (strSubstring5.equalsIgnoreCase("httponly")) {
                                i5 = 1;
                            } else if (strSubstring5.equalsIgnoreCase("samesite")) {
                                str3 = strSubstring;
                            }
                            i4 = iD2 + 1;
                            c = ';';
                            c2 = '=';
                        }
                    } else {
                        i = i2;
                        cookie = null;
                    }
                } else {
                    i = i2;
                    cookie = null;
                }
            }
            if (cookie != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(cookie);
            }
            i3++;
            i2 = i;
        }
        if (arrayList != null) {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
            listUnmodifiableList.getClass();
        } else {
            listUnmodifiableList = null;
        }
        if (listUnmodifiableList == null) {
            listUnmodifiableList = EmptyList.f;
        }
        if (listUnmodifiableList.isEmpty()) {
            return;
        }
        cookieJar.a(httpUrl, listUnmodifiableList);
    }

    public static final boolean e(Buffer buffer) throws EOFException {
        boolean z = false;
        while (!buffer.o()) {
            byte bF = buffer.f(0L);
            if (bF != 44) {
                if (bF != 32 && bF != 9) {
                    break;
                }
                buffer.readByte();
            } else {
                buffer.readByte();
                z = true;
            }
        }
        return z;
    }
}
