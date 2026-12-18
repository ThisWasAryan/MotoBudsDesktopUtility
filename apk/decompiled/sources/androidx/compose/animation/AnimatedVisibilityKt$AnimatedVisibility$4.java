package androidx.compose.animation;

import androidx.compose.animation.core.Transition;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class AnimatedVisibilityKt$AnimatedVisibility$4 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Modifier h;
    public final /* synthetic */ EnterTransition i;
    public final /* synthetic */ ExitTransition j;
    public final /* synthetic */ String k;
    public final /* synthetic */ ComposableLambdaImpl l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedVisibilityKt$AnimatedVisibility$4(boolean z, Modifier modifier, EnterTransition enterTransition, ExitTransition exitTransition, String str, ComposableLambdaImpl composableLambdaImpl, int i) {
        super(2);
        this.g = z;
        this.h = modifier;
        this.i = enterTransition;
        this.j = exitTransition;
        this.k = str;
        this.l = composableLambdaImpl;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ComposerImpl composerImpl;
        ComposableLambdaImpl composableLambdaImpl;
        String str;
        Modifier modifier;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(1600519);
        ComposerImpl composerImplO = ((Composer) obj).o(-1741346906);
        boolean z = this.g;
        int i = (composerImplO.c(z) ? 32 : 16) | iA | 196992;
        int i2 = 2995921 & i;
        EnterTransition enterTransition = this.i;
        ExitTransition exitTransition = this.j;
        ComposableLambdaImpl composableLambdaImpl2 = this.l;
        if (i2 == 599184 && composerImplO.r()) {
            composerImplO.v();
            Modifier modifier2 = this.h;
            str = this.k;
            composerImpl = composerImplO;
            modifier = modifier2;
            composableLambdaImpl = composableLambdaImpl2;
        } else {
            Transition transitionE = androidx.compose.animation.core.TransitionKt.e(Boolean.valueOf(z), "AnimatedVisibility", composerImplO, ((i >> 3) & 14) | 48, 0);
            AnimatedVisibilityKt$AnimatedVisibility$3 animatedVisibilityKt$AnimatedVisibility$3 = AnimatedVisibilityKt$AnimatedVisibility$3.g;
            Modifier.Companion companion = Modifier.Companion.f;
            composerImpl = composerImplO;
            composableLambdaImpl = composableLambdaImpl2;
            AnimatedVisibilityKt.c(transitionE, animatedVisibilityKt$AnimatedVisibility$3, companion, enterTransition, exitTransition, composableLambdaImpl, composerImpl, 224688);
            str = "AnimatedVisibility";
            modifier = companion;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new AnimatedVisibilityKt$AnimatedVisibility$4(z, modifier, enterTransition, exitTransition, str, composableLambdaImpl, iA);
        }
        return Unit.a;
    }
}
