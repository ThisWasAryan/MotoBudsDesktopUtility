package io.ktor.http;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/http/HeaderValueWithParameters;", "", "Companion", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class HeaderValueWithParameters {
    public final String a;
    public final List b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/HeaderValueWithParameters$Companion;", "", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public HeaderValueWithParameters(String str, List list) {
        str.getClass();
        list.getClass();
        this.a = str;
        this.b = list;
    }

    public final String a(String str) {
        str.getClass();
        List list = this.b;
        int iA = CollectionsKt.A(list);
        if (iA < 0) {
            return null;
        }
        int i = 0;
        while (true) {
            HeaderValueParam headerValueParam = (HeaderValueParam) list.get(i);
            if (StringsKt.w(headerValueParam.a, str, true)) {
                return headerValueParam.b;
            }
            if (i == iA) {
                return null;
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00cc A[LOOP:4: B:40:0x00b2->B:44:0x00cc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:60:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x00c4 A[SYNTHETIC] */
    public final String toString() {
        int length;
        int i;
        List<HeaderValueParam> list = this.b;
        boolean zIsEmpty = list.isEmpty();
        String str = this.a;
        if (zIsEmpty) {
            return str;
        }
        int length2 = str.length();
        int length3 = 0;
        for (HeaderValueParam headerValueParam : list) {
            length3 += headerValueParam.b.length() + headerValueParam.a.length() + 3;
        }
        StringBuilder sb = new StringBuilder(length2 + length3);
        sb.append(str);
        int size = list.size() - 1;
        if (size >= 0) {
            int i2 = 0;
            while (true) {
                HeaderValueParam headerValueParam2 = (HeaderValueParam) list.get(i2);
                sb.append("; ");
                sb.append(headerValueParam2.a);
                sb.append("=");
                String str2 = headerValueParam2.b;
                Set set = HeaderValueWithParametersKt.a;
                if (str2.length() != 0) {
                    if (str2.length() < 2) {
                        length = str2.length();
                        i = 0;
                        while (true) {
                            if (i < length) {
                                if (HeaderValueWithParametersKt.a.contains(Character.valueOf(str2.charAt(i)))) {
                                    sb.append(HeaderValueWithParametersKt.a(str2));
                                } else {
                                    i++;
                                }
                            }
                        }
                    } else {
                        if (str2.length() == 0) {
                            j.z("Char sequence is empty.");
                            return null;
                        }
                        if (str2.charAt(0) == '\"' && StringsKt.C(str2) == '\"') {
                            int i3 = 1;
                            while (true) {
                                int iY = StringsKt.y(str2, '\"', i3, 4);
                                if (iY != str2.length() - 1) {
                                    int i4 = 0;
                                    for (int i5 = iY - 1; str2.charAt(i5) == '\\'; i5--) {
                                        i4++;
                                    }
                                    if (i4 % 2 == 0) {
                                        length = str2.length();
                                        i = 0;
                                        while (true) {
                                            if (i < length) {
                                                if (HeaderValueWithParametersKt.a.contains(Character.valueOf(str2.charAt(i)))) {
                                                    sb.append(HeaderValueWithParametersKt.a(str2));
                                                } else {
                                                    i++;
                                                }
                                            }
                                        }
                                    } else {
                                        i3 = iY + 1;
                                        if (i3 >= str2.length()) {
                                        }
                                    }
                                }
                            }
                        } else {
                            length = str2.length();
                            i = 0;
                            while (true) {
                                if (i < length) {
                                    if (HeaderValueWithParametersKt.a.contains(Character.valueOf(str2.charAt(i)))) {
                                        sb.append(HeaderValueWithParametersKt.a(str2));
                                    } else {
                                        i++;
                                    }
                                }
                            }
                        }
                    }
                    sb.append(str2);
                } else {
                    sb.append(HeaderValueWithParametersKt.a(str2));
                }
                if (i2 != size) {
                    i2++;
                }
            }
        }
        return sb.toString();
    }
}
