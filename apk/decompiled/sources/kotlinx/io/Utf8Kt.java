package kotlinx.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.io.internal._Utf8Kt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-io-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class Utf8Kt {
    public static final String a(Buffer buffer, long j) throws EOFException {
        if (j == 0) {
            return "";
        }
        Segment segment = buffer.f;
        if (segment == null) {
            j.m("Unreacheable");
            return null;
        }
        if (segment.b() < j) {
            byte[] bArrC = SourcesKt.c(buffer, (int) j);
            return _Utf8Kt.a(bArrC, 0, bArrC.length);
        }
        byte[] bArr = segment.a;
        int i = segment.b;
        String strA = _Utf8Kt.a(bArr, i, Math.min(segment.c, ((int) j) + i));
        buffer.skip(j);
        return strA;
    }

    public static final int b(Buffer buffer) throws EOFException {
        int i;
        int i2;
        int i3;
        buffer.z(1L);
        byte bA = buffer.a(0L);
        if ((bA & 128) == 0) {
            i = bA & 127;
            i3 = 0;
            i2 = 1;
        } else if ((bA & 224) == 192) {
            i = bA & 31;
            i2 = 2;
            i3 = 128;
        } else if ((bA & 240) == 224) {
            i = bA & 15;
            i2 = 3;
            i3 = 2048;
        } else {
            if ((bA & 248) != 240) {
                buffer.skip(1L);
                return 65533;
            }
            i = bA & 7;
            i2 = 4;
            i3 = 65536;
        }
        long j = i2;
        if (buffer.h < j) {
            StringBuilder sbP = e3.p("size < ", i2, ": ");
            sbP.append(buffer.h);
            sbP.append(" (to read code point prefixed 0x");
            char[] cArr = _UtilKt.a;
            sbP.append(new String(new char[]{cArr[(bA >> 4) & 15], cArr[bA & 15]}));
            sbP.append(')');
            throw new EOFException(sbP.toString());
        }
        for (int i4 = 1; i4 < i2; i4++) {
            long j2 = i4;
            byte bA2 = buffer.a(j2);
            if ((bA2 & 192) != 128) {
                buffer.skip(j2);
                return 65533;
            }
            i = (i << 6) | (bA2 & 63);
        }
        buffer.skip(j);
        if (i > 1114111) {
            return 65533;
        }
        if ((55296 > i || i >= 57344) && i >= i3) {
            return i;
        }
        return 65533;
    }

    public static final String c(Source source) {
        source.getClass();
        source.t(Long.MAX_VALUE);
        return a(source.getH(), source.getH().h);
    }
}
