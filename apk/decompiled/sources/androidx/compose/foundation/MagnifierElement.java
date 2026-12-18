package androidx.compose.foundation;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpSize;
import defpackage.e3;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/MagnifierElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/MagnifierNode;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class MagnifierElement extends ModifierNodeElement<MagnifierNode> {
    public final Function1 f;
    public final Function1 g;
    public final long h;
    public final PlatformMagnifierFactory i;

    public MagnifierElement(Function1 function1, Function1 function2, long j, PlatformMagnifierFactory platformMagnifierFactory) {
        this.f = function1;
        this.g = function2;
        this.h = j;
        this.i = platformMagnifierFactory;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node a() {
        return new MagnifierNode(this.f, this.g, this.h, this.i);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0054  */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void d(Modifier.Node node) {
        MagnifierNode magnifierNode = (MagnifierNode) node;
        float f = magnifierNode.u;
        long j = magnifierNode.w;
        float f2 = magnifierNode.x;
        float f3 = magnifierNode.y;
        boolean z = magnifierNode.z;
        PlatformMagnifierFactory platformMagnifierFactory = magnifierNode.A;
        magnifierNode.s = this.f;
        magnifierNode.u = Float.NaN;
        magnifierNode.v = true;
        long j2 = this.h;
        magnifierNode.w = j2;
        magnifierNode.x = Float.NaN;
        magnifierNode.y = Float.NaN;
        magnifierNode.z = true;
        magnifierNode.t = this.g;
        PlatformMagnifierFactory platformMagnifierFactory2 = this.i;
        magnifierNode.A = platformMagnifierFactory2;
        if (magnifierNode.D == null || !(Float.NaN == f || platformMagnifierFactory2.b())) {
            magnifierNode.N1();
        } else {
            int i = DpSize.d;
            if (j2 != j || !Dp.a(Float.NaN, f2) || !Dp.a(Float.NaN, f3) || true != z || !platformMagnifierFactory2.equals(platformMagnifierFactory)) {
                magnifierNode.N1();
            }
        }
        magnifierNode.O1();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MagnifierElement)) {
            return false;
        }
        this.f.equals(((MagnifierElement) obj).f);
        return false;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final int hashCode() {
        int iC = l.c(e3.b(Float.NaN, this.f.hashCode() * 961, 31), 31, true);
        int i = DpSize.d;
        return this.i.hashCode() + ((this.g.hashCode() + l.c(e3.b(Float.NaN, e3.b(Float.NaN, l.b(iC, 31, this.h), 31), 31), 31, true)) * 31);
    }
}
