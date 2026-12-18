package androidx.compose.ui.text.input;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class TextFieldValueKt {
    public static final AnnotatedString a(TextFieldValue textFieldValue) {
        AnnotatedString annotatedString = textFieldValue.a;
        long j = textFieldValue.b;
        annotatedString.getClass();
        return annotatedString.subSequence(TextRange.f(j), TextRange.e(j));
    }

    public static final AnnotatedString b(TextFieldValue textFieldValue, int i) {
        AnnotatedString annotatedString = textFieldValue.a;
        long j = textFieldValue.b;
        return annotatedString.subSequence(TextRange.e(j), Math.min(TextRange.e(j) + i, textFieldValue.a.f.length()));
    }

    public static final AnnotatedString c(TextFieldValue textFieldValue, int i) {
        AnnotatedString annotatedString = textFieldValue.a;
        long j = textFieldValue.b;
        return annotatedString.subSequence(Math.max(0, TextRange.f(j) - i), TextRange.f(j));
    }
}
