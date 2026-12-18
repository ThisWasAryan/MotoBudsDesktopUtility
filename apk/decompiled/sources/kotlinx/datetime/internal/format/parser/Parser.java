package kotlinx.datetime.internal.format.parser;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.datetime.internal.format.parser.Copyable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081@\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0003:\u0001\u0004\u0088\u0001\u0005\u0092\u0001\b\u0012\u0004\u0012\u00028\u00000\u0006¨\u0006\u0007"}, d2 = {"Lkotlinx/datetime/internal/format/parser/Parser;", "Lkotlinx/datetime/internal/format/parser/Copyable;", "Output", "", "ParserState", "commands", "Lkotlinx/datetime/internal/format/parser/ParserStructure;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@JvmInline
@SourceDebugExtension
public final class Parser<Output extends Copyable<Output>> {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/datetime/internal/format/parser/Parser$ParserState;", "Output", "", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class ParserState<Output> {
        public final Object a;
        public final ParserStructure b;
        public final int c;

        public ParserState(Copyable copyable, ParserStructure parserStructure, int i) {
            parserStructure.getClass();
            this.a = copyable;
            this.b = parserStructure;
            this.c = i;
        }
    }

    public static Copyable a(ParserStructure parserStructure, String str, Copyable copyable) throws ParseException {
        String string;
        copyable.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListN = CollectionsKt.N(new ParserState(copyable, parserStructure, 0));
        while (true) {
            ParserState parserState = (ParserState) (arrayListN.isEmpty() ? null : arrayListN.remove(arrayListN.size() - 1));
            if (parserState != null) {
                Copyable copyable2 = (Copyable) ((Copyable) parserState.a).copy();
                int iIntValue = parserState.c;
                ParserStructure parserStructure2 = parserState.b;
                List list = parserStructure2.a;
                List list2 = parserStructure2.b;
                int size = list.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        if (!list2.isEmpty()) {
                            int size2 = list2.size() - 1;
                            if (size2 < 0) {
                                break;
                            }
                            while (true) {
                                int i2 = size2 - 1;
                                arrayListN.add(new ParserState(copyable2, (ParserStructure) list2.get(size2), iIntValue));
                                if (i2 < 0) {
                                    break;
                                }
                                size2 = i2;
                            }
                        } else {
                            if (iIntValue != str.length()) {
                                arrayList.add(new ParseError(iIntValue, Parser$parse$1$3.g));
                                break;
                            }
                            return copyable2;
                        }
                    } else {
                        Object objA = ((ParserOperation) parserStructure2.a.get(i)).a(copyable2, str, iIntValue);
                        if (!(objA instanceof Integer)) {
                            if (objA instanceof ParseError) {
                                arrayList.add((ParseError) objA);
                                break;
                            }
                            j.B(objA, "Unexpected parse result: ");
                            return null;
                        }
                        iIntValue = ((Number) objA).intValue();
                        i++;
                    }
                }
            } else {
                if (arrayList.size() > 1) {
                    CollectionsKt.Z(arrayList, new Parser$matchimpl$$inlined$sortByDescending$1());
                }
                if (arrayList.size() == 1) {
                    string = "Position " + ((ParseError) arrayList.get(0)).a + ": " + ((String) ((ParseError) arrayList.get(0)).b.invoke());
                } else {
                    StringBuilder sb = new StringBuilder(arrayList.size() * 33);
                    CollectionsKt.C(arrayList, sb, ", ", ParserKt$formatError$1.g, 56);
                    string = sb.toString();
                }
                throw new ParseException(string);
            }
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Parser) && Intrinsics.a(null, null);
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        return "Parser(commands=null)";
    }
}
