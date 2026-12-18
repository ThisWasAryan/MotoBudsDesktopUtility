package androidx.compose.ui.geometry;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui-geometry_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class OffsetKt {
    public static final long a(float f, float f2) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        int i = Offset.e;
        return jFloatToRawIntBits;
    }

    public static final boolean b(long j) {
        float fD = Offset.d(j);
        if (Float.isInfinite(fD) || Float.isNaN(fD)) {
            return false;
        }
        float fE = Offset.e(j);
        return (Float.isInfinite(fE) || Float.isNaN(fE)) ? false : true;
    }

    public static final boolean c(long j) {
        int i = Offset.e;
        return j != Offset.d;
    }

    public static final boolean d(long j) {
        int i = Offset.e;
        return j == Offset.d;
    }
}
