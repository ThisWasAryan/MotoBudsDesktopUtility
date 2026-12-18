package okio.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import defpackage.wa;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import okio.ByteString;
import okio.Options;
import okio.Segment;
import okio.SegmentedByteString;

/* JADX INFO: renamed from: okio.internal.-Buffer, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"okio"}, k = 2, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@JvmName
@SourceDebugExtension
public final class Buffer {
    public static final byte[] a;
    public static final long[] b;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(Charsets.a);
        bytes.getClass();
        a = bytes;
        b = new long[]{-1, 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, 9999999999L, 99999999999L, 999999999999L, 9999999999999L, 99999999999999L, 999999999999999L, 9999999999999999L, 99999999999999999L, 999999999999999999L, Long.MAX_VALUE};
    }

    public static final long a(okio.Buffer buffer, ByteString byteString, long j, long j2, int i) {
        Segment segment;
        long j3 = j;
        long j4 = j2;
        byteString.getClass();
        long j5 = i;
        SegmentedByteString.b(byteString.d(), 0L, j5);
        if (i <= 0) {
            j.x("byteCount == 0");
            return 0L;
        }
        if (j3 < 0) {
            j.v(e3.f(j3, "fromIndex < 0: "));
            return 0L;
        }
        if (j3 > j4) {
            StringBuilder sbI = wa.i(j3, "fromIndex > toIndex: ", " > ");
            sbI.append(j4);
            throw new IllegalArgumentException(sbI.toString().toString());
        }
        long j6 = buffer.g;
        if (j4 > j6) {
            j4 = j6;
        }
        if (j3 == j4 || (segment = buffer.f) == null) {
            return -1L;
        }
        long j7 = 0;
        if (j6 - j3 < j3) {
            while (j6 > j3) {
                segment = segment.g;
                segment.getClass();
                j6 -= (long) (segment.c - segment.b);
            }
            byte[] f = byteString.getF();
            byte b2 = f[0];
            long jMin = Math.min(j4, (buffer.g - j5) + 1);
            while (j6 < jMin) {
                byte[] bArr = segment.a;
                int iMin = (int) Math.min(segment.c, (((long) segment.b) + jMin) - j6);
                for (int i2 = (int) ((((long) segment.b) + j3) - j6); i2 < iMin; i2++) {
                    if (bArr[i2] == b2 && b(segment, i2 + 1, f, 1, i)) {
                        return ((long) (i2 - segment.b)) + j6;
                    }
                }
                j6 += (long) (segment.c - segment.b);
                segment = segment.f;
                segment.getClass();
                j3 = j6;
            }
            return -1L;
        }
        while (true) {
            long j8 = j7 + ((long) (segment.c - segment.b));
            if (j8 > j3) {
                break;
            }
            segment = segment.f;
            segment.getClass();
            j7 = j8;
        }
        byte[] f2 = byteString.getF();
        byte b3 = f2[0];
        long jMin2 = Math.min(j4, (buffer.g - j5) + 1);
        while (j7 < jMin2) {
            byte[] bArr2 = segment.a;
            int iMin2 = (int) Math.min(segment.c, (((long) segment.b) + jMin2) - j7);
            for (int i3 = (int) ((((long) segment.b) + j3) - j7); i3 < iMin2; i3++) {
                if (bArr2[i3] == b3 && b(segment, i3 + 1, f2, 1, i)) {
                    return ((long) (i3 - segment.b)) + j7;
                }
            }
            j7 += (long) (segment.c - segment.b);
            segment = segment.f;
            segment.getClass();
            j3 = j7;
        }
        return -1L;
    }

    public static final boolean b(Segment segment, int i, byte[] bArr, int i2, int i3) {
        int i4 = segment.c;
        byte[] bArr2 = segment.a;
        while (i2 < i3) {
            if (i == i4) {
                segment = segment.f;
                segment.getClass();
                byte[] bArr3 = segment.a;
                bArr2 = bArr3;
                i = segment.b;
                i4 = segment.c;
            }
            if (bArr2[i] != bArr[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public static final String c(okio.Buffer buffer, long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (buffer.f(j2) == 13) {
                String strO = buffer.O(j2, Charsets.a);
                buffer.skip(2L);
                return strO;
            }
        }
        String strO2 = buffer.O(j, Charsets.a);
        buffer.skip(1L);
        return strO2;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00a1 A[LOOP:0: B:8:0x001c->B:49:0x00a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0 A[SYNTHETIC] */
    public static final int d(okio.Buffer buffer, Options options, boolean z) {
        int i;
        int i2;
        int i3;
        Segment segment;
        int i4;
        options.getClass();
        Segment segment2 = buffer.f;
        if (segment2 == null) {
            return z ? -2 : -1;
        }
        byte[] bArr = segment2.a;
        int i5 = segment2.b;
        int i6 = segment2.c;
        int[] iArr = options.g;
        Segment segment3 = segment2;
        int i7 = -1;
        int i8 = 0;
        loop0: while (true) {
            int i9 = i8 + 1;
            int i10 = iArr[i8];
            int i11 = i8 + 2;
            int i12 = iArr[i9];
            if (i12 != -1) {
                i7 = i12;
            }
            if (segment3 == null) {
                break;
            }
            if (i10 >= 0) {
                int i13 = i5 + 1;
                int i14 = bArr[i5] & 255;
                int i15 = i11 + i10;
                while (i11 != i15) {
                    if (i14 == iArr[i11]) {
                        i = iArr[i11 + i10];
                        if (i13 == i6) {
                            segment3 = segment3.f;
                            segment3.getClass();
                            int i16 = segment3.b;
                            byte[] bArr2 = segment3.a;
                            i2 = segment3.c;
                            if (segment3 == segment2) {
                                i3 = i16;
                                bArr = bArr2;
                                segment3 = null;
                            } else {
                                i3 = i16;
                                bArr = bArr2;
                            }
                        } else {
                            i2 = i6;
                            i3 = i13;
                        }
                        if (i >= 0) {
                            return i;
                        }
                        int i17 = i2;
                        i8 = -i;
                        i5 = i3;
                        i6 = i17;
                    } else {
                        i11++;
                    }
                }
                return i7;
            }
            int i18 = (i10 * (-1)) + i11;
            while (true) {
                int i19 = i5 + 1;
                int i20 = i11 + 1;
                if ((bArr[i5] & 255) == iArr[i11]) {
                    boolean z2 = i20 == i18;
                    if (i19 == i6) {
                        segment3.getClass();
                        Segment segment4 = segment3.f;
                        segment4.getClass();
                        i3 = segment4.b;
                        byte[] bArr3 = segment4.a;
                        i4 = segment4.c;
                        if (segment4 != segment2) {
                            segment = segment4;
                            bArr = bArr3;
                        } else {
                            if (!z2) {
                                break loop0;
                            }
                            bArr = bArr3;
                            segment = null;
                        }
                    } else {
                        segment = segment3;
                        i4 = i6;
                        i3 = i19;
                    }
                    if (z2) {
                        i = iArr[i20];
                        int i21 = i4;
                        segment3 = segment;
                        i2 = i21;
                        break;
                    }
                    i5 = i3;
                    i6 = i4;
                    segment3 = segment;
                    i11 = i20;
                }
                return i7;
            }
            if (i >= 0) {
                return i;
            }
            int i110 = i2;
            i8 = -i;
            i5 = i3;
            i6 = i110;
        }
        if (z) {
            return -2;
        }
        return i7;
    }
}
