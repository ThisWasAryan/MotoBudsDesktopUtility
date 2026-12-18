package androidx.compose.ui.text.android;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.android.style.BaselineShiftSpan;
import androidx.compose.ui.text.android.style.IndentationFixSpanKt;
import androidx.compose.ui.text.android.style.LineHeightStyleSpan;
import defpackage.j;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/text/android/TextLayout;", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TextLayout {
    public final boolean a;
    public final boolean b;
    public final Layout c;
    public final int d;
    public final int e;
    public final int f;
    public final float g;
    public final float h;
    public final boolean i;
    public final Paint.FontMetricsInt j;
    public final int k;
    public final LineHeightStyleSpan[] l;
    public final Rect m = new Rect();
    public final Lazy n;

    /* JADX WARN: Code duplicated, block: B:103:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:108:0x0233  */
    /* JADX WARN: Code duplicated, block: B:121:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:122:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:131:0x01f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:93:0x01db  */
    /* JADX WARN: Code duplicated, block: B:95:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ed  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r29v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v37 */
    public TextLayout(CharSequence charSequence, float f, TextPaint textPaint, int i, TextUtils.TruncateAt truncateAt, int i2, boolean z, int i3, int i4, int i5, int i6, int i7, int i8, LayoutIntrinsics layoutIntrinsics) {
        int i9;
        TextDirectionHeuristic textDirectionHeuristic;
        StaticLayoutFactory23 staticLayoutFactory23;
        Layout layoutA;
        final TextLayout textLayout;
        char c;
        long j;
        int i10;
        int i11;
        int i12;
        LineHeightStyleSpan[] lineHeightStyleSpanArr;
        int length;
        int i13;
        int iMax;
        int iMax2;
        long j2;
        int i14;
        Layout layout;
        Paint.FontMetricsInt fontMetricsInt;
        int i15;
        int iE;
        int i16;
        boolean zA;
        this.a = z;
        int length2 = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicA = TextLayoutKt.a(i2);
        Layout.Alignment alignment = TextAlignmentAdapter.a;
        Layout.Alignment alignment2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? Layout.Alignment.ALIGN_NORMAL : TextAlignmentAdapter.b : TextAlignmentAdapter.a : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        boolean z2 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length2, BaselineShiftSpan.class) < length2;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics metricsA = layoutIntrinsics.a();
            double d = f;
            int iCeil = (int) Math.ceil(d);
            StaticLayoutFactory23 staticLayoutFactory24 = StaticLayoutFactory.a;
            boolean z3 = z2;
            boolean z4 = true;
            if (metricsA == null || layoutIntrinsics.b() > f || z3) {
                z4 = true;
                this.i = false;
                i9 = i3;
                textDirectionHeuristic = textDirectionHeuristicA;
                staticLayoutFactory23 = staticLayoutFactory24;
                layoutA = staticLayoutFactory23.a(new StaticLayoutParams(charSequence, charSequence.length(), textPaint, iCeil, textDirectionHeuristic, alignment2, i9, truncateAt, (int) Math.ceil(d), i8, z, i4, i5, i6, i7));
                textLayout = this;
            } else {
                this.i = true;
                if (iCeil < 0) {
                    throw new IllegalArgumentException("negative width");
                }
                if (iCeil < 0) {
                    throw new IllegalArgumentException("negative ellipsized width");
                }
                layoutA = Build.VERSION.SDK_INT >= 33 ? BoringLayoutFactory33.a(charSequence, textPaint, iCeil, alignment2, 1.0f, 0.0f, metricsA, z, true, truncateAt, iCeil) : BoringLayoutFactoryDefault.a(charSequence, textPaint, iCeil, alignment2, 1.0f, 0.0f, metricsA, z, truncateAt, iCeil);
                i9 = i3;
                textLayout = this;
                textDirectionHeuristic = textDirectionHeuristicA;
                staticLayoutFactory23 = staticLayoutFactory24;
            }
            textLayout.c = layoutA;
            Trace.endSection();
            int iMin = Math.min(layoutA.getLineCount(), i9);
            textLayout.d = iMin;
            int i17 = iMin - 1;
            textLayout.b = iMin >= i9 && (layoutA.getEllipsisCount(i17) > 0 || layoutA.getLineEnd(i17) != charSequence.length());
            long j3 = TextLayoutKt.b;
            if (!z) {
                if (textLayout.i) {
                    i11 = 33;
                    zA = Build.VERSION.SDK_INT >= 33 ? ((BoringLayout) layoutA).isFallbackLineSpacingEnabled() : false;
                } else {
                    i11 = 33;
                    zA = Build.VERSION.SDK_INT >= 33 ? StaticLayoutFactory33.a((StaticLayout) layoutA) : z4;
                }
                if (zA) {
                    c = ' ';
                    j = 4294967295L;
                    i10 = 1;
                } else {
                    TextPaint paint = layoutA.getPaint();
                    CharSequence text = layoutA.getText();
                    i12 = 0;
                    c = ' ';
                    Rect rectA = PaintExtensionsKt.a(paint, text, layoutA.getLineStart(0), layoutA.getLineEnd(0));
                    int lineAscent = layoutA.getLineAscent(0);
                    j = 4294967295L;
                    int i18 = rectA.top;
                    int topPadding = i18 < lineAscent ? lineAscent - i18 : layoutA.getTopPadding();
                    i10 = 1;
                    rectA = iMin != 1 ? PaintExtensionsKt.a(paint, text, layoutA.getLineStart(i17), layoutA.getLineEnd(i17)) : rectA;
                    int lineDescent = layoutA.getLineDescent(i17);
                    int i19 = rectA.bottom;
                    int bottomPadding = i19 > lineDescent ? i19 - lineDescent : layoutA.getBottomPadding();
                    if (topPadding != 0 || bottomPadding != 0) {
                        j3 = (((long) topPadding) << 32) | (((long) bottomPadding) & 4294967295L);
                    }
                }
                if (layoutA.getText() instanceof Spanned) {
                    CharSequence text2 = layoutA.getText();
                    text2.getClass();
                    lineHeightStyleSpanArr = (LineHeightStyleSpan[]) ((Spanned) text2).getSpans(i12, layoutA.getText().length(), LineHeightStyleSpan.class);
                    if (lineHeightStyleSpanArr.length == 0) {
                        lineHeightStyleSpanArr = new LineHeightStyleSpan[i12];
                    }
                } else {
                    lineHeightStyleSpanArr = new LineHeightStyleSpan[i12];
                }
                textLayout.l = lineHeightStyleSpanArr;
                length = lineHeightStyleSpanArr.length;
                i13 = i12;
                iMax = i13;
                iMax2 = iMax;
                while (i13 < length) {
                    LineHeightStyleSpan lineHeightStyleSpan = lineHeightStyleSpanArr[i13];
                    int i20 = lineHeightStyleSpan.o;
                    iMax = i20 < 0 ? Math.max(iMax, Math.abs(i20)) : iMax;
                    i16 = lineHeightStyleSpan.p;
                    if (i16 < 0) {
                        iMax2 = Math.max(iMax, Math.abs(i16));
                    }
                    i13++;
                }
                if (iMax == 0 || iMax2 != 0) {
                    j2 = (((long) iMax) << c) | (((long) iMax2) & j);
                } else {
                    j2 = TextLayoutKt.b;
                }
                textLayout.e = Math.max((int) (j3 >> c), (int) (j2 >> c));
                textLayout.f = Math.max((int) (j3 & j), (int) (j2 & j));
                LineHeightStyleSpan[] lineHeightStyleSpanArr2 = textLayout.l;
                i14 = textLayout.d - i10;
                layout = textLayout.c;
                fontMetricsInt = null;
                if (layout.getLineStart(i14) == layout.getLineEnd(i14) || lineHeightStyleSpanArr2.length == 0) {
                    i15 = i12;
                } else {
                    TextDirectionHeuristic textDirectionHeuristic2 = textDirectionHeuristic;
                    SpannableString spannableString = new SpannableString("\u200b");
                    if (lineHeightStyleSpanArr2.length == 0) {
                        j.z("Array is empty.");
                        throw null;
                    }
                    LineHeightStyleSpan lineHeightStyleSpan2 = lineHeightStyleSpanArr2[i12];
                    spannableString.setSpan(new LineHeightStyleSpan(lineHeightStyleSpan2.f, spannableString.length(), (i14 == 0 || !lineHeightStyleSpan2.i) ? lineHeightStyleSpan2.i : i12, lineHeightStyleSpan2.i, lineHeightStyleSpan2.j), i12, spannableString.length(), i11);
                    i15 = i12;
                    StaticLayout staticLayoutA = staticLayoutFactory23.a(new StaticLayoutParams(spannableString, spannableString.length(), textPaint, Integer.MAX_VALUE, textDirectionHeuristic2, LayoutCompat.a, Integer.MAX_VALUE, null, Integer.MAX_VALUE, 0, textLayout.a, 0, 0, 0, 0));
                    fontMetricsInt = new Paint.FontMetricsInt();
                    fontMetricsInt.ascent = staticLayoutA.getLineAscent(i15);
                    fontMetricsInt.descent = staticLayoutA.getLineDescent(i15);
                    fontMetricsInt.top = staticLayoutA.getLineTop(i15);
                    fontMetricsInt.bottom = staticLayoutA.getLineBottom(i15);
                }
                if (fontMetricsInt != null) {
                    iE = fontMetricsInt.bottom - ((int) (textLayout.e(i17) - textLayout.g(i17)));
                } else {
                    iE = i15;
                }
                textLayout.k = iE;
                textLayout.j = fontMetricsInt;
                Layout layout2 = textLayout.c;
                textLayout.g = IndentationFixSpanKt.a(layout2, i17, layout2.getPaint());
                Layout layout3 = textLayout.c;
                textLayout.h = IndentationFixSpanKt.b(layout3, i17, layout3.getPaint());
                textLayout.n = LazyKt.a(LazyThreadSafetyMode.g, new Function0<LayoutHelper>() { // from class: androidx.compose.ui.text.android.TextLayout$layoutHelper$2
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return new LayoutHelper(this.g.c);
                    }
                });
            }
            c = ' ';
            j = 4294967295L;
            i10 = 1;
            i11 = 33;
            i12 = 0;
            if (layoutA.getText() instanceof Spanned) {
                lineHeightStyleSpanArr = new LineHeightStyleSpan[i12];
            } else {
                CharSequence text3 = layoutA.getText();
                text3.getClass();
                lineHeightStyleSpanArr = (LineHeightStyleSpan[]) ((Spanned) text3).getSpans(i12, layoutA.getText().length(), LineHeightStyleSpan.class);
                if (lineHeightStyleSpanArr.length == 0) {
                    lineHeightStyleSpanArr = new LineHeightStyleSpan[i12];
                }
            }
            textLayout.l = lineHeightStyleSpanArr;
            length = lineHeightStyleSpanArr.length;
            i13 = i12;
            iMax = i13;
            iMax2 = iMax;
            while (i13 < length) {
                LineHeightStyleSpan lineHeightStyleSpan3 = lineHeightStyleSpanArr[i13];
                int i21 = lineHeightStyleSpan3.o;
                if (i21 < 0) {
                }
                i16 = lineHeightStyleSpan3.p;
                if (i16 < 0) {
                    iMax2 = Math.max(iMax, Math.abs(i16));
                }
                i13++;
            }
            if (iMax == 0) {
                j2 = (((long) iMax) << c) | (((long) iMax2) & j);
            } else {
                j2 = (((long) iMax) << c) | (((long) iMax2) & j);
            }
            textLayout.e = Math.max((int) (j3 >> c), (int) (j2 >> c));
            textLayout.f = Math.max((int) (j3 & j), (int) (j2 & j));
            LineHeightStyleSpan[] lineHeightStyleSpanArr3 = textLayout.l;
            i14 = textLayout.d - i10;
            layout = textLayout.c;
            fontMetricsInt = null;
            if (layout.getLineStart(i14) == layout.getLineEnd(i14)) {
                i15 = i12;
            } else {
                i15 = i12;
            }
            if (fontMetricsInt != null) {
                iE = fontMetricsInt.bottom - ((int) (textLayout.e(i17) - textLayout.g(i17)));
            } else {
                iE = i15;
            }
            textLayout.k = iE;
            textLayout.j = fontMetricsInt;
            Layout layout4 = textLayout.c;
            textLayout.g = IndentationFixSpanKt.a(layout4, i17, layout4.getPaint());
            Layout layout5 = textLayout.c;
            textLayout.h = IndentationFixSpanKt.b(layout5, i17, layout5.getPaint());
            textLayout.n = LazyKt.a(LazyThreadSafetyMode.g, new Function0<LayoutHelper>() { // from class: androidx.compose.ui.text.android.TextLayout$layoutHelper$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return new LayoutHelper(this.g.c);
                }
            });
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final void a(int i, int i2, float[] fArr, int i3) {
        float fA;
        float fA2;
        TextLayout textLayout = this;
        Layout layout = textLayout.c;
        int length = layout.getText().length();
        if (i < 0) {
            j.x("startOffset must be > 0");
            return;
        }
        if (i >= length) {
            j.x("startOffset must be less than text length");
            return;
        }
        if (i2 <= i) {
            j.x("endOffset must be greater than startOffset");
            return;
        }
        if (i2 > length) {
            j.x("endOffset must be smaller or equal to text length");
            return;
        }
        if (fArr.length - i3 < (i2 - i) * 4) {
            j.x("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
            return;
        }
        int lineForOffset = layout.getLineForOffset(i);
        int lineForOffset2 = layout.getLineForOffset(i2 - 1);
        HorizontalPositionCache horizontalPositionCache = new HorizontalPositionCache(textLayout);
        if (lineForOffset > lineForOffset2) {
            return;
        }
        int i4 = lineForOffset;
        int i5 = i3;
        while (true) {
            int lineStart = layout.getLineStart(i4);
            int iF = textLayout.f(i4);
            int iMin = Math.min(i2, iF);
            float fG = textLayout.g(i4);
            float fE = textLayout.e(i4);
            boolean z = false;
            boolean z2 = layout.getParagraphDirection(i4) == 1;
            for (int iMax = Math.max(i, lineStart); iMax < iMin; iMax++) {
                boolean zIsRtlCharAt = layout.isRtlCharAt(iMax);
                if (!z2 || zIsRtlCharAt) {
                    if (z2 && zIsRtlCharAt) {
                        z = false;
                        float fA3 = horizontalPositionCache.a(iMax, false, false, false);
                        fA = horizontalPositionCache.a(iMax + 1, true, true, false);
                        fA2 = fA3;
                    } else {
                        z = false;
                        if (z2 || !zIsRtlCharAt) {
                            fA = horizontalPositionCache.a(iMax, false, false, false);
                            fA2 = horizontalPositionCache.a(iMax + 1, true, true, false);
                        } else {
                            fA2 = horizontalPositionCache.a(iMax, false, false, true);
                            fA = horizontalPositionCache.a(iMax + 1, true, true, true);
                        }
                    }
                    fArr[i5] = fA;
                    fArr[i5 + 1] = fG;
                    fArr[i5 + 2] = fA2;
                    fArr[i5 + 3] = fE;
                    i5 += 4;
                } else {
                    fA = horizontalPositionCache.a(iMax, z, z, true);
                    fA2 = horizontalPositionCache.a(iMax + 1, true, true, true);
                }
                z = false;
                fArr[i5] = fA;
                fArr[i5 + 1] = fG;
                fArr[i5 + 2] = fA2;
                fArr[i5 + 3] = fE;
                i5 += 4;
            }
            if (i4 == lineForOffset2) {
                return;
            }
            i4++;
            textLayout = this;
        }
    }

    public final int b() {
        boolean z = this.b;
        Layout layout = this.c;
        return (z ? layout.getLineBottom(this.d - 1) : layout.getHeight()) + this.e + this.f + this.k;
    }

    public final float c(int i) {
        if (i == this.d - 1) {
            return this.g + this.h;
        }
        return 0.0f;
    }

    public final float d(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.e + ((i != this.d + (-1) || (fontMetricsInt = this.j) == null) ? this.c.getLineBaseline(i) : g(i) - fontMetricsInt.ascent);
    }

    public final float e(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        int i2 = this.d;
        int i3 = i2 - 1;
        Layout layout = this.c;
        if (i != i3 || (fontMetricsInt = this.j) == null) {
            return this.e + layout.getLineBottom(i) + (i == i2 + (-1) ? this.f : 0);
        }
        return layout.getLineBottom(i - 1) + fontMetricsInt.bottom;
    }

    public final int f(int i) {
        Layout layout = this.c;
        return layout.getEllipsisStart(i) == 0 ? layout.getLineEnd(i) : layout.getText().length();
    }

    public final float g(int i) {
        return this.c.getLineTop(i) + (i == 0 ? 0 : this.e);
    }

    public final float h(int i, boolean z) {
        return c(this.c.getLineForOffset(i)) + ((LayoutHelper) this.n.getValue()).b(i, true, z);
    }

    public final float i(int i, boolean z) {
        return c(this.c.getLineForOffset(i)) + ((LayoutHelper) this.n.getValue()).b(i, false, z);
    }
}
