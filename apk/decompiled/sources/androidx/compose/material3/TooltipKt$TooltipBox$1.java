package androidx.compose.material3;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.TransitionState;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.platform.InspectableValueKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "(Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class TooltipKt$TooltipBox$1 extends Lambda implements Function2<Composer, Integer, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Composer composer = (Composer) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && composer.r()) {
            composer.v();
            return Unit.a;
        }
        final Transition transition = null;
        ComposedModifierKt.a(Modifier.Companion.f, InspectableValueKt.a(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.material3.TooltipKt$animateTooltip$2
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object g(Object obj3, Object obj4, Object obj5) {
                Modifier modifier = (Modifier) obj3;
                Composer composer2 = (Composer) obj4;
                ((Number) obj5).intValue();
                composer2.e(-1498516085);
                composer2.e(-1338768149);
                TwoWayConverter twoWayConverter = VectorConvertersKt.a;
                composer2.e(-142660079);
                Transition transition2 = transition;
                TransitionState transitionState = transition2.a;
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = transition2.c;
                boolean zBooleanValue = ((Boolean) transitionState.a()).booleanValue();
                composer2.e(-1553362193);
                float f = zBooleanValue ? 1.0f : 0.8f;
                composer2.G();
                Float fValueOf = Float.valueOf(f);
                boolean zBooleanValue2 = ((Boolean) parcelableSnapshotMutableState.getF()).booleanValue();
                composer2.e(-1553362193);
                float f2 = zBooleanValue2 ? 1.0f : 0.8f;
                composer2.G();
                Transition.TransitionAnimationState transitionAnimationStateC = TransitionKt.c(transition2, fValueOf, Float.valueOf(f2), (FiniteAnimationSpec) TooltipKt$animateTooltip$2$scale$2.g.g(transition2.b(), composer2, 0), twoWayConverter, composer2);
                composer2.G();
                composer2.G();
                composer2.e(-1338768149);
                composer2.e(-142660079);
                boolean zBooleanValue3 = ((Boolean) transitionState.a()).booleanValue();
                composer2.e(2073045083);
                float f3 = zBooleanValue3 ? 1.0f : 0.0f;
                composer2.G();
                Float fValueOf2 = Float.valueOf(f3);
                boolean zBooleanValue4 = ((Boolean) parcelableSnapshotMutableState.getF()).booleanValue();
                composer2.e(2073045083);
                float f4 = zBooleanValue4 ? 1.0f : 0.0f;
                composer2.G();
                Transition.TransitionAnimationState transitionAnimationStateC2 = TransitionKt.c(transition2, fValueOf2, Float.valueOf(f4), (FiniteAnimationSpec) TooltipKt$animateTooltip$2$alpha$2.g.g(transition2.b(), composer2, 0), twoWayConverter, composer2);
                composer2.G();
                composer2.G();
                Modifier modifierB = GraphicsLayerModifierKt.b(modifier, ((Number) transitionAnimationStateC.m.getF()).floatValue(), ((Number) transitionAnimationStateC.m.getF()).floatValue(), ((Number) transitionAnimationStateC2.m.getF()).floatValue(), 0.0f, 0.0f, null, false, 131064);
                composer2.G();
                return modifierB;
            }
        });
        throw null;
    }
}
