package kotlinx.datetime.internal.format.parser;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/datetime/internal/format/parser/PlainStringParserOperation;", "Output", "Lkotlinx/datetime/internal/format/parser/ParserOperation;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class PlainStringParserOperation<Output> implements ParserOperation<Output> {
    public final String a;

    public PlainStringParserOperation(String str) {
        str.getClass();
        this.a = str;
        if (str.length() <= 0) {
            j.x("Empty string is not allowed");
            throw null;
        }
        if (Character.isDigit(str.charAt(0))) {
            j.v(l.k("String '", str, "' starts with a digit"));
            throw null;
        }
        if (Character.isDigit(str.charAt(str.length() - 1))) {
            j.v(l.k("String '", str, "' ends with a digit"));
            throw null;
        }
    }

    @Override // kotlinx.datetime.internal.format.parser.ParserOperation
    public final Object a(Copyable copyable, final String str, final int i) {
        String str2 = this.a;
        if (str2.length() + i > str.length()) {
            return new ParseError(i, new Function0<String>() { // from class: kotlinx.datetime.internal.format.parser.PlainStringParserOperation$consume$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return l.o(new StringBuilder("Unexpected end of input: yet to parse '"), this.g.a, '\'');
                }
            });
        }
        int length = str2.length();
        for (final int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i + i2) != str2.charAt(i2)) {
                return new ParseError(i, new Function0<String>() { // from class: kotlinx.datetime.internal.format.parser.PlainStringParserOperation$consume$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        StringBuilder sb = new StringBuilder("Expected ");
                        sb.append(this.g.a);
                        sb.append(" but got ");
                        int i3 = i2;
                        int i4 = i;
                        sb.append(str.subSequence(i4, i3 + i4 + 1).toString());
                        return sb.toString();
                    }
                });
            }
        }
        return Integer.valueOf(str2.length() + i);
    }

    public final String toString() {
        return l.o(new StringBuilder("'"), this.a, '\'');
    }
}
