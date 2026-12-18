package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.text.input.ImeAction;
import defpackage.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "imeAction", "Landroidx/compose/ui/text/input/ImeAction;", "invoke-KlQnJC8", "(I)V"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class TextFieldDecoratorModifierNode$onImeActionPerformed$1 extends Lambda implements Function1<ImeAction, Unit> {
    public final /* synthetic */ TextFieldDecoratorModifierNode g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldDecoratorModifierNode$onImeActionPerformed$1(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode) {
        super(1);
        this.g = textFieldDecoratorModifierNode;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        Function1 function1;
        int i = ((ImeAction) obj).a;
        TextFieldDecoratorModifierNode textFieldDecoratorModifierNode = this.g;
        TextFieldDecoratorModifierNode$keyboardActionScope$1 textFieldDecoratorModifierNode$keyboardActionScope$1 = textFieldDecoratorModifierNode.H;
        Unit unit = null;
        if (i == 7) {
            function1 = textFieldDecoratorModifierNode.A.a;
        } else if (i == 2) {
            function1 = textFieldDecoratorModifierNode.A.b;
        } else if (i == 6) {
            function1 = textFieldDecoratorModifierNode.A.c;
        } else if (i == 5) {
            function1 = textFieldDecoratorModifierNode.A.d;
        } else if (i == 3) {
            function1 = textFieldDecoratorModifierNode.A.e;
        } else if (i == 4) {
            function1 = textFieldDecoratorModifierNode.A.f;
        } else {
            if (i != 1 && i != 0) {
                j.m("invalid ImeAction");
                return null;
            }
            function1 = null;
        }
        Unit unit2 = Unit.a;
        if (function1 != null) {
            function1.i(textFieldDecoratorModifierNode$keyboardActionScope$1);
            unit = unit2;
        }
        if (unit == null) {
            textFieldDecoratorModifierNode$keyboardActionScope$1.a(i);
        }
        return unit2;
    }
}
