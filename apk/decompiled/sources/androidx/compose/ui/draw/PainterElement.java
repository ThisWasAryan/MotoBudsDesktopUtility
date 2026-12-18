package androidx.compose.ui.draw;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DrawModifierNodeKt;
import androidx.compose.ui.node.ModifierNodeElement;
import defpackage.e3;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/draw/PainterElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/draw/PainterNode;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final /* data */ class PainterElement extends ModifierNodeElement<PainterNode> {
    public final Painter f;
    public final Alignment g;
    public final ContentScale h;
    public final float i;
    public final ColorFilter j;

    public PainterElement(Painter painter, Alignment alignment, ContentScale contentScale, float f, ColorFilter colorFilter) {
        this.f = painter;
        this.g = alignment;
        this.h = contentScale;
        this.i = f;
        this.j = colorFilter;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node a() {
        PainterNode painterNode = new PainterNode();
        painterNode.s = this.f;
        painterNode.t = true;
        painterNode.u = this.g;
        painterNode.v = this.h;
        painterNode.w = this.i;
        painterNode.x = this.j;
        return painterNode;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void d(Modifier.Node node) {
        PainterNode painterNode = (PainterNode) node;
        boolean z = painterNode.t;
        Painter painter = this.f;
        boolean z2 = (z && Size.a(painterNode.s.c(), painter.c())) ? false : true;
        painterNode.s = painter;
        painterNode.t = true;
        painterNode.u = this.g;
        painterNode.v = this.h;
        painterNode.w = this.i;
        painterNode.x = this.j;
        if (z2) {
            DelegatableNodeKt.e(painterNode).H();
        }
        DrawModifierNodeKt.a(painterNode);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PainterElement)) {
            return false;
        }
        PainterElement painterElement = (PainterElement) obj;
        return Intrinsics.a(this.f, painterElement.f) && Intrinsics.a(this.g, painterElement.g) && Intrinsics.a(this.h, painterElement.h) && Float.compare(this.i, painterElement.i) == 0 && Intrinsics.a(this.j, painterElement.j);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final int hashCode() {
        int iB = e3.b(this.i, (this.h.hashCode() + ((this.g.hashCode() + l.c(this.f.hashCode() * 31, 31, true)) * 31)) * 31, 31);
        ColorFilter colorFilter = this.j;
        return iB + (colorFilter == null ? 0 : colorFilter.hashCode());
    }

    public final String toString() {
        return "PainterElement(painter=" + this.f + ", sizeToIntrinsics=true, alignment=" + this.g + ", contentScale=" + this.h + ", alpha=" + this.i + ", colorFilter=" + this.j + ')';
    }
}
