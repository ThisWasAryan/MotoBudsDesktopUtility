package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class LazyLayoutItemProviderKt {
    public static final int a(int i, LazyLayoutItemProvider lazyLayoutItemProvider, Object obj) {
        int iC;
        return (obj == null || lazyLayoutItemProvider.b() == 0 || (i < lazyLayoutItemProvider.b() && obj.equals(lazyLayoutItemProvider.d(i))) || (iC = lazyLayoutItemProvider.c(obj)) == -1) ? i : iC;
    }
}
