package kotlinx.datetime.internal.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.ArrayList;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.datetime.internal.format.formatter.FormatterStructure;
import kotlinx.datetime.internal.format.formatter.SignedFormatter;
import kotlinx.datetime.internal.format.parser.ParserKt;
import kotlinx.datetime.internal.format.parser.ParserStructure;
import kotlinx.datetime.internal.format.parser.SignParser;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/datetime/internal/format/SignedFormatStructure;", "T", "Lkotlinx/datetime/internal/format/NonConcatenatedFormatStructure;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SignedFormatStructure<T> implements NonConcatenatedFormatStructure<T> {
    public final BasicFormatStructure a;
    public final Set b;

    public SignedFormatStructure(BasicFormatStructure basicFormatStructure) {
        this.a = basicFormatStructure;
        ListBuilder listBuilderR = CollectionsKt.r();
        FormatStructureKt.a(listBuilderR, basicFormatStructure);
        ListBuilder listBuilderN = CollectionsKt.n(listBuilderR);
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = listBuilderN.listIterator(0);
        while (listIterator.hasNext()) {
            FieldSign f = ((FieldFormatDirective) listIterator.next()).c().getF();
            if (f != null) {
                arrayList.add(f);
            }
        }
        Set setO0 = CollectionsKt.o0(arrayList);
        this.b = setO0;
        if (setO0.isEmpty()) {
            j.x("Signed format must contain at least one field with a sign");
            throw null;
        }
    }

    @Override // kotlinx.datetime.internal.format.FormatStructure
    /* JADX INFO: renamed from: a */
    public final FormatterStructure getB() {
        return new SignedFormatter(this.a.a.a(), new SignedFormatStructure$formatter$1(this));
    }

    @Override // kotlinx.datetime.internal.format.FormatStructure
    /* JADX INFO: renamed from: b */
    public final ParserStructure getC() {
        return ParserKt.a(CollectionsKt.H(new ParserStructure(CollectionsKt.G(new SignParser("sign for " + this.b, new Function2<Object, Boolean, Unit>() { // from class: kotlinx.datetime.internal.format.SignedFormatStructure$parser$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                for (FieldSign fieldSign : this.g.b) {
                    fieldSign.getA().c(obj, Boolean.valueOf(zBooleanValue != Intrinsics.a(fieldSign.getA().a.get(obj), Boolean.TRUE)));
                }
                return Unit.a;
            }
        })), EmptyList.f), this.a.a.b()));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof SignedFormatStructure) {
            return this.a.equals(((SignedFormatStructure) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SignedFormatStructure(" + this.a + ')';
    }
}
