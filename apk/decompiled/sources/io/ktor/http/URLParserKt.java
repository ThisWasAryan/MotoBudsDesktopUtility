package io.ktor.http;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.l;
import defpackage.wa;
import defpackage.z;
import io.ktor.util.CharsetKt;
import io.ktor.util.TextKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class URLParserKt {
    public static final List a = CollectionsKt.G("");

    public static final int a(String str, int i, int i2) {
        boolean z = false;
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != ':') {
                if (cCharAt == '[') {
                    z = true;
                } else if (cCharAt == ']') {
                    z = false;
                }
            } else if (!z) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final void b(URLBuilder uRLBuilder, String str) {
        uRLBuilder.getClass();
        str.getClass();
        if (StringsKt.B(str)) {
            return;
        }
        try {
            c(uRLBuilder, str);
        } catch (Throwable th) {
            throw new URLParserException("Fail to parse url: ".concat(str), th);
        }
    }

    public static final void c(URLBuilder uRLBuilder, String str) {
        int i;
        int i2;
        int i3;
        int i4;
        int iIntValue;
        char c;
        uRLBuilder.getClass();
        str.getClass();
        int length = str.length();
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                i5 = -1;
                break;
            } else if (!CharsKt.c(str.charAt(i5))) {
                break;
            } else {
                i5++;
            }
        }
        int length2 = str.length() - 1;
        if (length2 < 0) {
            length2 = -1;
            break;
        }
        while (true) {
            int i6 = length2 - 1;
            if (!CharsKt.c(str.charAt(length2))) {
                break;
            }
            if (i6 < 0) {
                length2 = -1;
                break;
            }
            length2 = i6;
        }
        int i7 = length2 + 1;
        char cCharAt = str.charAt(i5);
        if (('a' > cCharAt || cCharAt >= '{') && ('A' > cCharAt || cCharAt >= '[')) {
            i = i5;
            i2 = i;
        } else {
            i = i5;
            i2 = -1;
        }
        while (true) {
            if (i < i7) {
                char cCharAt2 = str.charAt(i);
                if (cCharAt2 == ':') {
                    if (i2 == -1) {
                        i3 = i - i5;
                        break;
                    } else {
                        j.x(wa.e(i2, "Illegal character in scheme at position "));
                        return;
                    }
                }
                if (cCharAt2 != '#' && cCharAt2 != '/' && cCharAt2 != '?') {
                    if (i2 != -1 || ('a' <= cCharAt2 && cCharAt2 < '{')) {
                        c = '[';
                    } else {
                        c = '[';
                        if (('A' > cCharAt2 || cCharAt2 >= '[') && (('0' > cCharAt2 || cCharAt2 >= ':') && cCharAt2 != '.' && cCharAt2 != '+' && cCharAt2 != '-')) {
                            i2 = i;
                        }
                    }
                    i++;
                }
            }
            i3 = -1;
            break;
        }
        if (i3 > 0) {
            String strSubstring = str.substring(i5, i5 + i3);
            URLProtocol uRLProtocol = URLProtocol.h;
            String strA = TextKt.a(strSubstring);
            URLProtocol uRLProtocol2 = (URLProtocol) URLProtocol.i.get(strA);
            if (uRLProtocol2 == null) {
                uRLProtocol2 = new URLProtocol(strA, 0);
            }
            uRLBuilder.d = uRLProtocol2;
            i5 += i3 + 1;
        }
        if (uRLBuilder.d().f.equals("data")) {
            uRLBuilder.a = str.substring(i5, i7);
            return;
        }
        int i8 = 0;
        while (true) {
            i4 = i5 + i8;
            if (i4 >= i7 || str.charAt(i4) != '/') {
                break;
            } else {
                i8++;
            }
        }
        if (uRLBuilder.d().f.equals("file")) {
            if (i8 == 1) {
                uRLBuilder.a = "";
                URLBuilderKt.d(uRLBuilder, str.substring(i4, i7));
                return;
            }
            if (i8 != 2) {
                if (i8 != 3) {
                    j.x("Invalid file url: ".concat(str));
                    return;
                } else {
                    uRLBuilder.a = "";
                    URLBuilderKt.d(uRLBuilder, "/".concat(str.substring(i4, i7)));
                    return;
                }
            }
            int iY = StringsKt.y(str, '/', i4, 4);
            if (iY == -1 || iY == i7) {
                uRLBuilder.a = str.substring(i4, i7);
                return;
            } else {
                uRLBuilder.a = str.substring(i4, iY);
                URLBuilderKt.d(uRLBuilder, str.substring(iY, i7));
                return;
            }
        }
        if (uRLBuilder.d().f.equals("mailto")) {
            if (i8 != 0) {
                j.x("Failed requirement.");
                return;
            }
            int iZ = StringsKt.z(str, "@", i4, false, 4);
            if (iZ == -1) {
                j.x(l.k("Invalid mailto url: ", str, ", it should contain '@'."));
                return;
            }
            String strC = CodecsKt.c(str.substring(i4, iZ));
            uRLBuilder.e = strC != null ? CodecsKt.e(strC, false) : null;
            uRLBuilder.a = str.substring(iZ + 1, i7);
            return;
        }
        if (uRLBuilder.d().f.equals("about")) {
            if (i8 == 0) {
                uRLBuilder.a = str.substring(i4, i7);
                return;
            } else {
                j.x("Failed requirement.");
                return;
            }
        }
        if (uRLBuilder.d().f.equals("tel")) {
            if (i8 == 0) {
                uRLBuilder.a = str.substring(i4, i7);
                return;
            } else {
                j.x("Failed requirement.");
                return;
            }
        }
        if (i8 >= 2) {
            while (true) {
                int iE = StringsKt__StringsKt.e(str, CharsetKt.a("@/\\?#"), i4, false);
                Integer numValueOf = Integer.valueOf(iE);
                if (iE <= 0) {
                    numValueOf = null;
                }
                iIntValue = numValueOf != null ? numValueOf.intValue() : i7;
                if (iIntValue >= i7 || str.charAt(iIntValue) != '@') {
                    break;
                }
                int iA = a(str, i4, iIntValue);
                if (iA != -1) {
                    uRLBuilder.e = str.substring(i4, iA);
                    uRLBuilder.f = str.substring(iA + 1, iIntValue);
                } else {
                    uRLBuilder.e = str.substring(i4, iIntValue);
                }
                i4 = iIntValue + 1;
            }
            int iA2 = a(str, i4, iIntValue);
            Integer numValueOf2 = Integer.valueOf(iA2);
            if (iA2 <= 0) {
                numValueOf2 = null;
            }
            int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : iIntValue;
            uRLBuilder.a = str.substring(i4, iIntValue2);
            int i9 = iIntValue2 + 1;
            uRLBuilder.e(i9 < iIntValue ? Integer.parseInt(str.substring(i9, iIntValue)) : 0);
            i4 = iIntValue;
        }
        List list = a;
        EmptyList emptyList = EmptyList.f;
        if (i4 >= i7) {
            if (str.charAt(length2) != '/') {
                list = emptyList;
            }
            list.getClass();
            uRLBuilder.h = list;
            return;
        }
        uRLBuilder.h = i8 == 0 ? CollectionsKt.t(uRLBuilder.h) : emptyList;
        int iE2 = StringsKt__StringsKt.e(str, CharsetKt.a("?#"), i4, false);
        Integer numValueOf3 = Integer.valueOf(iE2);
        if (iE2 <= 0) {
            numValueOf3 = null;
        }
        int iIntValue3 = numValueOf3 != null ? numValueOf3.intValue() : i7;
        if (iIntValue3 > i4) {
            String strSubstring2 = str.substring(i4, iIntValue3);
            List list2 = (uRLBuilder.h.size() == 1 && ((CharSequence) CollectionsKt.w(uRLBuilder.h)).length() == 0) ? emptyList : uRLBuilder.h;
            List listO = strSubstring2.equals("/") ? list : StringsKt.O(strSubstring2, new char[]{'/'});
            if (i8 != 1) {
                list = emptyList;
            }
            uRLBuilder.h = CollectionsKt.P(list2, CollectionsKt.P(list, listO));
            i4 = iIntValue3;
        }
        if (i4 < i7 && str.charAt(i4) == '?') {
            int i10 = i4 + 1;
            if (i10 == i7) {
                uRLBuilder.b = true;
                i4 = i7;
            } else {
                int iY2 = StringsKt.y(str, '#', i10, 4);
                Integer numValueOf4 = iY2 > 0 ? Integer.valueOf(iY2) : null;
                int iIntValue4 = numValueOf4 != null ? numValueOf4.intValue() : i7;
                QueryKt.b(str.substring(i10, iIntValue4)).d(new z(7, uRLBuilder));
                i4 = iIntValue4;
            }
        }
        if (i4 >= i7 || str.charAt(i4) != '#') {
            return;
        }
        uRLBuilder.g = str.substring(i4 + 1, i7);
    }
}
