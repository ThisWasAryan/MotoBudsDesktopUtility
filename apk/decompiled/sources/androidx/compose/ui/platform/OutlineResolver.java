package androidx.compose.ui.platform;

import android.graphics.Outline;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/platform/OutlineResolver;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class OutlineResolver {
    public Density a;
    public final Outline b;
    public long c;
    public Shape d;
    public AndroidPath e;
    public AndroidPath f;
    public boolean g;
    public boolean h;
    public Path i;
    public RoundRect j;
    public float k;
    public long l;
    public long m;
    public boolean n;
    public LayoutDirection o;
    public androidx.compose.ui.graphics.Outline p;

    public OutlineResolver(Density density) {
        this.a = density;
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.b = outline;
        long j = Size.b;
        this.c = j;
        this.d = RectangleShapeKt.a;
        this.l = Offset.b;
        this.m = j;
        this.o = LayoutDirection.f;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b1  */
    public final void a(Canvas canvas) {
        e();
        AndroidPath androidPath = this.f;
        if (androidPath != null) {
            canvas.k(androidPath);
            return;
        }
        float f = this.k;
        if (f <= 0.0f) {
            canvas.o(Offset.d(this.l), Offset.e(this.l), Size.d(this.m) + Offset.d(this.l), Offset.e(this.l) + Size.b(this.m), 1);
            return;
        }
        Path pathA = this.i;
        RoundRect roundRect = this.j;
        if (pathA != null) {
            long j = this.l;
            long j2 = this.m;
            if (roundRect != null && RoundRectKt.a(roundRect) && roundRect.a == Offset.d(j) && roundRect.b == Offset.e(j)) {
                if (roundRect.c == Size.d(j2) + Offset.d(j)) {
                    if (roundRect.d != Size.b(j2) + Offset.e(j) || CornerRadius.b(roundRect.e) != f) {
                        float fD = Offset.d(this.l);
                        float fE = Offset.e(this.l);
                        float fD2 = Size.d(this.m) + Offset.d(this.l);
                        float fB = Size.b(this.m) + Offset.e(this.l);
                        float f2 = this.k;
                        long jA = CornerRadiusKt.a(f2, f2);
                        long jA2 = CornerRadiusKt.a(CornerRadius.b(jA), CornerRadius.c(jA));
                        RoundRect roundRect2 = new RoundRect(fD, fE, fD2, fB, jA2, jA2, jA2, jA2);
                        if (pathA == null) {
                            pathA = AndroidPath_androidKt.a();
                        } else {
                            pathA.reset();
                        }
                        pathA.k(roundRect2);
                        this.j = roundRect2;
                        this.i = pathA;
                    }
                } else {
                    float fD3 = Offset.d(this.l);
                    float fE2 = Offset.e(this.l);
                    float fD4 = Size.d(this.m) + Offset.d(this.l);
                    float fB2 = Size.b(this.m) + Offset.e(this.l);
                    float f3 = this.k;
                    long jA3 = CornerRadiusKt.a(f3, f3);
                    long jA4 = CornerRadiusKt.a(CornerRadius.b(jA3), CornerRadius.c(jA3));
                    RoundRect roundRect3 = new RoundRect(fD3, fE2, fD4, fB2, jA4, jA4, jA4, jA4);
                    if (pathA == null) {
                        pathA = AndroidPath_androidKt.a();
                    } else {
                        pathA.reset();
                    }
                    pathA.k(roundRect3);
                    this.j = roundRect3;
                    this.i = pathA;
                }
            } else {
                float fD5 = Offset.d(this.l);
                float fE3 = Offset.e(this.l);
                float fD6 = Size.d(this.m) + Offset.d(this.l);
                float fB3 = Size.b(this.m) + Offset.e(this.l);
                float f4 = this.k;
                long jA5 = CornerRadiusKt.a(f4, f4);
                long jA6 = CornerRadiusKt.a(CornerRadius.b(jA5), CornerRadius.c(jA5));
                RoundRect roundRect4 = new RoundRect(fD5, fE3, fD6, fB3, jA6, jA6, jA6, jA6);
                if (pathA == null) {
                    pathA = AndroidPath_androidKt.a();
                } else {
                    pathA.reset();
                }
                pathA.k(roundRect4);
                this.j = roundRect4;
                this.i = pathA;
            }
        } else {
            float fD7 = Offset.d(this.l);
            float fE4 = Offset.e(this.l);
            float fD8 = Size.d(this.m) + Offset.d(this.l);
            float fB4 = Size.b(this.m) + Offset.e(this.l);
            float f5 = this.k;
            long jA7 = CornerRadiusKt.a(f5, f5);
            long jA8 = CornerRadiusKt.a(CornerRadius.b(jA7), CornerRadius.c(jA7));
            RoundRect roundRect5 = new RoundRect(fD7, fE4, fD8, fB4, jA8, jA8, jA8, jA8);
            if (pathA == null) {
                pathA = AndroidPath_androidKt.a();
            } else {
                pathA.reset();
            }
            pathA.k(roundRect5);
            this.j = roundRect5;
            this.i = pathA;
        }
        canvas.k(pathA);
    }

    public final Outline b() {
        e();
        if (this.n) {
            return this.b;
        }
        return null;
    }

    public final boolean c(long j) {
        androidx.compose.ui.graphics.Outline outline;
        if (!this.n || (outline = this.p) == null) {
            return true;
        }
        float fD = Offset.d(j);
        float fE = Offset.e(j);
        if (outline instanceof androidx.compose.ui.graphics.Outline.Rectangle) {
            Rect rect = ((androidx.compose.ui.graphics.Outline.Rectangle) outline).a;
            if (rect.a <= fD && fD < rect.c && rect.b <= fE && fE < rect.d) {
                return true;
            }
        } else {
            if (!(outline instanceof androidx.compose.ui.graphics.Outline.Rounded)) {
                if (outline instanceof androidx.compose.ui.graphics.Outline.Generic) {
                    return ShapeContainingUtilKt.a(((androidx.compose.ui.graphics.Outline.Generic) outline).a, fD, fE);
                }
                y5.d();
                return false;
            }
            RoundRect roundRect = ((androidx.compose.ui.graphics.Outline.Rounded) outline).a;
            float f = roundRect.a;
            long j2 = roundRect.f;
            long j3 = roundRect.h;
            long j4 = roundRect.g;
            float f2 = roundRect.d;
            float f3 = roundRect.b;
            float f4 = roundRect.c;
            long j5 = roundRect.e;
            if (fD >= f && fD < f4 && fE >= f3 && fE < f2) {
                if (CornerRadius.b(j2) + CornerRadius.b(j5) <= roundRect.b()) {
                    if (CornerRadius.b(j4) + CornerRadius.b(j3) <= roundRect.b()) {
                        if (CornerRadius.c(j3) + CornerRadius.c(j5) <= roundRect.a()) {
                            if (CornerRadius.c(j4) + CornerRadius.c(j2) <= roundRect.a()) {
                                float fB = CornerRadius.b(j5) + f;
                                float fC = CornerRadius.c(j5) + f3;
                                float fB2 = f4 - CornerRadius.b(j2);
                                float fC2 = CornerRadius.c(j2) + f3;
                                float fB3 = f4 - CornerRadius.b(j4);
                                float fC3 = f2 - CornerRadius.c(j4);
                                float fC4 = f2 - CornerRadius.c(j3);
                                float fB4 = CornerRadius.b(j3) + f;
                                if (fD < fB && fE < fC) {
                                    return ShapeContainingUtilKt.b(fD, fE, roundRect.e, fB, fC);
                                }
                                if (fD < fB4 && fE > fC4) {
                                    return ShapeContainingUtilKt.b(fD, fE, roundRect.h, fB4, fC4);
                                }
                                if (fD > fB2 && fE < fC2) {
                                    return ShapeContainingUtilKt.b(fD, fE, roundRect.f, fB2, fC2);
                                }
                                if (fD <= fB3 || fE <= fC3) {
                                    return true;
                                }
                                return ShapeContainingUtilKt.b(fD, fE, roundRect.g, fB3, fC3);
                            }
                        }
                    }
                }
                AndroidPath androidPathA = AndroidPath_androidKt.a();
                androidPathA.k(roundRect);
                return ShapeContainingUtilKt.a(androidPathA, fD, fE);
            }
        }
        return false;
    }

    public final boolean d(Shape shape, float f, boolean z, float f2, LayoutDirection layoutDirection, Density density) {
        this.b.setAlpha(f);
        boolean zA = Intrinsics.a(this.d, shape);
        boolean z2 = !zA;
        if (!zA) {
            this.d = shape;
            this.g = true;
        }
        boolean z3 = z || f2 > 0.0f;
        if (this.n != z3) {
            this.n = z3;
            this.g = true;
        }
        if (this.o != layoutDirection) {
            this.o = layoutDirection;
            this.g = true;
        }
        if (!Intrinsics.a(this.a, density)) {
            this.a = density;
            this.g = true;
        }
        return z2;
    }

    public final void e() {
        if (this.g) {
            this.l = Offset.b;
            long j = this.c;
            this.m = j;
            this.k = 0.0f;
            this.f = null;
            this.g = false;
            this.h = false;
            boolean z = this.n;
            Outline outline = this.b;
            if (!z || Size.d(j) <= 0.0f || Size.b(this.c) <= 0.0f) {
                outline.setEmpty();
                return;
            }
            androidx.compose.ui.graphics.Outline outlineA = this.d.a(this.c, this.o, this.a);
            this.p = outlineA;
            if (outlineA instanceof androidx.compose.ui.graphics.Outline.Rectangle) {
                Rect rect = ((androidx.compose.ui.graphics.Outline.Rectangle) outlineA).a;
                float f = rect.a;
                float f2 = rect.b;
                this.l = OffsetKt.a(f, f2);
                this.m = SizeKt.a(rect.g(), rect.d());
                outline.setRect(MathKt.b(f), MathKt.b(f2), MathKt.b(rect.c), MathKt.b(rect.d));
                return;
            }
            if (!(outlineA instanceof androidx.compose.ui.graphics.Outline.Rounded)) {
                if (outlineA instanceof androidx.compose.ui.graphics.Outline.Generic) {
                    f(((androidx.compose.ui.graphics.Outline.Generic) outlineA).a);
                    return;
                }
                return;
            }
            RoundRect roundRect = ((androidx.compose.ui.graphics.Outline.Rounded) outlineA).a;
            float fB = CornerRadius.b(roundRect.e);
            float f3 = roundRect.a;
            float f4 = roundRect.b;
            this.l = OffsetKt.a(f3, f4);
            this.m = SizeKt.a(roundRect.b(), roundRect.a());
            if (RoundRectKt.a(roundRect)) {
                this.b.setRoundRect(MathKt.b(f3), MathKt.b(f4), MathKt.b(roundRect.c), MathKt.b(roundRect.d), fB);
                this.k = fB;
                return;
            }
            AndroidPath androidPathA = this.e;
            if (androidPathA == null) {
                androidPathA = AndroidPath_androidKt.a();
                this.e = androidPathA;
            }
            androidPathA.reset();
            androidPathA.k(roundRect);
            f(androidPathA);
        }
    }

    public final void f(Path path) {
        if (!(path instanceof AndroidPath)) {
            y5.s("Unable to obtain android.graphics.Path");
            return;
        }
        AndroidPath androidPath = (AndroidPath) path;
        android.graphics.Path path2 = androidPath.a;
        Outline outline = this.b;
        outline.setConvexPath(path2);
        this.h = !outline.canClip();
        this.f = androidPath;
    }
}
