package androidx.compose.material3;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import defpackage.e3;
import defpackage.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "(Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class ListItemKt$ListItem$decoratedLeadingContent$1$1 extends Lambda implements Function2<Composer, Integer, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Composer composer = (Composer) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && composer.r()) {
            composer.v();
            return Unit.a;
        }
        Modifier modifierJ = PaddingKt.j(Modifier.Companion.f, 0.0f, 0.0f, 16.0f, 0.0f, 11);
        composer.e(733328855);
        MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, false, composer);
        composer.e(-1323940314);
        int p = composer.getP();
        PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer.z();
        ComposeUiNode.b.getClass();
        Function0 function0 = ComposeUiNode.Companion.b;
        ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierJ);
        if (composer.s() == null) {
            ComposablesKt.b();
            throw null;
        }
        composer.q();
        if (composer.getO()) {
            composer.t(function0);
        } else {
            composer.A();
        }
        Updater.a(composer, measurePolicyC, ComposeUiNode.Companion.g);
        Updater.a(composer, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
        Function2 function2 = ComposeUiNode.Companion.j;
        if (composer.getO() || !Intrinsics.a(composer.f(), Integer.valueOf(p))) {
            e3.t(p, composer, p, function2);
        }
        l.w(0, composableLambdaImplC, new SkippableUpdater(composer), composer, 2058660585);
        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = ContentColorKt.a;
        throw null;
    }
}
