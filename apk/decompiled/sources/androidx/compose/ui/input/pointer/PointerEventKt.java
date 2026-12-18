package androidx.compose.ui.input.pointer;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class PointerEventKt {
    public static final boolean a(PointerInputChange pointerInputChange) {
        return !pointerInputChange.h && pointerInputChange.d;
    }

    public static final boolean b(PointerInputChange pointerInputChange) {
        return (pointerInputChange.b() || !pointerInputChange.h || pointerInputChange.d) ? false : true;
    }

    public static final boolean c(PointerInputChange pointerInputChange) {
        return pointerInputChange.h && !pointerInputChange.d;
    }

    public static final boolean d(PointerInputChange pointerInputChange, long j) {
        long j2 = pointerInputChange.c;
        float fD = Offset.d(j2);
        float fE = Offset.e(j2);
        return fD < 0.0f || fD > ((float) ((int) (j >> 32))) || fE < 0.0f || fE > ((float) ((int) (j & 4294967295L)));
    }

    public static final boolean e(PointerInputChange pointerInputChange, long j, long j2) {
        if (pointerInputChange.i != 1) {
            return d(pointerInputChange, j);
        }
        long j3 = pointerInputChange.c;
        float fD = Offset.d(j3);
        float fE = Offset.e(j3);
        return fD < (-Size.d(j2)) || fD > Size.d(j2) + ((float) ((int) (j >> 32))) || fE < (-Size.b(j2)) || fE > Size.b(j2) + ((float) ((int) (j & 4294967295L)));
    }

    public static final long f(PointerInputChange pointerInputChange, boolean z) {
        return (z || !pointerInputChange.b()) ? Offset.f(pointerInputChange.c, pointerInputChange.g) : Offset.b;
    }
}
