package androidx.compose.foundation;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/BackgroundNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class BackgroundNode extends Modifier.Node implements DrawModifierNode {
    public long s;
    public Shape t;
    public Size u;
    public LayoutDirection v;
    public Outline w;
    public Shape x;

    /* JADX WARN: Code duplicated, block: B:22:0x006c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:25:0x009b  */
    /* JADX WARN: Code duplicated, block: B:27:0x009f  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:31:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e8  */
    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void r(LayoutNodeDrawScope layoutNodeDrawScope) {
        Outline outlineA;
        Outline outline;
        long j;
        boolean z;
        Fill fill;
        long j2;
        AndroidPath androidPath;
        Outline.Rounded rounded;
        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.f;
        if (this.t != RectangleShapeKt.a) {
            long jT = canvasDrawScope.t();
            Size size = this.u;
            if (size == null) {
                int i = Size.d;
            } else {
                if (jT == size.a && layoutNodeDrawScope.getLayoutDirection() == this.v && Intrinsics.a(this.x, this.t)) {
                    outlineA = this.w;
                    outlineA.getClass();
                }
                outline = outlineA;
                if (!Color.c(this.s, Color.g)) {
                    j = this.s;
                    z = outline instanceof Outline.Rectangle;
                    fill = Fill.a;
                    if (z) {
                        Rect rect = ((Outline.Rectangle) outline).a;
                        layoutNodeDrawScope.a0(j, OffsetKt.a(rect.a, rect.b), SizeKt.a(rect.g(), rect.d()), 1.0f, fill, null, 3);
                    } else {
                        if (outline instanceof Outline.Rounded) {
                            rounded = (Outline.Rounded) outline;
                            j2 = j;
                            androidPath = rounded.b;
                            if (androidPath != null) {
                                RoundRect roundRect = rounded.a;
                                float fB = CornerRadius.b(roundRect.h);
                                layoutNodeDrawScope.Y(j2, OffsetKt.a(roundRect.a, roundRect.b), SizeKt.a(roundRect.b(), roundRect.a()), CornerRadiusKt.a(fB, fB), fill);
                            }
                        } else if (outline instanceof Outline.Generic) {
                            y5.d();
                            return;
                        } else {
                            j2 = j;
                            androidPath = ((Outline.Generic) outline).a;
                        }
                        layoutNodeDrawScope.P0(androidPath, j2, 1.0f, fill);
                    }
                }
                this.w = outline;
                this.u = new Size(canvasDrawScope.t());
                this.v = layoutNodeDrawScope.getLayoutDirection();
                this.x = this.t;
            }
            outlineA = this.t.a(canvasDrawScope.t(), layoutNodeDrawScope.getLayoutDirection(), layoutNodeDrawScope);
            outline = outlineA;
            if (!Color.c(this.s, Color.g)) {
                j = this.s;
                z = outline instanceof Outline.Rectangle;
                fill = Fill.a;
                if (z) {
                    Rect rect2 = ((Outline.Rectangle) outline).a;
                    layoutNodeDrawScope.a0(j, OffsetKt.a(rect2.a, rect2.b), SizeKt.a(rect2.g(), rect2.d()), 1.0f, fill, null, 3);
                } else {
                    if (outline instanceof Outline.Rounded) {
                        rounded = (Outline.Rounded) outline;
                        j2 = j;
                        androidPath = rounded.b;
                        if (androidPath != null) {
                            RoundRect roundRect2 = rounded.a;
                            float fB2 = CornerRadius.b(roundRect2.h);
                            layoutNodeDrawScope.Y(j2, OffsetKt.a(roundRect2.a, roundRect2.b), SizeKt.a(roundRect2.b(), roundRect2.a()), CornerRadiusKt.a(fB2, fB2), fill);
                        }
                    } else if (outline instanceof Outline.Generic) {
                        y5.d();
                        return;
                    } else {
                        j2 = j;
                        androidPath = ((Outline.Generic) outline).a;
                    }
                    layoutNodeDrawScope.P0(androidPath, j2, 1.0f, fill);
                }
            }
            this.w = outline;
            this.u = new Size(canvasDrawScope.t());
            this.v = layoutNodeDrawScope.getLayoutDirection();
            this.x = this.t;
        } else if (!Color.c(this.s, Color.g)) {
            DrawScope.H(layoutNodeDrawScope, this.s, 0L, 0L, 0.0f, null, 126);
        }
        layoutNodeDrawScope.v1();
    }
}
