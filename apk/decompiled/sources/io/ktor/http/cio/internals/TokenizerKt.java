package io.ktor.http.cio.internals;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http-cio"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class TokenizerKt {
    public static final int a(CharArrayBuilder charArrayBuilder, MutableRange mutableRange) {
        int i = mutableRange.a;
        int i2 = mutableRange.b;
        if (i < i2 && !kotlin.text.CharsKt.c(charArrayBuilder.charAt(i))) {
            do {
                i++;
                if (i >= i2) {
                    break;
                }
            } while (!kotlin.text.CharsKt.c(charArrayBuilder.charAt(i)));
        }
        return i;
    }

    public static final void b(CharArrayBuilder charArrayBuilder, MutableRange mutableRange) {
        int i = mutableRange.a;
        int i2 = mutableRange.b;
        if (i >= i2 || !kotlin.text.CharsKt.c(charArrayBuilder.charAt(i))) {
            return;
        }
        do {
            i++;
            if (i >= i2) {
                break;
            }
        } while (kotlin.text.CharsKt.c(charArrayBuilder.charAt(i)));
        mutableRange.a = i;
    }
}
