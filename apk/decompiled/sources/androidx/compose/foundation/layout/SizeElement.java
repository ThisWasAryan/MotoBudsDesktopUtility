package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.unit.Dp;
import defpackage.e3;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/SizeElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/layout/SizeNode;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class SizeElement extends ModifierNodeElement<SizeNode> {
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final boolean j;
    public final Function1 k;

    public /* synthetic */ SizeElement(float f, float f2, float f3, float f4, boolean z, Function1 function1, int i) {
        this((i & 1) != 0 ? Float.NaN : f, (i & 2) != 0 ? Float.NaN : f2, (i & 4) != 0 ? Float.NaN : f3, (i & 8) != 0 ? Float.NaN : f4, z, function1);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node a() {
        SizeNode sizeNode = new SizeNode();
        sizeNode.s = this.f;
        sizeNode.t = this.g;
        sizeNode.u = this.h;
        sizeNode.v = this.i;
        sizeNode.w = this.j;
        return sizeNode;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void d(Modifier.Node node) {
        SizeNode sizeNode = (SizeNode) node;
        sizeNode.s = this.f;
        sizeNode.t = this.g;
        sizeNode.u = this.h;
        sizeNode.v = this.i;
        sizeNode.w = this.j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizeElement)) {
            return false;
        }
        SizeElement sizeElement = (SizeElement) obj;
        return Dp.a(this.f, sizeElement.f) && Dp.a(this.g, sizeElement.g) && Dp.a(this.h, sizeElement.h) && Dp.a(this.i, sizeElement.i) && this.j == sizeElement.j;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final int hashCode() {
        return Boolean.hashCode(this.j) + e3.b(this.i, e3.b(this.h, e3.b(this.g, Float.hashCode(this.f) * 31, 31), 31), 31);
    }

    public SizeElement(float f, float f2, float f3, float f4, boolean z, Function1 function1) {
        this.f = f;
        this.g = f2;
        this.h = f3;
        this.i = f4;
        this.j = z;
        this.k = function1;
    }
}
