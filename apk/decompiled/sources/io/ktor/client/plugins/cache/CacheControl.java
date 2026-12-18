package io.ktor.client.plugins.cache;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.http.HeaderValue;
import kotlin.Metadata;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/cache/CacheControl;", "", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class CacheControl {
    public static final HeaderValue a;
    public static final HeaderValue b;
    public static final HeaderValue c;
    public static final HeaderValue d;
    public static final HeaderValue e;

    static {
        EmptyList emptyList = EmptyList.f;
        a = new HeaderValue("no-store", emptyList);
        b = new HeaderValue("no-cache", emptyList);
        c = new HeaderValue("private", emptyList);
        d = new HeaderValue("only-if-cached", emptyList);
        e = new HeaderValue("must-revalidate", emptyList);
    }
}
