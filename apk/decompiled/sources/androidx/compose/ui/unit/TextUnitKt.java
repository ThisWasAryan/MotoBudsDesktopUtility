package androidx.compose.ui.unit;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui-unit_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TextUnitKt {
    public static final long a(double d) {
        return d((float) d, 4294967296L);
    }

    public static final long b(int i) {
        return d(i, 4294967296L);
    }

    public static final boolean c(long j) {
        TextUnitType[] textUnitTypeArr = TextUnit.b;
        return (j & 1095216660480L) == 0;
    }

    public static final long d(float f, long j) {
        long jFloatToIntBits = j | (((long) Float.floatToIntBits(f)) & 4294967295L);
        TextUnitType[] textUnitTypeArr = TextUnit.b;
        return jFloatToIntBits;
    }
}
