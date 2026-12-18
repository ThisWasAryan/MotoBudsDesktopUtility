package androidx.compose.material3;

import android.view.View;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.unit.Density;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class ExposedDropdownMenu_androidKt$SoftKeyboardListener$2 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ View g;
    public final /* synthetic */ Density h;
    public final /* synthetic */ Function0 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExposedDropdownMenu_androidKt$SoftKeyboardListener$2(View view, Density density, Function0 function0, int i) {
        super(2);
        this.g = view;
        this.h = density;
        this.i = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(1);
        ComposerImpl composerImplO = ((Composer) obj).o(-1319522472);
        final View view = this.g;
        int i = (composerImplO.k(view) ? 4 : 2) | iA;
        Density density = this.h;
        int i2 = i | (composerImplO.I(density) ? 32 : 16);
        final Function0 function0 = this.i;
        int i3 = i2 | (composerImplO.k(function0) ? 256 : 128);
        if ((i3 & 147) == 146 && composerImplO.r()) {
            composerImplO.v();
        } else {
            composerImplO.e(-491766155);
            boolean zK = ((i3 & 896) == 256) | composerImplO.k(view);
            Object objF = composerImplO.f();
            if (zK || objF == Composer.Companion.a) {
                objF = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$SoftKeyboardListener$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj3) {
                        final ExposedDropdownMenu_androidKt$SoftKeyboardListener$1$1$listener$1 exposedDropdownMenu_androidKt$SoftKeyboardListener$1$1$listener$1 = new ExposedDropdownMenu_androidKt$SoftKeyboardListener$1$1$listener$1(view, function0);
                        return new DisposableEffectResult() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$SoftKeyboardListener$1$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public final void b() {
                                ExposedDropdownMenu_androidKt$SoftKeyboardListener$1$1$listener$1 exposedDropdownMenu_androidKt$SoftKeyboardListener$1$1$listener$2 = exposedDropdownMenu_androidKt$SoftKeyboardListener$1$1$listener$1;
                                View view2 = exposedDropdownMenu_androidKt$SoftKeyboardListener$1$1$listener$2.g;
                                if (exposedDropdownMenu_androidKt$SoftKeyboardListener$1$1$listener$2.f) {
                                    view2.getViewTreeObserver().removeOnGlobalLayoutListener(exposedDropdownMenu_androidKt$SoftKeyboardListener$1$1$listener$2);
                                    exposedDropdownMenu_androidKt$SoftKeyboardListener$1$1$listener$2.f = false;
                                }
                                view2.removeOnAttachStateChangeListener(exposedDropdownMenu_androidKt$SoftKeyboardListener$1$1$listener$2);
                            }
                        };
                    }
                };
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            EffectsKt.a(view, density, (Function1) objF, composerImplO);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new ExposedDropdownMenu_androidKt$SoftKeyboardListener$2(view, density, function0, iA);
        }
        return Unit.a;
    }
}
