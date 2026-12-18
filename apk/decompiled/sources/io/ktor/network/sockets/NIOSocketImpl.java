package io.ktor.network.sockets;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.nio.channels.ByteChannel;
import java.nio.channels.SelectableChannel;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b \u0018\u0000*\u000e\b\u0000\u0010\u0003 \u0001*\u00020\u0001*\u00020\u00022\u00020\u00042\u00020\u0005¨\u0006\u0006"}, d2 = {"Lio/ktor/network/sockets/NIOSocketImpl;", "Ljava/nio/channels/ByteChannel;", "Ljava/nio/channels/SelectableChannel;", "S", "Lio/ktor/network/sockets/ReadWriteSocket;", "Lio/ktor/network/sockets/SocketBase;", "ktor-network"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public abstract class NIOSocketImpl<S extends SelectableChannel & ByteChannel> extends SocketBase implements ReadWriteSocket {
    /* JADX WARN: Code restructure failed: missing block: B:8:?, code lost:
    
        throw null;
     */
    @Override // io.ktor.network.sockets.SocketBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Throwable e() {
        /*
            r2 = this;
            r0 = 0
            java.nio.channels.SelectableChannel r1 = r2.i()     // Catch: java.lang.Throwable -> Lc
            r1.close()     // Catch: java.lang.Throwable -> Lc
            super.close()     // Catch: java.lang.Throwable -> Lc
            throw r0
        Lc:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.NIOSocketImpl.e():java.lang.Throwable");
    }

    public SelectableChannel i() {
        return null;
    }
}
