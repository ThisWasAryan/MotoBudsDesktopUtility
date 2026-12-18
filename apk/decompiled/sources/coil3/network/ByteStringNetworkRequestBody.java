package coil3.network;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0083@\u0018\u00002\u00020\u0001\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0004"}, d2 = {"Lcoil3/network/ByteStringNetworkRequestBody;", "Lcoil3/network/NetworkRequestBody;", "bytes", "Lokio/ByteString;", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@JvmInline
final class ByteStringNetworkRequestBody implements NetworkRequestBody {
    public final boolean equals(Object obj) {
        return (obj instanceof ByteStringNetworkRequestBody) && Intrinsics.a(null, null);
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        return "ByteStringNetworkRequestBody(bytes=null)";
    }

    @Override // coil3.network.NetworkRequestBody
    public final void v(Buffer buffer) {
        buffer.g0(null);
        throw null;
    }
}
