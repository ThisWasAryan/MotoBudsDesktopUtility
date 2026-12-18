package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.text.TextStyle;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TextFieldTextLayoutModifier;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/text2/input/internal/TextFieldTextLayoutModifierNode;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final /* data */ class TextFieldTextLayoutModifier extends ModifierNodeElement<TextFieldTextLayoutModifierNode> {
    public final TextLayoutState f;
    public final TransformedTextFieldState g;
    public final TextStyle h;
    public final boolean i;
    public final Function2 j;

    public TextFieldTextLayoutModifier(TextLayoutState textLayoutState, TransformedTextFieldState transformedTextFieldState, TextStyle textStyle, boolean z, Function2 function2) {
        this.f = textLayoutState;
        this.g = transformedTextFieldState;
        this.h = textStyle;
        this.i = z;
        this.j = function2;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node a() {
        TextFieldTextLayoutModifierNode textFieldTextLayoutModifierNode = new TextFieldTextLayoutModifierNode();
        TextLayoutState textLayoutState = this.f;
        textFieldTextLayoutModifierNode.s = textLayoutState;
        boolean z = this.i;
        textFieldTextLayoutModifierNode.t = z;
        textLayoutState.b = this.j;
        TextFieldLayoutStateCache textFieldLayoutStateCache = textLayoutState.a;
        textFieldLayoutStateCache.getClass();
        textFieldLayoutStateCache.f.setValue(new TextFieldLayoutStateCache.NonMeasureInputs(this.g, this.h, z, !z));
        return textFieldTextLayoutModifierNode;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void d(Modifier.Node node) {
        TextFieldTextLayoutModifierNode textFieldTextLayoutModifierNode = (TextFieldTextLayoutModifierNode) node;
        TextLayoutState textLayoutState = this.f;
        textFieldTextLayoutModifierNode.s = textLayoutState;
        textLayoutState.b = this.j;
        boolean z = this.i;
        textFieldTextLayoutModifierNode.t = z;
        TextFieldLayoutStateCache textFieldLayoutStateCache = textLayoutState.a;
        textFieldLayoutStateCache.getClass();
        textFieldLayoutStateCache.f.setValue(new TextFieldLayoutStateCache.NonMeasureInputs(this.g, this.h, z, !z));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextFieldTextLayoutModifier)) {
            return false;
        }
        TextFieldTextLayoutModifier textFieldTextLayoutModifier = (TextFieldTextLayoutModifier) obj;
        return Intrinsics.a(this.f, textFieldTextLayoutModifier.f) && Intrinsics.a(this.g, textFieldTextLayoutModifier.g) && Intrinsics.a(this.h, textFieldTextLayoutModifier.h) && this.i == textFieldTextLayoutModifier.i && Intrinsics.a(this.j, textFieldTextLayoutModifier.j);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final int hashCode() {
        int iC = l.c((this.h.hashCode() + ((this.g.hashCode() + (this.f.hashCode() * 31)) * 31)) * 31, 31, this.i);
        Function2 function2 = this.j;
        return iC + (function2 == null ? 0 : function2.hashCode());
    }

    public final String toString() {
        return "TextFieldTextLayoutModifier(textLayoutState=" + this.f + ", textFieldState=" + this.g + ", textStyle=" + this.h + ", singleLine=" + this.i + ", onTextLayout=" + this.j + ')';
    }
}
