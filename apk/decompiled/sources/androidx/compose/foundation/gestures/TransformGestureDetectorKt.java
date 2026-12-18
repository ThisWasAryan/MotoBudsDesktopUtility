package androidx.compose.foundation.gestures;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerInputChange;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TransformGestureDetectorKt {
    public static final float a(long j) {
        if (Offset.d(j) == 0.0f && Offset.e(j) == 0.0f) {
            return 0.0f;
        }
        return ((-((float) Math.atan2(Offset.d(j), Offset.e(j)))) * 180.0f) / 3.1415927f;
    }

    public static final long b(PointerEvent pointerEvent, boolean z) {
        long jG = Offset.b;
        List list = pointerEvent.a;
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            PointerInputChange pointerInputChange = (PointerInputChange) list.get(i2);
            if (pointerInputChange.d && pointerInputChange.h) {
                jG = Offset.g(jG, z ? pointerInputChange.c : pointerInputChange.g);
                i++;
            }
        }
        if (i == 0) {
            return Offset.d;
        }
        float f = i;
        return OffsetKt.a(Offset.d(jG) / f, Offset.e(jG) / f);
    }

    public static final float c(PointerEvent pointerEvent, boolean z) {
        long jB = b(pointerEvent, z);
        float fC = 0.0f;
        if (Offset.b(jB, Offset.d)) {
            return 0.0f;
        }
        List list = pointerEvent.a;
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            PointerInputChange pointerInputChange = (PointerInputChange) list.get(i2);
            if (pointerInputChange.d && pointerInputChange.h) {
                i++;
                fC = Offset.c(Offset.f(z ? pointerInputChange.c : pointerInputChange.g, jB)) + fC;
            }
        }
        return fC / i;
    }

    public static final float d(PointerEvent pointerEvent) {
        List list = pointerEvent.a;
        int size = list.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = 1;
            if (i >= size) {
                break;
            }
            PointerInputChange pointerInputChange = (PointerInputChange) list.get(i);
            if (!pointerInputChange.h || !pointerInputChange.d) {
                i3 = 0;
            }
            i2 += i3;
            i++;
        }
        if (i2 >= 2) {
            long jB = b(pointerEvent, true);
            long jB2 = b(pointerEvent, false);
            int size2 = list.size();
            float f = 0.0f;
            float f2 = 0.0f;
            for (int i4 = 0; i4 < size2; i4++) {
                PointerInputChange pointerInputChange2 = (PointerInputChange) list.get(i4);
                if (pointerInputChange2.d && pointerInputChange2.h) {
                    long j = pointerInputChange2.c;
                    long jF = Offset.f(pointerInputChange2.g, jB2);
                    long jF2 = Offset.f(j, jB);
                    float fA = a(jF2) - a(jF);
                    float fC = Offset.c(Offset.g(jF2, jF)) / 2.0f;
                    if (fA > 180.0f) {
                        fA -= 360.0f;
                    } else if (fA < -180.0f) {
                        fA += 360.0f;
                    }
                    f2 += fA * fC;
                    f += fC;
                }
            }
            if (f != 0.0f) {
                return f2 / f;
            }
        }
        return 0.0f;
    }
}
