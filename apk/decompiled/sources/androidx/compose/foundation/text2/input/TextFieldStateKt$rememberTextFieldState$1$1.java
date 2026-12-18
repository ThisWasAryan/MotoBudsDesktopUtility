package androidx.compose.foundation.text2.input;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text2.input.internal.undo.UndoManager;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroidx/compose/foundation/text2/input/TextFieldState;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class TextFieldStateKt$rememberTextFieldState$1$1 extends Lambda implements Function0<TextFieldState> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        EmptyList emptyList = EmptyList.f;
        return new TextFieldState(null, 0L, new TextUndoManager(null, new UndoManager(100, emptyList, emptyList)));
    }
}
