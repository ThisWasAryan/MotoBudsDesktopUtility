package androidx.compose.foundation;

import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.semantics.Role;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ClickableKt {
    public static final Modifier a(Modifier modifier, MutableInteractionSource mutableInteractionSource, Indication indication, boolean z, Role role, Function0 function0) {
        return InspectableValueKt.b(modifier, InspectableValueKt.a(), InspectableValueKt.b(HoverableKt.a(mutableInteractionSource, IndicationKt.a(Modifier.Companion.f, mutableInteractionSource, indication), z), new FocusableKt$focusableInNonTouchMode$1(z, mutableInteractionSource), FocusableKt.a(mutableInteractionSource, FocusableKt.a, z)).K(new ClickableElement(mutableInteractionSource, z, role, function0)));
    }

    public static /* synthetic */ Modifier b(Modifier modifier, MutableInteractionSource mutableInteractionSource, Indication indication, boolean z, Role role, Function0 function0, int i) {
        if ((i & 16) != 0) {
            role = null;
        }
        return a(modifier, mutableInteractionSource, indication, z, role, function0);
    }

    public static Modifier c(int i, Modifier modifier, final Function0 function0, final boolean z) {
        if ((i & 1) != 0) {
            z = true;
        }
        return ComposedModifierKt.a(modifier, InspectableValueKt.a(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.ClickableKt$clickable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object g(Object obj, Object obj2, Object obj3) {
                Composer composer = (Composer) obj2;
                ((Number) obj3).intValue();
                composer.e(-756081143);
                Indication indication = (Indication) composer.w(IndicationKt.a);
                composer.e(-492369756);
                Object objF = composer.f();
                if (objF == Composer.Companion.a) {
                    objF = InteractionSourceKt.a();
                    composer.C(objF);
                }
                composer.G();
                Function0 function1 = function0;
                Modifier modifierA = ClickableKt.a(Modifier.Companion.f, (MutableInteractionSource) objF, indication, z, null, function1);
                composer.G();
                return modifierA;
            }
        });
    }
}
