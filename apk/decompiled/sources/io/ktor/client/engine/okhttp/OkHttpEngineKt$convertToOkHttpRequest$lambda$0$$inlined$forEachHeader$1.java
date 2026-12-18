package io.ktor.client.engine.okhttp;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.internal._HeadersCommonKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class OkHttpEngineKt$convertToOkHttpRequest$lambda$0$$inlined$forEachHeader$1 implements Function2<String, String, Unit> {
    public final /* synthetic */ boolean f;
    public final /* synthetic */ Request.Builder g;

    public OkHttpEngineKt$convertToOkHttpRequest$lambda$0$$inlined$forEachHeader$1(boolean z, Request.Builder builder) {
        this.f = z;
        this.g = builder;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        str.getClass();
        str2.getClass();
        if (!this.f || !str.equals("Content-Length")) {
            Headers.Builder builder = this.g.c;
            builder.getClass();
            str.getClass();
            str2.getClass();
            _HeadersCommonKt.b(str);
            _HeadersCommonKt.c(str2, str);
            _HeadersCommonKt.a(builder, str, str2);
        }
        return Unit.a;
    }
}
