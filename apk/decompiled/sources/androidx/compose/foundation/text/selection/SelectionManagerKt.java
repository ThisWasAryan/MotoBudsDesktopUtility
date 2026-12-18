package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.Handle;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SelectionManagerKt {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Handle.values().length];
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[0] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    static {
        new Rect(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    }

    public static final boolean a(long j, Rect rect) {
        float f = rect.a;
        float f2 = rect.c;
        float fD = Offset.d(j);
        if (f > fD || fD > f2) {
            return false;
        }
        float f3 = rect.b;
        float f4 = rect.d;
        float fE = Offset.e(j);
        return f3 <= fE && fE <= f4;
    }

    public static final long b(SelectionManager selectionManager, long j, Selection.AnchorInfo anchorInfo) {
        Selectable selectableB = selectionManager.b(anchorInfo);
        if (selectableB == null) {
            return Offset.d;
        }
        if (selectionManager.b == null) {
            return Offset.d;
        }
        if (selectableB.g() == null) {
            return Offset.d;
        }
        if (anchorInfo.b > selectableB.a()) {
            return Offset.d;
        }
        throw null;
    }

    public static final Rect c(LayoutCoordinates layoutCoordinates) {
        Rect rectB = LayoutCoordinatesKt.b(layoutCoordinates);
        long jX = layoutCoordinates.x(rectB.f());
        long jX2 = layoutCoordinates.x(OffsetKt.a(rectB.c, rectB.d));
        return new Rect(Offset.d(jX), Offset.e(jX), Offset.d(jX2), Offset.e(jX2));
    }
}
