package io.ktor.http;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.u4;
import defpackage.wa;
import defpackage.y5;
import io.ktor.http.CookieKt;
import io.ktor.util.TextKt;
import io.ktor.util.date.GMTDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.AbstractList;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.io.encoding.Base64;
import kotlin.io.encoding.Base64Kt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.TransformingSequence;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CookieKt {
    public static final Set a = ArraysKt.Z(new String[]{"max-age", "expires", "domain", "path", "secure", "httponly", "$x-enc"});
    public static final Regex b = new Regex("(^|;)\\s*([^;=\\{\\}\\s]+)\\s*(=\\s*(\"[^\"]*\"|[^;]*))?");
    public static final Set c = ArraysKt.Z(new Character[]{';', ',', '\"'});

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[CookieEncoding.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                CookieEncoding cookieEncoding = CookieEncoding.f;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                CookieEncoding cookieEncoding2 = CookieEncoding.f;
                iArr[3] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                CookieEncoding cookieEncoding3 = CookieEncoding.f;
                iArr[2] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static final void a(String str) {
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (CharsKt.c(cCharAt) || Intrinsics.b(cCharAt, 32) < 0 || c.contains(Character.valueOf(cCharAt))) {
                j.x("Cookie name is not valid: ".concat(str));
                return;
            }
        }
    }

    public static final String b(String str, CookieEncoding cookieEncoding) {
        str.getClass();
        cookieEncoding.getClass();
        int iOrdinal = cookieEncoding.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    return CodecsKt.e(str, true);
                }
                if (iOrdinal == 3) {
                    return Base64.a(Base64.e, StringsKt.s(str));
                }
                y5.d();
                return null;
            }
            if (StringsKt.n(str, '\"')) {
                j.x("The cookie value contains characters that cannot be encoded in DQUOTES format. Consider URL_ENCODING mode");
                return null;
            }
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (CharsKt.c(cCharAt) || Intrinsics.b(cCharAt, 32) < 0 || c.contains(Character.valueOf(cCharAt))) {
                    return wa.c('\"', "\"", str);
                }
            }
        }
        return str;
    }

    public static final Map c(String str, final boolean z) {
        str.getClass();
        return MapsKt.n(new TransformingSequence(new FilteringSequence(new TransformingSequence(Regex.c(b, str), new u4(1)), true, new Function1() { // from class: v4
            /* JADX WARN: Code duplicated, block: B:6:0x0018  */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                boolean z2;
                Pair pair = (Pair) obj;
                Set set = CookieKt.a;
                pair.getClass();
                if (z) {
                    z2 = StringsKt.S((String) pair.f, "$", false) ? false : true;
                }
                return Boolean.valueOf(z2);
            }
        }), new u4(2)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Cookie d(String str) {
        CookieEncoding cookieEncodingValueOf;
        Map.Entry entry;
        Cookie cookie;
        CharSequence charSequenceSubSequence;
        CharSequence charSequenceSubSequence2;
        boolean z;
        Object failure;
        int i;
        int i2;
        boolean z2;
        int i3;
        str.getClass();
        int i4 = 0;
        Map mapC = c(str, false);
        for (Map.Entry entry2 : mapC.entrySet()) {
            if (!StringsKt.S((String) entry2.getKey(), "$", false)) {
                String str2 = (String) mapC.get("$x-enc");
                if (str2 == null || (cookieEncodingValueOf = CookieEncoding.valueOf(str2)) == null) {
                    cookieEncodingValueOf = CookieEncoding.f;
                }
                CookieEncoding cookieEncoding = cookieEncodingValueOf;
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.e(mapC.size()));
                for (Map.Entry entry3 : mapC.entrySet()) {
                    linkedHashMap.put(TextKt.a((String) entry3.getKey()), entry3.getValue());
                }
                String str3 = (String) entry2.getKey();
                String strK = (String) entry2.getValue();
                strK.getClass();
                int iOrdinal = cookieEncoding.ordinal();
                if (iOrdinal == 0 || iOrdinal == 1) {
                    mapC = mapC;
                    entry = entry2;
                    cookie = null;
                    int length = strK.length();
                    int i5 = 0;
                    while (true) {
                        charSequenceSubSequence = "";
                        if (i5 >= length) {
                            charSequenceSubSequence2 = "";
                            break;
                        }
                        if (!CharsKt.c(strK.charAt(i5))) {
                            charSequenceSubSequence2 = strK.subSequence(i5, strK.length());
                            break;
                        }
                        i5++;
                    }
                    if (StringsKt.S(charSequenceSubSequence2.toString(), "\"", false)) {
                        int length2 = strK.length() - 1;
                        if (length2 >= 0) {
                            while (true) {
                                int i6 = length2 - 1;
                                if (!CharsKt.c(strK.charAt(length2))) {
                                    z = false;
                                    charSequenceSubSequence = strK.subSequence(0, length2 + 1);
                                    break;
                                }
                                z = false;
                                if (i6 < 0) {
                                    break;
                                }
                                length2 = i6;
                            }
                        } else {
                            z = false;
                        }
                        if (StringsKt.t(charSequenceSubSequence.toString(), "\"", z)) {
                            strK = StringsKt.K(StringsKt.f0(strK).toString());
                        }
                    }
                } else if (iOrdinal == 2) {
                    mapC = mapC;
                    entry = entry2;
                    cookie = null;
                    strK = CodecsKt.d(strK, 0, 0, 11);
                } else {
                    if (iOrdinal != 3) {
                        y5.d();
                        return null;
                    }
                    Base64.Default r7 = Base64.e;
                    int length3 = strK.length();
                    r7.getClass();
                    boolean z3 = r7.b;
                    AbstractList.Companion.a(0, length3, strK.length());
                    byte[] bytes = strK.substring(0, length3).getBytes(Charsets.d);
                    bytes.getClass();
                    int length4 = bytes.length;
                    AbstractList.Companion.a(0, length4, bytes.length);
                    if (length4 == 0) {
                        mapC = mapC;
                        cookie = null;
                    } else {
                        if (length4 == 1) {
                            j.x(wa.e(length4, "Input should have at least 2 symbols for Base64 decoding, startIndex: 0, endIndex: "));
                            return null;
                        }
                        if (z3) {
                            int i7 = 0;
                            i2 = length4;
                            while (true) {
                                cookie = null;
                                if (i7 >= length4) {
                                    break;
                                }
                                int i8 = Base64Kt.b[bytes[i7] & 255];
                                if (i8 < 0) {
                                    if (i8 == -2) {
                                        i2 -= length4 - i7;
                                        break;
                                    }
                                    i2--;
                                }
                                i7++;
                            }
                        } else {
                            cookie = null;
                            if (bytes[length4 - 1] == 61) {
                                i2 = length4 - 1;
                                if (bytes[length4 - 2] == 61) {
                                    i2 = length4 - 2;
                                }
                            } else {
                                i = length4;
                            }
                            i4 = (int) ((((long) i) * 6) / 8);
                        }
                        i = i2;
                        i4 = (int) ((((long) i) * 6) / 8);
                    }
                    byte[] bArr = new byte[i4];
                    int[] iArr = r7.a ? Base64Kt.d : Base64Kt.b;
                    int i9 = -8;
                    int i10 = -8;
                    int i11 = 0;
                    int i12 = 0;
                    int i13 = 0;
                    while (true) {
                        bArr = bArr;
                        if (i11 >= length4) {
                            entry = entry2;
                            z2 = false;
                            break;
                        }
                        if (i10 == i9) {
                            i3 = 8;
                            int i14 = i11 + 3;
                            if (i14 < length4) {
                                int i15 = i11 + 4;
                                int i16 = iArr[bytes[i14] & 255] | (iArr[bytes[i11] & 255] << 18) | (iArr[bytes[i11 + 1] & 255] << 12) | (iArr[bytes[i11 + 2] & 255] << 6);
                                if (i16 >= 0) {
                                    bArr[i12] = (byte) (i16 >> 16);
                                    int i17 = i12 + 2;
                                    bArr[i12 + 1] = (byte) (i16 >> 8);
                                    i12 += 3;
                                    bArr[i17] = (byte) i16;
                                    i11 = i15;
                                }
                            }
                            i9 = -8;
                        } else {
                            i3 = 8;
                        }
                        int i18 = bytes[i11] & 255;
                        int i19 = iArr[i18];
                        if (i19 < 0) {
                            entry = entry2;
                            if (i19 == -2) {
                                if (i10 == -8) {
                                    j.x(wa.e(i11, "Redundant pad character at index "));
                                    return cookie;
                                }
                                if (i10 != -6) {
                                    if (i10 == -4) {
                                        Base64.PaddingOption[] paddingOptionArr = Base64.PaddingOption.f;
                                        int i20 = i11 + 1;
                                        if (z3) {
                                            while (i20 < length4) {
                                                if (Base64Kt.b[bytes[i20] & 255] != -1) {
                                                    break;
                                                }
                                                i20++;
                                            }
                                        }
                                        if (i20 == length4 || bytes[i20] != 61) {
                                            j.x(wa.e(i20, "Missing one pad character at index "));
                                            return cookie;
                                        }
                                        i11 = i20 + 1;
                                    } else if (i10 != -2) {
                                        j.m("Unreachable");
                                        return cookie;
                                    }
                                    z2 = true;
                                    break;
                                }
                                Base64.PaddingOption[] paddingOptionArr2 = Base64.PaddingOption.f;
                                i11++;
                                z2 = true;
                                break;
                            }
                            if (!z3) {
                                char c2 = (char) i18;
                                CharsKt.b(i3);
                                String string = Integer.toString(i18, i3);
                                string.getClass();
                                throw new IllegalArgumentException("Invalid symbol '" + c2 + "'(" + string + ") at index " + i11);
                            }
                            i11++;
                        } else {
                            entry = entry2;
                            i11++;
                            i13 = (i13 << 6) | i19;
                            int i21 = i10 + 6;
                            if (i21 >= 0) {
                                bArr[i12] = (byte) (i13 >>> i21);
                                i13 &= (1 << i21) - 1;
                                i10 -= 2;
                                i12++;
                            } else {
                                i10 = i21;
                            }
                        }
                        entry2 = entry;
                        i9 = -8;
                    }
                    if (i10 == -2) {
                        j.x("The last unit of input does not have enough bits");
                        return cookie;
                    }
                    if (i10 != -8 && !z2) {
                        Base64.PaddingOption[] paddingOptionArr3 = Base64.PaddingOption.f;
                        j.x("The padding option is set to PRESENT, but the input is not properly padded");
                        return cookie;
                    }
                    if (i13 != 0) {
                        j.x("The pad bits must be zeros");
                        return cookie;
                    }
                    if (z3) {
                        while (i11 < length4) {
                            if (Base64Kt.b[bytes[i11] & 255] != -1) {
                                break;
                            }
                            i11++;
                        }
                    }
                    if (i11 < length4) {
                        int i22 = bytes[i11] & 255;
                        StringBuilder sb = new StringBuilder("Symbol '");
                        sb.append((char) i22);
                        sb.append("'(");
                        CharsKt.b(8);
                        String string2 = Integer.toString(i22, 8);
                        string2.getClass();
                        sb.append(string2);
                        sb.append(") at index ");
                        j.x(wa.g(sb, i11 - 1, " is prohibited after the pad character"));
                        return cookie;
                    }
                    if (i12 != i4) {
                        j.m("Check failed.");
                        return cookie;
                    }
                    strK = StringsKt.p(bArr);
                }
                String str4 = strK;
                String str5 = (String) linkedHashMap.get("max-age");
                Integer numValueOf = str5 != null ? Integer.valueOf((int) kotlin.ranges.RangesKt.e(Long.parseLong(str5), 0L, 2147483647L)) : cookie;
                try {
                    String str6 = (String) linkedHashMap.get("expires");
                    if (str6 != null) {
                        List list = DateUtilsKt.a;
                        String string3 = StringsKt.f0(str6).toString();
                        try {
                            failure = CookieDateParser.b(string3);
                        } catch (InvalidCookieDateException unused) {
                            failure = DateUtilsKt.a(string3);
                        }
                    } else {
                        failure = cookie;
                    }
                } catch (Throwable th) {
                    failure = new Result.Failure(th);
                }
                GMTDate gMTDate = (GMTDate) (failure instanceof Result.Failure ? cookie : failure);
                String str7 = (String) linkedHashMap.get("domain");
                String str8 = (String) linkedHashMap.get("path");
                boolean zContainsKey = linkedHashMap.containsKey("secure");
                boolean zContainsKey2 = linkedHashMap.containsKey("httponly");
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry4 : mapC.entrySet()) {
                    String str9 = (String) entry4.getKey();
                    if (!a.contains(TextKt.a(str9)) && !str9.equals(entry.getKey())) {
                        linkedHashMap2.put(entry4.getKey(), entry4.getValue());
                    }
                }
                return new Cookie(str3, str4, cookieEncoding, numValueOf, gMTDate, str7, str8, zContainsKey, zContainsKey2, linkedHashMap2);
            }
        }
        j.z("Collection contains no element matching the predicate.");
        return null;
    }
}
