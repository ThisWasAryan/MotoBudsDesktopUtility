package kotlinx.datetime.internal.format.parser;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.h9;
import defpackage.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/datetime/internal/format/parser/NumberSpanParserOperation;", "Output", "Lkotlinx/datetime/internal/format/parser/ParserOperation;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class NumberSpanParserOperation<Output> implements ParserOperation<Output> {
    public final List a;
    public final int b;
    public final boolean c;

    public NumberSpanParserOperation(List list) {
        boolean z;
        boolean z2;
        int i;
        this.a = list;
        Iterator it = list.iterator();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int iIntValue = 1;
            if (!it.hasNext()) {
                break;
            }
            Integer a = ((NumberConsumer) it.next()).getA();
            if (a != null) {
                iIntValue = a.intValue();
            }
            i3 += iIntValue;
        }
        this.b = i3;
        List list2 = this.a;
        if (list2.isEmpty()) {
            z = false;
            break;
        }
        Iterator it2 = list2.iterator();
        while (true) {
            if (it2.hasNext()) {
                if (((NumberConsumer) it2.next()).getA() == null) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        this.c = z;
        List list3 = this.a;
        if (list3.isEmpty()) {
            z2 = true;
            break;
        }
        Iterator it3 = list3.iterator();
        while (true) {
            if (!it3.hasNext()) {
                z2 = true;
                break;
            }
            Integer a2 = ((NumberConsumer) it3.next()).getA();
            if (!((a2 != null ? a2.intValue() : Integer.MAX_VALUE) > 0)) {
                z2 = false;
                break;
            }
        }
        if (!z2) {
            j.x("Failed requirement.");
            throw null;
        }
        List list4 = this.a;
        if (list4.isEmpty()) {
            i = 0;
        } else {
            Iterator it4 = list4.iterator();
            i = 0;
            while (it4.hasNext()) {
                if ((((NumberConsumer) it4.next()).getA() == null) && (i = i + 1) < 0) {
                    CollectionsKt.d0();
                    throw null;
                }
            }
        }
        if (i <= 1) {
            return;
        }
        List list5 = this.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list5) {
            if (((NumberConsumer) obj).getA() == null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.o(arrayList, 10));
        int size = arrayList.size();
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            arrayList2.add(((NumberConsumer) obj2).b);
        }
        h9.j(arrayList2, ". Parsing is undefined: for example, with variable-length month number and variable-length day of month, '111' can be parsed as Jan 11th or Nov 1st.", "At most one variable-length numeric field in a row is allowed, but got several: ");
        throw null;
    }

    @Override // kotlinx.datetime.internal.format.parser.ParserOperation
    public final Object a(Copyable copyable, String str, int i) {
        int i2 = this.b;
        if (i + i2 > str.length()) {
            return new ParseError(i, new Function0<String>() { // from class: kotlinx.datetime.internal.format.parser.NumberSpanParserOperation$consume$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return "Unexpected end of input: yet to parse ".concat(this.g.b());
                }
            });
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        while (intRef.f + i < str.length() && Character.isDigit(str.charAt(intRef.f + i))) {
            intRef.f++;
        }
        if (intRef.f < i2) {
            return new ParseError(i, new Function0<String>() { // from class: kotlinx.datetime.internal.format.parser.NumberSpanParserOperation$consume$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return "Only found " + intRef.f + " digits in a row, but need to parse " + this.b();
                }
            });
        }
        List list = this.a;
        int size = list.size();
        final int i3 = 0;
        while (i3 < size) {
            Integer a = ((NumberConsumer) list.get(i3)).getA();
            int iIntValue = (a != null ? a.intValue() : (intRef.f - i2) + 1) + i;
            final String string = str.subSequence(i, iIntValue).toString();
            final NumberConsumptionError numberConsumptionErrorA = ((NumberConsumer) list.get(i3)).a(copyable, string);
            if (numberConsumptionErrorA != null) {
                return new ParseError(i, new Function0<String>() { // from class: kotlinx.datetime.internal.format.parser.NumberSpanParserOperation$consume$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return "Can not interpret the string '" + string + "' as " + ((NumberConsumer) this.a.get(i3)).b + ": " + numberConsumptionErrorA.a();
                    }
                });
            }
            i3++;
            i = iIntValue;
        }
        return Integer.valueOf(i);
    }

    public final String b() {
        List<NumberConsumer> list = this.a;
        ArrayList arrayList = new ArrayList(CollectionsKt.o(list, 10));
        for (NumberConsumer numberConsumer : list) {
            StringBuilder sb = new StringBuilder();
            Integer a = numberConsumer.getA();
            sb.append(a == null ? "at least one digit" : a + " digits");
            sb.append(" for ");
            sb.append(numberConsumer.b);
            arrayList.add(sb.toString());
        }
        boolean z = this.c;
        int i = this.b;
        if (z) {
            return "a number with at least " + i + " digits: " + arrayList;
        }
        return "a number with exactly " + i + " digits: " + arrayList;
    }

    public final String toString() {
        return b();
    }
}
