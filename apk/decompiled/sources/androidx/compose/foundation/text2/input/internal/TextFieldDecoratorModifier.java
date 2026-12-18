package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text2.input.InputTransformation;
import androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.ModifierNodeElement;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TextFieldDecoratorModifier;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/text2/input/internal/TextFieldDecoratorModifierNode;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final /* data */ class TextFieldDecoratorModifier extends ModifierNodeElement<TextFieldDecoratorModifierNode> {
    public final TransformedTextFieldState f;
    public final TextLayoutState g;
    public final TextFieldSelectionState h;
    public final InputTransformation i;
    public final boolean j;
    public final boolean k;
    public final KeyboardOptions l;
    public final KeyboardActions m;
    public final boolean n;

    public TextFieldDecoratorModifier(TransformedTextFieldState transformedTextFieldState, TextLayoutState textLayoutState, TextFieldSelectionState textFieldSelectionState, InputTransformation inputTransformation, boolean z, boolean z2, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean z3) {
        this.f = transformedTextFieldState;
        this.g = textLayoutState;
        this.h = textFieldSelectionState;
        this.i = inputTransformation;
        this.j = z;
        this.k = z2;
        this.l = keyboardOptions;
        this.m = keyboardActions;
        this.n = z3;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node a() {
        return new TextFieldDecoratorModifierNode(this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void d(Modifier.Node node) {
        TextFieldDecoratorModifierNode textFieldDecoratorModifierNode = (TextFieldDecoratorModifierNode) node;
        boolean z = textFieldDecoratorModifierNode.y;
        boolean z2 = false;
        boolean z3 = z && !textFieldDecoratorModifierNode.z;
        boolean z4 = this.j;
        boolean z5 = this.k;
        if (z4 && !z5) {
            z2 = true;
        }
        TransformedTextFieldState transformedTextFieldState = textFieldDecoratorModifierNode.u;
        KeyboardOptions keyboardOptions = textFieldDecoratorModifierNode.D;
        TextFieldSelectionState textFieldSelectionState = textFieldDecoratorModifierNode.w;
        InputTransformation inputTransformation = textFieldDecoratorModifierNode.x;
        TransformedTextFieldState transformedTextFieldState2 = this.f;
        textFieldDecoratorModifierNode.u = transformedTextFieldState2;
        textFieldDecoratorModifierNode.v = this.g;
        TextFieldSelectionState textFieldSelectionState2 = this.h;
        textFieldDecoratorModifierNode.w = textFieldSelectionState2;
        InputTransformation inputTransformation2 = this.i;
        textFieldDecoratorModifierNode.x = inputTransformation2;
        textFieldDecoratorModifierNode.y = z4;
        textFieldDecoratorModifierNode.z = z5;
        KeyboardOptions keyboardOptionsB = inputTransformation2 != null ? inputTransformation2.b() : null;
        KeyboardOptions keyboardOptions2 = this.l;
        textFieldDecoratorModifierNode.D = TextFieldDecoratorModifierKt.a(keyboardOptions2, keyboardOptionsB);
        textFieldDecoratorModifierNode.A = this.m;
        textFieldDecoratorModifierNode.B = this.n;
        if (z2 != z3 || !Intrinsics.a(transformedTextFieldState2, transformedTextFieldState) || !Intrinsics.a(keyboardOptions2, keyboardOptions) || !Intrinsics.a(inputTransformation2, inputTransformation)) {
            if (z2 && textFieldDecoratorModifierNode.O1()) {
                textFieldDecoratorModifierNode.Q1();
            } else if (!z2) {
                Job job = textFieldDecoratorModifierNode.J;
                if (job != null) {
                    job.i(null);
                }
                textFieldDecoratorModifierNode.J = null;
            }
        }
        if (z != z4) {
            DelegatableNodeKt.e(textFieldDecoratorModifierNode).I();
        }
        if (Intrinsics.a(textFieldSelectionState2, textFieldSelectionState)) {
            return;
        }
        textFieldDecoratorModifierNode.C.A1();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextFieldDecoratorModifier)) {
            return false;
        }
        TextFieldDecoratorModifier textFieldDecoratorModifier = (TextFieldDecoratorModifier) obj;
        return Intrinsics.a(this.f, textFieldDecoratorModifier.f) && Intrinsics.a(this.g, textFieldDecoratorModifier.g) && Intrinsics.a(this.h, textFieldDecoratorModifier.h) && Intrinsics.a(this.i, textFieldDecoratorModifier.i) && this.j == textFieldDecoratorModifier.j && this.k == textFieldDecoratorModifier.k && Intrinsics.a(this.l, textFieldDecoratorModifier.l) && Intrinsics.a(this.m, textFieldDecoratorModifier.m) && this.n == textFieldDecoratorModifier.n;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final int hashCode() {
        int iHashCode = (this.h.hashCode() + ((this.g.hashCode() + (this.f.hashCode() * 31)) * 31)) * 31;
        InputTransformation inputTransformation = this.i;
        return Boolean.hashCode(this.n) + ((this.m.hashCode() + ((this.l.hashCode() + l.c(l.c((iHashCode + (inputTransformation == null ? 0 : inputTransformation.hashCode())) * 31, 31, this.j), 31, this.k)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextFieldDecoratorModifier(textFieldState=");
        sb.append(this.f);
        sb.append(", textLayoutState=");
        sb.append(this.g);
        sb.append(", textFieldSelectionState=");
        sb.append(this.h);
        sb.append(", filter=");
        sb.append(this.i);
        sb.append(", enabled=");
        sb.append(this.j);
        sb.append(", readOnly=");
        sb.append(this.k);
        sb.append(", keyboardOptions=");
        sb.append(this.l);
        sb.append(", keyboardActions=");
        sb.append(this.m);
        sb.append(", singleLine=");
        return l.q(sb, this.n, ')');
    }
}
