package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TextLayoutState;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TextLayoutState {
    public final TextFieldLayoutStateCache a;
    public Function2 b;
    public final TextFieldLayoutStateCache c;
    public final ParcelableSnapshotMutableState d;
    public final ParcelableSnapshotMutableState e;
    public final ParcelableSnapshotMutableState f;
    public final ParcelableSnapshotMutableState g;

    public TextLayoutState() {
        TextFieldLayoutStateCache textFieldLayoutStateCache = new TextFieldLayoutStateCache();
        this.a = textFieldLayoutStateCache;
        this.c = textFieldLayoutStateCache;
        this.d = SnapshotStateKt.e(null, SnapshotStateKt.g());
        this.e = SnapshotStateKt.e(null, SnapshotStateKt.g());
        this.f = SnapshotStateKt.e(null, SnapshotStateKt.g());
        this.g = SnapshotStateKt.e(new Dp(0.0f), StructuralEqualityPolicy.a);
    }

    public final long a(long j) {
        Rect rectR;
        LayoutCoordinates layoutCoordinatesD = d();
        Rect rect = Rect.e;
        if (layoutCoordinatesD != null) {
            if (layoutCoordinatesD.p()) {
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) this.f.getF();
                rectR = layoutCoordinates != null ? layoutCoordinates.r(layoutCoordinatesD, true) : null;
            } else {
                rectR = rect;
            }
            if (rectR != null) {
                rect = rectR;
            }
        }
        return TextLayoutStateKt.a(j, rect);
    }

    public final TextLayoutResult b() {
        return (TextLayoutResult) this.c.getF();
    }

    public final int c(long j, boolean z) {
        TextLayoutResult textLayoutResultB = b();
        if (textLayoutResultB == null) {
            return -1;
        }
        if (z) {
            j = a(j);
        }
        return textLayoutResultB.b.b(TextLayoutStateKt.b(this, j));
    }

    public final LayoutCoordinates d() {
        return (LayoutCoordinates) this.d.getF();
    }

    public final boolean e(long j) {
        TextLayoutResult textLayoutResultB = b();
        if (textLayoutResultB == null) {
            return false;
        }
        long jB = TextLayoutStateKt.b(this, a(j));
        int iH = textLayoutResultB.h(Offset.e(jB));
        return Offset.d(jB) >= textLayoutResultB.i(iH) && Offset.d(jB) <= textLayoutResultB.j(iH);
    }
}
