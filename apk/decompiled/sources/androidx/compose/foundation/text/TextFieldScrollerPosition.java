package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.text.TextRange;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Stable
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/TextFieldScrollerPosition;", "", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TextFieldScrollerPosition {
    public static final SaverKt$Saver$1 f = ListSaverKt.a(TextFieldScrollerPosition$Companion$Saver$2.g, TextFieldScrollerPosition$Companion$Saver$1.g);
    public final ParcelableSnapshotMutableFloatState a;
    public final ParcelableSnapshotMutableFloatState b = PrimitiveSnapshotStateKt.a(0.0f);
    public Rect c = Rect.e;
    public long d = TextRange.b;
    public final ParcelableSnapshotMutableState e;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text/TextFieldScrollerPosition$Companion;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public TextFieldScrollerPosition(Orientation orientation, float f2) {
        this.a = PrimitiveSnapshotStateKt.a(f2);
        this.e = SnapshotStateKt.e(orientation, SnapshotStateKt.l());
    }

    public final void a(Orientation orientation, Rect rect, int i, int i2) {
        float f2;
        float f3 = i2 - i;
        this.b.l(f3);
        float f4 = rect.a;
        float f5 = rect.b;
        Rect rect2 = this.c;
        float f6 = rect2.a;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.a;
        if (f4 != f6 || f5 != rect2.b) {
            boolean z = orientation == Orientation.f;
            if (z) {
                f4 = f5;
            }
            float f7 = z ? rect.d : rect.c;
            float fD = parcelableSnapshotMutableFloatState.d();
            float f8 = i;
            float f9 = fD + f8;
            if (f7 <= f9 && (f4 >= fD || f7 - f4 <= f8)) {
                f2 = (f4 >= fD || f7 - f4 > f8) ? 0.0f : f4 - fD;
            } else {
                f2 = f7 - f9;
            }
            parcelableSnapshotMutableFloatState.l(parcelableSnapshotMutableFloatState.d() + f2);
            this.c = rect;
        }
        parcelableSnapshotMutableFloatState.l(RangesKt.b(parcelableSnapshotMutableFloatState.d(), 0.0f, f3));
    }
}
