package io.ktor.websocket;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineName;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-websockets"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DefaultWebSocketSessionKt {
    public static final Logger a = LoggerFactory.b("io.ktor.websocket.WebSocket");
    public static final CoroutineName b = new CoroutineName("ws-incoming-processor");
    public static final CoroutineName c = new CoroutineName("ws-outgoing-processor");
    public static final CloseReason d;

    static {
        CloseReason.Codes.Companion companion = CloseReason.Codes.g;
        d = new CloseReason((short) 1000, "OK");
        String property = System.getProperty("io.ktor.websocket.outgoingChannelCapacity");
        Integer numValueOf = property != null ? Integer.valueOf(Integer.parseInt(property)) : null;
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            ChannelOverflow[] channelOverflowArr = ChannelOverflow.f;
            new ChannelConfig(iIntValue);
        }
    }
}
