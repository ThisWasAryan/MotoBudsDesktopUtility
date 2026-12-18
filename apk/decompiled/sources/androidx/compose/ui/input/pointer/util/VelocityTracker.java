package androidx.compose.ui.input.pointer.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/input/pointer/util/VelocityTracker;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class VelocityTracker {
    public final VelocityTracker1D a = new VelocityTracker1D();
    public final VelocityTracker1D b = new VelocityTracker1D();
    public long c = Offset.b;
    public long d;

    public final void a(long j, long j2) {
        this.a.a(Offset.d(j2), j);
        this.b.a(Offset.e(j2), j);
    }

    public final void b() {
        VelocityTracker1D velocityTracker1D = this.a;
        DataPointAtTime[] dataPointAtTimeArr = velocityTracker1D.b;
        ArraysKt.t(0, dataPointAtTimeArr.length, null, dataPointAtTimeArr);
        velocityTracker1D.c = 0;
        VelocityTracker1D velocityTracker1D2 = this.b;
        DataPointAtTime[] dataPointAtTimeArr2 = velocityTracker1D2.b;
        ArraysKt.t(0, dataPointAtTimeArr2.length, null, dataPointAtTimeArr2);
        velocityTracker1D2.c = 0;
        this.d = 0L;
    }
}
