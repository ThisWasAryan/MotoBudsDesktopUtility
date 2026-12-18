package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TextLayoutStateKt {
    public static final long a(long j, Rect rect) {
        float fD = Offset.d(j);
        float fD2 = rect.a;
        if (fD >= fD2) {
            float fD3 = Offset.d(j);
            fD2 = rect.c;
            if (fD3 <= fD2) {
                fD2 = Offset.d(j);
            }
        }
        float fE = Offset.e(j);
        float fE2 = rect.b;
        if (fE >= fE2) {
            float fE3 = Offset.e(j);
            fE2 = rect.d;
            if (fE3 <= fE2) {
                fE2 = Offset.e(j);
            }
        }
        return OffsetKt.a(fD2, fE2);
    }

    public static final long b(TextLayoutState textLayoutState, long j) {
        Offset offset;
        LayoutCoordinates layoutCoordinatesD = textLayoutState.d();
        if (layoutCoordinatesD != null) {
            LayoutCoordinates layoutCoordinates = (LayoutCoordinates) textLayoutState.f.getF();
            if (layoutCoordinates != null) {
                offset = new Offset((layoutCoordinatesD.p() && layoutCoordinates.p()) ? layoutCoordinatesD.j(layoutCoordinates, j) : j);
            } else {
                offset = null;
            }
            if (offset != null) {
                return offset.a;
            }
        }
        return j;
    }
}
