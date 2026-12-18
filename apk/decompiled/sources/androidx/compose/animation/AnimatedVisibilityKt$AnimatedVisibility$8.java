package androidx.compose.animation;

import androidx.compose.animation.core.MutableTransitionState;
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
final class AnimatedVisibilityKt$AnimatedVisibility$8 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ MutableTransitionState g;
    public final /* synthetic */ Modifier h;
    public final /* synthetic */ EnterTransition i;
    public final /* synthetic */ ExitTransition j;
    public final /* synthetic */ String k;
    public final /* synthetic */ ComposableLambdaImpl l;
    public final /* synthetic */ int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedVisibilityKt$AnimatedVisibility$8(MutableTransitionState mutableTransitionState, Modifier modifier, EnterTransition enterTransition, ExitTransition exitTransition, String str, ComposableLambdaImpl composableLambdaImpl, int i) {
        super(2);
        this.g = mutableTransitionState;
        this.h = modifier;
        this.i = enterTransition;
        this.j = exitTransition;
        this.k = str;
        this.l = composableLambdaImpl;
        this.m = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        String str;
        ComposerImpl composerImpl;
        ComposableLambdaImpl composableLambdaImpl;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.m | 1);
        ComposerImpl composerImplO = ((Composer) obj).o(-222898426);
        int i2 = iA & 14;
        MutableTransitionState mutableTransitionState = this.g;
        if (i2 == 0) {
            i = (composerImplO.I(mutableTransitionState) ? 4 : 2) | iA;
        } else {
            i = iA;
        }
        int i3 = iA & 112;
        Modifier modifier = this.h;
        if (i3 == 0) {
            i |= composerImplO.I(modifier) ? 32 : 16;
        }
        int i4 = iA & 896;
        EnterTransition enterTransition = this.i;
        if (i4 == 0) {
            i |= composerImplO.I(enterTransition) ? 256 : 128;
        }
        int i5 = iA & 7168;
        ExitTransition exitTransition = this.j;
        if (i5 == 0) {
            i |= composerImplO.I(exitTransition) ? 2048 : 1024;
        }
        int i6 = i | 24576;
        int i7 = iA & 458752;
        ComposableLambdaImpl composableLambdaImpl2 = this.l;
        if (i7 == 0) {
            i6 |= composerImplO.k(composableLambdaImpl2) ? 131072 : 65536;
        }
        if ((374491 & i6) == 74898 && composerImplO.r()) {
            composerImplO.v();
            str = this.k;
            composerImpl = composerImplO;
            composableLambdaImpl = composableLambdaImpl2;
        } else {
            str = "AnimatedVisibility";
            int i8 = i6 << 3;
            composerImpl = composerImplO;
            composableLambdaImpl = composableLambdaImpl2;
            AnimatedVisibilityKt.c(androidx.compose.animation.core.TransitionKt.d(mutableTransitionState, "AnimatedVisibility", composerImplO), AnimatedVisibilityKt$AnimatedVisibility$7.g, modifier, enterTransition, exitTransition, composableLambdaImpl, composerImpl, (i8 & 57344) | (i8 & 896) | 48 | (i8 & 7168) | (i6 & 458752));
        }
        String str2 = str;
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new AnimatedVisibilityKt$AnimatedVisibility$8(mutableTransitionState, modifier, enterTransition, exitTransition, str2, composableLambdaImpl, iA);
        }
        return Unit.a;
    }
}
