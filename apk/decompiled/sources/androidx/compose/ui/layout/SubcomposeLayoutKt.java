package androidx.compose.ui.layout;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNode$Companion$ErrorMeasurePolicy$1;
import defpackage.l;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SubcomposeLayoutKt {
    public static final SubcomposeLayoutKt$ReusedSlotId$1 a = new SubcomposeLayoutKt$ReusedSlotId$1();

    public static final void a(final Modifier modifier, final Function2 function2, Composer composer, final int i, final int i2) {
        int i3;
        ComposerImpl composerImplO = composer.o(-1298353104);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (composerImplO.I(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= composerImplO.k(function2) ? 32 : 16;
        }
        if ((i3 & 91) == 18 && composerImplO.r()) {
            composerImplO.v();
        } else {
            if (i4 != 0) {
                modifier = Modifier.Companion.f;
            }
            composerImplO.e(-492369756);
            Object objF = composerImplO.f();
            if (objF == Composer.Companion.a) {
                objF = new SubcomposeLayoutState(NoOpSubcomposeSlotReusePolicy.a);
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            int i5 = i3 << 3;
            b((SubcomposeLayoutState) objF, modifier, function2, composerImplO, (i5 & 896) | (i5 & 112) | 8);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.layout.SubcomposeLayoutKt$SubcomposeLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(i | 1);
                    int i6 = i2;
                    SubcomposeLayoutKt.a(modifier, function2, (Composer) obj, iA, i6);
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(final SubcomposeLayoutState subcomposeLayoutState, final Modifier modifier, final Function2 function2, Composer composer, final int i) {
        ComposerImpl composerImplO = composer.o(-511989831);
        int i2 = composerImplO.P;
        CompositionContext compositionContextC = ComposablesKt.c(composerImplO);
        Modifier modifierC = ComposedModifierKt.c(composerImplO, modifier);
        PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
        LayoutNode$Companion$ErrorMeasurePolicy$1 layoutNode$Companion$ErrorMeasurePolicy$1 = LayoutNode.P;
        final Function0 function0A = LayoutNode.Companion.a();
        composerImplO.e(1405779621);
        composerImplO.q();
        if (composerImplO.O) {
            composerImplO.t(new Function0<LayoutNode>() { // from class: androidx.compose.ui.layout.SubcomposeLayoutKt$SubcomposeLayout$$inlined$ReusableComposeNode$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return function0A.invoke();
                }
            });
        } else {
            composerImplO.A();
        }
        Updater.a(composerImplO, subcomposeLayoutState, subcomposeLayoutState.c);
        Updater.a(composerImplO, compositionContextC, subcomposeLayoutState.d);
        Updater.a(composerImplO, function2, subcomposeLayoutState.e);
        ComposeUiNode.b.getClass();
        Updater.a(composerImplO, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
        Updater.a(composerImplO, modifierC, ComposeUiNode.Companion.d);
        Function2 function3 = ComposeUiNode.Companion.j;
        if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i2))) {
            l.v(i2, composerImplO, i2, function3);
        }
        composerImplO.T(true);
        composerImplO.T(false);
        if (!composerImplO.r()) {
            composerImplO.J(new Function0<Unit>() { // from class: androidx.compose.ui.layout.SubcomposeLayoutKt$SubcomposeLayout$4
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    LayoutNodeSubcompositionsState layoutNodeSubcompositionsStateA = subcomposeLayoutState.a();
                    LayoutNode layoutNode = layoutNodeSubcompositionsStateA.f;
                    if (layoutNodeSubcompositionsStateA.s != layoutNode.w().size()) {
                        Iterator it = layoutNodeSubcompositionsStateA.k.entrySet().iterator();
                        while (it.hasNext()) {
                            ((LayoutNodeSubcompositionsState.NodeState) ((Map.Entry) it.next()).getValue()).d = true;
                        }
                        if (!layoutNode.G.d) {
                            LayoutNode.Z(layoutNode, false, 3);
                        }
                    }
                    return Unit.a;
                }
            });
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.layout.SubcomposeLayoutKt$SubcomposeLayout$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(i | 1);
                    SubcomposeLayoutKt.b(subcomposeLayoutState, modifier, function2, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }
}
