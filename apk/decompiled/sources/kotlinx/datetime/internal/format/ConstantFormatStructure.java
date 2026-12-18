package kotlinx.datetime.internal.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.datetime.internal.format.formatter.ConstantStringFormatterStructure;
import kotlinx.datetime.internal.format.formatter.FormatterStructure;
import kotlinx.datetime.internal.format.parser.ConstantNumberConsumer;
import kotlinx.datetime.internal.format.parser.NumberSpanParserOperation;
import kotlinx.datetime.internal.format.parser.ParserStructure;
import kotlinx.datetime.internal.format.parser.PlainStringParserOperation;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/datetime/internal/format/ConstantFormatStructure;", "T", "Lkotlinx/datetime/internal/format/NonConcatenatedFormatStructure;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ConstantFormatStructure<T> implements NonConcatenatedFormatStructure<T> {
    public final String a;

    public ConstantFormatStructure(String str) {
        str.getClass();
        this.a = str;
    }

    @Override // kotlinx.datetime.internal.format.FormatStructure
    /* JADX INFO: renamed from: a */
    public final FormatterStructure getB() {
        this.a.getClass();
        return new ConstantStringFormatterStructure();
    }

    @Override // kotlinx.datetime.internal.format.FormatStructure
    /* JADX INFO: renamed from: b */
    public final ParserStructure getC() {
        List listN;
        String strSubstring;
        String strSubstring2 = this.a;
        int length = strSubstring2.length();
        EmptyList emptyList = EmptyList.f;
        if (length == 0) {
            listN = emptyList;
        } else {
            ListBuilder listBuilderR = CollectionsKt.r();
            String strSubstring3 = "";
            if (Character.isDigit(strSubstring2.charAt(0))) {
                int length2 = strSubstring2.length();
                int i = 0;
                while (true) {
                    if (i >= length2) {
                        strSubstring = strSubstring2;
                        break;
                    }
                    if (!Character.isDigit(strSubstring2.charAt(i))) {
                        strSubstring = strSubstring2.substring(0, i);
                        break;
                    }
                    i++;
                }
                listBuilderR.add(new NumberSpanParserOperation(CollectionsKt.G(new ConstantNumberConsumer(strSubstring))));
                int length3 = strSubstring2.length();
                int i2 = 0;
                while (true) {
                    if (i2 >= length3) {
                        strSubstring2 = "";
                        break;
                    }
                    if (!Character.isDigit(strSubstring2.charAt(i2))) {
                        strSubstring2 = strSubstring2.substring(i2);
                        break;
                    }
                    i2++;
                }
            }
            if (strSubstring2.length() > 0) {
                if (Character.isDigit(strSubstring2.charAt(strSubstring2.length() - 1))) {
                    int length4 = strSubstring2.length();
                    while (true) {
                        length4--;
                        if (-1 >= length4) {
                            break;
                        }
                        if (!Character.isDigit(strSubstring2.charAt(length4))) {
                            strSubstring3 = strSubstring2.substring(0, length4 + 1);
                            break;
                        }
                    }
                    listBuilderR.add(new PlainStringParserOperation(strSubstring3));
                    for (int length5 = strSubstring2.length() - 1; -1 < length5; length5--) {
                        if (!Character.isDigit(strSubstring2.charAt(length5))) {
                            strSubstring2 = strSubstring2.substring(length5 + 1);
                            break;
                        }
                    }
                    listBuilderR.add(new NumberSpanParserOperation(CollectionsKt.G(new ConstantNumberConsumer(strSubstring2))));
                } else {
                    listBuilderR.add(new PlainStringParserOperation(strSubstring2));
                }
            }
            listN = CollectionsKt.n(listBuilderR);
        }
        return new ParserStructure(listN, emptyList);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ConstantFormatStructure) {
            return Intrinsics.a(this.a, ((ConstantFormatStructure) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return l.o(new StringBuilder("ConstantFormatStructure("), this.a, ')');
    }
}
