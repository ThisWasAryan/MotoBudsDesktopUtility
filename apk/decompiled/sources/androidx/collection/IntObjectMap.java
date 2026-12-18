package androidx.collection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004"}, d2 = {"Landroidx/collection/IntObjectMap;", "V", "", "Landroidx/collection/MutableIntObjectMap;", "collection"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class IntObjectMap<V> {
    public long[] a;
    public int[] b;
    public Object[] c;
    public int d;
    public int e;

    public final Object a(int i) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.d;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j2 = (((long) i3) * 72340172838076673L) ^ j;
            for (long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i5) & i4;
                if (this.b[iNumberOfTrailingZeros] == i) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return this.c[iNumberOfTrailingZeros];
        }
        return null;
    }

    public final boolean equals(Object obj) {
        long[] jArr;
        int[] iArr;
        boolean z;
        long[] jArr2;
        long j;
        long j2;
        int[] iArr2;
        int i;
        if (obj != this) {
            if (obj instanceof IntObjectMap) {
                IntObjectMap intObjectMap = (IntObjectMap) obj;
                if (intObjectMap.e == this.e) {
                    int[] iArr3 = this.b;
                    Object[] objArr = this.c;
                    long[] jArr3 = this.a;
                    int length = jArr3.length - 2;
                    if (length >= 0) {
                        int i2 = 0;
                        while (true) {
                            long j3 = jArr3[i2];
                            char c = 7;
                            long j4 = -9187201950435737472L;
                            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i3 = 8;
                                int i4 = 8 - ((~(i2 - length)) >>> 31);
                                int i5 = 0;
                                while (i5 < i4) {
                                    if ((j3 & 255) < 128) {
                                        int i6 = (i2 << 3) + i5;
                                        int i7 = iArr3[i6];
                                        Object obj2 = objArr[i6];
                                        if (obj2 != null) {
                                            jArr2 = jArr3;
                                            j = j3;
                                            j2 = j4;
                                            iArr2 = iArr3;
                                            if (!obj2.equals(intObjectMap.a(i7))) {
                                                return false;
                                            }
                                        } else {
                                            if (intObjectMap.a(i7) != null) {
                                                return false;
                                            }
                                            int iHashCode = Integer.hashCode(i7) * (-862048943);
                                            int i8 = iHashCode ^ (iHashCode << 16);
                                            int i9 = i8 & 127;
                                            j2 = j4;
                                            int i10 = intObjectMap.d;
                                            int i11 = (i8 >>> 7) & i10;
                                            int i12 = 0;
                                            while (true) {
                                                long[] jArr4 = intObjectMap.a;
                                                int i13 = i11 >> 3;
                                                jArr2 = jArr3;
                                                int i14 = (i11 & 7) << 3;
                                                long j5 = jArr4[i13] >>> i14;
                                                long j6 = jArr4[i13 + 1] << (64 - i14);
                                                iArr2 = iArr3;
                                                int i15 = i11;
                                                long j7 = j5 | (j6 & ((-i14) >> 63));
                                                j = j3;
                                                long j8 = (((long) i9) * 72340172838076673L) ^ j7;
                                                for (long j9 = (j8 - 72340172838076673L) & (~j8) & j2; j9 != 0; j9 &= j9 - 1) {
                                                    int iNumberOfTrailingZeros = (i15 + (Long.numberOfTrailingZeros(j9) >> 3)) & i10;
                                                    if (intObjectMap.b[iNumberOfTrailingZeros] == i7) {
                                                        i = iNumberOfTrailingZeros;
                                                        break;
                                                    }
                                                }
                                                if ((j7 & ((~j7) << 6) & j2) != 0) {
                                                    i = -1;
                                                    break;
                                                }
                                                i12 += 8;
                                                i11 = (i15 + i12) & i10;
                                                iArr3 = iArr2;
                                                jArr3 = jArr2;
                                                j3 = j;
                                            }
                                            if (!(i >= 0)) {
                                                return false;
                                            }
                                        }
                                    } else {
                                        jArr2 = jArr3;
                                        j = j3;
                                        j2 = j4;
                                        iArr2 = iArr3;
                                    }
                                    j3 = j >> i3;
                                    i5++;
                                    c = c;
                                    iArr3 = iArr2;
                                    j4 = j2;
                                    jArr3 = jArr2;
                                    i3 = i3;
                                }
                                jArr = jArr3;
                                int i16 = i3;
                                z = true;
                                iArr = iArr3;
                                if (i4 != i16) {
                                    return true;
                                }
                            } else {
                                jArr = jArr3;
                                iArr = iArr3;
                                z = true;
                            }
                            if (i2 == length) {
                                return z;
                            }
                            i2++;
                            iArr3 = iArr;
                            jArr3 = jArr;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int[] iArr = this.b;
        Object[] objArr = this.c;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i = 0;
        int iHashCode = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        int i5 = iArr[i4];
                        Object obj = objArr[i4];
                        iHashCode += (obj != null ? obj.hashCode() : 0) ^ Integer.hashCode(i5);
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return iHashCode;
                }
            }
            if (i == length) {
                return iHashCode;
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006a A[DONT_INVERT, PHI: r8
  0x006a: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:22:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x006c A[LOOP:0: B:9:0x001e->B:24:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x006f A[EDGE_INSN: B:28:0x006f->B:25:0x006f BREAK  A[LOOP:0: B:9:0x001e->B:24:0x006c], SYNTHETIC] */
    public final String toString() {
        if (this.e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        int[] iArr = this.b;
        Object[] objArr = this.c;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i3 = 8 - ((~(i - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i << 3) + i4;
                            int i6 = iArr[i5];
                            Object obj = objArr[i5];
                            sb.append(i6);
                            sb.append("=");
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            i2++;
                            if (i2 < this.e) {
                                sb.append(", ");
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
