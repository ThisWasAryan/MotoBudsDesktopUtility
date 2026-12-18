package androidx.compose.ui.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.intl.PlatformLocaleKt;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineBreak;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextForegroundStyle;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.TextUnitKt;
import defpackage.y5;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class TextStyleKt {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[LayoutDirection.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static final TextStyle a(TextStyle textStyle, LayoutDirection layoutDirection) {
        int i;
        SpanStyle spanStyle = textStyle.a;
        int i2 = SpanStyleKt.e;
        TextForegroundStyle textForegroundStyle = spanStyle.a;
        long j = spanStyle.letterSpacing;
        TextForegroundStyle textForegroundStyleC = textForegroundStyle.c(SpanStyleKt$resolveSpanStyleDefaults$1.g);
        long j2 = spanStyle.fontSize;
        if (TextUnitKt.c(j2)) {
            j2 = SpanStyleKt.a;
        }
        long j3 = j2;
        FontWeight fontWeight = spanStyle.fontWeight;
        if (fontWeight == null) {
            fontWeight = FontWeight.j;
        }
        FontWeight fontWeight2 = fontWeight;
        FontStyle fontStyle = spanStyle.fontStyle;
        FontStyle fontStyle2 = new FontStyle(fontStyle != null ? fontStyle.a : 0);
        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
        FontSynthesis fontSynthesis2 = new FontSynthesis(fontSynthesis != null ? fontSynthesis.a : 1);
        FontFamily fontFamily = spanStyle.fontFamily;
        if (fontFamily == null) {
            fontFamily = FontFamily.f;
        }
        FontFamily fontFamily2 = fontFamily;
        String str = spanStyle.fontFeatureSettings;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        if (TextUnitKt.c(j)) {
            j = SpanStyleKt.b;
        }
        long j4 = j;
        BaselineShift baselineShift = spanStyle.baselineShift;
        BaselineShift baselineShift2 = new BaselineShift(baselineShift != null ? baselineShift.a : 0.0f);
        TextGeometricTransform textGeometricTransform = spanStyle.textGeometricTransform;
        if (textGeometricTransform == null) {
            textGeometricTransform = TextGeometricTransform.c;
        }
        TextGeometricTransform textGeometricTransform2 = textGeometricTransform;
        LocaleList localeListA = spanStyle.localeList;
        if (localeListA == null) {
            localeListA = PlatformLocaleKt.a.a();
        }
        LocaleList localeList = localeListA;
        long j5 = spanStyle.l;
        if (j5 == Color.g) {
            j5 = SpanStyleKt.c;
        }
        long j6 = j5;
        TextDecoration textDecoration = spanStyle.background;
        if (textDecoration == null) {
            textDecoration = TextDecoration.b;
        }
        TextDecoration textDecoration2 = textDecoration;
        Shadow shadow = spanStyle.shadow;
        if (shadow == null) {
            shadow = Shadow.d;
        }
        Shadow shadow2 = shadow;
        PlatformSpanStyle platformSpanStyle = spanStyle.platformStyle;
        DrawStyle drawStyle = spanStyle.drawStyle;
        if (drawStyle == null) {
            drawStyle = Fill.a;
        }
        SpanStyle spanStyle2 = new SpanStyle(textForegroundStyleC, j3, fontWeight2, fontStyle2, fontSynthesis2, fontFamily2, str2, j4, baselineShift2, textGeometricTransform2, localeList, j6, textDecoration2, shadow2, platformSpanStyle, drawStyle);
        ParagraphStyle paragraphStyle = textStyle.b;
        int i3 = ParagraphStyleKt.b;
        int i4 = paragraphStyle.a;
        long j7 = paragraphStyle.c;
        int i5 = 5;
        if (i4 == Integer.MIN_VALUE) {
            i4 = 5;
        }
        int i6 = paragraphStyle.b;
        if (i6 == 3) {
            int iOrdinal = layoutDirection.ordinal();
            if (iOrdinal != 0) {
                i = 1;
                if (iOrdinal != 1) {
                    y5.d();
                    return null;
                }
            } else {
                i = 1;
                i5 = 4;
            }
        } else {
            i = 1;
            if (i6 == Integer.MIN_VALUE) {
                int iOrdinal2 = layoutDirection.ordinal();
                if (iOrdinal2 == 0) {
                    i5 = 1;
                } else {
                    if (iOrdinal2 != 1) {
                        y5.d();
                        return null;
                    }
                    i5 = 2;
                }
            } else {
                i5 = i6;
            }
        }
        if (TextUnitKt.c(j7)) {
            j7 = ParagraphStyleKt.a;
        }
        long j8 = j7;
        TextIndent textIndent = paragraphStyle.d;
        if (textIndent == null) {
            textIndent = TextIndent.c;
        }
        TextIndent textIndent2 = textIndent;
        PlatformParagraphStyle platformParagraphStyle = paragraphStyle.e;
        LineHeightStyle lineHeightStyle = paragraphStyle.f;
        int i7 = paragraphStyle.g;
        if (i7 == 0) {
            i7 = LineBreak.b;
        }
        int i8 = i7;
        int i9 = paragraphStyle.h;
        int i10 = i9 == Integer.MIN_VALUE ? i : i9;
        TextMotion textMotion = paragraphStyle.i;
        if (textMotion == null) {
            textMotion = TextMotion.c;
        }
        return new TextStyle(spanStyle2, new ParagraphStyle(i4, i5, j8, textIndent2, platformParagraphStyle, lineHeightStyle, i8, i10, textMotion), textStyle.platformStyle);
    }
}
