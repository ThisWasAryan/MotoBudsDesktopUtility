package androidx.compose.foundation.layout;

import android.graphics.Insets;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.Velocity;
import androidx.compose.ui.unit.VelocityKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/compose/foundation/layout/SideCalculator$Companion$BottomSideCalculator$1", "Landroidx/compose/foundation/layout/SideCalculator;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class SideCalculator$Companion$BottomSideCalculator$1 implements SideCalculator {
    @Override // androidx.compose.foundation.layout.SideCalculator
    public final int b(Insets insets) {
        return insets.bottom;
    }

    @Override // androidx.compose.foundation.layout.SideCalculator
    public final long d(float f, long j) {
        return VelocityKt.a(0.0f, Velocity.c(j) + f);
    }

    @Override // androidx.compose.foundation.layout.SideCalculator
    public final float e(float f, float f2) {
        return -f2;
    }

    @Override // androidx.compose.foundation.layout.SideCalculator
    public final long f(long j) {
        return androidx.compose.ui.geometry.OffsetKt.a(0.0f, Offset.e(j));
    }

    @Override // androidx.compose.foundation.layout.SideCalculator
    public final Insets g(Insets insets, int i) {
        return Insets.of(insets.left, insets.top, insets.right, i);
    }
}
