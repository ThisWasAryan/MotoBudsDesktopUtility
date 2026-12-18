package io.ktor.client.plugins.websocket;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.websocket.WebSocketExtension;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeReference;
import kotlin.reflect.KTypeProjection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class WebSocketsKt {
    public static final AttributeKey a;
    public static final AttributeKey b;
    public static final Logger c;

    static {
        TypeReference typeReferenceC;
        ClassReference classReferenceA = Reflection.a(List.class);
        TypeReference typeReferenceB = null;
        try {
            typeReferenceC = Reflection.c(List.class, KTypeProjection.Companion.a(Reflection.c(WebSocketExtension.class, KTypeProjection.c)));
        } catch (Throwable unused) {
            typeReferenceC = null;
        }
        a = new AttributeKey("Websocket extensions", new TypeInfo(classReferenceA, typeReferenceC));
        ClassReference classReferenceA2 = Reflection.a(WebSockets.class);
        try {
            typeReferenceB = Reflection.b(WebSockets.class);
        } catch (Throwable unused2) {
        }
        b = new AttributeKey("Websocket plugin config", new TypeInfo(classReferenceA2, typeReferenceB));
        c = LoggerFactory.b("io.ktor.client.plugins.websocket.WebSockets");
    }
}
