package androidx.compose.foundation.layout;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BoxKt {
    public static final MeasurePolicy a = new BoxMeasurePolicy(Alignment.Companion.a, false);
    public static final MeasurePolicy b = BoxKt$EmptyBoxMeasurePolicy$1.a;

    public static final void a(final Modifier modifier, Composer composer, final int i) {
        ComposerImpl composerImplO = composer.o(-211209833);
        if ((((composerImplO.I(modifier) ? 4 : 2) | i) & 11) == 2 && composerImplO.r()) {
            composerImplO.v();
        } else {
            composerImplO.e(544976794);
            int i2 = composerImplO.P;
            Modifier modifierC = ComposedModifierKt.c(composerImplO, modifier);
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
            ComposeUiNode.b.getClass();
            final Function0 function0 = ComposeUiNode.Companion.b;
            composerImplO.e(1405779621);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(new Function0<ComposeUiNode>() { // from class: androidx.compose.foundation.layout.BoxKt$Box$$inlined$Layout$1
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
            Updater.a(composerImplO, b, ComposeUiNode.Companion.g);
            Updater.a(composerImplO, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
            Updater.a(composerImplO, modifierC, ComposeUiNode.Companion.d);
            Function2 function2 = ComposeUiNode.Companion.j;
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i2))) {
                l.v(i2, composerImplO, i2, function2);
            }
            composerImplO.T(true);
            composerImplO.T(false);
            composerImplO.T(false);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>(i) { // from class: androidx.compose.foundation.layout.BoxKt$Box$2
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(1);
                    BoxKt.a(this.g, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(Placeable.PlacementScope placementScope, Placeable placeable, Measurable measurable, LayoutDirection layoutDirection, int i, int i2, BiasAlignment biasAlignment) {
        BiasAlignment biasAlignment2;
        Object v = measurable.getV();
        BoxChildDataNode boxChildDataNode = v instanceof BoxChildDataNode ? (BoxChildDataNode) v : null;
        Placeable.PlacementScope.f(placementScope, placeable, ((boxChildDataNode == null || (biasAlignment2 = boxChildDataNode.s) == null) ? biasAlignment : biasAlignment2).a(IntSizeKt.a(placeable.f, placeable.g), IntSizeKt.a(i, i2), layoutDirection));
    }

    public static final MeasurePolicy c(BiasAlignment biasAlignment, boolean z, Composer composer) {
        MeasurePolicy measurePolicy;
        composer.e(56522820);
        if (!biasAlignment.equals(Alignment.Companion.a) || z) {
            Boolean boolValueOf = Boolean.valueOf(z);
            composer.e(511388516);
            boolean zI = composer.I(boolValueOf) | composer.I(biasAlignment);
            Object objF = composer.f();
            if (zI || objF == Composer.Companion.a) {
                objF = new BoxMeasurePolicy(biasAlignment, z);
                composer.C(objF);
            }
            composer.G();
            measurePolicy = (MeasurePolicy) objF;
        } else {
            measurePolicy = a;
        }
        composer.G();
        return measurePolicy;
    }
}
