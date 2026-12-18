package androidx.compose.foundation.text2.input;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text2.input.internal.ToCharArray_androidKt;
import androidx.compose.ui.text.TextRange;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class TextFieldCharSequenceKt {
    public static final TextFieldCharSequence a(CharSequence charSequence, long j, TextRange textRange) {
        return new TextFieldCharSequenceWrapper(charSequence, j, textRange);
    }

    public static TextFieldCharSequence b(TextFieldCharSequence textFieldCharSequence, long j) {
        return new TextFieldCharSequenceWrapper(textFieldCharSequence, j, null);
    }

    public static final void c(TextFieldCharSequence textFieldCharSequence, char[] cArr, int i, int i2, int i3) {
        textFieldCharSequence.getClass();
        ToCharArray_androidKt.a(((TextFieldCharSequenceWrapper) textFieldCharSequence).f, cArr, i, i2, i3);
    }
}
