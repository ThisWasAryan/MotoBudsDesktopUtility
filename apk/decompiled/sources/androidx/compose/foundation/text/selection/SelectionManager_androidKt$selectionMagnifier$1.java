package androidx.compose.foundation.text.selection;

import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.foundation.Magnifier_androidKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.Handle;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import defpackage.j;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "Landroidx/compose/ui/Modifier;", "invoke", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class SelectionManager_androidKt$selectionMagnifier$1 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {
    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        Modifier modifier = (Modifier) obj;
        Composer composer = (Composer) obj2;
        ((Number) obj3).intValue();
        composer.e(-1914520728);
        final Density density = (Density) composer.w(CompositionLocalsKt.e);
        composer.e(-492369756);
        Object objF = composer.f();
        Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
        if (objF == composer$Companion$Empty$1) {
            objF = SnapshotStateKt.e(new IntSize(0L), StructuralEqualityPolicy.a);
            composer.C(objF);
        }
        composer.G();
        final MutableState mutableState = (MutableState) objF;
        final SelectionManager selectionManager = null;
        Function0<Offset> function0 = new Function0<Offset>() { // from class: androidx.compose.foundation.text.selection.SelectionManager_androidKt$selectionMagnifier$1.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                long jB;
                long j = ((IntSize) mutableState.getF()).a;
                SelectionManager selectionManager2 = selectionManager;
                Selection selectionD = selectionManager2.d();
                if (selectionD == null) {
                    jB = Offset.d;
                } else {
                    Handle handleC = selectionManager2.c();
                    int i = handleC == null ? -1 : SelectionManagerKt.WhenMappings.a[handleC.ordinal()];
                    if (i == -1) {
                        jB = Offset.d;
                    } else if (i == 1) {
                        jB = SelectionManagerKt.b(selectionManager2, j, selectionD.a);
                    } else {
                        if (i != 2) {
                            if (i != 3) {
                                y5.d();
                                return null;
                            }
                            j.m("SelectionContainer does not support cursor");
                            return null;
                        }
                        jB = SelectionManagerKt.b(selectionManager2, j, selectionD.b);
                    }
                }
                return new Offset(jB);
            }
        };
        composer.e(714923067);
        boolean zI = composer.I(mutableState) | composer.I(density);
        Object objF2 = composer.f();
        if (zI || objF2 == composer$Companion$Empty$1) {
            objF2 = new Function1<Function0<? extends Offset>, Modifier>() { // from class: androidx.compose.foundation.text.selection.SelectionManager_androidKt$selectionMagnifier$1$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj4) {
                    final Function0 function1 = (Function0) obj4;
                    Function1<Density, Offset> function2 = new Function1<Density, Offset>() { // from class: androidx.compose.foundation.text.selection.SelectionManager_androidKt$selectionMagnifier$1$2$1.1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj5) {
                            return new Offset(((Offset) function1.invoke()).a);
                        }
                    };
                    final Density density2 = density;
                    final MutableState mutableState2 = mutableState;
                    Function1<DpSize, Unit> function3 = new Function1<DpSize, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionManager_androidKt$selectionMagnifier$1$2$1.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj5) {
                            long j = ((DpSize) obj5).a;
                            float fB = DpSize.b(j);
                            Density density3 = density2;
                            mutableState2.setValue(new IntSize(IntSizeKt.a(density3.b1(fB), density3.b1(DpSize.a(j)))));
                            return Unit.a;
                        }
                    };
                    SemanticsPropertyKey semanticsPropertyKey = Magnifier_androidKt.a;
                    return Magnifier_androidKt.a(function2, function3);
                }
            };
            composer.C(objF2);
        }
        composer.G();
        AnimationVector2D animationVector2D = SelectionMagnifierKt.a;
        Modifier modifierA = ComposedModifierKt.a(modifier, InspectableValueKt.a(), new SelectionMagnifierKt$animatedSelectionMagnifier$1(function0, (Function1) objF2));
        composer.G();
        return modifierA;
    }
}
