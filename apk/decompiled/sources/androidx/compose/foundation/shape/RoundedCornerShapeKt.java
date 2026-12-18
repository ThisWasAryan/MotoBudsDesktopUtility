package androidx.compose.foundation.shape;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class RoundedCornerShapeKt {
    public static final RoundedCornerShape a = a();

    public static final RoundedCornerShape a() {
        PercentCornerSize percentCornerSize = new PercentCornerSize(50.0f);
        return new RoundedCornerShape(percentCornerSize, percentCornerSize, percentCornerSize, percentCornerSize);
    }

    public static final RoundedCornerShape b(float f) {
        DpCornerSize dpCornerSize = new DpCornerSize(f);
        return new RoundedCornerShape(dpCornerSize, dpCornerSize, dpCornerSize, dpCornerSize);
    }

    public static final RoundedCornerShape c() {
        return new RoundedCornerShape(new DpCornerSize(32.0f), new DpCornerSize(32.0f), new DpCornerSize(0.0f), new DpCornerSize(0.0f));
    }
}
