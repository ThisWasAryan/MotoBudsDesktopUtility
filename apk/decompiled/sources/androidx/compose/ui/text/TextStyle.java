package androidx.compose.ui.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material3.DefaultPlatformTextStyle_androidKt;
import androidx.compose.runtime.Immutable;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontListFontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.Hyphens;
import androidx.compose.ui.text.style.LineBreak;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.text.style.TextForegroundStyle;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.unit.TextUnit;
import com.lenovo.quantum.core.apibridge.dataV1.LargeParcelableBase;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/text/TextStyle;", "", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class TextStyle {
    public static final TextStyle d = new TextStyle(0, 0, null, null, 0, 0, 0, 16777215);
    public final SpanStyle a;
    public final ParagraphStyle b;

    /* JADX INFO: renamed from: c, reason: from toString */
    public final PlatformTextStyle platformStyle;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/text/TextStyle$Companion;", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public TextStyle(long j, long j2, FontWeight fontWeight, FontListFontFamily fontListFontFamily, long j3, int i, long j4, int i2) {
        this(new SpanStyle((i2 & 1) != 0 ? Color.g : j, (i2 & 2) != 0 ? TextUnit.c : j2, (i2 & 4) != 0 ? null : fontWeight, (FontStyle) null, (FontSynthesis) null, (i2 & 32) != 0 ? null : fontListFontFamily, (String) null, (i2 & 128) != 0 ? TextUnit.c : j3, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, Color.g, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null), new ParagraphStyle((32768 & i2) != 0 ? Integer.MIN_VALUE : i, Integer.MIN_VALUE, (i2 & 131072) != 0 ? TextUnit.c : j4, null, null, null, 0, Integer.MIN_VALUE, null), null);
    }

    public static TextStyle a(TextStyle textStyle, long j, long j2, FontWeight fontWeight, FontFamily fontFamily, long j3, long j4, LineHeightStyle lineHeightStyle, int i) {
        long jA = (i & 1) != 0 ? textStyle.a.a.a() : j;
        long j5 = (i & 2) != 0 ? textStyle.a.fontSize : j2;
        FontWeight fontWeight2 = (i & 4) != 0 ? textStyle.a.fontWeight : fontWeight;
        SpanStyle spanStyle = textStyle.a;
        FontStyle fontStyle = spanStyle.fontStyle;
        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
        FontFamily fontFamily2 = (i & 32) != 0 ? spanStyle.fontFamily : fontFamily;
        String str = spanStyle.fontFeatureSettings;
        long j6 = (i & 128) != 0 ? spanStyle.letterSpacing : j3;
        BaselineShift baselineShift = spanStyle.baselineShift;
        TextGeometricTransform textGeometricTransform = spanStyle.textGeometricTransform;
        LocaleList localeList = spanStyle.localeList;
        long j7 = spanStyle.l;
        TextDecoration textDecoration = spanStyle.background;
        Shadow shadow = spanStyle.shadow;
        DrawStyle drawStyle = spanStyle.drawStyle;
        int i2 = (i & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) != 0 ? textStyle.b.a : 3;
        ParagraphStyle paragraphStyle = textStyle.b;
        int i3 = paragraphStyle.b;
        long j8 = (i & 131072) != 0 ? paragraphStyle.c : j4;
        TextIndent textIndent = paragraphStyle.d;
        PlatformTextStyle platformTextStyle = (i & 524288) != 0 ? textStyle.platformStyle : DefaultPlatformTextStyle_androidKt.a;
        return new TextStyle(new SpanStyle(Color.c(jA, spanStyle.a.a()) ? spanStyle.a : TextForegroundStyle.Companion.b(jA), j5, fontWeight2, fontStyle, fontSynthesis, fontFamily2, str, j6, baselineShift, textGeometricTransform, localeList, j7, textDecoration, shadow, platformTextStyle != null ? platformTextStyle.a : null, drawStyle), new ParagraphStyle(i2, i3, j8, textIndent, platformTextStyle != null ? platformTextStyle.b : null, (i & 1048576) != 0 ? paragraphStyle.f : lineHeightStyle, paragraphStyle.g, paragraphStyle.h, paragraphStyle.i), platformTextStyle);
    }

    public static TextStyle e(TextStyle textStyle, long j, long j2, FontWeight fontWeight, FontStyle fontStyle, FontFamily fontFamily, long j3, TextDecoration textDecoration, int i, long j4, int i2) {
        long j5 = (i2 & 2) != 0 ? TextUnit.c : j2;
        FontWeight fontWeight2 = (i2 & 4) != 0 ? null : fontWeight;
        FontStyle fontStyle2 = (i2 & 8) != 0 ? null : fontStyle;
        FontFamily fontFamily2 = (i2 & 32) != 0 ? null : fontFamily;
        long j6 = (i2 & 128) != 0 ? TextUnit.c : j3;
        long j7 = Color.g;
        TextDecoration textDecoration2 = (i2 & 4096) != 0 ? null : textDecoration;
        int i3 = (32768 & i2) != 0 ? Integer.MIN_VALUE : i;
        long j8 = (i2 & 131072) != 0 ? TextUnit.c : j4;
        SpanStyle spanStyleA = SpanStyleKt.a(textStyle.a, j, null, Float.NaN, j5, fontWeight2, fontStyle2, null, fontFamily2, null, j6, null, null, null, j7, textDecoration2, null, null, null);
        ParagraphStyle paragraphStyleA = ParagraphStyleKt.a(textStyle.b, i3, Integer.MIN_VALUE, j8, null, null, null, 0, Integer.MIN_VALUE, null);
        return (textStyle.a == spanStyleA && textStyle.b == paragraphStyleA) ? textStyle : new TextStyle(spanStyleA, paragraphStyleA);
    }

    public final long b() {
        return this.a.a.a();
    }

    public final boolean c(TextStyle textStyle) {
        if (this != textStyle) {
            return Intrinsics.a(this.b, textStyle.b) && this.a.a(textStyle.a);
        }
        return true;
    }

    public final TextStyle d(TextStyle textStyle) {
        return (textStyle == null || textStyle.equals(d)) ? this : new TextStyle(this.a.c(textStyle.a), this.b.a(textStyle.b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextStyle)) {
            return false;
        }
        TextStyle textStyle = (TextStyle) obj;
        return Intrinsics.a(this.a, textStyle.a) && Intrinsics.a(this.b, textStyle.b) && Intrinsics.a(this.platformStyle, textStyle.platformStyle);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        PlatformTextStyle platformTextStyle = this.platformStyle;
        return iHashCode + (platformTextStyle != null ? platformTextStyle.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        sb.append((Object) Color.i(b()));
        sb.append(", brush=");
        SpanStyle spanStyle = this.a;
        sb.append(spanStyle.a.e());
        sb.append(", alpha=");
        sb.append(spanStyle.a.b());
        sb.append(", fontSize=");
        sb.append((Object) TextUnit.d(spanStyle.fontSize));
        sb.append(", fontWeight=");
        sb.append(spanStyle.fontWeight);
        sb.append(", fontStyle=");
        sb.append(spanStyle.fontStyle);
        sb.append(", fontSynthesis=");
        sb.append(spanStyle.fontSynthesis);
        sb.append(", fontFamily=");
        sb.append(spanStyle.fontFamily);
        sb.append(", fontFeatureSettings=");
        sb.append(spanStyle.fontFeatureSettings);
        sb.append(", letterSpacing=");
        sb.append((Object) TextUnit.d(spanStyle.letterSpacing));
        sb.append(", baselineShift=");
        sb.append(spanStyle.baselineShift);
        sb.append(", textGeometricTransform=");
        sb.append(spanStyle.textGeometricTransform);
        sb.append(", localeList=");
        sb.append(spanStyle.localeList);
        sb.append(", background=");
        wa.k(spanStyle.l, ", textDecoration=", sb);
        sb.append(spanStyle.background);
        sb.append(", shadow=");
        sb.append(spanStyle.shadow);
        sb.append(", drawStyle=");
        sb.append(spanStyle.drawStyle);
        sb.append(", textAlign=");
        ParagraphStyle paragraphStyle = this.b;
        sb.append((Object) TextAlign.a(paragraphStyle.a));
        sb.append(", textDirection=");
        sb.append((Object) TextDirection.a(paragraphStyle.b));
        sb.append(", lineHeight=");
        sb.append((Object) TextUnit.d(paragraphStyle.c));
        sb.append(", textIndent=");
        sb.append(paragraphStyle.d);
        sb.append(", platformStyle=");
        sb.append(this.platformStyle);
        sb.append(", lineHeightStyle=");
        sb.append(paragraphStyle.f);
        sb.append(", lineBreak=");
        sb.append((Object) LineBreak.a(paragraphStyle.g));
        sb.append(", hyphens=");
        sb.append((Object) Hyphens.a(paragraphStyle.h));
        sb.append(", textMotion=");
        sb.append(paragraphStyle.i);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextStyle(SpanStyle spanStyle, ParagraphStyle paragraphStyle) {
        PlatformSpanStyle platformSpanStyle = spanStyle.platformStyle;
        PlatformParagraphStyle platformParagraphStyle = paragraphStyle.e;
        this(spanStyle, paragraphStyle, (platformSpanStyle == null && platformParagraphStyle == null) ? null : new PlatformTextStyle(platformSpanStyle, platformParagraphStyle));
    }

    public TextStyle(SpanStyle spanStyle, ParagraphStyle paragraphStyle, PlatformTextStyle platformTextStyle) {
        this.a = spanStyle;
        this.b = paragraphStyle;
        this.platformStyle = platformTextStyle;
    }
}
