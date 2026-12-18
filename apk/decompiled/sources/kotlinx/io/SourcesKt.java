package kotlinx.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.l;
import defpackage.wa;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-io-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SourcesKt {
    /* JADX WARN: Code duplicated, block: B:32:0x0082 A[EDGE_INSN: B:32:0x0082->B:64:0x010f BREAK  A[LOOP:2: B:33:0x0086->B:43:0x00bb]] */
    public static long a(Source source, byte b, long j, int i) {
        long j2;
        String strI;
        Segment segment;
        long j3;
        long j4;
        long j5;
        long j6 = (i & 4) != 0 ? Long.MAX_VALUE : j;
        source.getClass();
        long j7 = 0;
        if (0 > j6) {
            if (j6 < 0) {
                j2 = 0;
                strI = l.i(j6, ") should be non negative", wa.i(0L, "startIndex (", ") and endIndex ("));
            } else {
                j2 = 0;
                strI = l.i(j6, "))", wa.i(0L, "startIndex (", ") is not within the range [0..endIndex("));
            }
            j.v(strI);
            return j2;
        }
        if (0 == j6) {
            return -1L;
        }
        long j8 = 0;
        while (j8 < j6 && source.t(1 + j8)) {
            Buffer h = source.getH();
            long jMin = Math.min(j6, source.getH().h);
            h.getClass();
            long jMin2 = Math.min(jMin, h.h);
            _UtilKt.a(h.h, j8, jMin2);
            if (j8 == jMin2 || (segment = h.f) == null) {
                j4 = j7;
                j3 = -1;
                j5 = -1;
            } else {
                j3 = -1;
                long jB = h.h;
                String str = "Check failed.";
                j4 = j7;
                if (jB - j8 < j8) {
                    Segment segment2 = h.g;
                    while (segment2 != null && jB > j8) {
                        jB -= (long) (segment2.c - segment2.b);
                        if (jB <= j8) {
                            break;
                        }
                        segment2 = segment2.g;
                    }
                    if (jB == -1) {
                        j5 = -1;
                        break;
                    }
                    while (true) {
                        if (jMin2 <= jB) {
                            j.m(str);
                            return j4;
                        }
                        segment2.getClass();
                        String str2 = str;
                        int iA = SegmentKt.a(segment2, b, Math.max((int) (j8 - jB), 0), Math.min(segment2.b(), (int) (jMin2 - jB)));
                        if (iA != -1) {
                            j5 = jB + ((long) iA);
                            break;
                        }
                        jB += (long) segment2.b();
                        segment2 = segment2.f;
                        if (segment2 == null || jB >= jMin2) {
                            j5 = -1;
                            break;
                        }
                        str = str2;
                    }
                } else {
                    long jB2 = j4;
                    while (segment != null) {
                        long j9 = ((long) (segment.c - segment.b)) + jB2;
                        if (j9 > j8) {
                            break;
                        }
                        segment = segment.f;
                        jB2 = j9;
                    }
                    if (jB2 == -1) {
                        j5 = -1;
                        break;
                    }
                    while (true) {
                        if (jMin2 <= jB2) {
                            j.m("Check failed.");
                            return j4;
                        }
                        segment.getClass();
                        int iA2 = SegmentKt.a(segment, b, Math.max((int) (j8 - jB2), 0), Math.min(segment.b(), (int) (jMin2 - jB2)));
                        if (iA2 != -1) {
                            j5 = ((long) iA2) + jB2;
                            break;
                        }
                        jB2 += (long) segment.b();
                        segment = segment.f;
                        if (segment == null || jB2 >= jMin2) {
                            j5 = -1;
                            break;
                        }
                    }
                }
            }
            if (j5 != j3) {
                return j5;
            }
            j8 = source.getH().h;
            j7 = j4;
        }
        return -1L;
    }

    public static final byte[] b(Source source) {
        source.getClass();
        return d(source, -1);
    }

    public static final byte[] c(Source source, int i) {
        source.getClass();
        long j = i;
        if (j >= 0) {
            return d(source, i);
        }
        j.v(wa.f(j, "byteCount (", ") < 0"));
        return null;
    }

    public static final byte[] d(Source source, int i) throws EOFException {
        if (i == -1) {
            for (long j = 2147483647L; source.getH().h < 2147483647L && source.t(j); j *= 2) {
            }
            if (source.getH().h >= 2147483647L) {
                throw new IllegalStateException(("Can't create an array of size " + source.getH().h).toString());
            }
            i = (int) source.getH().h;
        } else {
            source.z(i);
        }
        byte[] bArr = new byte[i];
        e(source.getH(), bArr, 0, i);
        return bArr;
    }

    public static final void e(Source source, byte[] bArr, int i, int i2) throws EOFException {
        source.getClass();
        bArr.getClass();
        _UtilKt.a(bArr.length, i, i2);
        int i3 = i;
        while (i3 < i2) {
            int iE0 = source.e0(bArr, i3, i2);
            if (iE0 == -1) {
                throw new EOFException("Source exhausted before reading " + (i2 - i) + " bytes. Only " + iE0 + " bytes were read.");
            }
            i3 += iE0;
        }
    }
}
