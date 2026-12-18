package coil3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.request.ImageRequest;
import coil3.request.Options;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class ExtrasKt {
    public static final Object a(ImageRequest imageRequest, Extras.Key key) {
        Object obj = imageRequest.s.a.get(key);
        if (obj != null) {
            return obj;
        }
        Object obj2 = imageRequest.u.n.a.get(key);
        return obj2 == null ? key.a : obj2;
    }

    public static final Object b(Options options, Extras.Key key) {
        Object obj = options.j.a.get(key);
        return obj == null ? key.a : obj;
    }
}
