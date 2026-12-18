package androidx.compose.ui.text.input;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.AnnotatedString;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/text/input/PasswordVisualTransformation;", "Landroidx/compose/ui/text/input/VisualTransformation;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class PasswordVisualTransformation implements VisualTransformation {
    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof PasswordVisualTransformation);
    }

    @Override // androidx.compose.ui.text.input.VisualTransformation
    public final TransformedText f(AnnotatedString annotatedString) {
        return new TransformedText(new AnnotatedString(6, StringsKt.L(annotatedString.f.length(), String.valueOf((char) 0)), null), OffsetMapping.Companion.a);
    }

    public final int hashCode() {
        return Character.hashCode((char) 0);
    }
}
