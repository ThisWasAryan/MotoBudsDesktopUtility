package androidx.compose.foundation;

import androidx.compose.foundation.interaction.FocusInteraction;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.foundation.relocation.BringIntoViewRequesterKt;
import androidx.compose.foundation.relocation.BringIntoViewRequesterNode;
import androidx.compose.ui.focus.FocusEventModifierNode;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.PinnableContainer;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.GlobalPositionAwareModifierNode;
import androidx.compose.ui.node.LayoutAwareModifierNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/FocusableNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "Landroidx/compose/ui/node/LayoutAwareModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class FocusableNode extends DelegatingNode implements FocusEventModifierNode, LayoutAwareModifierNode, SemanticsModifierNode, GlobalPositionAwareModifierNode {
    public final BringIntoViewRequesterNode A;
    public FocusStateImpl u;
    public final FocusableSemanticsNode v;
    public final FocusableInteractionNode w;
    public final FocusablePinnableContainerNode x;
    public final FocusedBoundsNode y;
    public final BringIntoViewRequester z;

    public FocusableNode(MutableInteractionSource mutableInteractionSource) {
        FocusableSemanticsNode focusableSemanticsNode = new FocusableSemanticsNode();
        new SemanticsConfiguration();
        N1(focusableSemanticsNode);
        this.v = focusableSemanticsNode;
        FocusableInteractionNode focusableInteractionNode = new FocusableInteractionNode();
        focusableInteractionNode.s = mutableInteractionSource;
        N1(focusableInteractionNode);
        this.w = focusableInteractionNode;
        FocusablePinnableContainerNode focusablePinnableContainerNode = new FocusablePinnableContainerNode();
        N1(focusablePinnableContainerNode);
        this.x = focusablePinnableContainerNode;
        FocusedBoundsNode focusedBoundsNode = new FocusedBoundsNode();
        N1(focusedBoundsNode);
        this.y = focusedBoundsNode;
        BringIntoViewRequester bringIntoViewRequesterA = BringIntoViewRequesterKt.a();
        this.z = bringIntoViewRequesterA;
        BringIntoViewRequesterNode bringIntoViewRequesterNode = new BringIntoViewRequesterNode(bringIntoViewRequesterA);
        N1(bringIntoViewRequesterNode);
        this.A = bringIntoViewRequesterNode;
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    public final void g(LayoutCoordinates layoutCoordinates) {
        this.A.t = layoutCoordinates;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void m1(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        this.v.m1(semanticsPropertyReceiver);
    }

    @Override // androidx.compose.ui.focus.FocusEventModifierNode
    public final void s(FocusStateImpl focusStateImpl) {
        if (Intrinsics.a(this.u, focusStateImpl)) {
            return;
        }
        boolean zA = focusStateImpl.a();
        if (zA) {
            BuildersKt.c(B1(), null, null, new FocusableNode$onFocusEvent$1(this, null), 3);
        }
        if (this.r) {
            DelegatableNodeKt.e(this).I();
        }
        FocusableInteractionNode focusableInteractionNode = this.w;
        MutableInteractionSource mutableInteractionSource = focusableInteractionNode.s;
        if (mutableInteractionSource != null) {
            FocusInteraction.Focus focus = focusableInteractionNode.t;
            if (zA) {
                if (focus != null) {
                    focusableInteractionNode.N1(mutableInteractionSource, new FocusInteraction.Unfocus(focus));
                    focusableInteractionNode.t = null;
                }
                FocusInteraction.Focus focus2 = new FocusInteraction.Focus();
                focusableInteractionNode.N1(mutableInteractionSource, focus2);
                focusableInteractionNode.t = focus2;
            } else if (focus != null) {
                focusableInteractionNode.N1(mutableInteractionSource, new FocusInteraction.Unfocus(focus));
                focusableInteractionNode.t = null;
            }
        }
        FocusedBoundsNode focusedBoundsNode = this.y;
        if (zA != focusedBoundsNode.s) {
            if (zA) {
                NodeCoordinator nodeCoordinator = focusedBoundsNode.t;
                if (nodeCoordinator != null && nodeCoordinator.Q0().r) {
                    Function1 function1 = focusedBoundsNode.r ? (Function1) focusedBoundsNode.k(FocusedBoundsKt.a) : null;
                    if (function1 != null) {
                        function1.i(focusedBoundsNode.t);
                    }
                }
            } else {
                Function1 function2 = focusedBoundsNode.r ? (Function1) focusedBoundsNode.k(FocusedBoundsKt.a) : null;
                if (function2 != null) {
                    function2.i(null);
                }
            }
            focusedBoundsNode.s = zA;
        }
        FocusablePinnableContainerNode focusablePinnableContainerNode = this.x;
        if (zA) {
            focusablePinnableContainerNode.getClass();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ObserverModifierNodeKt.a(focusablePinnableContainerNode, new FocusablePinnableContainerNode$retrievePinnableContainer$1(objectRef, focusablePinnableContainerNode));
            PinnableContainer pinnableContainer = (PinnableContainer) objectRef.f;
            focusablePinnableContainerNode.s = pinnableContainer != null ? pinnableContainer.a() : null;
        } else {
            PinnableContainer.PinnedHandle pinnedHandle = focusablePinnableContainerNode.s;
            if (pinnedHandle != null) {
                pinnedHandle.c();
            }
            focusablePinnableContainerNode.s = null;
        }
        focusablePinnableContainerNode.t = zA;
        this.v.s = zA;
        this.u = focusStateImpl;
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public final void x(NodeCoordinator nodeCoordinator) {
        this.y.x(nodeCoordinator);
    }
}
