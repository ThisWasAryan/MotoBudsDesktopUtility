package io.ktor.client.plugins.compression;

import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.plugins.api.RequestHook;
import io.ktor.util.CaseInsensitiveMap;
import io.ktor.util.ContentEncoder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        ClientPluginBuilder clientPluginBuilder = (ClientPluginBuilder) obj;
        Logger logger = ContentEncodingKt.a;
        clientPluginBuilder.getClass();
        ContentEncodingConfig contentEncodingConfig = (ContentEncodingConfig) clientPluginBuilder.b;
        CaseInsensitiveMap caseInsensitiveMap = contentEncodingConfig.a;
        CaseInsensitiveMap caseInsensitiveMap2 = contentEncodingConfig.b;
        ContentEncodingConfig.Mode mode = contentEncodingConfig.c;
        StringBuilder sb = new StringBuilder();
        for (ContentEncoder contentEncoder : caseInsensitiveMap.values()) {
            if (sb.length() > 0) {
                sb.append(',');
            }
            sb.append(contentEncoder.getName());
            Float f = (Float) caseInsensitiveMap2.get(contentEncoder.getName());
            if (f != null) {
                float fFloatValue = f.floatValue();
                double d = fFloatValue;
                if (0.0d > d || d > 1.0d) {
                    throw new IllegalStateException(("Invalid quality value: " + fFloatValue + " for encoder: " + contentEncoder).toString());
                }
                sb.append(";q=".concat(StringsKt.a0(5, String.valueOf(fFloatValue))));
            }
        }
        clientPluginBuilder.a(RequestHook.a, new ContentEncodingKt$ContentEncoding$2$1(mode, sb.toString(), null));
        clientPluginBuilder.a(AfterRenderHook.a, new ContentEncodingKt$ContentEncoding$2$2(mode, clientPluginBuilder, caseInsensitiveMap, null));
        clientPluginBuilder.a(ReceiveStateHook.a, new ContentEncodingKt$ContentEncoding$2$3(mode, caseInsensitiveMap, null));
        return Unit.a;
    }
}
