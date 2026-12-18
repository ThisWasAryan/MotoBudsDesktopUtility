package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.input.VisualTransformation;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class ValidatingOffsetMappingKt {
    public static final OffsetMapping a = new ValidatingOffsetMapping(OffsetMapping.Companion.a, 0, 0);

    public static final TransformedText a(VisualTransformation visualTransformation, AnnotatedString annotatedString) {
        TransformedText transformedTextF = visualTransformation.f(annotatedString);
        AnnotatedString annotatedString2 = transformedTextF.a;
        return new TransformedText(annotatedString2, new ValidatingOffsetMapping(transformedTextF.b, annotatedString.f.length(), annotatedString2.f.length()));
    }
}
