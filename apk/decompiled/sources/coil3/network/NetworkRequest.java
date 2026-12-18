package coil3.network;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/network/NetworkRequest;", "", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class NetworkRequest {
    public final String a;
    public final String b;
    public final NetworkHeaders c;
    public final NetworkRequestBody d;

    public NetworkRequest(String str, String str2, NetworkHeaders networkHeaders, NetworkRequestBody networkRequestBody) {
        this.a = str;
        this.b = str2;
        this.c = networkHeaders;
        this.d = networkRequestBody;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NetworkRequest)) {
            return false;
        }
        NetworkRequest networkRequest = (NetworkRequest) obj;
        return this.a.equals(networkRequest.a) && Intrinsics.a(this.b, networkRequest.b) && this.c.equals(networkRequest.c) && Intrinsics.a(this.d, networkRequest.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.a.hashCode() + l.e(this.b, this.a.hashCode() * 31, 31)) * 31;
        NetworkRequestBody networkRequestBody = this.d;
        return iHashCode + (networkRequestBody == null ? 0 : networkRequestBody.hashCode());
    }

    public final String toString() {
        return "NetworkRequest(url=" + this.a + ", method=" + this.b + ", headers=" + this.c + ", body=" + this.d + ')';
    }
}
