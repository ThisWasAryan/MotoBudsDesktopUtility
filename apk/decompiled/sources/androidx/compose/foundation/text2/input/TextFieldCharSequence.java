package androidx.compose.foundation.text2.input;

import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.text.TextRange;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ExperimentalFoundationApi
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001\u0082\u0001\u0001\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0003À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "", "Landroidx/compose/foundation/text2/input/TextFieldCharSequenceWrapper;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public interface TextFieldCharSequence extends CharSequence {
    TextRange a();

    boolean b(CharSequence charSequence);

    long c();
}
