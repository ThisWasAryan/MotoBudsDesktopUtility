package androidx.compose.animation;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Immutable;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/animation/EnterTransitionImpl;", "Landroidx/compose/animation/EnterTransition;", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class EnterTransitionImpl extends EnterTransition {
    public final TransitionData b;

    public EnterTransitionImpl(TransitionData transitionData) {
        this.b = transitionData;
    }

    @Override // androidx.compose.animation.EnterTransition
    /* JADX INFO: renamed from: a, reason: from getter */
    public final TransitionData getB() {
        return this.b;
    }
}
