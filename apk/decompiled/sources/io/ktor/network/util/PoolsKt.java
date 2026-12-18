package io.ktor.network.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.utils.io.pool.DirectByteBufferPool;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-network"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class PoolsKt {
    public static final DirectByteBufferPool a;

    static {
        new DirectByteBufferPool(4096, 4096);
        a = new DirectByteBufferPool(2048, 65535);
    }
}
