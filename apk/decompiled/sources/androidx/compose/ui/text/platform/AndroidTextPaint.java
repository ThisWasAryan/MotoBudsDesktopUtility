package androidx.compose.ui.text.platform;

import android.text.TextPaint;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPaint;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.text.style.TextDecoration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/text/platform/AndroidTextPaint;", "Landroid/text/TextPaint;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidTextPaint extends TextPaint {
    public final AndroidPaint a;
    public TextDecoration b;
    public Shadow c;
    public DrawStyle d;

    public AndroidTextPaint(float f) {
        super(1);
        ((TextPaint) this).density = f;
        this.a = new AndroidPaint(this);
        this.b = TextDecoration.b;
        this.c = Shadow.d;
    }

    public final void a(Brush brush, long j, float f) {
        boolean z = brush instanceof SolidColor;
        AndroidPaint androidPaint = this.a;
        if ((z && ((SolidColor) brush).a != Color.g) || ((brush instanceof ShaderBrush) && j != Size.c)) {
            brush.a(Float.isNaN(f) ? androidPaint.b() : RangesKt.b(f, 0.0f, 1.0f), j, androidPaint);
        } else if (brush == null) {
            androidPaint.d(null);
        }
    }

    public final void b(DrawStyle drawStyle) {
        if (drawStyle == null || Intrinsics.a(this.d, drawStyle)) {
            return;
        }
        this.d = drawStyle;
        boolean zEquals = drawStyle.equals(Fill.a);
        AndroidPaint androidPaint = this.a;
        if (zEquals) {
            androidPaint.p(0);
            return;
        }
        if (drawStyle instanceof Stroke) {
            androidPaint.p(1);
            Stroke stroke = (Stroke) drawStyle;
            androidPaint.o(stroke.a);
            androidPaint.n(stroke.b);
            androidPaint.m(stroke.d);
            androidPaint.l(stroke.c);
            androidPaint.a.setPathEffect(null);
        }
    }

    public final void c(Shadow shadow) {
        if (shadow == null || Intrinsics.a(this.c, shadow)) {
            return;
        }
        this.c = shadow;
        if (shadow.equals(Shadow.d)) {
            clearShadowLayer();
            return;
        }
        Shadow shadow2 = this.c;
        float f = shadow2.c;
        if (f == 0.0f) {
            f = Float.MIN_VALUE;
        }
        setShadowLayer(f, Offset.d(shadow2.b), Offset.e(this.c.b), ColorKt.h(this.c.a));
    }

    public final void d(TextDecoration textDecoration) {
        if (textDecoration == null || Intrinsics.a(this.b, textDecoration)) {
            return;
        }
        this.b = textDecoration;
        setUnderlineText(textDecoration.a(TextDecoration.c));
        setStrikeThruText(this.b.a(TextDecoration.d));
    }
}
