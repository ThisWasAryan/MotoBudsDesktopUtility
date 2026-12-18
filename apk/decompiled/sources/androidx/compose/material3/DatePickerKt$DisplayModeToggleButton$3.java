package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class DatePickerKt$DisplayModeToggleButton$3 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ Modifier g;
    public final /* synthetic */ int h;
    public final /* synthetic */ Function1 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatePickerKt$DisplayModeToggleButton$3(Modifier modifier, int i, Function1 function1, int i2) {
        super(2);
        this.g = modifier;
        this.h = i;
        this.i = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        Modifier modifier;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(7);
        float f = DatePickerKt.a;
        ComposerImpl composerImplO = ((Composer) obj).o(1393846115);
        int i = this.h;
        int i2 = (composerImplO.h(i) ? 32 : 16) | iA;
        final Function1 function1 = this.i;
        int i3 = i2 | (composerImplO.k(function1) ? 256 : 128);
        int i4 = i3 & 147;
        Modifier modifier2 = this.g;
        if (i4 == 146 && composerImplO.r()) {
            composerImplO.v();
            modifier = modifier2;
        } else {
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (i == 0) {
                composerImplO.e(-1814955688);
                composerImplO.e(-1814955657);
                z = (i3 & 896) == 256;
                Object objF = composerImplO.f();
                if (z || objF == composer$Companion$Empty$1) {
                    objF = new Function0<Unit>() { // from class: androidx.compose.material3.DatePickerKt$DisplayModeToggleButton$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            function1.i(new DisplayMode(1));
                            return Unit.a;
                        }
                    };
                    composerImplO.C(objF);
                }
                composerImplO.T(false);
                modifier = modifier2;
                IconButtonKt.a((Function0) objF, modifier, false, null, null, ComposableSingletons$DatePickerKt.a, composerImplO, 196656, 28);
                composerImplO.T(false);
            } else {
                composerImplO.e(-1814955404);
                composerImplO.e(-1814955373);
                z = (i3 & 896) == 256;
                Object objF2 = composerImplO.f();
                if (z || objF2 == composer$Companion$Empty$1) {
                    objF2 = new Function0<Unit>() { // from class: androidx.compose.material3.DatePickerKt$DisplayModeToggleButton$2$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            function1.i(new DisplayMode(0));
                            return Unit.a;
                        }
                    };
                    composerImplO.C(objF2);
                }
                composerImplO.T(false);
                modifier = modifier2;
                IconButtonKt.a((Function0) objF2, modifier, false, null, null, ComposableSingletons$DatePickerKt.b, composerImplO, 196656, 28);
                composerImplO.T(false);
            }
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new DatePickerKt$DisplayModeToggleButton$3(modifier, i, function1, iA);
        }
        return Unit.a;
    }
}
