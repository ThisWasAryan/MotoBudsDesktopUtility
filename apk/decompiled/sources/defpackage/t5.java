package defpackage;

import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.GraphicsLayerBlockForEnterExit;
import androidx.compose.animation.core.Transition;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t5 implements GraphicsLayerBlockForEnterExit {
    public final /* synthetic */ Transition.DeferredAnimation a;
    public final /* synthetic */ Transition.DeferredAnimation b;
    public final /* synthetic */ Transition c;
    public final /* synthetic */ EnterTransition d;
    public final /* synthetic */ ExitTransition e;
    public final /* synthetic */ Transition.DeferredAnimation f;

    public /* synthetic */ t5(Transition.DeferredAnimation deferredAnimation, Transition.DeferredAnimation deferredAnimation2, Transition transition, EnterTransition enterTransition, ExitTransition exitTransition, Transition.DeferredAnimation deferredAnimation3) {
        this.a = deferredAnimation;
        this.b = deferredAnimation2;
        this.c = transition;
        this.d = enterTransition;
        this.e = exitTransition;
        this.f = deferredAnimation3;
    }
}
