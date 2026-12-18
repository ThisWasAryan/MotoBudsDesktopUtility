package io.ktor.http.parsing.regex;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.wa;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/parsing/regex/GrammarRegex;", "", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
final class GrammarRegex {
    public final String a;
    public final int b;

    public GrammarRegex(int i, String str, boolean z) {
        str.getClass();
        this.a = z ? wa.c(')', "(", str) : str;
        this.b = z ? i + 1 : i;
    }

    public /* synthetic */ GrammarRegex(String str, int i, int i2) {
        this((i2 & 2) != 0 ? 0 : i, str, false);
    }
}
