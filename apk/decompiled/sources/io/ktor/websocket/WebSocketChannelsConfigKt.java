package io.ktor.websocket;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-websockets"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class WebSocketChannelsConfigKt {
    public static final Channel a(Channel.Factory factory, ChannelConfig channelConfig) {
        factory.getClass();
        channelConfig.getClass();
        int i = channelConfig.a;
        if (i == Integer.MAX_VALUE) {
            return ChannelKt.a(Integer.MAX_VALUE, 6, null);
        }
        ChannelOverflow[] channelOverflowArr = ChannelOverflow.f;
        return ChannelKt.a(i, 4, BufferOverflow.f);
    }
}
