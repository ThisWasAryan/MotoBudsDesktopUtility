package io.ktor.http;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.http.parsing.AtLeastOne;
import io.ktor.http.parsing.ParserDslKt;
import io.ktor.http.parsing.RangeGrammar;
import io.ktor.http.parsing.RawGrammar;
import io.ktor.http.parsing.StringGrammar;
import io.ktor.http.parsing.regex.RegexParser;
import io.ktor.http.parsing.regex.RegexParserGeneratorKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class IpParserKt {
    public static final RegexParser a = RegexParserGeneratorKt.a(ParserDslKt.a(ParserDslKt.b(ParserDslKt.b(ParserDslKt.b(ParserDslKt.b(ParserDslKt.b(ParserDslKt.b(new AtLeastOne(new RawGrammar()), new StringGrammar(".")), new AtLeastOne(new RawGrammar())), new StringGrammar(".")), new AtLeastOne(new RawGrammar())), new StringGrammar(".")), new AtLeastOne(new RawGrammar())), ParserDslKt.b(ParserDslKt.b(new StringGrammar("["), new AtLeastOne(ParserDslKt.a(ParserDslKt.a(ParserDslKt.a(new RawGrammar(), new RangeGrammar('A', 'F')), new RangeGrammar('a', 'f')), new StringGrammar(":")))), new StringGrammar("]"))));
}
