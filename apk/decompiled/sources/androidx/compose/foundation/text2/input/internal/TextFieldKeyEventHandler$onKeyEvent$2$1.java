package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.StringHelpers_androidKt;
import androidx.compose.ui.text.TextRange;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/text2/input/internal/TextFieldPreparedSelection;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class TextFieldKeyEventHandler$onKeyEvent$2$1 extends Lambda implements Function1<TextFieldPreparedSelection, Unit> {
    public static final TextFieldKeyEventHandler$onKeyEvent$2$1 g = new TextFieldKeyEventHandler$onKeyEvent$2$1(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        TextFieldPreparedSelection textFieldPreparedSelection = (TextFieldPreparedSelection) obj;
        TextFieldPreparedSelectionState textFieldPreparedSelectionState = textFieldPreparedSelection.c;
        textFieldPreparedSelectionState.a = Float.NaN;
        String str = textFieldPreparedSelection.f;
        if (str.length() > 0) {
            if (textFieldPreparedSelection.c()) {
                textFieldPreparedSelectionState.a = Float.NaN;
                if (str.length() > 0) {
                    long j = textFieldPreparedSelection.e;
                    int i = TextRange.c;
                    int iB = StringHelpers_androidKt.b((int) (4294967295L & j), str);
                    if (iB != -1) {
                        textFieldPreparedSelection.k(iB);
                    }
                }
            } else {
                textFieldPreparedSelectionState.a = Float.NaN;
                if (str.length() > 0) {
                    long j2 = textFieldPreparedSelection.e;
                    int i2 = TextRange.c;
                    int iA = StringHelpers_androidKt.a((int) (4294967295L & j2), str);
                    if (iA != -1) {
                        textFieldPreparedSelection.k(iA);
                    }
                }
            }
        }
        return Unit.a;
    }
}
