package androidx.compose.ui;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class ComposedModifierKt {
    public static final Modifier a(Modifier modifier, Function1 function1, Function3 function3) {
        return modifier.K(new ComposedModifier(function1, function3));
    }

    public static final Modifier c(final Composer composer, Modifier modifier) {
        if (modifier.u(ComposedModifierKt$materialize$1.g)) {
            return modifier;
        }
        composer.e(1219399079);
        Modifier modifier2 = (Modifier) modifier.m(Modifier.Companion.f, new Function2<Modifier, Modifier.Element, Modifier>() { // from class: androidx.compose.ui.ComposedModifierKt$materialize$result$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Modifier modifier3 = (Modifier) obj;
                Modifier modifierC = (Modifier.Element) obj2;
                if (modifierC instanceof ComposedModifier) {
                    Function3 function3 = ((ComposedModifier) modifierC).g;
                    TypeIntrinsics.c(3, function3);
                    Modifier.Companion companion = Modifier.Companion.f;
                    Composer composer2 = composer;
                    modifierC = ComposedModifierKt.c(composer2, (Modifier) function3.g(companion, composer2, 0));
                }
                return modifier3.K(modifierC);
            }
        });
        composer.G();
        return modifier2;
    }
}
