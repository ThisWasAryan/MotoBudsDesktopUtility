package kotlinx.datetime.internal.format.parser;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lkotlinx/datetime/internal/format/parser/ParseError;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
final class ParserKt$formatError$1 extends Lambda implements Function1<ParseError, CharSequence> {
    public static final ParserKt$formatError$1 g = new ParserKt$formatError$1(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        ParseError parseError = (ParseError) obj;
        parseError.getClass();
        StringBuilder sb = new StringBuilder("position ");
        sb.append(parseError.a);
        sb.append(": '");
        return l.o(sb, (String) parseError.b.invoke(), '\'');
    }
}
