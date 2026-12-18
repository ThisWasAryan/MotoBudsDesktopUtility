package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.TextLayoutResult;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text/TextLayoutResultProxy;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TextLayoutResultProxy {
    public final TextLayoutResult a;
    public LayoutCoordinates b;
    public LayoutCoordinates c;

    public TextLayoutResultProxy(TextLayoutResult textLayoutResult) {
        this.a = textLayoutResult;
    }

    public final long a(long j) {
        Rect rectR;
        LayoutCoordinates layoutCoordinates = this.b;
        Rect rect = Rect.e;
        if (layoutCoordinates != null) {
            if (layoutCoordinates.p()) {
                LayoutCoordinates layoutCoordinates2 = this.c;
                rectR = layoutCoordinates2 != null ? layoutCoordinates2.r(layoutCoordinates, true) : null;
            } else {
                rectR = rect;
            }
            if (rectR != null) {
                rect = rectR;
            }
        }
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

    public final int b(long j, boolean z) {
        if (z) {
            j = a(j);
        }
        return this.a.b.b(d(j));
    }

    public final boolean c(long j) {
        long jD = d(a(j));
        float fE = Offset.e(jD);
        TextLayoutResult textLayoutResult = this.a;
        int iH = textLayoutResult.h(fE);
        return Offset.d(jD) >= textLayoutResult.i(iH) && Offset.d(jD) <= textLayoutResult.j(iH);
    }

    public final long d(long j) {
        LayoutCoordinates layoutCoordinates;
        LayoutCoordinates layoutCoordinates2 = this.b;
        if (layoutCoordinates2 != null) {
            if (!layoutCoordinates2.p()) {
                layoutCoordinates2 = null;
            }
            if (layoutCoordinates2 != null && (layoutCoordinates = this.c) != null) {
                LayoutCoordinates layoutCoordinates3 = layoutCoordinates.p() ? layoutCoordinates : null;
                if (layoutCoordinates3 != null) {
                    return layoutCoordinates2.j(layoutCoordinates3, j);
                }
            }
        }
        return j;
    }

    public final long e(long j) {
        LayoutCoordinates layoutCoordinates;
        LayoutCoordinates layoutCoordinates2 = this.b;
        if (layoutCoordinates2 != null) {
            if (!layoutCoordinates2.p()) {
                layoutCoordinates2 = null;
            }
            if (layoutCoordinates2 != null && (layoutCoordinates = this.c) != null) {
                LayoutCoordinates layoutCoordinates3 = layoutCoordinates.p() ? layoutCoordinates : null;
                if (layoutCoordinates3 != null) {
                    return layoutCoordinates3.j(layoutCoordinates2, j);
                }
            }
        }
        return j;
    }
}
