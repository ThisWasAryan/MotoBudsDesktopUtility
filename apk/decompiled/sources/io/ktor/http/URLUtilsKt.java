package io.ktor.http;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.util.StringValuesKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class URLUtilsKt {
    public static final URLBuilder a(String str) {
        str.getClass();
        URLBuilder uRLBuilder = new URLBuilder();
        URLParserKt.b(uRLBuilder, str);
        return uRLBuilder;
    }

    public static final Url b(URLBuilder uRLBuilder) {
        uRLBuilder.getClass();
        URLBuilder uRLBuilder2 = new URLBuilder();
        c(uRLBuilder2, uRLBuilder);
        return uRLBuilder2.b();
    }

    public static final void c(URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
        uRLBuilder.getClass();
        uRLBuilder2.getClass();
        uRLBuilder.d = uRLBuilder2.d;
        String str = uRLBuilder2.a;
        str.getClass();
        uRLBuilder.a = str;
        uRLBuilder.e(uRLBuilder2.c);
        List list = uRLBuilder2.h;
        list.getClass();
        uRLBuilder.h = list;
        uRLBuilder.e = uRLBuilder2.e;
        uRLBuilder.f = uRLBuilder2.f;
        ParametersBuilderImpl parametersBuilderImpl = new ParametersBuilderImpl();
        StringValuesKt.a(parametersBuilderImpl, uRLBuilder2.i);
        uRLBuilder.i = parametersBuilderImpl;
        uRLBuilder.j = new UrlDecodedParametersBuilder(parametersBuilderImpl);
        String str2 = uRLBuilder2.g;
        str2.getClass();
        uRLBuilder.g = str2;
        uRLBuilder.b = uRLBuilder2.b;
    }
}
