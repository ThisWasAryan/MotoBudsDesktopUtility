package androidx.compose.foundation.text.selection;

import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.foundation.Magnifier_androidKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.TextFieldState;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002¨\u0006\u0002²\u0006\u000e\u0010\u0001\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/unit/IntSize;", "magnifierSize", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class TextFieldSelectionManager_androidKt {
    public static final Modifier a(final TextFieldSelectionManager textFieldSelectionManager) {
        SemanticsPropertyKey semanticsPropertyKey = Magnifier_androidKt.a;
        return ComposedModifierKt.a(Modifier.Companion.f, InspectableValueKt.a(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$textFieldMagnifier$1
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object g(Object obj, Object obj2, Object obj3) {
                Modifier modifier = (Modifier) obj;
                Composer composer = (Composer) obj2;
                ((Number) obj3).intValue();
                composer.e(1980580247);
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
                final TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                Function0<Offset> function0 = new Function0<Offset>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$textFieldMagnifier$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        long jA;
                        long j;
                        TextLayoutResultProxy textLayoutResultProxyD;
                        TextFieldState textFieldState;
                        AnnotatedString annotatedString;
                        long j2 = ((IntSize) mutableState.getF()).a;
                        TextFieldSelectionManager textFieldSelectionManager3 = textFieldSelectionManager2;
                        Offset offsetG = textFieldSelectionManager3.g();
                        if (offsetG != null) {
                            long j3 = offsetG.a;
                            TextFieldState textFieldState2 = textFieldSelectionManager3.d;
                            AnnotatedString annotatedString2 = textFieldState2 != null ? textFieldState2.a.a : null;
                            if (annotatedString2 == null || annotatedString2.f.length() == 0) {
                                jA = Offset.d;
                            } else {
                                Handle handle = (Handle) textFieldSelectionManager3.o.getF();
                                int i = handle == null ? -1 : TextFieldSelectionManagerKt.WhenMappings.a[handle.ordinal()];
                                if (i != -1) {
                                    if (i == 1 || i == 2) {
                                        long j4 = textFieldSelectionManager3.i().b;
                                        int i2 = TextRange.c;
                                        j = j4 >> 32;
                                    } else {
                                        if (i != 3) {
                                            y5.d();
                                            return null;
                                        }
                                        long j5 = textFieldSelectionManager3.i().b;
                                        int i3 = TextRange.c;
                                        j = j5 & 4294967295L;
                                    }
                                    int i4 = (int) j;
                                    TextFieldState textFieldState3 = textFieldSelectionManager3.d;
                                    if (textFieldState3 == null || (textLayoutResultProxyD = textFieldState3.d()) == null || (textFieldState = textFieldSelectionManager3.d) == null || (annotatedString = textFieldState.a.a) == null) {
                                        jA = Offset.d;
                                    } else {
                                        int iC = RangesKt.c(textFieldSelectionManager3.b.b(i4), 0, annotatedString.f.length());
                                        float fD = Offset.d(textLayoutResultProxyD.d(j3));
                                        TextLayoutResult textLayoutResult = textLayoutResultProxyD.a;
                                        int iG = textLayoutResult.g(iC);
                                        float fI = textLayoutResult.i(iG);
                                        float fJ = textLayoutResult.j(iG);
                                        float fB = RangesKt.b(fD, Math.min(fI, fJ), Math.max(fI, fJ));
                                        if (Math.abs(fD - fB) > ((int) (j2 >> 32)) / 2) {
                                            jA = Offset.d;
                                        } else {
                                            float fL = textLayoutResult.l(iG);
                                            jA = OffsetKt.a(fB, ((textLayoutResult.e(iG) - fL) / 2.0f) + fL);
                                        }
                                    }
                                } else {
                                    jA = Offset.d;
                                }
                            }
                        } else {
                            jA = Offset.d;
                        }
                        return new Offset(jA);
                    }
                };
                composer.e(-233457119);
                boolean zI = composer.I(mutableState) | composer.I(density);
                Object objF2 = composer.f();
                if (zI || objF2 == composer$Companion$Empty$1) {
                    objF2 = new Function1<Function0<? extends Offset>, Modifier>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$textFieldMagnifier$1$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj4) {
                            final Function0 function1 = (Function0) obj4;
                            Function1<Density, Offset> function2 = new Function1<Density, Offset>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$textFieldMagnifier$1$2$1.1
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
                            Function1<DpSize, Unit> function3 = new Function1<DpSize, Unit>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$textFieldMagnifier$1$2$1.2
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
                            SemanticsPropertyKey semanticsPropertyKey2 = Magnifier_androidKt.a;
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
        });
    }
}
