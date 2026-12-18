package io.ktor.http;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/StringLexer;", "", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class StringLexer {
    public final String a;
    public int b;

    public StringLexer(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean a(Function1 function1) {
        function1.getClass();
        boolean zC = c(function1);
        if (zC) {
            this.b++;
        }
        return zC;
    }

    public final void b(Function1 function1) {
        if (c(function1)) {
            while (c(function1)) {
                this.b++;
            }
        }
    }

    public final boolean c(Function1 function1) {
        function1.getClass();
        int i = this.b;
        String str = this.a;
        return i < str.length() && ((Boolean) function1.i(Character.valueOf(str.charAt(this.b)))).booleanValue();
    }
}
