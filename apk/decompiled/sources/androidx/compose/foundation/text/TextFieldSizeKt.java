package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.State;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0000\n\u0002\b\u0002¨\u0006\u0002²\u0006\f\u0010\u0001\u001a\u00020\u00008\nX\u008a\u0084\u0002"}, d2 = {"", "typeface", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class TextFieldSizeKt {
    public static final Modifier a(Modifier modifier, final TextStyle textStyle) {
        return ComposedModifierKt.a(modifier, InspectableValueKt.a(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.text.TextFieldSizeKt$textFieldMinSize$1
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object g(Object obj, Object obj2, Object obj3) {
                Composer composer = (Composer) obj2;
                ((Number) obj3).intValue();
                composer.e(1582736677);
                Density density = (Density) composer.w(CompositionLocalsKt.e);
                FontFamily.Resolver resolver = (FontFamily.Resolver) composer.w(CompositionLocalsKt.h);
                LayoutDirection layoutDirection = (LayoutDirection) composer.w(CompositionLocalsKt.k);
                composer.e(511388516);
                TextStyle textStyle2 = textStyle;
                boolean zI = composer.I(textStyle2) | composer.I(layoutDirection);
                Object objF = composer.f();
                Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
                if (zI || objF == composer$Companion$Empty$1) {
                    objF = TextStyleKt.a(textStyle2, layoutDirection);
                    composer.C(objF);
                }
                composer.G();
                TextStyle textStyle3 = (TextStyle) objF;
                composer.e(511388516);
                boolean zI2 = composer.I(resolver) | composer.I(textStyle3);
                Object objF2 = composer.f();
                if (zI2 || objF2 == composer$Companion$Empty$1) {
                    SpanStyle spanStyle = textStyle3.a;
                    FontFamily fontFamily = spanStyle.fontFamily;
                    FontWeight fontWeight = spanStyle.fontWeight;
                    if (fontWeight == null) {
                        fontWeight = FontWeight.j;
                    }
                    FontStyle fontStyle = spanStyle.fontStyle;
                    int i = fontStyle != null ? fontStyle.a : 0;
                    FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                    objF2 = resolver.a(fontFamily, fontWeight, i, fontSynthesis != null ? fontSynthesis.a : 1);
                    composer.C(objF2);
                }
                composer.G();
                State state = (State) objF2;
                composer.e(-492369756);
                Object objF3 = composer.f();
                Object obj4 = objF3;
                if (objF3 == composer$Companion$Empty$1) {
                    Object f = state.getF();
                    TextFieldSize textFieldSize = new TextFieldSize();
                    textFieldSize.a = layoutDirection;
                    textFieldSize.b = density;
                    textFieldSize.c = resolver;
                    textFieldSize.d = textStyle2;
                    textFieldSize.e = f;
                    textFieldSize.f = TextFieldDelegateKt.a(textStyle2, density, resolver, TextFieldDelegateKt.a, 1);
                    composer.C(textFieldSize);
                    obj4 = textFieldSize;
                }
                composer.G();
                final TextFieldSize textFieldSize2 = (TextFieldSize) obj4;
                Object f2 = state.getF();
                if (layoutDirection != textFieldSize2.a || !Intrinsics.a(density, textFieldSize2.b) || !Intrinsics.a(resolver, textFieldSize2.c) || !Intrinsics.a(textStyle3, textFieldSize2.d) || !Intrinsics.a(f2, textFieldSize2.e)) {
                    textFieldSize2.a = layoutDirection;
                    textFieldSize2.b = density;
                    textFieldSize2.c = resolver;
                    textFieldSize2.d = textStyle3;
                    textFieldSize2.e = f2;
                    textFieldSize2.f = TextFieldDelegateKt.a(textStyle3, density, resolver, TextFieldDelegateKt.a, 1);
                }
                Modifier modifierA = LayoutModifierKt.a(Modifier.Companion.f, new Function3<MeasureScope, Measurable, Constraints, MeasureResult>() { // from class: androidx.compose.foundation.text.TextFieldSizeKt$textFieldMinSize$1.1
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public final Object g(Object obj5, Object obj6, Object obj7) {
                        long j = ((Constraints) obj7).a;
                        SizeKt.b(Modifier.Companion.f, 0.0f, 3);
                        long j2 = textFieldSize2.f;
                        final Placeable placeableV = ((Measurable) obj6).v(Constraints.b(j, RangesKt.c((int) (j2 >> 32), Constraints.k(j), Constraints.i(j)), 0, RangesKt.c((int) (j2 & 4294967295L), Constraints.j(j), Constraints.h(j)), 0, 10));
                        return ((MeasureScope) obj5).V(placeableV.f, placeableV.g, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.text.TextFieldSizeKt.textFieldMinSize.1.1.1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj8) {
                                Placeable.PlacementScope.g((Placeable.PlacementScope) obj8, placeableV, 0, 0);
                                return Unit.a;
                            }
                        });
                    }
                });
                composer.G();
                return modifierA;
            }
        });
    }
}
