package androidx.collection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004"}, d2 = {"Landroidx/collection/OrderedScatterSet;", "E", "", "Landroidx/collection/MutableOrderedScatterSet;", "collection"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class OrderedScatterSet<E> {
    public long[] a;
    public Object[] b;
    public long[] c;
    public int d;
    public int e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [int] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [int] */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1, types: [int] */
    /* JADX WARN: Type inference failed for: r19v3 */
    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        long j;
        int iNumberOfTrailingZeros;
        boolean z5 = true;
        if (obj == this) {
            return true;
        }
        boolean z6 = false;
        if (!(obj instanceof OrderedScatterSet)) {
            return false;
        }
        OrderedScatterSet orderedScatterSet = (OrderedScatterSet) obj;
        Object[] objArr = this.b;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i2 = 0;
        while (true) {
            long j2 = jArr[i2];
            long j3 = -9187201950435737472L;
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8;
                int i4 = 8 - ((~(i2 - length)) >>> 31);
                for (?? r14 = z6; r14 < i4; r14++) {
                    if ((255 & j2) < 128) {
                        Object obj2 = objArr[(i2 << 3) + r14];
                        int iHashCode = (obj2 != null ? obj2.hashCode() : z6) * (-862048943);
                        int i5 = iHashCode ^ (iHashCode << 16);
                        z3 = z5;
                        int i6 = i5 & 127;
                        z4 = z6;
                        int i7 = orderedScatterSet.e;
                        int i8 = (i5 >>> 7) & i7;
                        ?? r19 = z4;
                        while (true) {
                            long[] jArr2 = orderedScatterSet.a;
                            int i9 = i8 >> 3;
                            j = j3;
                            int i10 = (i8 & 7) << 3;
                            long j4 = (jArr2[i9] >>> i10) | ((jArr2[i9 + 1] << (64 - i10)) & ((-i10) >> 63));
                            i = i3;
                            long j5 = j4 ^ (((long) i6) * 72340172838076673L);
                            for (long j6 = (~j5) & (j5 - 72340172838076673L) & j; j6 != 0; j6 &= j6 - 1) {
                                iNumberOfTrailingZeros = (i8 + (Long.numberOfTrailingZeros(j6) >> 3)) & i7;
                                if (Intrinsics.a(orderedScatterSet.b[iNumberOfTrailingZeros], obj2)) {
                                    break;
                                }
                            }
                            if ((j4 & ((~j4) << 6) & j) != 0) {
                                iNumberOfTrailingZeros = -1;
                                break;
                            }
                            int i11 = r19 + 8;
                            i8 = (i8 + i11) & i7;
                            i3 = i;
                            j3 = j;
                            r19 = i11;
                        }
                        if (!(iNumberOfTrailingZeros >= 0 ? z3 : z4)) {
                            return z4;
                        }
                    } else {
                        z3 = z5;
                        z4 = z6;
                        i = i3;
                        j = j3;
                    }
                    j2 >>= i;
                    i3 = i;
                    z5 = z3;
                    z6 = z4;
                    j3 = j;
                }
                z = z5;
                z2 = z6;
                if (i4 != i3) {
                    return z;
                }
            } else {
                z = z5;
                z2 = z6;
            }
            if (i2 == length) {
                return z;
            }
            i2++;
            z5 = z;
            z6 = z2;
        }
    }

    public final int hashCode() {
        int iHashCode = (this.e * 31) + 0;
        Object[] objArr = this.b;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            Object obj = objArr[(i << 3) + i3];
                            if (!Intrinsics.a(obj, this)) {
                                iHashCode += obj != null ? obj.hashCode() : 0;
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        return iHashCode;
                    }
                }
                if (i != length) {
                    i++;
                }
            }
        }
        return iHashCode;
    }

    public final String toString() {
        Function1<Object, CharSequence> function1 = new Function1<Object, CharSequence>() { // from class: androidx.collection.OrderedScatterSet.toString.1
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                return obj == OrderedScatterSet.this ? "(this)" : String.valueOf(obj);
            }
        };
        StringBuilder sb = new StringBuilder("[");
        Object[] objArr = this.b;
        long[] jArr = this.c;
        int i = this.d;
        int i2 = 0;
        while (i != Integer.MAX_VALUE) {
            int i3 = (int) ((jArr[i] >> 31) & 2147483647L);
            Object obj = objArr[i];
            if (i2 == -1) {
                sb.append((CharSequence) "...");
                return sb.toString();
            }
            if (i2 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append((CharSequence) function1.i(obj));
            i2++;
            i = i3;
        }
        sb.append((CharSequence) "]");
        return sb.toString();
    }
}
