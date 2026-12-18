package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.lifecycle.Lifecycle;
import defpackage.h4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class TouchExplorationStateProvider_androidKt$ObserveState$4 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ Lifecycle g;
    public final /* synthetic */ Function1 h;
    public final /* synthetic */ Function0 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchExplorationStateProvider_androidKt$ObserveState$4(Lifecycle lifecycle, Function1 function1, Function0 function0, int i) {
        super(2);
        this.g = lifecycle;
        this.h = function1;
        this.i = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(1);
        ComposerImpl composerImplO = ((Composer) obj).o(-1703772404);
        final Lifecycle lifecycle = this.g;
        int i = (composerImplO.k(lifecycle) ? 4 : 2) | iA;
        final Function1 function1 = this.h;
        int i2 = i | (composerImplO.k(function1) ? 32 : 16);
        final Function0 function0 = this.i;
        int i3 = i2 | (composerImplO.k(function0) ? 256 : 128);
        if ((i3 & 147) == 146 && composerImplO.r()) {
            composerImplO.v();
        } else {
            composerImplO.e(-1018043936);
            boolean zK = ((i3 & 896) == 256) | ((i3 & 112) == 32) | composerImplO.k(lifecycle);
            Object objF = composerImplO.f();
            if (zK || objF == Composer.Companion.a) {
                objF = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.material3.TouchExplorationStateProvider_androidKt$ObserveState$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj3) {
                        final h4 h4Var = new h4(4, function1);
                        final Lifecycle lifecycle2 = lifecycle;
                        lifecycle2.a(h4Var);
                        final Function0 function2 = function0;
                        return new DisposableEffectResult() { // from class: androidx.compose.material3.TouchExplorationStateProvider_androidKt$ObserveState$3$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public final void b() {
                                function2.invoke();
                                lifecycle2.c(h4Var);
                            }
                        };
                    }
                };
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            EffectsKt.b(lifecycle, (Function1) objF, composerImplO);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new TouchExplorationStateProvider_androidKt$ObserveState$4(lifecycle, function1, function0, iA);
        }
        return Unit.a;
    }
}
