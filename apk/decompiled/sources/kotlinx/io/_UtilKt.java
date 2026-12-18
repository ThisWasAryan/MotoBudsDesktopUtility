package kotlinx.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.l;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-io-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class _UtilKt {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static final void a(long j, long j2, long j3) {
        if (j2 < 0 || j3 > j) {
            StringBuilder sbI = wa.i(j2, "startIndex (", ") and endIndex (");
            sbI.append(j3);
            sbI.append(") are not within the range [0..size(");
            sbI.append(j);
            sbI.append("))");
            throw new IndexOutOfBoundsException(sbI.toString());
        }
        if (j2 <= j3) {
            return;
        }
        StringBuilder sbI2 = wa.i(j2, "startIndex (", ") > endIndex (");
        sbI2.append(j3);
        sbI2.append(')');
        throw new IllegalArgumentException(sbI2.toString());
    }

    public static final void b(long j, long j2) {
        if (0 > j || j < j2 || j2 < 0) {
            j.x(l.i(j, "))", wa.i(j2, "offset (0) and byteCount (", ") are not within the range [0..size(")));
        }
    }
}
