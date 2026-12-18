package okhttp3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import okhttp3.internal.ws.RealWebSocket;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/WebSocketListener;", "", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public abstract class WebSocketListener {
    public void a(RealWebSocket realWebSocket, int i, String str) {
        realWebSocket.getClass();
        str.getClass();
    }

    public void d(RealWebSocket realWebSocket, Exception exc, Response response) {
        realWebSocket.getClass();
    }

    public void f(RealWebSocket realWebSocket, ByteString byteString) {
        byteString.getClass();
    }

    public void e(RealWebSocket realWebSocket, String str) {
    }

    public void h(WebSocket webSocket, Response response) {
    }

    public void b(RealWebSocket realWebSocket, int i, String str) {
    }
}
