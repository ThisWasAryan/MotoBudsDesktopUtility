package io.ktor.http;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import io.ktor.util.StringValuesBuilderImpl;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/HeadersBuilder;", "Lio/ktor/util/StringValuesBuilderImpl;", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class HeadersBuilder extends StringValuesBuilderImpl {
    @Override // io.ktor.util.StringValuesBuilderImpl
    public final void j(String str) {
        str.getClass();
        List list = HttpHeaders.a;
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            int i3 = i2 + 1;
            if (Intrinsics.b(cCharAt, 32) <= 0 || StringsKt.n("\"(),/:;<=>?@[\\]{}", cCharAt)) {
                StringBuilder sbS = l.s("Header name '", str, "' contains illegal character '");
                sbS.append(str.charAt(i2));
                sbS.append("' (code ");
                throw new IllegalHeaderNameException(l.n(sbS, str.charAt(i2) & 255, ')'));
            }
            i++;
            i2 = i3;
        }
    }

    @Override // io.ktor.util.StringValuesBuilderImpl
    public final void k(String str) {
        str.getClass();
        List list = HttpHeaders.a;
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            int i3 = i2 + 1;
            if (Intrinsics.b(cCharAt, 32) < 0 && cCharAt != '\t') {
                StringBuilder sbS = l.s("Header value '", str, "' contains illegal character '");
                sbS.append(str.charAt(i2));
                sbS.append("' (code ");
                throw new IllegalHeaderValueException(l.n(sbS, str.charAt(i2) & 255, ')'));
            }
            i++;
            i2 = i3;
        }
    }

    public final HeadersImpl l() {
        Map map = this.a;
        map.getClass();
        return new HeadersImpl(true, map);
    }
}
