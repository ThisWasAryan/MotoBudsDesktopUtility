package androidx.compose.ui.text.platform;

import android.graphics.Typeface;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.LeadingMarginSpan;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPaint;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.ParagraphIntrinsics;
import androidx.compose.ui.text.ParagraphStyle;
import androidx.compose.ui.text.Placeholder;
import androidx.compose.ui.text.PlatformParagraphStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.android.CharSequenceCharacterIterator;
import androidx.compose.ui.text.android.LayoutIntrinsics;
import androidx.compose.ui.text.android.style.LineHeightSpan;
import androidx.compose.ui.text.android.style.LineHeightStyleSpan;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.TypefaceResult;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.intl.PlatformLocaleKt;
import androidx.compose.ui.text.platform.extensions.LocaleListHelperMethods;
import androidx.compose.ui.text.platform.extensions.SpannableExtensions_androidKt;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextForegroundStyle;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.unit.TextUnitType;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.EmojiSpan;
import defpackage.d1;
import defpackage.j;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.PriorityQueue;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/text/platform/AndroidParagraphIntrinsics;", "Landroidx/compose/ui/text/ParagraphIntrinsics;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class AndroidParagraphIntrinsics implements ParagraphIntrinsics {
    public final String a;
    public final TextStyle b;
    public final List c;
    public final List d;
    public final FontFamily.Resolver e;
    public final Density f;
    public final AndroidTextPaint g;
    public final CharSequence h;
    public final LayoutIntrinsics i;
    public TypefaceDirtyTrackerLinkedList j;
    public final boolean k;
    public final int l;

    /* JADX WARN: Code duplicated, block: B:11:0x005f  */
    /* JADX WARN: Code duplicated, block: B:14:0x0064  */
    /* JADX WARN: Code duplicated, block: B:156:0x0315  */
    /* JADX WARN: Code duplicated, block: B:158:0x0319  */
    /* JADX WARN: Code duplicated, block: B:159:0x031c  */
    /* JADX WARN: Code duplicated, block: B:162:0x0332  */
    /* JADX WARN: Code duplicated, block: B:168:0x0347  */
    /* JADX WARN: Code duplicated, block: B:175:0x0367  */
    /* JADX WARN: Code duplicated, block: B:176:0x0369  */
    /* JADX WARN: Code duplicated, block: B:178:0x036d  */
    /* JADX WARN: Code duplicated, block: B:181:0x037b  */
    /* JADX WARN: Code duplicated, block: B:184:0x0382  */
    /* JADX WARN: Code duplicated, block: B:186:0x038a  */
    /* JADX WARN: Code duplicated, block: B:191:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:192:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:195:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:196:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:200:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:202:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:206:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:213:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:214:0x0407  */
    /* JADX WARN: Code duplicated, block: B:216:0x0412  */
    /* JADX WARN: Code duplicated, block: B:217:0x0419  */
    /* JADX WARN: Code duplicated, block: B:220:0x0429  */
    /* JADX WARN: Code duplicated, block: B:221:0x042e  */
    /* JADX WARN: Code duplicated, block: B:223:0x0434  */
    /* JADX WARN: Code duplicated, block: B:224:0x043b  */
    /* JADX WARN: Code duplicated, block: B:228:0x0462  */
    /* JADX WARN: Code duplicated, block: B:230:0x047a A[LOOP:1: B:229:0x0478->B:230:0x047a, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.ArrayList] */
    public AndroidParagraphIntrinsics(String str, TextStyle textStyle, List list, List list2, FontFamily.Resolver resolver, Density density) throws Throwable {
        Locale locale;
        int i;
        long j;
        SpanStyle spanStyle;
        CharSequence charSequence;
        Spannable spannableString;
        SpanStyle spanStyle2;
        ParagraphStyle paragraphStyle;
        PlatformTextStyle platformTextStyle;
        boolean z;
        LineHeightStyle lineHeightStyle;
        float fA;
        int length;
        int i2;
        boolean z2;
        boolean z3;
        int i3;
        TextIndent textIndent;
        Object[] spans;
        int length2;
        int i4;
        long j2;
        long j3;
        long jB;
        long j4;
        float fC;
        long jB2;
        float fC2;
        PlatformParagraphStyle platformParagraphStyle;
        CharSequence charSequence2;
        int length3;
        this.a = str;
        this.b = textStyle;
        ?? arrayList = list;
        this.c = arrayList;
        this.d = list2;
        this.e = resolver;
        this.f = density;
        AndroidTextPaint androidTextPaint = new AndroidTextPaint(density.getF());
        this.g = androidTextPaint;
        PlatformTextStyle platformTextStyle2 = textStyle.platformStyle;
        SpanStyle spanStyle3 = textStyle.a;
        ParagraphStyle paragraphStyle2 = textStyle.b;
        EmojiCompatStatusDelegate emojiCompatStatusDelegate = EmojiCompatStatus.a;
        DefaultImpl defaultImpl = (DefaultImpl) EmojiCompatStatus.a;
        State stateA = defaultImpl.a;
        if (stateA == null) {
            if (EmojiCompat.g()) {
                stateA = defaultImpl.a();
                defaultImpl.a = stateA;
            } else {
                stateA = EmojiCompatStatus_androidKt.a;
            }
        }
        this.k = ((Boolean) stateA.getF()).booleanValue();
        int i5 = paragraphStyle2.b;
        LocaleList localeList = spanStyle3.localeList;
        if (i5 == 4) {
            i = 2;
        } else if (i5 == 5) {
            i = 3;
        } else if (i5 == 1) {
            i = 0;
        } else if (i5 == 2) {
            i = 1;
        } else {
            if (i5 != 3 && i5 != Integer.MIN_VALUE) {
                j.m("Invalid TextDirection.");
                throw null;
            }
            int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale((localeList == null || (locale = ((androidx.compose.ui.text.intl.Locale) localeList.f.get(0)).a.a) == null) ? Locale.getDefault() : locale);
            if (layoutDirectionFromLocale == 0 || layoutDirectionFromLocale != 1) {
                i = 2;
            } else {
                i = 3;
            }
        }
        this.l = i;
        Function4<FontFamily, FontWeight, FontStyle, FontSynthesis, Typeface> function4 = new Function4<FontFamily, FontWeight, FontStyle, FontSynthesis, Typeface>() { // from class: androidx.compose.ui.text.platform.AndroidParagraphIntrinsics$resolveTypeface$1
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public final Object k(Object obj, Object obj2, Object obj3, Object obj4) {
                int i6 = ((FontStyle) obj3).a;
                int i7 = ((FontSynthesis) obj4).a;
                AndroidParagraphIntrinsics androidParagraphIntrinsics = this.g;
                TypefaceResult typefaceResultA = androidParagraphIntrinsics.e.a((FontFamily) obj, (FontWeight) obj2, i6, i7);
                if (typefaceResultA instanceof TypefaceResult.Immutable) {
                    Object obj5 = ((TypefaceResult.Immutable) typefaceResultA).f;
                    obj5.getClass();
                    return (Typeface) obj5;
                }
                TypefaceDirtyTrackerLinkedList typefaceDirtyTrackerLinkedList = new TypefaceDirtyTrackerLinkedList(typefaceResultA, androidParagraphIntrinsics.j);
                androidParagraphIntrinsics.j = typefaceDirtyTrackerLinkedList;
                Object obj6 = typefaceDirtyTrackerLinkedList.c;
                obj6.getClass();
                return (Typeface) obj6;
            }
        };
        TextMotion textMotion = paragraphStyle2.i;
        textMotion = textMotion == null ? TextMotion.c : textMotion;
        androidTextPaint.setFlags(textMotion.b ? androidTextPaint.getFlags() | 128 : androidTextPaint.getFlags() & (-129));
        int i6 = textMotion.a;
        if (i6 == 1) {
            androidTextPaint.setFlags(androidTextPaint.getFlags() | 64);
            androidTextPaint.setHinting(0);
        } else if (i6 == 2) {
            androidTextPaint.getFlags();
            androidTextPaint.setHinting(1);
        } else if (i6 == 3) {
            androidTextPaint.getFlags();
            androidTextPaint.setHinting(0);
        } else {
            androidTextPaint.getFlags();
        }
        boolean zIsEmpty = arrayList.isEmpty();
        long j5 = spanStyle3.fontSize;
        FontWeight fontWeight = spanStyle3.fontWeight;
        FontStyle fontStyle = spanStyle3.fontStyle;
        String str2 = spanStyle3.fontFeatureSettings;
        LocaleList localeList2 = spanStyle3.localeList;
        TextForegroundStyle textForegroundStyle = spanStyle3.a;
        TextGeometricTransform textGeometricTransform = spanStyle3.textGeometricTransform;
        long j6 = spanStyle3.letterSpacing;
        long jB3 = TextUnit.b(j5);
        if (TextUnitType.a(jB3, 4294967296L)) {
            androidTextPaint.setTextSize(density.p1(j5));
        } else if (TextUnitType.a(jB3, 8589934592L)) {
            androidTextPaint.setTextSize(TextUnit.c(j5) * androidTextPaint.getTextSize());
        }
        FontFamily fontFamily = spanStyle3.fontFamily;
        if (fontFamily != null || fontStyle != null || fontWeight != null) {
            FontWeight fontWeight2 = fontWeight == null ? FontWeight.j : fontWeight;
            FontStyle fontStyle2 = new FontStyle(fontStyle != null ? fontStyle.a : 0);
            FontSynthesis fontSynthesis = spanStyle3.fontSynthesis;
            androidTextPaint.setTypeface((Typeface) function4.k(fontFamily, fontWeight2, fontStyle2, new FontSynthesis(fontSynthesis != null ? fontSynthesis.a : 1)));
        }
        if (localeList2 != null && !localeList2.equals(PlatformLocaleKt.a.a())) {
            LocaleListHelperMethods.a.b(androidTextPaint, localeList2);
        }
        if (str2 != null && !str2.equals("")) {
            androidTextPaint.setFontFeatureSettings(str2);
        }
        if (textGeometricTransform != null && !textGeometricTransform.equals(TextGeometricTransform.c)) {
            androidTextPaint.setTextScaleX(androidTextPaint.getTextScaleX() * textGeometricTransform.a);
            androidTextPaint.setTextSkewX(androidTextPaint.getTextSkewX() + textGeometricTransform.b);
        }
        long a = textForegroundStyle.getA();
        long j7 = Color.g;
        if (a != j7) {
            AndroidPaint androidPaint = androidTextPaint.a;
            androidPaint.f(a);
            androidPaint.d(null);
        }
        androidTextPaint.a(textForegroundStyle.e(), Size.c, textForegroundStyle.getB());
        androidTextPaint.c(spanStyle3.shadow);
        androidTextPaint.d(spanStyle3.background);
        androidTextPaint.b(spanStyle3.drawStyle);
        if (!TextUnitType.a(TextUnit.b(j6), 4294967296L) || TextUnit.c(j6) == 0.0f) {
            j = j6;
            if (TextUnitType.a(TextUnit.b(j), 8589934592L)) {
                androidTextPaint.setLetterSpacing(TextUnit.c(j));
            }
        } else {
            float textScaleX = androidTextPaint.getTextScaleX() * androidTextPaint.getTextSize();
            j = j6;
            float fP1 = density.p1(j);
            if (textScaleX != 0.0f) {
                androidTextPaint.setLetterSpacing(fP1 / textScaleX);
            }
        }
        long j8 = spanStyle3.l;
        BaselineShift baselineShift = spanStyle3.baselineShift;
        boolean z4 = (zIsEmpty || !TextUnitType.a(TextUnit.b(j), 4294967296L) || TextUnit.c(j) == 0.0f) ? false : true;
        boolean z5 = (Color.c(j8, j7) || Color.c(j8, Color.f)) ? false : true;
        boolean z6 = (baselineShift == null || Float.compare(baselineShift.a, 0.0f) == 0) ? false : true;
        if (z4 || z5 || z6) {
            spanStyle = new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, z4 ? j : TextUnit.c, z6 ? baselineShift : null, (TextGeometricTransform) null, (LocaleList) null, z5 ? j8 : j7, (TextDecoration) null, (Shadow) null, 63103);
        } else {
            spanStyle = null;
        }
        if (spanStyle != null) {
            int size = arrayList.size() + 1;
            arrayList = new ArrayList(size);
            int i7 = 0;
            while (i7 < size) {
                arrayList.add(i7 == 0 ? new AnnotatedString.Range(0, this.a.length(), spanStyle) : (AnnotatedString.Range) this.c.get(i7 - 1));
                i7++;
            }
        }
        String str3 = this.a;
        float textSize = this.g.getTextSize();
        TextStyle textStyle2 = this.b;
        List list3 = this.d;
        Density density2 = this.f;
        boolean z7 = this.k;
        AndroidParagraphHelper_androidKt$NoopSpan$1 androidParagraphHelper_androidKt$NoopSpan$1 = AndroidParagraphHelper_androidKt.a;
        if (z7 && EmojiCompat.g()) {
            EmojiCompat emojiCompatA = EmojiCompat.a();
            if (str3 == null) {
                length3 = 0;
            } else {
                emojiCompatA.getClass();
                length3 = str3.length();
            }
            CharSequence charSequenceJ = emojiCompatA.j(0, length3, str3);
            charSequenceJ.getClass();
            charSequence = charSequenceJ;
        } else {
            charSequence = str3;
        }
        if (arrayList.isEmpty() && list3.isEmpty() && Intrinsics.a(textStyle2.b.d, TextIndent.c)) {
            charSequence2 = charSequence;
            if (!TextUnitKt.c(textStyle2.b.c)) {
                if (charSequence instanceof Spannable) {
                    spannableString = (Spannable) charSequence;
                } else {
                    spannableString = new SpannableString(charSequence);
                }
                spanStyle2 = textStyle2.a;
                paragraphStyle = textStyle2.b;
                if (Intrinsics.a(spanStyle2.background, TextDecoration.c)) {
                    spannableString.setSpan(AndroidParagraphHelper_androidKt.a, 0, str3.length(), 33);
                }
                platformTextStyle = textStyle2.platformStyle;
                if (platformTextStyle != null) {
                    z = false;
                } else {
                    z = false;
                }
                if (z) {
                    lineHeightStyle = paragraphStyle.f;
                    if (lineHeightStyle == null) {
                    }
                    fA = SpannableExtensions_androidKt.a(paragraphStyle.c, textSize, density2);
                    if (Float.isNaN(fA)) {
                        i3 = 0;
                    } else {
                        if (spannableString.length() == 0) {
                            length = spannableString.length() + 1;
                        } else {
                            length = spannableString.length();
                        }
                        int i8 = length;
                        i2 = lineHeightStyle.b;
                        if ((i2 & 1) > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((i2 & 16) > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        i3 = 0;
                        spannableString.setSpan(new LineHeightStyleSpan(fA, i8, z2, z3, lineHeightStyle.a), 0, spannableString.length(), 33);
                    }
                } else {
                    lineHeightStyle = paragraphStyle.f;
                    if (lineHeightStyle == null) {
                    }
                    fA = SpannableExtensions_androidKt.a(paragraphStyle.c, textSize, density2);
                    if (Float.isNaN(fA)) {
                        if (spannableString.length() == 0) {
                            length = spannableString.length() + 1;
                        } else {
                            length = spannableString.length();
                        }
                        int i9 = length;
                        i2 = lineHeightStyle.b;
                        if ((i2 & 1) > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((i2 & 16) > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        i3 = 0;
                        spannableString.setSpan(new LineHeightStyleSpan(fA, i9, z2, z3, lineHeightStyle.a), 0, spannableString.length(), 33);
                    } else {
                        i3 = 0;
                    }
                }
                textIndent = paragraphStyle.d;
                if (textIndent != null) {
                    j2 = textIndent.b;
                    j3 = textIndent.a;
                    if (!TextUnit.a(j3, TextUnitKt.b(i3))) {
                        jB = TextUnit.b(j3);
                        if (TextUnitType.a(jB, 4294967296L)) {
                            fC = density2.p1(j3);
                            j4 = 8589934592L;
                        } else {
                            j4 = 8589934592L;
                            if (TextUnitType.a(jB, 8589934592L)) {
                                fC = TextUnit.c(j3) * textSize;
                            } else {
                                fC = 0.0f;
                            }
                        }
                        jB2 = TextUnit.b(j2);
                        if (TextUnitType.a(jB2, 4294967296L)) {
                            fC2 = density2.p1(j2);
                        } else if (TextUnitType.a(jB2, j4)) {
                            fC2 = TextUnit.c(j2) * textSize;
                        } else {
                            fC2 = 0.0f;
                        }
                        i3 = 0;
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length(), 33);
                    } else {
                        jB = TextUnit.b(j3);
                        if (TextUnitType.a(jB, 4294967296L)) {
                            fC = density2.p1(j3);
                            j4 = 8589934592L;
                        } else {
                            j4 = 8589934592L;
                            if (TextUnitType.a(jB, 8589934592L)) {
                                fC = TextUnit.c(j3) * textSize;
                            } else {
                                fC = 0.0f;
                            }
                        }
                        jB2 = TextUnit.b(j2);
                        if (TextUnitType.a(jB2, 4294967296L)) {
                            fC2 = density2.p1(j2);
                        } else if (TextUnitType.a(jB2, j4)) {
                            fC2 = TextUnit.c(j2) * textSize;
                        } else {
                            fC2 = 0.0f;
                        }
                        i3 = 0;
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length(), 33);
                    }
                }
                SpannableExtensions_androidKt.d(spannableString, textStyle2, arrayList, density2, function4);
                charSequence2 = spannableString;
                if (list3.size() > 0) {
                    AnnotatedString.Range range = (AnnotatedString.Range) list3.get(i3);
                    Placeholder placeholder = (Placeholder) range.a;
                    spans = spannableString.getSpans(range.b, range.c, EmojiSpan.class);
                    length2 = spans.length;
                    for (i4 = i3; i4 < length2; i4++) {
                        spannableString.removeSpan((EmojiSpan) spans[i4]);
                    }
                    placeholder.getClass();
                    TextUnit.c(0L);
                    TextUnit.b(0L);
                    TextUnit.c(0L);
                    TextUnit.b(0L);
                    density2.getG();
                    density2.getF();
                    j.m("Invalid PlaceholderVerticalAlign");
                    throw null;
                }
            }
        } else {
            if (charSequence instanceof Spannable) {
                spannableString = (Spannable) charSequence;
            } else {
                spannableString = new SpannableString(charSequence);
            }
            spanStyle2 = textStyle2.a;
            paragraphStyle = textStyle2.b;
            if (Intrinsics.a(spanStyle2.background, TextDecoration.c)) {
                spannableString.setSpan(AndroidParagraphHelper_androidKt.a, 0, str3.length(), 33);
            }
            platformTextStyle = textStyle2.platformStyle;
            if (platformTextStyle != null || (platformParagraphStyle = platformTextStyle.b) == null) {
                z = false;
            } else {
                z = platformParagraphStyle.a;
            }
            if (z || paragraphStyle.f != null) {
                lineHeightStyle = paragraphStyle.f;
                lineHeightStyle = lineHeightStyle == null ? LineHeightStyle.c : lineHeightStyle;
                fA = SpannableExtensions_androidKt.a(paragraphStyle.c, textSize, density2);
                if (Float.isNaN(fA)) {
                    if (spannableString.length() == 0 && StringsKt.C(spannableString) != '\n') {
                        length = spannableString.length();
                    } else {
                        length = spannableString.length() + 1;
                    }
                    int i10 = length;
                    i2 = lineHeightStyle.b;
                    if ((i2 & 1) > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((i2 & 16) > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    i3 = 0;
                    spannableString.setSpan(new LineHeightStyleSpan(fA, i10, z2, z3, lineHeightStyle.a), 0, spannableString.length(), 33);
                }
                textIndent = paragraphStyle.d;
                if (textIndent != null) {
                    j2 = textIndent.b;
                    j3 = textIndent.a;
                    if ((!TextUnit.a(j3, TextUnitKt.b(i3)) && TextUnit.a(j2, TextUnitKt.b(i3))) || TextUnitKt.c(j3) || TextUnitKt.c(j2)) {
                        i3 = 0;
                    } else {
                        jB = TextUnit.b(j3);
                        if (TextUnitType.a(jB, 4294967296L)) {
                            fC = density2.p1(j3);
                            j4 = 8589934592L;
                        } else {
                            j4 = 8589934592L;
                            if (TextUnitType.a(jB, 8589934592L)) {
                                fC = TextUnit.c(j3) * textSize;
                            } else {
                                fC = 0.0f;
                            }
                        }
                        jB2 = TextUnit.b(j2);
                        if (TextUnitType.a(jB2, 4294967296L)) {
                            fC2 = density2.p1(j2);
                        } else if (TextUnitType.a(jB2, j4)) {
                            fC2 = TextUnit.c(j2) * textSize;
                        } else {
                            fC2 = 0.0f;
                        }
                        i3 = 0;
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length(), 33);
                    }
                }
                SpannableExtensions_androidKt.d(spannableString, textStyle2, arrayList, density2, function4);
                charSequence2 = spannableString;
                if (list3.size() > 0) {
                    AnnotatedString.Range range2 = (AnnotatedString.Range) list3.get(i3);
                    Placeholder placeholder2 = (Placeholder) range2.a;
                    spans = spannableString.getSpans(range2.b, range2.c, EmojiSpan.class);
                    length2 = spans.length;
                    while (i4 < length2) {
                        spannableString.removeSpan((EmojiSpan) spans[i4]);
                    }
                    placeholder2.getClass();
                    TextUnit.c(0L);
                    TextUnit.b(0L);
                    TextUnit.c(0L);
                    TextUnit.b(0L);
                    density2.getG();
                    density2.getF();
                    j.m("Invalid PlaceholderVerticalAlign");
                    throw null;
                }
            } else {
                float fA2 = SpannableExtensions_androidKt.a(paragraphStyle.c, textSize, density2);
                if (!Float.isNaN(fA2)) {
                    spannableString.setSpan(new LineHeightSpan(fA2), 0, spannableString.length(), 33);
                }
            }
            i3 = 0;
            textIndent = paragraphStyle.d;
            if (textIndent != null) {
                j2 = textIndent.b;
                j3 = textIndent.a;
                if (!TextUnit.a(j3, TextUnitKt.b(i3))) {
                    jB = TextUnit.b(j3);
                    if (TextUnitType.a(jB, 4294967296L)) {
                        fC = density2.p1(j3);
                        j4 = 8589934592L;
                    } else {
                        j4 = 8589934592L;
                        if (TextUnitType.a(jB, 8589934592L)) {
                            fC = TextUnit.c(j3) * textSize;
                        } else {
                            fC = 0.0f;
                        }
                    }
                    jB2 = TextUnit.b(j2);
                    if (TextUnitType.a(jB2, 4294967296L)) {
                        fC2 = density2.p1(j2);
                    } else if (TextUnitType.a(jB2, j4)) {
                        fC2 = TextUnit.c(j2) * textSize;
                    } else {
                        fC2 = 0.0f;
                    }
                    i3 = 0;
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length(), 33);
                } else {
                    jB = TextUnit.b(j3);
                    if (TextUnitType.a(jB, 4294967296L)) {
                        fC = density2.p1(j3);
                        j4 = 8589934592L;
                    } else {
                        j4 = 8589934592L;
                        if (TextUnitType.a(jB, 8589934592L)) {
                            fC = TextUnit.c(j3) * textSize;
                        } else {
                            fC = 0.0f;
                        }
                    }
                    jB2 = TextUnit.b(j2);
                    if (TextUnitType.a(jB2, 4294967296L)) {
                        fC2 = density2.p1(j2);
                    } else if (TextUnitType.a(jB2, j4)) {
                        fC2 = TextUnit.c(j2) * textSize;
                    } else {
                        fC2 = 0.0f;
                    }
                    i3 = 0;
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length(), 33);
                }
            }
            SpannableExtensions_androidKt.d(spannableString, textStyle2, arrayList, density2, function4);
            charSequence2 = spannableString;
            if (list3.size() > 0) {
                AnnotatedString.Range range3 = (AnnotatedString.Range) list3.get(i3);
                Placeholder placeholder3 = (Placeholder) range3.a;
                spans = spannableString.getSpans(range3.b, range3.c, EmojiSpan.class);
                length2 = spans.length;
                while (i4 < length2) {
                    spannableString.removeSpan((EmojiSpan) spans[i4]);
                }
                placeholder3.getClass();
                TextUnit.c(0L);
                TextUnit.b(0L);
                TextUnit.c(0L);
                TextUnit.b(0L);
                density2.getG();
                density2.getF();
                j.m("Invalid PlaceholderVerticalAlign");
                throw null;
            }
        }
        this.h = charSequence2;
        this.i = new LayoutIntrinsics(charSequence2, this.g, this.l);
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public final boolean a() {
        TypefaceDirtyTrackerLinkedList typefaceDirtyTrackerLinkedList = this.j;
        if (typefaceDirtyTrackerLinkedList != null ? typefaceDirtyTrackerLinkedList.a() : false) {
            return true;
        }
        if (!this.k) {
            PlatformTextStyle platformTextStyle = this.b.platformStyle;
            EmojiCompatStatusDelegate emojiCompatStatusDelegate = EmojiCompatStatus.a;
            DefaultImpl defaultImpl = (DefaultImpl) EmojiCompatStatus.a;
            State stateA = defaultImpl.a;
            if (stateA == null) {
                if (EmojiCompat.g()) {
                    stateA = defaultImpl.a();
                    defaultImpl.a = stateA;
                } else {
                    stateA = EmojiCompatStatus_androidKt.a;
                }
            }
            if (((Boolean) stateA.getF()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public final float b() {
        LayoutIntrinsics layoutIntrinsics = this.i;
        if (!Float.isNaN(layoutIntrinsics.e)) {
            return layoutIntrinsics.e;
        }
        CharSequence charSequence = layoutIntrinsics.a;
        TextPaint textPaint = layoutIntrinsics.b;
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        lineInstance.setText(new CharSequenceCharacterIterator(charSequence, charSequence.length()));
        PriorityQueue<Pair> priorityQueue = new PriorityQueue(10, new d1(2));
        int i = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new Pair(Integer.valueOf(i), Integer.valueOf(next)));
            } else {
                Pair pair = (Pair) priorityQueue.peek();
                if (pair != null && ((Number) pair.g).intValue() - ((Number) pair.f).intValue() < next - i) {
                    priorityQueue.poll();
                    priorityQueue.add(new Pair(Integer.valueOf(i), Integer.valueOf(next)));
                }
            }
            i = next;
        }
        float fMax = 0.0f;
        for (Pair pair2 : priorityQueue) {
            fMax = Math.max(fMax, Layout.getDesiredWidth(charSequence, ((Number) pair2.f).intValue(), ((Number) pair2.g).intValue(), textPaint));
        }
        layoutIntrinsics.e = fMax;
        return fMax;
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public final float c() {
        return this.i.b();
    }
}
