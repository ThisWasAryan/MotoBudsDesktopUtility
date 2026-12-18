package androidx.compose.material3;

import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material3.tokens.MotionTokens;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class FloatingActionButtonKt {
    public static final /* synthetic */ int a = 0;

    static {
        CubicBezierEasing cubicBezierEasing = MotionTokens.c;
        ExitTransition exitTransitionE = EnterExitTransitionKt.e(AnimationSpecKt.d(100, 0, cubicBezierEasing, 2), 2);
        CubicBezierEasing cubicBezierEasing2 = MotionTokens.a;
        exitTransitionE.b(EnterExitTransitionKt.g(AnimationSpecKt.d(500, 0, cubicBezierEasing2, 2), 12));
        EnterExitTransitionKt.d(new TweenSpec(200, 100, cubicBezierEasing), 2).b(EnterExitTransitionKt.a(AnimationSpecKt.d(500, 0, cubicBezierEasing2, 2), 12));
    }
}
