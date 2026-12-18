package io.ktor.http;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.v5;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class HttpHeaderValueParserKt {
    public static final List a(String str) {
        int i;
        Pair pair;
        Pair pair2;
        EmptyList emptyList = EmptyList.f;
        if (str == null) {
            return emptyList;
        }
        Lazy lazyA = LazyKt.a(LazyThreadSafetyMode.g, new v5(14));
        for (int i2 = 0; i2 <= str.length() - 1; i2 = i) {
            Lazy lazyA2 = LazyKt.a(LazyThreadSafetyMode.g, new v5(15));
            Integer numValueOf = null;
            i = i2;
            while (true) {
                if (i > str.length() - 1) {
                    ((ArrayList) lazyA.getValue()).add(new HeaderValue(StringsKt.f0(str.substring(i2, numValueOf != null ? numValueOf.intValue() : i)).toString(), lazyA2.d() ? (List) lazyA2.getValue() : emptyList));
                    break;
                }
                char cCharAt = str.charAt(i);
                if (cCharAt == ',') {
                    ((ArrayList) lazyA.getValue()).add(new HeaderValue(StringsKt.f0(str.substring(i2, numValueOf != null ? numValueOf.intValue() : i)).toString(), lazyA2.d() ? (List) lazyA2.getValue() : emptyList));
                    i++;
                    break;
                }
                if (cCharAt == ';') {
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i);
                    }
                    int i3 = i + 1;
                    int i4 = i3;
                    while (true) {
                        if (i4 <= StringsKt.x(str)) {
                            char cCharAt2 = str.charAt(i4);
                            if (cCharAt2 == ',' || cCharAt2 == ';') {
                                b(lazyA2, str, i3, i4, "");
                            } else {
                                if (cCharAt2 == '=') {
                                    int i5 = i4 + 1;
                                    if (str.length() == i5) {
                                        pair2 = new Pair(Integer.valueOf(i5), "");
                                    } else {
                                        char c = '\"';
                                        if (str.charAt(i5) != '\"') {
                                            int i6 = i5;
                                            while (true) {
                                                if (i6 > str.length() - 1) {
                                                    pair = new Pair(Integer.valueOf(i6), StringsKt.f0(str.substring(i5, i6)).toString());
                                                    break;
                                                }
                                                char cCharAt3 = str.charAt(i6);
                                                if (cCharAt3 == ',' || cCharAt3 == ';') {
                                                    pair = new Pair(Integer.valueOf(i6), StringsKt.f0(str.substring(i5, i6)).toString());
                                                    break;
                                                }
                                                i6++;
                                            }
                                        } else {
                                            int i7 = i4 + 2;
                                            StringBuilder sb = new StringBuilder();
                                            while (true) {
                                                if (i7 > str.length() - 1) {
                                                    pair = new Pair(Integer.valueOf(i7), "\"".concat(sb.toString()));
                                                    break;
                                                }
                                                char cCharAt4 = str.charAt(i7);
                                                if (cCharAt4 == c) {
                                                    int i8 = i7 + 1;
                                                    int i9 = i8;
                                                    while (i9 < str.length() && str.charAt(i9) == ' ') {
                                                        i9++;
                                                    }
                                                    if (i9 == str.length() || str.charAt(i9) == ';' || str.charAt(i9) == ',') {
                                                        pair = new Pair(Integer.valueOf(i8), sb.toString());
                                                        break;
                                                    }
                                                }
                                                if (cCharAt4 != '\\' || i7 >= str.length() - 3) {
                                                    sb.append(cCharAt4);
                                                    i7++;
                                                } else {
                                                    sb.append(str.charAt(i7 + 1));
                                                    i7 += 2;
                                                }
                                                c = '\"';
                                            }
                                        }
                                        pair2 = pair;
                                    }
                                    int iIntValue = ((Number) pair2.f).intValue();
                                    b(lazyA2, str, i3, i4, (String) pair2.g);
                                    i = iIntValue;
                                    break;
                                }
                                i4++;
                            }
                        } else {
                            b(lazyA2, str, i3, i4, "");
                        }
                        i = i4;
                        break;
                    }
                }
                i++;
            }
        }
        return lazyA.d() ? (List) lazyA.getValue() : emptyList;
    }

    public static final void b(Lazy lazy, String str, int i, int i2, String str2) {
        String string = StringsKt.f0(str.substring(i, i2)).toString();
        if (string.length() == 0) {
            return;
        }
        ((ArrayList) lazy.getValue()).add(new HeaderValueParam(string, str2));
    }
}
