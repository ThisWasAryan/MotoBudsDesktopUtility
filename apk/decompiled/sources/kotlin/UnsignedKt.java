package kotlin;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.jvm.JvmName;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlin-stdlib"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@JvmName
public final class UnsignedKt {
    public static final double a(long j) {
        return ((j >>> 11) * 2048.0d) + (j & 2047);
    }

    public static final String b(long j, int i) {
        if (j >= 0) {
            CharsKt.b(i);
            String string = Long.toString(j, i);
            string.getClass();
            return string;
        }
        long j2 = i;
        long j3 = ((j >>> 1) / j2) << 1;
        long j4 = j - (j3 * j2);
        if (j4 >= j2) {
            j4 -= j2;
            j3++;
        }
        CharsKt.b(i);
        String string2 = Long.toString(j3, i);
        string2.getClass();
        CharsKt.b(i);
        String string3 = Long.toString(j4, i);
        string3.getClass();
        return string2.concat(string3);
    }
}
