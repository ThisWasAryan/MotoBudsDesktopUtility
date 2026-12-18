package kotlinx.datetime.internal.format.parser;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/datetime/internal/format/parser/SignParser;", "Output", "Lkotlinx/datetime/internal/format/parser/ParserOperation;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class SignParser<Output> implements ParserOperation<Output> {
    public final Function2 a;
    public final String b;

    public SignParser(String str, Function2 function2) {
        this.a = function2;
        this.b = str;
    }

    @Override // kotlinx.datetime.internal.format.parser.ParserOperation
    public final Object a(Copyable copyable, String str, int i) {
        if (i >= str.length()) {
            return Integer.valueOf(i);
        }
        final char cCharAt = str.charAt(i);
        Function2 function2 = this.a;
        if (cCharAt == '-') {
            function2.invoke(copyable, Boolean.TRUE);
            return Integer.valueOf(i + 1);
        }
        if (cCharAt != '+') {
            return new ParseError(i, new Function0<String>() { // from class: kotlinx.datetime.internal.format.parser.SignParser$consume$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return "Expected " + this.g.b + " but got " + cCharAt;
                }
            });
        }
        function2.invoke(copyable, Boolean.FALSE);
        return Integer.valueOf(i + 1);
    }

    /* JADX INFO: renamed from: toString, reason: from getter */
    public final String getB() {
        return this.b;
    }
}
