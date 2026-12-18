package androidx.compose.foundation;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.PainterModifierKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import defpackage.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ImageKt {
    public static final void a(final Painter painter, final String str, Modifier modifier, ContentScale contentScale, float f, ColorFilter colorFilter, Composer composer, final int i, final int i2) {
        ComposerImpl composerImplO = composer.o(1142754848);
        int i3 = i2 & 4;
        Modifier modifierB = Modifier.Companion.f;
        Modifier modifier2 = i3 != 0 ? modifierB : modifier;
        ContentScale contentScale2 = (i2 & 16) != 0 ? ContentScale.Companion.b : contentScale;
        float f2 = (i2 & 32) != 0 ? 1.0f : f;
        ColorFilter colorFilter2 = (i2 & 64) != 0 ? null : colorFilter;
        if (str != null) {
            composerImplO.e(-1521136142);
            boolean zI = composerImplO.I(str);
            Object objF = composerImplO.f();
            if (zI || objF == Composer.Companion.a) {
                objF = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                        SemanticsPropertiesKt.k(semanticsPropertyReceiver, str);
                        SemanticsPropertiesKt.q(semanticsPropertyReceiver, 5);
                        return Unit.a;
                    }
                };
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            modifierB = SemanticsModifierKt.b(modifierB, false, (Function1) objF);
        }
        Modifier modifierA = PainterModifierKt.a(ClipKt.b(modifier2.K(modifierB)), painter, contentScale2, f2, colorFilter2, 2);
        composerImplO.e(544976794);
        int i4 = composerImplO.P;
        Modifier modifierC = ComposedModifierKt.c(composerImplO, modifierA);
        PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
        ComposeUiNode.b.getClass();
        final Function0 function0 = ComposeUiNode.Companion.b;
        composerImplO.e(1405779621);
        composerImplO.q();
        if (composerImplO.O) {
            composerImplO.t(new Function0<ComposeUiNode>() { // from class: androidx.compose.foundation.ImageKt$Image$$inlined$Layout$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return function0.invoke();
                }
            });
        } else {
            composerImplO.A();
        }
        Updater.a(composerImplO, ImageKt$Image$1.a, ComposeUiNode.Companion.g);
        Updater.a(composerImplO, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
        Updater.a(composerImplO, modifierC, ComposeUiNode.Companion.d);
        Function2 function2 = ComposeUiNode.Companion.j;
        if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i4))) {
            l.v(i4, composerImplO, i4, function2);
        }
        composerImplO.T(true);
        composerImplO.T(false);
        composerImplO.T(false);
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            final Modifier modifier3 = modifier2;
            final ContentScale contentScale3 = contentScale2;
            final float f3 = f2;
            final ColorFilter colorFilter3 = colorFilter2;
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.ImageKt$Image$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    ImageKt.a(painter, str, modifier3, contentScale3, f3, colorFilter3, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }
}
