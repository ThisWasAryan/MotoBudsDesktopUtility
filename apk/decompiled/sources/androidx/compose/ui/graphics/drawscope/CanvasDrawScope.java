package androidx.compose.ui.graphics.drawscope;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPaint;
import androidx.compose.ui.graphics.AndroidPaint_androidKt;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Paint;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "DrawParams", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CanvasDrawScope implements DrawScope {
    public final DrawParams f;
    public final CanvasDrawScope$drawContext$1 g;
    public AndroidPaint h;
    public AndroidPaint i;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope$DrawParams;", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @PublishedApi
    public static final /* data */ class DrawParams {
        public Density a;
        public LayoutDirection b;
        public Canvas c;
        public long d;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DrawParams)) {
                return false;
            }
            DrawParams drawParams = (DrawParams) obj;
            return Intrinsics.a(this.a, drawParams.a) && this.b == drawParams.b && Intrinsics.a(this.c, drawParams.c) && Size.a(this.d, drawParams.d);
        }

        public final int hashCode() {
            int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
            long j = this.d;
            int i = Size.d;
            return Long.hashCode(j) + iHashCode;
        }

        public final String toString() {
            return "DrawParams(density=" + this.a + ", layoutDirection=" + this.b + ", canvas=" + this.c + ", size=" + ((Object) Size.f(this.d)) + ')';
        }
    }

    public CanvasDrawScope() {
        Density density = DrawContextKt.a;
        EmptyCanvas emptyCanvas = new EmptyCanvas();
        long j = Size.b;
        DrawParams drawParams = new DrawParams();
        drawParams.a = density;
        drawParams.b = LayoutDirection.f;
        drawParams.c = emptyCanvas;
        drawParams.d = j;
        this.f = drawParams;
        this.g = new CanvasDrawScope$drawContext$1(this);
    }

    public static Paint b(CanvasDrawScope canvasDrawScope, long j, DrawStyle drawStyle, float f, ColorFilter colorFilter, int i) {
        Paint paintE = canvasDrawScope.e(drawStyle);
        if (f != 1.0f) {
            j = Color.b(Color.d(j) * f, j);
        }
        AndroidPaint androidPaint = (AndroidPaint) paintE;
        if (!Color.c(androidPaint.a(), j)) {
            androidPaint.f(j);
        }
        if (androidPaint.c != null) {
            androidPaint.d(null);
        }
        if (!Intrinsics.a(androidPaint.d, colorFilter)) {
            androidPaint.j(colorFilter);
        }
        if (androidPaint.b != i) {
            androidPaint.i(i);
        }
        if (androidPaint.a.isFilterBitmap()) {
            return paintE;
        }
        androidPaint.k(1);
        return paintE;
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* JADX INFO: renamed from: B0 */
    public final float getG() {
        return this.f.a.getG();
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void C1(ImageBitmap imageBitmap, long j, BlendModeColorFilter blendModeColorFilter) {
        this.f.c.g(imageBitmap, j, c(null, Fill.a, 1.0f, blendModeColorFilter, 3, 1));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: N0, reason: from getter */
    public final CanvasDrawScope$drawContext$1 getG() {
        return this.g;
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void O0(long j, float f, float f2, long j2, long j3, float f3, Stroke stroke) {
        this.f.c.h(Offset.d(j2), Offset.e(j2), Size.d(j3) + Offset.d(j2), Size.b(j3) + Offset.e(j2), f, f2, b(this, j, stroke, f3, null, 3));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void P0(Path path, long j, float f, DrawStyle drawStyle) {
        this.f.c.m(path, b(this, j, drawStyle, f, null, 3));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void R(long j, float f, long j2, DrawStyle drawStyle, int i) {
        this.f.c.s(f, j2, b(this, j, drawStyle, 1.0f, null, i));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void Y(long j, long j2, long j3, long j4, DrawStyle drawStyle) {
        this.f.c.u(Offset.d(j2), Offset.e(j2), Size.d(j3) + Offset.d(j2), Size.b(j3) + Offset.e(j2), CornerRadius.b(j4), CornerRadius.c(j4), b(this, j, drawStyle, 1.0f, null, 3));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void a0(long j, long j2, long j3, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i) {
        this.f.c.e(Offset.d(j2), Offset.e(j2), Size.d(j3) + Offset.d(j2), Size.b(j3) + Offset.e(j2), b(this, j, drawStyle, f, colorFilter, i));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void a1(Path path, Brush brush, float f, DrawStyle drawStyle, int i) {
        this.f.c.m(path, c(brush, drawStyle, f, null, i, 1));
    }

    public final Paint c(Brush brush, DrawStyle drawStyle, float f, ColorFilter colorFilter, int i, int i2) {
        Paint paintE = e(drawStyle);
        if (brush != null) {
            brush.a(f, t(), paintE);
        } else {
            AndroidPaint androidPaint = (AndroidPaint) paintE;
            if (androidPaint.c != null) {
                androidPaint.d(null);
            }
            long jA = androidPaint.a();
            long j = Color.b;
            if (!Color.c(jA, j)) {
                androidPaint.f(j);
            }
            if (androidPaint.b() != f) {
                androidPaint.q(f);
            }
        }
        AndroidPaint androidPaint2 = (AndroidPaint) paintE;
        if (!Intrinsics.a(androidPaint2.d, colorFilter)) {
            androidPaint2.j(colorFilter);
        }
        if (androidPaint2.b != i) {
            androidPaint2.i(i);
        }
        if (androidPaint2.a.isFilterBitmap() == i2) {
            return paintE;
        }
        androidPaint2.k(i2);
        return paintE;
    }

    public final Paint e(DrawStyle drawStyle) {
        if (Intrinsics.a(drawStyle, Fill.a)) {
            AndroidPaint androidPaint = this.h;
            if (androidPaint != null) {
                return androidPaint;
            }
            AndroidPaint androidPaintA = AndroidPaint_androidKt.a();
            androidPaintA.p(0);
            this.h = androidPaintA;
            return androidPaintA;
        }
        if (!(drawStyle instanceof Stroke)) {
            y5.d();
            return null;
        }
        AndroidPaint androidPaintA2 = this.i;
        if (androidPaintA2 == null) {
            androidPaintA2 = AndroidPaint_androidKt.a();
            androidPaintA2.p(1);
            this.i = androidPaintA2;
        }
        android.graphics.Paint paint = androidPaintA2.a;
        float strokeWidth = paint.getStrokeWidth();
        Stroke stroke = (Stroke) drawStyle;
        float f = stroke.a;
        if (strokeWidth != f) {
            androidPaintA2.o(f);
        }
        int iG = androidPaintA2.g();
        int i = stroke.c;
        if (iG != i) {
            androidPaintA2.l(i);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f2 = stroke.b;
        if (strokeMiter != f2) {
            androidPaintA2.n(f2);
        }
        int iH = androidPaintA2.h();
        int i2 = stroke.d;
        if (iH != i2) {
            androidPaintA2.m(i2);
        }
        return androidPaintA2;
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void g1(Brush brush, long j, long j2, float f, DrawStyle drawStyle, ColorFilter colorFilter) {
        this.f.c.e(Offset.d(j), Offset.e(j), Size.d(j2) + Offset.d(j), Size.b(j2) + Offset.e(j), c(brush, drawStyle, f, colorFilter, 3, 1));
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: getDensity */
    public final float getF() {
        return this.f.a.getF();
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final LayoutDirection getLayoutDirection() {
        return this.f.b;
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void k1(ImageBitmap imageBitmap, long j, long j2, long j3, long j4, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i, int i2) {
        this.f.c.f(imageBitmap, j, j2, j3, j4, c(null, drawStyle, f, colorFilter, i, i2));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void r1(Brush brush, long j, long j2, float f, float f2) {
        Canvas canvas = this.f.c;
        AndroidPaint androidPaintA = this.i;
        if (androidPaintA == null) {
            androidPaintA = AndroidPaint_androidKt.a();
            androidPaintA.p(1);
            this.i = androidPaintA;
        }
        android.graphics.Paint paint = androidPaintA.a;
        if (brush != null) {
            brush.a(f2, t(), androidPaintA);
        } else if (androidPaintA.b() != f2) {
            androidPaintA.q(f2);
        }
        if (!Intrinsics.a(androidPaintA.d, null)) {
            androidPaintA.j(null);
        }
        if (androidPaintA.b != 3) {
            androidPaintA.i(3);
        }
        if (paint.getStrokeWidth() != f) {
            androidPaintA.o(f);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            androidPaintA.n(4.0f);
        }
        if (androidPaintA.g() != 0) {
            androidPaintA.l(0);
        }
        if (androidPaintA.h() != 0) {
            androidPaintA.m(0);
        }
        if (!paint.isFilterBitmap()) {
            androidPaintA.k(1);
        }
        canvas.c(j, j2, androidPaintA);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void t1(long j, long j2, long j3, float f, int i, int i2) {
        Canvas canvas = this.f.c;
        AndroidPaint androidPaintA = this.i;
        if (androidPaintA == null) {
            androidPaintA = AndroidPaint_androidKt.a();
            androidPaintA.p(1);
            this.i = androidPaintA;
        }
        android.graphics.Paint paint = androidPaintA.a;
        if (!Color.c(androidPaintA.a(), j)) {
            androidPaintA.f(j);
        }
        if (androidPaintA.c != null) {
            androidPaintA.d(null);
        }
        if (!Intrinsics.a(androidPaintA.d, null)) {
            androidPaintA.j(null);
        }
        if (androidPaintA.b != i2) {
            androidPaintA.i(i2);
        }
        if (paint.getStrokeWidth() != f) {
            androidPaintA.o(f);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            androidPaintA.n(4.0f);
        }
        if (androidPaintA.g() != i) {
            androidPaintA.l(i);
        }
        if (androidPaintA.h() != 0) {
            androidPaintA.m(0);
        }
        if (!paint.isFilterBitmap()) {
            androidPaintA.k(1);
        }
        canvas.c(j2, j3, androidPaintA);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void x1(Brush brush, long j, long j2, long j3, float f, DrawStyle drawStyle) {
        this.f.c.u(Offset.d(j), Offset.e(j), Size.d(j2) + Offset.d(j), Size.b(j2) + Offset.e(j), CornerRadius.b(j3), CornerRadius.c(j3), c(brush, drawStyle, f, null, 3, 1));
    }
}
