package io.ktor.websocket;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlinx.coroutines.CoroutineName;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-websockets"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class PingPongKt {
    public static final CoroutineName a = new CoroutineName("ws-ponger");

    static {
        new CoroutineName("ws-pinger");
    }
}
