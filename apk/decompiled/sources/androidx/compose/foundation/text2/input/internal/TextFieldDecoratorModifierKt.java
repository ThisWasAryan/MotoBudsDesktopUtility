package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.KeyboardOptions;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class TextFieldDecoratorModifierKt {
    public static final KeyboardOptions a(KeyboardOptions keyboardOptions, KeyboardOptions keyboardOptions2) {
        if (keyboardOptions2 == null) {
            return keyboardOptions;
        }
        int i = keyboardOptions.a;
        if (i == 0) {
            i = keyboardOptions2.a;
        }
        int i2 = i;
        boolean z = keyboardOptions.b && keyboardOptions2.b;
        int i3 = keyboardOptions.c;
        if (i3 == 1) {
            i3 = keyboardOptions2.c;
        }
        int i4 = keyboardOptions.d;
        if (i4 == 1) {
            i4 = keyboardOptions2.d;
        }
        return new KeyboardOptions(z, i2, i3, i4, 16);
    }
}
