package androidx.compose.ui.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Immutable;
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
import androidx.compose.ui.unit.TextUnitType;
import defpackage.l;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/text/SpanStyle;", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class SpanStyle {
    public final TextForegroundStyle a;

    /* JADX INFO: renamed from: b, reason: from toString */
    public final long fontSize;

    /* JADX INFO: renamed from: c, reason: from toString */
    public final FontWeight fontWeight;

    /* JADX INFO: renamed from: d, reason: from toString */
    public final FontStyle fontStyle;

    /* JADX INFO: renamed from: e, reason: from toString */
    public final FontSynthesis fontSynthesis;

    /* JADX INFO: renamed from: f, reason: from toString */
    public final FontFamily fontFamily;

    /* JADX INFO: renamed from: g, reason: from toString */
    public final String fontFeatureSettings;

    /* JADX INFO: renamed from: h, reason: from toString */
    public final long letterSpacing;

    /* JADX INFO: renamed from: i, reason: from toString */
    public final BaselineShift baselineShift;

    /* JADX INFO: renamed from: j, reason: from toString */
    public final TextGeometricTransform textGeometricTransform;

    /* JADX INFO: renamed from: k, reason: from toString */
    public final LocaleList localeList;
    public final long l;

    /* JADX INFO: renamed from: m, reason: from toString */
    public final TextDecoration background;

    /* JADX INFO: renamed from: n, reason: from toString */
    public final Shadow shadow;

    /* JADX INFO: renamed from: o, reason: from toString */
    public final PlatformSpanStyle platformStyle;

    /* JADX INFO: renamed from: p, reason: from toString */
    public final DrawStyle drawStyle;

    public SpanStyle(long j, long j2, FontWeight fontWeight, FontStyle fontStyle, FontSynthesis fontSynthesis, FontFamily fontFamily, String str, long j3, BaselineShift baselineShift, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j4, TextDecoration textDecoration, Shadow shadow, int i) {
        this((i & 1) != 0 ? Color.g : j, (i & 2) != 0 ? TextUnit.c : j2, (i & 4) != 0 ? null : fontWeight, (i & 8) != 0 ? null : fontStyle, (i & 16) != 0 ? null : fontSynthesis, (i & 32) != 0 ? null : fontFamily, (i & 64) != 0 ? null : str, (i & 128) != 0 ? TextUnit.c : j3, (i & 256) != 0 ? null : baselineShift, (i & 512) != 0 ? null : textGeometricTransform, (i & 1024) != 0 ? null : localeList, (i & 2048) != 0 ? Color.g : j4, (i & 4096) != 0 ? null : textDecoration, (i & 8192) != 0 ? null : shadow, (PlatformSpanStyle) null);
    }

    public final boolean a(SpanStyle spanStyle) {
        if (this == spanStyle) {
            return true;
        }
        return TextUnit.a(this.fontSize, spanStyle.fontSize) && Intrinsics.a(this.fontWeight, spanStyle.fontWeight) && Intrinsics.a(this.fontStyle, spanStyle.fontStyle) && Intrinsics.a(this.fontSynthesis, spanStyle.fontSynthesis) && Intrinsics.a(this.fontFamily, spanStyle.fontFamily) && Intrinsics.a(this.fontFeatureSettings, spanStyle.fontFeatureSettings) && TextUnit.a(this.letterSpacing, spanStyle.letterSpacing) && Intrinsics.a(this.baselineShift, spanStyle.baselineShift) && Intrinsics.a(this.textGeometricTransform, spanStyle.textGeometricTransform) && Intrinsics.a(this.localeList, spanStyle.localeList) && Color.c(this.l, spanStyle.l) && Intrinsics.a(this.platformStyle, spanStyle.platformStyle);
    }

    public final boolean b(SpanStyle spanStyle) {
        return Intrinsics.a(this.a, spanStyle.a) && Intrinsics.a(this.background, spanStyle.background) && Intrinsics.a(this.shadow, spanStyle.shadow) && Intrinsics.a(this.drawStyle, spanStyle.drawStyle);
    }

    public final SpanStyle c(SpanStyle spanStyle) {
        if (spanStyle == null) {
            return this;
        }
        TextForegroundStyle textForegroundStyle = spanStyle.a;
        return SpanStyleKt.a(this, textForegroundStyle.getA(), textForegroundStyle.e(), textForegroundStyle.getB(), spanStyle.fontSize, spanStyle.fontWeight, spanStyle.fontStyle, spanStyle.fontSynthesis, spanStyle.fontFamily, spanStyle.fontFeatureSettings, spanStyle.letterSpacing, spanStyle.baselineShift, spanStyle.textGeometricTransform, spanStyle.localeList, spanStyle.l, spanStyle.background, spanStyle.shadow, spanStyle.platformStyle, spanStyle.drawStyle);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpanStyle)) {
            return false;
        }
        SpanStyle spanStyle = (SpanStyle) obj;
        return a(spanStyle) && b(spanStyle);
    }

    public final int hashCode() {
        TextForegroundStyle textForegroundStyle = this.a;
        long jA = textForegroundStyle.getA();
        int i = Color.h;
        int iHashCode = Long.hashCode(jA) * 31;
        Brush brushE = textForegroundStyle.e();
        int iHashCode2 = (Float.hashCode(textForegroundStyle.getB()) + ((iHashCode + (brushE != null ? brushE.hashCode() : 0)) * 31)) * 31;
        TextUnitType[] textUnitTypeArr = TextUnit.b;
        int iB = l.b(iHashCode2, 31, this.fontSize);
        FontWeight fontWeight = this.fontWeight;
        int i2 = (iB + (fontWeight != null ? fontWeight.f : 0)) * 31;
        FontStyle fontStyle = this.fontStyle;
        int iHashCode3 = (i2 + (fontStyle != null ? Integer.hashCode(fontStyle.a) : 0)) * 31;
        FontSynthesis fontSynthesis = this.fontSynthesis;
        int iHashCode4 = (iHashCode3 + (fontSynthesis != null ? Integer.hashCode(fontSynthesis.a) : 0)) * 31;
        FontFamily fontFamily = this.fontFamily;
        int iHashCode5 = (iHashCode4 + (fontFamily != null ? fontFamily.hashCode() : 0)) * 31;
        String str = this.fontFeatureSettings;
        int iB2 = l.b((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31, this.letterSpacing);
        BaselineShift baselineShift = this.baselineShift;
        int iHashCode6 = (iB2 + (baselineShift != null ? Float.hashCode(baselineShift.a) : 0)) * 31;
        TextGeometricTransform textGeometricTransform = this.textGeometricTransform;
        int iHashCode7 = (iHashCode6 + (textGeometricTransform != null ? textGeometricTransform.hashCode() : 0)) * 31;
        LocaleList localeList = this.localeList;
        int iB3 = l.b((iHashCode7 + (localeList != null ? localeList.f.hashCode() : 0)) * 31, 31, this.l);
        TextDecoration textDecoration = this.background;
        int i3 = (iB3 + (textDecoration != null ? textDecoration.a : 0)) * 31;
        Shadow shadow = this.shadow;
        int iHashCode8 = (i3 + (shadow != null ? shadow.hashCode() : 0)) * 31;
        PlatformSpanStyle platformSpanStyle = this.platformStyle;
        int iHashCode9 = (iHashCode8 + (platformSpanStyle != null ? platformSpanStyle.hashCode() : 0)) * 31;
        DrawStyle drawStyle = this.drawStyle;
        return iHashCode9 + (drawStyle != null ? drawStyle.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanStyle(color=");
        TextForegroundStyle textForegroundStyle = this.a;
        sb.append((Object) Color.i(textForegroundStyle.getA()));
        sb.append(", brush=");
        sb.append(textForegroundStyle.e());
        sb.append(", alpha=");
        sb.append(textForegroundStyle.getB());
        sb.append(", fontSize=");
        sb.append((Object) TextUnit.d(this.fontSize));
        sb.append(", fontWeight=");
        sb.append(this.fontWeight);
        sb.append(", fontStyle=");
        sb.append(this.fontStyle);
        sb.append(", fontSynthesis=");
        sb.append(this.fontSynthesis);
        sb.append(", fontFamily=");
        sb.append(this.fontFamily);
        sb.append(", fontFeatureSettings=");
        sb.append(this.fontFeatureSettings);
        sb.append(", letterSpacing=");
        sb.append((Object) TextUnit.d(this.letterSpacing));
        sb.append(", baselineShift=");
        sb.append(this.baselineShift);
        sb.append(", textGeometricTransform=");
        sb.append(this.textGeometricTransform);
        sb.append(", localeList=");
        sb.append(this.localeList);
        sb.append(", background=");
        wa.k(this.l, ", textDecoration=", sb);
        sb.append(this.background);
        sb.append(", shadow=");
        sb.append(this.shadow);
        sb.append(", platformStyle=");
        sb.append(this.platformStyle);
        sb.append(", drawStyle=");
        sb.append(this.drawStyle);
        sb.append(')');
        return sb.toString();
    }

    public SpanStyle(TextForegroundStyle textForegroundStyle, long j, FontWeight fontWeight, FontStyle fontStyle, FontSynthesis fontSynthesis, FontFamily fontFamily, String str, long j2, BaselineShift baselineShift, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j3, TextDecoration textDecoration, Shadow shadow, PlatformSpanStyle platformSpanStyle, DrawStyle drawStyle) {
        this.a = textForegroundStyle;
        this.fontSize = j;
        this.fontWeight = fontWeight;
        this.fontStyle = fontStyle;
        this.fontSynthesis = fontSynthesis;
        this.fontFamily = fontFamily;
        this.fontFeatureSettings = str;
        this.letterSpacing = j2;
        this.baselineShift = baselineShift;
        this.textGeometricTransform = textGeometricTransform;
        this.localeList = localeList;
        this.l = j3;
        this.background = textDecoration;
        this.shadow = shadow;
        this.platformStyle = platformSpanStyle;
        this.drawStyle = drawStyle;
    }

    public SpanStyle(long j, long j2, FontWeight fontWeight, FontStyle fontStyle, FontSynthesis fontSynthesis, FontFamily fontFamily, String str, long j3, BaselineShift baselineShift, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j4, TextDecoration textDecoration, Shadow shadow, PlatformSpanStyle platformSpanStyle) {
        this(TextForegroundStyle.Companion.b(j), j2, fontWeight, fontStyle, fontSynthesis, fontFamily, str, j3, baselineShift, textGeometricTransform, localeList, j4, textDecoration, shadow, platformSpanStyle, null);
    }
}
