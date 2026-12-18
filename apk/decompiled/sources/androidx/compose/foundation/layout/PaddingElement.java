package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.unit.Dp;
import defpackage.e3;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/PaddingElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/layout/PaddingNode;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class PaddingElement extends ModifierNodeElement<PaddingNode> {
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final Function1 j;

    public PaddingElement(float f, float f2, float f3, float f4, Function1 function1) {
        this.f = f;
        this.g = f2;
        this.h = f3;
        this.i = f4;
        this.j = function1;
        if ((f >= 0.0f || Dp.a(f, Float.NaN)) && ((f2 >= 0.0f || Dp.a(f2, Float.NaN)) && ((f3 >= 0.0f || Dp.a(f3, Float.NaN)) && (f4 >= 0.0f || Dp.a(f4, Float.NaN))))) {
            return;
        }
        j.x("Padding must be non-negative");
        throw null;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node a() {
        PaddingNode paddingNode = new PaddingNode();
        paddingNode.s = this.f;
        paddingNode.t = this.g;
        paddingNode.u = this.h;
        paddingNode.v = this.i;
        paddingNode.w = true;
        return paddingNode;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void d(Modifier.Node node) {
        PaddingNode paddingNode = (PaddingNode) node;
        paddingNode.s = this.f;
        paddingNode.t = this.g;
        paddingNode.u = this.h;
        paddingNode.v = this.i;
        paddingNode.w = true;
    }

    public final boolean equals(Object obj) {
        PaddingElement paddingElement = obj instanceof PaddingElement ? (PaddingElement) obj : null;
        return paddingElement != null && Dp.a(this.f, paddingElement.f) && Dp.a(this.g, paddingElement.g) && Dp.a(this.h, paddingElement.h) && Dp.a(this.i, paddingElement.i);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final int hashCode() {
        return Boolean.hashCode(true) + e3.b(this.i, e3.b(this.h, e3.b(this.g, Float.hashCode(this.f) * 31, 31), 31), 31);
    }
}
