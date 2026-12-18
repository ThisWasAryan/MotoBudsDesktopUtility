package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.State;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.e3;
import defpackage.j;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0000\n\u0002\b\u0002¨\u0006\u0002²\u0006\f\u0010\u0001\u001a\u00020\u00008\nX\u008a\u0084\u0002"}, d2 = {"", "typeface", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class HeightInLinesModifierKt {
    public static final Modifier a(Modifier modifier, final TextStyle textStyle, final int i, final int i2) {
        return ComposedModifierKt.a(modifier, InspectableValueKt.a(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.text.HeightInLinesModifierKt$heightInLines$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object g(Object obj, Object obj2, Object obj3) {
                Composer composer = (Composer) obj2;
                ((Number) obj3).intValue();
                composer.e(408240218);
                int i3 = i;
                int i4 = i2;
                HeightInLinesModifierKt.b(i3, i4);
                Modifier.Companion companion = Modifier.Companion.f;
                if (i3 == 1 && i4 == Integer.MAX_VALUE) {
                    composer.G();
                    return companion;
                }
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
                    int i5 = fontStyle != null ? fontStyle.a : 0;
                    FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                    objF2 = resolver.a(fontFamily, fontWeight, i5, fontSynthesis != null ? fontSynthesis.a : 1);
                    composer.C(objF2);
                }
                composer.G();
                State state = (State) objF2;
                Object[] objArr = {density, resolver, textStyle2, layoutDirection, state.getF()};
                composer.e(-568225417);
                boolean zI3 = false;
                for (int i6 = 0; i6 < 5; i6++) {
                    zI3 |= composer.I(objArr[i6]);
                }
                Object objF3 = composer.f();
                if (zI3 || objF3 == composer$Companion$Empty$1) {
                    objF3 = Integer.valueOf((int) (TextFieldDelegateKt.a(textStyle3, density, resolver, TextFieldDelegateKt.a, 1) & 4294967295L));
                    composer.C(objF3);
                }
                composer.G();
                int iIntValue = ((Number) objF3).intValue();
                Object[] objArr2 = {density, resolver, textStyle2, layoutDirection, state.getF()};
                composer.e(-568225417);
                boolean zI4 = false;
                for (int i7 = 0; i7 < 5; i7++) {
                    zI4 |= composer.I(objArr2[i7]);
                }
                Object objF4 = composer.f();
                if (zI4 || objF4 == composer$Companion$Empty$1) {
                    StringBuilder sb = new StringBuilder();
                    String str = TextFieldDelegateKt.a;
                    sb.append(str);
                    sb.append('\n');
                    sb.append(str);
                    objF4 = Integer.valueOf((int) (TextFieldDelegateKt.a(textStyle3, density, resolver, sb.toString(), 2) & 4294967295L));
                    composer.C(objF4);
                }
                composer.G();
                int iIntValue2 = ((Number) objF4).intValue() - iIntValue;
                Integer numValueOf = i3 == 1 ? null : Integer.valueOf(((i3 - 1) * iIntValue2) + iIntValue);
                Integer numValueOf2 = i4 != Integer.MAX_VALUE ? Integer.valueOf(((i4 - 1) * iIntValue2) + iIntValue) : null;
                Modifier modifierD = SizeKt.d(companion, numValueOf != null ? density.n(numValueOf.intValue()) : Float.NaN, numValueOf2 != null ? density.n(numValueOf2.intValue()) : Float.NaN);
                composer.G();
                return modifierD;
            }
        });
    }

    public static final void b(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            j.v(wa.d(i, i2, "both minLines ", " and maxLines ", " must be greater than zero"));
        } else {
            if (i <= i2) {
                return;
            }
            j.v(e3.e(i, i2, "minLines ", " must be less than or equal to maxLines "));
        }
    }
}
