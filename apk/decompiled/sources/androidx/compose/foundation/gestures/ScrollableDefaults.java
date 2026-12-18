package androidx.compose.foundation.gestures;

import android.content.Context;
import androidx.compose.animation.SplineBasedFloatDecayAnimationSpec_androidKt;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect;
import androidx.compose.foundation.AndroidOverscroll_androidKt;
import androidx.compose.foundation.NoOpOverscrollEffect;
import androidx.compose.foundation.OverscrollConfiguration;
import androidx.compose.foundation.OverscrollConfiguration_androidKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollableDefaults;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ScrollableDefaults {
    public static DefaultFlingBehavior a(Composer composer) {
        composer.e(1107739818);
        DecayAnimationSpec decayAnimationSpecA = SplineBasedFloatDecayAnimationSpec_androidKt.a(composer);
        composer.e(1157296644);
        boolean zI = composer.I(decayAnimationSpecA);
        Object objF = composer.f();
        if (zI || objF == Composer.Companion.a) {
            objF = new DefaultFlingBehavior(decayAnimationSpecA);
            composer.C(objF);
        }
        composer.G();
        DefaultFlingBehavior defaultFlingBehavior = (DefaultFlingBehavior) objF;
        composer.G();
        return defaultFlingBehavior;
    }

    public static OverscrollEffect b(Composer composer) {
        OverscrollEffect overscrollEffect;
        composer.e(1809802212);
        Modifier modifier = AndroidOverscroll_androidKt.a;
        composer.e(-1476348564);
        Context context = (Context) composer.w(AndroidCompositionLocals_androidKt.b);
        OverscrollConfiguration overscrollConfiguration = (OverscrollConfiguration) composer.w(OverscrollConfiguration_androidKt.a);
        if (overscrollConfiguration != null) {
            composer.e(511388516);
            boolean zI = composer.I(context) | composer.I(overscrollConfiguration);
            Object objF = composer.f();
            if (zI || objF == Composer.Companion.a) {
                objF = new AndroidEdgeEffectOverscrollEffect(context, overscrollConfiguration);
                composer.C(objF);
            }
            composer.G();
            overscrollEffect = (OverscrollEffect) objF;
        } else {
            overscrollEffect = NoOpOverscrollEffect.a;
        }
        composer.G();
        composer.G();
        return overscrollEffect;
    }

    public static boolean c(LayoutDirection layoutDirection, Orientation orientation, boolean z) {
        return (layoutDirection != LayoutDirection.g || orientation == Orientation.f) ? !z : z;
    }
}
