package io.ktor.client.plugins;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.f1;
import defpackage.o4;
import defpackage.z;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* synthetic */ class HttpRequestRetryKt$HttpRequestRetry$1 extends FunctionReferenceImpl implements Function0<HttpRequestRetryConfig> {
    public static final HttpRequestRetryKt$HttpRequestRetry$1 n = new HttpRequestRetryKt$HttpRequestRetry$1(0, HttpRequestRetryConfig.class, "<init>", "<init>()V", 0);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        HttpRequestRetryConfig httpRequestRetryConfig = new HttpRequestRetryConfig();
        httpRequestRetryConfig.d = new HttpRequestRetryConfig$delay$1(2, null);
        httpRequestRetryConfig.e = new f1(14);
        httpRequestRetryConfig.a = new o4(5);
        o4 o4Var = new o4(4);
        httpRequestRetryConfig.f = 3;
        httpRequestRetryConfig.b = o4Var;
        httpRequestRetryConfig.c = new z(4, new f1(httpRequestRetryConfig));
        return httpRequestRetryConfig;
    }
}
