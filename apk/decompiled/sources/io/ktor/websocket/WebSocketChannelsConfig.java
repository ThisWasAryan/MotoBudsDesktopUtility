package io.ktor.websocket;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/websocket/WebSocketChannelsConfig;", "", "Companion", "ktor-websockets"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class WebSocketChannelsConfig {
    public ChannelConfig a;
    public ChannelConfig b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/websocket/WebSocketChannelsConfig$Companion;", "", "ktor-websockets"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        WebSocketChannelsConfig webSocketChannelsConfig = new WebSocketChannelsConfig();
        ChannelConfig channelConfig = ChannelConfig.b;
        webSocketChannelsConfig.a = channelConfig;
        webSocketChannelsConfig.b = channelConfig;
    }

    public WebSocketChannelsConfig() {
        ChannelConfig channelConfig = ChannelConfig.b;
        ChannelConfig channelConfig2 = ChannelConfig.b;
        this.a = channelConfig2;
        this.b = channelConfig2;
    }
}
