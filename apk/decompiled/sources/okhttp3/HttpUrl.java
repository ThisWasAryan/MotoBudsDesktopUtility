package okhttp3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import defpackage.y5;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.internal._HostnamesCommonKt;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal.url._UrlKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lokhttp3/HttpUrl;", "", "Builder", "Companion", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class HttpUrl {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final List f;
    public final String g;
    public final String h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/HttpUrl$Builder;", "", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Builder {
        public String a;
        public String d;
        public ArrayList g;
        public String h;
        public String b = "";
        public String c = "";
        public int e = -1;
        public final ArrayList f = CollectionsKt.N("");

        public static ArrayList c(String str) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i <= str.length()) {
                int iY = StringsKt.y(str, '&', i, 4);
                if (iY == -1) {
                    iY = str.length();
                }
                int iY2 = StringsKt.y(str, '=', i, 4);
                if (iY2 == -1 || iY2 > iY) {
                    arrayList.add(str.substring(i, iY));
                    arrayList.add(null);
                } else {
                    arrayList.add(str.substring(i, iY2));
                    arrayList.add(str.substring(iY2 + 1, iY));
                }
                i = iY + 1;
            }
            return arrayList;
        }

        public final HttpUrl a() {
            ArrayList arrayList;
            String str = this.a;
            if (str == null) {
                j.m("scheme == null");
                return null;
            }
            String strC = _UrlKt.c(this.b, 0, 0, 7);
            String strC2 = _UrlKt.c(this.c, 0, 0, 7);
            String str2 = this.d;
            if (str2 == null) {
                j.m("host == null");
                return null;
            }
            int iA = this.e;
            if (iA == -1) {
                String str3 = this.a;
                str3.getClass();
                iA = Companion.a(str3);
            }
            ArrayList arrayList2 = this.f;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.o(arrayList2, 10));
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                arrayList3.add(_UrlKt.c((String) obj, 0, 0, 7));
            }
            ArrayList arrayList4 = this.g;
            if (arrayList4 != null) {
                arrayList = new ArrayList(CollectionsKt.o(arrayList4, 10));
                int size2 = arrayList4.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    String str4 = (String) obj2;
                    arrayList.add(str4 != null ? _UrlKt.c(str4, 0, 0, 3) : null);
                }
            } else {
                arrayList = null;
            }
            String str5 = this.h;
            return new HttpUrl(str, strC, strC2, str2, iA, arrayList3, arrayList, str5 != null ? _UrlKt.c(str5, 0, 0, 7) : null, toString());
        }

        /* JADX WARN: Code duplicated, block: B:4:0x0028  */
        public final void b(HttpUrl httpUrl, String str) {
            int i;
            char c;
            char c2;
            int iC;
            int i2;
            char cCharAt;
            str.getClass();
            byte[] bArr = _UtilCommonKt.a;
            int iH = _UtilCommonKt.h(str, 0, str.length());
            int i3 = _UtilCommonKt.i(str, iH, str.length());
            if (i3 - iH >= 2) {
                char cCharAt2 = str.charAt(iH);
                if ((Intrinsics.b(cCharAt2, 97) >= 0 && Intrinsics.b(cCharAt2, 122) <= 0) || (Intrinsics.b(cCharAt2, 65) >= 0 && Intrinsics.b(cCharAt2, 90) <= 0)) {
                    i = iH + 1;
                    while (true) {
                        if (i < i3) {
                            char cCharAt3 = str.charAt(i);
                            if (('a' > cCharAt3 || cCharAt3 >= '{') && (('A' > cCharAt3 || cCharAt3 >= '[') && !(('0' <= cCharAt3 && cCharAt3 < ':') || cCharAt3 == '+' || cCharAt3 == '-' || cCharAt3 == '.'))) {
                                if (cCharAt3 == ':') {
                                    break;
                                } else {
                                    break;
                                }
                            }
                            i++;
                        }
                        i = -1;
                        break;
                    }
                } else {
                    i = -1;
                    break;
                }
            } else {
                i = -1;
                break;
            }
            if (i != -1) {
                if (StringsKt.T(str, iH, "https:", true)) {
                    this.a = "https";
                    iH += 6;
                } else {
                    if (!StringsKt.T(str, iH, "http:", true)) {
                        throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str.substring(0, i) + '\'');
                    }
                    this.a = "http";
                    iH += 5;
                }
            } else {
                if (httpUrl == null) {
                    j.x("Expected URL scheme 'http' or 'https' but no scheme was found for ".concat(str.length() > 6 ? StringsKt.a0(6, str).concat("...") : str));
                    return;
                }
                this.a = httpUrl.a;
            }
            int i4 = iH;
            int i5 = 0;
            while (true) {
                c = '\\';
                c2 = '/';
                if (i4 >= i3 || !((cCharAt = str.charAt(i4)) == '/' || cCharAt == '\\')) {
                    break;
                }
                i5++;
                i4++;
            }
            ArrayList arrayList = this.f;
            char c3 = '#';
            if (i5 >= 2 || httpUrl == null || !Intrinsics.a(httpUrl.a, this.a)) {
                int i6 = iH + i5;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    iC = _UtilCommonKt.c(i6, i3, str, "@/\\?#");
                    byte bCharAt = iC != i3 ? str.charAt(iC) : (byte) -1;
                    if (bCharAt == -1 || bCharAt == c3 || bCharAt == c2 || bCharAt == c || bCharAt == 63) {
                        break;
                    }
                    if (bCharAt == 64) {
                        if (z) {
                            this.c += "%40" + _UrlKt.a(i6, iC, 112, str, " \"':;<=>@[]^`{}|/\\?#");
                        } else {
                            int iD = _UtilCommonKt.d(str, ':', i6, iC);
                            String strA = _UrlKt.a(i6, iD, 112, str, " \"':;<=>@[]^`{}|/\\?#");
                            if (z2) {
                                strA = this.b + "%40" + strA;
                            }
                            this.b = strA;
                            if (iD != iC) {
                                this.c = _UrlKt.a(iD + 1, iC, 112, str, " \"':;<=>@[]^`{}|/\\?#");
                                z = true;
                            }
                            z2 = true;
                        }
                        i6 = iC + 1;
                        c3 = '#';
                        c = '\\';
                        c2 = '/';
                    }
                }
                int i7 = i6;
                while (true) {
                    if (i7 < iC) {
                        char cCharAt4 = str.charAt(i7);
                        if (cCharAt4 == ':') {
                            break;
                        }
                        if (cCharAt4 == '[') {
                            do {
                                i7++;
                                if (i7 >= iC) {
                                    break;
                                }
                            } while (str.charAt(i7) != ']');
                        }
                        i7++;
                    } else {
                        i7 = iC;
                        break;
                    }
                }
                int i8 = i7 + 1;
                if (i8 < iC) {
                    this.d = _HostnamesCommonKt.b(_UrlKt.c(str, i6, i7, 4));
                    try {
                        i2 = Integer.parseInt(_UrlKt.a(i8, iC, 120, str, ""));
                        if (1 > i2 || i2 >= 65536) {
                            i2 = -1;
                        }
                    } catch (NumberFormatException unused) {
                    }
                    this.e = i2;
                    if (i2 == -1) {
                        y5.e(34, "Invalid URL port: \"", str.substring(i8, iC));
                        return;
                    }
                } else {
                    this.d = _HostnamesCommonKt.b(_UrlKt.c(str, i6, i7, 4));
                    String str2 = this.a;
                    str2.getClass();
                    this.e = Companion.a(str2);
                }
                if (this.d == null) {
                    y5.e(34, "Invalid URL host: \"", str.substring(i6, i7));
                    return;
                }
                iH = iC;
            } else {
                this.b = httpUrl.e();
                this.c = httpUrl.a();
                this.d = httpUrl.d;
                this.e = httpUrl.e;
                arrayList.clear();
                arrayList.addAll(httpUrl.c());
                if (iH == i3 || str.charAt(iH) == '#') {
                    String strD = httpUrl.d();
                    this.g = strD != null ? c(_UrlKt.a(0, 0, 83, strD, " \"'<>#")) : null;
                }
            }
            int iC2 = _UtilCommonKt.c(iH, i3, str, "?#");
            if (iH != iC2) {
                char cCharAt5 = str.charAt(iH);
                if (cCharAt5 == '/' || cCharAt5 == '\\') {
                    arrayList.clear();
                    arrayList.add("");
                    iH++;
                } else {
                    arrayList.set(arrayList.size() - 1, "");
                }
                while (iH < iC2) {
                    int iC3 = _UtilCommonKt.c(iH, iC2, str, "/\\");
                    boolean z3 = iC3 < iC2;
                    String strA2 = _UrlKt.a(iH, iC3, 112, str, " \"<>^`{}|/\\?#");
                    if (!strA2.equals(".") && !strA2.equalsIgnoreCase("%2e")) {
                        if (!strA2.equals("..") && !strA2.equalsIgnoreCase("%2e.") && !strA2.equalsIgnoreCase(".%2e") && !strA2.equalsIgnoreCase("%2e%2e")) {
                            if (((CharSequence) e3.d(arrayList, 1)).length() == 0) {
                                arrayList.set(arrayList.size() - 1, strA2);
                            } else {
                                arrayList.add(strA2);
                            }
                            if (z3) {
                                arrayList.add("");
                            }
                        } else if (((String) arrayList.remove(arrayList.size() - 1)).length() != 0 || arrayList.isEmpty()) {
                            arrayList.add("");
                        } else {
                            arrayList.set(arrayList.size() - 1, "");
                        }
                    }
                    iH = z3 ? iC3 + 1 : iC3;
                }
            }
            if (iC2 < i3 && str.charAt(iC2) == '?') {
                int iD2 = _UtilCommonKt.d(str, '#', iC2, i3);
                this.g = c(_UrlKt.a(iC2 + 1, iD2, 80, str, " \"'<>#"));
                iC2 = iD2;
            }
            if (iC2 >= i3 || str.charAt(iC2) != '#') {
                return;
            }
            this.h = _UrlKt.a(iC2 + 1, i3, 48, str, "");
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            String str = this.a;
            if (str != null) {
                sb.append(str);
                sb.append("://");
            } else {
                sb.append("//");
            }
            if (this.b.length() > 0 || this.c.length() > 0) {
                sb.append(this.b);
                if (this.c.length() > 0) {
                    sb.append(':');
                    sb.append(this.c);
                }
                sb.append('@');
            }
            String str2 = this.d;
            if (str2 != null) {
                if (StringsKt.n(str2, ':')) {
                    sb.append('[');
                    sb.append(this.d);
                    sb.append(']');
                } else {
                    sb.append(this.d);
                }
            }
            int iA = this.e;
            if (iA != -1 || this.a != null) {
                if (iA == -1) {
                    String str3 = this.a;
                    str3.getClass();
                    iA = Companion.a(str3);
                }
                String str4 = this.a;
                if (str4 == null || iA != Companion.a(str4)) {
                    sb.append(':');
                    sb.append(iA);
                }
            }
            ArrayList arrayList = this.f;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                sb.append('/');
                sb.append((String) arrayList.get(i));
            }
            if (this.g != null) {
                sb.append('?');
                ArrayList arrayList2 = this.g;
                arrayList2.getClass();
                IntProgression intProgressionH = RangesKt.h(2, RangesKt.i(0, arrayList2.size()));
                int i2 = intProgressionH.f;
                int i3 = intProgressionH.g;
                int i4 = intProgressionH.h;
                if ((i4 > 0 && i2 <= i3) || (i4 < 0 && i3 <= i2)) {
                    while (true) {
                        String str5 = (String) arrayList2.get(i2);
                        String str6 = (String) arrayList2.get(i2 + 1);
                        if (i2 > 0) {
                            sb.append('&');
                        }
                        sb.append(str5);
                        if (str6 != null) {
                            sb.append('=');
                            sb.append(str6);
                        }
                        if (i2 == i3) {
                            break;
                        }
                        i2 += i4;
                    }
                }
            }
            if (this.h != null) {
                sb.append('#');
                sb.append(this.h);
            }
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/HttpUrl$Companion;", "", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static int a(String str) {
            str.getClass();
            if (str.equals("http")) {
                return 80;
            }
            return str.equals("https") ? 443 : -1;
        }
    }

    public HttpUrl(String str, String str2, String str3, String str4, int i, ArrayList arrayList, ArrayList arrayList2, String str5, String str6) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = arrayList2;
        this.g = str5;
        this.h = str6;
    }

    public final String a() {
        if (this.c.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.h;
        return str.substring(StringsKt.y(str, ':', length, 4) + 1, StringsKt.y(str, '@', 0, 6));
    }

    public final String b() {
        int length = this.a.length() + 3;
        String str = this.h;
        int iY = StringsKt.y(str, '/', length, 4);
        return str.substring(iY, _UtilCommonKt.c(iY, str.length(), str, "?#"));
    }

    public final ArrayList c() {
        int length = this.a.length() + 3;
        String str = this.h;
        int iY = StringsKt.y(str, '/', length, 4);
        int iC = _UtilCommonKt.c(iY, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (iY < iC) {
            int i = iY + 1;
            int iD = _UtilCommonKt.d(str, '/', i, iC);
            arrayList.add(str.substring(i, iD));
            iY = iD;
        }
        return arrayList;
    }

    public final String d() {
        if (this.f == null) {
            return null;
        }
        String str = this.h;
        int iY = StringsKt.y(str, '?', 0, 6) + 1;
        return str.substring(iY, _UtilCommonKt.d(str, '#', iY, str.length()));
    }

    public final String e() {
        if (this.b.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.h;
        return str.substring(length, _UtilCommonKt.c(length, str.length(), str, ":@"));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof HttpUrl) && ((HttpUrl) obj).h.equals(this.h);
    }

    public final String f() {
        Builder builder;
        try {
            builder = new Builder();
            builder.b(this, "/...");
        } catch (IllegalArgumentException unused) {
            builder = null;
        }
        builder.getClass();
        builder.b = _UrlKt.a(0, 0, 123, "", " \"':;<=>@[]^`{}|/\\?#");
        builder.c = _UrlKt.a(0, 0, 123, "", " \"':;<=>@[]^`{}|/\\?#");
        return builder.a().h;
    }

    public final URI g() {
        String strSubstring;
        Builder builder = new Builder();
        String str = this.a;
        builder.a = str;
        builder.b = e();
        builder.c = a();
        builder.d = this.d;
        int iA = Companion.a(str);
        int i = this.e;
        if (i == iA) {
            i = -1;
        }
        builder.e = i;
        ArrayList arrayList = builder.f;
        arrayList.clear();
        arrayList.addAll(c());
        String strD = d();
        builder.g = strD != null ? Builder.c(_UrlKt.a(0, 0, 83, strD, " \"'<>#")) : null;
        if (this.g == null) {
            strSubstring = null;
        } else {
            String str2 = this.h;
            strSubstring = str2.substring(StringsKt.y(str2, '#', 0, 6) + 1);
        }
        builder.h = strSubstring;
        String str3 = builder.d;
        builder.d = str3 != null ? new Regex("[\"<>^`{|}]").g(str3, "") : null;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.set(i2, _UrlKt.a(0, 0, 99, (String) arrayList.get(i2), "[]"));
        }
        ArrayList arrayList2 = builder.g;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                String str4 = (String) arrayList2.get(i3);
                arrayList2.set(i3, str4 != null ? _UrlKt.a(0, 0, 67, str4, "\\^`{|}") : null);
            }
        }
        String str5 = builder.h;
        builder.h = str5 != null ? _UrlKt.a(0, 0, 35, str5, " \"#<>\\^`{|}") : null;
        String string = builder.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                URI uriCreate = URI.create(new Regex("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").g(string, ""));
                uriCreate.getClass();
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public final int hashCode() {
        return this.h.hashCode();
    }

    /* JADX INFO: renamed from: toString, reason: from getter */
    public final String getH() {
        return this.h;
    }
}
