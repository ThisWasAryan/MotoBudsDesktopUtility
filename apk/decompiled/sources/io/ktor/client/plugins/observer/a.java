package io.ktor.client.plugins.observer;

import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        ClientPluginBuilder clientPluginBuilder = (ClientPluginBuilder) obj;
        ClientPlugin clientPlugin = ResponseObserverKt.a;
        clientPluginBuilder.getClass();
        ResponseObserverConfig responseObserverConfig = (ResponseObserverConfig) clientPluginBuilder.b;
        clientPluginBuilder.a(AfterReceiveHook.a, new ResponseObserverKt$ResponseObserver$2$1(responseObserverConfig.b, clientPluginBuilder, responseObserverConfig.a, null));
        return Unit.a;
    }
}
