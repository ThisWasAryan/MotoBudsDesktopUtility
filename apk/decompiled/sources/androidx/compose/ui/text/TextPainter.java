package androidx.compose.ui.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextForegroundStyle;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/text/TextPainter;", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class TextPainter {
    /* JADX WARN: Code duplicated, block: B:43:0x0086  */
    /* JADX WARN: Code duplicated, block: B:50:0x0091  */
    /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:? A[SYNTHETIC] */
    public static void a(Canvas canvas, TextLayoutResult textLayoutResult) throws Throwable {
        Canvas canvas2;
        Throwable th;
        MultiParagraph multiParagraph = textLayoutResult.b;
        boolean zD = textLayoutResult.d();
        TextLayoutInput textLayoutInput = textLayoutResult.a;
        boolean z = zD && textLayoutInput.f != 3;
        if (z) {
            long j = textLayoutResult.c;
            Rect rectA = RectKt.a(Offset.b, SizeKt.a((int) (j >> 32), (int) (j & 4294967295L)));
            canvas.i();
            canvas.q(rectA);
        }
        SpanStyle spanStyle = textLayoutInput.b.a;
        TextDecoration textDecoration = spanStyle.background;
        TextForegroundStyle textForegroundStyle = spanStyle.a;
        if (textDecoration == null) {
            textDecoration = TextDecoration.b;
        }
        TextDecoration textDecoration2 = textDecoration;
        Shadow shadow = spanStyle.shadow;
        if (shadow == null) {
            shadow = Shadow.d;
        }
        Shadow shadow2 = shadow;
        DrawStyle drawStyle = spanStyle.drawStyle;
        if (drawStyle == null) {
            drawStyle = Fill.a;
        }
        DrawStyle drawStyle2 = drawStyle;
        try {
            Brush brushE = textForegroundStyle.e();
            TextForegroundStyle.Unspecified unspecified = TextForegroundStyle.Unspecified.a;
            try {
                if (brushE == null) {
                    long a = textForegroundStyle != unspecified ? textForegroundStyle.getA() : Color.b;
                    canvas2 = canvas;
                    try {
                        MultiParagraph.c(multiParagraph, canvas2, a, shadow2, textDecoration2, drawStyle2);
                        if (z) {
                            canvas2.r();
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        th = th;
                        if (!z) {
                            throw th;
                        }
                        canvas2.r();
                        throw th;
                    }
                }
                float b = textForegroundStyle != unspecified ? textForegroundStyle.getB() : 1.0f;
                canvas2 = canvas;
                try {
                    MultiParagraph.d(multiParagraph, canvas2, brushE, b, shadow2, textDecoration2, drawStyle2);
                    canvas2 = canvas2;
                    if (z) {
                        canvas2.r();
                        return;
                    }
                    return;
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    if (!z) {
                        throw th;
                    }
                    canvas2.r();
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                canvas2 = canvas;
            }
        } catch (Throwable th5) {
            th = th5;
            canvas2 = canvas;
        }
        if (!z) {
            throw th;
        }
        canvas2.r();
        throw th;
    }
}
