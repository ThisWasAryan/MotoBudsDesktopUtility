package androidx.compose.ui.graphics;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Region;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.IntOffset;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/graphics/AndroidCanvas;", "Landroidx/compose/ui/graphics/Canvas;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@PublishedApi
@SourceDebugExtension
public final class AndroidCanvas implements Canvas {
    public android.graphics.Canvas a = AndroidCanvas_androidKt.a;
    public Rect b;
    public Rect c;

    @Override // androidx.compose.ui.graphics.Canvas
    public final void a(float f, float f2) {
        this.a.scale(f, f2);
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void b(androidx.compose.ui.geometry.Rect rect, Paint paint) {
        this.a.saveLayer(rect.a, rect.b, rect.c, rect.d, paint.getA(), 31);
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void c(long j, long j2, Paint paint) {
        this.a.drawLine(Offset.d(j), Offset.e(j), Offset.d(j2), Offset.e(j2), paint.getA());
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void d(float f) {
        this.a.rotate(f);
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void e(float f, float f2, float f3, float f4, Paint paint) {
        this.a.drawRect(f, f2, f3, f4, paint.getA());
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void f(ImageBitmap imageBitmap, long j, long j2, long j3, long j4, Paint paint) {
        if (this.b == null) {
            this.b = new Rect();
            this.c = new Rect();
        }
        android.graphics.Canvas canvas = this.a;
        Bitmap bitmapA = AndroidImageBitmap_androidKt.a(imageBitmap);
        Rect rect = this.b;
        rect.getClass();
        int i = IntOffset.c;
        int i2 = (int) (j >> 32);
        rect.left = i2;
        int i3 = (int) (j & 4294967295L);
        rect.top = i3;
        rect.right = i2 + ((int) (j2 >> 32));
        rect.bottom = i3 + ((int) (j2 & 4294967295L));
        Rect rect2 = this.c;
        rect2.getClass();
        int i4 = (int) (j3 >> 32);
        rect2.left = i4;
        int i5 = (int) (j3 & 4294967295L);
        rect2.top = i5;
        rect2.right = i4 + ((int) (j4 >> 32));
        rect2.bottom = i5 + ((int) (j4 & 4294967295L));
        canvas.drawBitmap(bitmapA, rect, rect2, paint.getA());
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void g(ImageBitmap imageBitmap, long j, Paint paint) {
        this.a.drawBitmap(AndroidImageBitmap_androidKt.a(imageBitmap), Offset.d(j), Offset.e(j), paint.getA());
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void h(float f, float f2, float f3, float f4, float f5, float f6, Paint paint) {
        this.a.drawArc(f, f2, f3, f4, f5, f6, false, paint.getA());
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void i() {
        this.a.save();
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void j() {
        CanvasZHelper.a.a(this.a, false);
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void k(Path path) {
        android.graphics.Canvas canvas = this.a;
        if (path instanceof AndroidPath) {
            canvas.clipPath(((AndroidPath) path).a, Region.Op.INTERSECT);
        } else {
            y5.s("Unable to obtain android.graphics.Path");
        }
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void l(float[] fArr) {
        int i = 0;
        while (i < 4) {
            int i2 = 0;
            while (i2 < 4) {
                if (fArr[(i * 4) + i2] != (i == i2 ? 1.0f : 0.0f)) {
                    android.graphics.Matrix matrix = new android.graphics.Matrix();
                    AndroidMatrixConversions_androidKt.a(matrix, fArr);
                    this.a.concat(matrix);
                    return;
                }
                i2++;
            }
            i++;
        }
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void m(Path path, Paint paint) {
        android.graphics.Canvas canvas = this.a;
        if (path instanceof AndroidPath) {
            canvas.drawPath(((AndroidPath) path).a, paint.getA());
        } else {
            y5.s("Unable to obtain android.graphics.Path");
        }
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void o(float f, float f2, float f3, float f4, int i) {
        this.a.clipRect(f, f2, f3, f4, i == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void p(float f, float f2) {
        this.a.translate(f, f2);
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void r() {
        this.a.restore();
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void s(float f, long j, Paint paint) {
        this.a.drawCircle(Offset.d(j), Offset.e(j), f, paint.getA());
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void t() {
        CanvasZHelper.a.a(this.a, true);
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public final void u(float f, float f2, float f3, float f4, float f5, float f6, Paint paint) {
        this.a.drawRoundRect(f, f2, f3, f4, f5, f6, paint.getA());
    }
}
