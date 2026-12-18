package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text2.input.TextFieldBuffer;
import androidx.compose.foundation.text2.input.TextFieldCharSequence;
import androidx.compose.foundation.text2.input.TextFieldState;
import androidx.compose.foundation.text2.input.TextUndoManager;
import androidx.compose.foundation.text2.input.internal.undo.UndoManager;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusEventModifierNode;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.TextFieldValue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/StateSyncingModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/ObserverModifierNode;", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class StateSyncingModifierNode extends Modifier.Node implements ObserverModifierNode, FocusEventModifierNode {
    public final TextFieldState s;
    public Function1 t;
    public boolean u;
    public TextFieldValue v;

    public StateSyncingModifierNode(TextFieldState textFieldState, Function1 function1) {
        this.s = textFieldState;
        this.t = function1;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final boolean D1() {
        return false;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void G1() {
        N1(false);
    }

    public final void N1(boolean z) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ObserverModifierNodeKt.a(this, new Function0<Unit>() { // from class: androidx.compose.foundation.text2.input.internal.StateSyncingModifierNode$observeTextState$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                objectRef.f = this.s.b();
                return Unit.a;
            }
        });
        if (z) {
            Object obj = objectRef.f;
            if (obj == null) {
                Intrinsics.f("text");
                throw null;
            }
            String string = ((TextFieldCharSequence) obj).toString();
            Object obj2 = objectRef.f;
            if (obj2 == null) {
                Intrinsics.f("text");
                throw null;
            }
            long g = ((TextFieldCharSequence) obj2).getG();
            Object obj3 = objectRef.f;
            if (obj3 == null) {
                Intrinsics.f("text");
                throw null;
            }
            this.t.i(new TextFieldValue(string, g, ((TextFieldCharSequence) obj3).getH()));
        }
    }

    public final void O1(TextFieldValue textFieldValue) {
        int i;
        int i2;
        int i3;
        TextFieldState textFieldState = this.s;
        TextFieldCharSequence textFieldCharSequenceB = textFieldState.b();
        TextFieldBuffer textFieldBuffer = new TextFieldBuffer(textFieldCharSequenceB, null, textFieldCharSequenceB);
        String str = textFieldValue.a.f;
        PartialGapBuffer partialGapBuffer = textFieldBuffer.g;
        int length = partialGapBuffer.length();
        int length2 = str.length();
        if (partialGapBuffer.length() <= 0 || str.length() <= 0) {
            i = length2;
            i2 = 0;
            i3 = 0;
        } else {
            boolean z = false;
            int i4 = 0;
            int i5 = 0;
            boolean z2 = false;
            while (true) {
                if (!z) {
                    if (partialGapBuffer.charAt(i4) == str.charAt(i5)) {
                        i4++;
                        i5++;
                    } else {
                        z = true;
                    }
                }
                if (!z2) {
                    if (partialGapBuffer.charAt(length - 1) == str.charAt(length2 - 1)) {
                        length--;
                        length2--;
                    } else {
                        z2 = true;
                    }
                }
                if (i4 >= length || i5 >= length2 || (z && z2)) {
                    break;
                }
            }
            int i6 = i5;
            i = length2;
            i2 = i4;
            i3 = i6;
        }
        int i7 = length;
        if (i2 < i7 || i3 < i) {
            textFieldBuffer.c(i2, i7, str, i3, i);
        }
        boolean z3 = textFieldBuffer.a().a() > 0;
        boolean zB = TextRange.b(textFieldBuffer.i, textFieldState.b.e());
        if (z3 || !zB) {
            textFieldState.d(TextFieldBuffer.d(textFieldBuffer));
        }
        TextUndoManager textUndoManager = textFieldState.a;
        textUndoManager.b.setValue(null);
        UndoManager undoManager = textUndoManager.a;
        undoManager.b.clear();
        undoManager.c.clear();
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void T0() {
        N1(true);
    }

    @Override // androidx.compose.ui.focus.FocusEventModifierNode
    public final void s(FocusStateImpl focusStateImpl) {
        if (this.u && !focusStateImpl.a()) {
            TextFieldValue textFieldValue = this.v;
            if (textFieldValue != null) {
                O1(textFieldValue);
            }
            this.v = null;
        }
        this.u = focusStateImpl.a();
    }
}
