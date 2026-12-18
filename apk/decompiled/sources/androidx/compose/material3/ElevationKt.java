package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.interaction.DragInteraction;
import androidx.compose.foundation.interaction.FocusInteraction;
import androidx.compose.foundation.interaction.HoverInteraction;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class ElevationKt {
    public static final TweenSpec a;
    public static final TweenSpec b;
    public static final TweenSpec c;

    static {
        CubicBezierEasing cubicBezierEasing = new CubicBezierEasing(0.4f, 0.0f, 0.6f, 1.0f);
        a = new TweenSpec(120, EasingKt.a, 2);
        b = new TweenSpec(150, cubicBezierEasing, 2);
        c = new TweenSpec(120, cubicBezierEasing, 2);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0009 A[PHI: r1
  0x0009: PHI (r1v3 androidx.compose.animation.core.TweenSpec) = 
  (r1v0 androidx.compose.animation.core.TweenSpec)
  (r1v0 androidx.compose.animation.core.TweenSpec)
  (r1v0 androidx.compose.animation.core.TweenSpec)
  (r1v4 androidx.compose.animation.core.TweenSpec)
  (r1v4 androidx.compose.animation.core.TweenSpec)
  (r1v4 androidx.compose.animation.core.TweenSpec)
  (r1v4 androidx.compose.animation.core.TweenSpec)
 binds: [B:19:0x0022, B:22:0x0027, B:28:0x0033, B:5:0x0007, B:8:0x000d, B:11:0x0012, B:14:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    public static final Object a(Animatable animatable, float f, Interaction interaction, Interaction interaction2, ContinuationImpl continuationImpl) {
        TweenSpec tweenSpec;
        TweenSpec tweenSpec2 = null;
        if (interaction2 != null) {
            boolean z = interaction2 instanceof PressInteraction.Press;
            tweenSpec = a;
            if (z || (interaction2 instanceof DragInteraction.Start) || (interaction2 instanceof HoverInteraction.Enter) || (interaction2 instanceof FocusInteraction.Focus)) {
                tweenSpec2 = tweenSpec;
            }
        } else if (interaction != null) {
            boolean z2 = interaction instanceof PressInteraction.Press;
            tweenSpec = b;
            if (z2 || (interaction instanceof DragInteraction.Start)) {
                tweenSpec2 = tweenSpec;
            } else if (interaction instanceof HoverInteraction.Enter) {
                tweenSpec2 = c;
            } else if (interaction instanceof FocusInteraction.Focus) {
                tweenSpec2 = tweenSpec;
            }
        }
        TweenSpec tweenSpec3 = tweenSpec2;
        if (tweenSpec3 != null) {
            Object objB = Animatable.b(animatable, new Dp(f), tweenSpec3, null, null, continuationImpl, 12);
            if (objB == CoroutineSingletons.f) {
                return objB;
            }
        } else {
            Object objE = animatable.e(new Dp(f), continuationImpl);
            if (objE == CoroutineSingletons.f) {
                return objE;
            }
        }
        return Unit.a;
    }
}
