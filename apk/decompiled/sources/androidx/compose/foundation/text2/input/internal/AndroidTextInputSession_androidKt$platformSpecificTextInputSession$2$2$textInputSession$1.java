package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/compose/foundation/text2/input/internal/AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2$2$textInputSession$1", "Landroidx/compose/foundation/text2/input/internal/TextInputSession;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2$2$textInputSession$1 implements TextInputSession {
    public final /* synthetic */ TransformedTextFieldState a;
    public final /* synthetic */ ComposeInputMethodManager b;
    public final /* synthetic */ Function1 c;

    public AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2$2$textInputSession$1(TransformedTextFieldState transformedTextFieldState, ComposeInputMethodManager composeInputMethodManager, Function1 function1) {
        this.a = transformedTextFieldState;
        this.b = composeInputMethodManager;
        this.c = function1;
    }
}
