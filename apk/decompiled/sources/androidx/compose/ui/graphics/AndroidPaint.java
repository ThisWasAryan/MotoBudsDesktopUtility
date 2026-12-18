package androidx.compose.ui.graphics;

import android.graphics.Shader;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/graphics/AndroidPaint;", "Landroidx/compose/ui/graphics/Paint;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class AndroidPaint implements Paint {
    public final android.graphics.Paint a;
    public int b = 3;
    public Shader c;
    public ColorFilter d;

    public AndroidPaint(android.graphics.Paint paint) {
        this.a = paint;
    }

    @Override // androidx.compose.ui.graphics.Paint
    public final long a() {
        return ColorKt.b(this.a.getColor());
    }

    @Override // androidx.compose.ui.graphics.Paint
    public final float b() {
        return this.a.getAlpha() / 255.0f;
    }

    @Override // androidx.compose.ui.graphics.Paint
    /* JADX INFO: renamed from: c, reason: from getter */
    public final android.graphics.Paint getA() {
        return this.a;
    }

    @Override // androidx.compose.ui.graphics.Paint
    public final void d(Shader shader) {
        this.c = shader;
        this.a.setShader(shader);
    }

    @Override // androidx.compose.ui.graphics.Paint
    /* JADX INFO: renamed from: e, reason: from getter */
    public final Shader getC() {
        return this.c;
    }

    @Override // androidx.compose.ui.graphics.Paint
    public final void f(long j) {
        this.a.setColor(ColorKt.h(j));
    }

    public final int g() {
        android.graphics.Paint.Cap strokeCap = this.a.getStrokeCap();
        int i = strokeCap == null ? -1 : AndroidPaint_androidKt.WhenMappings.a[strokeCap.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 2;
        }
        return 1;
    }

    public final int h() {
        android.graphics.Paint.Join strokeJoin = this.a.getStrokeJoin();
        int i = strokeJoin == null ? -1 : AndroidPaint_androidKt.WhenMappings.b[strokeJoin.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 2;
    }

    public final void i(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        WrapperVerificationHelperMethods.a.a(this.a, i);
    }

    public final void j(ColorFilter colorFilter) {
        this.d = colorFilter;
        this.a.setColorFilter(colorFilter != null ? colorFilter.a : null);
    }

    public final void k(int i) {
        this.a.setFilterBitmap(!(i == 0));
    }

    public final void l(int i) {
        android.graphics.Paint.Cap cap;
        if (i == 2) {
            cap = android.graphics.Paint.Cap.SQUARE;
        } else if (i == 1) {
            cap = android.graphics.Paint.Cap.ROUND;
        } else {
            cap = i == 0 ? android.graphics.Paint.Cap.BUTT : android.graphics.Paint.Cap.BUTT;
        }
        this.a.setStrokeCap(cap);
    }

    public final void m(int i) {
        android.graphics.Paint.Join join;
        if (i == 0) {
            join = android.graphics.Paint.Join.MITER;
        } else if (i == 2) {
            join = android.graphics.Paint.Join.BEVEL;
        } else {
            join = i == 1 ? android.graphics.Paint.Join.ROUND : android.graphics.Paint.Join.MITER;
        }
        this.a.setStrokeJoin(join);
    }

    public final void n(float f) {
        this.a.setStrokeMiter(f);
    }

    public final void o(float f) {
        this.a.setStrokeWidth(f);
    }

    public final void p(int i) {
        this.a.setStyle(i == 1 ? android.graphics.Paint.Style.STROKE : android.graphics.Paint.Style.FILL);
    }

    @Override // androidx.compose.ui.graphics.Paint
    public final void q(float f) {
        this.a.setAlpha((int) Math.rint(f * 255.0f));
    }
}
