package androidx.compose.foundation.text2;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text2.input.InputTransformation;
import androidx.compose.foundation.text2.input.TextFieldBuffer;
import androidx.compose.foundation.text2.input.TextFieldCharSequence;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.TextRange;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text2/PasswordRevealFilter;", "Landroidx/compose/foundation/text2/input/InputTransformation;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class PasswordRevealFilter implements InputTransformation {
    public final Function0 a;
    public final ParcelableSnapshotMutableIntState b = SnapshotIntStateKt.a(-1);

    public PasswordRevealFilter(Function0 function0) {
        this.a = function0;
    }

    @Override // androidx.compose.foundation.text2.input.InputTransformation
    public final void a(TextFieldCharSequence textFieldCharSequence, TextFieldBuffer textFieldBuffer) {
        if (textFieldBuffer.a().a() != 1 || TextRange.d(textFieldBuffer.a().c(0)) != 1 || TextRange.d(textFieldBuffer.a().b(0)) != 0 || !TextRange.c(textFieldBuffer.i)) {
            c(-1);
            return;
        }
        int iF = TextRange.f(textFieldBuffer.a().c(0));
        if (this.b.f() != iF) {
            ((SecureTextFieldController$passwordRevealFilter$1) this.a).invoke();
            c(iF);
        }
    }

    public final void c(int i) {
        this.b.m(i);
    }
}
