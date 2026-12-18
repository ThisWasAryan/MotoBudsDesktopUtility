package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.ModifierNodeElement;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TextFieldCoreModifier;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/text2/input/internal/TextFieldCoreModifierNode;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final /* data */ class TextFieldCoreModifier extends ModifierNodeElement<TextFieldCoreModifierNode> {
    public final boolean f;
    public final TextLayoutState g;
    public final TransformedTextFieldState h;
    public final TextFieldSelectionState i;
    public final Brush j;
    public final boolean k;
    public final ScrollState l;
    public final Orientation m;

    public TextFieldCoreModifier(boolean z, TextLayoutState textLayoutState, TransformedTextFieldState transformedTextFieldState, TextFieldSelectionState textFieldSelectionState, Brush brush, boolean z2, ScrollState scrollState, Orientation orientation) {
        this.f = z;
        this.g = textLayoutState;
        this.h = transformedTextFieldState;
        this.i = textFieldSelectionState;
        this.j = brush;
        this.k = z2;
        this.l = scrollState;
        this.m = orientation;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node a() {
        return new TextFieldCoreModifierNode(this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void d(Modifier.Node node) {
        TextFieldCoreModifierNode textFieldCoreModifierNode = (TextFieldCoreModifierNode) node;
        boolean zQ1 = textFieldCoreModifierNode.Q1();
        boolean z = textFieldCoreModifierNode.u;
        TransformedTextFieldState transformedTextFieldState = textFieldCoreModifierNode.w;
        TextLayoutState textLayoutState = textFieldCoreModifierNode.v;
        TextFieldSelectionState textFieldSelectionState = textFieldCoreModifierNode.x;
        ScrollState scrollState = textFieldCoreModifierNode.A;
        boolean z2 = this.f;
        textFieldCoreModifierNode.u = z2;
        TextLayoutState textLayoutState2 = this.g;
        textFieldCoreModifierNode.v = textLayoutState2;
        TransformedTextFieldState transformedTextFieldState2 = this.h;
        textFieldCoreModifierNode.w = transformedTextFieldState2;
        TextFieldSelectionState textFieldSelectionState2 = this.i;
        textFieldCoreModifierNode.x = textFieldSelectionState2;
        textFieldCoreModifierNode.y = this.j;
        textFieldCoreModifierNode.z = this.k;
        ScrollState scrollState2 = this.l;
        textFieldCoreModifierNode.A = scrollState2;
        textFieldCoreModifierNode.B = this.m;
        textFieldCoreModifierNode.G.O1(transformedTextFieldState2, textFieldSelectionState2, textLayoutState2, z2);
        if (!textFieldCoreModifierNode.Q1()) {
            Job job = textFieldCoreModifierNode.D;
            if (job != null) {
                ((JobSupport) job).i(null);
            }
            textFieldCoreModifierNode.D = null;
            BuildersKt.c(textFieldCoreModifierNode.B1(), null, null, new TextFieldCoreModifierNode$updateNode$1(textFieldCoreModifierNode, null), 3);
        } else if (!z || !Intrinsics.a(transformedTextFieldState, transformedTextFieldState2) || !zQ1) {
            textFieldCoreModifierNode.D = BuildersKt.c(textFieldCoreModifierNode.B1(), null, null, new TextFieldCoreModifierNode$updateNode$2(transformedTextFieldState2, textFieldCoreModifierNode, null), 3);
        }
        if (Intrinsics.a(transformedTextFieldState, transformedTextFieldState2) && Intrinsics.a(textLayoutState, textLayoutState2) && Intrinsics.a(textFieldSelectionState, textFieldSelectionState2) && Intrinsics.a(scrollState, scrollState2)) {
            return;
        }
        DelegatableNodeKt.e(textFieldCoreModifierNode).H();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextFieldCoreModifier)) {
            return false;
        }
        TextFieldCoreModifier textFieldCoreModifier = (TextFieldCoreModifier) obj;
        return this.f == textFieldCoreModifier.f && Intrinsics.a(this.g, textFieldCoreModifier.g) && Intrinsics.a(this.h, textFieldCoreModifier.h) && Intrinsics.a(this.i, textFieldCoreModifier.i) && Intrinsics.a(this.j, textFieldCoreModifier.j) && this.k == textFieldCoreModifier.k && Intrinsics.a(this.l, textFieldCoreModifier.l) && this.m == textFieldCoreModifier.m;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final int hashCode() {
        return this.m.hashCode() + ((this.l.hashCode() + l.c((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + (Boolean.hashCode(this.f) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.k)) * 31);
    }

    public final String toString() {
        return "TextFieldCoreModifier(isFocused=" + this.f + ", textLayoutState=" + this.g + ", textFieldState=" + this.h + ", textFieldSelectionState=" + this.i + ", cursorBrush=" + this.j + ", writeable=" + this.k + ", scrollState=" + this.l + ", orientation=" + this.m + ')';
    }
}
