package androidx.compose.foundation.layout;

import androidx.compose.animation.core.FloatDecayAnimationSpec;
import androidx.compose.ui.unit.Density;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/layout/SplineBasedFloatDecayAnimationSpec;", "Landroidx/compose/animation/core/FloatDecayAnimationSpec;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class SplineBasedFloatDecayAnimationSpec implements FloatDecayAnimationSpec {
    public final float a;

    public SplineBasedFloatDecayAnimationSpec(Density density) {
        this.a = density.getF() * 386.0878f * 160.0f * 0.84f;
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    /* JADX INFO: renamed from: a */
    public final float getA() {
        return 0.0f;
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public final float b(float f, long j) {
        long jD = d(f);
        return ((Float.intBitsToFloat((int) (AndroidFlingSpline.a(jD > 0 ? j / jD : 1.0f) & 4294967295L)) * f(f)) / jD) * 1.0E9f;
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public final float c(float f, float f2, long j) {
        long jD = d(f2);
        return (Float.intBitsToFloat((int) (AndroidFlingSpline.a(jD > 0 ? j / jD : 1.0f) >> 32)) * f(f2)) + f;
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public final long d(float f) {
        float[] fArr = AndroidFlingSpline.a;
        return (long) (Math.exp(Math.log(((double) (Math.abs(f) * 0.35f)) / ((double) (WindowInsetsConnection_androidKt.a * this.a))) / WindowInsetsConnection_androidKt.c) * 1.0E9d);
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public final float e(float f, float f2) {
        return f + f(f2);
    }

    public final float f(float f) {
        float[] fArr = AndroidFlingSpline.a;
        float f2 = WindowInsetsConnection_androidKt.a;
        float f3 = this.a;
        return Math.signum(f) * ((float) (Math.exp((WindowInsetsConnection_androidKt.b / WindowInsetsConnection_androidKt.c) * Math.log(((double) (Math.abs(f) * 0.35f)) / ((double) (f2 * f3)))) * f2 * f3));
    }
}
