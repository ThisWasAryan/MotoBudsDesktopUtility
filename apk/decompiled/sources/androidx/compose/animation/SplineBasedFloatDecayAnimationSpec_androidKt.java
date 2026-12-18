package androidx.compose.animation;

import android.view.ViewConfiguration;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpecKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"animation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SplineBasedFloatDecayAnimationSpec_androidKt {
    public static final float a = ViewConfiguration.getScrollFriction();

    public static final DecayAnimationSpec a(Composer composer) {
        composer.e(904445851);
        Density density = (Density) composer.w(CompositionLocalsKt.e);
        Float fValueOf = Float.valueOf(density.getF());
        composer.e(1157296644);
        boolean zI = composer.I(fValueOf);
        Object objF = composer.f();
        if (zI || objF == Composer.Companion.a) {
            objF = DecayAnimationSpecKt.c(new SplineBasedFloatDecayAnimationSpec(density));
            composer.C(objF);
        }
        composer.G();
        DecayAnimationSpec decayAnimationSpec = (DecayAnimationSpec) objF;
        composer.G();
        return decayAnimationSpec;
    }
}
