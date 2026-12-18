package androidx.compose.animation.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/animation/core/FloatTweenSpec;", "Landroidx/compose/animation/core/FloatAnimationSpec;", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class FloatTweenSpec implements FloatAnimationSpec {
    public final int a;
    public final int b;
    public final Easing c;

    public FloatTweenSpec(int i, int i2, Easing easing) {
        this.a = i;
        this.b = i2;
        this.c = easing;
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public final float c(long j, float f, float f2, float f3) {
        long jE = RangesKt.e((j / 1000000) - ((long) this.b), 0L, this.a);
        if (jE < 0) {
            return 0.0f;
        }
        if (jE == 0) {
            return f3;
        }
        return (f(jE * 1000000, f, f2, f3) - f((jE - 1) * 1000000, f, f2, f3)) * 1000.0f;
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public final long d(float f, float f2, float f3) {
        return ((long) (this.b + this.a)) * 1000000;
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public final float f(long j, float f, float f2, float f3) {
        long j2 = (j / 1000000) - ((long) this.b);
        int i = this.a;
        float fA = this.c.a(RangesKt.b(i == 0 ? 1.0f : RangesKt.e(j2, 0L, i) / i, 0.0f, 1.0f));
        TwoWayConverter twoWayConverter = VectorConvertersKt.a;
        return (f2 * fA) + ((1.0f - fA) * f);
    }
}
