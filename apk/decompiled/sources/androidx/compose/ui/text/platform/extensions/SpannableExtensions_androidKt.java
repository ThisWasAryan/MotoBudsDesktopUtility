package androidx.compose.ui.text.platform.extensions;

import android.graphics.Typeface;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.ScaleXSpan;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.AnnotatedStringKt;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.android.style.BaselineShiftSpan;
import androidx.compose.ui.text.android.style.FontFeatureSpan;
import androidx.compose.ui.text.android.style.LetterSpacingSpanEm;
import androidx.compose.ui.text.android.style.LetterSpacingSpanPx;
import androidx.compose.ui.text.android.style.ShadowSpan;
import androidx.compose.ui.text.android.style.SkewXSpan;
import androidx.compose.ui.text.android.style.TextDecorationSpan;
import androidx.compose.ui.text.android.style.TypefaceSpan;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.platform.style.DrawStyleSpan;
import androidx.compose.ui.text.platform.style.ShaderBrushSpan;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextForegroundStyle;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitType;
import defpackage.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SpannableExtensions_androidKt {
    public static final float a(long j, float f, Density density) {
        float fC;
        long jB = TextUnit.b(j);
        if (TextUnitType.a(jB, 4294967296L)) {
            if (density.getH() <= 1.05d) {
                return density.p1(j);
            }
            fC = TextUnit.c(j) / TextUnit.c(density.l(f));
        } else {
            if (!TextUnitType.a(jB, 8589934592L)) {
                return Float.NaN;
            }
            fC = TextUnit.c(j);
        }
        return fC * f;
    }

    public static final void b(Spannable spannable, long j, int i, int i2) {
        if (j != Color.g) {
            spannable.setSpan(new ForegroundColorSpan(ColorKt.h(j)), i, i2, 33);
        }
    }

    public static final void c(Spannable spannable, long j, Density density, int i, int i2) {
        long jB = TextUnit.b(j);
        if (TextUnitType.a(jB, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(MathKt.b(density.p1(j)), false), i, i2, 33);
        } else if (TextUnitType.a(jB, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(TextUnit.c(j)), i, i2, 33);
        }
    }

    public static final void d(final Spannable spannable, TextStyle textStyle, List list, Density density, final Function4 function4) {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList(list.size());
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            Object obj2 = ((AnnotatedString.Range) obj).a;
            SpanStyle spanStyle = (SpanStyle) obj2;
            if (spanStyle.fontFamily != null || spanStyle.fontStyle != null || spanStyle.fontWeight != null || ((SpanStyle) obj2).fontSynthesis != null) {
                arrayList2.add(obj);
            }
        }
        SpanStyle spanStyle2 = textStyle.a;
        FontFamily fontFamily = spanStyle2.fontFamily;
        SpanStyle spanStyle3 = (fontFamily == null && spanStyle2.fontStyle == null && spanStyle2.fontWeight == null && spanStyle2.fontSynthesis == null) ? null : new SpanStyle(0L, 0L, spanStyle2.fontWeight, spanStyle2.fontStyle, spanStyle2.fontSynthesis, fontFamily, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, 65475);
        Function3<SpanStyle, Integer, Integer, Unit> function3 = new Function3<SpanStyle, Integer, Integer, Unit>() { // from class: androidx.compose.ui.text.platform.extensions.SpannableExtensions_androidKt$setFontAttributes$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object g(Object obj3, Object obj4, Object obj5) {
                SpanStyle spanStyle4 = (SpanStyle) obj3;
                int iIntValue = ((Number) obj4).intValue();
                int iIntValue2 = ((Number) obj5).intValue();
                FontFamily fontFamily2 = spanStyle4.fontFamily;
                FontWeight fontWeight = spanStyle4.fontWeight;
                if (fontWeight == null) {
                    fontWeight = FontWeight.j;
                }
                FontStyle fontStyle = spanStyle4.fontStyle;
                FontStyle fontStyle2 = new FontStyle(fontStyle != null ? fontStyle.a : 0);
                FontSynthesis fontSynthesis = spanStyle4.fontSynthesis;
                spannable.setSpan(new TypefaceSpan((Typeface) function4.k(fontFamily2, fontWeight, fontStyle2, new FontSynthesis(fontSynthesis != null ? fontSynthesis.a : 1))), iIntValue, iIntValue2, 33);
                return Unit.a;
            }
        };
        if (arrayList2.size() > 1) {
            int size2 = arrayList2.size();
            int i3 = size2 * 2;
            Integer[] numArr = new Integer[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                numArr[i4] = 0;
            }
            int size3 = arrayList2.size();
            for (int i5 = 0; i5 < size3; i5++) {
                AnnotatedString.Range range = (AnnotatedString.Range) arrayList2.get(i5);
                numArr[i5] = Integer.valueOf(range.b);
                numArr[i5 + size2] = Integer.valueOf(range.c);
            }
            Integer[] numArr2 = numArr;
            if (numArr2.length > 1) {
                Arrays.sort(numArr2);
            }
            if (i3 == 0) {
                j.z("Array is empty.");
                return;
            }
            int iIntValue = numArr[0].intValue();
            int i6 = 0;
            while (i6 < i3) {
                Integer num = numArr[i6];
                int iIntValue2 = num.intValue();
                if (iIntValue2 == iIntValue) {
                    arrayList = arrayList2;
                } else {
                    int size4 = arrayList2.size();
                    int i7 = i;
                    SpanStyle spanStyle4 = spanStyle3;
                    while (i7 < size4) {
                        AnnotatedString.Range range2 = (AnnotatedString.Range) arrayList2.get(i7);
                        int i8 = range2.b;
                        ArrayList arrayList3 = arrayList2;
                        int i9 = range2.c;
                        if (i8 != i9 && AnnotatedStringKt.c(iIntValue, iIntValue2, i8, i9)) {
                            SpanStyle spanStyleC = (SpanStyle) range2.a;
                            if (spanStyle4 != null) {
                                spanStyleC = spanStyle4.c(spanStyleC);
                            }
                            spanStyle4 = spanStyleC;
                        }
                        i7++;
                        arrayList2 = arrayList3;
                    }
                    arrayList = arrayList2;
                    if (spanStyle4 != null) {
                        function3.g(spanStyle4, Integer.valueOf(iIntValue), num);
                    }
                    iIntValue = iIntValue2;
                }
                i6++;
                arrayList2 = arrayList;
                i = 0;
            }
        } else if (!arrayList2.isEmpty()) {
            SpanStyle spanStyleC2 = (SpanStyle) ((AnnotatedString.Range) arrayList2.get(0)).a;
            if (spanStyle3 != null) {
                spanStyleC2 = spanStyle3.c(spanStyleC2);
            }
            function3.g(spanStyleC2, Integer.valueOf(((AnnotatedString.Range) arrayList2.get(0)).b), Integer.valueOf(((AnnotatedString.Range) arrayList2.get(0)).c));
        }
        int size5 = list.size();
        boolean z = false;
        for (int i10 = 0; i10 < size5; i10++) {
            AnnotatedString.Range range3 = (AnnotatedString.Range) list.get(i10);
            int i11 = range3.b;
            Object obj3 = range3.a;
            int i12 = range3.c;
            if (i11 >= 0 && i11 < spannable.length() && i12 > i11 && i12 <= spannable.length()) {
                int i13 = range3.b;
                int i14 = range3.c;
                SpanStyle spanStyle5 = (SpanStyle) obj3;
                BaselineShift baselineShift = spanStyle5.baselineShift;
                TextForegroundStyle textForegroundStyle = spanStyle5.a;
                if (baselineShift != null) {
                    spannable.setSpan(new BaselineShiftSpan(baselineShift.a), i13, i14, 33);
                }
                b(spannable, textForegroundStyle.getA(), i13, i14);
                Brush brushE = textForegroundStyle.e();
                float b = textForegroundStyle.getB();
                if (brushE != null) {
                    if (brushE instanceof SolidColor) {
                        b(spannable, ((SolidColor) brushE).a, i13, i14);
                    } else {
                        spannable.setSpan(new ShaderBrushSpan((ShaderBrush) brushE, b), i13, i14, 33);
                    }
                }
                TextDecoration textDecoration = spanStyle5.background;
                if (textDecoration != null) {
                    spannable.setSpan(new TextDecorationSpan(textDecoration.a(TextDecoration.c), textDecoration.a(TextDecoration.d)), i13, i14, 33);
                }
                c(spannable, spanStyle5.fontSize, density, i13, i14);
                String str = spanStyle5.fontFeatureSettings;
                if (str != null) {
                    spannable.setSpan(new FontFeatureSpan(str), i13, i14, 33);
                }
                TextGeometricTransform textGeometricTransform = spanStyle5.textGeometricTransform;
                if (textGeometricTransform != null) {
                    spannable.setSpan(new ScaleXSpan(textGeometricTransform.a), i13, i14, 33);
                    spannable.setSpan(new SkewXSpan(textGeometricTransform.b), i13, i14, 33);
                }
                LocaleList localeList = spanStyle5.localeList;
                if (localeList != null) {
                    spannable.setSpan(LocaleListHelperMethods.a.a(localeList), i13, i14, 33);
                }
                long j = spanStyle5.l;
                if (j != Color.g) {
                    spannable.setSpan(new BackgroundColorSpan(ColorKt.h(j)), i13, i14, 33);
                }
                Shadow shadow = spanStyle5.shadow;
                if (shadow != null) {
                    long j2 = shadow.b;
                    int iH = ColorKt.h(shadow.a);
                    float fD = Offset.d(j2);
                    float fE = Offset.e(j2);
                    float f = shadow.c;
                    if (f == 0.0f) {
                        f = Float.MIN_VALUE;
                    }
                    spannable.setSpan(new ShadowSpan(fD, fE, f, iH), i13, i14, 33);
                }
                DrawStyle drawStyle = spanStyle5.drawStyle;
                if (drawStyle != null) {
                    spannable.setSpan(new DrawStyleSpan(drawStyle), i13, i14, 33);
                }
                if (TextUnitType.a(TextUnit.b(spanStyle5.letterSpacing), 4294967296L) || TextUnitType.a(TextUnit.b(spanStyle5.letterSpacing), 8589934592L)) {
                    z = true;
                }
            }
        }
        if (z) {
            int size6 = list.size();
            for (int i15 = 0; i15 < size6; i15++) {
                AnnotatedString.Range range4 = (AnnotatedString.Range) list.get(i15);
                int i16 = range4.b;
                int i17 = range4.c;
                SpanStyle spanStyle6 = (SpanStyle) range4.a;
                if (i16 >= 0 && i16 < spannable.length() && i17 > i16 && i17 <= spannable.length()) {
                    long j3 = spanStyle6.letterSpacing;
                    long jB = TextUnit.b(j3);
                    Object letterSpacingSpanPx = TextUnitType.a(jB, 4294967296L) ? new LetterSpacingSpanPx(density.p1(j3)) : TextUnitType.a(jB, 8589934592L) ? new LetterSpacingSpanEm(TextUnit.c(j3)) : null;
                    if (letterSpacingSpanPx != null) {
                        spannable.setSpan(letterSpacingSpanPx, i16, i17, 33);
                    }
                }
            }
        }
    }
}
