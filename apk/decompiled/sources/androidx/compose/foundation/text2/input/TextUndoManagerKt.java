package androidx.compose.foundation.text2.input;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text2.input.internal.undo.TextUndoOperation;
import androidx.compose.ui.text.TextRange;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class TextUndoManagerKt {
    public static final void a(TextUndoManager textUndoManager, TextFieldCharSequence textFieldCharSequence, TextFieldCharSequence textFieldCharSequence2, TextFieldBuffer.ChangeList changeList, boolean z) {
        if (changeList.a() > 1) {
            textUndoManager.b(new TextUndoOperation(0, textFieldCharSequence.toString(), textFieldCharSequence2.toString(), textFieldCharSequence.getG(), textFieldCharSequence2.getG(), 0L, false, 32));
            return;
        }
        if (changeList.a() == 1) {
            long jB = changeList.b(0);
            long jC = changeList.c(0);
            if (TextRange.c(jB) && TextRange.c(jC)) {
                return;
            }
            textUndoManager.b(new TextUndoOperation(TextRange.f(jB), textFieldCharSequence.subSequence(TextRange.f(jB), TextRange.e(jB)).toString(), textFieldCharSequence2.subSequence(TextRange.f(jC), TextRange.e(jC)).toString(), textFieldCharSequence.getG(), textFieldCharSequence2.getG(), 0L, z, 32));
        }
    }
}
