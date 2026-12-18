package androidx.compose.foundation;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.CacheDrawModifierNode;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/BorderModifierNodeElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/BorderModifierNode;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final /* data */ class BorderModifierNodeElement extends ModifierNodeElement<BorderModifierNode> {
    public final float f;
    public final SolidColor g;
    public final Shape h;

    public BorderModifierNodeElement(float f, SolidColor solidColor, Shape shape) {
        this.f = f;
        this.g = solidColor;
        this.h = shape;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node a() {
        return new BorderModifierNode(this.f, this.g, this.h);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void d(Modifier.Node node) {
        BorderModifierNode borderModifierNode = (BorderModifierNode) node;
        float f = borderModifierNode.v;
        CacheDrawModifierNode cacheDrawModifierNode = borderModifierNode.y;
        float f2 = this.f;
        if (!Dp.a(f, f2)) {
            borderModifierNode.v = f2;
            cacheDrawModifierNode.N();
        }
        SolidColor solidColor = borderModifierNode.w;
        SolidColor solidColor2 = this.g;
        if (!Intrinsics.a(solidColor, solidColor2)) {
            borderModifierNode.w = solidColor2;
            cacheDrawModifierNode.N();
        }
        Shape shape = borderModifierNode.x;
        Shape shape2 = this.h;
        if (Intrinsics.a(shape, shape2)) {
            return;
        }
        borderModifierNode.x = shape2;
        cacheDrawModifierNode.N();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BorderModifierNodeElement)) {
            return false;
        }
        BorderModifierNodeElement borderModifierNodeElement = (BorderModifierNodeElement) obj;
        return Dp.a(this.f, borderModifierNodeElement.f) && this.g.equals(borderModifierNodeElement.g) && Intrinsics.a(this.h, borderModifierNodeElement.h);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final int hashCode() {
        return this.h.hashCode() + ((this.g.hashCode() + (Float.hashCode(this.f) * 31)) * 31);
    }

    public final String toString() {
        return "BorderModifierNodeElement(width=" + ((Object) Dp.b(this.f)) + ", brush=" + this.g + ", shape=" + this.h + ')';
    }
}
