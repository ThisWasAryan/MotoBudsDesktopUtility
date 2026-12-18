package kotlinx.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-io-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class SegmentKt {
    public static final int a(Segment segment, byte b, int i, int i2) {
        if (i < 0 || i >= segment.b()) {
            j.v(String.valueOf(i));
            return 0;
        }
        if (i > i2 || i2 > segment.b()) {
            j.v(String.valueOf(i2));
            return 0;
        }
        int i3 = segment.b;
        byte[] bArr = segment.a;
        while (i < i2) {
            if (bArr[i3 + i] == b) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final boolean b(Segment segment) {
        segment.getClass();
        return segment.b() == 0;
    }
}
