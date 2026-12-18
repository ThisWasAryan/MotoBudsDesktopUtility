package androidx.compose.foundation;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.semantics.Role;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/ClickableElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/ClickableNode;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class ClickableElement extends ModifierNodeElement<ClickableNode> {
    public final MutableInteractionSource f;
    public final boolean g;
    public final Role h;
    public final Function0 i;

    public ClickableElement(MutableInteractionSource mutableInteractionSource, boolean z, Role role, Function0 function0) {
        this.f = mutableInteractionSource;
        this.g = z;
        this.h = role;
        this.i = function0;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node a() {
        return new ClickableNode(this.f, this.g, this.h, this.i);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void d(Modifier.Node node) {
        ClickableNode clickableNode = (ClickableNode) node;
        MutableInteractionSource mutableInteractionSource = this.f;
        boolean z = this.g;
        Function0 function0 = this.i;
        clickableNode.Q1(mutableInteractionSource, z, function0);
        ClickableSemanticsNode clickableSemanticsNode = clickableNode.y;
        clickableSemanticsNode.s = z;
        clickableSemanticsNode.t = this.h;
        clickableSemanticsNode.u = function0;
        ClickablePointerInputNode clickablePointerInputNode = clickableNode.z;
        clickablePointerInputNode.u = z;
        clickablePointerInputNode.w = function0;
        clickablePointerInputNode.v = mutableInteractionSource;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ClickableElement.class != obj.getClass()) {
            return false;
        }
        ClickableElement clickableElement = (ClickableElement) obj;
        return Intrinsics.a(this.f, clickableElement.f) && this.g == clickableElement.g && Intrinsics.a(this.h, clickableElement.h) && Intrinsics.a(this.i, clickableElement.i);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final int hashCode() {
        int iC = l.c(this.f.hashCode() * 31, 961, this.g);
        Role role = this.h;
        return this.i.hashCode() + ((iC + (role != null ? Integer.hashCode(role.a) : 0)) * 31);
    }
}
