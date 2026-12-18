package io.ktor.client.plugins.logging;

import defpackage.g8;
import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.plugins.api.ClientPluginInstance;
import io.ktor.client.plugins.observer.ResponseObserverConfig;
import io.ktor.client.plugins.observer.ResponseObserverKt;
import io.ktor.util.AttributeKey;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        ClientPluginBuilder clientPluginBuilder = (ClientPluginBuilder) obj;
        AttributeKey attributeKey = LoggingKt.a;
        clientPluginBuilder.getClass();
        LoggingConfig loggingConfig = (LoggingConfig) clientPluginBuilder.b;
        loggingConfig.getClass();
        Lazy lazy = LoggerJvmKt.a;
        LoggerJvmKt$DEFAULT$1 loggerJvmKt$DEFAULT$1 = new LoggerJvmKt$DEFAULT$1();
        final LogLevel logLevel = loggingConfig.d;
        ArrayList arrayList = loggingConfig.a;
        ArrayList arrayList2 = loggingConfig.b;
        boolean z = loggingConfig.c == LoggingFormat.g;
        LogBodyFilterKt$BinaryLogBodyFilter$1 logBodyFilterKt$BinaryLogBodyFilter$1 = loggingConfig.e;
        clientPluginBuilder.a(SendHook.a, new LoggingKt$Logging$2$1(z, loggerJvmKt$DEFAULT$1, arrayList, arrayList2, logLevel, clientPluginBuilder, logBodyFilterKt$BinaryLogBodyFilter$1, null));
        clientPluginBuilder.a(ResponseAfterEncodingHook.a, new LoggingKt$Logging$2$2(z, loggerJvmKt$DEFAULT$1, arrayList2, logLevel, logBodyFilterKt$BinaryLogBodyFilter$1, null));
        clientPluginBuilder.a(ResponseHook.a, new LoggingKt$Logging$2$3(z, logLevel, arrayList2, null));
        clientPluginBuilder.a(ReceiveHook.a, new LoggingKt$Logging$2$4(z, logLevel, loggerJvmKt$DEFAULT$1, null));
        Unit unit = Unit.a;
        if (z || !logLevel.h) {
            return unit;
        }
        ClientPlugin clientPlugin = ResponseObserverKt.a;
        clientPlugin.a((ClientPluginInstance) clientPlugin.b(new Function1() { // from class: io.ktor.client.plugins.logging.c
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj2) {
                ResponseObserverConfig responseObserverConfig = (ResponseObserverConfig) obj2;
                AttributeKey attributeKey2 = LoggingKt.a;
                responseObserverConfig.getClass();
                responseObserverConfig.b = new g8(16);
                responseObserverConfig.a = new LoggingKt$Logging$2$responseObserver$1$2(logLevel, null);
                return Unit.a;
            }
        }), clientPluginBuilder.a);
        return unit;
    }
}
