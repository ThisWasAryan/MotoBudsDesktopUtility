package kotlinx.datetime.internal.format.parser;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-datetime"}, k = 2, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ParserKt {
    public static final ParserStructure a(List list) {
        EmptyList emptyList = EmptyList.f;
        ParserStructure parserStructure = new ParserStructure(emptyList, emptyList);
        if (!list.isEmpty()) {
            ListIterator listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                parserStructure = b((ParserStructure) listIterator.previous(), parserStructure);
            }
        }
        return c(parserStructure, emptyList);
    }

    public static final ParserStructure b(ParserStructure parserStructure, ParserStructure parserStructure2) {
        boolean zIsEmpty = parserStructure.b.isEmpty();
        List list = parserStructure.a;
        if (zIsEmpty) {
            return new ParserStructure(CollectionsKt.P(list, parserStructure2.a), parserStructure2.b);
        }
        List list2 = parserStructure.b;
        ArrayList arrayList = new ArrayList(CollectionsKt.o(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(b((ParserStructure) it.next(), parserStructure2));
        }
        return new ParserStructure(list, arrayList);
    }

    public static final ParserStructure c(ParserStructure parserStructure, List list) {
        List listG;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(list);
        ArrayList arrayList3 = null;
        for (ParserOperation parserOperation : parserStructure.a) {
            if (parserOperation instanceof NumberSpanParserOperation) {
                if (arrayList3 != null) {
                    arrayList3.addAll(((NumberSpanParserOperation) parserOperation).a);
                } else {
                    arrayList3 = new ArrayList(((NumberSpanParserOperation) parserOperation).a);
                }
            } else if (parserOperation instanceof UnconditionalModification) {
                arrayList2.add(parserOperation);
            } else {
                if (arrayList3 != null) {
                    arrayList.add(new NumberSpanParserOperation(arrayList3));
                    arrayList3 = null;
                }
                arrayList.add(parserOperation);
            }
        }
        List list2 = parserStructure.b;
        ArrayList arrayList4 = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            ParserStructure parserStructureC = c((ParserStructure) it.next(), arrayList2);
            if (parserStructureC.a.isEmpty()) {
                listG = parserStructureC.b;
                if (listG.isEmpty()) {
                    listG = CollectionsKt.G(parserStructureC);
                }
            } else {
                listG = CollectionsKt.G(parserStructureC);
            }
            CollectionsKt.i(arrayList4, listG);
        }
        boolean zIsEmpty = arrayList4.isEmpty();
        List<ParserStructure> listG2 = arrayList4;
        if (zIsEmpty) {
            listG2 = CollectionsKt.G(new ParserStructure(arrayList2, EmptyList.f));
        }
        if (arrayList3 == null) {
            return new ParserStructure(arrayList, listG2);
        }
        if (!listG2.isEmpty()) {
            Iterator it2 = listG2.iterator();
            while (it2.hasNext()) {
                ParserOperation parserOperation2 = (ParserOperation) CollectionsKt.y(((ParserStructure) it2.next()).a);
                if (parserOperation2 != null && (parserOperation2 instanceof NumberSpanParserOperation)) {
                    ArrayList arrayList5 = new ArrayList(CollectionsKt.o(listG2, 10));
                    for (ParserStructure parserStructure2 : listG2) {
                        List list3 = parserStructure2.a;
                        List list4 = parserStructure2.b;
                        ParserOperation parserOperation3 = (ParserOperation) CollectionsKt.y(list3);
                        arrayList5.add(parserOperation3 instanceof NumberSpanParserOperation ? new ParserStructure(CollectionsKt.P(CollectionsKt.G(new NumberSpanParserOperation(CollectionsKt.P(arrayList3, ((NumberSpanParserOperation) parserOperation3).a))), CollectionsKt.s(list3)), list4) : parserOperation3 == null ? new ParserStructure(CollectionsKt.G(new NumberSpanParserOperation(arrayList3)), list4) : new ParserStructure(CollectionsKt.P(CollectionsKt.G(new NumberSpanParserOperation(arrayList3)), list3), list4));
                    }
                    return new ParserStructure(arrayList, arrayList5);
                }
            }
        }
        arrayList.add(new NumberSpanParserOperation(arrayList3));
        return new ParserStructure(arrayList, listG2);
    }
}
