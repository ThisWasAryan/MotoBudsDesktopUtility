package io.ktor.client.plugins.contentnegotiation;

import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.plugins.api.TransformRequestBodyHook;
import io.ktor.client.plugins.api.TransformResponseBodyHook;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        ClientPluginBuilder clientPluginBuilder = (ClientPluginBuilder) obj;
        Logger logger = ContentNegotiationKt.a;
        clientPluginBuilder.getClass();
        ContentNegotiationConfig contentNegotiationConfig = (ContentNegotiationConfig) clientPluginBuilder.b;
        ArrayList arrayList = contentNegotiationConfig.b;
        LinkedHashSet linkedHashSet = contentNegotiationConfig.a;
        clientPluginBuilder.a(TransformRequestBodyHook.a, new ContentNegotiationKt$ContentNegotiation$2$1(clientPluginBuilder, arrayList, linkedHashSet, null));
        clientPluginBuilder.a(TransformResponseBodyHook.a, new ContentNegotiationKt$ContentNegotiation$2$2(clientPluginBuilder, arrayList, linkedHashSet, null));
        return Unit.a;
    }
}
