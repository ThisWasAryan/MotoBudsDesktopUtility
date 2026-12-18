package com.motorola.motobuds.ui;

import android.content.Context;
import android.content.res.Resources;
import android.text.Annotation;
import android.text.Spanned;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"MotoBuds_rowRelease"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ComposeUtilsKt {
    public static final AnnotatedString a(int i, Composer composer) {
        AnnotatedString annotatedString;
        composer.e(1770784285);
        SpanStyle spanStyle = new SpanStyle(MaterialTheme.a(composer).a, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, TextDecoration.c, (Shadow) null, 61438);
        Resources resources = ((Context) composer.w(AndroidCompositionLocals_androidKt.b)).getResources();
        composer.e(5004770);
        boolean zH = composer.h(i);
        Object objF = composer.f();
        Object obj = Composer.Companion.a;
        if (zH || objF == obj) {
            Object text = resources.getText(i);
            objF = text instanceof Spanned ? (Spanned) text : null;
            composer.C(objF);
        }
        Spanned spanned = (Spanned) objF;
        composer.G();
        if (spanned == null) {
            composer.e(-1648284069);
            annotatedString = new AnnotatedString(6, StringResources_androidKt.a(i, composer), null);
            composer.G();
        } else {
            composer.e(916658949);
            composer.G();
            composer.e(-1633490746);
            boolean zI = composer.I(spanned) | composer.I(spanStyle);
            Object objF2 = composer.f();
            if (zI || objF2 == obj) {
                AnnotatedString.Builder builder = new AnnotatedString.Builder();
                builder.f.append(spanned.toString());
                Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, spanned.length(), Annotation.class);
                annotationArr.getClass();
                for (Annotation annotation : annotationArr) {
                    if (Intrinsics.a(annotation.getKey(), "link")) {
                        int spanStart = spanned.getSpanStart(annotation);
                        int spanEnd = spanned.getSpanEnd(annotation);
                        builder.b(spanStyle, spanStart, spanEnd);
                        String key = annotation.getKey();
                        key.getClass();
                        String value = annotation.getValue();
                        value.getClass();
                        builder.a(spanStart, spanEnd, key, value);
                    }
                }
                objF2 = builder.d();
                composer.C(objF2);
            }
            annotatedString = (AnnotatedString) objF2;
            composer.G();
        }
        composer.G();
        return annotatedString;
    }
}
