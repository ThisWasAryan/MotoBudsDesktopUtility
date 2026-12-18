package io.ktor.http.parsing.regex;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.l;
import io.ktor.http.parsing.AnyOfGrammar;
import io.ktor.http.parsing.AtLeastOne;
import io.ktor.http.parsing.ComplexGrammar;
import io.ktor.http.parsing.Grammar;
import io.ktor.http.parsing.ManyGrammar;
import io.ktor.http.parsing.MaybeGrammar;
import io.ktor.http.parsing.NamedGrammar;
import io.ktor.http.parsing.OrGrammar;
import io.ktor.http.parsing.RangeGrammar;
import io.ktor.http.parsing.RawGrammar;
import io.ktor.http.parsing.SimpleGrammar;
import io.ktor.http.parsing.StringGrammar;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class RegexParserGeneratorKt {
    public static final RegexParser a(OrGrammar orGrammar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        return new RegexParser(new Regex(c(orGrammar, linkedHashMap, 0, 6).a), linkedHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final GrammarRegex b(Grammar grammar, LinkedHashMap linkedHashMap, int i, boolean z) {
        char c;
        int i2 = 0;
        if (grammar instanceof StringGrammar) {
            String strQuote = Pattern.quote(((StringGrammar) grammar).a);
            strQuote.getClass();
            return new GrammarRegex(strQuote, 0, 6);
        }
        if (grammar instanceof RawGrammar) {
            return new GrammarRegex("\\d", 0, 6);
        }
        if (grammar instanceof NamedGrammar) {
            GrammarRegex grammarRegexC = c(null, linkedHashMap, i + 1, 4);
            if (!linkedHashMap.containsKey(null)) {
                linkedHashMap.put(null, new ArrayList());
            }
            Object obj = linkedHashMap.get(null);
            obj.getClass();
            ((Collection) obj).add(Integer.valueOf(i));
            return new GrammarRegex(grammarRegexC.b, grammarRegexC.a, true);
        }
        if (grammar instanceof ComplexGrammar) {
            StringBuilder sb = new StringBuilder();
            int i3 = z ? i + 1 : i;
            for (Object obj2 : ((ComplexGrammar) grammar).b()) {
                int i4 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.e0();
                    throw null;
                }
                GrammarRegex grammarRegexB = b((Grammar) obj2, linkedHashMap, i3, true);
                if (i2 != 0 && (grammar instanceof OrGrammar)) {
                    sb.append("|");
                }
                sb.append(grammarRegexB.a);
                i3 += grammarRegexB.b;
                i2 = i4;
            }
            int i5 = i3 - i;
            if (z) {
                i5--;
            }
            return new GrammarRegex(i5, sb.toString(), z);
        }
        if (grammar instanceof SimpleGrammar) {
            if (grammar instanceof MaybeGrammar) {
                c = '?';
            } else if (grammar instanceof ManyGrammar) {
                c = '*';
            } else {
                if (!(grammar instanceof AtLeastOne)) {
                    j.B(grammar, "Unsupported simple grammar element: ");
                    return null;
                }
                c = '+';
            }
            GrammarRegex grammarRegexB2 = b(((SimpleGrammar) grammar).getA(), linkedHashMap, i, true);
            return new GrammarRegex(l.o(new StringBuilder(), grammarRegexB2.a, c), grammarRegexB2.b, 4);
        }
        if (grammar instanceof AnyOfGrammar) {
            throw null;
        }
        if (!(grammar instanceof RangeGrammar)) {
            j.B(grammar, "Unsupported grammar element: ");
            return null;
        }
        StringBuilder sb2 = new StringBuilder("[");
        RangeGrammar rangeGrammar = (RangeGrammar) grammar;
        sb2.append(rangeGrammar.a);
        sb2.append('-');
        sb2.append(rangeGrammar.b);
        sb2.append(']');
        return new GrammarRegex(sb2.toString(), 0, 6);
    }

    public static /* synthetic */ GrammarRegex c(OrGrammar orGrammar, LinkedHashMap linkedHashMap, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 1;
        }
        return b(orGrammar, linkedHashMap, i, false);
    }
}
