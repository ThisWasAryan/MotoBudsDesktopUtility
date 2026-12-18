package androidx.compose.ui.node;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/node/LayoutNodeDrawScope;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LayoutNodeDrawScope implements DrawScope, ContentDrawScope {
    public final CanvasDrawScope f = new CanvasDrawScope();
    public DrawModifierNode g;

    @Override // androidx.compose.ui.unit.FontScaling
    /* JADX INFO: renamed from: B0 */
    public final float getG() {
        return this.f.getG();
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void C1(ImageBitmap imageBitmap, long j, BlendModeColorFilter blendModeColorFilter) {
        this.f.C1(imageBitmap, j, blendModeColorFilter);
    }

    @Override // androidx.compose.ui.unit.Density
    public final float G0(float f) {
        return this.f.getF() * f;
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: N0 */
    public final CanvasDrawScope$drawContext$1 getG() {
        return this.f.g;
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void O0(long j, float f, float f2, long j2, long j3, float f3, Stroke stroke) {
        this.f.O0(j, f, f2, j2, j3, f3, stroke);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void P0(Path path, long j, float f, DrawStyle drawStyle) {
        this.f.P0(path, j, f, drawStyle);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void R(long j, float f, long j2, DrawStyle drawStyle, int i) {
        this.f.R(j, f, j2, drawStyle, i);
    }

    @Override // androidx.compose.ui.unit.Density
    public final int U0(long j) {
        return this.f.U0(j);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void Y(long j, long j2, long j3, long j4, DrawStyle drawStyle) {
        this.f.Y(j, j2, j3, j4, drawStyle);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void a0(long j, long j2, long j3, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i) {
        this.f.a0(j, j2, j3, f, drawStyle, colorFilter, i);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void a1(Path path, Brush brush, float f, DrawStyle drawStyle, int i) {
        this.f.a1(path, brush, f, drawStyle, i);
    }

    public final void b(Canvas canvas, long j, NodeCoordinator nodeCoordinator, DrawModifierNode drawModifierNode) {
        DrawModifierNode drawModifierNode2 = this.g;
        this.g = drawModifierNode;
        LayoutDirection layoutDirection = nodeCoordinator.n.z;
        CanvasDrawScope canvasDrawScope = this.f;
        CanvasDrawScope.DrawParams drawParams = canvasDrawScope.f;
        Density density = drawParams.a;
        LayoutDirection layoutDirection2 = drawParams.b;
        Canvas canvas2 = drawParams.c;
        long j2 = drawParams.d;
        drawParams.a = nodeCoordinator;
        drawParams.b = layoutDirection;
        drawParams.c = canvas;
        drawParams.d = j;
        canvas.i();
        drawModifierNode.r(this);
        canvas.r();
        CanvasDrawScope.DrawParams drawParams2 = canvasDrawScope.f;
        drawParams2.a = density;
        drawParams2.b = layoutDirection2;
        drawParams2.c = canvas2;
        drawParams2.d = j2;
        this.g = drawModifierNode2;
    }

    @Override // androidx.compose.ui.unit.Density
    public final int b1(float f) {
        return this.f.b1(f);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public final long d(float f) {
        return this.f.d(f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final long f(long j) {
        return this.f.f(j);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void g1(Brush brush, long j, long j2, float f, DrawStyle drawStyle, ColorFilter colorFilter) {
        this.f.g1(brush, j, j2, f, drawStyle, colorFilter);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: getDensity */
    public final float getF() {
        return this.f.getF();
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final LayoutDirection getLayoutDirection() {
        return this.f.f.b;
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public final float h(long j) {
        return this.f.h(j);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final long h1() {
        return this.f.h1();
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void k1(ImageBitmap imageBitmap, long j, long j2, long j3, long j4, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i, int i2) {
        this.f.k1(imageBitmap, j, j2, j3, j4, f, drawStyle, colorFilter, i, i2);
    }

    @Override // androidx.compose.ui.unit.Density
    public final long l(float f) {
        return this.f.l(f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final float n(int i) {
        return this.f.n(i);
    }

    @Override // androidx.compose.ui.unit.Density
    public final float o(float f) {
        return f / this.f.getF();
    }

    @Override // androidx.compose.ui.unit.Density
    public final float p1(long j) {
        return this.f.p1(j);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void r1(Brush brush, long j, long j2, float f, float f2) {
        this.f.r1(brush, j, j2, f, f2);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final long t() {
        return this.f.t();
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void t1(long j, long j2, long j3, float f, int i, int i2) {
        this.f.t1(j, j2, j3, f, i, i2);
    }

    @Override // androidx.compose.ui.graphics.drawscope.ContentDrawScope
    public final void v1() {
        Canvas canvasA = this.f.g.a();
        DrawModifierNode drawModifierNode = this.g;
        drawModifierNode.getClass();
        Modifier.Node nodeB = drawModifierNode.getF().k;
        if (nodeB != null && (nodeB.i & 4) != 0) {
            while (true) {
                if (nodeB != null) {
                    int i = nodeB.h;
                    if ((i & 2) == 0) {
                        if ((i & 4) != 0) {
                            break;
                        } else {
                            nodeB = nodeB.k;
                        }
                    }
                }
                nodeB = null;
                break;
            }
        } else {
            nodeB = null;
            break;
        }
        if (nodeB == null) {
            NodeCoordinator nodeCoordinatorD = DelegatableNodeKt.d(drawModifierNode, 4);
            if (nodeCoordinatorD.Q0() == drawModifierNode.getF()) {
                nodeCoordinatorD = nodeCoordinatorD.o;
                nodeCoordinatorD.getClass();
            }
            nodeCoordinatorD.A1(canvasA);
            return;
        }
        MutableVector mutableVector = null;
        while (nodeB != null) {
            if (nodeB instanceof DrawModifierNode) {
                DrawModifierNode drawModifierNode2 = (DrawModifierNode) nodeB;
                NodeCoordinator nodeCoordinatorD2 = DelegatableNodeKt.d(drawModifierNode2, 4);
                long jC = IntSizeKt.c(nodeCoordinatorD2.h);
                LayoutNode layoutNode = nodeCoordinatorD2.n;
                layoutNode.getClass();
                LayoutNodeKt.a(layoutNode).getSharedDrawScope().b(canvasA, jC, nodeCoordinatorD2, drawModifierNode2);
            } else if ((nodeB.h & 4) != 0 && (nodeB instanceof DelegatingNode)) {
                int i2 = 0;
                for (Modifier.Node node = ((DelegatingNode) nodeB).t; node != null; node = node.k) {
                    if ((node.h & 4) != 0) {
                        i2++;
                        if (i2 == 1) {
                            nodeB = node;
                        } else {
                            if (mutableVector == null) {
                                mutableVector = new MutableVector(new Modifier.Node[16]);
                            }
                            if (nodeB != null) {
                                mutableVector.c(nodeB);
                                nodeB = null;
                            }
                            mutableVector.c(node);
                        }
                    }
                }
                if (i2 == 1) {
                }
            }
            nodeB = DelegatableNodeKt.b(mutableVector);
        }
    }

    @Override // androidx.compose.ui.unit.Density
    public final long w(long j) {
        return this.f.w(j);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final void x1(Brush brush, long j, long j2, long j3, float f, DrawStyle drawStyle) {
        this.f.x1(brush, j, j2, j3, f, drawStyle);
    }
}
