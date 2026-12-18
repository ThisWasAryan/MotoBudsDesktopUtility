package androidx.compose.foundation.gestures.snapping;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem;
import androidx.compose.ui.unit.IntOffset;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class LazyGridSnapLayoutInfoProviderKt {
    public static final int a(LazyGridMeasuredItem lazyGridMeasuredItem, Orientation orientation) {
        long j;
        long j2 = lazyGridMeasuredItem.r;
        if (orientation == Orientation.f) {
            int i = IntOffset.c;
            j = 4294967295L & j2;
        } else {
            int i2 = IntOffset.c;
            j = j2 >> 32;
        }
        return (int) j;
    }
}
