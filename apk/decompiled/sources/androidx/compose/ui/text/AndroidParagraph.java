package androidx.compose.ui.text;

import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.AndroidPaint;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.android.LayoutIntrinsics;
import androidx.compose.ui.text.android.TextAndroidCanvas;
import androidx.compose.ui.text.android.TextLayout;
import androidx.compose.ui.text.android.TextLayoutKt;
import androidx.compose.ui.text.android.selection.WordBoundary;
import androidx.compose.ui.text.android.style.IndentationFixSpan;
import androidx.compose.ui.text.android.style.PlaceholderSpan;
import androidx.compose.ui.text.platform.AndroidParagraphHelper_androidKt;
import androidx.compose.ui.text.platform.AndroidParagraphHelper_androidKt$NoopSpan$1;
import androidx.compose.ui.text.platform.AndroidParagraphIntrinsics;
import androidx.compose.ui.text.platform.AndroidTextPaint;
import androidx.compose.ui.text.platform.style.ShaderBrushSpan;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import defpackage.j;
import defpackage.y5;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/text/AndroidParagraph;", "Landroidx/compose/ui/text/Paragraph;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidParagraph implements Paragraph {
    public final AndroidParagraphIntrinsics a;
    public final int b;
    public final long c;
    public final TextLayout d;
    public final CharSequence e;
    public final List f;
    public final Lazy g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[ResolvedTextDirection.values().length];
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

    /* JADX WARN: Code duplicated, block: B:100:0x012e  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d1  */
    public AndroidParagraph(AndroidParagraphIntrinsics androidParagraphIntrinsics, int i, boolean z, long j) {
        int i2;
        int i3;
        TextUtils.TruncateAt truncateAt;
        ShaderBrushSpan[] shaderBrushSpanArr;
        List list;
        Rect rect;
        float fE;
        this.a = androidParagraphIntrinsics;
        this.b = i;
        this.c = j;
        if (Constraints.j(j) != 0 || Constraints.k(j) != 0) {
            j.x("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
            throw null;
        }
        if (i < 1) {
            j.x("maxLines should be greater than 0");
            throw null;
        }
        TextStyle textStyle = androidParagraphIntrinsics.b;
        CharSequence charSequence = androidParagraphIntrinsics.h;
        CharSequence charSequence2 = charSequence;
        if (z) {
            charSequence2 = charSequence;
            if (!TextUnit.a(textStyle.a.letterSpacing, TextUnitKt.b(0))) {
                charSequence2 = charSequence;
                if (!TextUnit.a(textStyle.a.letterSpacing, TextUnit.c)) {
                    int i4 = textStyle.b.a;
                    charSequence2 = charSequence;
                    charSequence2 = charSequence;
                    charSequence2 = charSequence;
                    if (i4 != Integer.MIN_VALUE && i4 != 5 && i4 != 4) {
                        int length = charSequence.length();
                        charSequence2 = charSequence;
                        if (length != 0) {
                            Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
                            spannableString.setSpan(new IndentationFixSpan(), spannableString.length() - 1, spannableString.length() - 1, 33);
                            charSequence2 = spannableString;
                        }
                    }
                }
            }
        }
        this.e = charSequence2;
        ParagraphStyle paragraphStyle = textStyle.b;
        SpanStyle spanStyle = textStyle.a;
        int i5 = paragraphStyle.a;
        int i6 = 3;
        int i7 = i5 == 1 ? 3 : i5 == 2 ? 4 : i5 == 3 ? 2 : (i5 != 5 && i5 == 6) ? 1 : 0;
        int i8 = i5 == 4 ? 1 : 0;
        int i9 = paragraphStyle.h == 2 ? Build.VERSION.SDK_INT <= 32 ? 2 : 4 : 0;
        int i10 = paragraphStyle.g;
        int i11 = i10 & 255;
        if (i11 == 1) {
            i2 = 0;
        } else if (i11 == 2) {
            i2 = 1;
        } else if (i11 == 3) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        int i12 = (i10 >> 8) & 255;
        if (i12 == 1) {
            i6 = 0;
        } else if (i12 == 2) {
            i6 = 1;
        } else if (i12 == 3) {
            i6 = 2;
        } else if (i12 != 4) {
            i6 = 0;
        }
        int i13 = (i10 >> 16) & 255;
        int i14 = (i13 != 1 && i13 == 2) ? 1 : 0;
        if (z) {
            int i15 = i7;
            truncateAt = TextUtils.TruncateAt.END;
            i3 = i15;
        } else {
            i3 = i7;
            truncateAt = null;
        }
        int i16 = i6;
        int i17 = i2;
        TextLayout textLayoutA = a(i3, i8, truncateAt, i, i9, i17, i16, i14);
        int i18 = textLayoutA.d;
        if (z) {
            int i19 = i3;
            if (textLayoutA.b() <= Constraints.h(j) || i <= 1) {
                this.d = textLayoutA;
            } else {
                int iH = Constraints.h(j);
                for (int i20 = 0; i20 < i18; i20++) {
                    if (textLayoutA.e(i20) > iH) {
                        i18 = i20;
                        break;
                    }
                }
                if (i18 >= 0 && i18 != this.b) {
                    textLayoutA = a(i19, i8, truncateAt, i18 < 1 ? 1 : i18, i9, i17, i16, i14);
                }
                this.d = textLayoutA;
            }
        } else {
            this.d = textLayoutA;
        }
        this.a.g.a(spanStyle.a.e(), SizeKt.a(g(), d()), spanStyle.a.getB());
        Layout layout = this.d.c;
        if (layout.getText() instanceof Spanned) {
            CharSequence text = layout.getText();
            text.getClass();
            shaderBrushSpanArr = (ShaderBrushSpan[]) ((Spanned) text).getSpans(0, layout.getText().length(), ShaderBrushSpan.class);
            if (shaderBrushSpanArr.length == 0) {
                shaderBrushSpanArr = new ShaderBrushSpan[0];
            }
        } else {
            shaderBrushSpanArr = new ShaderBrushSpan[0];
        }
        for (ShaderBrushSpan shaderBrushSpan : shaderBrushSpanArr) {
            shaderBrushSpan.h.setValue(new Size(SizeKt.a(g(), d())));
        }
        CharSequence charSequence3 = this.e;
        if (charSequence3 instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence3;
            Object[] spans = spanned.getSpans(0, charSequence3.length(), PlaceholderSpan.class);
            ArrayList arrayList = new ArrayList(spans.length);
            for (Object obj : spans) {
                PlaceholderSpan placeholderSpan = (PlaceholderSpan) obj;
                int spanStart = spanned.getSpanStart(placeholderSpan);
                int spanEnd = spanned.getSpanEnd(placeholderSpan);
                int lineForOffset = this.d.c.getLineForOffset(spanStart);
                boolean z2 = lineForOffset >= this.b;
                boolean z3 = this.d.c.getEllipsisCount(lineForOffset) > 0 && spanEnd > this.d.c.getEllipsisStart(lineForOffset);
                boolean z4 = spanEnd > this.d.f(lineForOffset);
                if (z3 || z4 || z2) {
                    rect = null;
                } else {
                    int iOrdinal = b(spanStart).ordinal();
                    if (iOrdinal == 0) {
                        fE = e(spanStart, true);
                    } else {
                        if (iOrdinal != 1) {
                            y5.d();
                            throw null;
                        }
                        float fE2 = e(spanStart, true);
                        if (!placeholderSpan.i) {
                            j.m("PlaceholderSpan is not laid out yet.");
                            throw null;
                        }
                        fE = fE2 - placeholderSpan.g;
                    }
                    if (!placeholderSpan.i) {
                        j.m("PlaceholderSpan is not laid out yet.");
                        throw null;
                    }
                    float f = placeholderSpan.g + fE;
                    float fD = this.d.d(lineForOffset) - placeholderSpan.b();
                    rect = new Rect(fE, fD, f, placeholderSpan.b() + fD);
                }
                arrayList.add(rect);
            }
            list = arrayList;
        } else {
            list = EmptyList.f;
        }
        this.f = list;
        this.g = LazyKt.a(LazyThreadSafetyMode.g, new Function0<WordBoundary>() { // from class: androidx.compose.ui.text.AndroidParagraph$wordBoundary$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                AndroidParagraph androidParagraph = this.g;
                return new WordBoundary(androidParagraph.a.g.getTextLocale(), androidParagraph.d.c.getText());
            }
        });
    }

    public final TextLayout a(int i, int i2, TextUtils.TruncateAt truncateAt, int i3, int i4, int i5, int i6, int i7) {
        PlatformParagraphStyle platformParagraphStyle;
        float fG = g();
        AndroidParagraphIntrinsics androidParagraphIntrinsics = this.a;
        AndroidTextPaint androidTextPaint = androidParagraphIntrinsics.g;
        int i8 = androidParagraphIntrinsics.l;
        LayoutIntrinsics layoutIntrinsics = androidParagraphIntrinsics.i;
        TextStyle textStyle = androidParagraphIntrinsics.b;
        AndroidParagraphHelper_androidKt$NoopSpan$1 androidParagraphHelper_androidKt$NoopSpan$1 = AndroidParagraphHelper_androidKt.a;
        PlatformTextStyle platformTextStyle = textStyle.platformStyle;
        return new TextLayout(this.e, fG, androidTextPaint, i, truncateAt, i8, (platformTextStyle == null || (platformParagraphStyle = platformTextStyle.b) == null) ? false : platformParagraphStyle.a, i3, i5, i6, i7, i4, i2, layoutIntrinsics);
    }

    public final ResolvedTextDirection b(int i) {
        return this.d.c.isRtlCharAt(i) ? ResolvedTextDirection.g : ResolvedTextDirection.f;
    }

    public final float c() {
        return this.d.d(0);
    }

    public final float d() {
        return this.d.b();
    }

    public final float e(int i, boolean z) {
        TextLayout textLayout = this.d;
        return z ? textLayout.h(i, false) : textLayout.i(i, false);
    }

    public final float f() {
        TextLayout textLayout = this.d;
        return textLayout.d(textLayout.d - 1);
    }

    public final float g() {
        return Constraints.i(this.c);
    }

    public final void h(Canvas canvas) {
        android.graphics.Canvas canvasA = AndroidCanvas_androidKt.a(canvas);
        TextLayout textLayout = this.d;
        if (textLayout.b) {
            canvasA.save();
            canvasA.clipRect(0.0f, 0.0f, g(), d());
        }
        int i = textLayout.e;
        if (canvasA.getClipBounds(textLayout.m)) {
            if (i != 0) {
                canvasA.translate(0.0f, i);
            }
            TextAndroidCanvas textAndroidCanvas = TextLayoutKt.a;
            textAndroidCanvas.a = canvasA;
            textLayout.c.draw(textAndroidCanvas);
            if (i != 0) {
                canvasA.translate(0.0f, (-1.0f) * i);
            }
        }
        if (textLayout.b) {
            canvasA.restore();
        }
    }

    public final void i(Canvas canvas, long j, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle) {
        AndroidTextPaint androidTextPaint = this.a.g;
        AndroidPaint androidPaint = androidTextPaint.a;
        int i = androidPaint.b;
        if (j != Color.g) {
            androidPaint.f(j);
            androidPaint.d(null);
        }
        androidTextPaint.c(shadow);
        androidTextPaint.d(textDecoration);
        androidTextPaint.b(drawStyle);
        androidTextPaint.a.i(3);
        h(canvas);
        androidTextPaint.a.i(i);
    }

    public final void j(Canvas canvas, Brush brush, float f, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle) {
        AndroidTextPaint androidTextPaint = this.a.g;
        int i = androidTextPaint.a.b;
        androidTextPaint.a(brush, SizeKt.a(g(), d()), f);
        androidTextPaint.c(shadow);
        androidTextPaint.d(textDecoration);
        androidTextPaint.b(drawStyle);
        androidTextPaint.a.i(3);
        h(canvas);
        androidTextPaint.a.i(i);
    }
}
