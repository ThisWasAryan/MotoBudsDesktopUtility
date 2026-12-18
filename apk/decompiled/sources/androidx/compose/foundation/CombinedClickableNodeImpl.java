package androidx.compose.foundation;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/CombinedClickableNodeImpl;", "Landroidx/compose/foundation/CombinedClickableNode;", "Landroidx/compose/foundation/AbstractClickableNode;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class CombinedClickableNodeImpl extends AbstractClickableNode implements CombinedClickableNode {
    public final ClickableSemanticsNode y;
    public final CombinedClickablePointerInputNode z;

    public CombinedClickableNodeImpl(MutableInteractionSource mutableInteractionSource) {
        super(mutableInteractionSource, false, null);
        ClickableSemanticsNode clickableSemanticsNode = new ClickableSemanticsNode(false, null, null);
        N1(clickableSemanticsNode);
        this.y = clickableSemanticsNode;
        CombinedClickablePointerInputNode combinedClickablePointerInputNode = new CombinedClickablePointerInputNode(false, mutableInteractionSource, null, this.x);
        N1(combinedClickablePointerInputNode);
        this.z = combinedClickablePointerInputNode;
    }

    @Override // androidx.compose.foundation.AbstractClickableNode
    public final AbstractClickablePointerInputNode P1() {
        return this.z;
    }
}
