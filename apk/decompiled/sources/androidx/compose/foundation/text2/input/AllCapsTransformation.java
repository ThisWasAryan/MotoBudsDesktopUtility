package androidx.compose.foundation.text2.input;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.ui.text.TextRange;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text2/input/AllCapsTransformation;", "Landroidx/compose/foundation/text2/input/InputTransformation;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final /* data */ class AllCapsTransformation implements InputTransformation {
    @Override // androidx.compose.foundation.text2.input.InputTransformation
    public final void a(TextFieldCharSequence textFieldCharSequence, TextFieldBuffer textFieldBuffer) {
        TextFieldBuffer.ChangeList changeListA = textFieldBuffer.a();
        for (int i = 0; i < changeListA.a(); i++) {
            long jC = changeListA.c(i);
            changeListA.b(i);
            if (!TextRange.c(jC)) {
                textFieldBuffer.g.subSequence(TextRange.f(jC), TextRange.e(jC)).toString();
                throw null;
            }
        }
    }

    @Override // androidx.compose.foundation.text2.input.InputTransformation
    public final KeyboardOptions b() {
        return null;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof AllCapsTransformation);
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        return "InputTransformation.allCaps(locale=null)";
    }
}
