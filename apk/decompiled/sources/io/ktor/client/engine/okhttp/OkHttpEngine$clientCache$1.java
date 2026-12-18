package io.ktor.client.engine.okhttp;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.plugins.HttpTimeoutConfig;
import io.ktor.client.plugins.HttpTimeoutKt;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;
import okhttp3.internal._UtilJvmKt;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
final /* synthetic */ class OkHttpEngine$clientCache$1 extends FunctionReferenceImpl implements Function1<HttpTimeoutConfig, OkHttpClient> {
    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        HttpTimeoutConfig httpTimeoutConfig = (HttpTimeoutConfig) obj;
        OkHttpConfig okHttpConfig = ((OkHttpEngine) this.g).j;
        okHttpConfig.getClass();
        OkHttpClient.Builder builderC = ((OkHttpClient) OkHttpEngine.o.getValue()).c();
        builderC.a = new Dispatcher();
        okHttpConfig.a.i(builderC);
        if (httpTimeoutConfig != null) {
            Long l = httpTimeoutConfig.b;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (l != null) {
                long jLongValue = l.longValue();
                Logger logger = HttpTimeoutKt.a;
                if (jLongValue == Long.MAX_VALUE) {
                    jLongValue = 0;
                }
                timeUnit.getClass();
                builderC.w = _UtilJvmKt.b(jLongValue, timeUnit);
            }
            Long l2 = httpTimeoutConfig.c;
            if (l2 != null) {
                long jLongValue2 = l2.longValue();
                Logger logger2 = HttpTimeoutKt.a;
                long j = jLongValue2 == Long.MAX_VALUE ? 0L : jLongValue2;
                timeUnit.getClass();
                builderC.x = _UtilJvmKt.b(j, timeUnit);
                builderC.y = _UtilJvmKt.b(jLongValue2 != Long.MAX_VALUE ? jLongValue2 : 0L, timeUnit);
            }
        }
        return new OkHttpClient(builderC);
    }
}
