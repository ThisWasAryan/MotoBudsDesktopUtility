package androidx.compose.foundation.layout;

import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import defpackage.e3;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SpacerKt {
    public static final void a(Composer composer, Modifier modifier) {
        composer.e(-72882467);
        composer.e(544976794);
        int p = composer.getP();
        Modifier modifierC = ComposedModifierKt.c(composer, modifier);
        PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer.z();
        ComposeUiNode.b.getClass();
        final Function0 function0 = ComposeUiNode.Companion.b;
        composer.e(1405779621);
        if (composer.s() == null) {
            ComposablesKt.b();
            throw null;
        }
        composer.q();
        if (composer.getO()) {
            composer.t(new Function0<ComposeUiNode>() { // from class: androidx.compose.foundation.layout.SpacerKt$Spacer$$inlined$Layout$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return function0.invoke();
                }
            });
        } else {
            composer.A();
        }
        Updater.a(composer, SpacerMeasurePolicy.a, ComposeUiNode.Companion.g);
        Updater.a(composer, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
        Updater.a(composer, modifierC, ComposeUiNode.Companion.d);
        Function2 function2 = ComposeUiNode.Companion.j;
        if (composer.getO() || !Intrinsics.a(composer.f(), Integer.valueOf(p))) {
            e3.t(p, composer, p, function2);
        }
        composer.H();
        composer.G();
        composer.G();
        composer.G();
    }
}
