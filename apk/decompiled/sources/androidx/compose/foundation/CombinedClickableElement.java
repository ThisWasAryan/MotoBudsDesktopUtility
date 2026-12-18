package androidx.compose.foundation;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/CombinedClickableElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/CombinedClickableNodeImpl;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class CombinedClickableElement extends ModifierNodeElement<CombinedClickableNodeImpl> {
    public final MutableInteractionSource f;

    public CombinedClickableElement(MutableInteractionSource mutableInteractionSource) {
        this.f = mutableInteractionSource;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node a() {
        return new CombinedClickableNodeImpl(this.f);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void d(Modifier.Node node) {
        CombinedClickableNodeImpl combinedClickableNodeImpl = (CombinedClickableNodeImpl) node;
        combinedClickableNodeImpl.getClass();
        MutableInteractionSource mutableInteractionSource = this.f;
        boolean z = false;
        combinedClickableNodeImpl.Q1(mutableInteractionSource, false, null);
        ClickableSemanticsNode clickableSemanticsNode = combinedClickableNodeImpl.y;
        clickableSemanticsNode.s = false;
        clickableSemanticsNode.t = null;
        clickableSemanticsNode.u = null;
        CombinedClickablePointerInputNode combinedClickablePointerInputNode = combinedClickableNodeImpl.z;
        combinedClickablePointerInputNode.w = null;
        combinedClickablePointerInputNode.v = mutableInteractionSource;
        if (combinedClickablePointerInputNode.u) {
            combinedClickablePointerInputNode.u = false;
            z = true;
        }
        if (z) {
            combinedClickablePointerInputNode.z.A1();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && CombinedClickableElement.class == obj.getClass() && Intrinsics.a(this.f, ((CombinedClickableElement) obj).f);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final int hashCode() {
        this.f.hashCode();
        Boolean.hashCode(false);
        Object obj = null;
        obj.getClass();
        throw null;
    }
}
