package androidx.compose.material3;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import defpackage.e3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "(Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class ChipKt$InputChip$2 extends Lambda implements Function2<Composer, Integer, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Composer composer = (Composer) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && composer.r()) {
            composer.v();
            return Unit.a;
        }
        composer.e(946467138);
        final float f = 0.0f;
        final Shape shape = null;
        boolean zG = composer.g(0.0f) | composer.I(null);
        Object objF = composer.f();
        if (zG || objF == Composer.Companion.a) {
            objF = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.ChipKt$InputChip$2$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj3) {
                    GraphicsLayerScope graphicsLayerScope = (GraphicsLayerScope) obj3;
                    graphicsLayerScope.q(f);
                    graphicsLayerScope.z0(shape);
                    graphicsLayerScope.Z0(true);
                    return Unit.a;
                }
            };
            composer.C(objF);
        }
        composer.G();
        Modifier modifierA = GraphicsLayerModifierKt.a(Modifier.Companion.f, (Function1) objF);
        composer.e(733328855);
        MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.d, false, composer);
        composer.e(-1323940314);
        int p = composer.getP();
        PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer.z();
        ComposeUiNode.b.getClass();
        Function0 function0 = ComposeUiNode.Companion.b;
        ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierA);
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
        e3.w(composer, composableLambdaImplC, composer, 0, 2058660585);
        throw null;
    }
}
