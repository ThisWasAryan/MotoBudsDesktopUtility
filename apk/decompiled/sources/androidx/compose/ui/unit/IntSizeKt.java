package androidx.compose.ui.unit;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.SizeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui-unit_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class IntSizeKt {
    public static final long a(int i, int i2) {
        return (((long) i2) & 4294967295L) | (((long) i) << 32);
    }

    public static final long b(long j) {
        return IntOffsetKt.a(((int) (j >> 32)) / 2, ((int) (j & 4294967295L)) / 2);
    }

    public static final long c(long j) {
        return SizeKt.a((int) (j >> 32), (int) (j & 4294967295L));
    }
}
