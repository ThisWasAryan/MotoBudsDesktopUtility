package io.ktor.http.parsing;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ParserDslKt {
    public static final OrGrammar a(Grammar grammar, Grammar grammar2) {
        return new OrGrammar(CollectionsKt.H(grammar, grammar2));
    }

    public static final SequenceGrammar b(Grammar grammar, Grammar grammar2) {
        return new SequenceGrammar(CollectionsKt.H(grammar, grammar2));
    }
}
