package androidx.compose.animation;

import androidx.compose.animation.core.FloatDecayAnimationSpec;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.unit.Density;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/animation/SplineBasedFloatDecayAnimationSpec;", "Landroidx/compose/animation/core/FloatDecayAnimationSpec;", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class SplineBasedFloatDecayAnimationSpec implements FloatDecayAnimationSpec {
    public final FlingCalculator a;

    public SplineBasedFloatDecayAnimationSpec(Density density) {
        this.a = new FlingCalculator(SplineBasedFloatDecayAnimationSpec_androidKt.a, density);
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    /* JADX INFO: renamed from: a */
    public final float getA() {
        return 0.0f;
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public final float b(float f, long j) {
        long j2 = j / 1000000;
        FlingCalculator.FlingInfo flingInfoA = this.a.a(f);
        long j3 = flingInfoA.c;
        return (((Math.signum(flingInfoA.a) * AndroidFlingSpline.a(j3 > 0 ? j2 / j3 : 1.0f).b) * flingInfoA.b) / j3) * 1000.0f;
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public final float c(float f, float f2, long j) {
        long j2 = j / 1000000;
        FlingCalculator.FlingInfo flingInfoA = this.a.a(f2);
        long j3 = flingInfoA.c;
        return (Math.signum(flingInfoA.a) * flingInfoA.b * AndroidFlingSpline.a(j3 > 0 ? j2 / j3 : 1.0f).a) + f;
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public final long d(float f) {
        return ((long) (Math.exp(this.a.b(f) / (((double) FlingCalculatorKt.a) - 1.0d)) * 1000.0d)) * 1000000;
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public final float e(float f, float f2) {
        FlingCalculator flingCalculator = this.a;
        double dB = flingCalculator.b(f2);
        double d = FlingCalculatorKt.a;
        return (Math.signum(f2) * ((float) (Math.exp((d / (d - 1.0d)) * dB) * ((double) (flingCalculator.a * flingCalculator.c))))) + f;
    }
}
