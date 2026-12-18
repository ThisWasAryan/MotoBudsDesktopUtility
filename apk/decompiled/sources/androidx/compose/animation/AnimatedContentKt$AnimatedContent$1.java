package androidx.compose.animation;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class AnimatedContentKt$AnimatedContent$1 extends Lambda implements Function1<AnimatedContentTransitionScope<Object>, ContentTransform> {
    static {
        new AnimatedContentKt$AnimatedContent$1(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        return new ContentTransform(EnterExitTransitionKt.d(AnimationSpecKt.d(220, 90, null, 4), 2).b(EnterExitTransitionKt.f(AnimationSpecKt.d(220, 90, null, 4))), EnterExitTransitionKt.e(AnimationSpecKt.d(90, 0, null, 6), 2));
    }
}
