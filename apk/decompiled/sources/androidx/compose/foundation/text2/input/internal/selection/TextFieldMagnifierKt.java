package androidx.compose.foundation.text2.input.internal.selection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.selection.SelectionManagerKt;
import androidx.compose.foundation.text2.input.internal.TextLayoutState;
import androidx.compose.foundation.text2.input.internal.TextLayoutStateKt;
import androidx.compose.foundation.text2.input.internal.TransformedTextFieldState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TextFieldMagnifierKt {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Handle.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static final long a(TransformedTextFieldState transformedTextFieldState, TextFieldSelectionState textFieldSelectionState, TextLayoutState textLayoutState, long j) {
        long j2;
        long jN = textFieldSelectionState.n();
        if (OffsetKt.d(jN) || transformedTextFieldState.c().length() == 0) {
            return Offset.d;
        }
        long g = transformedTextFieldState.c().getG();
        Handle handleM = textFieldSelectionState.m();
        int i = handleM == null ? -1 : WhenMappings.a[handleM.ordinal()];
        if (i == -1) {
            return Offset.d;
        }
        if (i == 1 || i == 2) {
            int i2 = TextRange.c;
            j2 = g >> 32;
        } else {
            if (i != 3) {
                y5.d();
                return 0L;
            }
            int i3 = TextRange.c;
            j2 = 4294967295L & g;
        }
        int i4 = (int) j2;
        TextLayoutResult textLayoutResultB = textLayoutState.b();
        if (textLayoutResultB == null) {
            return Offset.d;
        }
        float fD = Offset.d(jN);
        int iG = textLayoutResultB.g(i4);
        float fI = textLayoutResultB.i(iG);
        float fJ = textLayoutResultB.j(iG);
        float fB = RangesKt.b(fD, Math.min(fI, fJ), Math.max(fI, fJ));
        if (Math.abs(fD - fB) > ((int) (j >> 32)) / 2) {
            return Offset.d;
        }
        float fL = textLayoutResultB.l(iG);
        long jA = OffsetKt.a(fB, ((textLayoutResultB.e(iG) - fL) / 2.0f) + fL);
        LayoutCoordinates layoutCoordinatesD = textLayoutState.d();
        Offset offset = null;
        if (layoutCoordinatesD != null) {
            if (!layoutCoordinatesD.p()) {
                layoutCoordinatesD = null;
            }
            if (layoutCoordinatesD != null) {
                jA = TextLayoutStateKt.a(jA, SelectionManagerKt.c(layoutCoordinatesD));
            }
        }
        LayoutCoordinates layoutCoordinatesD2 = textLayoutState.d();
        if (layoutCoordinatesD2 == null) {
            return jA;
        }
        if (!layoutCoordinatesD2.p()) {
            layoutCoordinatesD2 = null;
        }
        if (layoutCoordinatesD2 == null) {
            return jA;
        }
        LayoutCoordinates layoutCoordinates = (LayoutCoordinates) textLayoutState.e.getF();
        if (layoutCoordinates != null) {
            if (!layoutCoordinates.p()) {
                layoutCoordinates = null;
            }
            if (layoutCoordinates != null) {
                offset = new Offset(layoutCoordinates.j(layoutCoordinatesD2, jA));
            }
        }
        return offset != null ? offset.a : jA;
    }
}
