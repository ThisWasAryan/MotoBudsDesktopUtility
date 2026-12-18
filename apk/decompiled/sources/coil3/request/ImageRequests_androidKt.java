package coil3.request;

import android.graphics.Bitmap;
import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.Extras;
import coil3.ExtrasKt;
import coil3.transition.Transition;
import coil3.util.Utils_androidKt;
import kotlin.Metadata;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class ImageRequests_androidKt {
    public static final Extras.Key a = new Extras.Key(EmptyList.f);
    public static final Extras.Key b = new Extras.Key(Transition.Factory.a);
    public static final Extras.Key c = new Extras.Key(Utils_androidKt.b);
    public static final Extras.Key d = new Extras.Key(null);
    public static final Extras.Key e;
    public static final Extras.Key f;
    public static final Extras.Key g;
    public static final Extras.Key h;
    public static final Extras.Key i;

    static {
        Boolean bool = Boolean.TRUE;
        e = new Extras.Key(bool);
        f = new Extras.Key(null);
        g = new Extras.Key(bool);
        h = new Extras.Key(bool);
        i = new Extras.Key(Boolean.FALSE);
    }

    public static final Bitmap.Config a(Options options) {
        return (Bitmap.Config) ExtrasKt.b(options, c);
    }
}
