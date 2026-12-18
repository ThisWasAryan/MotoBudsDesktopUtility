package androidx.compose.foundation.layout;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.modifier.ProvidableModifierLocal;
import androidx.compose.ui.platform.InspectableValueKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class WindowInsetsPaddingKt {
    public static final ProvidableModifierLocal a = new ProvidableModifierLocal(WindowInsetsPaddingKt$ModifierLocalConsumedWindowInsets$1.g);

    public static final Modifier a(Modifier modifier, final Function1 function1) {
        return ComposedModifierKt.a(modifier, InspectableValueKt.a(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.layout.WindowInsetsPaddingKt$onConsumedWindowInsetsChanged$2
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object g(Object obj, Object obj2, Object obj3) {
                Composer composer = (Composer) obj2;
                ((Number) obj3).intValue();
                composer.e(-1608161351);
                composer.e(1157296644);
                Function1 function2 = function1;
                boolean zI = composer.I(function2);
                Object objF = composer.f();
                if (zI || objF == Composer.Companion.a) {
                    objF = new ConsumedInsetsModifier(function2);
                    composer.C(objF);
                }
                composer.G();
                ConsumedInsetsModifier consumedInsetsModifier = (ConsumedInsetsModifier) objF;
                composer.G();
                return consumedInsetsModifier;
            }
        });
    }

    public static final Modifier b(Modifier modifier, final WindowInsets windowInsets) {
        return ComposedModifierKt.a(modifier, InspectableValueKt.a(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.layout.WindowInsetsPaddingKt$windowInsetsPadding$2
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object g(Object obj, Object obj2, Object obj3) {
                Composer composer = (Composer) obj2;
                ((Number) obj3).intValue();
                composer.e(-1415685722);
                composer.e(1157296644);
                WindowInsets windowInsets2 = windowInsets;
                boolean zI = composer.I(windowInsets2);
                Object objF = composer.f();
                if (zI || objF == Composer.Companion.a) {
                    objF = new InsetsPaddingModifier(windowInsets2);
                    composer.C(objF);
                }
                composer.G();
                InsetsPaddingModifier insetsPaddingModifier = (InsetsPaddingModifier) objF;
                composer.G();
                return insetsPaddingModifier;
            }
        });
    }
}
