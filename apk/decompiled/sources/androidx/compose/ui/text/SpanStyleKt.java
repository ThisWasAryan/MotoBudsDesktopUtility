package androidx.compose.ui.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextForegroundStyle;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.unit.TextUnitType;
import androidx.compose.ui.util.MathHelpersKt;
import defpackage.h9;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SpanStyleKt {
    public static final long a = TextUnitKt.b(14);
    public static final long b = TextUnitKt.b(0);
    public static final long c;
    public static final long d;
    public static final /* synthetic */ int e = 0;

    static {
        int i = Color.h;
        c = Color.f;
        d = Color.b;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0145  */
    /* JADX WARN: Code duplicated, block: B:102:0x014b  */
    /* JADX WARN: Code duplicated, block: B:104:0x014f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0155  */
    /* JADX WARN: Code duplicated, block: B:108:0x0158  */
    /* JADX WARN: Code duplicated, block: B:111:0x0160  */
    /* JADX WARN: Code duplicated, block: B:112:0x0162  */
    /* JADX WARN: Code duplicated, block: B:114:0x0166  */
    /* JADX WARN: Code duplicated, block: B:116:0x016b  */
    /* JADX WARN: Code duplicated, block: B:119:0x0172  */
    /* JADX WARN: Code duplicated, block: B:121:0x0176  */
    /* JADX WARN: Code duplicated, block: B:122:0x0179  */
    /* JADX WARN: Code duplicated, block: B:79:0x010b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0027 A[PHI: r10
  0x0027: PHI (r10v8 long) = 
  (r10v1 long)
  (r10v1 long)
  (r10v1 long)
  (r10v1 long)
  (r10v1 long)
  (r10v1 long)
  (r10v1 long)
  (r10v1 long)
  (r10v1 long)
  (r10v1 long)
  (r10v1 long)
  (r10v9 long)
 binds: [B:36:0x0088, B:48:0x00b2, B:45:0x00a8, B:42:0x009e, B:39:0x0094, B:34:0x007c, B:29:0x006f, B:25:0x005f, B:22:0x0059, B:19:0x004f, B:16:0x0045, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:80:0x0110  */
    /* JADX WARN: Code duplicated, block: B:83:0x011c  */
    /* JADX WARN: Code duplicated, block: B:87:0x0125  */
    /* JADX WARN: Code duplicated, block: B:89:0x0129  */
    /* JADX WARN: Code duplicated, block: B:90:0x012c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0130  */
    /* JADX WARN: Code duplicated, block: B:94:0x0134  */
    /* JADX WARN: Code duplicated, block: B:96:0x0138  */
    /* JADX WARN: Code duplicated, block: B:99:0x0140  */
    public static final SpanStyle a(SpanStyle spanStyle, long j, Brush brush, float f, long j2, FontWeight fontWeight, FontStyle fontStyle, FontSynthesis fontSynthesis, FontFamily fontFamily, String str, long j3, BaselineShift baselineShift, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j4, TextDecoration textDecoration, Shadow shadow, PlatformSpanStyle platformSpanStyle, DrawStyle drawStyle) {
        long j5;
        TextGeometricTransform textGeometricTransform2;
        long j6;
        TextForegroundStyle textForegroundStyleB;
        FontWeight fontWeight2;
        long j7;
        LocaleList localeList2;
        long j8;
        PlatformSpanStyle platformSpanStyle2;
        DrawStyle drawStyle2;
        FontStyle fontStyle2 = fontStyle;
        FontSynthesis fontSynthesis2 = fontSynthesis;
        FontFamily fontFamily2 = fontFamily;
        String str2 = str;
        BaselineShift baselineShift2 = baselineShift;
        TextDecoration textDecoration2 = textDecoration;
        Shadow shadow2 = shadow;
        if (!TextUnitKt.c(j2)) {
            j5 = j2;
            if (!TextUnit.a(j5, spanStyle.fontSize)) {
                textGeometricTransform2 = textGeometricTransform;
                j6 = j4;
            }
            if (brush != null) {
                textForegroundStyleB = TextForegroundStyle.Companion.a(brush, f);
            } else {
                textForegroundStyleB = TextForegroundStyle.Companion.b(j);
            }
            TextForegroundStyle textForegroundStyleD = spanStyle.a.d(textForegroundStyleB);
            if (fontFamily2 == null) {
                fontFamily2 = spanStyle.fontFamily;
            }
            if (TextUnitKt.c(j5)) {
                j5 = spanStyle.fontSize;
            }
            if (fontWeight == null) {
                fontWeight2 = spanStyle.fontWeight;
            } else {
                fontWeight2 = fontWeight;
            }
            if (fontStyle2 == null) {
                fontStyle2 = spanStyle.fontStyle;
            }
            if (fontSynthesis2 == null) {
                fontSynthesis2 = spanStyle.fontSynthesis;
            }
            if (str2 == null) {
                str2 = spanStyle.fontFeatureSettings;
            }
            if (TextUnitKt.c(j3)) {
                j7 = spanStyle.letterSpacing;
            } else {
                j7 = j3;
            }
            if (baselineShift2 == null) {
                baselineShift2 = spanStyle.baselineShift;
            }
            if (textGeometricTransform2 == null) {
                textGeometricTransform2 = spanStyle.textGeometricTransform;
            }
            long j9 = j7;
            if (localeList == null) {
                localeList2 = spanStyle.localeList;
            } else {
                localeList2 = localeList;
            }
            if (j6 != Color.g) {
                j8 = j6;
            } else {
                j8 = spanStyle.l;
            }
            if (textDecoration2 == null) {
                textDecoration2 = spanStyle.background;
            }
            if (shadow2 == null) {
                shadow2 = spanStyle.shadow;
            }
            platformSpanStyle2 = spanStyle.platformStyle;
            if (platformSpanStyle2 == null) {
                platformSpanStyle2 = platformSpanStyle;
            }
            if (drawStyle == null) {
                drawStyle2 = spanStyle.drawStyle;
            } else {
                drawStyle2 = drawStyle;
            }
            return new SpanStyle(textForegroundStyleD, j5, fontWeight2, fontStyle2, fontSynthesis2, fontFamily2, str2, j9, baselineShift2, textGeometricTransform2, localeList2, j8, textDecoration2, shadow2, platformSpanStyle2, drawStyle2);
        }
        j5 = j2;
        if ((brush != null || j == Color.g || Color.c(j, spanStyle.a.getA())) && ((fontStyle2 == null || fontStyle2.equals(spanStyle.fontStyle)) && ((fontWeight == null || fontWeight.equals(spanStyle.fontWeight)) && ((fontFamily2 == null || fontFamily2 == spanStyle.fontFamily) && (TextUnitKt.c(j3) || TextUnit.a(j3, spanStyle.letterSpacing)))))) {
            if ((textDecoration2 == null || textDecoration2.equals(spanStyle.background)) && Intrinsics.a(brush, spanStyle.a.e()) && ((brush == null || f == spanStyle.a.getB()) && ((fontSynthesis2 == null || fontSynthesis2.equals(spanStyle.fontSynthesis)) && ((str2 == null || str2.equals(spanStyle.fontFeatureSettings)) && (baselineShift2 == null || baselineShift2.equals(spanStyle.baselineShift)))))) {
                if (textGeometricTransform != null) {
                    textGeometricTransform2 = textGeometricTransform;
                    if (textGeometricTransform2.equals(spanStyle.textGeometricTransform)) {
                    }
                } else {
                    textGeometricTransform2 = textGeometricTransform;
                }
                if (localeList == null || localeList.equals(spanStyle.localeList)) {
                    if (j4 != Color.g) {
                        j6 = j4;
                        if (Color.c(j6, spanStyle.l)) {
                        }
                    } else {
                        j6 = j4;
                    }
                    if (shadow2 == null || shadow2.equals(spanStyle.shadow)) {
                        if (platformSpanStyle == null || platformSpanStyle.equals(spanStyle.platformStyle)) {
                            if (drawStyle == null || drawStyle.equals(spanStyle.drawStyle)) {
                                return spanStyle;
                            }
                        }
                    }
                }
            } else {
                textGeometricTransform2 = textGeometricTransform;
            }
            j6 = j4;
        } else {
            textGeometricTransform2 = textGeometricTransform;
            j6 = j4;
        }
        if (brush != null) {
            textForegroundStyleB = TextForegroundStyle.Companion.a(brush, f);
        } else {
            textForegroundStyleB = TextForegroundStyle.Companion.b(j);
        }
        TextForegroundStyle textForegroundStyleD2 = spanStyle.a.d(textForegroundStyleB);
        if (fontFamily2 == null) {
            fontFamily2 = spanStyle.fontFamily;
        }
        if (TextUnitKt.c(j5)) {
            j5 = spanStyle.fontSize;
        }
        if (fontWeight == null) {
            fontWeight2 = spanStyle.fontWeight;
        } else {
            fontWeight2 = fontWeight;
        }
        if (fontStyle2 == null) {
            fontStyle2 = spanStyle.fontStyle;
        }
        if (fontSynthesis2 == null) {
            fontSynthesis2 = spanStyle.fontSynthesis;
        }
        if (str2 == null) {
            str2 = spanStyle.fontFeatureSettings;
        }
        if (TextUnitKt.c(j3)) {
            j7 = j3;
        } else {
            j7 = spanStyle.letterSpacing;
        }
        if (baselineShift2 == null) {
            baselineShift2 = spanStyle.baselineShift;
        }
        if (textGeometricTransform2 == null) {
            textGeometricTransform2 = spanStyle.textGeometricTransform;
        }
        long j10 = j7;
        if (localeList == null) {
            localeList2 = spanStyle.localeList;
        } else {
            localeList2 = localeList;
        }
        if (j6 != Color.g) {
            j8 = j6;
        } else {
            j8 = spanStyle.l;
        }
        if (textDecoration2 == null) {
            textDecoration2 = spanStyle.background;
        }
        if (shadow2 == null) {
            shadow2 = spanStyle.shadow;
        }
        platformSpanStyle2 = spanStyle.platformStyle;
        if (platformSpanStyle2 == null) {
            platformSpanStyle2 = platformSpanStyle;
        }
        if (drawStyle == null) {
            drawStyle2 = spanStyle.drawStyle;
        } else {
            drawStyle2 = drawStyle;
        }
        return new SpanStyle(textForegroundStyleD2, j5, fontWeight2, fontStyle2, fontSynthesis2, fontFamily2, str2, j10, baselineShift2, textGeometricTransform2, localeList2, j8, textDecoration2, shadow2, platformSpanStyle2, drawStyle2);
    }

    public static final Object b(float f, Object obj, Object obj2) {
        return ((double) f) < 0.5d ? obj : obj2;
    }

    public static final long c(long j, long j2, float f) {
        if (TextUnitKt.c(j) || TextUnitKt.c(j2)) {
            return ((TextUnit) b(f, new TextUnit(j), new TextUnit(j2))).a;
        }
        if (TextUnitKt.c(j) || TextUnitKt.c(j2)) {
            j.x("Cannot perform operation for Unspecified type.");
            return 0L;
        }
        if (TextUnitType.a(TextUnit.b(j), TextUnit.b(j2))) {
            return TextUnitKt.d(MathHelpersKt.a(TextUnit.c(j), TextUnit.c(j2), f), 1095216660480L & j);
        }
        StringBuilder sb = new StringBuilder("Cannot perform operation for ");
        sb.append((Object) TextUnitType.b(TextUnit.b(j)));
        h9.p(sb, " and ", TextUnitType.b(TextUnit.b(j2)));
        return 0L;
    }
}
