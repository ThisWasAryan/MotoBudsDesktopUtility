package androidx.compose.foundation;

import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "Landroidx/compose/ui/Modifier;", "invoke", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class ClickableKt$combinedClickable$2 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {
    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        Composer composer = (Composer) obj2;
        ((Number) obj3).intValue();
        composer.e(1969174843);
        Indication indication = (Indication) composer.w(IndicationKt.a);
        composer.e(-492369756);
        Object objF = composer.f();
        if (objF == Composer.Companion.a) {
            objF = InteractionSourceKt.a();
            composer.C(objF);
        }
        composer.G();
        MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objF;
        Function1 function1A = InspectableValueKt.a();
        Modifier.Companion companion = Modifier.Companion.f;
        Modifier modifierB = InspectableValueKt.b(companion, function1A, InspectableValueKt.b(HoverableKt.a(mutableInteractionSource, IndicationKt.a(companion, mutableInteractionSource, indication), false), new FocusableKt$focusableInNonTouchMode$1(false, mutableInteractionSource), FocusableKt.a(mutableInteractionSource, FocusableKt.a, false)).K(new CombinedClickableElement(mutableInteractionSource)));
        composer.G();
        return modifierB;
    }
}
