package io.ktor.websocket;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeReference;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/websocket/WebSocketDeflateExtension;", "Lio/ktor/websocket/WebSocketExtension;", "Lio/ktor/websocket/WebSocketDeflateExtension$Config;", "Config", "Companion", "ktor-websockets"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class WebSocketDeflateExtension implements WebSocketExtension<Config> {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"Lio/ktor/websocket/WebSocketDeflateExtension$Companion;", "Lio/ktor/websocket/WebSocketExtensionFactory;", "Lio/ktor/websocket/WebSocketDeflateExtension$Config;", "Lio/ktor/websocket/WebSocketDeflateExtension;", "ktor-websockets"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion implements WebSocketExtensionFactory<Config, WebSocketDeflateExtension> {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/websocket/WebSocketDeflateExtension$Config;", "", "ktor-websockets"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Config {
    }

    static {
        TypeReference typeReferenceB;
        ClassReference classReferenceA = Reflection.a(WebSocketDeflateExtension.class);
        try {
            typeReferenceB = Reflection.b(WebSocketDeflateExtension.class);
        } catch (Throwable unused) {
            typeReferenceB = null;
        }
        new AttributeKey("WebsocketDeflateExtension", new TypeInfo(classReferenceA, typeReferenceB));
    }

    @Override // io.ktor.websocket.WebSocketExtension
    public final void a(List list) {
        Object next;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.a(((WebSocketExtensionHeader) next).a, "permessage-deflate"));
        if (((WebSocketExtensionHeader) next) != null) {
            throw null;
        }
    }

    @Override // io.ktor.websocket.WebSocketExtension
    public final Frame b(Frame frame) {
        frame.getClass();
        if ((frame instanceof Frame.Text) || (frame instanceof Frame.Binary)) {
            throw null;
        }
        return frame;
    }

    @Override // io.ktor.websocket.WebSocketExtension
    public final Frame c(Frame frame) {
        frame.getClass();
        if (frame.e) {
            boolean z = frame instanceof Frame.Text;
        }
        throw null;
    }
}
