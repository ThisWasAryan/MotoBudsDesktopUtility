package io.ktor.client.network.sockets;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.IOException;
import java.net.ConnectException;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/network/sockets/ConnectTimeoutException;", "Ljava/net/ConnectException;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class ConnectTimeoutException extends ConnectException {
    public final IOException f;

    public ConnectTimeoutException(String str, IOException iOException) {
        super(str);
        this.f = iOException;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f;
    }
}
