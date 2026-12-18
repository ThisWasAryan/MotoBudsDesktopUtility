package coil3.network.okhttp.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.Uri;
import coil3.network.NetworkFetcher;
import coil3.util.FetcherServiceLoaderTarget;
import defpackage.p9;
import kotlin.Metadata;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcoil3/network/okhttp/internal/OkHttpNetworkFetcherServiceLoaderTarget;", "Lcoil3/util/FetcherServiceLoaderTarget;", "Lcoil3/Uri;", "<init>", "()V", "coil-network-okhttp"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class OkHttpNetworkFetcherServiceLoaderTarget implements FetcherServiceLoaderTarget<Uri> {
    @Override // coil3.util.FetcherServiceLoaderTarget
    public final NetworkFetcher.Factory a() {
        return new NetworkFetcher.Factory(new p9(8));
    }

    @Override // coil3.util.FetcherServiceLoaderTarget
    public final int b() {
        return 2;
    }

    @Override // coil3.util.FetcherServiceLoaderTarget
    public final ClassReference type() {
        return Reflection.a(Uri.class);
    }
}
