package androidx.compose.ui.text.platform;

import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.AnnotatedStringKt;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TtsAnnotation;
import androidx.compose.ui.text.UrlAnnotation;
import androidx.compose.ui.text.VerbatimTtsAnnotation;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.platform.extensions.LocaleListHelperMethods;
import androidx.compose.ui.text.platform.extensions.SpannableExtensions_androidKt;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextForegroundStyle;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.Density;
import defpackage.y5;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidAccessibilitySpannableString_androidKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.ArrayList] */
    public static final SpannableString a(AnnotatedString annotatedString, Density density, URLSpanCache uRLSpanCache) {
        ?? arrayList;
        int i;
        int i2;
        String str = annotatedString.f;
        List list = annotatedString.i;
        SpannableString spannableString = new SpannableString(str);
        List list2 = annotatedString.g;
        if (list2 != null) {
            int size = list2.size();
            int i3 = 0;
            while (i3 < size) {
                AnnotatedString.Range range = (AnnotatedString.Range) list2.get(i3);
                SpanStyle spanStyle = (SpanStyle) range.a;
                int i4 = range.b;
                int i5 = range.c;
                long a = spanStyle.a.getA();
                int i6 = size;
                long j = spanStyle.fontSize;
                FontWeight fontWeight = spanStyle.fontWeight;
                FontStyle fontStyle = spanStyle.fontStyle;
                TextGeometricTransform textGeometricTransform = spanStyle.textGeometricTransform;
                String str2 = str;
                LocaleList localeList = spanStyle.localeList;
                long j2 = spanStyle.l;
                List list3 = list2;
                TextDecoration textDecoration = spanStyle.background;
                TextForegroundStyle textForegroundStyle = spanStyle.a;
                SpannableExtensions_androidKt.b(spannableString, (Color.c(a, textForegroundStyle.getA()) ? textForegroundStyle : TextForegroundStyle.Companion.b(a)).getA(), i4, i5);
                FontWeight fontWeight2 = fontWeight;
                SpannableString spannableString2 = spannableString;
                SpannableExtensions_androidKt.c(spannableString2, j, density, i4, i5);
                if (fontWeight2 == null && fontStyle == null) {
                    i2 = 33;
                } else {
                    if (fontWeight2 == null) {
                        fontWeight2 = FontWeight.j;
                    }
                    int i7 = fontStyle != null ? fontStyle.a : 0;
                    boolean z = fontWeight2.compareTo(FontWeight.i) >= 0;
                    boolean z2 = i7 == 1;
                    if (z2 && z) {
                        i = 3;
                    } else if (z) {
                        i = 1;
                    } else {
                        i = z2 ? 2 : 0;
                    }
                    StyleSpan styleSpan = new StyleSpan(i);
                    i2 = 33;
                    spannableString2.setSpan(styleSpan, i4, i5, 33);
                }
                if (textDecoration != null) {
                    if (textDecoration.a(TextDecoration.c)) {
                        spannableString2.setSpan(new UnderlineSpan(), i4, i5, i2);
                    }
                    if (textDecoration.a(TextDecoration.d)) {
                        spannableString2.setSpan(new StrikethroughSpan(), i4, i5, i2);
                    }
                }
                if (textGeometricTransform != null) {
                    spannableString2.setSpan(new ScaleXSpan(textGeometricTransform.a), i4, i5, i2);
                }
                if (localeList != null) {
                    spannableString2.setSpan(LocaleListHelperMethods.a.a(localeList), i4, i5, i2);
                }
                if (j2 != Color.g) {
                    spannableString2.setSpan(new BackgroundColorSpan(ColorKt.h(j2)), i4, i5, i2);
                }
                i3++;
                spannableString = spannableString2;
                size = i6;
                str = str2;
                list2 = list3;
            }
        }
        SpannableString spannableString3 = spannableString;
        String str3 = str;
        int length = str3.length();
        ?? arrayList2 = EmptyList.f;
        if (list != null) {
            arrayList = new ArrayList(list.size());
            int size2 = list.size();
            for (int i8 = 0; i8 < size2; i8++) {
                Object obj = list.get(i8);
                AnnotatedString.Range range2 = (AnnotatedString.Range) obj;
                if ((range2.a instanceof TtsAnnotation) && AnnotatedStringKt.c(0, length, range2.b, range2.c)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = arrayList2;
        }
        int size3 = arrayList.size();
        for (int i9 = 0; i9 < size3; i9++) {
            AnnotatedString.Range range3 = (AnnotatedString.Range) arrayList.get(i9);
            TtsAnnotation ttsAnnotation = (TtsAnnotation) range3.a;
            int i10 = range3.b;
            int i11 = range3.c;
            if (!(ttsAnnotation instanceof VerbatimTtsAnnotation)) {
                y5.d();
                return null;
            }
            spannableString3.setSpan(new TtsSpan.VerbatimBuilder(((VerbatimTtsAnnotation) ttsAnnotation).a).build(), i10, i11, 33);
        }
        int length2 = str3.length();
        if (list != null) {
            arrayList2 = new ArrayList(list.size());
            int size4 = list.size();
            for (int i12 = 0; i12 < size4; i12++) {
                Object obj2 = list.get(i12);
                AnnotatedString.Range range4 = (AnnotatedString.Range) obj2;
                if ((range4.a instanceof UrlAnnotation) && AnnotatedStringKt.c(0, length2, range4.b, range4.c)) {
                    arrayList2.add(obj2);
                }
            }
        }
        int size5 = arrayList2.size();
        for (int i13 = 0; i13 < size5; i13++) {
            AnnotatedString.Range range5 = (AnnotatedString.Range) arrayList2.get(i13);
            UrlAnnotation urlAnnotation = (UrlAnnotation) range5.a;
            int i14 = range5.b;
            int i15 = range5.c;
            WeakHashMap weakHashMap = uRLSpanCache.a;
            Object uRLSpan = weakHashMap.get(urlAnnotation);
            if (uRLSpan == null) {
                uRLSpan = new URLSpan(urlAnnotation.a);
                weakHashMap.put(urlAnnotation, uRLSpan);
            }
            spannableString3.setSpan((URLSpan) uRLSpan, i14, i15, 33);
        }
        return spannableString3;
    }
}
