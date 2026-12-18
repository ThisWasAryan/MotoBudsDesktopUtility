package androidx.compose.foundation.text.selection;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "Landroidx/compose/ui/Modifier;", "invoke", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class SelectionMagnifierKt$animatedSelectionMagnifier$1 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {
    public final /* synthetic */ Function0 g;
    public final /* synthetic */ Function1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionMagnifierKt$animatedSelectionMagnifier$1(Function0 function0, Function1 function1) {
        super(3);
        this.g = function0;
        this.h = function1;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        Composer composer = (Composer) obj2;
        ((Number) obj3).intValue();
        composer.e(759876635);
        AnimationVector2D animationVector2D = SelectionMagnifierKt.a;
        composer.e(-1589795249);
        composer.e(-492369756);
        Object objF = composer.f();
        Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
        if (objF == composer$Companion$Empty$1) {
            objF = SnapshotStateKt.d(this.g);
            composer.C(objF);
        }
        composer.G();
        State state = (State) objF;
        composer.e(-492369756);
        Object objF2 = composer.f();
        if (objF2 == composer$Companion$Empty$1) {
            objF2 = new Animatable(new Offset(((Offset) state.getF()).a), SelectionMagnifierKt.b, new Offset(SelectionMagnifierKt.c), 8);
            composer.C(objF2);
        }
        composer.G();
        Animatable animatable = (Animatable) objF2;
        EffectsKt.c(composer, Unit.a, new SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1(state, animatable, null));
        final AnimationState animationState = animatable.c;
        composer.G();
        composer.e(1227294510);
        boolean zI = composer.I(animationState);
        Object objF3 = composer.f();
        if (zI || objF3 == composer$Companion$Empty$1) {
            objF3 = new Function0<Offset>() { // from class: androidx.compose.foundation.text.selection.SelectionMagnifierKt$animatedSelectionMagnifier$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return new Offset(((Offset) animationState.getF()).a);
                }
            };
            composer.C(objF3);
        }
        composer.G();
        Modifier modifier = (Modifier) this.h.i((Function0) objF3);
        composer.G();
        return modifier;
    }
}
