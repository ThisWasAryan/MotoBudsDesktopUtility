package androidx.compose.ui.draw;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidPaint;
import androidx.compose.ui.graphics.AndroidPaint_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.ScaleFactor;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.LookaheadCapablePlaceable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/draw/PainterNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/DrawModifierNode;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class PainterNode extends Modifier.Node implements LayoutModifierNode, DrawModifierNode {
    public Painter s;
    public boolean t;
    public Alignment u;
    public ContentScale v;
    public float w;
    public ColorFilter x;

    public static boolean O1(long j) {
        if (Size.a(j, Size.c)) {
            return false;
        }
        float fB = Size.b(j);
        return (Float.isInfinite(fB) || Float.isNaN(fB)) ? false : true;
    }

    public static boolean P1(long j) {
        if (Size.a(j, Size.c)) {
            return false;
        }
        float fD = Size.d(j);
        return (Float.isInfinite(fD) || Float.isNaN(fD)) ? false : true;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final boolean D1() {
        return false;
    }

    public final boolean N1() {
        return this.t && this.s.c() != Size.c;
    }

    public final long Q1(long j) {
        boolean z = false;
        boolean z2 = Constraints.e(j) && Constraints.d(j);
        if (Constraints.g(j) && Constraints.f(j)) {
            z = true;
        }
        if ((!N1() && z2) || z) {
            return Constraints.b(j, Constraints.i(j), 0, Constraints.h(j), 0, 10);
        }
        long jC = this.s.c();
        long jA = SizeKt.a(ConstraintsKt.f(j, P1(jC) ? MathKt.b(Size.d(jC)) : Constraints.k(j)), ConstraintsKt.e(j, O1(jC) ? MathKt.b(Size.b(jC)) : Constraints.j(j)));
        if (N1()) {
            long jA2 = SizeKt.a(!P1(this.s.c()) ? Size.d(jA) : Size.d(this.s.c()), !O1(this.s.c()) ? Size.b(jA) : Size.b(this.s.c()));
            if (Size.d(jA) == 0.0f || Size.b(jA) == 0.0f) {
                jA = Size.b;
            } else {
                long jA3 = this.v.a(jA2, jA);
                float fD = Size.d(jA2);
                long j2 = ScaleFactor.a;
                if (jA3 == j2) {
                    j.m("ScaleFactor is unspecified");
                    return 0L;
                }
                float fIntBitsToFloat = Float.intBitsToFloat((int) (jA3 >> 32)) * fD;
                float fB = Size.b(jA2);
                if (jA3 == j2) {
                    j.m("ScaleFactor is unspecified");
                    return 0L;
                }
                jA = SizeKt.a(fIntBitsToFloat, Float.intBitsToFloat((int) (jA3 & 4294967295L)) * fB);
            }
        }
        return Constraints.b(j, ConstraintsKt.f(j, MathKt.b(Size.d(jA))), 0, ConstraintsKt.e(j, MathKt.b(Size.b(jA))), 0, 10);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int b(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (!N1()) {
            return intrinsicMeasurable.s(i);
        }
        long jQ1 = Q1(ConstraintsKt.b(0, i, 7));
        return Math.max(Constraints.k(jQ1), intrinsicMeasurable.s(i));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int e(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (!N1()) {
            return intrinsicMeasurable.N(i);
        }
        long jQ1 = Q1(ConstraintsKt.b(i, 0, 13));
        return Math.max(Constraints.j(jQ1), intrinsicMeasurable.N(i));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int i(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (!N1()) {
            return intrinsicMeasurable.u(i);
        }
        long jQ1 = Q1(ConstraintsKt.b(0, i, 7));
        return Math.max(Constraints.k(jQ1), intrinsicMeasurable.u(i));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int j(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (!N1()) {
            return intrinsicMeasurable.c(i);
        }
        long jQ1 = Q1(ConstraintsKt.b(i, 0, 13));
        return Math.max(Constraints.j(jQ1), intrinsicMeasurable.c(i));
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void r(LayoutNodeDrawScope layoutNodeDrawScope) {
        long jA;
        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.f;
        long jC = this.s.c();
        long jA2 = SizeKt.a(P1(jC) ? Size.d(jC) : Size.d(canvasDrawScope.t()), O1(jC) ? Size.b(jC) : Size.b(canvasDrawScope.t()));
        if (Size.d(canvasDrawScope.t()) == 0.0f || Size.b(canvasDrawScope.t()) == 0.0f) {
            jA = Size.b;
        } else {
            long jA3 = this.v.a(jA2, canvasDrawScope.t());
            float fD = Size.d(jA2);
            long j = ScaleFactor.a;
            if (jA3 == j) {
                j.m("ScaleFactor is unspecified");
                return;
            }
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jA3 >> 32)) * fD;
            float fB = Size.b(jA2);
            if (jA3 == j) {
                j.m("ScaleFactor is unspecified");
                return;
            }
            jA = SizeKt.a(fIntBitsToFloat, Float.intBitsToFloat((int) (jA3 & 4294967295L)) * fB);
        }
        long jA4 = this.u.a(IntSizeKt.a(MathKt.b(Size.d(jA)), MathKt.b(Size.b(jA))), IntSizeKt.a(MathKt.b(Size.d(canvasDrawScope.t())), MathKt.b(Size.b(canvasDrawScope.t()))), layoutNodeDrawScope.getLayoutDirection());
        int i = IntOffset.c;
        float f = (int) (jA4 >> 32);
        float f2 = (int) (4294967295L & jA4);
        canvasDrawScope.g.a.e(f, f2);
        Painter painter = this.s;
        float f3 = this.w;
        ColorFilter colorFilter = this.x;
        if (painter.d != f3) {
            if (!painter.a(f3)) {
                AndroidPaint androidPaintA = painter.a;
                if (f3 == 1.0f) {
                    if (androidPaintA != null) {
                        androidPaintA.q(f3);
                    }
                    painter.b = false;
                } else {
                    if (androidPaintA == null) {
                        androidPaintA = AndroidPaint_androidKt.a();
                        painter.a = androidPaintA;
                    }
                    androidPaintA.q(f3);
                    painter.b = true;
                }
            }
            painter.d = f3;
        }
        if (!Intrinsics.a(painter.c, colorFilter)) {
            if (!painter.b(colorFilter)) {
                AndroidPaint androidPaintA2 = painter.a;
                if (colorFilter == null) {
                    if (androidPaintA2 != null) {
                        androidPaintA2.j(null);
                    }
                    painter.b = false;
                } else {
                    if (androidPaintA2 == null) {
                        androidPaintA2 = AndroidPaint_androidKt.a();
                        painter.a = androidPaintA2;
                    }
                    androidPaintA2.j(colorFilter);
                    painter.b = true;
                }
            }
            painter.c = colorFilter;
        }
        LayoutDirection layoutDirection = layoutNodeDrawScope.getLayoutDirection();
        if (painter.e != layoutDirection) {
            painter.e = layoutDirection;
        }
        float fD2 = Size.d(canvasDrawScope.t()) - Size.d(jA);
        float fB2 = Size.b(canvasDrawScope.t()) - Size.b(jA);
        canvasDrawScope.g.a.b(0.0f, 0.0f, fD2, fB2);
        if (f3 > 0.0f && Size.d(jA) > 0.0f && Size.b(jA) > 0.0f) {
            if (painter.b) {
                Rect rectA = RectKt.a(Offset.b, SizeKt.a(Size.d(jA), Size.b(jA)));
                Canvas canvasA = canvasDrawScope.g.a();
                AndroidPaint androidPaintA3 = painter.a;
                if (androidPaintA3 == null) {
                    androidPaintA3 = AndroidPaint_androidKt.a();
                    painter.a = androidPaintA3;
                }
                try {
                    canvasA.b(rectA, androidPaintA3);
                    painter.d(layoutNodeDrawScope);
                    canvasA.r();
                } catch (Throwable th) {
                    canvasA.r();
                    throw th;
                }
            } else {
                painter.d(layoutNodeDrawScope);
            }
        }
        canvasDrawScope.g.a.b(-0.0f, -0.0f, -fD2, -fB2);
        canvasDrawScope.g.a.e(-f, -f2);
        layoutNodeDrawScope.v1();
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.s + ", sizeToIntrinsics=" + this.t + ", alignment=" + this.u + ", alpha=" + this.w + ", colorFilter=" + this.x + ')';
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult v(MeasureScope measureScope, Measurable measurable, long j) {
        final Placeable placeableV = measurable.v(Q1(j));
        return measureScope.V(placeableV.f, placeableV.g, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.draw.PainterNode$measure$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                Placeable.PlacementScope.g((Placeable.PlacementScope) obj, placeableV, 0, 0);
                return Unit.a;
            }
        });
    }
}
