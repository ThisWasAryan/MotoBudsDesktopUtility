package coil3.transform;

import android.graphics.Bitmap;
import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.size.Size;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/transform/Transformation;", "", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public abstract class Transformation {
    public abstract Bitmap a(Bitmap bitmap, Size size);

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof Transformation);
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        return "Transformation(cacheKey=null)";
    }
}
