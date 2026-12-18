package io.ktor.http;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class QueryKt {
    public static final void a(ParametersBuilderImpl parametersBuilderImpl, String str, int i, int i2, int i3) {
        if (i2 == -1) {
            int iD = d(str, i, i3);
            int iC = c(str, iD, i3);
            if (iC > iD) {
                parametersBuilderImpl.c(str.substring(iD, iC), EmptyList.f);
                return;
            }
            return;
        }
        int iD2 = d(str, i, i2);
        int iC2 = c(str, iD2, i2);
        if (iC2 > iD2) {
            String strSubstring = str.substring(iD2, iC2);
            int iD3 = d(str, i2 + 1, i3);
            parametersBuilderImpl.d(strSubstring, str.substring(iD3, c(str, iD3, i3)));
        }
    }

    public static Parameters b(String str) {
        int i;
        str.getClass();
        if (str.length() - 1 < 0) {
            Parameters.b.getClass();
            return Parameters.Companion.b;
        }
        Parameters.Companion companion = Parameters.b;
        ParametersBuilderImpl parametersBuilderImpl = new ParametersBuilderImpl();
        int length = str.length() - 1;
        int i2 = 0;
        int i3 = -1;
        if (length >= 0) {
            int i4 = 0;
            i = 0;
            int i5 = -1;
            while (true) {
                if (i2 != 1000) {
                    char cCharAt = str.charAt(i4);
                    if (cCharAt == '&') {
                        a(parametersBuilderImpl, str, i, i5, i4);
                        i = i4 + 1;
                        i2++;
                        i5 = -1;
                    } else if (cCharAt == '=' && i5 == -1) {
                        i5 = i4;
                    }
                    if (i4 == length) {
                        i3 = i5;
                        break;
                    }
                    i4++;
                }
                Map map = parametersBuilderImpl.a;
                map.getClass();
                return new ParametersImpl(true, map);
            }
        }
        i = 0;
        if (i2 != 1000) {
            a(parametersBuilderImpl, str, i, i3, str.length());
        }
        Map map2 = parametersBuilderImpl.a;
        map2.getClass();
        return new ParametersImpl(true, map2);
    }

    public static final int c(String str, int i, int i2) {
        while (i2 > i && CharsKt.c(str.charAt(i2 - 1))) {
            i2--;
        }
        return i2;
    }

    public static final int d(String str, int i, int i2) {
        while (i < i2 && CharsKt.c(str.charAt(i))) {
            i++;
        }
        return i;
    }
}
