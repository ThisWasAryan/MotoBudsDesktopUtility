package androidx.compose.ui.input.pointer.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.HistoricalChange;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import defpackage.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\u0011\n\u0002\u0010\u0014\n\u0002\b\u0003*\u0018\b\u0002\u0010\u0002\"\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0012\u0004\u0012\u00020\u00010\u0000*\f\b\u0002\u0010\u0003\"\u00020\u00012\u00020\u0001¨\u0006\u0004"}, d2 = {"", "", "Matrix", "Vector", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class VelocityTrackerKt {
    public static final ParcelableSnapshotMutableState a = SnapshotStateKt.e(Boolean.FALSE, StructuralEqualityPolicy.a);

    public static final void a(VelocityTracker velocityTracker, PointerInputChange pointerInputChange) {
        boolean zBooleanValue = ((Boolean) a.getF()).booleanValue();
        List list = EmptyList.f;
        int i = 0;
        if (zBooleanValue) {
            boolean zA = PointerEventKt.a(pointerInputChange);
            long j = pointerInputChange.b;
            if (zA) {
                velocityTracker.b();
            }
            if (!PointerEventKt.c(pointerInputChange)) {
                ArrayList arrayList = pointerInputChange.k;
                if (arrayList != null) {
                    list = arrayList;
                }
                int size = list.size();
                while (i < size) {
                    HistoricalChange historicalChange = (HistoricalChange) list.get(i);
                    velocityTracker.a(historicalChange.a, historicalChange.c);
                    i++;
                }
                velocityTracker.a(j, pointerInputChange.l);
            }
            if (PointerEventKt.c(pointerInputChange) && j - velocityTracker.d > 40) {
                velocityTracker.b();
            }
            velocityTracker.d = j;
            return;
        }
        boolean zA2 = PointerEventKt.a(pointerInputChange);
        long j2 = pointerInputChange.c;
        if (zA2) {
            velocityTracker.c = j2;
            velocityTracker.b();
        }
        long j3 = pointerInputChange.g;
        ArrayList arrayList2 = pointerInputChange.k;
        if (arrayList2 != null) {
            list = arrayList2;
        }
        int size2 = list.size();
        while (i < size2) {
            HistoricalChange historicalChange2 = (HistoricalChange) list.get(i);
            long jF = Offset.f(historicalChange2.b, j3);
            long j4 = historicalChange2.b;
            long jG = Offset.g(velocityTracker.c, jF);
            velocityTracker.c = jG;
            velocityTracker.a(historicalChange2.a, jG);
            i++;
            j3 = j4;
        }
        long jG2 = Offset.g(velocityTracker.c, Offset.f(j2, j3));
        velocityTracker.c = jG2;
        velocityTracker.a(pointerInputChange.b, jG2);
    }

    public static final float b(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f = 0.0f;
        for (int i = 0; i < length; i++) {
            f += fArr[i] * fArr2[i];
        }
        return f;
    }

    public static final void c(float[] fArr, float[] fArr2, int i, float[] fArr3) {
        if (i == 0) {
            j.x("At least one point must be provided");
            return;
        }
        int i2 = 2 >= i ? i - 1 : 2;
        int i3 = i2 + 1;
        float[][] fArr4 = new float[i3][];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr4[i4] = new float[i];
        }
        for (int i5 = 0; i5 < i; i5++) {
            fArr4[0][i5] = 1.0f;
            for (int i6 = 1; i6 < i3; i6++) {
                fArr4[i6][i5] = fArr4[i6 - 1][i5] * fArr[i5];
            }
        }
        float[][] fArr5 = new float[i3][];
        for (int i7 = 0; i7 < i3; i7++) {
            fArr5[i7] = new float[i];
        }
        float[][] fArr6 = new float[i3][];
        for (int i8 = 0; i8 < i3; i8++) {
            fArr6[i8] = new float[i3];
        }
        int i9 = 0;
        while (i9 < i3) {
            float[] fArr7 = fArr5[i9];
            float[] fArr8 = fArr4[i9];
            for (int i10 = 0; i10 < i; i10++) {
                fArr7[i10] = fArr8[i10];
            }
            for (int i11 = 0; i11 < i9; i11++) {
                float[] fArr9 = fArr5[i11];
                float fB = b(fArr7, fArr9);
                for (int i12 = 0; i12 < i; i12++) {
                    fArr7[i12] = fArr7[i12] - (fArr9[i12] * fB);
                }
            }
            float fSqrt = (float) Math.sqrt(b(fArr7, fArr7));
            if (fSqrt < 1.0E-6f) {
                j.x("Vectors are linearly dependent or zero so no solution. TODO(shepshapard), actually determine what this means");
                return;
            }
            float f = 1.0f / fSqrt;
            for (int i13 = 0; i13 < i; i13++) {
                fArr7[i13] = fArr7[i13] * f;
            }
            float[] fArr10 = fArr6[i9];
            int i14 = 0;
            while (i14 < i3) {
                fArr10[i14] = i14 < i9 ? 0.0f : b(fArr7, fArr4[i14]);
                i14++;
            }
            i9++;
        }
        for (int i15 = i2; -1 < i15; i15--) {
            fArr3[i15] = b(fArr5[i15], fArr2);
            int i16 = i15 + 1;
            if (i16 <= i2) {
                int i17 = i2;
                while (true) {
                    fArr3[i15] = fArr3[i15] - (fArr6[i15][i17] * fArr3[i17]);
                    if (i17 != i16) {
                        i17--;
                    }
                }
            }
            fArr3[i15] = fArr3[i15] / fArr6[i15][i15];
        }
    }
}
