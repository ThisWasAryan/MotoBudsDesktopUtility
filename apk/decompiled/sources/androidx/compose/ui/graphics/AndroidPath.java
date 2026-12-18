package androidx.compose.ui.graphics;

import android.graphics.RectF;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import defpackage.j;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/graphics/AndroidPath;", "Landroidx/compose/ui/graphics/Path;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidPath implements Path {
    public final android.graphics.Path a;
    public RectF b;
    public float[] c;
    public android.graphics.Matrix d;

    public AndroidPath(android.graphics.Path path) {
        this.a = path;
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void a(float f, float f2) {
        this.a.moveTo(f, f2);
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void b(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a.cubicTo(f, f2, f3, f4, f5, f6);
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void c(float f, float f2) {
        this.a.lineTo(f, f2);
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void close() {
        this.a.close();
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void d(float f, float f2) {
        this.a.rMoveTo(f, f2);
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void e(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a.rCubicTo(f, f2, f3, f4, f5, f6);
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void f(float f, float f2, float f3, float f4) {
        this.a.quadTo(f, f2, f3, f4);
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void g(float f, float f2, float f3, float f4) {
        this.a.rQuadTo(f, f2, f3, f4);
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void h(int i) {
        this.a.setFillType(i == 1 ? android.graphics.Path.FillType.EVEN_ODD : android.graphics.Path.FillType.WINDING);
    }

    @Override // androidx.compose.ui.graphics.Path
    public final int i() {
        return this.a.getFillType() == android.graphics.Path.FillType.EVEN_ODD ? 1 : 0;
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void j() {
        this.a.rewind();
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void k(RoundRect roundRect) {
        if (this.b == null) {
            this.b = new RectF();
        }
        RectF rectF = this.b;
        rectF.getClass();
        float f = roundRect.a;
        long j = roundRect.h;
        long j2 = roundRect.g;
        long j3 = roundRect.f;
        long j4 = roundRect.e;
        rectF.set(f, roundRect.b, roundRect.c, roundRect.d);
        if (this.c == null) {
            this.c = new float[8];
        }
        float[] fArr = this.c;
        fArr.getClass();
        fArr[0] = CornerRadius.b(j4);
        fArr[1] = CornerRadius.c(j4);
        fArr[2] = CornerRadius.b(j3);
        fArr[3] = CornerRadius.c(j3);
        fArr[4] = CornerRadius.b(j2);
        fArr[5] = CornerRadius.c(j2);
        fArr[6] = CornerRadius.b(j);
        fArr[7] = CornerRadius.c(j);
        RectF rectF2 = this.b;
        rectF2.getClass();
        float[] fArr2 = this.c;
        fArr2.getClass();
        this.a.addRoundRect(rectF2, fArr2, android.graphics.Path.Direction.CCW);
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void l(long j) {
        android.graphics.Matrix matrix = this.d;
        if (matrix == null) {
            this.d = new android.graphics.Matrix();
        } else {
            matrix.reset();
        }
        android.graphics.Matrix matrix2 = this.d;
        matrix2.getClass();
        matrix2.setTranslate(Offset.d(j), Offset.e(j));
        android.graphics.Matrix matrix3 = this.d;
        matrix3.getClass();
        this.a.transform(matrix3);
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void m(float f, float f2) {
        this.a.rLineTo(f, f2);
    }

    public final void n(Rect rect) {
        float f = rect.a;
        float f2 = rect.d;
        float f3 = rect.c;
        float f4 = rect.b;
        if (Float.isNaN(f)) {
            j.m("Rect.left is NaN");
            return;
        }
        if (Float.isNaN(f4)) {
            j.m("Rect.top is NaN");
            return;
        }
        if (Float.isNaN(f3)) {
            j.m("Rect.right is NaN");
            return;
        }
        if (Float.isNaN(f2)) {
            j.m("Rect.bottom is NaN");
            return;
        }
        if (this.b == null) {
            this.b = new RectF();
        }
        RectF rectF = this.b;
        rectF.getClass();
        rectF.set(rect.a, f4, f3, f2);
        RectF rectF2 = this.b;
        rectF2.getClass();
        this.a.addRect(rectF2, android.graphics.Path.Direction.CCW);
    }

    public final boolean o(Path path, Path path2, int i) {
        android.graphics.Path.Op op;
        if (i == 0) {
            op = android.graphics.Path.Op.DIFFERENCE;
        } else if (i == 1) {
            op = android.graphics.Path.Op.INTERSECT;
        } else if (i == 4) {
            op = android.graphics.Path.Op.REVERSE_DIFFERENCE;
        } else {
            op = i == 2 ? android.graphics.Path.Op.UNION : android.graphics.Path.Op.XOR;
        }
        if (!(path instanceof AndroidPath)) {
            y5.s("Unable to obtain android.graphics.Path");
            return false;
        }
        android.graphics.Path path3 = ((AndroidPath) path).a;
        if (path2 instanceof AndroidPath) {
            return this.a.op(path3, ((AndroidPath) path2).a, op);
        }
        y5.s("Unable to obtain android.graphics.Path");
        return false;
    }

    @Override // androidx.compose.ui.graphics.Path
    public final void reset() {
        this.a.reset();
    }
}
