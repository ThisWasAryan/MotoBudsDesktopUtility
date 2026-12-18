package kotlinx.datetime.internal.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.h9;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.datetime.internal.format.formatter.ConditionalFormatter;
import kotlinx.datetime.internal.format.formatter.ConstantStringFormatterStructure;
import kotlinx.datetime.internal.format.formatter.FormatterStructure;
import kotlinx.datetime.internal.format.parser.ParserKt;
import kotlinx.datetime.internal.format.parser.ParserStructure;
import kotlinx.datetime.internal.format.parser.UnconditionalModification;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/datetime/internal/format/OptionalFormatStructure;", "T", "Lkotlinx/datetime/internal/format/NonConcatenatedFormatStructure;", "PropertyWithDefault", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class OptionalFormatStructure<T> implements NonConcatenatedFormatStructure<T> {
    public final String a;
    public final ConcatenatedFormatStructure b;
    public final ArrayList c;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u0000*\u0004\b\u0002\u0010\u00022\u00020\u0003:\u0001\u0004¨\u0006\u0005"}, d2 = {"Lkotlinx/datetime/internal/format/OptionalFormatStructure$PropertyWithDefault;", "T", "E", "", "Companion", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class PropertyWithDefault<T, E> {
        public final Accessor a;
        public final Object b;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/datetime/internal/format/OptionalFormatStructure$PropertyWithDefault$Companion;", "", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
        }

        public PropertyWithDefault(Accessor accessor, Object obj) {
            this.a = accessor;
            this.b = obj;
        }
    }

    public OptionalFormatStructure(String str, ConcatenatedFormatStructure concatenatedFormatStructure) {
        this.a = str;
        this.b = concatenatedFormatStructure;
        ListBuilder listBuilderR = CollectionsKt.r();
        FormatStructureKt.a(listBuilderR, concatenatedFormatStructure);
        ListBuilder listBuilderN = CollectionsKt.n(listBuilderR);
        ArrayList arrayList = new ArrayList(CollectionsKt.o(listBuilderN, 10));
        ListIterator listIterator = listBuilderN.listIterator(0);
        while (listIterator.hasNext()) {
            arrayList.add(((FieldFormatDirective) listIterator.next()).getA());
        }
        List<FieldSpec> listK0 = CollectionsKt.k0(CollectionsKt.n0(arrayList));
        ArrayList arrayList2 = new ArrayList(CollectionsKt.o(listK0, 10));
        for (FieldSpec fieldSpec : listK0) {
            fieldSpec.getClass();
            Object c = fieldSpec.getC();
            if (c == null) {
                h9.j(fieldSpec.getB(), "' does not define a default value", "The field '");
                throw null;
            }
            arrayList2.add(new PropertyWithDefault(fieldSpec.b(), c));
        }
        this.c = arrayList2;
    }

    @Override // kotlinx.datetime.internal.format.FormatStructure
    /* JADX INFO: renamed from: a */
    public final FormatterStructure getB() {
        Object conjunctionPredicate;
        FormatterStructure b = this.b.getB();
        ArrayList arrayList = this.c;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.o(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            PropertyWithDefault propertyWithDefault = (PropertyWithDefault) obj;
            arrayList2.add(new ComparisonPredicate(propertyWithDefault.b, new OptionalFormatStructure$PropertyWithDefault$isDefaultComparisonPredicate$1(1, propertyWithDefault.a, Accessor.class, "getter", "getter(Ljava/lang/Object;)Ljava/lang/Object;", 0)));
        }
        boolean zIsEmpty = arrayList2.isEmpty();
        Truth truth = Truth.a;
        if (zIsEmpty) {
            conjunctionPredicate = truth;
        } else {
            conjunctionPredicate = arrayList2.size() == 1 ? (Predicate) CollectionsKt.W(arrayList2) : new ConjunctionPredicate(arrayList2);
        }
        return conjunctionPredicate instanceof Truth ? new ConstantStringFormatterStructure() : new ConditionalFormatter(CollectionsKt.H(new Pair(new OptionalFormatStructure$formatter$1(1, conjunctionPredicate, Predicate.class, "test", "test(Ljava/lang/Object;)Z", 0), new ConstantStringFormatterStructure()), new Pair(new OptionalFormatStructure$formatter$2(1, truth, Truth.class, "test", "test(Ljava/lang/Object;)Z", 0), b)));
    }

    @Override // kotlinx.datetime.internal.format.FormatStructure
    /* JADX INFO: renamed from: b */
    public final ParserStructure getC() {
        ParserStructure c = this.b.getC();
        ParserStructure c2 = new ConstantFormatStructure(this.a).getC();
        boolean zIsEmpty = this.c.isEmpty();
        EmptyList emptyList = EmptyList.f;
        return new ParserStructure(emptyList, CollectionsKt.H(c, ParserKt.a(CollectionsKt.H(c2, new ParserStructure(zIsEmpty ? emptyList : CollectionsKt.G(new UnconditionalModification(new Function1<Object, Unit>() { // from class: kotlinx.datetime.internal.format.OptionalFormatStructure$parser$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                ArrayList arrayList = this.g.c;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    OptionalFormatStructure.PropertyWithDefault propertyWithDefault = (OptionalFormatStructure.PropertyWithDefault) obj2;
                    propertyWithDefault.a.c(obj, propertyWithDefault.b);
                }
                return Unit.a;
            }
        })), emptyList)))));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof OptionalFormatStructure)) {
            return false;
        }
        OptionalFormatStructure optionalFormatStructure = (OptionalFormatStructure) obj;
        return this.a.equals(optionalFormatStructure.a) && this.b.equals(optionalFormatStructure.b);
    }

    public final int hashCode() {
        return this.b.a.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Optional(" + this.a + ", " + this.b + ')';
    }
}
