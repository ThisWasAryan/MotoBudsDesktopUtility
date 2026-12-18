package androidx.compose.ui.layout;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.CompositionLocalMapInjectionElement;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import defpackage.e3;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LayoutKt {
    public static final ComposableLambdaImpl a(final List list) {
        return new ComposableLambdaImpl(-1953651383, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.layout.LayoutKt$combineAsVirtualLayouts$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Composer composer = (Composer) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && composer.r()) {
                    composer.v();
                } else {
                    List list2 = list;
                    int size = list2.size();
                    for (int i = 0; i < size; i++) {
                        Function2 function2 = (Function2) list2.get(i);
                        int p = composer.getP();
                        ComposeUiNode.b.getClass();
                        Function0 function0 = ComposeUiNode.Companion.c;
                        composer.e(-692256719);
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
                        Function2 function3 = ComposeUiNode.Companion.j;
                        if (composer.getO() || !Intrinsics.a(composer.f(), Integer.valueOf(p))) {
                            e3.t(p, composer, p, function3);
                        }
                        function2.invoke(composer, 0);
                        composer.H();
                        composer.G();
                    }
                }
                return Unit.a;
            }
        }, true);
    }

    public static final ComposableLambdaImpl b(final Modifier modifier) {
        return new ComposableLambdaImpl(-55743822, new Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit>() { // from class: androidx.compose.ui.layout.LayoutKt$materializerOfWithCompositionLocalInjection$1
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object g(Object obj, Object obj2, Object obj3) {
                Composer composer = ((SkippableUpdater) obj).a;
                Composer composer2 = (Composer) obj2;
                ((Number) obj3).intValue();
                int p = composer2.getP();
                Modifier.Companion companion = Modifier.Companion.f;
                Modifier modifierC = modifier;
                if (modifierC != companion) {
                    modifierC = ComposedModifierKt.c(composer2, new CompositionLocalMapInjectionElement(composer2.z()).K(modifierC));
                }
                composer.e(509942095);
                ComposeUiNode.b.getClass();
                Updater.a(composer, modifierC, ComposeUiNode.Companion.d);
                Function2 function2 = ComposeUiNode.Companion.j;
                if (composer.getO() || !Intrinsics.a(composer.f(), Integer.valueOf(p))) {
                    e3.t(p, composer, p, function2);
                }
                composer.G();
                return Unit.a;
            }
        }, true);
    }

    public static final ComposableLambdaImpl c(final Modifier modifier) {
        return new ComposableLambdaImpl(-1586257396, new Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit>() { // from class: androidx.compose.ui.layout.LayoutKt$materializerOf$1
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object g(Object obj, Object obj2, Object obj3) {
                Composer composer = ((SkippableUpdater) obj).a;
                Composer composer2 = (Composer) obj2;
                ((Number) obj3).intValue();
                int p = composer2.getP();
                Modifier modifierC = ComposedModifierKt.c(composer2, modifier);
                composer.e(509942095);
                ComposeUiNode.b.getClass();
                Updater.a(composer, modifierC, ComposeUiNode.Companion.d);
                Function2 function2 = ComposeUiNode.Companion.j;
                if (composer.getO() || !Intrinsics.a(composer.f(), Integer.valueOf(p))) {
                    e3.t(p, composer, p, function2);
                }
                composer.G();
                return Unit.a;
            }
        }, true);
    }
}
